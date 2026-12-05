package in.swiggy.android.feature.chatbubble.v2.ui;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.c0;
import androidx.compose.animation.core.y;
import androidx.compose.animation.f0;
import androidx.compose.animation.g0;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.o;
import androidx.compose.foundation.p;
import androidx.compose.material.b2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import com.facebook.appevents.codeless.i;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import in.swiggy.address.formV2.ui.buildingPhoto.e;
import in.swiggy.android.commonsFeature.utils.FloatyOrderType;
import in.swiggy.android.composer.common.u;
import in.swiggy.android.customisationsheets.sheets.viewmodels.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    public static final void a(in.swiggy.android.commonsFeature.floatingbubble.b bVar, Function0 function0, m mVar, int i2) {
        boolean z;
        g gVar = androidx.compose.ui.b.f6882e;
        g gVar2 = androidx.compose.ui.b.f6880c;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2113625595);
        int i3 = i2 | (i0Var.i(bVar) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            float f2 = ((Boolean) function0.invoke()).booleanValue() ? 6.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            n nVar = n.b;
            q qVarL = i.L(k.k(n2.o(nVar, 64.0f), f2), 2.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            String str = bVar.f32062d;
            int i4 = bVar.b;
            if (str == null) {
                str = "https://media-assets.swiggy.com/android/static-assets/images/multichat_decx_v2.png";
            }
            androidx.compose.animation.f.b(str, null, null, null, null, null, androidx.compose.runtime.internal.g.d(119270059, new e(bVar, 7), i0Var), i0Var, 1572864, 62);
            boolean z2 = bVar.f32067i;
            w wVar = w.f3660a;
            if (!z2 || i4 <= 0) {
                if (z2) {
                    z = true;
                    i0Var.j0(753459617);
                } else {
                    i0Var.j0(766570106);
                    q qVarO = n2.o(wVar.a(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), gVar2), 16.0f);
                    long jC = androidx.compose.ui.graphics.i0.c(4284350272L);
                    androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
                    q qVarF = p.f(p.d(qVarO, jC, fVar), 2.0f, a0.b, fVar);
                    z0 z0VarD2 = r.d(gVar, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    q qVarD2 = j.d(i0Var, qVarF);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
                    z = true;
                    i0Var.s(true);
                }
                i0Var.s(false);
            } else {
                i0Var.j0(765372669);
                q qVarG = n2.g(n2.u(18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, wVar.a(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), gVar2)), 18.0f);
                long jC2 = a0.c(0.5f, a0.f7009e, 14);
                int i5 = in.swiggy.android.feature.chatbubble.v2.util.b.f47960d;
                q qVarA = in.swiggy.android.foodcartcommons.services.c.A(qVarG, jC2, in.swiggy.android.feature.chatbubble.v2.util.b.a(bVar.f32068j, i0Var), 48);
                z0 z0VarD3 = r.d(gVar, false);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                q qVarD3 = j.d(i0Var, qVarA);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
                androidx.compose.animation.f.b(Integer.valueOf(i4), null, null, null, null, null, a.f47953a, i0Var, 1572864, 62);
                i0Var.s(true);
                i0Var.s(false);
                z = true;
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(bVar, function0, i2, 11);
        }
    }

    public static final void b(String str, String str2, String str3, int i2, boolean z, q qVar, FloatyOrderType floatyOrderType, Function0 function0, m mVar, int i3) {
        q qVar2;
        boolean z2;
        boolean z3;
        floatyOrderType.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-171633656);
        int i4 = i3 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.g(str3) ? 256 : 128) | (i0Var.e(i2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z) ? 16384 : 8192) | 196608 | (i0Var.e(floatyOrderType.ordinal()) ? 1048576 : 524288) | (i0Var.i(function0) ? 8388608 : 4194304);
        if (i0Var.Z(i4 & 1, (4793491 & i4) != 4793490)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            n nVar = n.b;
            q qVarM = k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f));
            boolean zI = i0Var.i(view) | ((i4 & 29360128) == 8388608);
            Object objU = i0Var.U();
            if (zI || objU == l.f6605a) {
                objU = new in.swiggy.address.formV2.ui.buildingPhoto.f(10, view, function0);
                i0Var.t0(objU);
            }
            q qVarF = in.swiggy.android.widgetlist.menufooter.di.a.F(qVarM, (Function0) objU);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarF);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            q qVarM2 = k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 1, n2.e(nVar, 1.0f));
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            i2 i2VarA = g2.a(k.f3586a, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarM2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            g gVar = androidx.compose.ui.b.f6882e;
            q qVarO = n2.o(nVar, 36.0f);
            androidx.compose.foundation.shape.f fVar2 = androidx.compose.foundation.shape.g.f4514a;
            q qVarD3 = p.d(androidx.compose.ui.draw.n.a(qVarO, fVar2), a0.c(0.2f, a0.f7007c, 14), fVar2);
            z0 z0VarD = r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD4 = j.d(i0Var, qVarD3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
            coil.compose.l.a(str3, "Chat Avatar", null, null, null, null, null, i0Var, ((i4 >> 6) & 14) | 48, 1020);
            i0Var.s(true);
            n1.a(i0Var, n2.s(nVar, 10.0f));
            q qVarA = j2.a(nVar, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            q qVarD5 = j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function6);
            q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA2 = g2.a(k.f3591g, fVar, i0Var, 54);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            q qVarD6 = j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function3);
            androidx.activity.a.u(iHashCode5, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD6, function6);
            x.g(str, i2 > 0 ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, j2.a(nVar, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var, (i4 & 14) | 1597824, 0, 8096);
            i0 i0Var2 = i0Var;
            n1.a(i0Var2, n2.s(nVar, 6.0f));
            if (i2 > 0) {
                i0Var2.j0(-1693313651);
                q qVarD7 = p.d(n2.u(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.g(nVar, 16.0f)), in.swiggy.android.feature.chatbubble.v2.util.b.a(floatyOrderType, i0Var2), fVar2);
                z0 z0VarD2 = r.d(gVar, false);
                int iHashCode6 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
                q qVarD8 = j.d(i0Var2, qVarD7);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD2, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM6, function3);
                androidx.activity.a.u(iHashCode6, i0Var2, function4, i0Var2, function5);
                androidx.compose.runtime.j.r(i0Var2, qVarD8, function6);
                x.g(String.valueOf(i2), TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, k.o(k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 7), 0, null, 0, false, null, false, null, null, null, i0Var2, 3504, 0, 8176);
                i0Var2 = i0Var2;
                i0Var2.s(true);
                z2 = false;
            } else {
                z2 = false;
                i0Var2.j0(-1697382618);
            }
            i0Var2.s(z2);
            x0.u(i0Var2, true, nVar, 1.0f, i0Var2);
            i0 i0Var3 = i0Var2;
            x.g(str2, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var3, ((i4 >> 3) & 14) | 1597872, 0, 8104);
            i0Var = i0Var3;
            i0Var.s(true);
            i0Var.s(true);
            if (z) {
                i0Var.j0(-1314264454);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                z3 = false;
                i0Var.s(false);
                androidx.compose.material.l.d(null, wVar.m1(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 0, 13);
            } else {
                z3 = false;
                i0Var.j0(-1319740604);
            }
            i0Var.s(z3);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.b(str, str2, str3, i2, z, qVar2, floatyOrderType, function0, i3);
        }
    }

    public static final void c(final float f2, final int i2, final long j2, m mVar, final q qVar) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(747882939);
        int i3 = 2;
        int i4 = (i0Var.d(f2) ? 4 : 2) | i2 | (i0Var.f(j2) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            float fC = kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            boolean zD = i0Var.d(fC) | ((i4 & 112) == 32);
            Object objU = i0Var.U();
            if (zD || objU == l.f6605a) {
                objU = new in.swiggy.android.dls.compose.tooltip.g(fC, j2, i3);
                i0Var.t0(objU);
            }
            r.a(androidx.compose.ui.draw.h.a(qVar, (Function1) objU), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(j2, f2, qVar, i2) { // from class: in.swiggy.android.feature.chatbubble.v2.ui.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ float f47954a;
                public final /* synthetic */ long b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ q f47955c;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    c.c(this.f47954a, iT, this.b, (m) obj, this.f47955c);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(in.swiggy.android.commonsFeature.floatingbubble.b bVar, Function0 function0, Function0 function1, m mVar, int i2) {
        boolean z = bVar.f32071m;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1191974664);
        int i3 = i2 | (i0Var.i(bVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zH = i0Var.h(z);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zH || objU == w0Var) {
                coil.request.i iVar = new coil.request.i(context);
                iVar.f13340c = "https://media-assets.swiggy.com/android/static-assets/images/reply_btn_v2.png";
                iVar.n = Boolean.valueOf(z);
                objU = iVar.b();
                i0Var.t0(objU);
            }
            coil.request.k kVar = (coil.request.k) objU;
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            n nVar = n.b;
            q qVarT = n2.t(nVar, 155.0f, 255.0f);
            i2 i2VarA = g2.a(k.f3591g, fVar, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarT);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
            androidx.compose.runtime.j.q(i0Var, f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            String str = bVar.f32063e;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
            q qVarM = k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, new r1(1.0f, false));
            boolean z2 = (i3 & 896) == 256;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new b2(12, function1);
                i0Var.t0(objU2);
            }
            x.g(str, textStyleV2, textColor, androidx.compose.ui.graphics.i0.h(qVarM, (Function1) objU2), 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var = i0Var;
            q qVarK = k.k(androidx.compose.foundation.layout.c.a(1.0f, n2.c(nVar, 1.0f), false), 8.0f);
            boolean z3 = (i3 & 112) == 32;
            Object objU3 = i0Var.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new b2(11, function0);
                i0Var.t0(objU3);
            }
            coil.compose.l.a(kVar, "reply CTA", androidx.compose.ui.graphics.i0.h(qVarK, (Function1) objU3), null, null, null, null, i0Var, 48, 1016);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(bVar, function0, function1, i2, 26);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [androidx.compose.animation.core.w, androidx.compose.ui.e] */
    /* JADX WARN: Type inference failed for: r5v20 */
    public static final void e(int i2, m mVar, q qVar, Function0 function0) {
        i0 i0Var;
        q qVar2;
        String strG;
        androidx.compose.animation.core.b bVar;
        String str;
        h1 h1Var;
        androidx.compose.animation.core.b bVar2;
        boolean z;
        h1 h1Var2;
        int i3;
        int i4;
        ?? r5;
        f0 f0VarB;
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(757359913);
        int i5 = i2 | (i0Var2.i(function0) ? 4 : 2) | 48;
        if (i0Var2.Z(i5 & 1, (i5 & 19) != 18)) {
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.h(new in.swiggy.android.composer.feature.voiceSearch.ui.f(20, function0));
                i0Var2.t0(objU);
            }
            y2 y2Var = (y2) objU;
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU2);
            }
            androidx.compose.animation.core.b bVar3 = (androidx.compose.animation.core.b) objU2;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU3);
            }
            androidx.compose.animation.core.b bVar4 = (androidx.compose.animation.core.b) objU3;
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU4);
            }
            androidx.compose.animation.core.b bVar5 = (androidx.compose.animation.core.b) objU4;
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var) {
                objU5 = t.p(Boolean.FALSE);
                i0Var2.t0(objU5);
            }
            h1 h1Var3 = (h1) objU5;
            Object objU6 = i0Var2.U();
            if (objU6 == w0Var) {
                objU6 = t.p(Boolean.FALSE);
                i0Var2.t0(objU6);
            }
            h1 h1Var4 = (h1) objU6;
            in.swiggy.android.commonsFeature.floatingbubble.b bVar6 = (in.swiggy.android.commonsFeature.floatingbubble.b) y2Var.getValue();
            if (bVar6 != null) {
                strG = (bVar6.o <= 0 || !h(bVar6)) ? null : g(bVar6);
                if (strG == null) {
                    if (bVar6.f32066h) {
                        String str2 = bVar6.f32061c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        strG = CollectionsKt.b0(kotlin.collections.a0.j(str2, bVar6.f32063e, String.valueOf(bVar6.b)), CLConstants.SALT_DELIMETER, null, null, null, 62);
                    } else {
                        strG = null;
                    }
                }
            } else {
                strG = null;
            }
            in.swiggy.android.commonsFeature.floatingbubble.b bVar7 = (in.swiggy.android.commonsFeature.floatingbubble.b) y2Var.getValue();
            String strG2 = (bVar7 != null && h(bVar7)) ? g(bVar7) : null;
            in.swiggy.android.commonsFeature.floatingbubble.b bVar8 = (in.swiggy.android.commonsFeature.floatingbubble.b) y2Var.getValue();
            Boolean boolValueOf = bVar8 != null ? Boolean.valueOf(bVar8.f32070l) : null;
            boolean zI = i0Var2.i(bVar3) | i0Var2.i(bVar4) | i0Var2.g(strG) | i0Var2.i(view);
            Object objU7 = i0Var2.U();
            if (zI || objU7 == w0Var) {
                String str3 = strG;
                objU7 = new FloatyChatBubbleKt$FloatyChatBubble$1$1(bVar3, bVar4, str3, view, y2Var, h1Var3, null);
                bVar = bVar3;
                str = str3;
                y2Var = y2Var;
                h1Var3 = h1Var3;
                i0Var2.t0(objU7);
            } else {
                str = strG;
                bVar = bVar3;
            }
            androidx.compose.runtime.j.i(str, boolValueOf, (Function2) objU7, i0Var2);
            Boolean bool = (Boolean) h1Var3.getValue();
            bool.booleanValue();
            in.swiggy.android.commonsFeature.floatingbubble.b bVar9 = (in.swiggy.android.commonsFeature.floatingbubble.b) y2Var.getValue();
            Boolean boolValueOf2 = bVar9 != null ? Boolean.valueOf(bVar9.f32070l) : null;
            boolean zG = i0Var2.g(strG2) | i0Var2.i(bVar5);
            Object objU8 = i0Var2.U();
            if (zG || objU8 == w0Var) {
                h1Var = h1Var4;
                bVar2 = bVar5;
                objU8 = new FloatyChatBubbleKt$FloatyChatBubble$2$1(strG2, bVar2, h1Var3, y2Var, h1Var, null);
                i0Var2.t0(objU8);
            } else {
                h1Var = h1Var4;
                bVar2 = bVar5;
            }
            androidx.compose.runtime.j.h(strG2, bool, boolValueOf2, (Function2) objU8, i0Var2);
            in.swiggy.android.commonsFeature.floatingbubble.b bVar10 = (in.swiggy.android.commonsFeature.floatingbubble.b) y2Var.getValue();
            n nVar = n.b;
            if (bVar10 == null) {
                i0Var2.j0(1048770741);
                i0Var2.s(false);
                qVar2 = nVar;
                i0Var = i0Var2;
            } else {
                boolean z2 = bVar10.f32069k;
                boolean z3 = bVar10.f32071m;
                i0Var2.j0(1048770742);
                Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                boolean zH = i0Var2.h(z3);
                Object objU9 = i0Var2.U();
                if (zH || objU9 == w0Var) {
                    coil.request.i iVar = new coil.request.i(context);
                    iVar.f13340c = "https://media-assets.swiggy.com/android/static-assets/images/decx_v4_shadow.png";
                    iVar.n = Boolean.valueOf(z3);
                    objU9 = iVar.b();
                    i0Var2.t0(objU9);
                }
                coil.request.k kVar = (coil.request.k) objU9;
                q qVarE = n1.e(n2.z(nVar, null, 3), IntrinsicSize.Max);
                g gVar = androidx.compose.ui.b.f6879a;
                z0 z0VarD = r.d(gVar, false);
                h1 h1Var5 = h1Var3;
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                q qVarD = j.d(i0Var2, qVarE);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                Function2 function2 = f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                Function2 function3 = f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function4 = f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                Function1 function5 = f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function5);
                Function2 function6 = f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
                q qVarY = n2.y(nVar, null, 3);
                g gVar2 = androidx.compose.ui.b.f6880c;
                w wVar = w.f3660a;
                androidx.compose.animation.core.b bVar11 = bVar;
                qVar2 = nVar;
                coil.compose.l.a(kVar, "Drop shadow for chat bubble", k.o(p.d(wVar.a(qVarY, gVar2), a0.f7014j, androidx.compose.ui.graphics.i0.b), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 69.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), null, null, null, null, i0Var2, 48, 1016);
                if (((Boolean) h1Var.getValue()).booleanValue()) {
                    i0Var2.j0(-870192783);
                    float fFloatValue = ((Number) bVar2.d()).floatValue();
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    z = false;
                    i0Var2.s(false);
                    c(fFloatValue, 0, wVar2.I(), i0Var2, wVar.a(n2.o(qVar2, 104.0f), gVar));
                } else {
                    z = false;
                    i0Var2.j0(-877543720);
                }
                i0Var2.s(z);
                q qVarK = k.k(androidx.compose.ui.draw.n.a(n2.y(qVar2, null, 3), androidx.compose.foundation.shape.g.f4514a), 20.0f);
                long j2 = a0.f7009e;
                long j3 = in.swiggy.android.feature.chatbubble.v2.util.b.f47958a;
                q qVarA = in.swiggy.android.foodcartcommons.services.c.A(qVarK, j2, j3, 56);
                List listJ = kotlin.collections.a0.j(new a0(a0.c(0.4f, j2, 14)), new a0(j3));
                qVarA.getClass();
                listJ.getClass();
                q qVarA2 = androidx.compose.ui.draw.h.a(qVarA, new u(listJ, 2));
                i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                q qVarD2 = j.d(i0Var2, qVarA2);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
                androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
                Object objU10 = i0Var2.U();
                if (objU10 == w0Var) {
                    h1Var2 = h1Var5;
                    objU10 = new o(26, h1Var2);
                    i0Var2.t0(objU10);
                } else {
                    h1Var2 = h1Var5;
                }
                a(bVar10, (Function0) objU10, i0Var2, 48);
                boolean zBooleanValue = ((Boolean) h1Var2.getValue()).booleanValue();
                if (z2) {
                    i3 = 2;
                    i4 = 0;
                    f0VarB = c0.b(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, y.f2696a, 2), androidx.compose.ui.b.f6890m, 12);
                    r5 = 0;
                } else {
                    i3 = 2;
                    i4 = 0;
                    r5 = 0;
                    f0VarB = c0.b(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, y.f2696a, 2), null, 14);
                }
                androidx.compose.animation.o.e(zBooleanValue, null, f0VarB, z2 ? g0.b : c0.k(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, i4, r5, 6), r5, 14).a(c0.f(androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, i4, r5, 6), i3)), null, androidx.compose.runtime.internal.g.d(-84105978, new in.swiggy.android.accounts.components.ui.screen.i(6, bVar10, bVar11, bVar4), i0Var2), i0Var2, 1572870, 18);
                i0Var = i0Var2;
                a1.x(i0Var, true, true, false);
            }
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.g(function0, qVar2, i2, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b A[PHI: r1 r3 r8 r9 r10 r11
  0x004b: PHI (r1v3 in.swiggy.android.feature.chatbubble.v2.ui.FloatyChatBubbleKt$playAlertPulseSequence$1) = 
  (r1v4 in.swiggy.android.feature.chatbubble.v2.ui.FloatyChatBubbleKt$playAlertPulseSequence$1)
  (r1v2 in.swiggy.android.feature.chatbubble.v2.ui.FloatyChatBubbleKt$playAlertPulseSequence$1)
 binds: [B:27:0x00a9, B:16:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x004b: PHI (r3v1 int) = (r3v3 int), (r3v8 int) binds: [B:27:0x00a9, B:16:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x004b: PHI (r8v0 int) = (r8v2 int), (r8v6 int) binds: [B:27:0x00a9, B:16:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x004b: PHI (r9v1 int) = (r9v4 int), (r9v11 int) binds: [B:27:0x00a9, B:16:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x004b: PHI (r10v1 int) = (r10v3 int), (r10v8 int) binds: [B:27:0x00a9, B:16:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x004b: PHI (r11v0 androidx.compose.animation.core.b) = (r11v1 androidx.compose.animation.core.b), (r11v4 androidx.compose.animation.core.b) binds: [B:27:0x00a9, B:16:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:26:0x0097  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00c5 -> B:33:0x00c6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ca -> B:35:0x00cb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object f(androidx.compose.animation.core.b r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.feature.chatbubble.v2.ui.c.f(androidx.compose.animation.core.b, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final String g(in.swiggy.android.commonsFeature.floatingbubble.b bVar) {
        String lowerCase;
        String string;
        String str = bVar.n;
        if (str == null || (string = StringsKt.u0(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        String str2 = bVar.f32061c;
        return CollectionsKt.b0(kotlin.collections.a0.j(str2 != null ? str2 : "", bVar.f32063e, String.valueOf(bVar.b), lowerCase, String.valueOf(bVar.o)), CLConstants.SALT_DELIMETER, null, null, null, 62);
    }

    public static final boolean h(in.swiggy.android.commonsFeature.floatingbubble.b bVar) {
        String lowerCase;
        String string;
        if (bVar == null) {
            return false;
        }
        String str = bVar.n;
        if (str == null || (string = StringsKt.u0(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        return (Intrinsics.e(lowerCase, "high") ? ChatBubbleAlertLevel.HIGH : null) == ChatBubbleAlertLevel.HIGH && bVar.b > 0;
    }
}
