package androidx.camera.core.internal;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.camera.core.processing.n;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements androidx.core.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1658a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1659c;

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f1658a = i2;
        this.b = obj;
        this.f1659c = obj2;
    }

    @Override // androidx.core.util.a
    public final void accept(Object obj) {
        int i2 = this.f1658a;
        Object obj2 = this.f1659c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ((Surface) obj3).release();
                ((SurfaceTexture) obj2).release();
                break;
            case 1:
                androidx.camera.core.processing.d dVar = (androidx.camera.core.processing.d) obj3;
                n nVar = (n) obj2;
                nVar.close();
                Surface surface = (Surface) dVar.f1774h.remove(nVar);
                if (surface != null) {
                    androidx.camera.core.processing.f fVar = dVar.f1768a;
                    androidx.camera.core.processing.util.h.d(fVar.f1779a, true);
                    androidx.camera.core.processing.util.h.c(fVar.f1780c);
                    fVar.i(surface, true);
                }
                break;
            default:
                androidx.camera.core.processing.concurrent.e eVar = (androidx.camera.core.processing.concurrent.e) obj3;
                n nVar2 = (n) obj2;
                nVar2.close();
                Surface surface2 = (Surface) eVar.f1759h.remove(nVar2);
                if (surface2 != null) {
                    androidx.camera.core.processing.concurrent.c cVar = eVar.f1753a;
                    androidx.camera.core.processing.util.h.d(cVar.f1779a, true);
                    androidx.camera.core.processing.util.h.c(cVar.f1780c);
                    cVar.i(surface2, true);
                }
                break;
        }
    }
}
