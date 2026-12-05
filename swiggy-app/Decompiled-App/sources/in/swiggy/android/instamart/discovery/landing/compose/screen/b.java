package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53631a;
    public final /* synthetic */ androidx.compose.ui.q b;

    public /* synthetic */ b(androidx.compose.ui.q qVar, int i2, int i3) {
        this.f53631a = i3;
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f53631a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                d0.c(this.b, mVar, androidx.compose.runtime.j.t(7));
                break;
            default:
                d0.g(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
