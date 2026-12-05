package in.swiggy.android.composer.feature.referral.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38392a = 1;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f38393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f38394d;

    public /* synthetic */ d0(float f2, int i2, Function0 function0) {
        this.b = f2;
        this.f38393c = function0;
        this.f38394d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38392a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                e.q(this.f38394d, this.f38393c, this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                c.a(this.b, this.f38393c, mVar, androidx.compose.runtime.j.t(this.f38394d | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d0(int i2, Function0 function0, float f2, int i3) {
        this.f38394d = i2;
        this.f38393c = function0;
        this.b = f2;
    }
}
