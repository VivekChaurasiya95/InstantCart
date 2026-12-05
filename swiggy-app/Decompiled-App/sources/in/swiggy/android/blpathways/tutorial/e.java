package in.swiggy.android.blpathways.tutorial;

import androidx.databinding.m;
import androidx.databinding.n;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.blpathways.viewmodel.f f30625a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f30626c;

    public e(in.swiggy.android.blpathways.viewmodel.f fVar, g gVar, int i2) {
        this.f30625a = fVar;
        this.b = gVar;
        this.f30626c = i2;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        nVar.getClass();
        if (this.f30625a.w.b) {
            g gVar = this.b;
            gVar.setVisibility(0);
            gVar.post(new androidx.camera.camera2.internal.m(gVar, this.f30626c, 5));
        }
    }
}
