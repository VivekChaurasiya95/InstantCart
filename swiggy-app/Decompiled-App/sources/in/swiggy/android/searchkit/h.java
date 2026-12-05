package in.swiggy.android.searchkit;

import defpackage.w;
import in.swiggy.android.tejas.feature.home.model.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f63584a;
    public final in.swiggy.android.tejas.feature.listing.facets.model.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.b f63585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.navigation.model.d f63586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f63587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f63588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.b f63589g;

    public h(ArrayList arrayList, in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.tejas.feature.listing.facets.model.b bVar2, in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, m mVar, boolean z, in.swiggy.android.tejas.feature.home.model.b bVar3) {
        this.f63584a = arrayList;
        this.b = bVar;
        this.f63585c = bVar2;
        this.f63586d = dVar;
        this.f63587e = mVar;
        this.f63588f = z;
        this.f63589g = bVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f63584a, hVar.f63584a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f63585c, hVar.f63585c) && Intrinsics.e(this.f63586d, hVar.f63586d) && Intrinsics.e(this.f63587e, hVar.f63587e) && this.f63588f == hVar.f63588f && Intrinsics.e(this.f63589g, hVar.f63589g);
    }

    public final int hashCode() {
        int iHashCode = this.f63584a.hashCode() * 31;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.b;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = this.f63585c;
        int iHashCode3 = (iHashCode2 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = this.f63586d;
        int iHashCode4 = (iHashCode3 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        m mVar = this.f63587e;
        int iC = w.c((iHashCode4 + (mVar == null ? 0 : mVar.hashCode())) * 31, 31, this.f63588f);
        in.swiggy.android.tejas.feature.home.model.b bVar3 = this.f63589g;
        return iC + (bVar3 != null ? bVar3.hashCode() : 0);
    }

    public final String toString() {
        return "SearchResultHolder(searchItems=" + this.f63584a + ", facetEntity=" + this.b + ", facetEntitySecondary=" + this.f63585c + ", navigationEntity=" + this.f63586d + ", paginationData=" + this.f63587e + ", isFirstAPICall=" + this.f63588f + ", backToTop=" + this.f63589g + ")";
    }

    public /* synthetic */ h(ArrayList arrayList, in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.tejas.feature.listing.facets.model.b bVar2, in.swiggy.android.tejas.feature.listing.navigation.model.d dVar) {
        this(arrayList, bVar, bVar2, dVar, null, true, null);
    }
}
