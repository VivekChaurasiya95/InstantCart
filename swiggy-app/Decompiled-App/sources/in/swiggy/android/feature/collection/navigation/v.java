package in.swiggy.android.feature.collection.navigation;

import android.view.View;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f48124a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f48125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.collection.v f48126d;

    public v(View view, String str, AnalyticsData analyticsData, in.swiggy.android.feature.collection.v vVar) {
        view.getClass();
        this.f48124a = view;
        this.b = str;
        this.f48125c = analyticsData;
        this.f48126d = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            return Intrinsics.e(this.f48124a, vVar.f48124a) && this.b.equals(vVar.b) && this.f48125c.equals(vVar.f48125c) && this.f48126d == vVar.f48126d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f48126d.hashCode() + ((this.f48125c.hashCode() + defpackage.w.b(this.f48124a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "ShowOneFilterToolTipPopup(view=" + this.f48124a + ", tooltipText=" + this.b + ", analyticsData=" + this.f48125c + ", onTooltipClose=" + this.f48126d + ")";
    }
}
