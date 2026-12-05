package in.swiggy.address.v5.ui;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f29069a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.address.ui.map.data.b f29070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SnapMode f29071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.address.v5.ui.map.data.a f29072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f29073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f29074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.swiggylynx.utils.f f29076i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f29077j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f29078k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f29079l;

    public m(in.swiggy.koordinates.core.e eVar, float f2, in.swiggy.address.ui.map.data.b bVar, SnapMode snapMode, in.swiggy.address.v5.ui.map.data.a aVar, float f3, k kVar, boolean z, in.swiggy.android.swiggylynx.utils.f fVar, boolean z2, boolean z3, boolean z4) {
        eVar.getClass();
        snapMode.getClass();
        fVar.getClass();
        this.f29069a = eVar;
        this.b = f2;
        this.f29070c = bVar;
        this.f29071d = snapMode;
        this.f29072e = aVar;
        this.f29073f = f3;
        this.f29074g = kVar;
        this.f29075h = z;
        this.f29076i = fVar;
        this.f29077j = z2;
        this.f29078k = z3;
        this.f29079l = z4;
    }

    public static m a(m mVar, in.swiggy.koordinates.core.e eVar, in.swiggy.address.ui.map.data.b bVar, SnapMode snapMode, in.swiggy.address.v5.ui.map.data.a aVar, float f2, k kVar, boolean z, in.swiggy.android.swiggylynx.utils.f fVar, int i2) {
        in.swiggy.koordinates.core.e eVar2 = (i2 & 1) != 0 ? mVar.f29069a : eVar;
        float f3 = mVar.b;
        in.swiggy.address.ui.map.data.b bVar2 = (i2 & 4) != 0 ? mVar.f29070c : bVar;
        SnapMode snapMode2 = (i2 & 8) != 0 ? mVar.f29071d : snapMode;
        in.swiggy.address.v5.ui.map.data.a aVar2 = (i2 & 16) != 0 ? mVar.f29072e : aVar;
        float f4 = (i2 & 32) != 0 ? mVar.f29073f : f2;
        k kVar2 = (i2 & 64) != 0 ? mVar.f29074g : kVar;
        boolean z2 = (i2 & 128) != 0 ? mVar.f29075h : z;
        in.swiggy.android.swiggylynx.utils.f fVar2 = (i2 & 256) != 0 ? mVar.f29076i : fVar;
        boolean z3 = (i2 & 512) != 0 ? mVar.f29077j : false;
        boolean z4 = mVar.f29078k;
        boolean z5 = mVar.f29079l;
        mVar.getClass();
        eVar2.getClass();
        snapMode2.getClass();
        fVar2.getClass();
        return new m(eVar2, f3, bVar2, snapMode2, aVar2, f4, kVar2, z2, fVar2, z3, z4, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f29069a, mVar.f29069a) && Float.compare(this.b, mVar.b) == 0 && Intrinsics.e(this.f29070c, mVar.f29070c) && this.f29071d == mVar.f29071d && this.f29072e.equals(mVar.f29072e) && Float.compare(this.f29073f, mVar.f29073f) == 0 && this.f29074g.equals(mVar.f29074g) && this.f29075h == mVar.f29075h && Intrinsics.e(this.f29076i, mVar.f29076i) && this.f29077j == mVar.f29077j && this.f29078k == mVar.f29078k && this.f29079l == mVar.f29079l;
    }

    public final int hashCode() {
        int iC = a1.c(this.b, this.f29069a.hashCode() * 31, 31);
        in.swiggy.address.ui.map.data.b bVar = this.f29070c;
        return Boolean.hashCode(this.f29079l) + w.c(w.c((this.f29076i.hashCode() + w.c((this.f29074g.hashCode() + a1.c(this.f29073f, (this.f29072e.hashCode() + ((this.f29071d.hashCode() + ((iC + (bVar == null ? 0 : bVar.hashCode())) * 31)) * 31)) * 31, 31)) * 31, 31, this.f29075h)) * 31, 31, this.f29077j), 31, this.f29078k);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapScreenState(latLng=");
        sb.append(this.f29069a);
        sb.append(", initZoomLevel=");
        sb.append(this.b);
        sb.append(", polygonConfigData=");
        sb.append(this.f29070c);
        sb.append(", snapMode=");
        sb.append(this.f29071d);
        sb.append(", gpsLocationState=");
        sb.append(this.f29072e);
        sb.append(", zoomLevel=");
        sb.append(this.f29073f);
        sb.append(", infoCardState=");
        sb.append(this.f29074g);
        sb.append(", animateToLocation=");
        sb.append(this.f29075h);
        sb.append(", searchBarState=");
        sb.append(this.f29076i);
        sb.append(", interactionEnabled=");
        sb.append(this.f29077j);
        sb.append(", isBuildingEnabled=");
        return com.appsflyer.internal.k.k(sb, this.f29078k, ", isPoiLabellingTestVariant=", this.f29079l, ")");
    }
}
