package in.swiggy.android.feature.dbbpopup.datamodel;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInfoV2 f48319a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.dbbpopup.provider.a f48321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f48322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.feature.dbbpopup.provider.b f48323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f f48324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f48325h;

    public f(TextInfoV2 textInfoV2, h hVar, String str, in.swiggy.android.feature.dbbpopup.provider.a aVar, long j2, in.swiggy.android.feature.dbbpopup.provider.b bVar, in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f fVar, c cVar) {
        this.f48319a = textInfoV2;
        this.b = hVar;
        this.f48320c = str;
        this.f48321d = aVar;
        this.f48322e = j2;
        this.f48323f = bVar;
        this.f48324g = fVar;
        this.f48325h = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f48319a.equals(fVar.f48319a) && this.b.equals(fVar.b) && this.f48320c.equals(fVar.f48320c) && this.f48321d == fVar.f48321d && this.f48322e == fVar.f48322e && this.f48323f == fVar.f48323f && Intrinsics.e(this.f48324g, fVar.f48324g) && Intrinsics.e(this.f48325h, fVar.f48325h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f48323f.hashCode() + l.c((this.f48321d.hashCode() + w.b((this.b.hashCode() + (this.f48319a.hashCode() * 31)) * 31, 31, this.f48320c)) * 31, 31, this.f48322e)) * 31;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f fVar = this.f48324g;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        c cVar = this.f48325h;
        return iHashCode2 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "FYIInfo(text=" + this.f48319a + ", startImage=" + this.b + ", bgImageId=" + this.f48320c + ", onClose=" + this.f48321d + ", autoCloseTimeInSeconds=" + this.f48322e + ", onVisible=" + this.f48323f + ", shimmer=" + this.f48324g + ", closeIconConfig=" + this.f48325h + ")";
    }
}
