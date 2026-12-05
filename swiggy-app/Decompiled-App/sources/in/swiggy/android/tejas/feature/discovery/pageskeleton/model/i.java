package in.swiggy.android.tejas.feature.discovery.pageskeleton.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    @NotNull
    private final Map<DineoutNativeScreenXP, Boolean> dineoutRnStack;

    @NotNull
    private final Map<DineoutScenesXP, Boolean> dineoutScenes;
    private final boolean enableFoodPrefetch;

    @NotNull
    private final Map<String, Boolean> experimentMap;

    @NotNull
    private final Map<InstamartScreenXP, Boolean> imL2Stack;

    @NotNull
    private final Map<InstamartScreenXP, Boolean> imStack;

    @NotNull
    private final String requestId;
    private final List<ListingCardEntity<?>> results;
    private final boolean showSearchBarOnHomePage;

    @NotNull
    private final UxVersion uxVersion;

    public i(List list, UxVersion uxVersion, boolean z, String str, Map map, Map map2, Map map3, Map map4, Map map5, boolean z2) {
        uxVersion.getClass();
        str.getClass();
        map3.getClass();
        this.results = list;
        this.uxVersion = uxVersion;
        this.enableFoodPrefetch = z;
        this.requestId = str;
        this.dineoutRnStack = map;
        this.dineoutScenes = map2;
        this.experimentMap = map3;
        this.imStack = map4;
        this.imL2Stack = map5;
        this.showSearchBarOnHomePage = z2;
    }

    public static i a(i iVar, String str, Map map, boolean z) {
        List<ListingCardEntity<?>> list = iVar.results;
        UxVersion uxVersion = iVar.uxVersion;
        boolean z2 = iVar.enableFoodPrefetch;
        Map<DineoutNativeScreenXP, Boolean> map2 = iVar.dineoutRnStack;
        Map<DineoutScenesXP, Boolean> map3 = iVar.dineoutScenes;
        Map<String, Boolean> map4 = iVar.experimentMap;
        Map<InstamartScreenXP, Boolean> map5 = iVar.imL2Stack;
        uxVersion.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        map5.getClass();
        return new i(list, uxVersion, z2, str, map2, map3, map4, map, map5, z);
    }

    public final Map b() {
        return this.dineoutRnStack;
    }

    public final Map c() {
        return this.dineoutScenes;
    }

    public final Map d() {
        return this.experimentMap;
    }

    public final Map e() {
        return this.imStack;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.results, iVar.results) && this.uxVersion == iVar.uxVersion && this.enableFoodPrefetch == iVar.enableFoodPrefetch && Intrinsics.e(this.requestId, iVar.requestId) && Intrinsics.e(this.dineoutRnStack, iVar.dineoutRnStack) && Intrinsics.e(this.dineoutScenes, iVar.dineoutScenes) && Intrinsics.e(this.experimentMap, iVar.experimentMap) && Intrinsics.e(this.imStack, iVar.imStack) && Intrinsics.e(this.imL2Stack, iVar.imL2Stack) && this.showSearchBarOnHomePage == iVar.showSearchBarOnHomePage;
    }

    public final String f() {
        return this.requestId;
    }

    public final List g() {
        return this.results;
    }

    public final boolean h() {
        return this.showSearchBarOnHomePage;
    }

    public final int hashCode() {
        List<ListingCardEntity<?>> list = this.results;
        return Boolean.hashCode(this.showSearchBarOnHomePage) + androidx.activity.a.d(this.imL2Stack, androidx.activity.a.d(this.imStack, androidx.activity.a.d(this.experimentMap, androidx.activity.a.d(this.dineoutScenes, androidx.activity.a.d(this.dineoutRnStack, w.b(w.c((this.uxVersion.hashCode() + ((list == null ? 0 : list.hashCode()) * 31)) * 31, 31, this.enableFoodPrefetch), 31, this.requestId), 31), 31), 31), 31), 31);
    }

    public final UxVersion i() {
        return this.uxVersion;
    }

    public final String toString() {
        List<ListingCardEntity<?>> list = this.results;
        UxVersion uxVersion = this.uxVersion;
        boolean z = this.enableFoodPrefetch;
        String str = this.requestId;
        Map<DineoutNativeScreenXP, Boolean> map = this.dineoutRnStack;
        Map<DineoutScenesXP, Boolean> map2 = this.dineoutScenes;
        Map<String, Boolean> map3 = this.experimentMap;
        Map<InstamartScreenXP, Boolean> map4 = this.imStack;
        Map<InstamartScreenXP, Boolean> map5 = this.imL2Stack;
        boolean z2 = this.showSearchBarOnHomePage;
        StringBuilder sb = new StringBuilder("PageSkeletonResponse(results=");
        sb.append(list);
        sb.append(", uxVersion=");
        sb.append(uxVersion);
        sb.append(", enableFoodPrefetch=");
        androidx.compose.ui.unit.a.B(sb, z, ", requestId=", str, ", dineoutRnStack=");
        sb.append(map);
        sb.append(", dineoutScenes=");
        sb.append(map2);
        sb.append(", experimentMap=");
        sb.append(map3);
        sb.append(", imStack=");
        sb.append(map4);
        sb.append(", imL2Stack=");
        sb.append(map5);
        sb.append(", showSearchBarOnHomePage=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ i(List list, UxVersion uxVersion, String str, Map map, Map map2, Map map3, Map map4, Map map5, int i2) {
        this(list, uxVersion, false, str, map, map2, map3, map4, map5, true);
    }
}
