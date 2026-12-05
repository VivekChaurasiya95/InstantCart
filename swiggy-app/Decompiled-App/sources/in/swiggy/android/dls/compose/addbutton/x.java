package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.z2;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class x implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44182a;
    public final /* synthetic */ in.swiggy.android.dls.addbutton.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f44184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Haptic f44185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f44186f;

    public /* synthetic */ x(in.swiggy.android.dls.addbutton.g gVar, int i2, androidx.compose.ui.q qVar, Haptic haptic, String str, int i3) {
        this.f44182a = i3;
        this.b = gVar;
        this.f44183c = i2;
        this.f44184d = qVar;
        this.f44185e = haptic;
        this.f44186f = str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44182a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var = (i0) mVar;
                    if (i0Var.I()) {
                        i0Var.c0();
                    } else {
                        n.e(this.b, kotlin.ranges.r.d(this.f44183c, 0, 9999), this.f44184d, this.f44185e, this.f44186f, mVar, 0);
                    }
                } else {
                    n.e(this.b, kotlin.ranges.r.d(this.f44183c, 0, 9999), this.f44184d, this.f44185e, this.f44186f, mVar, 0);
                }
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.I()) {
                        i0Var2.c0();
                    } else {
                        z2 z2Var = in.swiggy.android.dls.compose.theme.v.f44894a;
                        in.swiggy.android.dls.addbutton.g gVar = this.b;
                        androidx.compose.runtime.j.a(z2Var.a(Boolean.valueOf(n.p(gVar))), androidx.compose.runtime.internal.g.d(-1510094878, new x(gVar, this.f44183c, this.f44184d, this.f44185e, this.f44186f, 0), mVar2), mVar2, 56);
                    }
                } else {
                    z2 z2Var2 = in.swiggy.android.dls.compose.theme.v.f44894a;
                    in.swiggy.android.dls.addbutton.g gVar2 = this.b;
                    androidx.compose.runtime.j.a(z2Var2.a(Boolean.valueOf(n.p(gVar2))), androidx.compose.runtime.internal.g.d(-1510094878, new x(gVar2, this.f44183c, this.f44184d, this.f44185e, this.f44186f, 0), mVar2), mVar2, 56);
                }
                break;
        }
        return Unit.f87273a;
    }
}
