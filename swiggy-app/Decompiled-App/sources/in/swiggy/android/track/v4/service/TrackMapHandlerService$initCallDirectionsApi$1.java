package in.swiggy.android.track.v4.service;

import android.graphics.Color;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.SquareCap;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.swiggylocation.animator.PolyLineAnimator;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.koordinates.compass.directions.api.DirectionsDataOwner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackMapHandlerService$initCallDirectionsApi$1", f = "TrackMapHandlerService.kt", l = {434}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackMapHandlerService$initCallDirectionsApi$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67089a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.compass.directions.data.a f67090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LatLngBounds f67091d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackMapHandlerService$initCallDirectionsApi$1(s sVar, in.swiggy.koordinates.compass.directions.data.a aVar, LatLngBounds latLngBounds, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = sVar;
        this.f67090c = aVar;
        this.f67091d = latLngBounds;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackMapHandlerService$initCallDirectionsApi$1(this.b, this.f67090c, this.f67091d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackMapHandlerService$initCallDirectionsApi$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objC;
        in.swiggy.android.track.v4.repository.e eVar;
        in.swiggy.android.track.v4.repository.e eVar2;
        com.google.android.gms.maps.model.g gVarD;
        in.swiggy.koordinates.compass.directions.data.a aVar = this.f67090c;
        in.swiggy.koordinates.core.e eVar3 = aVar.b;
        s sVar = this.b;
        in.swiggy.android.analytics.newrelic.b bVar = sVar.f67294i;
        ArrayList arrayList = sVar.K;
        in.swiggy.android.track.v4.repository.e eVar4 = sVar.f67287a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67089a;
        Throwable th = null;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.koordinates.compass.directions.a aVar2 = sVar.f67292g;
            this.f67089a = 1;
            objC = aVar2.c(aVar, this);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objC = obj;
        }
        in.swiggy.koordinates.compass.directions.data.d dVar = (in.swiggy.koordinates.compass.directions.data.d) objC;
        if (dVar instanceof in.swiggy.koordinates.compass.directions.data.c) {
            in.swiggy.koordinates.compass.directions.data.c cVar = (in.swiggy.koordinates.compass.directions.data.c) dVar;
            DirectionsDataOwner directionsDataOwner = cVar.b;
            String str = (String) cVar.f84922c.get("route_id");
            in.swiggy.android.track.utils.b bVar2 = in.swiggy.android.track.utils.b.f66413a;
            arrayList.getClass();
            arrayList.clear();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            List list = cVar.f84921a;
            ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                in.swiggy.koordinates.core.e eVar5 = (in.swiggy.koordinates.core.e) it.next();
                arrayList4.add(new LatLng(eVar5.f85061a, eVar5.b));
                it = it;
                th = th;
                bVar = bVar;
                eVar4 = eVar4;
            }
            in.swiggy.android.analytics.newrelic.b bVar3 = bVar;
            in.swiggy.android.track.v4.repository.e eVar6 = eVar4;
            Throwable th2 = th;
            arrayList3.addAll(arrayList4);
            arrayList2.add(arrayList3);
            arrayList.addAll(arrayList2);
            in.swiggy.android.track.utils.b bVar4 = in.swiggy.android.track.utils.b.f66413a;
            String str2 = sVar.L;
            directionsDataOwner.getClass();
            LatLngBounds latLngBounds = this.f67091d;
            if (str2 != null || directionsDataOwner == DirectionsDataOwner.LOCAL || directionsDataOwner == DirectionsDataOwner.IN_MEMORY) {
                eVar = eVar6;
                in.swiggy.android.track.v4.service.extension.maps.g.d(sVar, aVar, !Intrinsics.e(str, sVar.L), latLngBounds);
            } else {
                in.swiggy.android.track.v4.service.extension.maps.g.c(sVar, new LatLng(eVar3.f85061a, eVar3.b), latLngBounds);
                LatLng latLngG = in.swiggy.android.track.utils.b.g(eVar3);
                int i3 = 0;
                in.swiggy.android.track.v4.service.extension.maps.d dVar2 = new in.swiggy.android.track.v4.service.extension.maps.d(sVar, aVar, 0);
                com.google.android.gms.maps.model.g gVar = sVar.J;
                if (gVar != null) {
                    gVar.b();
                }
                for (Object obj2 : arrayList) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        kotlin.collections.a0.p();
                        throw th2;
                    }
                    ArrayList arrayList5 = (ArrayList) obj2;
                    if (i3 == 0) {
                        PolylineOptions polylineOptions = new PolylineOptions();
                        polylineOptions.b = 10.0f;
                        polylineOptions.f21272h = new SquareCap();
                        polylineOptions.f21273i = new SquareCap();
                        polylineOptions.f21274j = 2;
                        com.google.android.gms.maps.g gVar2 = sVar.f67297l;
                        if (gVar2 != null) {
                            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) sVar.f67296k).a();
                            eVar2 = eVar6;
                            TrackOrderType trackOrderType = eVar2.b;
                            appTypeA.getClass();
                            polylineOptions.f21267c = Color.parseColor(com.bumptech.glide.d.h0(appTypeA) ? "#000000" : trackOrderType == TrackOrderType.INSTAMART ? "#FF0050FF" : "#e46d47");
                            gVarD = gVar2.d(polylineOptions);
                        } else {
                            eVar2 = eVar6;
                            gVarD = th2;
                        }
                        if (gVarD != 0) {
                            new PolyLineAnimator(gVarD, arrayList5, 1200).a(new in.swiggy.android.track.v4.service.extension.maps.f(sVar, gVarD, latLngG, latLngBounds, 0));
                            sVar.J = gVarD;
                            dVar2.invoke();
                        }
                    } else {
                        eVar2 = eVar6;
                    }
                    i3 = i4;
                    eVar6 = eVar2;
                }
                eVar = eVar6;
            }
            sVar.L = str;
            if (str == null) {
                str = "null";
            }
            Pair pair = new Pair("directions-remote-route_id", str);
            String str3 = eVar.f66964a;
            if (str3 == null) {
                str3 = "-";
            }
            bVar3.a("directions_events", p0.i(pair, new Pair("directions-api-orderId", str3), new Pair("directions_data_source", directionsDataOwner.name())));
        } else {
            if (!(dVar instanceof in.swiggy.koordinates.compass.directions.data.b)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            bVar.a(sVar.f67295j, p0.i(new Pair("directions-error-message", ((in.swiggy.koordinates.compass.directions.data.b) dVar).f84920a), new Pair("directions-api-orderId", eVar4.f66964a)));
        }
        return Unit.f87273a;
    }
}
