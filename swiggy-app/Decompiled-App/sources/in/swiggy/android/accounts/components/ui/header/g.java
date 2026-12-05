package in.swiggy.android.accounts.components.ui.header;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.app.c0;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.g0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.i1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.text.b1;
import com.facebook.internal.x;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.android.dw.schema.properties.g1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.accounts.components.data.header.v;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f29443a = new androidx.compose.runtime.internal.f(new g1(29), false, 228577172);

    static {
        new androidx.compose.runtime.internal.f(new f(0), false, 1048767044);
        new androidx.compose.runtime.internal.f(new f(1), false, -1768105851);
        new androidx.compose.runtime.internal.f(new f(2), false, -33946414);
        new androidx.compose.runtime.internal.f(new f(3), false, 1924592282);
        new androidx.compose.runtime.internal.f(new f(4), false, -562312015);
    }

    public static final void a(in.swiggy.android.accounts.components.data.header.a aVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        Haptic haptic2;
        Bitmap bitmapS;
        Function2 function2;
        androidx.compose.ui.n nVar;
        i0 i0Var;
        androidx.compose.foundation.layout.f fVar;
        boolean z;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1068941187);
        int i3 = i2 | (i0Var2.g(aVar) ? 4 : 2) | 48;
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            Haptic haptic3 = Haptic.Weak;
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            Integer num = aVar.f29300g;
            boolean z2 = aVar.f29297d;
            String str = aVar.f29295a;
            boolean zG = i0Var2.g(num);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                if (num != null) {
                    Drawable drawableQ = com.bumptech.glide.e.q(context, num.intValue());
                    objU = (drawableQ == null || (bitmapS = com.facebook.appevents.iap.t.S(drawableQ, 0, 0, 7)) == null) ? null : new androidx.compose.ui.graphics.i(bitmapS);
                } else {
                    objU = null;
                }
                i0Var2.t0(objU);
            }
            androidx.compose.ui.graphics.i iVar = (androidx.compose.ui.graphics.i) objU;
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.double_tap_to_open, new Object[]{str}, i0Var2);
            boolean zG2 = i0Var2.g(strZ);
            Object objU2 = i0Var2.U();
            int i4 = 6;
            if (zG2 || objU2 == w0Var) {
                objU2 = new i1(strZ, i4);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.semantics.r.a(nVar2, (Function1) objU2), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.white), androidx.compose.ui.graphics.i0.b);
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU3;
            boolean zI = ((i3 & 14) == 4) | i0Var2.i(view);
            Object objU4 = i0Var2.U();
            if (zI || objU4 == w0Var) {
                objU4 = new androidx.compose.foundation.gestures.h(19, view, haptic3, aVar);
                i0Var2.t0(objU4);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.i(qVarD, lVar, null, false, null, null, (Function0) objU4, 28), 8.0f, aVar.f29302i ? 20.0f : 14.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2);
            int i5 = in.swiggy.android.composer.d.test_tag_item_swiggy_cbcc;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            androidx.compose.ui.q qVarG = h2.g(qVarM, in.swiggy.android.widget.instamart.grid.di.a.z(i5, new Object[]{lowerCase}, i0Var2));
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var) {
                objU5 = new com.mixpanel.android.sessionreplay.models.a(29);
                i0Var2.t0(objU5);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarG, false, (Function1) objU5);
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar3 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar3, fVar2, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarB);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function6);
            if (num != null) {
                i0Var2.j0(1434680532);
                if (iVar == null) {
                    i0Var2.j0(1525423533);
                    i0Var2.s(false);
                    nVar = nVar2;
                    i0Var = i0Var2;
                    fVar = fVar3;
                    z = false;
                    function2 = function3;
                } else {
                    i0Var2.j0(1525423534);
                    nVar = nVar2;
                    i0Var = i0Var2;
                    fVar = fVar3;
                    function2 = function3;
                    androidx.compose.foundation.p.b(iVar, "", n2.s(nVar2, 24.0f), null, null, i0Var, 432, 248);
                    z = false;
                    i0Var.s(false);
                }
            } else {
                function2 = function3;
                nVar = nVar2;
                i0Var = i0Var2;
                fVar = fVar3;
                z = false;
                i0Var.j0(1520563013);
            }
            i0Var.s(z);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(new r1(1.0f, true), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA2 = g2.a(fVar, fVar2, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
            boolean z3 = z;
            i0Var2 = i0Var;
            Function2 function7 = function2;
            x.g(aVar.f29295a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
            i0Var2.s(true);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp, i0Var2, z3 ? 1 : 0), "", null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.blackGrape40), 5), i0Var2, 56, 60);
            i0Var2.s(true);
            androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z2 ? 14.0f : 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA2 = z.a(dVar, eVar, i0Var2, z3 ? 1 : 0);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarO3);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function7);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function4);
            androidx.activity.a.u(iHashCode4, i0Var2, function5, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD5, function6);
            if (z2) {
                i0Var2.j0(-711726766);
                in.swiggy.android.composer.common.g.d(in.swiggy.android.commonsui.ui.f.divider_color, 6, 4, i0Var2, null);
            } else {
                i0Var2.j0(-717830573);
            }
            i0Var2.s(z3);
            i0Var2.s(true);
            i0Var2.s(true);
            haptic2 = haptic3;
        } else {
            i0Var2.c0();
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(aVar, haptic2, i2, 20);
        }
    }

    public static final void b(m0 m0Var, androidx.compose.foundation.shape.f fVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1017332848);
        int i3 = i2 | (i0Var.g(m0Var) ? 4 : 2) | (i0Var.g(fVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new e(4);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.semantics.r.a(nVar, (Function1) objU), 1.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            u.b(qVarE, androidx.compose.foundation.shape.g.b(16.0f), 0L, 0L, com.facebook.appevents.j.a(wVar.m1(), 1.0f), 4.0f, androidx.compose.runtime.internal.g.d(653812386, new n(m0Var, fVar), i0Var), i0Var, 1769472, 12);
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            n1.a(i0Var, androidx.compose.foundation.p.d(n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape40), androidx.compose.ui.graphics.i0.b));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.l(m0Var, fVar, z, i2, 2);
        }
    }

    public static final void c(in.swiggy.android.accounts.components.data.header.d dVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(51812264);
        int i3 = (i0Var.i(dVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            float f2 = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp;
            ArrayList<in.swiggy.android.accounts.dataModel.d> arrayList = dVar.f29311a;
            float size = ((f2 - 32.0f) - ((arrayList.size() - 1) * 8.0f)) / arrayList.size();
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(n2.e(androidx.compose.ui.n.b, 1.0f), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b), 16.0f, 16.0f, 16.0f, 12.0f);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-542203921);
            for (in.swiggy.android.accounts.dataModel.d dVar2 : arrayList) {
                if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.n) {
                    i0Var.j0(-137180267);
                    t.h((in.swiggy.android.accounts.components.data.header.n) dVar2, size, null, i0Var, 0, 4);
                    i0Var.s(false);
                } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.f) {
                    i0Var.j0(-137175142);
                    d((in.swiggy.android.accounts.components.data.header.f) dVar2, size, null, i0Var, 0, 4);
                    i0Var.s(false);
                } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.r) {
                    i0Var.j0(-137170278);
                    t.l((in.swiggy.android.accounts.components.data.header.r) dVar2, size, null, i0Var, 0);
                    i0Var.s(false);
                } else {
                    if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.g) {
                        i0Var.j0(-137164318);
                        t.f((in.swiggy.android.accounts.components.data.header.g) dVar2, size, null, i0Var, 0);
                    } else {
                        i0Var.j0(38711690);
                    }
                    i0Var.s(false);
                }
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g0(dVar, i2, 24);
        }
    }

    public static final void d(in.swiggy.android.accounts.components.data.header.f fVar, float f2, Haptic haptic, androidx.compose.runtime.m mVar, int i2, int i3) {
        float f3;
        int i4;
        i0 i0Var;
        Haptic haptic2;
        float f4;
        float f5;
        float f6;
        Haptic haptic3;
        Function1 function1;
        androidx.compose.ui.n nVar;
        Function2 function2;
        float f7;
        boolean z;
        Function2 function3;
        String str = fVar.f29317a;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-875993544);
        int i5 = i2 | (i0Var2.g(fVar) ? 4 : 2);
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
            f3 = f2;
        } else {
            f3 = f2;
            i4 = i5 | (i0Var2.d(f3) ? 32 : 16);
        }
        int i7 = i4 | 384;
        if (i0Var2.Z(i7 & 1, (i7 & 147) != 146)) {
            float f8 = i6 != 0 ? 0.0f : f3;
            Haptic haptic4 = Haptic.Weak;
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            if (((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var2).getValue()).booleanValue()) {
                f5 = 0.95f;
                f6 = 1.0f;
            } else {
                f5 = 1.0f;
                f6 = 1.0f;
            }
            float f9 = f5;
            i0Var = i0Var2;
            y2 y2VarB = androidx.compose.animation.core.e.b(f9, null, "scale", null, i0Var, 3072, 22);
            int i8 = in.swiggy.android.composer.d.double_tap_to_open;
            Integer num = fVar.f29321f;
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(i8, new Object[]{str}, i0Var);
            String strZ2 = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.double_tap_to_open, new Object[]{str}, i0Var);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.transition.o.I(n2.s(in.swiggy.android.menu.header.s.l(nVar2, strZ2), f8), ((Number) y2VarB.getValue()).floatValue()), androidx.compose.foundation.shape.g.b(20.0f));
            androidx.compose.foundation.c0 c0VarA = com.facebook.appevents.j.a(in.swiggy.android.composer.common.f.f37664d, f6);
            androidx.compose.ui.q qVarG = androidx.compose.foundation.p.g(qVarA, c0VarA.f2969a, c0VarA.b, androidx.compose.foundation.shape.g.b(20.0f));
            int i9 = in.swiggy.android.composer.d.test_tag_item_manage_addresses;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            androidx.compose.ui.q qVarG2 = h2.g(qVarG, in.swiggy.android.widget.instamart.grid.di.a.z(i9, new Object[]{lowerCase}, i0Var));
            boolean zG = i0Var.g(strZ);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new i1(strZ, 8);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(qVarG2, (Function1) objU2);
            boolean zI = i0Var.i(view) | ((i7 & 14) == 4);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                haptic3 = haptic4;
                objU3 = new androidx.compose.foundation.gestures.h(20, view, haptic3, fVar);
                i0Var.t0(objU3);
            } else {
                haptic3 = haptic4;
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.i(qVarA2, lVar, null, false, null, null, (Function0) objU3, 28), 10.0f, 12.0f, 12.0f, 12.0f);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(8.0f, true, new c0(false));
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            a0 a0VarA = z.a(hVar, eVar, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function8);
            if (num != null) {
                i0Var.j0(-1269703110);
                function2 = function4;
                nVar = nVar2;
                z = false;
                f7 = f8;
                function1 = function7;
                function3 = function5;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var, 0), "", n2.s(nVar2, 24.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var = i0Var;
            } else {
                function1 = function7;
                nVar = nVar2;
                function2 = function4;
                f7 = f8;
                z = false;
                function3 = function5;
                i0Var.j0(-1274261536);
            }
            i0Var.s(z);
            a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var, z ? 1 : 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{" "}, false, 2, 2, null);
            i0Var.j0(798578371);
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                i0 i0Var3 = i0Var;
                x.g((String) it.next(), TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(nVar, 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var3, 1600944, 0, 8096);
                z = z ? 1 : 0;
                i0Var = i0Var3;
                nVar = nVar;
                it = it;
                haptic3 = haptic3;
            }
            a1.x(i0Var, z, true, true);
            f4 = f7;
            haptic2 = haptic3;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            haptic2 = haptic;
            f4 = f3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new l(fVar, f4, haptic2, i2, i3, 0);
        }
    }

    public static final void e(in.swiggy.android.accounts.components.data.header.i iVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.accounts.components.data.header.i iVar2 = iVar;
        iVar2.getClass();
        haptic.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(328334860);
        int i3 = i2 | (i0Var.g(iVar2) ? 4 : 2) | (i0Var.e(haptic.ordinal()) ? 32 : 16);
        int i4 = 23;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(nVar, jN, u0Var);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean zI = ((i3 & 112) == 32) | i0Var.i(view);
            int i5 = i3 & 14;
            boolean z = zI | (i5 == 4);
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.gestures.h(i4, view, haptic, iVar2);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarD, lVar, null, false, null, null, (Function0) objU2, 28);
            boolean z2 = i5 == 4;
            Object objU3 = i0Var.U();
            if (z2 || objU3 == w0Var) {
                objU3 = new coil3.disk.a(iVar2, 13);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU3);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.composer.utils.a.b(13.0f), 1, nVar);
            int i6 = in.swiggy.android.composer.d.test_tag_item_my_account_account_option;
            String lowerCase = iVar2.b.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            androidx.compose.ui.q qVarG = h2.g(qVarM, in.swiggy.android.widget.instamart.grid.di.a.z(i6, new Object[]{lowerCase}, i0Var));
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(iVar2.f29337a, i0Var, 0), "", n2.g(n2.s(nVar, 16.0f), 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(new r1(1.0f, true), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            iVar2 = iVar;
            x.g(iVar2.b, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var = i0Var;
            i0Var.s(true);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp, i0Var, 0), "", null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape40), 5), i0Var, 56, 60);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(iVar2, haptic, i2, 23);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    public static final void f(in.swiggy.android.accounts.components.data.header.j jVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.accounts.components.data.header.j jVar2;
        Haptic haptic2;
        i0 i0Var;
        androidx.compose.ui.n nVar;
        boolean z;
        boolean z2;
        ?? r0;
        i0 i0Var2;
        int i3;
        int i4;
        String str;
        androidx.compose.ui.n nVar2;
        i0 i0Var3;
        androidx.compose.ui.n nVar3;
        i0 i0Var4 = (i0) mVar;
        i0Var4.l0(777635948);
        int i5 = i2 | (i0Var4.i(jVar) ? 4 : 2) | 48;
        int i6 = 22;
        if (i0Var4.Z(i5 & 1, (i5 & 19) != 18)) {
            Haptic haptic3 = Haptic.Weak;
            Object obj = (View) i0Var4.k(AndroidCompositionLocals_androidKt.f7936f);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var4, in.swiggy.android.commonsui.ui.f.white);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.foundation.p.d(nVar4, jN, u0Var), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var4, in.swiggy.android.composer.d.test_tag_item_super_expired)), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), androidx.compose.foundation.shape.g.b(20.0f)), 1.0f, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var4, in.swiggy.android.commonsui.ui.f.divider_color), androidx.compose.foundation.shape.g.b(20.0f));
            Object objU = i0Var4.U();
            Object obj2 = androidx.compose.runtime.l.f6605a;
            if (objU == obj2) {
                objU = androidx.camera.camera2.internal.l.e(i0Var4);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean zI = i0Var4.i(obj) | i0Var4.i(jVar);
            Object objU2 = i0Var4.U();
            if (zI || objU2 == obj2) {
                objU2 = new androidx.compose.foundation.gestures.h(i6, obj, haptic3, jVar);
                i0Var4.t0(objU2);
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.i(qVarF, lVar, null, false, null, null, (Function0) objU2, 28), 16.0f, in.swiggy.android.composer.utils.a.b(12.0f), 16.0f, in.swiggy.android.composer.utils.a.b(16.0f));
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var4, 0);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD, function5);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var4, 48);
            int iHashCode2 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, nVar4);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var4, function4, i0Var4, function1);
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var4, qVarD2, function5, 1.0f, true);
            a0 a0VarA2 = z.a(dVar, eVar, i0Var4, 0);
            int iHashCode3 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, r1VarH);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var4, function4, i0Var4, function1);
            androidx.compose.runtime.j.r(i0Var4, qVarD3, function5);
            i2 i2VarA2 = g2.a(fVar2, fVar, i0Var4, 48);
            int iHashCode4 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var4.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var4, nVar4);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var4, function4, i0Var4, function1);
            androidx.compose.runtime.j.r(i0Var4, qVarD4, function5);
            int i7 = jVar.f29345f;
            boolean z3 = jVar.f29346g;
            y2 y2Var = jVar.f29347h;
            String str2 = jVar.b;
            String str3 = jVar.f29341a;
            in.swiggy.android.accounts.components.data.header.u uVar = jVar.f29343d;
            String str4 = uVar.f29400a;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i7, i0Var4, 0), null, androidx.compose.foundation.layout.k.o(n2.g(nVar4, 14.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 440, 120);
            if (StringsKt.T(str4)) {
                i0 i0Var5 = i0Var4;
                nVar = nVar4;
                z = z3;
                z2 = true;
                r0 = 0;
                i0Var5.j0(-1113563158);
                i0Var5.s(false);
                i0Var2 = i0Var5;
            } else {
                i0Var4.j0(-1107947291);
                androidx.compose.ui.q qVarG = n2.g(n2.u(40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.n(nVar4, 4.0f, 2.0f, 8.0f, 1.0f)), 16.0f);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode5 = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var4.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var4, qVarG);
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function0);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var4, kVarM5, function3);
                androidx.activity.a.u(iHashCode5, i0Var4, function4, i0Var4, function1);
                androidx.compose.runtime.j.r(i0Var4, qVarD5, function5);
                androidx.compose.ui.q qVarN2 = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(nVar4, u.i0(uVar.f29401c, i0Var4), androidx.compose.foundation.shape.g.b(16.0f)), 6.0f, 2.0f, 6.0f, 2.0f);
                a0 a0VarA3 = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var4, 54);
                int iHashCode6 = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var4.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var4, qVarN2);
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function0);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, a0VarA3, function2);
                androidx.compose.runtime.j.r(i0Var4, kVarM6, function3);
                androidx.activity.a.u(iHashCode6, i0Var4, function4, i0Var4, function1);
                androidx.compose.runtime.j.r(i0Var4, qVarD6, function5);
                androidx.compose.ui.q qVarL = in.swiggy.android.menu.header.s.l(nVar4, in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.membership_status, new Object[]{str4}, i0Var4));
                String upperCase = str4.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                i0 i0Var6 = i0Var4;
                nVar = nVar4;
                z = z3;
                r0 = 0;
                z2 = true;
                x.g(upperCase, TextStyleV2.CAPTION_NEUTRAL_BOLD, uVar.b, qVarL, 0, null, 0, false, null, false, null, null, null, i0Var6, 48, 0, 8176);
                a1.x(i0Var6, true, true, false);
                i0Var2 = i0Var6;
            }
            i0Var2.s(z2);
            if (StringsKt.T(str3)) {
                i3 = 1703080902;
                i4 = 16;
                str = str3;
                nVar2 = nVar;
                i0Var2.j0(1703080902);
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(1710758517);
                androidx.compose.ui.n nVar5 = nVar;
                nVar2 = nVar5;
                i0 i0Var7 = i0Var2;
                i4 = 16;
                i3 = 1703080902;
                str = str3;
                in.swiggy.android.commons.utils.c.p(jVar.f29341a, in.swiggy.android.menu.header.s.l(androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(10.0f), 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), str3), com.google.android.gms.dynamite.f.b0(i0Var2).j(), in.swiggy.android.widgetlist.menufooter.di.a.S(i0Var2, 16), null, 0L, null, 0L, 0, false, 0, 0, null, com.google.android.gms.dynamite.f.r0(i0Var2).q, false, i0Var7, 0, 0, 196592);
                i0Var3 = i0Var7;
            }
            i0Var3.s(r0);
            if (StringsKt.T(str2)) {
                nVar3 = nVar2;
                i0Var3.j0(i3);
            } else {
                i0Var3.j0(1711431930);
                androidx.compose.ui.n nVar6 = nVar2;
                nVar3 = nVar6;
                x.g(jVar.b, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, in.swiggy.android.menu.header.s.l(androidx.compose.foundation.layout.k.o(nVar6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(StringsKt.T(str) ? 10.0f : 6.0f), 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), str2), 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
            }
            i0Var3.s(r0);
            i0Var3.s(true);
            Object value = y2Var.getValue();
            Boolean bool = Boolean.TRUE;
            y2 y2VarB = androidx.compose.animation.core.e.b(Intrinsics.e(value, bool) ? 180.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.animation.core.c.i(200, r0, androidx.compose.animation.core.a0.f2464d, 2), null, null, i0Var3, 0, 28);
            String strR = IconTextView.r(z ? i4 : 10);
            b1 b1Var = (b1) in.swiggy.android.widget.list.label.di.a.B().f1368f;
            long jS = in.swiggy.android.widgetlist.menufooter.di.a.S(i0Var3, 13);
            long jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.commonsui.ui.f.blackGrape40);
            Object objU3 = i0Var3.U();
            if (objU3 == obj2) {
                objU3 = new e(1);
                i0Var3.t0(objU3);
            }
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.draw.h.d(androidx.compose.ui.semantics.r.b(nVar3, r0, (Function1) objU3), z ? ((Number) y2VarB.getValue()).floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            i0 i0Var8 = i0Var3;
            jVar2 = jVar;
            in.swiggy.android.commons.utils.c.p(strR, qVarD7, jN2, jS, null, 0L, null, 0L, 0, false, 0, 0, null, b1Var, false, i0Var8, 0, 0, 196592);
            i0 i0Var9 = i0Var8;
            i0Var9.s(true);
            haptic2 = haptic3;
            androidx.compose.animation.o.f(Intrinsics.e(y2Var.getValue(), bool), null, androidx.compose.animation.c0.d(null, 15), androidx.compose.animation.c0.n(null, 15), null, androidx.compose.runtime.internal.g.d(-1305904162, new androidx.compose.foundation.contextmenu.i(6, jVar2, haptic2), i0Var9), i0Var9, 1600518, 18);
            i0Var9.s(true);
            i0Var = i0Var9;
        } else {
            jVar2 = jVar;
            i0Var4.c0();
            haptic2 = haptic;
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(jVar2, haptic2, i2, 22);
        }
    }

    public static final void g(in.swiggy.android.accounts.components.data.header.m mVar, Haptic haptic, androidx.compose.runtime.m mVar2, int i2) {
        in.swiggy.android.accounts.components.data.header.m mVar3;
        i0 i0Var;
        Haptic haptic2;
        i0 i0Var2 = (i0) mVar2;
        i0Var2.l0(-1285109314);
        int i3 = i2 | (i0Var2.i(mVar) ? 4 : 2) | 48;
        int i4 = 25;
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            Haptic haptic3 = Haptic.Weak;
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            long j2 = androidx.compose.ui.graphics.a0.f7009e;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(16.0f, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarE, j2, u0Var), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), i0Var2, 468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            w wVar = (w) i0Var2.k(z2Var);
            i0Var2.s(false);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarI, 1.0f, wVar.w0(), androidx.compose.foundation.shape.g.b(16.0f));
            i0Var2.j0(468356887);
            w wVar2 = (w) i0Var2.k(z2Var);
            i0Var2.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarF, androidx.compose.ui.graphics.a0.c(0.7f, wVar2.w0(), 14), u0Var);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean zI = i0Var2.i(view) | i0Var2.i(mVar);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.gestures.h(i4, view, haptic3, mVar);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarD, lVar, null, false, null, null, (Function0) objU2, 28);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarI2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_one_blck_account, i0Var2, 0), "", androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            y2 y2Var = mVar.f29360g;
            Boolean bool = (Boolean) y2Var.getValue();
            Boolean bool2 = Boolean.TRUE;
            androidx.compose.ui.q qVarThen = qVarE2.then(Intrinsics.e(bool, bool2) ? androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13) : androidx.compose.foundation.layout.k.k(nVar, 16.0f));
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarThen);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.q qVarE3 = n2.e(nVar, 1.0f);
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var2, 48);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarE3);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD4, function5);
            androidx.compose.ui.q qVarA = j2.a(nVar, 1.0f);
            i2 i2VarA2 = g2.a(fVar2, androidx.compose.ui.b.f6887j, i0Var2, 0);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarA);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD5, function5);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(mVar.f29357d, i0Var2, 0), null, androidx.compose.foundation.layout.k.o(n2.y(nVar, null, 3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11).then(new v2(fVar)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 56, 120);
            h(new v2(fVar), mVar.f29356c, i0Var2, 0);
            i0Var2.s(true);
            y2 y2VarB = androidx.compose.animation.core.e.b(Intrinsics.e(y2Var.getValue(), bool2) ? 180.0f : 0.0f, androidx.compose.animation.core.c.i(200, 0, androidx.compose.animation.core.a0.f2464d, 2), "AnchorAnimation", null, i0Var2, 3072, 20);
            String strR = IconTextView.r(16);
            b1 b1Var = (b1) in.swiggy.android.widget.list.label.di.a.B().f1368f;
            long jS = in.swiggy.android.widgetlist.menufooter.di.a.S(i0Var2, 13);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.blackGrape40);
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = new e(2);
                i0Var2.t0(objU3);
            }
            in.swiggy.android.commons.utils.c.p(strR, androidx.compose.ui.draw.h.d(androidx.compose.ui.semantics.r.b(nVar, false, (Function1) objU3), ((Number) y2VarB.getValue()).floatValue()), jN, jS, null, 0L, null, 0L, 0, false, 0, 0, null, b1Var, false, i0Var2, 0, 0, 196592);
            x0.u(i0Var2, true, nVar, 8.0f, i0Var2);
            mVar3 = mVar;
            x.g(mVar.f29355a, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.COLOR_SECONDARY_ONE_BLCK, in.swiggy.android.menu.header.s.l(nVar, mVar.f29355a), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
            x.g(mVar3.b, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, in.swiggy.android.menu.header.s.l(nVar, mVar3.b), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
            haptic2 = haptic3;
            androidx.compose.animation.o.f(Intrinsics.e((Boolean) y2Var.getValue(), bool2), null, androidx.compose.animation.c0.d(null, 15), androidx.compose.animation.c0.n(null, 15), null, androidx.compose.runtime.internal.g.d(964329066, new androidx.compose.foundation.contextmenu.i(7, mVar3, haptic2), i0Var2), i0Var2, 1600518, 18);
            i0Var = i0Var2;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            mVar3 = mVar;
            i0Var = i0Var2;
            i0Var.c0();
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(mVar3, haptic2, i2, 25);
        }
    }

    public static final void h(androidx.compose.ui.q qVar, in.swiggy.android.accounts.components.data.header.u uVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-226024153);
        int i3 = (i0Var2.g(qVar) ? 4 : 2) | i2 | (i0Var2.g(uVar) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarG = n2.g(n2.u(40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(qVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10)), 16.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            long jI0 = u.i0(uVar.f29401c, i0Var2);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(40.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(nVar, jI0, fVarB), 6.0f, 1.0f, 6.0f, 3.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarN);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            x.g(uVar.f29400a, TextStyleV2.CAPTION_NEUTRAL_BOLD, uVar.b, in.swiggy.android.menu.header.s.l(nVar, in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.composer.d.membership_status, new Object[]{uVar.f29400a}, i0Var2)), 0, null, 0, false, null, false, null, null, null, i0Var2, 48, 0, 8176);
            i0Var = i0Var2;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(qVar, uVar, i2, 27);
        }
    }

    public static final void i(in.swiggy.android.accounts.components.data.header.k kVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        kVar.getClass();
        haptic.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1042417338);
        int i3 = (i0Var.g(kVar) ? 4 : 2) | i2 | (i0Var.e(haptic.ordinal()) ? 32 : 16);
        int i4 = 26;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean zI = ((i3 & 112) == 32) | i0Var.i(view);
            int i5 = i3 & 14;
            boolean z = zI | (i5 == 4);
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.gestures.h(i4, view, haptic, kVar);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(nVar, lVar, null, false, null, null, (Function0) objU2, 28);
            boolean z2 = i5 == 4;
            Object objU3 = i0Var.U();
            if (z2 || objU3 == w0Var) {
                objU3 = new coil3.disk.a(kVar, 15);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(n2.e(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU3), 1.0f), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.ui.graphics.i0.b);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 5);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(kVar.f29350a, i0Var, 0), "", n2.g(n2.s(nVar, 16.0f), 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            x.g(kVar.b, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(kVar, haptic, i2, 26);
        }
    }

    public static final void j(in.swiggy.android.accounts.components.data.header.p pVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.accounts.components.data.header.p pVar2 = pVar;
        pVar2.getClass();
        haptic.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1514401305);
        int i3 = i2 | (i0Var.g(pVar2) ? 4 : 2) | (i0Var.e(haptic.ordinal()) ? 32 : 16);
        int i4 = 29;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean zI = ((i3 & 112) == 32) | i0Var.i(view);
            int i5 = i3 & 14;
            boolean z = zI | (i5 == 4);
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.gestures.h(i4, view, haptic, pVar2);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(nVar, lVar, null, false, null, null, (Function0) objU2, 28);
            boolean z2 = i5 == 4;
            Object objU3 = i0Var.U();
            if (z2 || objU3 == w0Var) {
                objU3 = new coil3.disk.a(pVar2, 16);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU3), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white), androidx.compose.ui.graphics.i0.b);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.composer.utils.a.b(13.0f), 1, nVar);
            int i6 = in.swiggy.android.composer.d.test_tag_item_my_account_account_option;
            String lowerCase = pVar2.b.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            androidx.compose.ui.q qVarG = h2.g(qVarM, in.swiggy.android.widget.instamart.grid.di.a.z(i6, new Object[]{lowerCase}, i0Var));
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(pVar2.f29368a, i0Var, 0), "", n2.g(n2.s(nVar, 16.0f), 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(new r1(1.0f, true), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            pVar2 = pVar;
            x.g(pVar2.b, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var = i0Var;
            i0Var.s(true);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp, i0Var, 0), "", null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape40), 5), i0Var, 56, 60);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(pVar2, haptic, i2, 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    public static final void k(in.swiggy.android.accounts.components.data.header.q qVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.accounts.components.data.header.q qVar2;
        Haptic haptic2;
        i0 i0Var;
        float f2;
        androidx.compose.ui.n nVar;
        float f3;
        ?? r1;
        boolean z;
        i0 i0Var2;
        androidx.compose.ui.n nVar2;
        String str;
        float f4;
        i0 i0Var3;
        androidx.compose.ui.n nVar3;
        i0 i0Var4;
        boolean z2 = qVar.f29378h;
        y2 y2Var = qVar.f29379i;
        String str2 = qVar.b;
        String str3 = qVar.f29372a;
        boolean z3 = qVar.f29377g;
        in.swiggy.android.accounts.components.data.header.u uVar = qVar.f29374d;
        i0 i0Var5 = (i0) mVar;
        i0Var5.l0(-363634113);
        int i3 = i2 | (i0Var5.i(qVar) ? 4 : 2) | 48;
        if (i0Var5.Z(i3 & 1, (i3 & 19) != 18)) {
            Haptic haptic3 = Haptic.Weak;
            Object obj = (View) i0Var5.k(AndroidCompositionLocals_androidKt.f7936f);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var5, z3 ? in.swiggy.android.commonsui.ui.f.white : in.swiggy.android.commonsui.ui.f.super_v3_bg_color);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.foundation.p.d(nVar4, jN, u0Var), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var5, in.swiggy.android.composer.d.test_tag_item_super_details)), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), androidx.compose.foundation.shape.g.b(20.0f)), 1.0f, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var5, in.swiggy.android.commonsui.ui.f.divider_color), androidx.compose.foundation.shape.g.b(20.0f));
            Object objU = i0Var5.U();
            Object obj2 = androidx.compose.runtime.l.f6605a;
            if (objU == obj2) {
                objU = androidx.camera.camera2.internal.l.e(i0Var5);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean zI = i0Var5.i(obj) | i0Var5.i(qVar);
            Object objU2 = i0Var5.U();
            if (zI || objU2 == obj2) {
                objU2 = new androidx.compose.foundation.gestures.h(28, obj, haptic3, qVar);
                i0Var5.t0(objU2);
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.i(qVarF, lVar, null, false, null, null, (Function0) objU2, 28), 11.0f, 2.0f, 14.0f, z3 ? 12.0f : in.swiggy.android.composer.utils.a.b(16.0f));
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var5, 0);
            int iHashCode = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM = i0Var5.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var5, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var5, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var5, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var5, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var5, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var5, qVarD, function5);
            long jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var5, in.swiggy.android.commonsui.ui.f.white40);
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.composer.utils.a.b(12.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f);
            boolean zF = i0Var5.f(jN2);
            Object objU3 = i0Var5.U();
            if (zF || objU3 == obj2) {
                objU3 = new androidx.compose.foundation.text.c(jN2, 4);
                i0Var5.t0(objU3);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.h.a(qVarE, (Function1) objU3);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var5, 0);
            int iHashCode2 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var5, qVarA);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var5, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var5, function4, i0Var5, function1);
            androidx.compose.runtime.j.r(i0Var5, qVarD2, function5);
            i0Var5.s(true);
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
            i2 i2VarA2 = g2.a(fVar2, fVar3, i0Var5, 48);
            int iHashCode3 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var5.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var5, nVar4);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var5, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var5, function4, i0Var5, function1);
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var5, qVarD3, function5, 1.0f, true);
            a0 a0VarA2 = z.a(dVar, eVar, i0Var5, 0);
            int iHashCode4 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var5.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var5, r1VarH);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var5, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var5, function4, i0Var5, function1);
            androidx.compose.runtime.j.r(i0Var5, qVarD4, function5);
            androidx.compose.ui.q qVarE2 = n2.e(nVar4, 1.0f);
            i2 i2VarA3 = g2.a(fVar2, fVar3, i0Var5, 48);
            int iHashCode5 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var5.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var5, qVarE2);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, i2VarA3, function2);
            androidx.compose.runtime.j.r(i0Var5, kVarM5, function3);
            androidx.activity.a.u(iHashCode5, i0Var5, function4, i0Var5, function1);
            androidx.compose.runtime.j.r(i0Var5, qVarD5, function5);
            i0 i0Var6 = i0Var5;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(qVar.f29376f, i0Var5, 0), null, androidx.compose.foundation.layout.k.o(n2.g(nVar4, Intrinsics.e(qVar.f29373c, "LITE") ? 15.0f : 14.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var6, 56, 120);
            if (StringsKt.T(uVar.f29400a)) {
                f2 = 0.0f;
                nVar = nVar4;
                f3 = 6.0f;
                r1 = 0;
                z = true;
                i0Var6.j0(-745303144);
                i0Var6.s(false);
                i0Var2 = i0Var6;
            } else {
                i0Var6.j0(-738918446);
                androidx.compose.ui.q qVarG = n2.g(n2.u(40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(nVar4, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10)), 16.0f);
                r1 = 0;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode6 = Long.hashCode(i0Var6.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var6.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var6, qVarG);
                i0Var6.n0();
                if (i0Var6.S) {
                    i0Var6.l(function0);
                } else {
                    i0Var6.w0();
                }
                androidx.compose.runtime.j.r(i0Var6, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var6, kVarM6, function3);
                androidx.activity.a.u(iHashCode6, i0Var6, function4, i0Var6, function1);
                androidx.compose.runtime.j.r(i0Var6, qVarD6, function5);
                androidx.compose.ui.q qVarN2 = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(nVar4, u.i0(uVar.f29401c, i0Var6), androidx.compose.foundation.shape.g.b(40.0f)), 6.0f, 2.0f, 6.0f, 2.0f);
                i2 i2VarA4 = g2.a(fVar2, fVar3, i0Var6, 48);
                int iHashCode7 = Long.hashCode(i0Var6.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var6.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var6, qVarN2);
                i0Var6.n0();
                if (i0Var6.S) {
                    i0Var6.l(function0);
                } else {
                    i0Var6.w0();
                }
                androidx.compose.runtime.j.r(i0Var6, i2VarA4, function2);
                androidx.compose.runtime.j.r(i0Var6, kVarM7, function3);
                androidx.activity.a.u(iHashCode7, i0Var6, function4, i0Var6, function1);
                androidx.compose.runtime.j.r(i0Var6, qVarD7, function5);
                androidx.compose.ui.q qVarL = in.swiggy.android.menu.header.s.l(nVar4, uVar.f29400a);
                String upperCase = uVar.f29400a.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                TextColor textColor = uVar.b;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                nVar = nVar4;
                f3 = 6.0f;
                x.g(upperCase, textStyleV2, textColor, qVarL, 0, null, 0, false, null, false, null, null, null, i0Var6, 48, 0, 8176);
                i0 i0Var7 = i0Var6;
                z = true;
                a1.x(i0Var7, true, true, false);
                i0Var2 = i0Var7;
            }
            i0Var2.s(z);
            if (StringsKt.T(str3)) {
                nVar2 = nVar;
                str = str3;
                qVar2 = qVar;
                f4 = 20.0f;
                i0Var2.j0(1262764540);
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(1270716908);
                androidx.compose.ui.n nVar5 = nVar;
                f4 = 20.0f;
                str = str3;
                nVar2 = nVar5;
                qVar2 = qVar;
                i0 i0Var8 = i0Var2;
                in.swiggy.android.commons.utils.c.p(qVar2.f29372a, in.swiggy.android.menu.header.s.l(androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), str), com.google.android.gms.dynamite.f.b0(i0Var2).j(), in.swiggy.android.widgetlist.menufooter.di.a.S(i0Var2, 16), null, 0L, null, 0L, 0, false, 0, 0, null, com.google.android.gms.dynamite.f.r0(i0Var2).q, false, i0Var8, 0, 0, 196592);
                i0Var3 = i0Var8;
            }
            i0Var3.s(r1);
            if (StringsKt.T(str2)) {
                nVar3 = nVar2;
                i0Var3.j0(1262764540);
                i0Var4 = i0Var3;
            } else {
                i0Var3.j0(1271390228);
                float f5 = StringsKt.T(str) ? 10.0f : f3;
                androidx.compose.ui.n nVar6 = nVar2;
                nVar3 = nVar6;
                i0 i0Var9 = i0Var3;
                x.g(qVar2.b, TextStyleV2.BODY3_NEUTRAL_REGULAR, z3 ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE, in.swiggy.android.menu.header.s.l(androidx.compose.foundation.layout.k.o(nVar6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(f5), f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1), str2), 0, null, 0, false, null, false, null, null, null, i0Var9, 48, 0, 8176);
                i0Var4 = i0Var9;
            }
            i0Var4.s(r1);
            i0Var4.s(z);
            Object value = y2Var.getValue();
            Boolean bool = Boolean.TRUE;
            y2 y2VarB = androidx.compose.animation.core.e.b(Intrinsics.e(value, bool) ? 180.0f : f2, androidx.compose.animation.core.c.i(200, r1, androidx.compose.animation.core.a0.f2464d, 2), "DropdownAnimation", null, i0Var4, 3072, 20);
            String strR = IconTextView.r(z2 ? 16 : 10);
            b1 b1Var = (b1) in.swiggy.android.widget.list.label.di.a.B().f1368f;
            long jS = in.swiggy.android.widgetlist.menufooter.di.a.S(i0Var4, 13);
            long jN3 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var4, z3 ? in.swiggy.android.commonsui.ui.f.blackGrape40 : in.swiggy.android.commonsui.ui.f.white40);
            Object objU4 = i0Var4.U();
            if (objU4 == obj2) {
                objU4 = new e(3);
                i0Var4.t0(objU4);
            }
            i0 i0Var10 = i0Var4;
            in.swiggy.android.commons.utils.c.p(strR, androidx.compose.ui.draw.h.d(androidx.compose.ui.semantics.r.b(nVar3, r1, (Function1) objU4), z2 ? ((Number) y2VarB.getValue()).floatValue() : f2), jN3, jS, null, 0L, null, 0L, 0, false, 0, 0, null, b1Var, false, i0Var10, 0, 0, 196592);
            i0Var10.s(z);
            haptic2 = haptic3;
            androidx.compose.animation.o.f(Intrinsics.e(y2Var.getValue(), bool), null, androidx.compose.animation.c0.d(null, 15), androidx.compose.animation.c0.n(null, 15), null, androidx.compose.runtime.internal.g.d(1804641933, new androidx.compose.foundation.contextmenu.i(8, qVar2, haptic2), i0Var10), i0Var10, 1600518, 18);
            i0 i0Var11 = i0Var10;
            i0Var11.s(z);
            i0Var = i0Var11;
        } else {
            qVar2 = qVar;
            i0 i0Var12 = i0Var5;
            i0Var12.c0();
            haptic2 = haptic;
            i0Var = i0Var12;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(qVar2, haptic2, i2, 28);
        }
    }

    public static final void l(int i2, androidx.compose.runtime.m mVar, boolean z) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(569853806);
        int i3 = (i0Var.h(z) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1532824285, new in.swiggy.address.ui.editaddressV2.d(z), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.d(z, i2, 3);
        }
    }

    public static final void m(v vVar, Haptic haptic, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Haptic haptic2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1296726411);
        int i4 = i2 | (i0Var.g(vVar) ? 4 : 2) | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            Haptic haptic3 = Haptic.Weak;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = h2.g(androidx.compose.foundation.p.d(nVar, jN, u0Var), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.test_tag_item_swiggy_one_third_party_coupon));
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            androidx.compose.material.z2 z2VarA = androidx.compose.material.y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.fifteen_percent_black), false);
            boolean zI = ((i4 & 14) == 4) | i0Var.i(view);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new m(1, view, haptic3, vVar);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.i(qVarG, lVar, z2VarA, false, null, null, (Function0) objU2, 28), 16.0f, in.swiggy.android.composer.utils.a.b(24.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function5, 1.0f, true);
            a0 a0VarA2 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            i3 = 1;
            x.g(vVar.f29402a, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            x.g(vVar.b, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(4.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var.s(true);
            in.swiggy.android.commons.utils.c.p(IconTextView.r(10), null, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.blackGrape40), in.swiggy.android.widgetlist.menufooter.di.a.S(i0Var, 13), null, 0L, null, 0L, 0, false, 0, 0, null, (b1) in.swiggy.android.widget.list.label.di.a.B().f1368f, false, i0Var, 0, 0, 196594);
            i0Var = i0Var;
            i0Var.s(true);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.composer.utils.a.b(24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA3 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA3, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            if (vVar.f29403c) {
                i0Var.j0(-505031679);
            } else {
                i0Var.j0(-501115263);
                in.swiggy.android.composer.common.g.d(in.swiggy.android.commonsui.ui.f.blackGrape40, 6, 4, i0Var, null);
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(true);
            haptic2 = haptic3;
        } else {
            i3 = 1;
            i0Var.c0();
            haptic2 = haptic;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(vVar, haptic2, i2, i3);
        }
    }

    public static final void n(in.swiggy.android.accounts.components.data.header.x xVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1561167978);
        int i3 = (i0Var.i(xVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(n2.e(androidx.compose.foundation.p.d(androidx.compose.ui.n.b, androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b), 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2), androidx.compose.foundation.shape.g.b(20.0f)), 1.0f, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.divider_color), androidx.compose.foundation.shape.g.b(20.0f));
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarF);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1540655563);
            for (in.swiggy.android.accounts.dataModel.d dVar : xVar.f29409a) {
                if (dVar instanceof in.swiggy.android.accounts.components.data.header.a) {
                    i0Var.j0(-1135631631);
                    a((in.swiggy.android.accounts.components.data.header.a) dVar, null, i0Var, 0);
                    i0Var.s(false);
                } else if (dVar instanceof in.swiggy.android.accounts.components.data.header.s) {
                    i0Var.j0(-1135628892);
                    l(0, i0Var, ((in.swiggy.android.accounts.components.data.header.s) dVar).f29387a);
                    i0Var.s(false);
                } else {
                    if (dVar instanceof in.swiggy.android.accounts.components.data.header.t) {
                        i0Var.j0(-1135625960);
                        t.m((in.swiggy.android.accounts.components.data.header.t) dVar, null, i0Var, 0);
                    } else {
                        i0Var.j0(-846796214);
                    }
                    i0Var.s(false);
                }
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g0(xVar, i2, 26);
        }
    }
}
