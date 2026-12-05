package androidx.camera.core.processing;

import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements androidx.camera.core.impl.utils.futures.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f1797a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.h f1799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.h f1800e;

    public /* synthetic */ k(m mVar, l lVar, int i2, androidx.camera.core.h hVar, androidx.camera.core.h hVar2) {
        this.f1797a = mVar;
        this.b = lVar;
        this.f1798c = i2;
        this.f1799d = hVar;
        this.f1800e = hVar2;
    }

    @Override // androidx.camera.core.impl.utils.futures.a
    public final com.google.common.util.concurrent.j apply(Object obj) {
        l lVar = this.b;
        Surface surface = (Surface) obj;
        m mVar = this.f1797a;
        mVar.getClass();
        surface.getClass();
        try {
            lVar.d();
            n nVar = new n(surface, this.f1798c, mVar.f1806g.f1452a, this.f1799d, this.f1800e);
            nVar.f1821j.addListener(new h(lVar, 1), in.swiggy.android.dodineoutwidgets.di.a.m());
            in.swiggy.android.feature.logout.a.o(lVar.r == null, "Consumer can only be linked once.");
            lVar.r = nVar;
            return androidx.camera.core.impl.utils.futures.k.c(nVar);
        } catch (DeferrableSurface$SurfaceClosedException e2) {
            return new androidx.camera.core.impl.utils.futures.m(e2, 1);
        }
    }
}
