package in.swiggy.android.tejas.feature.listing.facets.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n {
    private AnalyticsData analytics;
    private final boolean defaultSelection;

    @NotNull
    private final String icon;

    @NotNull
    private final String key;
    private final boolean openSort;

    @NotNull
    private final String openSortTitle;
    private boolean selected;

    @NotNull
    private final String title;

    public n(String str, String str2, boolean z, AnalyticsData analyticsData, boolean z2, boolean z3, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.key = str;
        this.title = str2;
        this.selected = z;
        this.analytics = analyticsData;
        this.defaultSelection = z2;
        this.openSort = z3;
        this.openSortTitle = str3;
        this.icon = str4;
    }

    public static n a(n nVar, AnalyticsData analyticsData) {
        String str = nVar.key;
        String str2 = nVar.title;
        boolean z = nVar.selected;
        boolean z2 = nVar.defaultSelection;
        boolean z3 = nVar.openSort;
        String str3 = nVar.openSortTitle;
        String str4 = nVar.icon;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new n(str, str2, z, analyticsData, z2, z3, str3, str4);
    }

    public final AnalyticsData b() {
        return this.analytics;
    }

    public final boolean c() {
        return this.defaultSelection;
    }

    public final String d() {
        return this.icon;
    }

    public final String e() {
        return this.key;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.key, nVar.key) && Intrinsics.e(this.title, nVar.title) && this.selected == nVar.selected && Intrinsics.e(this.analytics, nVar.analytics) && this.defaultSelection == nVar.defaultSelection && this.openSort == nVar.openSort && Intrinsics.e(this.openSortTitle, nVar.openSortTitle) && Intrinsics.e(this.icon, nVar.icon);
    }

    public final boolean f() {
        return this.openSort;
    }

    public final String g() {
        return this.openSortTitle;
    }

    public final boolean h() {
        return this.selected;
    }

    public final int hashCode() {
        int iC = w.c(w.b(this.key.hashCode() * 31, 31, this.title), 31, this.selected);
        AnalyticsData analyticsData = this.analytics;
        return this.icon.hashCode() + w.b(w.c(w.c((iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31, this.defaultSelection), 31, this.openSort), 31, this.openSortTitle);
    }

    public final String i() {
        return this.title;
    }

    public final void j(AnalyticsData analyticsData) {
        this.analytics = analyticsData;
    }

    public final void k() {
        this.selected = true;
    }

    public final String toString() {
        String str = this.key;
        String str2 = this.title;
        boolean z = this.selected;
        AnalyticsData analyticsData = this.analytics;
        boolean z2 = this.defaultSelection;
        boolean z3 = this.openSort;
        String str3 = this.openSortTitle;
        String str4 = this.icon;
        StringBuilder sbW = w.w("SortItem(key=", str, ", title=", str2, ", selected=");
        sbW.append(z);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", defaultSelection=");
        com.airbnb.lottie.compose.a.A(sbW, z2, ", openSort=", z3, ", openSortTitle=");
        return androidx.camera.camera2.internal.l.w(sbW, str3, ", icon=", str4, ")");
    }
}
