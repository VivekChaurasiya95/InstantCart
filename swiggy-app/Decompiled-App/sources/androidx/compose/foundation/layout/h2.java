package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h2 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3578a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3582f;

    public /* synthetic */ h2(d3 d3Var, int i2, androidx.compose.ui.layout.t1 t1Var, int i3, androidx.compose.ui.layout.b1 b1Var) {
        this.f3580d = d3Var;
        this.b = i2;
        this.f3581e = t1Var;
        this.f3579c = i3;
        this.f3582f = b1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f3578a;
        Object obj2 = this.f3582f;
        Object obj3 = this.f3581e;
        Object obj4 = this.f3580d;
        switch (i2) {
            case 0:
                androidx.compose.ui.layout.t1[] t1VarArr = (androidx.compose.ui.layout.t1[]) obj4;
                i2 i2Var = (i2) obj3;
                int[] iArr = (int[]) obj2;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                int length = t1VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    androidx.compose.ui.layout.t1 t1Var = t1VarArr[i3];
                    int i5 = i4 + 1;
                    t1Var.getClass();
                    Object objM = t1Var.m();
                    f2 f2Var = objM instanceof f2 ? (f2) objM : null;
                    k kVar = f2Var != null ? f2Var.f3568c : null;
                    int i6 = this.b;
                    s1Var.f(t1Var, iArr[i4], kVar != null ? kVar.e(i6, t1Var.b, LayoutDirection.Ltr, t1Var, this.f3579c) : i2Var.b.a(t1Var.b, i6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i3++;
                    i4 = i5;
                }
                break;
            default:
                androidx.compose.ui.layout.t1 t1Var2 = (androidx.compose.ui.layout.t1) obj3;
                androidx.compose.ui.layout.s1.i((androidx.compose.ui.layout.s1) obj, t1Var2, ((androidx.compose.ui.unit.k) ((d3) obj4).q.invoke(new androidx.compose.ui.unit.m((((long) (this.b - t1Var2.f7711a)) << 32) | (((long) (this.f3579c - t1Var2.b)) & 4294967295L)), ((androidx.compose.ui.layout.b1) obj2).getLayoutDirection())).f8732a);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h2(androidx.compose.ui.layout.t1[] t1VarArr, i2 i2Var, int i2, int i3, int[] iArr) {
        this.f3580d = t1VarArr;
        this.f3581e = i2Var;
        this.b = i2;
        this.f3579c = i3;
        this.f3582f = iArr;
    }
}
