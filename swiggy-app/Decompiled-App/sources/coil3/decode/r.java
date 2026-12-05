package coil3.decode;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.sync.f f13558a;

    public r(kotlinx.coroutines.sync.f fVar) {
        this.f13558a = fVar;
    }

    @Override // coil3.decode.h
    public final i a(coil3.fetch.k kVar, coil3.request.l lVar) {
        ImageDecoder.Source sourceT;
        Bitmap.Config configA = coil3.request.h.a(lVar);
        if ((configA == Bitmap.Config.ARGB_8888 || configA == Bitmap.Config.HARDWARE) && (sourceT = androidx.camera.camera2.internal.compat.a.t(kVar.f13604a, lVar)) != null) {
            return new t(sourceT, kVar.f13604a, lVar, this.f13558a);
        }
        return null;
    }
}
