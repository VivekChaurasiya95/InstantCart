package in.swiggy.android.feature.collection.navigation;

import android.view.View;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f48134a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f48135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f48136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function2 f48137e;

    public y(List list, View view, HashMap map, AnalyticsData analyticsData, Function2 function2) {
        list.getClass();
        view.getClass();
        map.getClass();
        this.f48134a = list;
        this.b = view;
        this.f48135c = map;
        this.f48136d = analyticsData;
        this.f48137e = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f48134a, yVar.f48134a) && Intrinsics.e(this.b, yVar.b) && Intrinsics.e(this.f48135c, yVar.f48135c) && this.f48136d.equals(yVar.f48136d) && this.f48137e.equals(yVar.f48137e);
    }

    public final int hashCode() {
        return this.f48137e.hashCode() + ((this.f48136d.hashCode() + ((this.f48135c.hashCode() + ((this.b.hashCode() + (this.f48134a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ShowSortPopup(sortItems=" + this.f48134a + ", view=" + this.b + ", selectedFacets=" + this.f48135c + ", analyticsData=" + this.f48136d + ", onSortItemClicked=" + this.f48137e + ")";
    }
}
