package in.swiggy.dls.im.componentkit.addbutton.compose;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.compose.animation.c0;
import androidx.compose.animation.f0;
import androidx.compose.animation.g0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.text.t0;
import androidx.compose.material.b3;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.android.k;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.i;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.h0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.composer.common.x;
import in.swiggy.android.dls.j;
import in.swiggy.android.dls.p;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.grid.open.item.v4.compose.o;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.foundation.shape.f f83436a = androidx.compose.foundation.shape.g.b(8.0f);
    public static final float b = 8.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f83437c = 16.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f83438d = 15.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f83439e = 16.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f83440f = 15.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f83441g = 4.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f83442h = {in.swiggy.android.dls.f.colorBackgroundAddButton, in.swiggy.android.dls.f.gradientColorAddButton, in.swiggy.android.dls.f.gradientBorderColorAddButton, in.swiggy.android.dls.f.colorBackgroundOverlayLight, in.swiggy.android.dls.f.specialPositive};

    public static final void a(boolean z, m mVar, int i2, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-739837339);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.h(z) ? 32 : 16;
        }
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = i0Var.g(context) | ((i4 & 112) == 32);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                float fP = com.facebook.appevents.cloudbridge.c.p(new ContextThemeWrapper(context, q.Theme_Swiggy_Instamart_Light));
                objU = z ? new h(fP * 1.125f, 1.2222f, -0.011111111f) : new h(fP * 0.875f, 1.2857f, -0.010714324f);
                i0Var.t0(objU);
            }
            h hVar = (h) objU;
            float fS0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).s0();
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = com.facebook.appevents.cloudbridge.c.a(com.facebook.appevents.internal.e.b(j.gilroy_bold, t.f8456j, 12));
                i0Var.t0(objU2);
            }
            t0.b(String.valueOf(i2), null, new b1(k.e(TextColor.TEXT_COLOR_ADD_BUTTON, i0Var), com.google.android.gms.dynamite.f.F0(4294967296L, hVar.f83444a / fS0), t.f8456j, null, (i) objU2, com.google.android.gms.dynamite.f.F0(8589934592L, hVar.f83445c), 0L, null, null, 0, com.google.android.gms.dynamite.f.F0(4294967296L, (hVar.f83444a * hVar.b) / fS0), new h0(false), new androidx.compose.ui.text.style.i(androidx.compose.ui.text.style.f.b, 17, 0), 0, 15073112), null, 0, false, 1, 0, null, i0Var, 1769472, 922);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.shoppingList.ui.d(i2, z, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:104:0x0400  */
    /* JADX WARN: Code duplicated, block: B:106:0x040b  */
    /* JADX WARN: Code duplicated, block: B:109:0x041f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0421  */
    /* JADX WARN: Code duplicated, block: B:113:0x0429  */
    /* JADX WARN: Code duplicated, block: B:116:0x042e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0431  */
    /* JADX WARN: Code duplicated, block: B:121:0x0468 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x046a  */
    /* JADX WARN: Code duplicated, block: B:125:0x047b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0495  */
    /* JADX WARN: Code duplicated, block: B:130:0x049d  */
    /* JADX WARN: Code duplicated, block: B:133:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:134:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:137:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:152:0x0559  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x013f  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:81:0x0200  */
    /* JADX WARN: Code duplicated, block: B:84:0x020c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0225  */
    /* JADX WARN: Code duplicated, block: B:88:0x0291  */
    /* JADX WARN: Code duplicated, block: B:89:0x0295  */
    /* JADX WARN: Code duplicated, block: B:92:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0300  */
    /* JADX WARN: Code duplicated, block: B:97:0x0320  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(g gVar, Function0 function0, final Function0 function1, Function0 function2, ImAddItemButtonSize imAddItemButtonSize, androidx.compose.ui.q qVar, m mVar, int i2, int i3) {
        int i4;
        i0 i0Var;
        float f2;
        float f3;
        boolean z;
        float f4;
        float f5;
        final float f6;
        long jS;
        long jS0;
        boolean z2;
        long jC;
        long jJ0;
        long jH0;
        Context context;
        boolean zG;
        Object objU;
        Object obj;
        final a aVar;
        boolean zG2;
        Object objU2;
        Object objU3;
        androidx.compose.foundation.interaction.l lVar;
        Object objU4;
        final androidx.compose.foundation.interaction.l lVar2;
        h1 h1VarB;
        boolean zBooleanValue;
        final View view;
        String strA;
        String strA2;
        androidx.compose.ui.g gVar2;
        Function0 function3;
        Function2 function4;
        Function2 function5;
        Function2 function6;
        Function1 function7;
        Function2 function8;
        n nVar;
        final float f7;
        androidx.compose.foundation.shape.f fVar;
        int i5;
        w wVar;
        boolean z3;
        androidx.compose.ui.g gVar3;
        Object obj2;
        View view2;
        i0 i0Var2;
        androidx.compose.ui.q qVarA;
        boolean z4;
        boolean z5;
        Object objU5;
        Object obj3;
        boolean zH;
        Object objU6;
        androidx.compose.ui.q qVarO;
        Object obj4 = function2;
        gVar.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-483618969);
        int i6 = i2 | (i0Var3.g(gVar) ? 4 : 2) | (i0Var3.i(function0) ? 32 : 16) | (i0Var3.i(function1) ? 256 : 128) | (i0Var3.i(obj4) ? Barcode.FORMAT_PDF417 : 1024);
        int i7 = i3 & 16;
        if (i7 != 0) {
            i4 = i6 | 24576;
        } else {
            i4 = i6 | (i0Var3.e(imAddItemButtonSize == null ? -1 : imAddItemButtonSize.ordinal()) ? 16384 : 8192);
        }
        int i8 = i4 | (i0Var3.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var3.Z(i8 & 1, (74899 & i8) != 74898)) {
            ImAddItemButtonSize imAddItemButtonSize2 = i7 != 0 ? ImAddItemButtonSize.COMPACT : imAddItemButtonSize;
            final int iD = r.d(gVar.f83443a, 0, 9999);
            boolean z6 = iD > 0;
            ImAddItemButtonSize imAddItemButtonSize3 = ImAddItemButtonSize.LARGE;
            if (imAddItemButtonSize2 == imAddItemButtonSize3 && z6) {
                f3 = 96.0f;
            } else {
                if (imAddItemButtonSize2 == imAddItemButtonSize3) {
                    f2 = 36.0f;
                } else if (z6) {
                    f3 = 76.0f;
                } else {
                    f2 = 32.0f;
                }
                if (imAddItemButtonSize2 == imAddItemButtonSize3) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    f4 = 36.0f;
                } else {
                    f4 = 32.0f;
                }
                if (z) {
                    f5 = f83437c;
                } else {
                    f5 = b;
                }
                f6 = f5;
                jS = com.google.android.gms.dynamite.f.b0(i0Var3).s();
                jS0 = com.google.android.gms.dynamite.f.b0(i0Var3).S0();
                z2 = z6;
                jC = a0.c(0.6f, com.google.android.gms.dynamite.f.b0(i0Var3).x1(), 14);
                jJ0 = com.google.android.gms.dynamite.f.b0(i0Var3).j0();
                final boolean z7 = z;
                jH0 = com.google.android.gms.dynamite.f.b0(i0Var3).h0();
                ImAddItemButtonSize imAddItemButtonSize4 = imAddItemButtonSize2;
                context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
                zG = i0Var3.g(context) | i0Var3.f(jS) | i0Var3.f(jS0) | i0Var3.f(jC) | i0Var3.f(jJ0) | i0Var3.f(jH0);
                objU = i0Var3.U();
                obj = l.f6605a;
                if (zG || objU == obj) {
                    TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(context, q.Theme_Swiggy_Instamart_Light).obtainStyledAttributes(f83442h);
                    typedArrayObtainStyledAttributes.getClass();
                    Object aVar2 = new a(androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes.getColor(0, androidx.compose.ui.graphics.i0.o(jS))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes.getColor(1, androidx.compose.ui.graphics.i0.o(jS0))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes.getColor(2, androidx.compose.ui.graphics.i0.o(jC))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes.getColor(3, androidx.compose.ui.graphics.i0.o(jJ0))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes.getColor(4, androidx.compose.ui.graphics.i0.o(jH0))));
                    typedArrayObtainStyledAttributes.recycle();
                    i0Var3.t0(aVar2);
                    objU = aVar2;
                }
                aVar = (a) objU;
                zG2 = i0Var3.g(aVar);
                objU2 = i0Var3.U();
                if (zG2 || objU2 == obj) {
                    objU2 = com.moengage.pushbase.a.X(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new a0(aVar.f83422a)), new Pair(Float.valueOf(0.6f), new a0(aVar.f83422a)), new Pair(Float.valueOf(1.0f), new a0(aVar.b))});
                    i0Var3.t0(objU2);
                }
                androidx.compose.ui.graphics.w wVar2 = (androidx.compose.ui.graphics.w) objU2;
                objU3 = i0Var3.U();
                if (objU3 == obj) {
                    objU3 = androidx.camera.camera2.internal.l.e(i0Var3);
                }
                lVar = (androidx.compose.foundation.interaction.l) objU3;
                objU4 = i0Var3.U();
                if (objU4 == obj) {
                    objU4 = androidx.camera.camera2.internal.l.e(i0Var3);
                }
                lVar2 = (androidx.compose.foundation.interaction.l) objU4;
                h1VarB = androidx.compose.foundation.interaction.e.b(lVar, i0Var3);
                if (z2) {
                    i0Var3.j0(2124792823);
                    zBooleanValue = ((Boolean) androidx.compose.foundation.interaction.e.b(lVar2, i0Var3).getValue()).booleanValue();
                    i0Var3.s(false);
                } else {
                    i0Var3.j0(2124864774);
                    i0Var3.s(false);
                    zBooleanValue = false;
                }
                view = (View) i0Var3.k(AndroidCompositionLocals_androidKt.f7936f);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, p.add_button_description);
                strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, p.increment_button_description);
                final String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, p.decrement_button_description);
                Object objA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, p.cart_button_description);
                androidx.compose.ui.q qVarP = n2.p(qVar, f2 + 4.0f, f4 + 8.0f);
                gVar2 = androidx.compose.ui.b.f6883f;
                boolean z8 = zBooleanValue;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
                int iHashCode = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarP);
                androidx.compose.ui.node.g.N0.getClass();
                function3 = androidx.compose.ui.node.f.b;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function3);
                } else {
                    i0Var3.w0();
                }
                function4 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var3, z0VarD, function4);
                function5 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var3, kVarM, function5);
                Integer numValueOf = Integer.valueOf(iHashCode);
                function6 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var3, numValueOf, function6);
                function7 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var3, function7);
                function8 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var3, qVarD, function8);
                nVar = n.b;
                androidx.compose.ui.q qVarP2 = n2.p(nVar, f2, f4);
                f7 = f4;
                fVar = f83436a;
                androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.h.a(androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(qVarP2, fVar), wVar2, fVar, 4), new o(aVar.f83423c, 14));
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarA2);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function3);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, z0VarD2, function4);
                androidx.compose.runtime.j.r(i0Var3, kVarM2, function5);
                androidx.activity.a.u(iHashCode2, i0Var3, function6, i0Var3, function7);
                androidx.compose.runtime.j.r(i0Var3, qVarD2, function8);
                if (!((Boolean) h1VarB.getValue()).booleanValue() || z8) {
                    i5 = 0;
                    i0Var3.j0(-834738344);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.f3607c, aVar.f83424d, fVar), i0Var3, 0);
                    i0Var3.s(false);
                } else {
                    i0Var3.j0(-841368345);
                    i5 = 0;
                    i0Var3.s(false);
                }
                f0 f0VarH = c0.h(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, i5, null, 6), com.facebook.appevents.cloudbridge.c.e(1.0f, 0.5f), 2);
                g0 g0VarJ = c0.j(androidx.compose.animation.core.c.i(i5, i5, null, 6), 0L, 6);
                androidx.compose.ui.g gVar4 = androidx.compose.ui.b.f6881d;
                wVar = w.f3660a;
                z3 = i5;
                imAddItemButtonSize = imAddItemButtonSize4;
                androidx.compose.animation.o.d(z2, wVar.a(nVar, gVar4), f0VarH, g0VarJ, null, androidx.compose.runtime.internal.g.d(578259075, new kotlin.jvm.functions.c() { // from class: in.swiggy.dls.im.componentkit.addbutton.compose.b
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj5, Object obj6, Object obj7) {
                        ((Integer) obj7).getClass();
                        ((androidx.compose.animation.p) obj5).getClass();
                        n nVar2 = n.b;
                        androidx.compose.ui.q qVarO2 = n2.o(nVar2, f7);
                        androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
                        i0 i0Var4 = (i0) ((m) obj6);
                        View view3 = view;
                        boolean zI = i0Var4.i(view3);
                        Function0 function9 = function1;
                        boolean zG3 = zI | i0Var4.g(function9);
                        Object objU7 = i0Var4.U();
                        w0 w0Var = l.f6605a;
                        if (zG3 || objU7 == w0Var) {
                            objU7 = new c(2, view3, function9);
                            i0Var4.t0(objU7);
                        }
                        androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarO2, lVar2, null, false, null, kVar, (Function0) objU7, 12);
                        String str = strA3;
                        boolean zG4 = i0Var4.g(str);
                        Object objU8 = i0Var4.U();
                        if (zG4 || objU8 == w0Var) {
                            objU8 = new in.swiggy.android.widget.menu.header.compose.p(str, 18);
                            i0Var4.t0(objU8);
                        }
                        androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarI, false, (Function1) objU8);
                        z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, false);
                        int iHashCode3 = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarB);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function10 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function10);
                        } else {
                            i0Var4.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var4, z0VarD3, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var4, kVarM3, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var4, qVarD3, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.ic_sub_icon_green, i0Var4, 0), null, n2.p(androidx.compose.foundation.layout.k.o(nVar2, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f.f83440f, f.f83441g), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(aVar.f83425e, 5), i0Var4, 56, 56);
                        i0Var4.s(true);
                        return Unit.f87273a;
                    }
                }, i0Var3), i0Var3, 199680, 16);
                f0 f0VarH2 = c0.h(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, z3 ? 1 : 0, null, 6), 0L, 6);
                g0 g0VarJ2 = c0.j(androidx.compose.animation.core.c.i(z3 ? 1 : 0, z3 ? 1 : 0, null, 6), 0L, 6);
                gVar3 = androidx.compose.ui.b.f6882e;
                androidx.compose.animation.o.d(z2, wVar.a(nVar, gVar3), f0VarH2, g0VarJ2, null, androidx.compose.runtime.internal.g.d(-1100792852, new kotlin.jvm.functions.c() { // from class: in.swiggy.dls.im.componentkit.addbutton.compose.d
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj5, Object obj6, Object obj7) {
                        ((Integer) obj7).getClass();
                        ((androidx.compose.animation.p) obj5).getClass();
                        Integer numValueOf2 = Integer.valueOf(iD);
                        i0 i0Var4 = (i0) ((m) obj6);
                        Object objU7 = i0Var4.U();
                        if (objU7 == l.f6605a) {
                            objU7 = new in.swiggy.dls.do_component_kit.offerwidget.v1.b(5);
                            i0Var4.t0(objU7);
                        }
                        final boolean z9 = z7;
                        androidx.compose.animation.f.b(numValueOf2, null, (Function1) objU7, null, "ImAddItemButtonQuantity", null, androidx.compose.runtime.internal.g.d(-518759582, new kotlin.jvm.functions.d() { // from class: in.swiggy.dls.im.componentkit.addbutton.compose.e
                            @Override // kotlin.jvm.functions.d
                            public final Object invoke(Object obj8, Object obj9, Object obj10, Object obj11) {
                                int iIntValue = ((Integer) obj9).intValue();
                                int iIntValue2 = ((Integer) obj11).intValue();
                                ((androidx.compose.animation.h) obj8).getClass();
                                f.a(z9, (m) obj10, iIntValue, (iIntValue2 >> 3) & 14);
                                return Unit.f87273a;
                            }
                        }, i0Var4), i0Var4, 1597824, 42);
                        return Unit.f87273a;
                    }
                }, i0Var3), i0Var3, 200064, 16);
                if (iD < 9999) {
                    i0Var3.j0(-831478725);
                    if (z2) {
                        qVarA = wVar.a(n2.o(nVar, f7), gVar2);
                    } else {
                        qVarA = n2.f3607c;
                    }
                    androidx.compose.ui.q qVar2 = qVarA;
                    androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(z3 ? 1 : 0);
                    view2 = view;
                    boolean zI = i0Var3.i(view2);
                    if ((i8 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = z3 ? 1 : 0;
                    }
                    z5 = (zI ? 1 : 0) | z4;
                    objU5 = i0Var3.U();
                    if (z5 == 0) {
                        obj3 = obj;
                        if (objU5 == obj3) {
                        }
                        androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVar2, lVar, null, false, null, kVar, (Function0) objU5, 12);
                        zH = i0Var3.h(z2) | i0Var3.g(strA2) | i0Var3.g(strA);
                        objU6 = i0Var3.U();
                        if (zH || objU6 == obj3) {
                            objU6 = new x(1, strA2, strA, z2);
                            i0Var3.t0(objU6);
                        }
                        androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarI, z3, (Function1) objU6);
                        if (z2) {
                            gVar3 = gVar2;
                        }
                        z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar3, z3);
                        int iHashCode3 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarB);
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function3);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, z0VarD3, function4);
                        androidx.compose.runtime.j.r(i0Var3, kVarM3, function5);
                        androidx.activity.a.u(iHashCode3, i0Var3, function6, i0Var3, function7);
                        androidx.compose.runtime.j.r(i0Var3, qVarD3, function8);
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.ic_add_icon_green, i0Var3, z3 ? 1 : 0);
                        androidx.compose.ui.graphics.q qVar3 = new androidx.compose.ui.graphics.q(aVar.f83425e, 5);
                        if (z2) {
                            qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        } else {
                            qVarO = nVar;
                        }
                        obj2 = obj3;
                        androidx.compose.foundation.p.a(cVarA0, null, n2.p(qVarO, f83438d, f83439e), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar3, i0Var3, 56, 56);
                        i0 i0Var4 = i0Var3;
                        i0Var4.s(true);
                        i0Var2 = i0Var4;
                    } else {
                        obj3 = obj;
                    }
                    objU5 = new c(1, view2, function0);
                    i0Var3.t0(objU5);
                    androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVar2, lVar, null, false, null, kVar, (Function0) objU5, 12);
                    zH = i0Var3.h(z2) | i0Var3.g(strA2) | i0Var3.g(strA);
                    objU6 = i0Var3.U();
                    if (zH) {
                        objU6 = new x(1, strA2, strA, z2);
                        i0Var3.t0(objU6);
                    } else {
                        objU6 = new x(1, strA2, strA, z2);
                        i0Var3.t0(objU6);
                    }
                    androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarI2, z3, (Function1) objU6);
                    if (z2) {
                        gVar3 = gVar2;
                    }
                    z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar3, z3);
                    int iHashCode4 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarB2);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function3);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD4, function4);
                    androidx.compose.runtime.j.r(i0Var3, kVarM4, function5);
                    androidx.activity.a.u(iHashCode4, i0Var3, function6, i0Var3, function7);
                    androidx.compose.runtime.j.r(i0Var3, qVarD4, function8);
                    androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.ic_add_icon_green, i0Var3, z3 ? 1 : 0);
                    androidx.compose.ui.graphics.q qVar4 = new androidx.compose.ui.graphics.q(aVar.f83425e, 5);
                    if (z2) {
                        qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    } else {
                        qVarO = nVar;
                    }
                    obj2 = obj3;
                    androidx.compose.foundation.p.a(cVarA1, null, n2.p(qVarO, f83438d, f83439e), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar4, i0Var3, 56, 56);
                    i0 i0Var5 = i0Var3;
                    i0Var5.s(true);
                    i0Var2 = i0Var5;
                } else {
                    obj2 = obj;
                    view2 = view;
                    i0Var3.j0(-841368345);
                    i0Var2 = i0Var3;
                }
                i0Var2.s(z3);
                if (z2 || function2 == null) {
                    obj4 = function2;
                    i0Var2.j0(-841368345);
                } else {
                    i0Var2.j0(-829522346);
                    androidx.compose.ui.q qVarA3 = wVar.a(n2.o(nVar, 1.0f), gVar2);
                    boolean z9 = (i0Var2.g(objA) ? 1 : 0) | (i0Var2.i(view2) ? 1 : 0) | ((i8 & 7168) == 2048 ? true : z3 ? 1 : 0);
                    Object objU7 = i0Var2.U();
                    if (z9 || objU7 == obj2) {
                        obj4 = function2;
                        objU7 = new in.swiggy.android.widget.dish.compose.factory.j(24, objA, view2, obj4);
                        i0Var2.t0(objU7);
                    } else {
                        obj4 = function2;
                    }
                    androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.b(qVarA3, z3, (Function1) objU7), i0Var2, z3 ? 1 : 0);
                }
                i0Var2.s(z3);
                i0Var2.s(true);
                i0Var2.s(true);
                i0Var = i0Var2;
            }
            f2 = f3;
            if (imAddItemButtonSize2 == imAddItemButtonSize3) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                f4 = 36.0f;
            } else {
                f4 = 32.0f;
            }
            if (z) {
                f5 = f83437c;
            } else {
                f5 = b;
            }
            f6 = f5;
            jS = com.google.android.gms.dynamite.f.b0(i0Var3).s();
            jS0 = com.google.android.gms.dynamite.f.b0(i0Var3).S0();
            z2 = z6;
            jC = a0.c(0.6f, com.google.android.gms.dynamite.f.b0(i0Var3).x1(), 14);
            jJ0 = com.google.android.gms.dynamite.f.b0(i0Var3).j0();
            final boolean z10 = z;
            jH0 = com.google.android.gms.dynamite.f.b0(i0Var3).h0();
            ImAddItemButtonSize imAddItemButtonSize5 = imAddItemButtonSize2;
            context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
            zG = i0Var3.g(context) | i0Var3.f(jS) | i0Var3.f(jS0) | i0Var3.f(jC) | i0Var3.f(jJ0) | i0Var3.f(jH0);
            objU = i0Var3.U();
            obj = l.f6605a;
            if (zG) {
                TypedArray typedArrayObtainStyledAttributes2 = new ContextThemeWrapper(context, q.Theme_Swiggy_Instamart_Light).obtainStyledAttributes(f83442h);
                typedArrayObtainStyledAttributes2.getClass();
                Object aVar3 = new a(androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes2.getColor(0, androidx.compose.ui.graphics.i0.o(jS))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes2.getColor(1, androidx.compose.ui.graphics.i0.o(jS0))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes2.getColor(2, androidx.compose.ui.graphics.i0.o(jC))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes2.getColor(3, androidx.compose.ui.graphics.i0.o(jJ0))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes2.getColor(4, androidx.compose.ui.graphics.i0.o(jH0))));
                typedArrayObtainStyledAttributes2.recycle();
                i0Var3.t0(aVar3);
                objU = aVar3;
            } else {
                TypedArray typedArrayObtainStyledAttributes3 = new ContextThemeWrapper(context, q.Theme_Swiggy_Instamart_Light).obtainStyledAttributes(f83442h);
                typedArrayObtainStyledAttributes3.getClass();
                Object aVar4 = new a(androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes3.getColor(0, androidx.compose.ui.graphics.i0.o(jS))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes3.getColor(1, androidx.compose.ui.graphics.i0.o(jS0))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes3.getColor(2, androidx.compose.ui.graphics.i0.o(jC))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes3.getColor(3, androidx.compose.ui.graphics.i0.o(jJ0))), androidx.compose.ui.graphics.i0.b(typedArrayObtainStyledAttributes3.getColor(4, androidx.compose.ui.graphics.i0.o(jH0))));
                typedArrayObtainStyledAttributes3.recycle();
                i0Var3.t0(aVar4);
                objU = aVar4;
            }
            aVar = (a) objU;
            zG2 = i0Var3.g(aVar);
            objU2 = i0Var3.U();
            if (zG2) {
                objU2 = com.moengage.pushbase.a.X(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new a0(aVar.f83422a)), new Pair(Float.valueOf(0.6f), new a0(aVar.f83422a)), new Pair(Float.valueOf(1.0f), new a0(aVar.b))});
                i0Var3.t0(objU2);
            } else {
                objU2 = com.moengage.pushbase.a.X(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new a0(aVar.f83422a)), new Pair(Float.valueOf(0.6f), new a0(aVar.f83422a)), new Pair(Float.valueOf(1.0f), new a0(aVar.b))});
                i0Var3.t0(objU2);
            }
            androidx.compose.ui.graphics.w wVar3 = (androidx.compose.ui.graphics.w) objU2;
            objU3 = i0Var3.U();
            if (objU3 == obj) {
                objU3 = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            lVar = (androidx.compose.foundation.interaction.l) objU3;
            objU4 = i0Var3.U();
            if (objU4 == obj) {
                objU4 = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            lVar2 = (androidx.compose.foundation.interaction.l) objU4;
            h1VarB = androidx.compose.foundation.interaction.e.b(lVar, i0Var3);
            if (z2) {
                i0Var3.j0(2124792823);
                zBooleanValue = ((Boolean) androidx.compose.foundation.interaction.e.b(lVar2, i0Var3).getValue()).booleanValue();
                i0Var3.s(false);
            } else {
                i0Var3.j0(2124864774);
                i0Var3.s(false);
                zBooleanValue = false;
            }
            view = (View) i0Var3.k(AndroidCompositionLocals_androidKt.f7936f);
            strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, p.add_button_description);
            strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, p.increment_button_description);
            final String strA4 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, p.decrement_button_description);
            Object objA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, p.cart_button_description);
            androidx.compose.ui.q qVarP3 = n2.p(qVar, f2 + 4.0f, f4 + 8.0f);
            gVar2 = androidx.compose.ui.b.f6883f;
            boolean z11 = zBooleanValue;
            z0 z0VarD5 = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode5 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var3, qVarP3);
            androidx.compose.ui.node.g.N0.getClass();
            function3 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function3);
            } else {
                i0Var3.w0();
            }
            function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, z0VarD5, function4);
            function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM5, function5);
            Integer numValueOf2 = Integer.valueOf(iHashCode5);
            function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf2, function6);
            function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function7);
            function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD5, function8);
            nVar = n.b;
            androidx.compose.ui.q qVarP4 = n2.p(nVar, f2, f4);
            f7 = f4;
            fVar = f83436a;
            androidx.compose.ui.q qVarA4 = androidx.compose.ui.draw.h.a(androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(qVarP4, fVar), wVar3, fVar, 4), new o(aVar.f83423c, 14));
            z0 z0VarD6 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode6 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var3.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var3, qVarA4);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function3);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, z0VarD6, function4);
            androidx.compose.runtime.j.r(i0Var3, kVarM6, function5);
            androidx.activity.a.u(iHashCode6, i0Var3, function6, i0Var3, function7);
            androidx.compose.runtime.j.r(i0Var3, qVarD6, function8);
            if (((Boolean) h1VarB.getValue()).booleanValue()) {
                i5 = 0;
                i0Var3.j0(-834738344);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.f3607c, aVar.f83424d, fVar), i0Var3, 0);
                i0Var3.s(false);
            } else {
                i5 = 0;
                i0Var3.j0(-834738344);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.f3607c, aVar.f83424d, fVar), i0Var3, 0);
                i0Var3.s(false);
            }
            f0 f0VarH3 = c0.h(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, i5, null, 6), com.facebook.appevents.cloudbridge.c.e(1.0f, 0.5f), 2);
            g0 g0VarJ3 = c0.j(androidx.compose.animation.core.c.i(i5, i5, null, 6), 0L, 6);
            androidx.compose.ui.g gVar5 = androidx.compose.ui.b.f6881d;
            wVar = w.f3660a;
            z3 = i5;
            imAddItemButtonSize = imAddItemButtonSize5;
            androidx.compose.animation.o.d(z2, wVar.a(nVar, gVar5), f0VarH3, g0VarJ3, null, androidx.compose.runtime.internal.g.d(578259075, new kotlin.jvm.functions.c() { // from class: in.swiggy.dls.im.componentkit.addbutton.compose.b
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj5, Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    ((androidx.compose.animation.p) obj5).getClass();
                    n nVar2 = n.b;
                    androidx.compose.ui.q qVarO2 = n2.o(nVar2, f7);
                    androidx.compose.ui.semantics.k kVar2 = new androidx.compose.ui.semantics.k(0);
                    i0 i0Var6 = (i0) ((m) obj6);
                    View view3 = view;
                    boolean zI2 = i0Var6.i(view3);
                    Function0 function9 = function1;
                    boolean zG3 = zI2 | i0Var6.g(function9);
                    Object objU8 = i0Var6.U();
                    w0 w0Var = l.f6605a;
                    if (zG3 || objU8 == w0Var) {
                        objU8 = new c(2, view3, function9);
                        i0Var6.t0(objU8);
                    }
                    androidx.compose.ui.q qVarI3 = androidx.compose.foundation.p.i(qVarO2, lVar2, null, false, null, kVar2, (Function0) objU8, 12);
                    String str = strA4;
                    boolean zG4 = i0Var6.g(str);
                    Object objU9 = i0Var6.U();
                    if (zG4 || objU9 == w0Var) {
                        objU9 = new in.swiggy.android.widget.menu.header.compose.p(str, 18);
                        i0Var6.t0(objU9);
                    }
                    androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVarI3, false, (Function1) objU9);
                    z0 z0VarD7 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, false);
                    int iHashCode7 = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM7 = i0Var6.m();
                    androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var6, qVarB3);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function10 = androidx.compose.ui.node.f.b;
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function10);
                    } else {
                        i0Var6.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var6, z0VarD7, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var6, kVarM7, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var6, Integer.valueOf(iHashCode7), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var6, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var6, qVarD7, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.ic_sub_icon_green, i0Var6, 0), null, n2.p(androidx.compose.foundation.layout.k.o(nVar2, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f.f83440f, f.f83441g), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(aVar.f83425e, 5), i0Var6, 56, 56);
                    i0Var6.s(true);
                    return Unit.f87273a;
                }
            }, i0Var3), i0Var3, 199680, 16);
            f0 f0VarH4 = c0.h(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, z3 ? 1 : 0, null, 6), 0L, 6);
            g0 g0VarJ4 = c0.j(androidx.compose.animation.core.c.i(z3 ? 1 : 0, z3 ? 1 : 0, null, 6), 0L, 6);
            gVar3 = androidx.compose.ui.b.f6882e;
            androidx.compose.animation.o.d(z2, wVar.a(nVar, gVar3), f0VarH4, g0VarJ4, null, androidx.compose.runtime.internal.g.d(-1100792852, new kotlin.jvm.functions.c() { // from class: in.swiggy.dls.im.componentkit.addbutton.compose.d
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj5, Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    ((androidx.compose.animation.p) obj5).getClass();
                    Integer numValueOf3 = Integer.valueOf(iD);
                    i0 i0Var6 = (i0) ((m) obj6);
                    Object objU8 = i0Var6.U();
                    if (objU8 == l.f6605a) {
                        objU8 = new in.swiggy.dls.do_component_kit.offerwidget.v1.b(5);
                        i0Var6.t0(objU8);
                    }
                    final boolean z12 = z10;
                    androidx.compose.animation.f.b(numValueOf3, null, (Function1) objU8, null, "ImAddItemButtonQuantity", null, androidx.compose.runtime.internal.g.d(-518759582, new kotlin.jvm.functions.d() { // from class: in.swiggy.dls.im.componentkit.addbutton.compose.e
                        @Override // kotlin.jvm.functions.d
                        public final Object invoke(Object obj8, Object obj9, Object obj10, Object obj11) {
                            int iIntValue = ((Integer) obj9).intValue();
                            int iIntValue2 = ((Integer) obj11).intValue();
                            ((androidx.compose.animation.h) obj8).getClass();
                            f.a(z12, (m) obj10, iIntValue, (iIntValue2 >> 3) & 14);
                            return Unit.f87273a;
                        }
                    }, i0Var6), i0Var6, 1597824, 42);
                    return Unit.f87273a;
                }
            }, i0Var3), i0Var3, 200064, 16);
            if (iD < 9999) {
                i0Var3.j0(-831478725);
                if (z2) {
                    qVarA = wVar.a(n2.o(nVar, f7), gVar2);
                } else {
                    qVarA = n2.f3607c;
                }
                androidx.compose.ui.q qVar5 = qVarA;
                androidx.compose.ui.semantics.k kVar2 = new androidx.compose.ui.semantics.k(z3 ? 1 : 0);
                view2 = view;
                boolean zI2 = i0Var3.i(view2);
                if ((i8 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = z3 ? 1 : 0;
                }
                z5 = (zI2 ? 1 : 0) | z4;
                objU5 = i0Var3.U();
                if (z5 == 0) {
                    obj3 = obj;
                    if (objU5 == obj3) {
                    }
                    androidx.compose.ui.q qVarI3 = androidx.compose.foundation.p.i(qVar5, lVar, null, false, null, kVar2, (Function0) objU5, 12);
                    zH = i0Var3.h(z2) | i0Var3.g(strA2) | i0Var3.g(strA);
                    objU6 = i0Var3.U();
                    if (zH) {
                        objU6 = new x(1, strA2, strA, z2);
                        i0Var3.t0(objU6);
                    } else {
                        objU6 = new x(1, strA2, strA, z2);
                        i0Var3.t0(objU6);
                    }
                    androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVarI3, z3, (Function1) objU6);
                    if (z2) {
                        gVar3 = gVar2;
                    }
                    z0 z0VarD7 = androidx.compose.foundation.layout.r.d(gVar3, z3);
                    int iHashCode7 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM7 = i0Var3.m();
                    androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var3, qVarB3);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function3);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD7, function4);
                    androidx.compose.runtime.j.r(i0Var3, kVarM7, function5);
                    androidx.activity.a.u(iHashCode7, i0Var3, function6, i0Var3, function7);
                    androidx.compose.runtime.j.r(i0Var3, qVarD7, function8);
                    androidx.compose.ui.graphics.painter.c cVarA2 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.ic_add_icon_green, i0Var3, z3 ? 1 : 0);
                    androidx.compose.ui.graphics.q qVar6 = new androidx.compose.ui.graphics.q(aVar.f83425e, 5);
                    if (z2) {
                        qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    } else {
                        qVarO = nVar;
                    }
                    obj2 = obj3;
                    androidx.compose.foundation.p.a(cVarA2, null, n2.p(qVarO, f83438d, f83439e), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar6, i0Var3, 56, 56);
                    i0 i0Var6 = i0Var3;
                    i0Var6.s(true);
                    i0Var2 = i0Var6;
                } else {
                    obj3 = obj;
                }
                objU5 = new c(1, view2, function0);
                i0Var3.t0(objU5);
                androidx.compose.ui.q qVarI4 = androidx.compose.foundation.p.i(qVar5, lVar, null, false, null, kVar2, (Function0) objU5, 12);
                zH = i0Var3.h(z2) | i0Var3.g(strA2) | i0Var3.g(strA);
                objU6 = i0Var3.U();
                if (zH) {
                    objU6 = new x(1, strA2, strA, z2);
                    i0Var3.t0(objU6);
                } else {
                    objU6 = new x(1, strA2, strA, z2);
                    i0Var3.t0(objU6);
                }
                androidx.compose.ui.q qVarB4 = androidx.compose.ui.semantics.r.b(qVarI4, z3, (Function1) objU6);
                if (z2) {
                    gVar3 = gVar2;
                }
                z0 z0VarD8 = androidx.compose.foundation.layout.r.d(gVar3, z3);
                int iHashCode8 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM8 = i0Var3.m();
                androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var3, qVarB4);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function3);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, z0VarD8, function4);
                androidx.compose.runtime.j.r(i0Var3, kVarM8, function5);
                androidx.activity.a.u(iHashCode8, i0Var3, function6, i0Var3, function7);
                androidx.compose.runtime.j.r(i0Var3, qVarD8, function8);
                androidx.compose.ui.graphics.painter.c cVarA3 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.ic_add_icon_green, i0Var3, z3 ? 1 : 0);
                androidx.compose.ui.graphics.q qVar7 = new androidx.compose.ui.graphics.q(aVar.f83425e, 5);
                if (z2) {
                    qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                } else {
                    qVarO = nVar;
                }
                obj2 = obj3;
                androidx.compose.foundation.p.a(cVarA3, null, n2.p(qVarO, f83438d, f83439e), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar7, i0Var3, 56, 56);
                i0 i0Var7 = i0Var3;
                i0Var7.s(true);
                i0Var2 = i0Var7;
            } else {
                obj2 = obj;
                view2 = view;
                i0Var3.j0(-841368345);
                i0Var2 = i0Var3;
            }
            i0Var2.s(z3);
            if (z2) {
                obj4 = function2;
                i0Var2.j0(-841368345);
            } else {
                obj4 = function2;
                i0Var2.j0(-841368345);
            }
            i0Var2.s(z3);
            i0Var2.s(true);
            i0Var2.s(true);
            i0Var = i0Var2;
        } else {
            i0Var3.c0();
            i0Var = i0Var3;
        }
        ImAddItemButtonSize imAddItemButtonSize6 = imAddItemButtonSize;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(gVar, function0, function1, obj4, imAddItemButtonSize6, qVar, i2, i3, 15);
        }
    }
}
