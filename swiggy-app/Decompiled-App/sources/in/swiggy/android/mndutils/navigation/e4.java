package in.swiggy.android.mndutils.navigation;

import android.view.View;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e4 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f57258a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f57259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f57260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function2 f57261e;

    public e4(List list, View view, HashMap map, AnalyticsData analyticsData, Function2 function2) {
        list.getClass();
        view.getClass();
        map.getClass();
        this.f57258a = list;
        this.b = view;
        this.f57259c = map;
        this.f57260d = analyticsData;
        this.f57261e = function2;
    }

    public final AnalyticsData a() {
        return this.f57260d;
    }

    public final Function2 b() {
        return this.f57261e;
    }

    public final HashMap c() {
        return this.f57259c;
    }

    public final View d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e4)) {
            return false;
        }
        e4 e4Var = (e4) obj;
        return Intrinsics.e(this.f57258a, e4Var.f57258a) && Intrinsics.e(this.b, e4Var.b) && Intrinsics.e(this.f57259c, e4Var.f57259c) && this.f57260d.equals(e4Var.f57260d) && this.f57261e.equals(e4Var.f57261e);
    }

    public final int hashCode() {
        return this.f57261e.hashCode() + ((this.f57260d.hashCode() + ((this.f57259c.hashCode() + ((this.b.hashCode() + (this.f57258a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ShowSortPopup(sortItems=" + this.f57258a + ", view=" + this.b + ", selectedFacets=" + this.f57259c + ", analyticsData=" + this.f57260d + ", onSortItemClicked=" + this.f57261e + ")";
    }
}
