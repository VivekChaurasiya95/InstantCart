package in.swiggy.android.tejas.feature.listing.navigation.model;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final List<b> categories;
    private final boolean hideTabs;

    @NotNull
    private final Map<String, String> metaMap;

    @NotNull
    private final NavigationViewType navigationViewType;

    @NotNull
    private final List<TabEntity> tabs;

    public c(ArrayList arrayList, ArrayList arrayList2, boolean z, Map map, NavigationViewType navigationViewType) {
        map.getClass();
        navigationViewType.getClass();
        this.tabs = arrayList;
        this.categories = arrayList2;
        this.hideTabs = z;
        this.metaMap = map;
        this.navigationViewType = navigationViewType;
    }

    public final List a() {
        return this.categories;
    }

    public final boolean b() {
        return this.hideTabs;
    }

    public final Map c() {
        return this.metaMap;
    }

    public final NavigationViewType d() {
        return this.navigationViewType;
    }

    public final List e() {
        return this.tabs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.tabs, cVar.tabs) && Intrinsics.e(this.categories, cVar.categories) && this.hideTabs == cVar.hideTabs && Intrinsics.e(this.metaMap, cVar.metaMap) && this.navigationViewType == cVar.navigationViewType;
    }

    public final int hashCode() {
        return this.navigationViewType.hashCode() + androidx.activity.a.d(this.metaMap, w.c(l.d(this.tabs.hashCode() * 31, 31, this.categories), 31, this.hideTabs), 31);
    }

    public final String toString() {
        List<TabEntity> list = this.tabs;
        List<b> list2 = this.categories;
        boolean z = this.hideTabs;
        Map<String, String> map = this.metaMap;
        NavigationViewType navigationViewType = this.navigationViewType;
        StringBuilder sbN = k.n(list, list2, "Navigation(tabs=", ", categories=", ", hideTabs=");
        sbN.append(z);
        sbN.append(", metaMap=");
        sbN.append(map);
        sbN.append(", navigationViewType=");
        sbN.append(navigationViewType);
        sbN.append(")");
        return sbN.toString();
    }
}
