package in.swiggy.android.feature.dbbpopup.datamodel;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f48310a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f48312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextInfoV2 f48313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f48314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.feature.dbbpopup.provider.a f48315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f48316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.feature.dbbpopup.provider.b f48317i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f f48318j;

    public e(in.swiggy.android.dls.imageloading.e eVar, int i2, int i3, in.swiggy.android.dls.imageloading.e eVar2, TextInfoV2 textInfoV2, d dVar, in.swiggy.android.feature.dbbpopup.provider.a aVar, long j2, in.swiggy.android.feature.dbbpopup.provider.b bVar, in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f fVar) {
        this.f48310a = eVar;
        this.b = i2;
        this.f48311c = i3;
        this.f48312d = eVar2;
        this.f48313e = textInfoV2;
        this.f48314f = dVar;
        this.f48315g = aVar;
        this.f48316h = j2;
        this.f48317i = bVar;
        this.f48318j = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f48310a.equals(eVar.f48310a) && this.b == eVar.b && this.f48311c == eVar.f48311c && this.f48312d.equals(eVar.f48312d) && this.f48313e.equals(eVar.f48313e) && Intrinsics.e(this.f48314f, eVar.f48314f) && this.f48315g == eVar.f48315g && this.f48316h == eVar.f48316h && this.f48317i == eVar.f48317i && Intrinsics.e(this.f48318j, eVar.f48318j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f48313e.hashCode() + o6.a(l.b(this.f48311c, l.b(this.b, this.f48310a.hashCode() * 31, 31), 31), 31, this.f48312d)) * 31;
        d dVar = this.f48314f;
        int iHashCode2 = (this.f48317i.hashCode() + l.c((this.f48315g.hashCode() + ((iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31)) * 31, 31, this.f48316h)) * 31;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f fVar = this.f48318j;
        return iHashCode2 + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        return "FYIDataModel(startImageData=" + this.f48310a + ", startImageWidth=" + this.b + ", startImageHeight=" + this.f48311c + ", bgImageData=" + this.f48312d + ", text=" + this.f48313e + ", closeIcon=" + this.f48314f + ", onClose=" + this.f48315g + ", autoCloseTimeInSeconds=" + this.f48316h + ", onVisible=" + this.f48317i + ", shimmer=" + this.f48318j + ")";
    }
}
