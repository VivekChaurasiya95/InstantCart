package in.swiggy.android.commonapp.search.compose.result;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31560a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31561c;

    public /* synthetic */ h(int i2, Object obj, Object obj2) {
        this.f31560a = i2;
        this.b = obj;
        this.f31561c = obj2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        int i2 = this.f31560a;
        Object obj = this.f31561c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                i iVar = (i) obj2;
                if (iVar.f31567a == ((in.swiggy.android.commonapp.navigator.d) obj)) {
                    iVar.f31567a = null;
                }
                break;
            case 1:
                in.swiggy.android.commonapp.search.compose.result.overlays.f fVar = (in.swiggy.android.commonapp.search.compose.result.overlays.f) obj2;
                if (fVar.f31622g == ((in.swiggy.android.accounts.fragmentservices.impl.e) obj)) {
                    fVar.a(true);
                    fVar.f31622g = null;
                }
                break;
            default:
                in.swiggy.android.accounts.fragmentservices.impl.e eVar = (in.swiggy.android.accounts.fragmentservices.impl.e) obj2;
                in.swiggy.android.commonapp.search.compose.result.veg.b bVar = (in.swiggy.android.commonapp.search.compose.result.veg.b) obj;
                AutoCloseable autoCloseable = (in.swiggy.android.commonapp.search.compose.result.veg.c) eVar.f29600e;
                if (autoCloseable != null) {
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else if (!(autoCloseable instanceof ExecutorService)) {
                        kotlinx.io.a.w();
                    } else {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
                eVar.f29600e = null;
                if (bVar.f31703c == eVar) {
                    bVar.f31703c = null;
                }
                break;
        }
    }
}
