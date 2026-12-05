package in.swiggy.android.track.v4.data.criticalcomms.model;

import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f66461a;
    public final in.swiggy.android.dls.imageloading.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f66462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f66463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f66464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f66465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Padding f66466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f66467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ThemeColorMode f66468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f66469j;

    public f(in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dls.imageloading.e eVar2, d dVar, y yVar, y yVar2, b bVar, Padding padding, a aVar, ThemeColorMode themeColorMode, d dVar2) {
        themeColorMode.getClass();
        this.f66461a = eVar;
        this.b = eVar2;
        this.f66462c = dVar;
        this.f66463d = yVar;
        this.f66464e = yVar2;
        this.f66465f = bVar;
        this.f66466g = padding;
        this.f66467h = aVar;
        this.f66468i = themeColorMode;
        this.f66469j = dVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f66461a, fVar.f66461a) && Intrinsics.e(this.b, fVar.b) && this.f66462c.equals(fVar.f66462c) && Intrinsics.e(this.f66463d, fVar.f66463d) && Intrinsics.e(this.f66464e, fVar.f66464e) && Intrinsics.e(this.f66465f, fVar.f66465f) && Intrinsics.e(this.f66466g, fVar.f66466g) && Intrinsics.e(this.f66467h, fVar.f66467h) && this.f66468i == fVar.f66468i && Intrinsics.e(this.f66469j, fVar.f66469j);
    }

    public final int hashCode() {
        in.swiggy.android.dls.imageloading.e eVar = this.f66461a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        in.swiggy.android.dls.imageloading.e eVar2 = this.b;
        int iHashCode2 = (this.f66462c.hashCode() + ((iHashCode + (eVar2 == null ? 0 : eVar2.hashCode())) * 31)) * 31;
        y yVar = this.f66463d;
        int iHashCode3 = (iHashCode2 + (yVar == null ? 0 : yVar.hashCode())) * 31;
        y yVar2 = this.f66464e;
        int iHashCode4 = (iHashCode3 + (yVar2 == null ? 0 : yVar2.hashCode())) * 31;
        b bVar = this.f66465f;
        int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        Padding padding = this.f66466g;
        int iHashCode6 = (iHashCode5 + (padding == null ? 0 : padding.hashCode())) * 31;
        a aVar = this.f66467h;
        int iHashCode7 = (this.f66468i.hashCode() + ((iHashCode6 + (aVar == null ? 0 : aVar.hashCode())) * 31)) * 31;
        d dVar = this.f66469j;
        return iHashCode7 + (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        return "TrackCriticalCommsWidgetDataModel(mainImageData=" + this.f66461a + ", overlayImageData=" + this.b + ", textInfo=" + this.f66462c + ", primaryButton=" + this.f66463d + ", secondaryButton=" + this.f66464e + ", footer=" + this.f66465f + ", widgetPadding=" + this.f66466g + ", borderAnimation=" + this.f66467h + ", themeColorMode=" + this.f66468i + ", overlayTextInfo=" + this.f66469j + ")";
    }
}
