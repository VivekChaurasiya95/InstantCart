package androidx.compose.foundation.lazy.layout;

import android.graphics.DashPathEffect;
import androidx.compose.foundation.layout.a2;
import androidx.compose.material.l2;
import androidx.compose.ui.unit.LayoutDirection;
import com.swiggy.android.dw.schema.properties.k3;
import com.swiggy.android.dw.schema.properties.p3;
import com.swiggy.android.dw.schema.properties.s3;
import com.swiggy.android.dw.schema.properties.v3;
import com.swiggy.android.dw.schema.properties.w3;
import com.swiggy.android.dw.schema.properties.x3;
import in.swiggy.android.widget.grid.compose.GridSeparatorStyleUi;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3947a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3948c;

    public /* synthetic */ c0(long j2, Object obj, int i2) {
        this.f3947a = i2;
        this.b = j2;
        this.f3948c = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fIntBitsToFloat;
        int i2 = this.f3947a;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        long j2 = this.b;
        Object obj2 = this.f3948c;
        switch (i2) {
            case 0:
                d0 d0Var = (d0) obj2;
                d0Var.h(androidx.compose.ui.unit.k.c(((androidx.compose.ui.unit.k) ((androidx.compose.animation.core.b) obj).d()).f8732a, j2));
                d0Var.f3956c.invoke();
                return Unit.f87273a;
            case 1:
                a2 a2Var = (a2) obj2;
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 >> 32));
                if (fIntBitsToFloat2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float fV0 = h0Var.v0(4.0f);
                    androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                    float fV1 = h0Var.v0(a2Var.b(h0Var.getLayoutDirection())) - fV0;
                    float f3 = (fV0 * 2.0f) + fIntBitsToFloat2 + fV1;
                    LayoutDirection layoutDirection = h0Var.getLayoutDirection();
                    int[] iArr = l2.f5723a;
                    if (iArr[layoutDirection.ordinal()] == 1) {
                        fIntBitsToFloat = Float.intBitsToFloat((int) (bVar.h() >> 32)) - f3;
                    } else {
                        fIntBitsToFloat = fV1 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : fV1;
                    }
                    float f4 = fIntBitsToFloat;
                    if (iArr[h0Var.getLayoutDirection().ordinal()] == 1) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (bVar.h() >> 32));
                        if (fV1 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            f2 = fV1;
                        }
                        f3 = fIntBitsToFloat3 - f2;
                    }
                    float f5 = f3;
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L));
                    float f6 = (-fIntBitsToFloat4) / 2.0f;
                    float f7 = fIntBitsToFloat4 / 2.0f;
                    androidx.work.impl.model.z zVar = bVar.b;
                    long jY = zVar.y();
                    zVar.k().save();
                    try {
                        ((androidx.appcompat.app.v) zVar.b).g(f4, f6, f5, f7, 0);
                        h0Var.a();
                    } finally {
                        defpackage.w.C(zVar, jY);
                    }
                } else {
                    h0Var.a();
                }
                return Unit.f87273a;
            case 2:
                com.swiggy.android.dw.schema.model.v2.b0 b0Var = (com.swiggy.android.dw.schema.model.v2.b0) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                x3 x3Var = b0Var.f26005d;
                boolean z = x3Var instanceof w3;
                long j3 = this.b;
                if (z) {
                    com.swiggy.android.dw.renderer.compose.view.y.j(dVar, b0Var, j3, null);
                } else if (x3Var instanceof s3) {
                    com.swiggy.android.dw.renderer.compose.view.y.k(dVar, b0Var, (s3) x3Var, j3);
                } else if (x3Var instanceof v3) {
                    com.swiggy.android.dw.renderer.compose.view.y.l(dVar, b0Var, (v3) x3Var, j3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                } else {
                    if (!(x3Var instanceof p3)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    p3 p3Var = (p3) x3Var;
                    float f8 = p3Var.b;
                    float f9 = p3Var.f26236c;
                    int i3 = b0Var.f26006e;
                    k3.Companion.getClass();
                    boolean z2 = i3 == 1;
                    float fIntBitsToFloat5 = Float.intBitsToFloat((int) (dVar.h() >> 32));
                    float fIntBitsToFloat6 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L));
                    if (!z2) {
                        fIntBitsToFloat5 = fIntBitsToFloat6;
                    }
                    float f10 = 2.0f * f8;
                    s3 s3Var = new s3((fIntBitsToFloat5 / dVar.l0()) + f10, f9);
                    v3 v3Var = new v3(f10 + f9);
                    com.swiggy.android.dw.renderer.compose.view.y.k(dVar, b0Var, s3Var, j3);
                    com.swiggy.android.dw.renderer.compose.view.y.l(dVar, b0Var, v3Var, j3, ((Number) new com.swiggy.android.dw.renderer.compose.view.f(dVar, 0).invoke(Float.valueOf(f8 + f9))).floatValue());
                }
                return Unit.f87273a;
            case 3:
                String str = (String) obj2;
                long j4 = this.b;
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                if (str != null) {
                    float fIntBitsToFloat7 = Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)) - dVar2.v0(16.0f);
                    float fIntBitsToFloat8 = Float.intBitsToFloat((int) (dVar2.h() >> 32));
                    float fIntBitsToFloat9 = Float.intBitsToFloat((int) (dVar2.h() & 4294967295L));
                    androidx.work.impl.model.z zVarX0 = dVar2.x0();
                    long jY2 = zVarX0.y();
                    zVarX0.k().save();
                    try {
                        ((androidx.appcompat.app.v) zVarX0.b).g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat7, fIntBitsToFloat8, fIntBitsToFloat9, 1);
                        androidx.compose.ui.graphics.drawscope.d.j(dVar2, j4, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 126);
                    } finally {
                        defpackage.w.C(zVarX0, jY2);
                    }
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.searchresults.o0 o0Var = (in.swiggy.android.searchresults.o0) obj2;
                Throwable th = (Throwable) obj;
                long j5 = o0Var.I3;
                String str2 = o0Var.y3;
                if (j2 != j5) {
                    return Unit.f87273a;
                }
                in.swiggy.android.commons.utils.w.i("SearchResultVMProvider", "", th);
                o0Var.s.a();
                o0Var.x4("rx_error", o0Var.E3, false);
                if (o0Var.K3.d(j2)) {
                    in.swiggy.android.viewmodelfactoryutils.f fVarF = in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.e) o0Var.Q3.getF87262a(), new in.swiggy.android.tejas.commons.error.g(7, null, null, null), o0Var.B3, kotlin.collections.p0.e(new Pair("queryUniqueId", str2), new Pair("query", o0Var.F2)), false, 8);
                    fVarF.getClass();
                    o0Var.a5(j2, kotlin.collections.z.c((in.swiggy.android.searchcommons.error.c) fVarF));
                } else if (o0Var.W2 && o0Var.E3) {
                    in.swiggy.android.mvvm.aarch.a aVarG4 = o0Var.G4(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL));
                    if (aVarG4 != null) {
                        in.swiggy.android.searchcommons.s.Z3(o0Var, kotlin.collections.z.c(aVarG4), 0, 0, null, 62);
                    }
                } else if (o0Var.X2 && o0Var.E3) {
                    in.swiggy.android.viewmodelfactoryutils.f fVarB = ((in.swiggy.android.viewmodelfactoryutils.error.g) o0Var.R3.getF87262a()).b(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), o0Var.B3);
                    fVarB.getClass();
                    in.swiggy.android.searchcommons.s.Z3(o0Var, kotlin.collections.z.c((in.swiggy.android.searchcommons.error.c) fVarB), 0, 0, null, 62);
                } else if (o0Var.i5() && o0Var.E3) {
                    in.swiggy.android.viewmodelfactoryutils.f fVarF2 = in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.l) o0Var.S3.getF87262a(), new in.swiggy.android.tejas.commons.error.g(7, null, null, null), o0Var.B3, kotlin.collections.p0.e(new Pair("queryUniqueId", str2), new Pair("query", o0Var.F2)), false, 8);
                    fVarF2.getClass();
                    in.swiggy.android.searchcommons.s.Z3(o0Var, kotlin.collections.z.c((in.swiggy.android.searchcommons.error.c) fVarF2), 0, 0, null, 62);
                } else {
                    in.swiggy.android.searchcommons.s.Z3(o0Var, kotlin.collections.z.c(o0Var.Q4(new in.swiggy.android.tejas.commons.error.g(7, null, null, null))), 0, 0, null, 62);
                }
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar3.getClass();
                dVar3.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.h() & 4294967295L)) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.h() & 4294967295L)) / 2.0f)) & 4294967295L), (496 & 8) != 0 ? 0.0f : ((androidx.compose.ui.unit.d) obj2).v0(1.0f), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            case 6:
                in.swiggy.android.widget.grid.compose.l1 l1Var = (in.swiggy.android.widget.grid.compose.l1) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar4.getClass();
                dVar4.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)) / 2.0f)) & 4294967295L), (496 & 8) != 0 ? 0.0f : Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : (l1Var.f71659d == GridSeparatorStyleUi.Dashed || l1Var.f71660e) ? new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)) * 2.0f, Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)) * 2.0f}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) : null);
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.instamart.item.component.u0 u0Var = (in.swiggy.android.widget.instamart.item.component.u0) obj2;
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                if (j2 == u0Var.f74112j) {
                    in.swiggy.android.commons.utils.w.l("SwitchItemAnimationController", th2);
                    u0Var.b();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c0(Object obj, long j2, int i2) {
        this.f3947a = i2;
        this.f3948c = obj;
        this.b = j2;
    }
}
