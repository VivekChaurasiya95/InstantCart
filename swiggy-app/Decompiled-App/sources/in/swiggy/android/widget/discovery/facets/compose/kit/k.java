package in.swiggy.android.widget.discovery.facets.compose.kit;

import androidx.appcompat.widget.a1;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryFacetsRowType f70684a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f70685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f70687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FilterUiSize f70688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Float f70689g;

    public k(DiscoveryFacetsRowType discoveryFacetsRowType, List list, j jVar, float f2, p0 p0Var, FilterUiSize filterUiSize, Float f3) {
        discoveryFacetsRowType.getClass();
        list.getClass();
        filterUiSize.getClass();
        this.f70684a = discoveryFacetsRowType;
        this.b = list;
        this.f70685c = jVar;
        this.f70686d = f2;
        this.f70687e = p0Var;
        this.f70688f = filterUiSize;
        this.f70689g = f3;
    }

    public static k a(k kVar, ArrayList arrayList, e0 e0Var, int i2) {
        DiscoveryFacetsRowType discoveryFacetsRowType = kVar.f70684a;
        List list = arrayList;
        if ((i2 & 2) != 0) {
            list = kVar.b;
        }
        List list2 = list;
        j jVar = kVar.f70685c;
        float f2 = kVar.f70686d;
        p0 p0Var = e0Var;
        if ((i2 & 16) != 0) {
            p0Var = kVar.f70687e;
        }
        FilterUiSize filterUiSize = kVar.f70688f;
        Float f3 = kVar.f70689g;
        kVar.getClass();
        discoveryFacetsRowType.getClass();
        list2.getClass();
        jVar.getClass();
        filterUiSize.getClass();
        return new k(discoveryFacetsRowType, list2, jVar, f2, p0Var, filterUiSize, f3);
    }

    public final p0 b() {
        return this.f70687e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f70684a == kVar.f70684a && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f70685c, kVar.f70685c) && Float.compare(this.f70686d, kVar.f70686d) == 0 && Intrinsics.e(this.f70687e, kVar.f70687e) && this.f70688f == kVar.f70688f && Intrinsics.e(this.f70689g, kVar.f70689g);
    }

    public final int hashCode() {
        int iC = a1.c(this.f70686d, (this.f70685c.hashCode() + androidx.camera.camera2.internal.l.d(this.f70684a.hashCode() * 31, 31, this.b)) * 31, 31);
        p0 p0Var = this.f70687e;
        int iHashCode = (this.f70688f.hashCode() + ((iC + (p0Var == null ? 0 : p0Var.hashCode())) * 31)) * 31;
        Float f2 = this.f70689g;
        return iHashCode + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        return "DiscoveryFacetsRowUiModel(type=" + this.f70684a + ", chips=" + this.b + ", padding=" + this.f70685c + ", itemSpacingDp=" + this.f70686d + ", horizontalScrollState=" + this.f70687e + ", filterUiSize=" + this.f70688f + ", minimumHeightDp=" + this.f70689g + ")";
    }

    public /* synthetic */ k(DiscoveryFacetsRowType discoveryFacetsRowType, List list, j jVar, FilterUiSize filterUiSize, Float f2, int i2) {
        this(discoveryFacetsRowType, list, jVar, 8.0f, null, filterUiSize, (i2 & 64) != 0 ? null : f2);
    }
}
