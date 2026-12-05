package com.google.maps.android.compose;

import android.content.Context;
import androidx.compose.foundation.layout.a2;
import androidx.compose.runtime.c0;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.u1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.ButtCap;
import com.google.android.gms.maps.model.LatLng;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k {
    public static final void a(final androidx.compose.ui.q qVar, final c cVar, Function0 function0, final q qVar2, final t tVar, g gVar, Function1 function1, Function1 function2, Function0 function3, Function0 function4, Function1 function5, Function1 function6, final a2 a2Var, final Function2 function7, androidx.compose.runtime.m mVar, final int i2) {
        final Function0 function8;
        final Function1 function9;
        final g gVar2;
        final Function1 function10;
        final Function1 function11;
        final Function0 function12;
        final Function0 function13;
        final Function1 function14;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1659788394);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | 68992 | (i0Var.g(tVar) ? 1048576 : 524288) | 918552576;
        i0Var.g(a2Var);
        i0Var.e0();
        if ((i2 & 1) == 0 || i0Var.F()) {
            GoogleMapKt$GoogleMap$1 googleMapKt$GoogleMap$1 = GoogleMapKt$GoogleMap$1.b;
            g gVar3 = g.f23406a;
            GoogleMapKt$GoogleMap$2 googleMapKt$GoogleMap$2 = GoogleMapKt$GoogleMap$2.b;
            GoogleMapKt$GoogleMap$3 googleMapKt$GoogleMap$3 = GoogleMapKt$GoogleMap$3.b;
            GoogleMapKt$GoogleMap$4 googleMapKt$GoogleMap$4 = GoogleMapKt$GoogleMap$4.b;
            GoogleMapKt$GoogleMap$5 googleMapKt$GoogleMap$5 = GoogleMapKt$GoogleMap$5.b;
            GoogleMapKt$GoogleMap$6 googleMapKt$GoogleMap$6 = GoogleMapKt$GoogleMap$6.b;
            function8 = googleMapKt$GoogleMap$1;
            function9 = googleMapKt$GoogleMap$3;
            gVar2 = gVar3;
            function10 = GoogleMapKt$GoogleMap$7.b;
            function11 = googleMapKt$GoogleMap$6;
            function12 = googleMapKt$GoogleMap$5;
            function13 = googleMapKt$GoogleMap$4;
            function14 = googleMapKt$GoogleMap$2;
        } else {
            i0Var.c0();
            function8 = function0;
            gVar2 = gVar;
            function14 = function1;
            function13 = function3;
            function12 = function4;
            function11 = function5;
            function10 = function6;
            function9 = function2;
        }
        i0Var.t();
        if (((Boolean) i0Var.k(u1.f8147a)).booleanValue()) {
            y1 y1VarW = i0Var.w();
            if (y1VarW == null) {
                return;
            }
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(cVar, function8, qVar2, tVar, gVar2, function14, function9, function13, function12, function11, function10, a2Var, function7, i2) { // from class: com.google.maps.android.compose.GoogleMapKt$GoogleMap$8

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ c f23326c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f23327d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ q f23328e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ t f23329f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ g f23330g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function1 f23331h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function1 f23332i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function0 f23333j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ Function0 f23334k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ Function1 f23335l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ Function1 f23336m;
                public final /* synthetic */ a2 n;
                public final /* synthetic */ Function2 o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    Function2 function15 = this.o;
                    k.a(this.b, this.f23326c, this.f23327d, this.f23328e, this.f23329f, this.f23330g, this.f23331h, this.f23332i, this.f23333j, this.f23334k, this.f23335l, this.f23336m, this.n, function15, (androidx.compose.runtime.m) obj, 32833);
                    return Unit.f87273a;
                }
            };
            return;
        }
        final Function0 function15 = function8;
        final g gVar4 = gVar2;
        final Function1 function16 = function14;
        final Function1 function17 = function9;
        final Function0 function18 = function13;
        final Function0 function19 = function12;
        final Function1 function20 = function11;
        final Function1 function21 = function10;
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        i0Var.k0(-492369756);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = new MapView(context, (GoogleMapOptions) function15.invoke());
            i0Var.t0(objU);
        }
        i0Var.s(false);
        final MapView mapView = (MapView) objU;
        androidx.compose.ui.viewinterop.g.a(new Function1<Context, MapView>() { // from class: com.google.maps.android.compose.GoogleMapKt$GoogleMap$9
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((Context) obj).getClass();
                return mapView;
            }
        }, qVar, null, i0Var, (i3 << 3) & 112, 4);
        b(mapView, i0Var, 8);
        i0Var.k0(-492369756);
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = new n();
            i0Var.t0(objU2);
        }
        i0Var.s(false);
        n nVar = (n) objU2;
        nVar.getClass();
        gVar4.getClass();
        ((w2) nVar.f23413a).setValue(gVar4);
        function16.getClass();
        ((w2) nVar.b).setValue(function16);
        function17.getClass();
        ((w2) nVar.f23414c).setValue(function17);
        function18.getClass();
        ((w2) nVar.f23415d).setValue(function18);
        function19.getClass();
        ((w2) nVar.f23416e).setValue(function19);
        function20.getClass();
        ((w2) nVar.f23417f).setValue(function20);
        function21.getClass();
        ((w2) nVar.f23418g).setValue(function21);
        h1 h1VarW = androidx.compose.runtime.t.w(null, i0Var);
        h1 h1VarW2 = androidx.compose.runtime.t.w(cVar, i0Var);
        h1 h1VarW3 = androidx.compose.runtime.t.w(a2Var, i0Var);
        h1 h1VarW4 = androidx.compose.runtime.t.w(tVar, i0Var);
        androidx.compose.runtime.j.g(i0Var, Unit.f87273a, new GoogleMapKt$GoogleMap$10(mapView, androidx.compose.runtime.t.v(i0Var), nVar, i3, h1VarW2, h1VarW3, h1VarW, androidx.compose.runtime.t.w(qVar2, i0Var), h1VarW4, androidx.compose.runtime.t.w(function7, i0Var), null));
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 == null) {
            return;
        }
        y1VarW2.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(cVar, function15, qVar2, tVar, gVar4, function16, function17, function18, function19, function20, function21, a2Var, function7, i2) { // from class: com.google.maps.android.compose.GoogleMapKt$GoogleMap$11

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ c f23315c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Function0 f23316d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ q f23317e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ t f23318f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ g f23319g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ Function1 f23320h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final /* synthetic */ Function1 f23321i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final /* synthetic */ Function0 f23322j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ Function0 f23323k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ Function1 f23324l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public final /* synthetic */ Function1 f23325m;
            public final /* synthetic */ a2 n;
            public final /* synthetic */ Function2 o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                Function2 function22 = this.o;
                k.a(this.b, this.f23315c, this.f23316d, this.f23317e, this.f23318f, this.f23319g, this.f23320h, this.f23321i, this.f23322j, this.f23323k, this.f23324l, this.f23325m, this.n, function22, (androidx.compose.runtime.m) obj, 32833);
                return Unit.f87273a;
            }
        };
    }

    public static final void b(final MapView mapView, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1013003870);
        final Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        final Lifecycle lifecycle = ((LifecycleOwner) i0Var.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
        lifecycle.getClass();
        i0Var.k0(-492369756);
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = androidx.compose.runtime.t.p(Lifecycle.Event.ON_CREATE);
            i0Var.t0(objU);
        }
        i0Var.s(false);
        final h1 h1Var = (h1) objU;
        androidx.compose.runtime.j.c(context, lifecycle, mapView, new Function1<d0, c0>() { // from class: com.google.maps.android.compose.GoogleMapKt$MapLifecycle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((d0) obj).getClass();
                h1 h1Var2 = h1Var;
                MapView mapView2 = mapView;
                androidx.core.view.o oVar = new androidx.core.view.o(1, h1Var2, mapView2);
                i iVar = new i(mapView2);
                lifecycle.addObserver(oVar);
                context.registerComponentCallbacks(iVar);
                return new androidx.navigation3.runtime.b(lifecycle, oVar, context, iVar, mapView, 1);
            }
        }, i0Var);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(i2) { // from class: com.google.maps.android.compose.GoogleMapKt$MapLifecycle$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                k.b(this.b, (androidx.compose.runtime.m) obj, 9);
                return Unit.f87273a;
            }
        };
    }

    public static final void c(final v vVar, float f2, final long j2, final com.google.android.gms.maps.model.b bVar, long j3, boolean z, final float f3, final Function1 function1, Function1 function2, Function1 function3, Function1 function4, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        long jM;
        boolean z2;
        float f4;
        Function1 function5;
        Function1 function6;
        Function1 function7;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1068930799);
        int i4 = i3 | 54;
        if ((i3 & 896) == 0) {
            i4 |= i0Var.d(f3) ? 256 : 128;
        }
        int i5 = i4 | (i0Var.g(function1) ? Barcode.FORMAT_PDF417 : 1024) | 1794048;
        i0Var.e0();
        if ((i2 & 1) == 0 || i0Var.F()) {
            jM = androidx.transition.h.m(0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            z2 = true;
            f4 = 1.0f;
            function5 = MarkerKt$Marker$2.b;
            function6 = MarkerKt$Marker$3.b;
            function7 = MarkerKt$Marker$4.b;
        } else {
            i0Var.c0();
            f4 = f2;
            jM = j3;
            z2 = z;
            function5 = function2;
            function6 = function3;
            function7 = function4;
        }
        i0Var.t();
        d(vVar, f4, j2, bVar, jM, z2, f3, function1, function5, function6, function7, i0Var, 1188851128, i5 & 4194302);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        final float f5 = f4;
        final long j4 = jM;
        final boolean z3 = z2;
        final Function1 function8 = function5;
        final Function1 function9 = function6;
        final Function1 function10 = function7;
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(f5, j2, bVar, j4, z3, f3, function1, function8, function9, function10, i2, i3) { // from class: com.google.maps.android.compose.MarkerKt$Marker$5

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ float f23344c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ long f23345d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ com.google.android.gms.maps.model.b f23346e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ long f23347f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ boolean f23348g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ float f23349h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final /* synthetic */ Function1 f23350i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final /* synthetic */ Function1 f23351j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final /* synthetic */ Function1 f23352k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ Function1 f23353l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public final /* synthetic */ int f23354m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.f23354m = i3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                int i6 = this.f23354m;
                k.c(this.b, this.f23344c, this.f23345d, this.f23346e, this.f23347f, this.f23348g, this.f23349h, this.f23350i, this.f23351j, this.f23352k, this.f23353l, (androidx.compose.runtime.m) obj, 393, i6);
                return Unit.f87273a;
            }
        };
    }

    public static final void d(final v vVar, final float f2, final long j2, final com.google.android.gms.maps.model.b bVar, final long j3, final boolean z, final float f3, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        float f4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(690593545);
        androidx.compose.runtime.a aVar = i0Var.f6539a;
        if ((i2 & 112) == 0) {
            f4 = f2;
            i0Var.d(f4);
        } else {
            f4 = f2;
        }
        if ((i2 & 896) == 0) {
            i0Var.f(j2);
        }
        if ((i2 & 7168) == 0) {
            i0Var.h(false);
        }
        if ((i2 & 57344) == 0) {
            i0Var.h(false);
        }
        if ((i2 & 3670016) == 0) {
            i0Var.f(j3);
        }
        if ((i2 & 29360128) == 0) {
            i0Var.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        if ((i2 & 234881024) == 0) {
            i0Var.g(null);
        }
        if ((i3 & 14) == 0) {
            i0Var.g(null);
        }
        if ((i3 & 112) == 0) {
            i0Var.h(z);
        }
        if ((i3 & 896) == 0) {
            i0Var.d(f3);
        }
        if ((i3 & 7168) == 0) {
            i0Var.g(function1);
        }
        if ((i3 & 57344) == 0) {
            i0Var.g(function2);
        }
        if ((458752 & i3) == 0) {
            i0Var.g(function3);
        }
        if ((i3 & 3670016) == 0) {
            i0Var.g(function4);
        }
        i0Var.e0();
        if ((i2 & 1) != 0 && !i0Var.F()) {
            i0Var.c0();
        }
        i0Var.t();
        final MarkerKt$MarkerImpl$5 markerKt$MarkerImpl$5 = new MarkerKt$MarkerImpl$5(aVar instanceof m ? (m) aVar : null, androidx.compose.runtime.t.v(i0Var), vVar, function1, function2, function3, function4, f4, j2, bVar, j3, z, f3);
        i0Var.k0(1886828752);
        if (!(aVar instanceof m)) {
            androidx.compose.runtime.t.m();
            throw null;
        }
        i0Var.h0();
        if (i0Var.S) {
            i0Var.l(new Function0<u>() { // from class: com.google.maps.android.compose.MarkerKt$MarkerImpl-rwhEA70$$inlined$ComposeNode$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ((MarkerKt$MarkerImpl$5) markerKt$MarkerImpl$5).invoke();
                }
            });
        } else {
            i0Var.w0();
        }
        androidx.compose.runtime.j.s(i0Var, function1, MarkerKt$MarkerImpl$6$1.b);
        androidx.compose.runtime.j.s(i0Var, function2, MarkerKt$MarkerImpl$6$2.b);
        androidx.compose.runtime.j.s(i0Var, function3, MarkerKt$MarkerImpl$6$3.b);
        androidx.compose.runtime.j.s(i0Var, function4, MarkerKt$MarkerImpl$6$4.b);
        androidx.compose.runtime.j.s(i0Var, null, MarkerKt$MarkerImpl$6$5.b);
        androidx.compose.runtime.j.s(i0Var, null, MarkerKt$MarkerImpl$6$6.b);
        androidx.compose.runtime.j.r(i0Var, Float.valueOf(f2), MarkerKt$MarkerImpl$6$7.b);
        androidx.compose.runtime.j.r(i0Var, new androidx.compose.ui.geometry.b(j2), MarkerKt$MarkerImpl$6$8.b);
        androidx.compose.runtime.j.r(i0Var, false, MarkerKt$MarkerImpl$6$9.b);
        androidx.compose.runtime.j.r(i0Var, false, MarkerKt$MarkerImpl$6$10.b);
        androidx.compose.runtime.j.r(i0Var, bVar, MarkerKt$MarkerImpl$6$11.b);
        androidx.compose.runtime.j.r(i0Var, new androidx.compose.ui.geometry.b(j3), MarkerKt$MarkerImpl$6$12.b);
        androidx.compose.runtime.j.r(i0Var, (LatLng) ((w2) vVar.f23447a).getValue(), MarkerKt$MarkerImpl$6$13.b);
        androidx.compose.runtime.j.r(i0Var, Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), MarkerKt$MarkerImpl$6$14.b);
        androidx.compose.runtime.j.r(i0Var, null, MarkerKt$MarkerImpl$6$15.b);
        androidx.compose.runtime.j.r(i0Var, null, MarkerKt$MarkerImpl$6$16.b);
        androidx.compose.runtime.j.r(i0Var, null, MarkerKt$MarkerImpl$6$17.b);
        androidx.compose.runtime.j.r(i0Var, Boolean.valueOf(z), MarkerKt$MarkerImpl$6$18.b);
        androidx.compose.runtime.j.r(i0Var, Float.valueOf(f3), MarkerKt$MarkerImpl$6$19.b);
        i0Var.s(true);
        i0Var.s(false);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: com.google.maps.android.compose.MarkerKt$MarkerImpl$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                int i4 = i2 | 1;
                int i5 = i3;
                k.d(vVar, f2, j2, bVar, j3, z, f3, function1, function2, function3, function4, (androidx.compose.runtime.m) obj, i4, i5);
                return Unit.f87273a;
            }
        };
    }

    public static final void e(final List list, final long j2, final List list2, final float f2, final Function1 function1, androidx.compose.runtime.m mVar, final int i2) {
        list.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2113937603);
        androidx.compose.runtime.a aVar = i0Var.f6539a;
        final ButtCap buttCap = new ButtCap();
        final ButtCap buttCap2 = new ButtCap();
        final PolylineKt$Polyline$2 polylineKt$Polyline$2 = new PolylineKt$Polyline$2((m) aVar, function1, list, j2, buttCap, list2, buttCap2, f2);
        i0Var.k0(1886828752);
        if (!(aVar instanceof m)) {
            androidx.compose.runtime.t.m();
            throw null;
        }
        i0Var.h0();
        if (i0Var.S) {
            i0Var.l(new Function0<x>() { // from class: com.google.maps.android.compose.PolylineKt$Polyline-Ut8lOTo$$inlined$ComposeNode$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ((PolylineKt$Polyline$2) polylineKt$Polyline$2).invoke();
                }
            });
        } else {
            i0Var.w0();
        }
        androidx.compose.runtime.j.s(i0Var, function1, PolylineKt$Polyline$3$1.b);
        androidx.compose.runtime.j.r(i0Var, list, PolylineKt$Polyline$3$2.b);
        androidx.compose.runtime.j.r(i0Var, true, PolylineKt$Polyline$3$3.b);
        androidx.compose.runtime.j.r(i0Var, new a0(j2), PolylineKt$Polyline$3$4.b);
        androidx.compose.runtime.j.r(i0Var, buttCap, PolylineKt$Polyline$3$5.b);
        androidx.compose.runtime.j.r(i0Var, false, PolylineKt$Polyline$3$6.b);
        if (i0Var.S || !Intrinsics.e(i0Var.U(), 0)) {
            i0Var.t0(0);
            i0Var.b(0, PolylineKt$Polyline$3$7.b);
        }
        androidx.compose.runtime.j.r(i0Var, list2, PolylineKt$Polyline$3$8.b);
        androidx.compose.runtime.j.r(i0Var, buttCap2, PolylineKt$Polyline$3$9.b);
        androidx.compose.runtime.j.r(i0Var, null, PolylineKt$Polyline$3$10.b);
        androidx.compose.runtime.j.r(i0Var, true, PolylineKt$Polyline$3$11.b);
        androidx.compose.runtime.j.r(i0Var, Float.valueOf(f2), PolylineKt$Polyline$3$12.b);
        androidx.compose.runtime.j.r(i0Var, Float.valueOf(5.0f), PolylineKt$Polyline$3$13.b);
        i0Var.s(true);
        i0Var.s(false);
        y1 y1VarW = i0Var.w();
        if (y1VarW == null) {
            return;
        }
        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(list, j2, buttCap, list2, buttCap2, f2, function1, i2) { // from class: com.google.maps.android.compose.PolylineKt$Polyline$4
            public final /* synthetic */ List b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ long f23393c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ List f23394d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ float f23395e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ Function1 f23396f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.f23394d = list2;
                this.f23395e = f2;
                this.f23396f = function1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                Function1 function2 = this.f23396f;
                k.e(this.b, this.f23393c, this.f23394d, this.f23395e, function2, (androidx.compose.runtime.m) obj, 49);
                return Unit.f87273a;
            }
        };
    }
}
