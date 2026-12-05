package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77031a;
    public final /* synthetic */ u0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f77032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f77033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f77034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f77035f;

    public /* synthetic */ n0(u0 u0Var, v0 v0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f77031a = i3;
        this.b = u0Var;
        this.f77032c = v0Var;
        this.f77033d = yVar;
        this.f77034e = qVar;
        this.f77035f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77031a;
        int i3 = this.f77035f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                this.b.l(this.f77032c, this.f77033d, this.f77034e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                this.b.f(this.f77032c, this.f77033d, this.f77034e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
