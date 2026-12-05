package com.swiggy.android.dw.renderer.compose.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.animation.core.o1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.node.h0;
import app.rive.runtime.kotlin.RiveAnimationView;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25665a;
    public final /* synthetic */ float b;

    public /* synthetic */ u(float f2, int i2) {
        this.f25665a = i2;
        this.b = f2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f25665a;
        final int i3 = 1;
        final float f2 = this.b;
        switch (i2) {
            case 0:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new androidx.compose.ui.unit.k(((long) kotlin.math.c.b(f2)) << 32);
            case 1:
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                androidx.compose.ui.graphics.drawscope.d.A(dVar, com.moengage.pushbase.a.X(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(f2 * 0.15f, androidx.compose.ui.graphics.a0.b, 14))), new Pair(Float.valueOf(1.0f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j))}), 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 126);
                return Unit.f87273a;
            case 2:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                float f3 = ((1.0f - f2) * 0.19999999f) + 0.8f;
                w0Var.o(f3);
                w0Var.t(f3);
                return Unit.f87273a;
            case 3:
                w0 w0Var2 = (w0) obj;
                w0Var2.getClass();
                w0Var2.b(f2);
                return Unit.f87273a;
            case 4:
                Context context = (Context) obj;
                context.getClass();
                try {
                    RiveAnimationView riveAnimationView = new RiveAnimationView(context, null, 2, null);
                    riveAnimationView.setLayoutParams(new FrameLayout.LayoutParams(-1, (int) f2));
                    riveAnimationView.setVisibility(8);
                    return riveAnimationView;
                } catch (Throwable th) {
                    in.swiggy.android.commons.utils.w.l("ReferralRiveView", new Exception("RiveAnimationView failed to initialize", th));
                    View view = new View(context);
                    view.setVisibility(8);
                    return view;
                }
            case 5:
                w0 w0Var3 = (w0) obj;
                w0Var3.getClass();
                w0Var3.b(f2);
                w0Var3.d(true);
                return Unit.f87273a;
            case 6:
                w0 w0Var4 = (w0) obj;
                w0Var4.getClass();
                w0Var4.b(f2);
                return Unit.f87273a;
            case 7:
                ((Float) obj).floatValue();
                return Float.valueOf(f2);
            case 8:
                androidx.compose.ui.draw.d dVar2 = (androidx.compose.ui.draw.d) obj;
                dVar2.getClass();
                return dVar2.a(new o1(new in.swiggy.dls.im.componentkit.items.switchstyle.c(dVar2.l0()), f2, 9));
            case 9:
                androidx.compose.ui.draw.d dVar3 = (androidx.compose.ui.draw.d) obj;
                dVar3.getClass();
                final in.swiggy.dls.im.componentkit.items.switchstyle.a aVar = new in.swiggy.dls.im.componentkit.items.switchstyle.a(dVar3.l0());
                final int i4 = 0;
                return dVar3.a(new Function1() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i5 = i4;
                        float f4 = f2;
                        in.swiggy.dls.im.componentkit.items.switchstyle.a aVar2 = aVar;
                        androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj2;
                        switch (i5) {
                            case 0:
                                dVar4.getClass();
                                aVar2.setBounds(0, 0, (int) Float.intBitsToFloat((int) (dVar4.h() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & dVar4.h())));
                                aVar2.d(f4);
                                aVar2.draw(androidx.compose.ui.graphics.d.a(dVar4.x0().k()));
                                break;
                            default:
                                dVar4.getClass();
                                aVar2.setBounds(0, 0, (int) Float.intBitsToFloat((int) (dVar4.h() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & dVar4.h())));
                                aVar2.d(f4);
                                aVar2.draw(androidx.compose.ui.graphics.d.a(dVar4.x0().k()));
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
            case 10:
                androidx.compose.ui.draw.d dVar4 = (androidx.compose.ui.draw.d) obj;
                dVar4.getClass();
                final in.swiggy.dls.im.componentkit.items.switchstyle.a aVar2 = new in.swiggy.dls.im.componentkit.items.switchstyle.a(dVar4.l0());
                return dVar4.a(new Function1() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i5 = i3;
                        float f4 = f2;
                        in.swiggy.dls.im.componentkit.items.switchstyle.a aVar3 = aVar2;
                        androidx.compose.ui.graphics.drawscope.d dVar5 = (androidx.compose.ui.graphics.drawscope.d) obj2;
                        switch (i5) {
                            case 0:
                                dVar5.getClass();
                                aVar3.setBounds(0, 0, (int) Float.intBitsToFloat((int) (dVar5.h() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & dVar5.h())));
                                aVar3.d(f4);
                                aVar3.draw(androidx.compose.ui.graphics.d.a(dVar5.x0().k()));
                                break;
                            default:
                                dVar5.getClass();
                                aVar3.setBounds(0, 0, (int) Float.intBitsToFloat((int) (dVar5.h() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & dVar5.h())));
                                aVar3.d(f4);
                                aVar3.draw(androidx.compose.ui.graphics.d.a(dVar5.x0().k()));
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
            case 11:
                androidx.compose.ui.unit.d dVar5 = (androidx.compose.ui.unit.d) obj;
                dVar5.getClass();
                return new androidx.compose.ui.unit.k(((long) dVar5.S(f2)) << 32);
            case 12:
                h0 h0Var = (h0) obj;
                h0Var.getClass();
                h0Var.a();
                float fV0 = h0Var.v0(10.0f);
                List listJ = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(i0.b(13747455)), new androidx.compose.ui.graphics.a0(i0.b(181519615)), new androidx.compose.ui.graphics.a0(i0.b(684836095)));
                androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                m0 m0VarW = com.moengage.pushbase.a.W(listJ, Float.intBitsToFloat((int) (bVar.h() & 4294967295L)) - fV0, Float.intBitsToFloat((int) (bVar.h() & 4294967295L)), 8);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (bVar.h() >> 32));
                androidx.compose.ui.graphics.drawscope.d.X(h0Var, m0VarW, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar.h() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), (4294967295L & ((long) Float.floatToRawIntBits(f2))) | (Float.floatToRawIntBits(f2) << 32), null, 240);
                return Unit.f87273a;
            case 13:
                w0 w0Var5 = (w0) obj;
                w0Var5.getClass();
                w0Var5.o(f2);
                w0Var5.t(f2);
                return Unit.f87273a;
            case 14:
                w0 w0Var6 = (w0) obj;
                w0Var6.getClass();
                w0Var6.o(f2);
                w0Var6.t(f2);
                return Unit.f87273a;
            case 15:
                w0 w0Var7 = (w0) obj;
                w0Var7.getClass();
                w0Var7.G((w0Var7.s.l0() * f2) - (Float.intBitsToFloat((int) (w0Var7.r & 4294967295L)) / 2.0f));
                return Unit.f87273a;
            case 16:
                h0 h0Var2 = (h0) obj;
                h0Var2.getClass();
                h0Var2.a();
                androidx.compose.ui.graphics.drawscope.b bVar2 = h0Var2.f7814a;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (bVar2.h() >> 32));
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (bVar2.h() & 4294967295L));
                if (fIntBitsToFloat2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fIntBitsToFloat3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float fMax = Math.max(fIntBitsToFloat2, fIntBitsToFloat3);
                    float fSin = (((((fMax / ((float) Math.sin(Math.toRadians(70.0d)))) * 3.0f) - fMax) / 2.0f) * 2.0f) + fIntBitsToFloat2;
                    float fTan = (((float) Math.tan(Math.toRadians(20.0d))) * fIntBitsToFloat3) + fIntBitsToFloat2;
                    float f4 = (((f2 + 1.0f) / 2.0f) * 2.0f * fTan) + (-fTan);
                    double radians = Math.toRadians(20.0d);
                    float f5 = fSin / 2.0f;
                    float fCos = ((float) Math.cos(radians)) * f5;
                    float fSin2 = f5 * ((float) Math.sin(radians));
                    float f6 = (fIntBitsToFloat2 / 2.0f) + f4;
                    float f7 = fIntBitsToFloat3 / 2.0f;
                    Float fValueOf = Float.valueOf(0.25f);
                    long j2 = androidx.compose.ui.graphics.a0.f7009e;
                    androidx.compose.ui.graphics.drawscope.d.A(h0Var2, com.moengage.pushbase.a.G(new Pair[]{new Pair(fValueOf, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.29803923f, j2, 14))), new Pair(Float.valueOf(0.4995f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.29803923f, j2, 14))), new Pair(Float.valueOf(0.5005f), new androidx.compose.ui.graphics.a0(j2)), new Pair(Float.valueOf(0.75f), new androidx.compose.ui.graphics.a0(j2))}, (((long) Float.floatToRawIntBits(f6 - fCos)) << 32) | (((long) Float.floatToRawIntBits(f7 - fSin2)) & 4294967295L), (((long) Float.floatToRawIntBits(f6 + fCos)) << 32) | (((long) Float.floatToRawIntBits(f7 + fSin2)) & 4294967295L), 8), 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                }
                return Unit.f87273a;
            default:
                androidx.compose.ui.graphics.drawscope.d dVar6 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar6.getClass();
                dVar6.w(in.swiggy.dls.componentkit.orderitemcard.ui.a.f81405g, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar6.h() & 4294967295L)) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar6.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar6.h() & 4294967295L)) / 2.0f)) & 4294967295L), (496 & 8) != 0 ? 0.0f : this.b, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
        }
    }
}
