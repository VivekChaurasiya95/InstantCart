package in.swiggy.android.feature.collection.navigation;

import android.view.View;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.e f48127a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f48128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f48130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.jvm.functions.c f48131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f48132g;

    public w(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str, AnalyticsData analyticsData, kotlin.jvm.functions.c cVar, Function1 function1) {
        view.getClass();
        map.getClass();
        function1.getClass();
        this.f48127a = eVar;
        this.b = view;
        this.f48128c = map;
        this.f48129d = str;
        this.f48130e = analyticsData;
        this.f48131f = cVar;
        this.f48132g = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f48127a.equals(wVar.f48127a) && Intrinsics.e(this.b, wVar.b) && Intrinsics.e(this.f48128c, wVar.f48128c) && Intrinsics.e(this.f48129d, wVar.f48129d) && this.f48130e.equals(wVar.f48130e) && this.f48131f.equals(wVar.f48131f) && Intrinsics.e(this.f48132g, wVar.f48132g);
    }

    public final int hashCode() {
        int iHashCode = (this.f48128c.hashCode() + ((this.b.hashCode() + (this.f48127a.hashCode() * 31)) * 31)) * 31;
        String str = this.f48129d;
        return this.f48132g.hashCode() + ((this.f48131f.hashCode() + ((this.f48130e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowQuickFilterPopup(facetGroup=");
        sb.append(this.f48127a);
        sb.append(", view=");
        sb.append(this.b);
        sb.append(", selectedFacets=");
        sb.append(this.f48128c);
        sb.append(", sortKey=");
        sb.append(this.f48129d);
        sb.append(", analyticsData=");
        sb.append(this.f48130e);
        sb.append(", onQuickFilterItemClicked=");
        sb.append(this.f48131f);
        sb.append(", popupOpenAction=");
        return androidx.activity.a.q(sb, this.f48132g, ")");
    }
}
