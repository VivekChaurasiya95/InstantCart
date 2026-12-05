package in.swiggy.android.track.v4.service;

import android.graphics.Color;
import com.google.android.gms.maps.model.Dash;
import com.google.android.gms.maps.model.Gap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.swiggylocation.animator.PolyLineAnimator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackMapHandlerService$showCurvedPolyline$1$1", f = "TrackMapHandlerService.kt", l = {318}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackMapHandlerService$showCurvedPolyline$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67098a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f67099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LatLng f67100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LatLng f67101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f67102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f67103g;

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.service.TrackMapHandlerService$showCurvedPolyline$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackMapHandlerService$showCurvedPolyline$1$1$1", f = "TrackMapHandlerService.kt", l = {320}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004* \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lkotlin/Pair;", "", "Lcom/google/android/gms/maps/model/LatLng;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67104a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LatLng f67105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ LatLng f67106d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f67107e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LatLng latLng, LatLng latLng2, boolean z, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f67105c = latLng;
            this.f67106d = latLng2;
            this.f67107e = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f67105c, this.f67106d, this.f67107e, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f67104a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
                LatLng latLng = this.f67105c;
                latLng.getClass();
                LatLng latLng2 = this.f67106d;
                latLng2.getClass();
                LatLng latLngI = in.swiggy.android.discovery.services.b0.I(latLng, latLng2, 16.0d);
                double d2 = latLng.b;
                double d3 = latLng.f21233a;
                double d4 = latLng2.b;
                double d5 = latLng2.f21233a;
                boolean z = this.f67107e;
                double d6 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                LatLng latLngI2 = in.swiggy.android.discovery.services.b0.I(latLng, latLng2, z ? 0.0d : 8.0d);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                while (d6 <= 1.0d) {
                    double d7 = 1.0d - d6;
                    double d8 = d7 * d7;
                    double d9 = d8 * d5;
                    double d10 = d7 * 2.0d * d6;
                    double d11 = d2;
                    double d12 = d6 * d6;
                    double d13 = d12 * d3;
                    double d14 = d8 * d4;
                    double d15 = d12 * d11;
                    arrayList.add(new LatLng(d13 + (latLngI.f21233a * d10) + d9, d15 + (latLngI.b * d10) + d14));
                    arrayList2.add(new LatLng((latLngI2.f21233a * d10) + d9 + d13, (d10 * latLngI2.b) + d14 + d15));
                    d6 += 0.001d;
                    d2 = d11;
                    d3 = d3;
                }
                Pair pair = new Pair(arrayList2, arrayList);
                this.b = null;
                this.f67104a = 1;
                if (hVar.emit(pair, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.service.TrackMapHandlerService$showCurvedPolyline$1$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackMapHandlerService$showCurvedPolyline$1$1$2", f = "TrackMapHandlerService.kt", l = {329}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "pointsPair", "Lkotlin/Pair;", "", "Lcom/google/android/gms/maps/model/LatLng;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends List<? extends LatLng>, ? extends List<? extends LatLng>>, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67108a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f67109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f67110d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ s f67111e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j2, boolean z, s sVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f67109c = j2;
            this.f67110d = z;
            this.f67111e = sVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f67109c, this.f67110d, this.f67111e, dVar);
            anonymousClass2.b = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Pair) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            ArrayList arrayListD;
            ArrayList arrayListD2;
            com.google.android.gms.maps.model.g gVarD;
            com.google.android.gms.maps.model.g gVarD2;
            s sVar = this.f67111e;
            in.swiggy.android.mvvm.services.k kVar = sVar.f67291f;
            Pair pair = (Pair) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f67108a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.b = pair;
                this.f67108a = 1;
                if (kotlinx.coroutines.n.l(this.f67109c, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            List list2 = (List) pair.f87263a;
            List list3 = (List) pair.b;
            List list4 = list2;
            if (list4 != null && !list4.isEmpty() && (list = list3) != null && !list.isEmpty()) {
                if (this.f67110d) {
                    sVar.d();
                    list2.getClass();
                    list3.getClass();
                    sVar.E = new ArrayList();
                    sVar.D = new ArrayList();
                    in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
                    com.google.android.gms.maps.g gVar = sVar.f67297l;
                    ArrayList arrayList = sVar.E;
                    int[] iArr = new int[60];
                    for (int i3 = 0; i3 < 60; i3++) {
                        iArr[i3] = Color.parseColor("#e2e2e2");
                    }
                    List listR = kotlin.collections.x.R(iArr);
                    in.swiggy.android.track.utils.b.b(gVar, listR, 0, in.swiggy.android.track.utils.b.e(listR.size(), list2.subList(0, list2.size())), arrayList, 8.0f, null);
                    ArrayList arrayListE = kotlin.collections.a0.e(Integer.valueOf(kVar.a(in.swiggy.android.track.g.saffron)), -1, Integer.valueOf(kVar.a(in.swiggy.android.track.g.dark_green)));
                    sVar.F = arrayListE;
                    in.swiggy.android.track.utils.b bVar2 = in.swiggy.android.track.utils.b.f66413a;
                    com.google.android.gms.maps.g gVar2 = sVar.f67297l;
                    ArrayList arrayList2 = sVar.D;
                    double dN = _COROUTINE.a.n((LatLng) CollectionsKt.U(list3), (LatLng) CollectionsKt.c0(list3));
                    if (dN < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        dN += 360.0d;
                    }
                    if (120.0d > dN || dN > 260.0d) {
                        List listN0 = CollectionsKt.n0(arrayListE);
                        int[] iArrD0 = CollectionsKt.D0(listN0.subList(0, arrayListE.size() - 1));
                        ArrayList arrayListD3 = in.swiggy.android.track.utils.b.d(Arrays.copyOf(iArrD0, iArrD0.length));
                        int[] iArrD1 = CollectionsKt.D0(listN0.subList(1, arrayListE.size()));
                        arrayListD = in.swiggy.android.track.utils.b.d(Arrays.copyOf(iArrD1, iArrD1.length));
                        arrayListD2 = arrayListD3;
                    } else {
                        int[] iArrD2 = CollectionsKt.D0(arrayListE.subList(0, arrayListE.size() - 1));
                        arrayListD2 = in.swiggy.android.track.utils.b.d(Arrays.copyOf(iArrD2, iArrD2.length));
                        int[] iArrD3 = CollectionsKt.D0(arrayListE.subList(1, arrayListE.size()));
                        arrayListD = in.swiggy.android.track.utils.b.d(Arrays.copyOf(iArrD3, iArrD3.length));
                    }
                    ArrayList arrayListE2 = in.swiggy.android.track.utils.b.e(arrayListD2.size(), list3.subList(0, list3.size() / 2));
                    in.swiggy.android.track.utils.b.b(gVar2, arrayListD2, 0, arrayListE2, arrayList2, 10.0f, new in.swiggy.android.compose.search.result.filters.v(arrayListE2, in.swiggy.android.track.utils.b.e(arrayListD.size(), list3.subList(list3.size() / 2, list3.size())), gVar2, arrayListD, arrayList2, 16));
                } else {
                    list2.getClass();
                    list3.getClass();
                    com.google.android.gms.maps.model.g gVar3 = sVar.B;
                    if (gVar3 != null) {
                        gVar3.b();
                    }
                    com.google.android.gms.maps.model.g gVar4 = sVar.C;
                    if (gVar4 != null) {
                        gVar4.b();
                    }
                    in.swiggy.android.track.utils.b bVar3 = in.swiggy.android.track.utils.b.f66413a;
                    com.google.android.gms.maps.g gVar5 = sVar.f67297l;
                    if (gVar5 != null) {
                        PolylineOptions polylineOptions = new PolylineOptions();
                        polylineOptions.f21267c = Color.argb(20, 0, 0, 0);
                        polylineOptions.b = 6.0f;
                        gVarD = gVar5.d(polylineOptions);
                    } else {
                        gVarD = null;
                    }
                    sVar.C = gVarD;
                    new PolyLineAnimator(gVarD, list2, 600).a(null);
                    com.google.android.gms.maps.g gVar6 = sVar.f67297l;
                    int iA = kVar.a(in.swiggy.android.commonsui.ui.f.blackGrape100);
                    float fT = ((in.swiggy.android.commons.utils.contextservice.b) sVar.f67293h).t() * 1.5f;
                    if (gVar6 != null) {
                        PolylineOptions polylineOptions2 = new PolylineOptions();
                        polylineOptions2.f21267c = iA;
                        polylineOptions2.b = fT;
                        gVarD2 = gVar6.d(polylineOptions2);
                    } else {
                        gVarD2 = null;
                    }
                    sVar.B = gVarD2;
                    List listJ = kotlin.collections.a0.j(new Dash(18.0f), new Gap(14.0f));
                    com.google.android.gms.maps.model.g gVar7 = sVar.B;
                    if (gVar7 != null) {
                        gVar7.c(listJ);
                    }
                    new PolyLineAnimator(sVar.B, list3, 700).a(null);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackMapHandlerService$showCurvedPolyline$1$1(s sVar, LatLng latLng, LatLng latLng2, boolean z, long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67099c = sVar;
        this.f67100d = latLng;
        this.f67101e = latLng2;
        this.f67102f = z;
        this.f67103g = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        TrackMapHandlerService$showCurvedPolyline$1$1 trackMapHandlerService$showCurvedPolyline$1$1 = new TrackMapHandlerService$showCurvedPolyline$1$1(this.f67099c, this.f67100d, this.f67101e, this.f67102f, this.f67103g, dVar);
        trackMapHandlerService$showCurvedPolyline$1$1.b = obj;
        return trackMapHandlerService$showCurvedPolyline$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackMapHandlerService$showCurvedPolyline$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67098a;
        s sVar = this.f67099c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            u1 u1Var = sVar.A;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.b = d0Var;
            this.f67098a = 1;
            if (kotlinx.coroutines.n.l(10L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        sVar.A = kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(kotlinx.coroutines.flow.i.n(new f0(new AnonymousClass1(this.f67100d, this.f67101e, this.f67102f, null)), in.swiggy.android.commons.utils.e.f31963d), new AnonymousClass2(this.f67103g, this.f67102f, sVar, null), 3), d0Var);
        return Unit.f87273a;
    }
}
