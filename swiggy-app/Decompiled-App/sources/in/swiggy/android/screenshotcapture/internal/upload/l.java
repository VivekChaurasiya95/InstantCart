package in.swiggy.android.screenshotcapture.internal.upload;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63298a;
    public final /* synthetic */ n b;

    public /* synthetic */ l(n nVar, int i2) {
        this.f63298a = i2;
        this.b = nVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f63298a;
        n nVar = this.b;
        switch (i2) {
            case 0:
                kotlinx.coroutines.n.w(in.swiggy.android.commons.utils.f.a(), null, null, new ScreenshotFlushManager$1$1(nVar, null), 3);
                return Unit.f87273a;
            default:
                synchronized (nVar.f63306h) {
                    try {
                        u1 u1Var = nVar.f63307i;
                        if (u1Var != null) {
                            if (!u1Var.a()) {
                                u1Var = null;
                            }
                            if (u1Var != null) {
                                u1Var.e(null);
                            }
                        }
                        nVar.f63307i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                kotlinx.coroutines.n.w(in.swiggy.android.commons.utils.f.a(), null, null, new ScreenshotFlushManager$onAppBackgrounded$1(nVar, null), 3);
                return Unit.f87273a;
        }
    }
}
