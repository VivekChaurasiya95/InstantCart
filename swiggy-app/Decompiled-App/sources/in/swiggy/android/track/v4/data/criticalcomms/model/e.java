package in.swiggy.android.track.v4.data.criticalcomms.model;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f66453a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.superbutton.model.a f66454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.superbutton.model.a f66455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f66456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f66457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f66458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Padding f66459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f66460i;

    public e(d dVar, String str, in.swiggy.android.tejas.feature.superbutton.model.a aVar, in.swiggy.android.tejas.feature.superbutton.model.a aVar2, a aVar3, c cVar, b bVar, Padding padding, AnalyticsData analyticsData) {
        this.f66453a = dVar;
        this.b = str;
        this.f66454c = aVar;
        this.f66455d = aVar2;
        this.f66456e = aVar3;
        this.f66457f = cVar;
        this.f66458g = bVar;
        this.f66459h = padding;
        this.f66460i = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f66453a.equals(eVar.f66453a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f66454c, eVar.f66454c) && Intrinsics.e(this.f66455d, eVar.f66455d) && Intrinsics.e(this.f66456e, eVar.f66456e) && Intrinsics.e(this.f66457f, eVar.f66457f) && Intrinsics.e(this.f66458g, eVar.f66458g) && Intrinsics.e(this.f66459h, eVar.f66459h) && Intrinsics.e(this.f66460i, eVar.f66460i);
    }

    public final int hashCode() {
        int iHashCode = this.f66453a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        in.swiggy.android.tejas.feature.superbutton.model.a aVar = this.f66454c;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.superbutton.model.a aVar2 = this.f66455d;
        int iHashCode4 = (iHashCode3 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        a aVar3 = this.f66456e;
        int iHashCode5 = (iHashCode4 + (aVar3 == null ? 0 : aVar3.hashCode())) * 31;
        c cVar = this.f66457f;
        int iHashCode6 = (iHashCode5 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        b bVar = this.f66458g;
        int iHashCode7 = (iHashCode6 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        Padding padding = this.f66459h;
        int iHashCode8 = (iHashCode7 + (padding == null ? 0 : padding.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66460i;
        return iHashCode8 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackCriticalCommsWidgetData(textInfo=");
        sb.append(this.f66453a);
        sb.append(", imageId=");
        sb.append(this.b);
        sb.append(", primaryButton=");
        sb.append(this.f66454c);
        sb.append(", secondaryButton=");
        sb.append(this.f66455d);
        sb.append(", borderAnimation=");
        sb.append(this.f66456e);
        sb.append(", overlay=");
        sb.append(this.f66457f);
        sb.append(", footer=");
        sb.append(this.f66458g);
        sb.append(", widgetPadding=");
        sb.append(this.f66459h);
        sb.append(", analytics=");
        return x0.m(sb, this.f66460i, ")");
    }
}
