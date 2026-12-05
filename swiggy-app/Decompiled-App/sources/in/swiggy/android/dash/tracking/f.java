package in.swiggy.android.dash.tracking;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dash.tracking.map.MapViewModel;
import in.swiggy.android.tejas.feature.order.model.network.DashLocation;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.s;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends in.swiggy.android.dash.timeline.c {
    public final b A;
    public final in.swiggy.android.analytics.interfaces.a B;
    public final MapViewModel C;
    public final in.swiggy.android.tejas.feature.tracking.b D;
    public final ObservableField E;
    public final ObservableBoolean F;
    public ConsumerSingleObserver G;
    public io.reactivex.disposables.b H;
    public Destination I;
    public Destination J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public OrderInfo O;
    public final in.swiggy.android.dash.timeline.header.a P;
    public final TimelineState z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, TimelineState timelineState, b bVar, in.swiggy.android.analytics.interfaces.a aVar, MapViewModel mapViewModel, in.swiggy.android.tejas.feature.tracking.b bVar2, in.swiggy.android.tejas.feature.orderdetails.a aVar2, io.reactivex.disposables.a aVar3, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.tejas.feature.timeline.b bVar3, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar4, String str2, String str3, in.swiggy.android.tejas.network.providers.d dVar2) {
        super(str, str2, str3, aVar2, kVar, dVar, aVar3, bVar3, sharedPreferences, aVar4, dVar2, aVar);
        str.getClass();
        bVar.getClass();
        aVar.getClass();
        aVar3.getClass();
        kVar.getClass();
        dVar.getClass();
        sharedPreferences.getClass();
        aVar4.getClass();
        str2.getClass();
        dVar2.getClass();
        this.z = timelineState;
        this.A = bVar;
        this.B = aVar;
        this.C = mapViewModel;
        this.D = bVar2;
        this.E = new ObservableField(timelineState != null ? timelineState.getTitle() : null);
        this.F = new ObservableBoolean(false);
        this.P = new in.swiggy.android.dash.timeline.header.a(dVar, kVar);
    }

    @Override // in.swiggy.android.dash.timeline.c
    public final void d(TimelineResponseData timelineResponseData) {
        TimelineState timelineState;
        TimelineState timelineState2;
        String id;
        Object next;
        super.d(timelineResponseData);
        this.P.a(timelineResponseData);
        List timelineState3 = timelineResponseData.getTimelineState();
        Bitmap bitmap = null;
        if (timelineState3 != null) {
            Iterator it = timelineState3.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((TimelineState) next).getStatus(), "ACTIVE"));
            timelineState = (TimelineState) next;
        } else {
            timelineState = null;
        }
        int i2 = 1;
        Boolean boolValueOf = (timelineState == null || (timelineState2 = this.z) == null || (id = timelineState2.getId()) == null) ? null : Boolean.valueOf(!id.equals(timelineState.getId()));
        this.O = timelineResponseData.getOrderInfo();
        this.I = o.z(timelineState, 0);
        this.J = o.z(timelineState, 1);
        OrderInfo orderInfo = timelineResponseData.getOrderInfo();
        this.M = orderInfo != null ? orderInfo.getOrderType() : null;
        OrderInfo orderInfo2 = timelineResponseData.getOrderInfo();
        this.N = orderInfo2 != null ? orderInfo2.getStatus() : null;
        this.L = true;
        o();
        if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
            a();
            n();
            c cVar = new c(this, timelineResponseData, i2);
            b bVar = this.A;
            bVar.getClass();
            try {
                View viewFindViewById = bVar.f41209a.requireActivity().findViewById(in.swiggy.android.dash.h.root);
                MapView mapView = (MapView) viewFindViewById.findViewById(in.swiggy.android.dash.h.map);
                try {
                    viewFindViewById.setDrawingCacheEnabled(true);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewFindViewById.getDrawingCache());
                    bitmapCreateBitmap.getClass();
                    viewFindViewById.setDrawingCacheEnabled(false);
                    bitmap = bitmapCreateBitmap;
                } catch (Throwable th) {
                    w.i("ExpandedMapService", th.getMessage(), th);
                }
                if (bitmap != null) {
                    io.reactivex.disposables.a aVar = bVar.b;
                    mapView.getClass();
                    io.reactivex.j jVarCreate = io.reactivex.j.create(new e(mapView, 3));
                    jVarCreate.getClass();
                    aVar.b(jVarCreate.subscribe(new e(new androidx.compose.foundation.i(25, bitmap, bVar, viewFindViewById), 1), new e(new in.swiggy.android.dagger.generated.c(5), 2)));
                }
            } catch (Throwable th2) {
                try {
                    w.i("ExpandedMapService", th2.getMessage(), th2);
                } finally {
                    cVar.invoke();
                }
            }
        }
    }

    @Override // in.swiggy.android.dash.timeline.c
    public final void l() {
        super.l();
        n();
    }

    @Override // in.swiggy.android.dash.timeline.c
    public final void m() {
        super.m();
        if (this.C.f41301g != null) {
            p();
        }
    }

    public final void n() {
        io.reactivex.disposables.b bVar = this.H;
        if (bVar == null || bVar.isDisposed()) {
            bVar = null;
        }
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public final void o() {
        int i2;
        DashLocation location;
        DashLocation location2;
        if (this.K && this.L) {
            String str = Intrinsics.e(this.M, OrderInfo.ORDER_TYPE_PUDO) ? "icon.type.pudo" : "icon.type.normal";
            Destination destination = this.J;
            if ("Home".equalsIgnoreCase(destination != null ? destination.getAnnotation() : null)) {
                i2 = 1;
            } else {
                Destination destination2 = this.J;
                if ("Work".equalsIgnoreCase(destination2 != null ? destination2.getAnnotation() : null)) {
                    i2 = 2;
                } else {
                    Destination destination3 = this.J;
                    i2 = "Friends and Family".equalsIgnoreCase(destination3 != null ? destination3.getAnnotation() : null) ? 4 : 3;
                }
            }
            LatLng latLngC = null;
            MapViewModel mapViewModel = this.C;
            mapViewModel.f41299e = false;
            Destination destination4 = this.J;
            LatLng latLngC2 = (destination4 == null || (location2 = destination4.getLocation()) == null) ? null : location2.c();
            Destination destination5 = this.I;
            if (destination5 != null && (location = destination5.getLocation()) != null) {
                latLngC = location.c();
            }
            MapViewModel.l(mapViewModel, latLngC2, latLngC, o.G(this.J), Integer.valueOf(i2), o.G(this.I), str, this.O, false, 256);
            p();
            this.q.b(mapViewModel.t.k(new e(new h(this, 2), 8)));
        }
    }

    public final void p() {
        String str;
        n();
        if (Intrinsics.e(this.N, "DELIVERY_DELIVERED") || Intrinsics.e(this.N, "CANCELLED") || Intrinsics.e(this.N, "FAILED") || (str = this.n) == null) {
            return;
        }
        io.reactivex.j jVarInterval = io.reactivex.j.interval(0L, 20L, TimeUnit.SECONDS);
        s sVar = io.reactivex.schedulers.f.b;
        io.reactivex.disposables.b bVarSubscribe = jVarInterval.subscribeOn(sVar).observeOn(sVar).subscribe(new e(new d(this, str, 0), 5), new e(new in.swiggy.android.dagger.generated.c(6), 6));
        this.H = bVarSubscribe;
        if (bVarSubscribe != null) {
        }
    }
}
