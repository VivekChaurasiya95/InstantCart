package androidx.compose.material;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w3 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6047a = 1;
    public final /* synthetic */ androidx.compose.ui.layout.t1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6051f;

    public /* synthetic */ w3(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.t1 t1Var, int i2, int i3, int i4) {
        this.f6051f = b1Var;
        this.b = t1Var;
        this.f6048c = i2;
        this.f6049d = i3;
        this.f6050e = i4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f6047a;
        int i3 = this.f6050e;
        int i4 = this.f6049d;
        int i5 = this.f6048c;
        androidx.compose.ui.layout.t1 t1Var = this.b;
        Object obj2 = this.f6051f;
        switch (i2) {
            case 0:
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                androidx.compose.ui.layout.s1.k(s1Var, t1Var, 0, i5);
                androidx.compose.ui.layout.s1.k(s1Var, (androidx.compose.ui.layout.t1) obj2, i4, i3);
                break;
            default:
                androidx.compose.ui.layout.s1 s1Var2 = (androidx.compose.ui.layout.s1) obj;
                s1Var2.getClass();
                if (((androidx.compose.ui.layout.b1) obj2).getLayoutDirection() == LayoutDirection.Ltr) {
                    s1Var2.f(t1Var, i5, i4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                } else {
                    s1Var2.f(t1Var, i3, i4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ w3(androidx.compose.ui.layout.t1 t1Var, int i2, androidx.compose.ui.layout.t1 t1Var2, int i3, int i4) {
        this.b = t1Var;
        this.f6048c = i2;
        this.f6051f = t1Var2;
        this.f6049d = i3;
        this.f6050e = i4;
    }
}
