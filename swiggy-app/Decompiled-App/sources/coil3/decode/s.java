package coil3.decode;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Size;
import androidx.appcompat.app.d0;
import coil3.size.Precision;
import coil3.size.Scale;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f13559a;
    public final /* synthetic */ Ref$BooleanRef b;

    public s(t tVar, Ref$BooleanRef ref$BooleanRef) {
        this.f13559a = tVar;
        this.b = ref$BooleanRef;
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        Size size = imageInfo.getSize();
        int width = size.getWidth();
        int height = size.getHeight();
        t tVar = this.f13559a;
        coil3.request.l lVar = tVar.f13561c;
        coil3.size.f fVar = lVar.b;
        Scale scale = lVar.f13831c;
        androidx.core.view.accessibility.d dVar = coil3.request.g.b;
        long jI = in.swiggy.android.menu.header.s.i(width, height, fVar, scale, (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.v(lVar, dVar));
        int i2 = (int) (jI >> 32);
        int i3 = (int) (jI & 4294967295L);
        if (width > 0 && height > 0 && (width != i2 || height != i3)) {
            coil3.request.l lVar2 = tVar.f13561c;
            double dJ = in.swiggy.android.menu.header.s.j(width, height, i2, i3, lVar2.f13831c, (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.v(lVar2, dVar));
            boolean z = dJ < 1.0d;
            this.b.f87424a = z;
            if (z || tVar.f13561c.f13832d == Precision.EXACT) {
                imageDecoder.setTargetSize(kotlin.math.c.a(((double) width) * dJ), kotlin.math.c.a(dJ * ((double) height)));
            }
        }
        imageDecoder.setOnPartialImageListener(new q());
        coil3.request.l lVar3 = tVar.f13561c;
        imageDecoder.setAllocator(d0.y(coil3.request.h.a(lVar3)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!((Boolean) in.swiggy.android.feature.home.bookinghud.f.v(lVar3, coil3.request.h.f13827g)).booleanValue() ? 1 : 0);
        androidx.core.view.accessibility.d dVar2 = coil3.request.h.f13823c;
        if (coil.request.f.c(in.swiggy.android.feature.home.bookinghud.f.v(lVar3, dVar2)) != null) {
            imageDecoder.setTargetColorSpace(coil.request.f.c(in.swiggy.android.feature.home.bookinghud.f.v(lVar3, dVar2)));
        }
        imageDecoder.setUnpremultipliedRequired(!((Boolean) in.swiggy.android.feature.home.bookinghud.f.v(lVar3, coil3.request.h.f13824d)).booleanValue());
    }
}
