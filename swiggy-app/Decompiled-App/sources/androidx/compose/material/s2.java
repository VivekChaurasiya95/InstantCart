package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s2 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5973a;
    public final /* synthetic */ androidx.compose.ui.layout.t1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5974c;

    public /* synthetic */ s2(int i2, int i3, androidx.compose.ui.layout.t1 t1Var) {
        this.f5973a = i3;
        this.b = t1Var;
        this.f5974c = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5973a;
        int i3 = this.f5974c;
        androidx.compose.ui.layout.t1 t1Var = this.b;
        androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
        switch (i2) {
            case 0:
                s1Var.f(t1Var, 0, -i3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            case 1:
                s1Var.getClass();
                androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, i3);
                break;
            case 2:
                s1Var.getClass();
                s1Var.f(t1Var, 0, i3 - t1Var.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            case 3:
                s1Var.getClass();
                androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, i3);
                break;
            case 4:
                s1Var.getClass();
                androidx.compose.ui.layout.s1.k(s1Var, t1Var, -i3, 0);
                break;
            case 5:
                s1Var.getClass();
                androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, i3);
                break;
            default:
                s1Var.getClass();
                if (t1Var != null) {
                    androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, i3 - t1Var.b);
                }
                break;
        }
        return Unit.f87273a;
    }
}
