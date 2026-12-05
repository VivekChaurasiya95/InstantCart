package in.swiggy.android.track.v4.data.mapwidget.model;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.android.gms.maps.model.LatLng;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.RefreshView;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66488a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f66489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f66490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f66491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MapSourceDestinationPolylineType f66492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f66493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f66494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f66495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LatLng f66496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TrackMapHeight f66497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f66498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f66499m;
    public final Integer n;
    public final String o;
    public final Boolean p;
    public final Analytics q;
    public final TrackDisplayState r;
    public final RefreshView s;
    public final String t;
    public final String u;
    public final boolean v;

    public c(String str, a aVar, a aVar2, a aVar3, List list, MapSourceDestinationPolylineType mapSourceDestinationPolylineType, boolean z, String str2, boolean z2, LatLng latLng, TrackMapHeight trackMapHeight, ArrayList arrayList, b bVar, Integer num, String str3, Boolean bool, Analytics analytics, TrackDisplayState trackDisplayState, RefreshView refreshView, String str4, String str5, boolean z3) {
        str.getClass();
        list.getClass();
        mapSourceDestinationPolylineType.getClass();
        str2.getClass();
        trackMapHeight.getClass();
        str5.getClass();
        this.f66488a = str;
        this.b = aVar;
        this.f66489c = aVar2;
        this.f66490d = aVar3;
        this.f66491e = list;
        this.f66492f = mapSourceDestinationPolylineType;
        this.f66493g = z;
        this.f66494h = str2;
        this.f66495i = z2;
        this.f66496j = latLng;
        this.f66497k = trackMapHeight;
        this.f66498l = arrayList;
        this.f66499m = bVar;
        this.n = num;
        this.o = str3;
        this.p = bool;
        this.q = analytics;
        this.r = trackDisplayState;
        this.s = refreshView;
        this.t = str4;
        this.u = str5;
        this.v = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f66488a, cVar.f66488a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f66489c, cVar.f66489c) && Intrinsics.e(this.f66490d, cVar.f66490d) && Intrinsics.e(this.f66491e, cVar.f66491e) && this.f66492f == cVar.f66492f && this.f66493g == cVar.f66493g && Intrinsics.e(this.f66494h, cVar.f66494h) && this.f66495i == cVar.f66495i && Intrinsics.e(this.f66496j, cVar.f66496j) && this.f66497k == cVar.f66497k && this.f66498l.equals(cVar.f66498l) && Intrinsics.e(this.f66499m, cVar.f66499m) && this.n.equals(cVar.n) && Intrinsics.e(this.o, cVar.o) && this.p.equals(cVar.p) && Intrinsics.e(this.q, cVar.q) && this.r == cVar.r && Intrinsics.e(this.s, cVar.s) && Intrinsics.e(this.t, cVar.t) && Intrinsics.e(this.u, cVar.u) && this.v == cVar.v;
    }

    public final int hashCode() {
        int iHashCode = this.f66488a.hashCode() * 31;
        a aVar = this.b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        a aVar2 = this.f66489c;
        int iHashCode3 = (iHashCode2 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        a aVar3 = this.f66490d;
        int iC = w.c(w.b(w.c((this.f66492f.hashCode() + l.d((iHashCode3 + (aVar3 == null ? 0 : aVar3.hashCode())) * 31, 31, this.f66491e)) * 31, 31, this.f66493g), 31, this.f66494h), 31, this.f66495i);
        LatLng latLng = this.f66496j;
        int iC2 = androidx.activity.a.c(this.f66498l, (this.f66497k.hashCode() + ((iC + (latLng == null ? 0 : latLng.hashCode())) * 31)) * 31, 31);
        b bVar = this.f66499m;
        int iD = h.d(this.n, (iC2 + (bVar == null ? 0 : bVar.hashCode())) * 31, 31);
        String str = this.o;
        int iHashCode4 = (this.p.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Analytics analytics = this.q;
        int iHashCode5 = (iHashCode4 + (analytics == null ? 0 : analytics.hashCode())) * 31;
        TrackDisplayState trackDisplayState = this.r;
        int iHashCode6 = (iHashCode5 + (trackDisplayState == null ? 0 : trackDisplayState.hashCode())) * 31;
        RefreshView refreshView = this.s;
        int iHashCode7 = (iHashCode6 + (refreshView == null ? 0 : refreshView.hashCode())) * 31;
        String str2 = this.t;
        return Boolean.hashCode(this.v) + w.b((iHashCode7 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.u);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapWidgetData(id=");
        sb.append(this.f66488a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", destination=");
        sb.append(this.f66489c);
        sb.append(", rider=");
        sb.append(this.f66490d);
        sb.append(", wayPoint=");
        sb.append(this.f66491e);
        sb.append(", mapSourceDestinationPolylineType=");
        sb.append(this.f66492f);
        sb.append(", showMap=");
        androidx.compose.ui.unit.a.B(sb, this.f66493g, ", mapPlaceHolderImageId=", this.f66494h, ", showRiderDestinationPolyline=");
        sb.append(this.f66495i);
        sb.append(", geofenceBreachLatLng=");
        sb.append(this.f66496j);
        sb.append(", trackMapHeight=");
        sb.append(this.f66497k);
        sb.append(", mapBounds=");
        sb.append(this.f66498l);
        sb.append(", mapOverlayData=");
        sb.append(this.f66499m);
        sb.append(", autoSwitchTimer=");
        sb.append(this.n);
        sb.append(", minimizedImage=");
        k.B(sb, this.o, ", priority=", this.p, ", analytics=");
        sb.append(this.q);
        sb.append(", trackDisplayState=");
        sb.append(this.r);
        sb.append(", refreshView=");
        sb.append(this.s);
        sb.append(", switchReason=");
        sb.append(this.t);
        sb.append(", trackPageState=");
        return x0.n(sb, this.u, ", trackForceRefresh=", this.v, ")");
    }
}
