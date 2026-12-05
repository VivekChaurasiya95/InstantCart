package in.swiggy.android.commonapp_kit.feature.header;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.b f31835a;
    public final in.swiggy.android.tejas.feature.header.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.a f31836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31837d;

    public c(in.swiggy.android.tejas.feature.header.model.b bVar, in.swiggy.android.tejas.feature.header.model.d dVar, in.swiggy.android.tejas.feature.header.model.a aVar, boolean z) {
        this.f31835a = bVar;
        this.b = dVar;
        this.f31836c = aVar;
        this.f31837d = z;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.header.g
    public final in.swiggy.android.tejas.feature.header.model.a a() {
        return this.f31836c;
    }

    public final in.swiggy.android.tejas.feature.header.model.d b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f31835a.equals(cVar.f31835a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f31836c, cVar.f31836c) && this.f31837d == cVar.f31837d;
    }

    public final int hashCode() {
        int iHashCode = this.f31835a.hashCode() * 31;
        in.swiggy.android.tejas.feature.header.model.d dVar = this.b;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.header.model.a aVar = this.f31836c;
        return Boolean.hashCode(this.f31837d) + ((iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ElongatedActive(elongatedLogo=" + this.f31835a + ", pmm=" + this.b + ", account=" + this.f31836c + ", skipAnimation=" + this.f31837d + ")";
    }
}
