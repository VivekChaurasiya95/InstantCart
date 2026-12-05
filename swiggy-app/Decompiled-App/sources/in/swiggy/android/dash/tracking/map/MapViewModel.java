package in.swiggy.android.dash.tracking.map;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.j;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzk;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.dash.timeline.list.viewModel.component.n;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.mvvm.home.e1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.swiggylocation.animator.MarkerPositionAnimator;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.timeline.model.Callout;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0007\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/dash/tracking/map/MapViewModel;", "", "", "bottomPadding", "", "setBottomPadding", "(I)V", "in/swiggy/android/dash/tracking/map/h", "in/swiggy/android/dash/tracking/map/g", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MapViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.google.directions.c f41296a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f41297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.disposables.a f41298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f41299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f41300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.gms.maps.g f41301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PolylineOptions f41302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f41303i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f41304j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f41305k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f41306l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f41307m;
    public int n;
    public final int o;
    public String p;
    public String q;
    public OrderInfo r;
    public final ArrayList s;
    public final io.reactivex.processors.c t;
    public final boolean u;

    public MapViewModel(in.swiggy.android.tejas.feature.google.directions.c cVar, k kVar, a aVar, io.reactivex.disposables.a aVar2, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.a aVar3) {
        kVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        aVar3.getClass();
        this.f41296a = cVar;
        this.b = kVar;
        this.f41297c = aVar;
        this.f41298d = aVar2;
        this.f41299e = true;
        this.f41300f = new h();
        PolylineOptions polylineOptions = new PolylineOptions();
        polylineOptions.f21267c = kVar.a(in.swiggy.android.commonsui.ui.f.candy_blue90);
        polylineOptions.b = 10.0f;
        this.f41302h = polylineOptions;
        this.f41303i = aVar.o - (kVar.n(in.swiggy.android.commonsui.ui.g.dimen_42dp) * 2);
        int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp);
        this.f41304j = ((aVar.p - iN) - kVar.n(in.swiggy.android.commonsui.ui.g.dimen_56dp)) - ((int) (((double) kVar.n(in.swiggy.android.commonsui.ui.g.dimen_154dp)) * 0.8d));
        this.f41305k = new ObservableBoolean(false);
        this.f41306l = kVar.n(in.swiggy.android.commonsui.ui.g.tracking_map_padding_left);
        this.f41307m = kVar.n(in.swiggy.android.commonsui.ui.g.tracking_map_padding_top);
        this.n = kVar.n(in.swiggy.android.commonsui.ui.g.tracking_map_padding_right);
        this.o = kVar.n(in.swiggy.android.commonsui.ui.g.tracking_map_padding_bottom);
        this.p = "icon.type.normal";
        this.q = "eta.on.delivery";
        this.s = new ArrayList();
        this.t = new io.reactivex.processors.c();
        this.u = j.O(sharedPreferences.getString("use_lp_directions_dash_android", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
    }

    public static int e(LatLng latLng, List list) {
        if (list == null) {
            return -1;
        }
        androidx.core.util.b bVarQ = l.q(latLng, list);
        int size = list.size();
        Object obj = bVarQ.b;
        obj.getClass();
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0 || iIntValue >= size) {
            return -1;
        }
        Integer num = (Integer) bVarQ.b;
        int iIntValue2 = num != null ? num.intValue() : Integer.MAX_VALUE;
        int i2 = iIntValue2 + 1;
        return i2 < list.size() ? i2 : iIntValue2;
    }

    public static int f(Integer num) {
        if (num != null && num.intValue() == 1) {
            return in.swiggy.android.dash.g.ic_home_pin;
        }
        if (num != null && num.intValue() == 2) {
            return in.swiggy.android.dash.g.ic_work_pin;
        }
        if (num != null && num.intValue() == 4) {
            return in.swiggy.android.dash.g.ic_other_pin;
        }
        return (num != null && num.intValue() == 3) ? in.swiggy.android.dash.g.ic_other_pin : in.swiggy.android.dash.g.ic_other_pin;
    }

    public static MarkerOptions h(Bitmap bitmap, LatLng latLng) {
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.f21238d = bitmap != null ? in.swiggy.android.widget.clustercard.di.a.o(bitmap) : null;
        markerOptions.x1(latLng);
        markerOptions.a(0.44f);
        return markerOptions;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    public static void l(MapViewModel mapViewModel, LatLng latLng, LatLng latLng2, String str, Integer num, String str2, String str3, OrderInfo orderInfo, boolean z, int i2) {
        com.google.android.gms.maps.g gVar;
        com.google.android.gms.maps.model.e eVarB;
        com.google.android.gms.maps.g gVar2;
        String str4 = (i2 & 64) != 0 ? "eta.on.delivery" : "eta.on.pickup";
        if ((i2 & 256) != 0) {
            z = false;
        }
        k kVar = mapViewModel.b;
        h hVar = mapViewModel.f41300f;
        mapViewModel.p = str3;
        mapViewModel.q = str4;
        mapViewModel.r = orderInfo;
        if (mapViewModel.f41301g != null) {
            hVar.f41329e = str2;
            hVar.b = latLng2;
            hVar.f41327c = latLng;
            mapViewModel.a(latLng2, str2);
            a aVar = mapViewModel.f41297c;
            if (Intrinsics.e(mapViewModel.p, "icon.type.pudo")) {
                if (latLng == null || (gVar2 = mapViewModel.f41301g) == null) {
                    eVarB = null;
                } else {
                    eVarB = gVar2.b(h(aVar.e(aVar.f("B"), str), latLng));
                }
            } else if (latLng == null || (gVar = mapViewModel.f41301g) == null) {
                eVarB = null;
            } else {
                eVarB = gVar.b(h(aVar.d(f(num), str), latLng));
            }
            hVar.f41331g = eVarB;
            hVar.f41333i = num;
            hVar.f41326a |= 2;
            List listG = mapViewModel.g(hVar.b, hVar.f41327c, hVar.f41328d);
            if (listG != null) {
                LatLng[] latLngArr = (LatLng[]) listG.toArray(new LatLng[0]);
                com.google.android.exoplayer2.text.pgs.c cVarX = in.swiggy.android.utils.toolargetool.d.x(b0.A((LatLng[]) Arrays.copyOf(latLngArr, latLngArr.length)), mapViewModel.f41303i, mapViewModel.f41304j, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                com.google.android.gms.maps.g gVar3 = mapViewModel.f41301g;
                if (gVar3 != null) {
                    gVar3.l(new d(mapViewModel));
                }
                boolean z2 = mapViewModel.f41305k.b;
                com.google.android.gms.maps.g gVar4 = mapViewModel.f41301g;
                if (z2) {
                    if (gVar4 != null) {
                        gVar4.e(cVarX, 1000, null);
                    }
                } else if (gVar4 != null) {
                    gVar4.i(cVarX);
                }
            }
        }
        if (z) {
            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_50dp);
            mapViewModel.f41307m = iN;
            com.google.android.gms.maps.g gVar5 = mapViewModel.f41301g;
            if (gVar5 != null) {
                gVar5.q(mapViewModel.f41306l, iN, mapViewModel.o, mapViewModel.n);
            }
        }
    }

    public final void a(LatLng latLng, String str) {
        com.google.android.gms.maps.g gVar;
        h hVar = this.f41300f;
        if ((hVar.f41326a & 1) != 0) {
            return;
        }
        boolean zE = Intrinsics.e(this.p, "icon.type.pudo");
        a aVar = this.f41297c;
        com.google.android.gms.maps.model.e eVarB = null;
        if (zE) {
            if (latLng != null && (gVar = this.f41301g) != null) {
                eVarB = gVar.b(h(aVar.e(aVar.f("A"), str), latLng));
            }
        } else if (latLng != null) {
            int i2 = in.swiggy.android.dash.g.ic_store_pin;
            com.google.android.gms.maps.g gVar2 = this.f41301g;
            if (gVar2 != null) {
                eVarB = gVar2.b(h(aVar.d(i2, str), latLng));
            }
        }
        hVar.f41330f = eVarB;
        hVar.f41326a |= 1;
    }

    public final void b(ArrayList arrayList, t tVar) {
        h hVar = this.f41300f;
        com.google.android.gms.maps.model.e eVar = hVar.f41332h;
        if (eVar != null) {
            b0.p(eVar, (LatLng) CollectionsKt.firstOrNull(arrayList), 4);
        }
        in.swiggy.android.compose.cartcrouton.f fVar = new in.swiggy.android.compose.cartcrouton.f(tVar, 29);
        List listG = g(hVar.b, hVar.f41327c, hVar.f41328d);
        if (listG != null) {
            c(listG, new in.swiggy.android.dash.tracking.cards.viewmodels.l(1, this, fVar), new in.swiggy.android.composer.feature.voiceSearch.ui.f(4, fVar));
        }
    }

    public final void c(List list, Function0 function0, Function0 function1) {
        LatLng[] latLngArr = (LatLng[]) list.toArray(new LatLng[0]);
        com.google.android.exoplayer2.text.pgs.c cVarX = in.swiggy.android.utils.toolargetool.d.x(b0.A((LatLng[]) Arrays.copyOf(latLngArr, latLngArr.length)), this.f41303i, this.f41304j, this.b.n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
        com.google.android.gms.maps.g gVar = this.f41301g;
        if (gVar != null) {
            gVar.e(cVarX, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, new in.swiggy.android.web.intentChooser.a(17, function0, function1));
        }
    }

    public final void d(LatLng latLng, ArrayList arrayList) {
        h hVar = this.f41300f;
        com.google.android.gms.maps.model.g gVar = hVar.f41334j;
        if (gVar != null) {
            gVar.b();
        }
        PolylineOptions polylineOptions = this.f41302h;
        polylineOptions.f21266a.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            polylineOptions.f21266a.add((LatLng) it.next());
        }
        com.google.android.gms.maps.g gVar2 = this.f41301g;
        if (gVar2 != null) {
            com.google.android.gms.maps.model.g gVarD = gVar2.d(polylineOptions);
            hVar.f41334j = gVarD;
            t tVar = new t(12, gVarD, arrayList, this);
            hVar.f41328d = latLng;
            com.google.android.gms.maps.model.e eVar = hVar.f41332h;
            if (Intrinsics.e(eVar != null ? eVar.a() : null, latLng)) {
                b(arrayList, tVar);
                return;
            }
            com.google.android.gms.maps.model.e eVar2 = hVar.f41332h;
            if (eVar2 != null) {
                b0.q(eVar2, latLng, 600L, new t(11, this, arrayList, tVar));
            }
        }
    }

    public final List g(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        OrderInfo orderInfo = this.r;
        String status = orderInfo != null ? orderInfo.getStatus() : null;
        if (Intrinsics.e(status, "DELIVERY_CONFIRMED") && latLng3 != null && latLng != null) {
            return a0.j(latLng3, latLng);
        }
        if (Intrinsics.e(status, "DELIVERY_PICKEDUP") && latLng3 != null && latLng2 != null) {
            return a0.j(latLng3, latLng2);
        }
        if (latLng != null && latLng2 != null) {
            return a0.j(latLng, latLng2);
        }
        if (latLng != null) {
            return z.c(latLng);
        }
        if (latLng2 != null) {
            return z.c(latLng2);
        }
        return null;
    }

    public final void i(LatLng latLng) {
        h hVar = this.f41300f;
        com.google.android.gms.maps.model.g gVar = hVar.f41334j;
        if (gVar != null) {
            gVar.b();
        }
        this.f41302h.f21266a.clear();
        hVar.f41328d = latLng;
        com.google.android.gms.maps.model.e eVar = hVar.f41332h;
        if (eVar != null) {
            b0.q(eVar, latLng, 600L, new c(this, 1));
        }
    }

    public final void j(com.google.android.gms.maps.g gVar) {
        e1 e1VarH = gVar.h();
        if (e1VarH != null) {
            e1VarH.H(false);
        }
        e1 e1VarH2 = gVar.h();
        if (e1VarH2 != null) {
            e1VarH2.K(false);
        }
        e1 e1VarH3 = gVar.h();
        if (e1VarH3 != null) {
            e1VarH3.E(false);
        }
        e1 e1VarH4 = gVar.h();
        if (e1VarH4 != null) {
            e1VarH4.F(false);
        }
        e1 e1VarH5 = gVar.h();
        if (e1VarH5 != null) {
            e1VarH5.G(false);
        }
        gVar.q(this.f41306l, this.f41307m, this.o, this.n);
        gVar.m(new d(this));
        gVar.p(new d(this));
        this.f41301g = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:225:0x039c  */
    /* JADX WARN: Code duplicated, block: B:226:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:229:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:233:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:234:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:256:0x03ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(in.swiggy.android.tejas.feature.tracking.model.consumable.c cVar) {
        Object[] objArr;
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        Bitmap bitmapA;
        com.google.android.gms.maps.model.b bVarO;
        com.google.android.gms.maps.model.e eVarB;
        Callout calloutA;
        String type;
        LayoutInflater layoutInflater;
        View view;
        View view2;
        View view3;
        View view4;
        ImageView imageView;
        TextView textView;
        int i2;
        TextView textView2;
        View view5;
        Boolean hasInfo;
        List list;
        int iE;
        com.google.android.gms.maps.model.e eVarB2;
        cVar.getClass();
        LatLng latLngD = cVar.d();
        Integer numA = cVar.a();
        List listC = cVar.c();
        boolean zE = cVar.e();
        h hVar = this.f41300f;
        if (Intrinsics.e(latLngD, hVar.f41328d)) {
            return;
        }
        OrderInfo orderInfo = this.r;
        boolean zE2 = Intrinsics.e(orderInfo != null ? orderInfo.getJobType() : null, OrderInfo.JOB_TYPE_INSTAMART);
        OrderInfo orderInfo2 = this.r;
        int i3 = 0;
        boolean z3 = true;
        char c2 = 1;
        if (Intrinsics.e(orderInfo2 != null ? orderInfo2.getOrderType() : null, OrderInfo.ORDER_TYPE_DASH_BUY)) {
            OrderInfo orderInfo3 = this.r;
            if (j.C(orderInfo3 != null ? orderInfo3.getIsBuyAnythingOder() : null)) {
                objArr = true;
            } else {
                objArr = false;
            }
        } else {
            objArr = false;
        }
        if (zE2 || objArr == true) {
            a(hVar.b, hVar.f41329e);
        } else {
            m(numA);
        }
        LatLng latLng = hVar.f41327c;
        if (latLngD == null || latLng == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(b0.D(latLngD, latLng) < 50000.0f);
        }
        if (boolValueOf != null ? boolValueOf.booleanValue() : false) {
            if (((hVar.f41326a & 16) != 0) == false) {
                if (latLngD != null) {
                    int i4 = in.swiggy.android.commonsui.ui.h.scooter_pin;
                    com.google.android.gms.maps.g gVar = this.f41301g;
                    if (gVar != null) {
                        MarkerOptions markerOptions = new MarkerOptions();
                        markerOptions.f21243i = true;
                        try {
                            zzk zzkVar = in.swiggy.android.widget.clustercard.di.a.f69296a;
                            c0.j(zzkVar, "IBitmapDescriptorFactory is not initialized");
                            markerOptions.f21238d = new com.google.android.gms.maps.model.b(zzkVar.zzk(i4));
                            markerOptions.f21236a = latLngD;
                            markerOptions.f21239e = 0.5f;
                            markerOptions.f21240f = 0.5f;
                            eVarB2 = gVar.b(markerOptions);
                        } catch (RemoteException e2) {
                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                            return;
                        }
                    } else {
                        eVarB2 = null;
                    }
                } else {
                    eVarB2 = null;
                }
                hVar.f41328d = latLngD;
                hVar.f41332h = eVarB2;
                hVar.f41326a |= 16;
            }
        }
        ConsumerSingleObserver consumerSingleObserver = hVar.f41335k;
        if (consumerSingleObserver == null || consumerSingleObserver.isDisposed()) {
            consumerSingleObserver = null;
        }
        if (consumerSingleObserver != null) {
            DisposableHelper.dispose(consumerSingleObserver);
        }
        List list2 = listC;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((in.swiggy.android.tejas.feature.tracking.model.consumable.b) it.next()).b());
        }
        int i5 = 2;
        if (zE) {
            LatLng latLng2 = hVar.f41327c;
            if (latLngD != null && latLng2 != null) {
                ArrayList arrayList2 = hVar.f41336l;
                Iterator it2 = arrayList2.iterator();
                int i6 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        list = null;
                        i6 = -1;
                        break;
                    }
                    Object next = it2.next();
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        a0.p();
                        throw null;
                    }
                    list = null;
                    LatLng latLng3 = (LatLng) l.q(latLngD, new ArrayList((ArrayList) next)).f9858a;
                    if ((latLng3 != null ? b0.D(latLng3, latLngD) : Float.MAX_VALUE) < 30.0f) {
                        break;
                    } else {
                        i6 = i7;
                    }
                }
                if (i6 != -1 && i6 != hVar.f41337m) {
                    Object obj = arrayList2.get(i6);
                    obj.getClass();
                    ArrayList arrayList3 = (ArrayList) obj;
                    arrayList2.remove(arrayList3);
                    arrayList2.add(0, arrayList3);
                }
                if (i6 == -1) {
                    if (!this.f41299e || b0.D(latLngD, latLng2) >= 30000.0f) {
                        i(latLngD);
                    } else {
                        io.reactivex.internal.operators.single.d dVar = new io.reactivex.internal.operators.single.d(this.f41296a.a(latLngD, latLng2, arrayList, this.u).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0);
                        ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new n(new b(this, latLngD, 0), i5), new n(new b(this, latLngD, 1), 3));
                        dVar.c(consumerSingleObserver2);
                        hVar.f41335k = consumerSingleObserver2;
                    }
                    ConsumerSingleObserver consumerSingleObserver3 = hVar.f41335k;
                    if (consumerSingleObserver3 != null) {
                        this.f41298d.b(consumerSingleObserver3);
                    }
                } else if (i6 != hVar.f41337m) {
                    ArrayList arrayList4 = (ArrayList) CollectionsKt.firstOrNull(arrayList2);
                    if (arrayList4 != null && (iE = e(latLngD, arrayList4)) > 0) {
                        ArrayList arrayList5 = new ArrayList(arrayList4);
                        arrayList5.subList(0, iE).clear();
                        d(latLngD, arrayList5);
                    }
                } else {
                    com.google.android.gms.maps.model.g gVar2 = hVar.f41334j;
                    int iE2 = e(latLngD, gVar2 != null ? gVar2.a() : list);
                    hVar.f41328d = latLngD;
                    new MarkerPositionAnimator(hVar.f41332h, hVar.f41334j, iE2).b(new c(this, i3), list, 0L);
                }
            }
        } else {
            i(latLngD);
        }
        if (listC.isEmpty()) {
            List listG = g(hVar.b, hVar.f41327c, hVar.f41328d);
            if (listG != null) {
                c(listG, new in.swiggy.android.dash.tracking.cards.viewmodels.l(c2 == true ? 1 : 0, this, null), new in.swiggy.android.composer.feature.voiceSearch.ui.f(4, null));
                return;
            }
            return;
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ArrayList arrayList6 = this.s;
        Iterator it3 = arrayList6.iterator();
        while (it3.hasNext()) {
            ((com.google.android.gms.maps.model.e) it3.next()).c();
        }
        arrayList6.clear();
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            in.swiggy.android.tejas.feature.tracking.model.consumable.b bVar = (in.swiggy.android.tejas.feature.tracking.model.consumable.b) it4.next();
            Callout calloutA2 = bVar.a();
            String type2 = calloutA2 != null ? calloutA2.getType() : null;
            String string = ((Intrinsics.e(type2, "BATCHING_NO_RUSH") || Intrinsics.e(type2, "BATCHING_ON_DEMAND")) ? in.swiggy.android.dash.b.f40762a : null) != null ? this.b.getString(in.swiggy.android.dash.l.delivering_order_nearby) : null;
            if (bVar.a() == null || ref$BooleanRef.f87424a) {
                z = false;
            } else {
                ref$BooleanRef.f87424a = z3;
                z = z3;
            }
            Callout calloutA3 = bVar.a();
            boolean zBooleanValue = (calloutA3 == null || (hasInfo = calloutA3.getHasInfo()) == null) ? false : hasInfo.booleanValue();
            com.google.android.gms.maps.g gVar3 = this.f41301g;
            if (gVar3 != null) {
                MarkerOptions markerOptions2 = new MarkerOptions();
                markerOptions2.f21243i = z3;
                a aVar = this.f41297c;
                z2 = z3;
                FragmentActivity activity = aVar.f41308a.getActivity();
                if (activity == null || (layoutInflater = activity.getLayoutInflater()) == null) {
                    ref$BooleanRef = ref$BooleanRef;
                    it4 = it4;
                } else {
                    WeakReference weakReference = aVar.f41317k;
                    if (weakReference == null || ((View) weakReference.get()) == null) {
                        aVar.f41317k = new WeakReference(layoutInflater.inflate(in.swiggy.android.dash.i.layout_intermediate_marker, (ViewGroup) null, false));
                        WeakReference weakReference2 = aVar.f41317k;
                        aVar.f41319m = new WeakReference((weakReference2 == null || (view3 = (View) weakReference2.get()) == null) ? null : (ImageView) view3.findViewById(in.swiggy.android.dash.h.i_image));
                        WeakReference weakReference3 = aVar.f41317k;
                        aVar.f41318l = new WeakReference((weakReference3 == null || (view2 = (View) weakReference3.get()) == null) ? null : view2.findViewById(in.swiggy.android.dash.h.container));
                        WeakReference weakReference4 = aVar.f41317k;
                        aVar.n = new WeakReference((weakReference4 == null || (view = (View) weakReference4.get()) == null) ? null : (TextView) view.findViewById(in.swiggy.android.dash.h.message));
                    }
                    WeakReference weakReference5 = aVar.f41318l;
                    if (weakReference5 != null && (view5 = (View) weakReference5.get()) != null) {
                        view5.setVisibility((!z || string == null || StringsKt.T(string)) ? 8 : 0);
                    }
                    WeakReference weakReference6 = aVar.n;
                    if (weakReference6 != null && (textView = (TextView) weakReference6.get()) != null) {
                        if (string == null || StringsKt.T(string)) {
                            i2 = 8;
                        } else {
                            WeakReference weakReference7 = aVar.n;
                            if (weakReference7 != null && (textView2 = (TextView) weakReference7.get()) != null) {
                                textView2.setText(string);
                            }
                            i2 = 0;
                        }
                        textView.setVisibility(i2);
                    }
                    WeakReference weakReference8 = aVar.f41319m;
                    if (weakReference8 != null && (imageView = (ImageView) weakReference8.get()) != null) {
                        imageView.setVisibility(zBooleanValue ? 0 : 8);
                    }
                    WeakReference weakReference9 = aVar.f41317k;
                    if (weakReference9 != null && (view4 = (View) weakReference9.get()) != null) {
                        bitmapA = a.a(view4);
                    }
                    if (bitmapA != null) {
                        bVarO = in.swiggy.android.widget.clustercard.di.a.o(bitmapA);
                    } else {
                        bVarO = null;
                    }
                    markerOptions2.f21238d = bVarO;
                    markerOptions2.x1(bVar.b());
                    eVarB = gVar3.b(markerOptions2);
                    if (eVarB == null) {
                        if (z && zBooleanValue) {
                            calloutA = bVar.a();
                            if (calloutA != null) {
                                type = calloutA.getType();
                            } else {
                                type = null;
                            }
                            eVarB.g(type);
                        }
                        arrayList6.add(eVarB);
                    }
                }
                bitmapA = null;
                if (bitmapA != null) {
                    bVarO = in.swiggy.android.widget.clustercard.di.a.o(bitmapA);
                } else {
                    bVarO = null;
                }
                markerOptions2.f21238d = bVarO;
                markerOptions2.x1(bVar.b());
                eVarB = gVar3.b(markerOptions2);
                if (eVarB == null) {
                    if (z) {
                        calloutA = bVar.a();
                        if (calloutA != null) {
                            type = calloutA.getType();
                        } else {
                            type = null;
                        }
                        eVarB.g(type);
                    }
                    arrayList6.add(eVarB);
                }
            } else {
                ref$BooleanRef = ref$BooleanRef;
                it4 = it4;
                z2 = z3;
            }
            z3 = z2;
            ref$BooleanRef = ref$BooleanRef;
            it4 = it4;
        }
        boolean z4 = z3;
        LatLng latLng4 = hVar.f41328d;
        if (latLng4 != null) {
            LatLng[] latLngArr = new LatLng[2];
            latLngArr[0] = latLng4;
            latLngArr[z4 ? 1 : 0] = CollectionsKt.U(arrayList);
            c(a0.j(latLngArr), new in.swiggy.android.dash.timeline.list.viewModel.f(19), new in.swiggy.android.dash.timeline.list.viewModel.f(20));
        }
    }

    public final void m(Integer num) {
        com.google.android.gms.maps.model.e eVar;
        Bitmap bitmapB;
        boolean zE = Intrinsics.e(this.q, "eta.on.pickup");
        a aVar = this.f41297c;
        k kVar = this.b;
        h hVar = this.f41300f;
        if (zE) {
            eVar = hVar.f41330f;
            if (Intrinsics.e(this.p, "icon.type.pudo")) {
                bitmapB = aVar.c(aVar.f("A"), num != null ? kVar.d(in.swiggy.android.commonsui.ui.n.track_eta, num) : null);
            } else {
                bitmapB = aVar.b(in.swiggy.android.dash.g.ic_store_pin, num != null ? kVar.d(in.swiggy.android.commonsui.ui.n.track_eta, num) : null);
            }
        } else {
            eVar = hVar.f41331g;
            Integer num2 = hVar.f41333i;
            if (Intrinsics.e(this.p, "icon.type.pudo")) {
                bitmapB = aVar.c(aVar.f("B"), num != null ? kVar.d(in.swiggy.android.commonsui.ui.n.track_eta, num) : null);
            } else {
                bitmapB = aVar.b(f(num2), num != null ? kVar.d(in.swiggy.android.commonsui.ui.n.track_eta, num) : null);
            }
        }
        if (eVar != null) {
            eVar.d(bitmapB != null ? in.swiggy.android.widget.clustercard.di.a.o(bitmapB) : null);
        }
    }

    @Keep
    public final void setBottomPadding(int bottomPadding) {
        com.google.android.gms.maps.g gVar = this.f41301g;
        if (gVar != null) {
            gVar.q(this.f41306l, this.f41307m, this.o, bottomPadding);
        }
    }
}
