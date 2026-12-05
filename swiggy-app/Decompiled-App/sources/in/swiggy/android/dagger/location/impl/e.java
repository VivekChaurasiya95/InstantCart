package in.swiggy.android.dagger.location.impl;

import androidx.appcompat.widget.a1;
import com.swiggy.app.core.deviceid.lib.info.j;
import defpackage.w;
import in.swiggy.koordinates.compass.core.dataModels.i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f39934a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f39935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f39937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f39938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f39939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Float f39940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Float f39941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Float f39942j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f39943k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Boolean f39944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Boolean f39945m;
    public final boolean n;

    public /* synthetic */ e(in.swiggy.koordinates.compass.core.dataModels.f fVar, j jVar, boolean z, String str, d dVar, boolean z2, int i2) {
        this(fVar, true, jVar, z, null, (i2 & 32) != 0 ? null : str, (i2 & 64) != 0 ? null : dVar, null, null, null, null, null, null, z2);
    }

    public final boolean a() {
        return this.n;
    }

    public final String b() {
        return this.f39938f;
    }

    public final boolean c() {
        return this.b;
    }

    public final j d() {
        return this.f39935c;
    }

    public final d e() {
        return this.f39939g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f39934a, eVar.f39934a) && this.b == eVar.b && Intrinsics.e(this.f39935c, eVar.f39935c) && this.f39936d == eVar.f39936d && Intrinsics.e(this.f39937e, eVar.f39937e) && Intrinsics.e(this.f39938f, eVar.f39938f) && Intrinsics.e(this.f39939g, eVar.f39939g) && Intrinsics.e(this.f39940h, eVar.f39940h) && Intrinsics.e(this.f39941i, eVar.f39941i) && Intrinsics.e(this.f39942j, eVar.f39942j) && Intrinsics.e(this.f39943k, eVar.f39943k) && Intrinsics.e(this.f39944l, eVar.f39944l) && Intrinsics.e(this.f39945m, eVar.f39945m) && this.n == eVar.n;
    }

    public final Float f() {
        return this.f39941i;
    }

    public final Float g() {
        return this.f39942j;
    }

    public final Float h() {
        return this.f39940h;
    }

    public final int hashCode() {
        int iC = w.c((this.f39935c.hashCode() + w.c(this.f39934a.hashCode() * 31, 31, this.b)) * 31, 31, this.f39936d);
        Long l2 = this.f39937e;
        int iHashCode = (iC + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.f39938f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        d dVar = this.f39939g;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        Float f2 = this.f39940h;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f39941i;
        int iHashCode5 = (iHashCode4 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f39942j;
        int iHashCode6 = (iHashCode5 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Boolean bool = this.f39943k;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f39944l;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f39945m;
        return Boolean.hashCode(this.n) + ((iHashCode8 + (bool3 != null ? bool3.hashCode() : 0)) * 31);
    }

    public final boolean i() {
        return this.f39936d;
    }

    public final i j() {
        return this.f39934a;
    }

    public final Long k() {
        return this.f39937e;
    }

    public final Boolean l() {
        return this.f39944l;
    }

    public final Boolean m() {
        return this.f39945m;
    }

    public final Boolean n() {
        return this.f39943k;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocationResult(gpsResult=");
        sb.append(this.f39934a);
        sb.append(", cacheHit=");
        sb.append(this.b);
        sb.append(", cacheStrategy=");
        sb.append(this.f39935c);
        sb.append(", forceRefresh=");
        sb.append(this.f39936d);
        sb.append(", parentLoadTime=");
        sb.append(this.f39937e);
        sb.append(", bssid=");
        sb.append(this.f39938f);
        sb.append(", cellTowerKey=");
        sb.append(this.f39939g);
        sb.append(", deltaMetersWifi=");
        sb.append(this.f39940h);
        sb.append(", deltaMetersCellId=");
        sb.append(this.f39941i);
        sb.append(", deltaMetersCellLac=");
        sb.append(this.f39942j);
        sb.append(", wouldHaveCacheHitWifi=");
        a1.z(sb, this.f39943k, ", wouldHaveCacheHitCellId=", this.f39944l, ", wouldHaveCacheHitCellLac=");
        sb.append(this.f39945m);
        sb.append(", ambiguousSavedAddresses=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }

    public e(i iVar, boolean z, j jVar, boolean z2, Long l2, String str, d dVar, Float f2, Float f3, Float f4, Boolean bool, Boolean bool2, Boolean bool3, boolean z3) {
        iVar.getClass();
        this.f39934a = iVar;
        this.b = z;
        this.f39935c = jVar;
        this.f39936d = z2;
        this.f39937e = l2;
        this.f39938f = str;
        this.f39939g = dVar;
        this.f39940h = f2;
        this.f39941i = f3;
        this.f39942j = f4;
        this.f39943k = bool;
        this.f39944l = bool2;
        this.f39945m = bool3;
        this.n = z3;
    }
}
