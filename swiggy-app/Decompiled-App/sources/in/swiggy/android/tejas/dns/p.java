package in.swiggy.android.tejas.dns;

import java.io.InterruptedIOException;
import java.net.SocketException;
import java.util.List;
import org.xbill.DNS.Message;
import org.xbill.DNS.Resolver;
import org.xbill.DNS.ResolverListener;
import org.xbill.DNS.SimpleResolver;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements ResolverListener {
    boolean done;
    Object[] inprogress;
    ResolverListener listener;
    kotlin.jvm.functions.c logger;
    int outstanding;
    Message query;
    Resolver[] resolvers;
    Message response;
    int retries;
    int[] sent;
    Throwable thrown;

    public p(q qVar, Message message, kotlin.jvm.functions.c cVar) {
        this.logger = cVar;
        List list = qVar.resolvers;
        Resolver[] resolverArr = (Resolver[]) list.toArray(new Resolver[list.size()]);
        this.resolvers = resolverArr;
        this.sent = new int[resolverArr.length];
        this.inprogress = new Object[resolverArr.length];
        this.retries = qVar.retries;
        this.query = message;
    }

    public final void a(int i2) {
        int[] iArr = this.sent;
        iArr[i2] = iArr[i2] + 1;
        this.outstanding++;
        try {
            this.inprogress[i2] = this.resolvers[i2].sendAsync(this.query, this);
        } catch (Throwable th) {
            synchronized (this) {
                try {
                    this.thrown = th;
                    this.done = true;
                    if (this.listener == null) {
                        notifyAll();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // org.xbill.DNS.ResolverListener
    public final void handleException(Object obj, Exception exc) {
        Object[] objArr;
        Throwable th;
        synchronized (this) {
            try {
                this.outstanding--;
                if (this.done) {
                    return;
                }
                boolean z = false;
                int i2 = 0;
                while (true) {
                    objArr = this.inprogress;
                    if (i2 >= objArr.length || objArr[i2] == obj) {
                        break;
                        break;
                    }
                    i2++;
                }
                if (i2 == objArr.length) {
                    return;
                }
                int i3 = this.sent[i2];
                if (i3 == 1 && i2 < this.resolvers.length - 1) {
                    z = true;
                }
                if (exc instanceof InterruptedIOException) {
                    if (i3 < this.retries) {
                        a(i2);
                    }
                    if (this.thrown == null) {
                        this.thrown = exc;
                    }
                } else if (!(exc instanceof SocketException) || (th = this.thrown) == null || (th instanceof InterruptedIOException)) {
                    this.thrown = exc;
                }
                if (this.done) {
                    return;
                }
                if (z) {
                    a(i2 + 1);
                }
                if (this.done) {
                    return;
                }
                if (this.outstanding == 0) {
                    this.done = true;
                    if (this.listener == null) {
                        notifyAll();
                        return;
                    }
                }
                if (this.done) {
                    Throwable th2 = this.thrown;
                    if (!(th2 instanceof Exception)) {
                        this.thrown = new RuntimeException(th2.getMessage());
                    }
                    this.listener.handleException(this, (Exception) this.thrown);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // org.xbill.DNS.ResolverListener
    public final void receiveMessage(Object obj, Message message) {
        synchronized (this) {
            try {
                if (this.done) {
                    return;
                }
                int i2 = 0;
                while (true) {
                    Object[] objArr = this.inprogress;
                    if (i2 < objArr.length) {
                        if (objArr[i2] == obj && (this.resolvers[i2] instanceof SimpleResolver)) {
                            this.logger.invoke(Integer.valueOf(message.getRcode()), ((SimpleResolver) this.resolvers[i2]).getAddress().getHostString(), Integer.valueOf(this.sent[i2]));
                            break;
                        }
                        i2++;
                    } else {
                        break;
                    }
                }
                this.response = message;
                this.done = true;
                ResolverListener resolverListener = this.listener;
                if (resolverListener == null) {
                    notifyAll();
                } else {
                    resolverListener.receiveMessage(this, message);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
