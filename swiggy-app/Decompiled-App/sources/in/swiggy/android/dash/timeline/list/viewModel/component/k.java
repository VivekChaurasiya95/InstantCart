package in.swiggy.android.dash.timeline.list.viewModel.component;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.DisplayMetrics;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.maps.model.Dash;
import com.google.android.gms.maps.model.Gap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.tejas.feature.order.model.network.DashLocation;
import in.swiggy.android.tejas.feature.timeline.model.DeInfo;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.x;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends z {
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f41061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dash.tracking.map.a f41062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f41063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TimelineState f41064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f41065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f41066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f41067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PolylineOptions f41068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final PolylineOptions f41069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f41070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f41071m;
    public final ArrayList n;
    public final ArrayList o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableInt r;
    public final ObservableInt s;
    public final ObservableBoolean t;
    public final ObservableField u;
    public final ObservableField v;
    public final ObservableInt w;
    public final double x;
    public com.google.android.gms.maps.g y;
    public final in.swiggy.android.commonsui.ui.arch.c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(TimelineState timelineState, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.dash.tracking.map.a aVar2, Function1 function1) {
        super("map_timeline");
        timelineState.getClass();
        aVar.getClass();
        aVar2.getClass();
        function1.getClass();
        this.b = kVar;
        this.f41061c = cVar;
        this.f41062d = aVar2;
        this.f41063e = function1;
        this.f41064f = timelineState;
        this.f41065g = new ObservableInt(8);
        this.f41066h = new ObservableBoolean(false);
        this.f41067i = new ArrayList();
        PolylineOptions polylineOptions = new PolylineOptions();
        polylineOptions.b = 6.5f;
        this.f41068j = polylineOptions;
        PolylineOptions polylineOptions2 = new PolylineOptions();
        polylineOptions2.b = 6.5f;
        this.f41069k = polylineOptions2;
        this.f41070l = a0.l(new Dash(15.0f), new Gap(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.f41071m = a0.l(new Dash(12.0f), new Gap(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ObservableField();
        this.q = new ObservableField();
        this.r = new ObservableInt(8);
        this.s = new ObservableInt(8);
        this.t = new ObservableBoolean(false);
        this.u = new ObservableField();
        this.v = new ObservableField();
        this.w = new ObservableInt();
        this.x = 0.35d;
        this.z = new in.swiggy.android.commonsui.ui.arch.c(this, 27);
        e(timelineState);
    }

    public static ArrayList f(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        ArrayList arrayList = new ArrayList();
        for (double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE; d2 <= 1.0d; d2 += 0.001d) {
            double d3 = 1.0d - d2;
            double d4 = d3 * d3;
            double d5 = d3 * 2.0d * d2;
            double d6 = (latLng3.f21233a * d5) + (latLng2.f21233a * d4);
            double d7 = d2 * d2;
            arrayList.add(new LatLng((latLng.f21233a * d7) + d6, (d7 * latLng.b) + (d5 * latLng3.b) + (d4 * latLng2.b)));
        }
        return arrayList;
    }

    public static MarkerOptions g(Bitmap bitmap, DashLocation dashLocation) {
        MarkerOptions markerOptions = new MarkerOptions();
        if (bitmap != null) {
            markerOptions.f21238d = in.swiggy.android.widget.clustercard.di.a.o(bitmap);
        }
        markerOptions.f21236a = dashLocation.c();
        markerOptions.a(0.4f);
        return markerOptions;
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        return (!"Location".equals(this.q.e())) & (!"Location".equals(this.p.e()));
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        int i2;
        int i3;
        DashLocation location;
        Double longitude;
        DashLocation location2;
        Double latitude;
        DashLocation location3;
        DashLocation location4;
        timelineState.getClass();
        this.f41064f = timelineState;
        int i4 = in.swiggy.android.commonsui.ui.f.blackGrape100;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        this.f41068j.f21267c = kVar.a(i4);
        this.f41069k.f21267c = kVar.a(in.swiggy.android.commonsui.ui.f.shadowBlack30);
        Destination destinationZ = com.google.android.play.core.splitinstall.o.z(this.f41064f, 0);
        Destination destinationZ2 = com.google.android.play.core.splitinstall.o.z(this.f41064f, 1);
        DeInfo deInfo = this.f41064f.getDeInfo();
        DashLocation location5 = deInfo != null ? deInfo.getLocation() : null;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        in.swiggy.android.dash.tracking.map.a aVar = this.f41062d;
        if (destinationZ != null && (location4 = destinationZ.getLocation()) != null) {
            String annotation = destinationZ.getAnnotation();
            String tag = destinationZ.getTag();
            ref$ObjectRef2.f87429a = tag != null ? g(aVar.e(aVar.f(tag), annotation), location4) : g(aVar.d(h(Destination.TYPE_STORE, Destination.TYPE_STORE), annotation), location4);
        }
        if (destinationZ2 != null && (location3 = destinationZ2.getLocation()) != null) {
            String tag2 = destinationZ2.getTag();
            ref$ObjectRef3.f87429a = tag2 != null ? g(aVar.e(aVar.f(tag2), destinationZ2.getAnnotation()), location3) : g(aVar.d(h(Destination.TYPE_CUSTOMER, destinationZ2.getAnnotation()), destinationZ2.getAnnotation()), location3);
        }
        if (location5 != null) {
            Bitmap bitmapD = aVar.d(in.swiggy.android.commonsui.ui.h.scooter_pin, null);
            if (bitmapD != null) {
                Matrix matrix = new Matrix();
                Double latitude2 = location5.getLatitude();
                double dDoubleValue = latitude2 != null ? latitude2.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                Double longitude2 = location5.getLongitude();
                matrix.postRotate(b0.t(new LatLng(dDoubleValue, longitude2 != null ? longitude2.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), new LatLng((destinationZ2 == null || (location2 = destinationZ2.getLocation()) == null || (latitude = location2.getLatitude()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : latitude.doubleValue(), (destinationZ2 == null || (location = destinationZ2.getLocation()) == null || (longitude = location.getLongitude()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : longitude.doubleValue())));
                bitmapD = Bitmap.createBitmap(bitmapD, 0, 0, bitmapD.getWidth(), bitmapD.getHeight(), matrix, true);
            }
            MarkerOptions markerOptions = new MarkerOptions();
            if (bitmapD != null) {
                markerOptions.f21238d = in.swiggy.android.widget.clustercard.di.a.o(bitmapD);
            }
            markerOptions.f21236a = location5.c();
            markerOptions.a(0.5f);
            ref$ObjectRef.f87429a = markerOptions;
        }
        this.f41067i.clear();
        Object obj = ref$ObjectRef2.f87429a;
        Object obj2 = ref$ObjectRef3.f87429a;
        if (obj != null && obj2 != null) {
            MarkerOptions markerOptions2 = (MarkerOptions) obj;
            MarkerOptions markerOptions3 = (MarkerOptions) obj2;
            Object obj3 = ref$ObjectRef.f87429a;
            com.facebook.appevents.j.z(obj3, obj3 != null, new in.swiggy.android.dash.timeline.list.viewModel.t(destinationZ, destinationZ2, location5, this, ref$ObjectRef2, markerOptions2, ref$ObjectRef3, markerOptions3), new in.swiggy.android.composer.feature.referral.ui.t(9, this, markerOptions3, markerOptions2));
        }
        this.f41066h.f(true);
        Destination destinationZ3 = com.google.android.play.core.splitinstall.o.z(this.f41064f, 0);
        Destination destinationZ4 = com.google.android.play.core.splitinstall.o.z(this.f41064f, 1);
        this.p.f(com.google.android.play.core.splitinstall.o.G(destinationZ3));
        this.q.f(com.google.android.play.core.splitinstall.o.G(destinationZ4));
        String tag3 = destinationZ3 != null ? destinationZ3.getTag() : null;
        ObservableInt observableInt = this.r;
        if (tag3 != null) {
            observableInt.f(0);
            this.u.f(destinationZ3.getTag());
        } else {
            observableInt.f(8);
        }
        String tag4 = destinationZ4 != null ? destinationZ4.getTag() : null;
        ObservableBoolean observableBoolean = this.t;
        ObservableInt observableInt2 = this.s;
        if (tag4 != null) {
            this.v.f(destinationZ4.getTag());
            i2 = 0;
            observableInt2.f(0);
            observableBoolean.f(true);
        } else {
            i2 = 0;
            observableInt2.f(8);
            observableBoolean.f(false);
        }
        if (d()) {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f41061c;
            float f2 = ((DisplayMetrics) bVar.u().f12685c).heightPixels / ((DisplayMetrics) bVar.u().f12685c).density;
            double d2 = this.x;
            ObservableInt observableInt3 = this.w;
            if (f2 <= 700.0f) {
                observableInt3.f((int) (((double) ((DisplayMetrics) bVar.u().f12685c).heightPixels) * d2));
            } else if (f2 <= 700.0f || f2 > 780.0f) {
                observableInt3.f((int) ((d2 + 0.12d) * ((double) ((DisplayMetrics) bVar.u().f12685c).heightPixels)));
            } else {
                observableInt3.f((int) ((d2 + 0.05d) * ((double) ((DisplayMetrics) bVar.u().f12685c).heightPixels)));
            }
            i();
            i3 = i2;
        } else {
            i3 = 8;
        }
        this.f41065g.f(i3);
    }

    public final int h(String str, String str2) {
        if (!str.equalsIgnoreCase(Destination.TYPE_CUSTOMER)) {
            return str.equalsIgnoreCase(Destination.TYPE_STORE) ? in.swiggy.android.dash.g.ic_store_pin : in.swiggy.android.dash.g.ic_other_pin;
        }
        if (x.q(str2, "home", true)) {
            return in.swiggy.android.dash.g.ic_home_pin;
        }
        return x.q(str2, Destination.CUSTOMER_WORK, true) ? in.swiggy.android.dash.g.ic_work_pin : in.swiggy.android.dash.g.ic_other_pin;
    }

    public final void i() {
        Object failure;
        com.google.android.gms.maps.g gVar = this.y;
        if (gVar != null) {
            gVar.f();
            gVar.h().G(false);
            FragmentActivity activity = this.f41062d.f41308a.getActivity();
            gVar.j(activity != null ? MapStyleOptions.a(activity, in.swiggy.android.commonsui.ui.m.google_maps_style) : null);
            ArrayList arrayList = new ArrayList();
            ArrayList<MarkerOptions> arrayList2 = this.f41067i;
            for (MarkerOptions markerOptions : arrayList2) {
                if (markerOptions.f21238d != null) {
                    try {
                        kotlin.k kVar = Result.b;
                        failure = gVar.b(markerOptions);
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    Throwable thA = Result.a(failure);
                    if (thA != null) {
                        w.l("MapTimelineViewModel", thA);
                    }
                }
                arrayList.add(markerOptions.f21236a);
            }
            if (arrayList2.size() > 1) {
                LatLng[] latLngArr = (LatLng[]) arrayList.toArray(new LatLng[0]);
                gVar.i(in.swiggy.android.utils.toolargetool.d.w(b0.A((LatLng[]) Arrays.copyOf(latLngArr, latLngArr.length)), 0));
                gVar.i(in.swiggy.android.utils.toolargetool.d.X());
            } else if (arrayList2.size() == 1) {
                gVar.i(in.swiggy.android.utils.toolargetool.d.y(((MarkerOptions) arrayList2.get(0)).f21236a, 16.0f));
            }
            ArrayList arrayList3 = this.n;
            if (arrayList3.size() > 0) {
                com.google.android.gms.maps.model.g gVarD = gVar.d(this.f41068j);
                com.google.android.gms.maps.model.g gVarD2 = gVar.d(this.f41069k);
                gVarD.c(this.f41070l);
                gVarD2.c(this.f41071m);
                gVarD.d(arrayList3);
                gVarD2.d(this.o);
            }
            gVar.o(new in.swiggy.android.commonsui.utils.dls.f(this, 28));
        }
    }
}
