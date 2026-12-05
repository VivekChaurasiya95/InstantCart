package in.swiggy.android.track.v4.service;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.Dash;
import com.google.android.gms.maps.model.Gap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.mvvm.home.e1;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.track.v4.service.s;
import in.swiggy.android.track.views.ClippedRelativeLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class s {
    public u1 A;
    public com.google.android.gms.maps.model.g B;
    public com.google.android.gms.maps.model.g C;
    public ArrayList D;
    public ArrayList E;
    public List F;
    public u1 G;
    public in.swiggy.koordinates.compass.directions.data.a H;
    public ValueAnimator I;
    public com.google.android.gms.maps.model.g J;
    public final ArrayList K;
    public String L;
    public final long M;
    public LatLng N;
    public final ArrayList O;
    public final int P;
    public final int Q;
    public final int R;
    public int S;
    public int T;
    public int U;
    public float V;
    public final int W;
    public BottomSheetBehavior X;
    public final int[] Y;
    public final int[] Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.e f67287a;
    public WeakReference a0;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f67288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TrackOrderFragmentV4 f67289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f67290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.directions.a f67292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f67294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f67295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f67296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.gms.maps.g f67297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.gms.maps.model.e f67298m;
    public com.google.android.gms.maps.model.e n;
    public com.google.android.gms.maps.model.e o;
    public com.google.android.gms.maps.model.c p;
    public String q;
    public final ArrayList r;
    public final ArrayList s;
    public boolean t;
    public in.swiggy.android.track.v4.data.mapwidget.model.a u;
    public in.swiggy.android.track.v4.data.mapwidget.model.a v;
    public Bitmap w;
    public in.swiggy.android.track.v4.data.mapwidget.model.a x;
    public Bitmap y;
    public u1 z;

    public s(in.swiggy.android.track.v4.repository.e eVar, String str, in.swiggy.koordinates.compass.core.b bVar, TrackOrderFragmentV4 trackOrderFragmentV4, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, in.swiggy.koordinates.compass.directions.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.newrelic.b bVar2, String str2, in.swiggy.android.commons.utils.a aVar2) {
        eVar.getClass();
        str.getClass();
        bVar.getClass();
        trackOrderFragmentV4.getClass();
        sharedPreferences.getClass();
        kVar.getClass();
        aVar.getClass();
        cVar.getClass();
        bVar2.getClass();
        str2.getClass();
        aVar2.getClass();
        this.f67287a = eVar;
        this.b = str;
        this.f67288c = bVar;
        this.f67289d = trackOrderFragmentV4;
        this.f67290e = sharedPreferences;
        this.f67291f = kVar;
        this.f67292g = aVar;
        this.f67293h = cVar;
        this.f67294i = bVar2;
        this.f67295j = str2;
        this.f67296k = aVar2;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.F = EmptyList.f87280a;
        this.K = new ArrayList();
        this.M = com.facebook.appevents.j.U(-1L, sharedPreferences.getString("track_slow_de_marker_update", "3000"));
        this.N = new LatLng(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.O = new ArrayList();
        this.P = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        this.Q = kVar.p();
        this.R = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_52dp);
        this.W = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        this.Y = new int[2];
        this.Z = new int[2];
    }

    public final Integer a() {
        View view;
        ClippedRelativeLayout clippedRelativeLayout = ((in.swiggy.android.track.databinding.h) this.f67289d.t1()).K;
        clippedRelativeLayout.getClass();
        WeakReference weakReference = this.a0;
        if (weakReference == null || (view = (View) weakReference.get()) == null || clippedRelativeLayout.getHeight() <= 0 || view.getHeight() <= 0) {
            return null;
        }
        int[] iArr = this.Y;
        clippedRelativeLayout.getLocationOnScreen(iArr);
        int[] iArr2 = this.Z;
        view.getLocationOnScreen(iArr2);
        return Integer.valueOf(kotlin.ranges.r.d((clippedRelativeLayout.getHeight() + iArr[1]) - iArr2[1], this.P, clippedRelativeLayout.getHeight()));
    }

    public final void b() {
        u1 u1Var = this.z;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.z = null;
        u1 u1Var2 = this.A;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.A = null;
        u1 u1Var3 = this.G;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        this.G = null;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.I = null;
        this.a0 = null;
        this.X = null;
        this.f67297l = null;
    }

    public final LatLngBounds c() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.maps.model.e eVar = this.o;
        if (eVar != null) {
            arrayList.add(eVar.a());
        }
        com.google.android.gms.maps.model.e eVar2 = this.n;
        if (eVar2 != null) {
            arrayList.add(eVar2.a());
        }
        com.google.android.gms.maps.model.e eVar3 = this.f67298m;
        if (eVar3 != null) {
            arrayList.add(eVar3.a());
        }
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.google.android.gms.maps.model.e) it.next()).a());
        }
        if (arrayList.isEmpty()) {
            in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) this.f67288c;
            arrayList.add(new LatLng(((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.b));
        }
        LatLng[] latLngArr = (LatLng[]) arrayList.toArray(new LatLng[0]);
        ArrayList arrayList2 = this.O;
        if (arrayList2.isEmpty()) {
            return in.swiggy.android.discovery.services.b0.A((LatLng[]) Arrays.copyOf(latLngArr, latLngArr.length));
        }
        LatLng[] latLngArr2 = (LatLng[]) arrayList2.toArray(new LatLng[0]);
        return in.swiggy.android.discovery.services.b0.A((LatLng[]) Arrays.copyOf(latLngArr2, latLngArr2.length));
    }

    public final void d() {
        com.google.android.gms.maps.model.g gVar = this.B;
        if (gVar != null) {
            gVar.b();
            com.google.android.gms.maps.model.g gVar2 = this.C;
            if (gVar2 != null) {
                gVar2.b();
            }
            this.B = null;
            this.C = null;
        }
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((com.google.android.gms.maps.model.g) it.next()).b();
            }
            ArrayList arrayList2 = this.E;
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((com.google.android.gms.maps.model.g) it2.next()).b();
                }
            }
            this.D = null;
            this.E = null;
        }
    }

    public final void e(final MapView mapView, final Context context, final Function0 function0) {
        mapView.getClass();
        if (h()) {
            this.X = BottomSheetBehavior.y(((in.swiggy.android.track.databinding.h) this.f67289d.t1()).y);
            mapView.a(new com.google.android.gms.maps.i() { // from class: in.swiggy.android.track.v4.service.m
                @Override // com.google.android.gms.maps.i
                public final void a(com.google.android.gms.maps.g gVar) {
                    e1 e1VarH;
                    e1 e1VarH2;
                    e1 e1VarH3;
                    e1 e1VarH4;
                    e1 e1VarH5;
                    final s sVar = this.f67278a;
                    if (sVar.h()) {
                        mapView.animate().alpha(1.0f).setDuration(100L).start();
                        gVar.p(new com.google.android.gms.maps.f() { // from class: in.swiggy.android.track.v4.service.q
                            @Override // com.google.android.gms.maps.f
                            public final boolean f(com.google.android.gms.maps.model.e eVar) {
                                String screenName;
                                String clickObjectName;
                                String value;
                                String context2;
                                TrackOrderFragmentV4 trackOrderFragmentV4 = sVar.f67289d;
                                trackOrderFragmentV4.getClass();
                                in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
                                pVar.getClass();
                                if (!(eVar.b() instanceof in.swiggy.android.track.v4.utils.f)) {
                                    return false;
                                }
                                Object objB = eVar.b();
                                objB.getClass();
                                CTA cta = ((in.swiggy.android.track.v4.utils.f) objB).f67348a;
                                String link = cta != null ? cta.getLink() : null;
                                AnalyticsData analytics = cta != null ? cta.getAnalytics() : null;
                                if (link != null) {
                                    in.swiggy.android.track.v4.navigation.a.b(pVar.f67607l, link, null, 6);
                                }
                                in.swiggy.android.analytics.interfaces.a aVarJ4 = pVar.j4();
                                in.swiggy.android.analytics.interfaces.a aVarJ5 = pVar.j4();
                                if (analytics == null || (screenName = analytics.getScreenName()) == null) {
                                    screenName = pVar.f67606k;
                                }
                                if (analytics == null || (clickObjectName = analytics.getClickObjectName()) == null) {
                                    clickObjectName = "click-map-widget";
                                }
                                if (analytics == null || (value = analytics.getValue()) == null) {
                                    value = pVar.f67600e.f66964a;
                                }
                                if (analytics == null || (context2 = analytics.getContext()) == null) {
                                    context2 = "-";
                                }
                                String str = context2;
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                String str2 = pVar.D2;
                                String str3 = pVar.E2;
                                Map<String, String> extraData = analytics != null ? analytics.getExtraData() : null;
                                aVar.getClass();
                                aVarJ4.d(aVarJ5.s(screenName, clickObjectName, value, 9999, str, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str2, str3, extraData)));
                                return false;
                            }
                        });
                        sVar.f67297l = gVar;
                        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) sVar.f67288c).f85010f.getValue()).f84864a;
                        eVar.getClass();
                        com.google.android.gms.maps.g gVar2 = sVar.f67297l;
                        if (gVar2 != null && (e1VarH5 = gVar2.h()) != null) {
                            e1VarH5.H(false);
                        }
                        com.google.android.gms.maps.g gVar3 = sVar.f67297l;
                        if (gVar3 != null && (e1VarH4 = gVar3.h()) != null) {
                            e1VarH4.K(false);
                        }
                        com.google.android.gms.maps.g gVar4 = sVar.f67297l;
                        if (gVar4 != null && (e1VarH3 = gVar4.h()) != null) {
                            e1VarH3.E(false);
                        }
                        com.google.android.gms.maps.g gVar5 = sVar.f67297l;
                        if (gVar5 != null && (e1VarH2 = gVar5.h()) != null) {
                            e1VarH2.F(false);
                        }
                        com.google.android.gms.maps.g gVar6 = sVar.f67297l;
                        if (gVar6 != null && (e1VarH = gVar6.h()) != null) {
                            e1VarH.G(false);
                        }
                        double d2 = eVar.b;
                        double d3 = eVar.f85061a;
                        if (d3 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            com.google.android.exoplayer2.text.pgs.c cVarY = in.swiggy.android.utils.toolargetool.d.y(new LatLng(d3, d2), 16.0f);
                            com.google.android.gms.maps.g gVar7 = sVar.f67297l;
                            if (gVar7 != null) {
                                gVar7.i(cVarY);
                            }
                        }
                        Context context2 = context;
                        if (context2 != null) {
                            dagger.a aVar = sVar.f67289d.X1;
                            if (aVar == null) {
                                Intrinsics.l("initialLoadOptimizationConfigProvider");
                                throw null;
                            }
                            in.swiggy.android.track.v4.service.extension.maps.g.e(sVar, context2, gVar, ((in.swiggy.android.track.v4.performance.d) aVar.get()).a().f66927a);
                        }
                        function0.invoke();
                    }
                }
            });
        }
    }

    public final boolean f() {
        in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) this.f67289d.u1();
        return pVar.K2.c() && pVar.D4();
    }

    public final boolean g() {
        in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) this.f67289d.u1();
        return pVar.K2.f66480g && !pVar.D4();
    }

    public final boolean h() {
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67289d;
        return trackOrderFragmentV4.isAdded() && trackOrderFragmentV4.getView() != null;
    }

    public final void i(boolean z) {
        String str;
        if (this.t == z) {
            return;
        }
        this.t = z;
        com.payu.crashlogger.e.V(this);
        for (Triple triple : kotlin.collections.a0.j(new Triple(this.f67298m, this.v, this.w), new Triple(this.n, this.x, this.y), new Triple(this.o, this.u, null))) {
            com.google.android.gms.maps.model.e eVar = (com.google.android.gms.maps.model.e) triple.f87271a;
            in.swiggy.android.track.v4.data.mapwidget.model.a aVar = (in.swiggy.android.track.v4.data.mapwidget.model.a) triple.b;
            Bitmap bitmap = (Bitmap) triple.f87272c;
            if (aVar != null && (str = aVar.b) != null && !StringsKt.T(str)) {
                if (z) {
                    str = null;
                }
                Bitmap bitmapU = com.payu.crashlogger.e.u(this, bitmap, str, in.swiggy.android.track.i.other_pin);
                if (bitmapU != null && eVar != null) {
                    try {
                        eVar.d(in.swiggy.android.widget.clustercard.di.a.o(bitmapU));
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("TrackMapHandlerService", e2);
                    }
                }
            }
        }
    }

    public final void j(View view) {
        if (f() && h()) {
            this.a0 = new WeakReference(view);
            if (view.isLaidOut()) {
                n();
            } else {
                view.addOnLayoutChangeListener(new com.google.android.material.tabs.j(3, view, (Object) this));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019f  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x017f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0187  */
    /* JADX WARN: Code duplicated, block: B:96:0x018c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0190  */
    public final void k(in.swiggy.android.track.v4.data.mapwidget.model.c cVar) {
        Boolean boolValueOf;
        final s sVar;
        int i2;
        String str;
        com.google.android.gms.maps.model.e eVarV;
        LatLng latLng;
        LatLng latLng2;
        cVar.getClass();
        in.swiggy.android.track.v4.data.mapwidget.model.a aVar = cVar.b;
        in.swiggy.android.track.v4.data.mapwidget.model.a aVar2 = cVar.f66489c;
        in.swiggy.android.track.v4.data.mapwidget.model.a aVar3 = cVar.f66490d;
        LatLng latLng3 = aVar != null ? aVar.f66485c : null;
        LatLng latLng4 = aVar3 != null ? aVar3.f66485c : null;
        final int i3 = 1;
        final int i4 = 0;
        if (latLng3 == null || latLng4 == null) {
            boolValueOf = null;
        } else {
            float fD = in.swiggy.android.discovery.services.b0.D(latLng3, latLng4);
            SharedPreferences sharedPreferences = this.f67290e;
            sharedPreferences.getClass();
            String string = sharedPreferences.getString("swiggy_track_order_de_and_customer_distance", "30000");
            if (string == null) {
                string = "";
            }
            boolValueOf = Boolean.valueOf(fD < ((float) com.facebook.appevents.j.S(-1, string)));
        }
        boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
        if (aVar != null) {
            this.v = aVar;
            if (this.f67298m != null || (latLng2 = aVar.f66485c) == null) {
                sVar = this;
            } else {
                sVar = this;
                sVar.f67298m = com.payu.crashlogger.e.v(sVar, aVar.b, in.swiggy.android.track.i.other_pin, latLng2, false, new in.swiggy.android.track.v4.utils.e(aVar.f66486d));
            }
            com.payu.crashlogger.e.F(sVar.f67298m, aVar, sVar, new Function1(sVar) { // from class: in.swiggy.android.track.v4.service.extension.maps.a
                public final /* synthetic */ s b;

                {
                    this.b = sVar;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = i4;
                    s sVar2 = this.b;
                    Bitmap bitmap = (Bitmap) obj;
                    switch (i5) {
                        case 0:
                            bitmap.getClass();
                            sVar2.w = bitmap;
                            break;
                        default:
                            bitmap.getClass();
                            sVar2.y = bitmap;
                            break;
                    }
                    return Unit.f87273a;
                }
            });
        } else {
            sVar = this;
        }
        if (aVar2 != null) {
            sVar.x = aVar2;
            if (sVar.n == null && (latLng = aVar2.f66485c) != null) {
                sVar.n = com.payu.crashlogger.e.v(sVar, aVar2.b, in.swiggy.android.track.i.other_pin, latLng, false, new in.swiggy.android.track.v4.utils.c(aVar2.f66486d));
            }
            com.payu.crashlogger.e.F(sVar.n, aVar2, sVar, new Function1(sVar) { // from class: in.swiggy.android.track.v4.service.extension.maps.a
                public final /* synthetic */ s b;

                {
                    this.b = sVar;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = i3;
                    s sVar2 = this.b;
                    Bitmap bitmap = (Bitmap) obj;
                    switch (i5) {
                        case 0:
                            bitmap.getClass();
                            sVar2.w = bitmap;
                            break;
                        default:
                            bitmap.getClass();
                            sVar2.y = bitmap;
                            break;
                    }
                    return Unit.f87273a;
                }
            });
        }
        in.swiggy.android.track.v4.repository.e eVar = sVar.f67287a;
        in.swiggy.android.commons.utils.a aVar4 = sVar.f67296k;
        if (!zBooleanValue) {
            com.google.android.gms.maps.model.e eVar2 = sVar.o;
            if (eVar2 != null) {
                eVar2.c();
            }
            sVar.o = null;
            sVar.u = null;
        } else if (aVar3 != null) {
            LatLng latLng5 = aVar3.f66485c;
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar4).a();
            TrackOrderType trackOrderType = eVar.b;
            appTypeA.getClass();
            int i5 = trackOrderType == TrackOrderType.INSTAMART ? in.swiggy.android.track.i.scooter_im : com.bumptech.glide.d.h0(appTypeA) ? in.swiggy.android.track.i.scooter_toing : in.swiggy.android.track.i.scooter;
            sVar.u = aVar3;
            if (latLng5 != null && sVar.o == null) {
                sVar.o = com.payu.crashlogger.e.v(sVar, aVar3.b, i5, latLng5, true, new in.swiggy.android.track.v4.utils.d(aVar3.f66486d));
            }
            com.payu.crashlogger.e.F(sVar.o, aVar3, sVar, null);
            if (!cVar.f66495i && latLng5 != null) {
                in.swiggy.android.track.v4.service.extension.maps.g.c(sVar, latLng5, sVar.c());
            }
        }
        List<in.swiggy.android.track.v4.data.mapwidget.model.a> list = cVar.f66491e;
        ArrayList arrayList = sVar.r;
        arrayList.clear();
        for (in.swiggy.android.track.v4.data.mapwidget.model.a aVar5 : list) {
            LatLng latLng6 = aVar5.f66485c;
            if (latLng6 != null) {
                arrayList.add(latLng6);
            }
            String str2 = aVar5.b;
            if (str2 != null) {
                sVar.q = str2;
            }
        }
        if (arrayList.isEmpty()) {
            com.payu.crashlogger.e.q(sVar);
        } else {
            in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
            ArrayList arrayList2 = sVar.s;
            arrayList2.getClass();
            if (arrayList2.size() == arrayList.size()) {
                Iterator it = arrayList2.iterator();
                int i6 = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        LatLng latLngA = ((com.google.android.gms.maps.model.e) next).a();
                        latLngA.getClass();
                        if (in.swiggy.android.discovery.services.b0.N(latLngA, (LatLng) arrayList.get(i6))) {
                            com.payu.crashlogger.e.q(sVar);
                            for (Object obj : arrayList) {
                                i2 = i4 + 1;
                                if (i4 >= 0) {
                                    kotlin.collections.a0.p();
                                    throw null;
                                }
                                LatLng latLng7 = (LatLng) obj;
                                if (i4 == 0) {
                                    str = sVar.q;
                                } else {
                                    str = null;
                                }
                                eVarV = com.payu.crashlogger.e.v(sVar, str, in.swiggy.android.track.i.batched_order_icon, latLng7, false, new in.swiggy.android.track.v4.utils.b(null));
                                if (eVarV != null) {
                                    arrayList2.add(eVarV);
                                }
                                i4 = i2;
                            }
                        } else {
                            i6 = i7;
                        }
                    } else {
                        com.payu.crashlogger.e.V(sVar);
                    }
                }
            } else {
                com.payu.crashlogger.e.q(sVar);
                while (r4.hasNext()) {
                    i2 = i4 + 1;
                    if (i4 >= 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    LatLng latLng8 = (LatLng) obj;
                    if (i4 == 0) {
                        str = sVar.q;
                    } else {
                        str = null;
                    }
                    eVarV = com.payu.crashlogger.e.v(sVar, str, in.swiggy.android.track.i.batched_order_icon, latLng8, false, new in.swiggy.android.track.v4.utils.b(null));
                    if (eVarV != null) {
                        arrayList2.add(eVarV);
                    }
                    i4 = i2;
                }
            }
        }
        LatLng latLng9 = cVar.f66496j;
        LatLng latLng10 = aVar2 != null ? aVar2.f66485c : null;
        TrackOrderType trackOrderType2 = eVar.b;
        com.google.android.gms.maps.model.c cVar2 = sVar.p;
        if (latLng9 == null) {
            if (cVar2 != null) {
                cVar2.a();
                return;
            }
            return;
        }
        if (cVar2 != null || latLng10 == null) {
            return;
        }
        in.swiggy.android.track.utils.b bVar2 = in.swiggy.android.track.utils.b.f66413a;
        com.google.android.gms.maps.g gVar = sVar.f67297l;
        in.swiggy.android.mvvm.services.k kVar = sVar.f67291f;
        kVar.getClass();
        aVar4.getClass();
        float fN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
        float fD2 = in.swiggy.android.discovery.services.b0.D(latLng9, latLng10);
        float fN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_1_5dp);
        TrackOrderType trackOrderType3 = TrackOrderType.INSTAMART;
        int iA = trackOrderType2 == trackOrderType3 ? kVar.a(in.swiggy.android.dls.g.brightBlue) : com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar4).a()) ? kVar.a(in.swiggy.android.dls.g.candy_pink) : kVar.a(in.swiggy.android.commonsui.ui.f.swiggy_one);
        int iA2 = trackOrderType2 == trackOrderType3 ? kVar.a(in.swiggy.android.track.g.geofence_circle_blue_fill_light) : com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar4).a()) ? kVar.a(in.swiggy.android.track.g.geofence_circle_fill_color_toing) : kVar.a(in.swiggy.android.track.g.geofence_circle_fill_color);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new Dash(fN));
        arrayList3.add(new Gap(fN));
        CircleOptions circleOptions = new CircleOptions();
        circleOptions.f21206a = latLng10;
        circleOptions.b = fD2;
        circleOptions.f21207c = fN2;
        circleOptions.f21208d = iA;
        circleOptions.f21213i = arrayList3;
        circleOptions.f21209e = iA2;
        sVar.p = gVar != null ? gVar.a(circleOptions) : null;
    }

    public final void l(int i2, int i3, int i4) {
        Integer numA;
        u1 u1Var = this.z;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.z = null;
        this.T = 0;
        this.U = 0;
        com.google.android.gms.maps.g gVar = this.f67297l;
        if (gVar != null && h()) {
            TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67289d;
            int height = ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).T.getHeight();
            BottomSheetBehavior bottomSheetBehavior = this.X;
            int iA = bottomSheetBehavior != null ? bottomSheetBehavior.A() : 0;
            int iIntValue = (int) (((height - iA) * this.V) + iA);
            if (f() && (numA = a()) != null) {
                iIntValue = numA.intValue();
            }
            this.S = iIntValue;
            int i5 = this.R + this.Q;
            int i6 = this.P;
            gVar.q(i6, i5, i6, iIntValue);
            int iN = this.f67291f.n(f() ? in.swiggy.android.commonsui.ui.g.dimen_72dp : in.swiggy.android.commonsui.ui.g.dimen_40dp);
            LifecycleOwner viewLifecycleOwner = trackOrderFragmentV4.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            this.z = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TrackMapHandlerService$setupFullscreenMapCameraAndPadding$1(i4, this, i2, i3, iN, gVar, null), 3);
        }
    }

    public final void m(int i2, int i3, int i4, boolean z) {
        if (h()) {
            u1 u1Var = this.z;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.z = null;
            this.T = i2;
            this.U = i3;
            com.google.android.gms.maps.g gVar = this.f67297l;
            if (gVar == null) {
                return;
            }
            int i5 = this.W;
            gVar.q(i5, i5, i5, i5);
            try {
                com.google.android.exoplayer2.text.pgs.c cVarX = in.swiggy.android.utils.toolargetool.d.x(c(), i2, i3, i5);
                CameraPosition cameraPositionG = gVar.g();
                cameraPositionG.getClass();
                gVar.i(cVarX);
                CameraPosition cameraPositionG2 = gVar.g();
                cameraPositionG2.getClass();
                CameraPosition cameraPosition = new CameraPosition(cameraPositionG2.f21201a, cameraPositionG2.b - 1.2f, cameraPositionG2.f21202c, cameraPositionG2.f21203d);
                if (!z) {
                    gVar.i(in.swiggy.android.utils.toolargetool.d.v(cameraPosition));
                } else {
                    gVar.i(in.swiggy.android.utils.toolargetool.d.v(cameraPositionG));
                    gVar.e(in.swiggy.android.utils.toolargetool.d.v(cameraPosition), i4, null);
                }
            } catch (Throwable th) {
                in.swiggy.android.commons.utils.w.l("TrackMapHandlerService", th);
            }
        }
    }

    public final void n() {
        Integer numA;
        if (f() && (numA = a()) != null) {
            int iIntValue = numA.intValue();
            this.S = iIntValue;
            com.google.android.gms.maps.g gVar = this.f67297l;
            if (gVar != null) {
                int i2 = this.R + this.Q;
                int i3 = this.P;
                gVar.q(i3, i2, i3, iIntValue);
            }
            in.swiggy.android.track.v4.service.extension.maps.g.b(this, c(), false, 0, 12);
        }
    }

    public final void o(int i2) {
        Integer numA;
        if (!h() || this.t || g()) {
            return;
        }
        if (f() && (numA = a()) != null) {
            i2 = numA.intValue();
        }
        final com.google.android.gms.maps.g gVar = this.f67297l;
        if (gVar != null) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.S, i2);
            this.I = valueAnimatorOfInt;
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.track.v4.service.n
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    valueAnimator2.getClass();
                    s sVar = this.f67281a;
                    if (!sVar.h()) {
                        valueAnimator2.cancel();
                        return;
                    }
                    int i3 = sVar.P;
                    gVar.q(i3, sVar.R + sVar.Q, i3, Integer.parseInt(valueAnimator2.getAnimatedValue().toString()));
                }
            });
            valueAnimatorOfInt.addListener(new r(this, i2, gVar));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
        }
    }
}
