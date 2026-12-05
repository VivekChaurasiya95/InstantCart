package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5538a;
    public final /* synthetic */ androidx.compose.ui.layout.t1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.layout.t1 f5540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5541e;

    public /* synthetic */ e(androidx.compose.ui.layout.t1 t1Var, int i2, androidx.compose.ui.layout.t1 t1Var2, int i3, int i4) {
        this.f5538a = i4;
        this.b = t1Var;
        this.f5539c = i2;
        this.f5540d = t1Var2;
        this.f5541e = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5538a;
        int i3 = this.f5541e;
        androidx.compose.ui.layout.t1 t1Var = this.f5540d;
        int i4 = this.f5539c;
        androidx.compose.ui.layout.t1 t1Var2 = this.b;
        androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
        switch (i2) {
            case 0:
                if (t1Var2 != null) {
                    s1Var.f(t1Var2, 0, i4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                if (t1Var != null) {
                    s1Var.f(t1Var, 0, i3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                break;
            default:
                s1Var.getClass();
                androidx.compose.ui.layout.s1.k(s1Var, t1Var2, 0, i4);
                androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, i3);
                break;
        }
        return Unit.f87273a;
    }
}
