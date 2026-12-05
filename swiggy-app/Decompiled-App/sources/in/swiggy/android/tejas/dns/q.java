package in.swiggy.android.tejas.dns;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.xbill.DNS.Message;
import org.xbill.DNS.Resolver;
import org.xbill.DNS.ResolverListener;
import org.xbill.DNS.SimpleResolver;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements Resolver {
    private kotlin.jvm.functions.c logger;
    private List resolvers;
    private int retries;

    public q(Resolver[] resolverArr, kotlin.jvm.functions.c cVar) {
        ArrayList arrayList = new ArrayList();
        this.resolvers = arrayList;
        this.retries = 3;
        this.logger = cVar;
        arrayList.addAll(Arrays.asList(resolverArr));
    }

    @Override // org.xbill.DNS.Resolver
    public final Message send(Message message) throws IOException {
        p pVar = new p(this, message, this.logger);
        try {
            int[] iArr = pVar.sent;
            iArr[0] = iArr[0] + 1;
            pVar.outstanding++;
            pVar.inprogress[0] = new Object();
            Message messageSend = pVar.resolvers[0].send(pVar.query);
            if (!(pVar.resolvers[0] instanceof SimpleResolver)) {
                return messageSend;
            }
            pVar.logger.invoke(Integer.valueOf(messageSend.getRcode()), ((SimpleResolver) pVar.resolvers[0]).getAddress().getHostString(), Integer.valueOf(pVar.sent[0]));
            return messageSend;
        } catch (Exception e2) {
            pVar.handleException(pVar.inprogress[0], e2);
            synchronized (pVar) {
                while (!pVar.done) {
                    try {
                        pVar.wait();
                    } catch (InterruptedException unused) {
                    }
                }
                Message message2 = pVar.response;
                if (message2 != null) {
                    return message2;
                }
                Throwable th = pVar.thrown;
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                if (th instanceof Error) {
                    throw ((Error) th);
                }
                defpackage.e.f("ExtendedResolver failure");
                return null;
            }
        }
    }

    @Override // org.xbill.DNS.Resolver
    public final Object sendAsync(Message message, ResolverListener resolverListener) {
        p pVar = new p(this, message, this.logger);
        pVar.listener = resolverListener;
        pVar.a(0);
        return pVar;
    }

    @Override // org.xbill.DNS.Resolver
    public final void setTimeout(int i2, int i3) {
        for (int i4 = 0; i4 < this.resolvers.size(); i4++) {
            ((Resolver) this.resolvers.get(i4)).setTimeout(i2, i3);
        }
    }

    @Override // org.xbill.DNS.Resolver
    public final void setTimeout(int i2) {
        setTimeout(i2, 0);
    }
}
