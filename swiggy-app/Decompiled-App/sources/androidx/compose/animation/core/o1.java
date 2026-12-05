package androidx.compose.animation.core;

import android.graphics.Paint;
import androidx.compose.foundation.l2;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2614a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2615c;

    public /* synthetic */ o1(float f2, Object obj, int i2) {
        this.f2614a = i2;
        this.b = f2;
        this.f2615c = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f2614a) {
            case 0:
                q1 q1Var = (q1) this.f2615c;
                float f2 = this.b;
                long jLongValue = ((Long) obj).longValue();
                boolean zG = q1Var.g();
                u2 u2Var = q1Var.f2635g;
                if (!zG) {
                    if (u2Var.i() == Long.MIN_VALUE) {
                        u2Var.j(jLongValue);
                        ((w2) ((androidx.compose.runtime.h1) q1Var.f2630a.b)).setValue(Boolean.TRUE);
                    }
                    long jI = jLongValue - u2Var.i();
                    if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        jI = kotlin.math.c.c(jI / ((double) f2));
                    }
                    q1Var.n(jI);
                    q1Var.h(jI, f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                return Unit.f87273a;
            case 1:
                float f3 = this.b;
                kotlin.ranges.f fVar = (kotlin.ranges.f) this.f2615c;
                androidx.compose.ui.semantics.j jVar = new androidx.compose.ui.semantics.j(((Number) kotlin.ranges.r.h(Float.valueOf(f3), fVar)).floatValue(), fVar);
                kotlin.reflect.k[] kVarArr = androidx.compose.ui.semantics.y.f8268a;
                androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.f8256c;
                kotlin.reflect.k kVar = androidx.compose.ui.semantics.y.f8268a[1];
                ((androidx.compose.ui.semantics.b0) obj).a(a0Var, jVar);
                return Unit.f87273a;
            case 2:
                float f4 = this.b;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) this.f2615c;
                androidx.compose.ui.geometry.e eVar = (androidx.compose.ui.geometry.e) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.f7003a >> 32)) * f4;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (eVar.f7003a & 4294967295L)) * f4;
                if (Float.intBitsToFloat((int) (((androidx.compose.ui.geometry.e) h1Var.getValue()).f7003a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((androidx.compose.ui.geometry.e) h1Var.getValue()).f7003a & 4294967295L)) != fIntBitsToFloat2) {
                    h1Var.setValue(new androidx.compose.ui.geometry.e((4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2))) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32)));
                }
                return Unit.f87273a;
            case 3:
                float f5 = this.b;
                androidx.compose.foundation.c0 c0Var = (androidx.compose.foundation.c0) this.f2615c;
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.a();
                androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                if (androidx.compose.ui.unit.g.c(f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    return Unit.f87273a;
                }
                float fL0 = bVar.l0() * f5;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (bVar.h() & 4294967295L)) - (fL0 / 2.0f);
                androidx.compose.ui.graphics.drawscope.d.K(h0Var, c0Var.b, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L), fL0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 496);
                return Unit.f87273a;
            case 4:
                Function1 function1 = (Function1) this.f2615c;
                androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj;
                return new androidx.compose.animation.v(((androidx.compose.animation.v) function1.invoke(lVar)).f2841a, ((androidx.compose.animation.v) function1.invoke(lVar)).b, this.b, null);
            case 5:
                LatLng latLng = (LatLng) this.f2615c;
                float f6 = this.b;
                com.google.maps.android.compose.c cVar = (com.google.maps.android.compose.c) obj;
                cVar.getClass();
                CameraPosition cameraPosition = new CameraPosition(latLng, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                synchronized (cVar.f23400d) {
                    com.google.android.gms.maps.g gVar = cVar.f23401e;
                    if (gVar == null) {
                        ((w2) cVar.f23399c).setValue(cameraPosition);
                    } else {
                        gVar.i(in.swiggy.android.utils.toolargetool.d.v(cameraPosition));
                    }
                }
                return Unit.f87273a;
            case 6:
                float f7 = this.b;
                y2 y2Var = (y2) this.f2615c;
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                float fFloatValue = ((Number) y2Var.getValue()).floatValue();
                w0Var.F((1.0f - fFloatValue) * f7 * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w0Var.b(fFloatValue);
                float f8 = (fFloatValue * 0.75f) + 0.25f;
                w0Var.o(f8);
                w0Var.t(f8);
                return Unit.f87273a;
            case 7:
                b bVar2 = (b) this.f2615c;
                float f9 = this.b;
                androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                w0Var2.getClass();
                w0Var2.G(((Number) bVar2.d()).floatValue() * f9);
                return Unit.f87273a;
            case 8:
                float f10 = this.b;
                Paint paint = (Paint) this.f2615c;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                androidx.compose.ui.graphics.d.a(dVar.x0().k()).drawRoundRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (dVar.h() >> 32)), Float.intBitsToFloat((int) (dVar.h() & 4294967295L)), f10, f10, paint);
                return Unit.f87273a;
            case 9:
                in.swiggy.dls.im.componentkit.items.switchstyle.c cVar2 = (in.swiggy.dls.im.componentkit.items.switchstyle.c) this.f2615c;
                float f11 = this.b;
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                cVar2.setBounds(0, 0, (int) Float.intBitsToFloat((int) (dVar2.h() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & dVar2.h())));
                cVar2.a(f11);
                cVar2.draw(androidx.compose.ui.graphics.d.a(dVar2.x0().k()));
                return Unit.f87273a;
            default:
                l2 l2Var = (l2) this.f2615c;
                float f12 = this.b;
                androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) obj;
                dVar3.getClass();
                return new androidx.compose.ui.unit.k(((long) dVar3.S(kotlin.ranges.r.c(l2Var.f() > 0 ? l2Var.g() / l2Var.f() : 0.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * f12)) << 32);
        }
    }

    public /* synthetic */ o1(Object obj, float f2, int i2) {
        this.f2614a = i2;
        this.f2615c = obj;
        this.b = f2;
    }
}
