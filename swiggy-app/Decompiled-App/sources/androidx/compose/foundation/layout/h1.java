package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3575a;
    public final /* synthetic */ androidx.compose.ui.layout.t1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3577d;

    public /* synthetic */ h1(int i2, int i3, androidx.compose.ui.layout.t1 t1Var) {
        this.f3575a = 2;
        this.f3576c = i2;
        this.b = t1Var;
        this.f3577d = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f3575a;
        int i3 = this.f3577d;
        androidx.compose.ui.layout.t1 t1Var = this.b;
        int i4 = this.f3576c;
        androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
        switch (i2) {
            case 0:
                s1Var.f(t1Var, i4, i3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            case 1:
                s1Var.f(t1Var, i4, i3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            default:
                s1Var.f(t1Var, kotlin.math.c.b((i4 - t1Var.f7711a) / 2.0f), kotlin.math.c.b((i3 - t1Var.b) / 2.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h1(androidx.compose.ui.layout.t1 t1Var, int i2, int i3, int i4) {
        this.f3575a = i4;
        this.b = t1Var;
        this.f3576c = i2;
        this.f3577d = i3;
    }
}
