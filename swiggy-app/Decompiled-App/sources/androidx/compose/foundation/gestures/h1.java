package androidx.compose.foundation.gestures;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f3359a;
    public final /* synthetic */ i1 b;

    public h1(j1 j1Var, i1 i1Var) {
        this.f3359a = j1Var;
        this.b = i1Var;
    }

    @Override // androidx.compose.foundation.gestures.v0
    public final float a(float f2) {
        float fAbs = Math.abs(f2);
        j1 j1Var = this.f3359a;
        if (fAbs != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && !((Boolean) j1Var.f3380h.invoke()).booleanValue()) {
            throw new FlingCancellationException("The fling animation was cancelled");
        }
        return j1Var.d(j1Var.g(this.b.a(2, j1Var.e(j1Var.h(f2)))));
    }
}
