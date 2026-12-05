package org.xbill.DNS;

import defpackage.e;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.PrintStream;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class ExtendedResolver implements Resolver {
    private List resolvers;
    private boolean loadBalance = false;
    private int lbStart = 0;
    private int retries = 3;

    public static class Resolution implements ResolverListener {
        boolean done;
        Object[] inprogress;
        ResolverListener listener;
        int outstanding;
        Message query;
        Resolver[] resolvers;
        Message response;
        int retries;
        int[] sent;
        Throwable thrown;

        public Resolution(ExtendedResolver extendedResolver, Message message) {
            List list = extendedResolver.resolvers;
            this.resolvers = (Resolver[]) list.toArray(new Resolver[list.size()]);
            if (extendedResolver.loadBalance) {
                int length = this.resolvers.length;
                int iAccess$208 = ExtendedResolver.access$208(extendedResolver) % length;
                if (extendedResolver.lbStart > length) {
                    extendedResolver.lbStart %= length;
                }
                if (iAccess$208 > 0) {
                    Resolver[] resolverArr = new Resolver[length];
                    for (int i2 = 0; i2 < length; i2++) {
                        resolverArr[i2] = this.resolvers[(i2 + iAccess$208) % length];
                    }
                    this.resolvers = resolverArr;
                }
            }
            Resolver[] resolverArr2 = this.resolvers;
            this.sent = new int[resolverArr2.length];
            this.inprogress = new Object[resolverArr2.length];
            this.retries = extendedResolver.retries;
            this.query = message;
        }

        @Override // org.xbill.DNS.ResolverListener
        public void handleException(Object obj, Exception exc) {
            Object[] objArr;
            Throwable th;
            if (Options.check("verbose")) {
                PrintStream printStream = System.err;
                StringBuffer stringBuffer = new StringBuffer("ExtendedResolver: got ");
                stringBuffer.append(exc);
                printStream.println(stringBuffer.toString());
            }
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
                            send(i2);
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
                        send(i2 + 1);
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
        public void receiveMessage(Object obj, Message message) {
            if (Options.check("verbose")) {
                System.err.println("ExtendedResolver: received message");
            }
            synchronized (this) {
                try {
                    if (this.done) {
                        return;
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

        public void send(int i2) {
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

        public Message start() throws IOException {
            try {
                int[] iArr = this.sent;
                iArr[0] = iArr[0] + 1;
                this.outstanding++;
                this.inprogress[0] = new Object();
                return this.resolvers[0].send(this.query);
            } catch (Exception e2) {
                handleException(this.inprogress[0], e2);
                synchronized (this) {
                    while (!this.done) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                    Message message = this.response;
                    if (message != null) {
                        return message;
                    }
                    Throwable th = this.thrown;
                    if (th instanceof IOException) {
                        throw ((IOException) th);
                    }
                    if (th instanceof RuntimeException) {
                        throw ((RuntimeException) th);
                    }
                    if (th instanceof Error) {
                        throw ((Error) th);
                    }
                    e.f("ExtendedResolver failure");
                    return null;
                }
            }
        }

        public void startAsync(ResolverListener resolverListener) {
            this.listener = resolverListener;
            send(0);
        }
    }

    public ExtendedResolver() throws UnknownHostException {
        init();
        String[] strArrServers = ResolverConfig.getCurrentConfig().servers();
        if (strArrServers == null) {
            this.resolvers.add(new SimpleResolver());
            return;
        }
        for (String str : strArrServers) {
            SimpleResolver simpleResolver = new SimpleResolver(str);
            simpleResolver.setTimeout(5);
            this.resolvers.add(simpleResolver);
        }
    }

    public static /* synthetic */ int access$208(ExtendedResolver extendedResolver) {
        int i2 = extendedResolver.lbStart;
        extendedResolver.lbStart = i2 + 1;
        return i2;
    }

    private void init() {
        this.resolvers = new ArrayList();
    }

    @Override // org.xbill.DNS.Resolver
    public Message send(Message message) throws IOException {
        return new Resolution(this, message).start();
    }

    @Override // org.xbill.DNS.Resolver
    public Object sendAsync(Message message, ResolverListener resolverListener) {
        Resolution resolution = new Resolution(this, message);
        resolution.startAsync(resolverListener);
        return resolution;
    }

    @Override // org.xbill.DNS.Resolver
    public void setTimeout(int i2, int i3) {
        for (int i4 = 0; i4 < this.resolvers.size(); i4++) {
            ((Resolver) this.resolvers.get(i4)).setTimeout(i2, i3);
        }
    }

    @Override // org.xbill.DNS.Resolver
    public void setTimeout(int i2) {
        setTimeout(i2, 0);
    }
}
