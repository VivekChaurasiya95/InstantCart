package in.swiggy.android.widget.grid.open.item.v4.compose;

import android.graphics.DashPathEffect;
import androidx.compose.ui.graphics.e1;
import in.swiggy.dls.im.componentkit.utils.Corner;
import kotlin.Unit;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72771a;
    public final /* synthetic */ long b;

    public /* synthetic */ o(long j2, int i2) {
        this.f72771a = i2;
        this.b = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f72771a;
        long j2 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                dVar.getClass();
                in.swiggy.dls.im.componentkit.items.d dVar2 = new in.swiggy.dls.im.componentkit.items.d(dVar.l0() * 4.0f, dVar.l0() * 3.5f, x0.b(Corner.BOTTOM_RIGHT));
                int iO = androidx.compose.ui.graphics.i0.o(j2);
                if (dVar2.f83792d != iO) {
                    dVar2.f83792d = iO;
                    dVar2.q.setColor(iO);
                    dVar2.invalidateSelf();
                }
                int iB = androidx.core.graphics.b.b(0.4f, androidx.compose.ui.graphics.i0.o(androidx.compose.ui.graphics.a0.f7009e), androidx.compose.ui.graphics.i0.o(j2));
                if (dVar2.f83793e != iB) {
                    dVar2.f83793e = iB;
                    dVar2.p.setColor(iB);
                    dVar2.invalidateSelf();
                }
                return dVar.a(new in.swiggy.android.widget.faq.compose.a(dVar2, 8));
            case 1:
                androidx.compose.ui.draw.d dVar3 = (androidx.compose.ui.draw.d) obj;
                dVar3.getClass();
                in.swiggy.dls.im.componentkit.items.v vVar = new in.swiggy.dls.im.componentkit.items.v(dVar3.l0() * 8.0f, dVar3.l0() * 5.0f, dVar3.l0() * 1.0f);
                vVar.a(androidx.compose.ui.graphics.i0.o(j2), androidx.compose.ui.graphics.i0.o(androidx.compose.ui.graphics.a0.f7009e));
                return dVar3.a(new in.swiggy.android.widget.faq.compose.a(vVar, 9));
            case 2:
                long j3 = this.b;
                androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar4.getClass();
                long jE0 = dVar4.E0();
                androidx.work.impl.model.z zVarX0 = dVar4.x0();
                long jY = zVarX0.y();
                zVarX0.k().save();
                try {
                    ((androidx.appcompat.app.v) zVarX0.b).v(jE0, 45.0f);
                    androidx.compose.ui.graphics.drawscope.d.j(dVar4, j3, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 126);
                    return Unit.f87273a;
                } finally {
                    defpackage.w.C(zVarX0, jY);
                }
            case 3:
                long j4 = this.b;
                androidx.compose.ui.graphics.drawscope.d dVar5 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar5.getClass();
                long jE1 = dVar5.E0();
                androidx.work.impl.model.z zVarX1 = dVar5.x0();
                long jY2 = zVarX1.y();
                zVarX1.k().save();
                try {
                    ((androidx.appcompat.app.v) zVarX1.b).v(jE1, 45.0f);
                    androidx.compose.ui.graphics.drawscope.d.j(dVar5, j4, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 126);
                    return Unit.f87273a;
                } finally {
                    defpackage.w.C(zVarX1, jY2);
                }
            case 4:
                long j5 = this.b;
                androidx.compose.ui.graphics.drawscope.d dVar6 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar6.getClass();
                androidx.work.impl.model.z zVarX2 = dVar6.x0();
                long jY3 = zVarX2.y();
                zVarX2.k().save();
                try {
                    androidx.appcompat.app.v vVar2 = (androidx.appcompat.app.v) zVarX2.b;
                    androidx.work.impl.model.z zVar = (androidx.work.impl.model.z) vVar2.b;
                    vVar2.x(Float.intBitsToFloat((int) (zVar.y() >> 32)) / 20.0f, Float.intBitsToFloat((int) (4294967295L & zVar.y())) / 20.0f, 0L);
                    androidx.compose.ui.graphics.drawscope.d.j0(dVar6, in.swiggy.android.widget.menu.header.compose.b.f75381d, j5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                    return Unit.f87273a;
                } finally {
                    defpackage.w.C(zVarX2, jY3);
                }
            case 5:
                androidx.compose.ui.draw.d dVar7 = (androidx.compose.ui.draw.d) obj;
                dVar7.getClass();
                return dVar7.a(new in.swiggy.android.composer.feature.referral.ui.pop.k(dVar7.l0() * in.swiggy.android.widget.menu.header.compose.h0.X, this.b, dVar7.l0() * in.swiggy.android.widget.menu.header.compose.h0.Y, (dVar7.l0() * 14.0f) / 2.0f));
            case 6:
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.getClass();
                h0Var.a();
                androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                h0Var.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar.h() & 4294967295L)) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar.h() & 4294967295L)) / 2.0f)) & 4294967295L), (496 & 8) != 0 ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            case 7:
                androidx.compose.ui.node.h0 h0Var2 = (androidx.compose.ui.node.h0) obj;
                h0Var2.getClass();
                h0Var2.a();
                androidx.compose.ui.graphics.drawscope.b bVar2 = h0Var2.f7814a;
                h0Var2.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar2.h() & 4294967295L)) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar2.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar2.h() & 4294967295L)) / 2.0f)) & 4294967295L), (496 & 8) != 0 ? 0.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            case 8:
                androidx.compose.ui.graphics.drawscope.d dVar8 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar8.getClass();
                androidx.compose.ui.graphics.drawscope.d.u(dVar8, new e1(9205357640488583168L, kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j2), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, 14))), null), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, 0L, new androidx.compose.ui.graphics.drawscope.h(dVar8.v0(2.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, 0, null, 26), 880);
                return Unit.f87273a;
            case 9:
                androidx.compose.ui.graphics.drawscope.d dVar9 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar9.getClass();
                dVar9.w(this.b, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar9.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (496 & 8) != 0 ? 0.0f : dVar9.v0(1.0f), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{dVar9.v0(3.0f), dVar9.v0(1.0f)}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                return Unit.f87273a;
            case 10:
                androidx.compose.ui.graphics.drawscope.d dVar10 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar10.getClass();
                float fV0 = dVar10.v0(1.0f);
                dVar10.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(dVar10.v0(1.0f) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar10.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(dVar10.v0(1.0f) / 2.0f)) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV0, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            case 11:
                androidx.compose.ui.graphics.drawscope.d dVar11 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar11.getClass();
                float fV1 = dVar11.v0(1.0f);
                dVar11.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(dVar11.v0(1.0f) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar11.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(dVar11.v0(1.0f) / 2.0f)) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            case 12:
                androidx.compose.ui.graphics.drawscope.d dVar12 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar12.getClass();
                float fC = (androidx.compose.ui.geometry.e.c(dVar12.h()) - 1.0f) / 2.0f;
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (dVar12.h() >> 32)) - 1.0f) / 2.0f;
                androidx.compose.ui.graphics.drawscope.d.I(dVar12, this.b, fC, (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (dVar12.h() & 4294967295L)) - 3.0f) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), null, 120);
                return Unit.f87273a;
            case 13:
                androidx.compose.ui.graphics.drawscope.d dVar13 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar13.getClass();
                float fC2 = (androidx.compose.ui.geometry.e.c(dVar13.h()) - 1.0f) / 2.0f;
                float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (dVar13.h() >> 32)) - 1.0f) / 2.0f;
                androidx.compose.ui.graphics.drawscope.d.I(dVar13, this.b, fC2, (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (dVar13.h() & 4294967295L)) - 3.0f) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32), null, 120);
                return Unit.f87273a;
            case 14:
                androidx.compose.ui.graphics.drawscope.d dVar14 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar14.getClass();
                float fV2 = dVar14.v0(1.0f);
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (dVar14.h() >> 32)) - fV2;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (dVar14.h() & 4294967295L)) - fV2;
                if (fV2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fIntBitsToFloat3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fIntBitsToFloat4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    return Unit.f87273a;
                }
                float f2 = fV2 / 2.0f;
                float fV3 = dVar14.v0(8.0f);
                float f3 = fIntBitsToFloat3 / 2.0f;
                if (fV3 > f3) {
                    fV3 = f3;
                }
                float f4 = fIntBitsToFloat4 / 2.0f;
                if (fV3 > f4) {
                    fV3 = f4;
                }
                androidx.compose.ui.graphics.drawscope.d.T(dVar14, this.b, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), (((long) Float.floatToRawIntBits(fV3)) & 4294967295L) | (((long) Float.floatToRawIntBits(fV3)) << 32), new androidx.compose.ui.graphics.drawscope.h(fV2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30), 224);
                return Unit.f87273a;
            default:
                return Long.valueOf(j2);
        }
    }
}
