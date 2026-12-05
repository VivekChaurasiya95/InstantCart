package in.swiggy.android.atlas;

import android.graphics.Color;
import android.view.View;
import androidx.compose.animation.core.o1;
import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.saveable.k;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.Dot;
import com.google.android.gms.maps.model.Gap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.accounts.components.ui.header.s;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static final void a(final LatLng latLng, final float f2, final LatLng latLng2, final in.swiggy.android.atlas.polygon.a aVar, final in.swiggy.android.atlas.tower.a aVar2, final Function1 function1, final q qVar, final Function2 function2, final Function2 function3, final Function2 function4, final boolean z, final in.swiggy.android.atlas.map.a aVar3, final float f3, final boolean z2, final c2 c2Var, final MapStyleOptions mapStyleOptions, final boolean z3, final boolean z4, final Function1 function5, m mVar, final int i2, final int i3) {
        int i4;
        int i5;
        i0 i0Var;
        Boolean bool;
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(2017013007);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.i(latLng) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var2.i(latLng2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var2.i(aVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var2.i(aVar2) ? 16384 : 8192;
        }
        int i6 = i2 & 196608;
        int i7 = Streams.DEFAULT_BUFFER_SIZE;
        if (i6 == 0) {
            i4 |= i0Var2.i(function1) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= i0Var2.g(qVar) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= i0Var2.i(function2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= i0Var2.i(function3) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= i0Var2.i(function4) ? 536870912 : 268435456;
        }
        int i8 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var2.h(z) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.g(aVar3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.d(f3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var2.h(z2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var2.g(c2Var) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (i0Var2.i(mapStyleOptions)) {
                i7 = 131072;
            }
            i5 |= i7;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= i0Var2.h(z3) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= i0Var2.h(z4) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= i0Var2.i(function5) ? 67108864 : 33554432;
        }
        int i9 = i5;
        if (i0Var2.Z(i8 & 1, ((i8 & 306783379) == 306783378 && (i9 & 38347923) == 38347922) ? false : true)) {
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Boolean.TRUE);
                i0Var2.t0(objU);
            }
            h1 h1Var = (h1) objU;
            final o1 o1Var = new o1(latLng, f2, 5);
            i0Var2.k0(-1911106014);
            com.google.maps.android.compose.c cVar = (com.google.maps.android.compose.c) k.c(new Object[0], com.google.maps.android.compose.c.f23397h, new Function0<com.google.maps.android.compose.c>() { // from class: in.swiggy.android.atlas.BasicMapKt$BasicMap$$inlined$rememberCameraPositionState$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    com.google.maps.android.compose.c cVar2 = new com.google.maps.android.compose.c(new CameraPosition(new LatLng(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    o1Var.invoke(cVar2);
                    return cVar2;
                }
            }, i0Var2, 72, 0);
            i0Var2.s(false);
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = t.p(c2Var);
                i0Var2.t0(objU2);
            }
            h1 h1Var2 = (h1) objU2;
            Boolean bool2 = (Boolean) ((w2) cVar.f23398a).getValue();
            bool2.getClass();
            boolean zI = i0Var2.i(cVar) | ((i9 & 57344) == 16384);
            Object objU3 = i0Var2.U();
            if (zI || objU3 == w0Var) {
                objU3 = new BasicMapKt$BasicMap$5$1(cVar, c2Var, h1Var2, null);
                i0Var2.t0(objU3);
            }
            j.i(c2Var, bool2, (Function2) objU3, i0Var2);
            boolean zI2 = i0Var2.i(view);
            Object objU4 = i0Var2.U();
            if (zI2 || objU4 == w0Var) {
                objU4 = new BasicMapKt$BasicMap$6$1(view, null);
                i0Var2.t0(objU4);
            }
            j.g(i0Var2, latLng, (Function2) objU4);
            com.google.maps.android.compose.k.a(qVar.then(n2.f3607c), cVar, null, new com.google.maps.android.compose.q(z4, mapStyleOptions, 478), new com.google.maps.android.compose.t(false, false, false, false, false, z3, false, false, false, z3), null, null, null, null, null, null, null, (a2) h1Var2.getValue(), androidx.compose.runtime.internal.g.d(-1899165077, new d(z, latLng2, cVar, aVar3, aVar, aVar2, function4, function1), i0Var2), i0Var2, 32832);
            i0Var = i0Var2;
            d(cVar, function3, i0Var, ((i8 >> 21) & 112) | 8);
            e(cVar, function2, i0Var, ((i8 >> 18) & 112) | 8);
            Boolean boolValueOf = Boolean.valueOf(z2);
            Float fValueOf = Float.valueOf(f3);
            boolean zI3 = i0Var.i(latLng) | ((i9 & 896) == 256) | ((234881024 & i9) == 67108864) | ((i9 & 7168) == 2048) | i0Var.i(cVar);
            Object objU5 = i0Var.U();
            if (zI3 || objU5 == w0Var) {
                bool = boolValueOf;
                BasicMapKt$BasicMap$8$1 basicMapKt$BasicMap$8$1 = new BasicMapKt$BasicMap$8$1(latLng, f3, function5, h1Var, z2, cVar, null);
                i0Var.t0(basicMapKt$BasicMap$8$1);
                objU5 = basicMapKt$BasicMap$8$1;
            } else {
                bool = boolValueOf;
            }
            j.h(latLng, bool, fValueOf, (Function2) objU5, i0Var);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.atlas.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(i2 | 1);
                    int iT2 = j.t(i3);
                    g.a(latLng, f2, latLng2, aVar, aVar2, function1, qVar, function2, function3, function4, z, aVar3, f3, z2, c2Var, mapStyleOptions, z3, z4, function5, (m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(LatLng latLng, LatLng latLng2, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-75162480);
        int i3 = (i0Var.i(latLng) ? 4 : 2) | i2 | (i0Var.i(latLng2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = Float.valueOf(dVar.v0(4.0f));
                i0Var.t0(objU);
            }
            float fFloatValue = ((Number) objU).floatValue();
            List listJ = a0.j(new Dot(1, null), new Gap(fFloatValue));
            List listJ2 = a0.j(latLng, latLng2);
            long jB = androidx.compose.ui.graphics.i0.b(Color.parseColor("#FF2982FF"));
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.analytics.thirdparty.moengage.a(12);
                i0Var.t0(objU2);
            }
            com.google.maps.android.compose.k.e(listJ2, jB, listJ, fFloatValue, (Function1) objU2, i0Var, 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(latLng, latLng2, i2, 7);
        }
    }

    public static final void c(com.google.maps.android.compose.c cVar, in.swiggy.android.atlas.map.a aVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2043958730);
        int i3 = (i0Var.i(cVar) ? 4 : 2) | i2 | (i0Var.g(aVar) ? 32 : 16);
        boolean z = true;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Boolean.TRUE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            if ((i3 & 14) != 4 && !i0Var.i(cVar)) {
                z = false;
            }
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new BasicMapKt$DottedLineHandler$1$1(cVar, h1Var, null);
                i0Var.t0(objU2);
            }
            androidx.work.impl.model.e eVar = com.google.maps.android.compose.c.f23397h;
            j.g(i0Var, cVar, (Function2) objU2);
            if (aVar == null || !((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(-1831742900);
            } else {
                i0Var.j0(-1822744499);
                b(new LatLng(aVar.f30477a, aVar.b), new LatLng(aVar.f30478c, aVar.f30479d), i0Var, 0);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(cVar, aVar, i2, 6);
        }
    }

    public static final void d(com.google.maps.android.compose.c cVar, Function2 function2, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2123682528);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(cVar) : i0Var.i(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function2) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Unit unit = Unit.f87273a;
            boolean z = ((i3 & 14) == 4 || ((i3 & 8) != 0 && i0Var.i(cVar))) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new BasicMapKt$DragHandler$1$1(cVar, null, function2);
                i0Var.t0(objU);
            }
            j.g(i0Var, unit, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(cVar, function2, i2, 1);
        }
    }

    public static final void e(com.google.maps.android.compose.c cVar, Function2 function2, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1446355387);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(cVar) : i0Var.i(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function2) ? 32 : 16;
        }
        boolean z = true;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Boolean.TRUE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            if (((Boolean) ((w2) cVar.f23398a).getValue()).booleanValue()) {
                i0Var.j0(-1268331907);
            } else {
                i0Var.j0(-1261148277);
                if (((Boolean) h1Var.getValue()).booleanValue()) {
                    i0Var.j0(-1261126515);
                    i0Var.s(false);
                    h1Var.setValue(Boolean.FALSE);
                } else {
                    i0Var.j0(-1261065817);
                    Boolean bool = Boolean.TRUE;
                    boolean z2 = (i3 & 112) == 32;
                    if ((i3 & 14) != 4 && ((i3 & 8) == 0 || !i0Var.i(cVar))) {
                        z = false;
                    }
                    boolean z3 = z2 | z;
                    Object objU2 = i0Var.U();
                    if (z3 || objU2 == w0Var) {
                        objU2 = new BasicMapKt$MovementHandler$1$1(cVar, null, function2);
                        i0Var.t0(objU2);
                    }
                    j.g(i0Var, bool, (Function2) objU2);
                    i0Var.s(false);
                }
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(cVar, function2, i2, 0);
        }
    }
}
