package in.swiggy.android.commonapp_kit.feature.header;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.b f31838a;
    public final in.swiggy.android.tejas.feature.header.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.a f31839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31840d;

    public d(in.swiggy.android.tejas.feature.header.model.b bVar, in.swiggy.android.tejas.feature.header.model.d dVar, in.swiggy.android.tejas.feature.header.model.a aVar, boolean z) {
        this.f31838a = bVar;
        this.b = dVar;
        this.f31839c = aVar;
        this.f31840d = z;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.header.g
    public final in.swiggy.android.tejas.feature.header.model.a a() {
        return this.f31839c;
    }

    public final in.swiggy.android.tejas.feature.header.model.d b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f31838a.equals(dVar.f31838a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f31839c, dVar.f31839c) && this.f31840d == dVar.f31840d;
    }

    public final int hashCode() {
        int iHashCode = this.f31838a.hashCode() * 31;
        in.swiggy.android.tejas.feature.header.model.d dVar = this.b;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.header.model.a aVar = this.f31839c;
        return Boolean.hashCode(this.f31840d) + ((iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LogoActive(elongatedLogo=" + this.f31838a + ", pmm=" + this.b + ", account=" + this.f31839c + ", skipAnimation=" + this.f31840d + ")";
    }
}
