package in.swiggy.android.tejas.dns;

import java.net.UnknownHostException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Lazy;
import kotlin.LazyKt;
import okhttp3.Dns;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m implements Dns {

    @NotNull
    public static final l Companion = new l(0);
    private static final int STAGE_ONE = 1;
    private static final int STAGE_TWO = 2;

    @NotNull
    private final in.swiggy.android.tejas.network.retrofit.utils.d networkConfigUtils;

    @NotNull
    private final Lazy systemDefaultTimeout$delegate;

    public m(in.swiggy.android.tejas.network.retrofit.utils.d dVar) {
        dVar.getClass();
        this.networkConfigUtils = dVar;
        this.systemDefaultTimeout$delegate = LazyKt.lazy(new in.swiggy.android.swiggylytics.eventHandlers.a(this, 1));
    }

    public static long a(m mVar) {
        return mVar.networkConfigUtils.h();
    }

    public abstract void b(f fVar);

    public final List c(String str, boolean z) throws UnknownHostException {
        CompletableFuture completableFutureC = new c(str, DnsServer.SYSTEM, 2, z, new SwiggyBaseDnsParallel$lookupParallel$system$1(this)).c();
        CompletableFuture completableFutureC2 = new c(str, DnsServer.GOOGLE_DNS_RESOLVER, 2, z, new SwiggyBaseDnsParallel$lookupParallel$google$1(this)).c();
        try {
            Object obj = CompletableFuture.anyOf(completableFutureC, completableFutureC2).get();
            List list = obj instanceof List ? (List) obj : null;
            if (list != null) {
                completableFutureC.cancel(true);
                completableFutureC2.cancel(true);
                return list;
            }
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message != null) {
                b(new d(message, 2, z));
            }
        }
        throw new UnknownHostException(str);
    }

    @Override // okhttp3.Dns
    public final List lookup(String str) {
        str.getClass();
        long jLongValue = ((Number) this.systemDefaultTimeout$delegate.getF87262a()).longValue();
        try {
            List list = (List) new c(str, DnsServer.SYSTEM, 1, false, new SwiggyBaseDnsParallel$lookupSystemWithTimeout$system$1(this)).c().get(jLongValue, TimeUnit.MILLISECONDS);
            if (list != null) {
                return list;
            }
        } catch (TimeoutException unused) {
            b(f.a.INSTANCE);
            return c(str, true);
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message != null) {
                b(new d(message, 1, false));
            }
        }
        return c(str, false);
    }
}
