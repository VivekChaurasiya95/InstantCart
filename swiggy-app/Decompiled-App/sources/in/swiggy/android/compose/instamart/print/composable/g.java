package in.swiggy.android.compose.instamart.print.composable;

import in.swiggy.android.compose.screen.host.kc;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33564a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f33565c;

    public /* synthetic */ g(int i2, float f2, float f3, int i3) {
        this.f33564a = i3;
        this.b = f2;
        this.f33565c = f3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33564a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                q.n(this.b, this.f33565c, mVar, androidx.compose.runtime.j.t(55));
                break;
            case 1:
                kc.i(this.b, this.f33565c, mVar, androidx.compose.runtime.j.t(55));
                break;
            default:
                in.swiggy.android.composer.feature.referral.ui.c.n(this.b, this.f33565c, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
