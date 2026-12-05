package coil.request;

import coil.size.Precision;
import coil.size.Scale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil.size.g f13329a;
    public final Scale b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final coil.transition.e f13330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Precision f13331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f13332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CachePolicy f13333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CachePolicy f13334g;

    public c(coil.size.g gVar, Scale scale, coil.transition.e eVar, Precision precision, Boolean bool, CachePolicy cachePolicy, CachePolicy cachePolicy2) {
        this.f13329a = gVar;
        this.b = scale;
        this.f13330c = eVar;
        this.f13331d = precision;
        this.f13332e = bool;
        this.f13333f = cachePolicy;
        this.f13334g = cachePolicy2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f13329a, cVar.f13329a) && this.b == cVar.b && Intrinsics.e(this.f13330c, cVar.f13330c) && this.f13331d == cVar.f13331d && Intrinsics.e(this.f13332e, cVar.f13332e) && this.f13333f == cVar.f13333f && this.f13334g == cVar.f13334g;
    }

    public final int hashCode() {
        coil.size.g gVar = this.f13329a;
        int iHashCode = (gVar == null ? 0 : gVar.hashCode()) * 31;
        Scale scale = this.b;
        int iHashCode2 = (iHashCode + (scale == null ? 0 : scale.hashCode())) * 28629151;
        coil.transition.e eVar = this.f13330c;
        int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Precision precision = this.f13331d;
        int iHashCode4 = (iHashCode3 + (precision == null ? 0 : precision.hashCode())) * 961;
        Boolean bool = this.f13332e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 961;
        CachePolicy cachePolicy = this.f13333f;
        int iHashCode6 = (iHashCode5 + (cachePolicy == null ? 0 : cachePolicy.hashCode())) * 31;
        CachePolicy cachePolicy2 = this.f13334g;
        return (iHashCode6 + (cachePolicy2 != null ? cachePolicy2.hashCode() : 0)) * 31;
    }
}
