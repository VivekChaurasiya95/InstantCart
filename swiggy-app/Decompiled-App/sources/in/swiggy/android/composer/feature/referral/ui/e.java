package in.swiggy.android.composer.feature.referral.ui;

import android.content.Context;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.v2;
import androidx.compose.material.b3;
import androidx.compose.material.q1;
import androidx.compose.material.y2;
import androidx.compose.material.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import com.google.accompanist.flowlayout.MainAxisAlignment;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.composer.feature.referral.data.STATE;
import in.swiggy.android.composer.feature.referral.data.a1;
import in.swiggy.android.composer.feature.referral.data.e1;
import in.swiggy.android.composer.feature.referral.data.y0;
import in.swiggy.android.composer.feature.referral.data.z0;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.filterchip.inline.UIType;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    public static final void A(androidx.compose.ui.q qVar, in.swiggy.android.composer.feature.referral.data.e0 e0Var, Function2 function2, Function1 function1, h1 h1Var, String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function2 function3;
        Function1 function4;
        h1 h1Var2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1759227940);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(e0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function3 = function2;
            i3 |= i0Var.i(function3) ? 256 : 128;
        } else {
            function3 = function2;
        }
        if ((i2 & 3072) == 0) {
            function4 = function1;
            i3 |= i0Var.i(function4) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function4 = function1;
        }
        if ((i2 & 24576) == 0) {
            h1Var2 = h1Var;
            i3 |= i0Var.g(h1Var2) ? 16384 : 8192;
        } else {
            h1Var2 = h1Var;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.g(str) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            String str2 = e0Var.f38195d;
            STATE state = STATE.PENDING;
            TextColor textColor = str2.equals(state.getState()) ? TextColor.TEXT_COLOR_DISABLED : TextColor.COLOR_PRIMARY;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            z2 z2VarA = y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6, 0L, true);
            if (e0Var.f38195d.equals(state.getState())) {
                z2VarA = null;
            }
            z2 z2Var = z2VarA;
            String str3 = e0Var.f38194c;
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(qVar, "referral_show_cta_text");
            boolean zI = i0Var.i(e0Var) | ((i3 & 896) == 256) | ((57344 & i3) == 16384) | ((458752 & i3) == 131072) | ((i3 & 7168) == 2048);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                in.swiggy.android.compose.search.result.filters.v vVar = new in.swiggy.android.compose.search.result.filters.v(e0Var, function3, h1Var2, str, function4);
                i0Var.t0(vVar);
                objU2 = vVar;
            }
            com.facebook.internal.x.f(str3, TextStyle.BODY2_BOLD, textColor, in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.p.i(qVarD, lVar, z2Var, false, null, null, (Function0) objU2, 28), "referral_cta_text"), 0, null, 0, false, null, false, i0Var, 48, 1008);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(qVar, e0Var, function2, function1, h1Var, str, i2);
        }
    }

    public static final void B(androidx.compose.foundation.lazy.d0 d0Var, h1 h1Var, Function1 function1, String str, Function1 function2, boolean z, Function2 function3, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-386427142);
        int i3 = i2 | (i0Var.g(d0Var) ? 4 : 2) | (i0Var.i(function1) ? 256 : 128) | (i0Var.g(str) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.h(z) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function3) ? 1048576 : 524288) | (i0Var.i(function0) ? 8388608 : 4194304);
        if (i0Var.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "contact_tab_view");
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            I(androidx.compose.foundation.layout.k.o(qVarD, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), androidx.compose.foundation.shape.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), androidx.compose.runtime.internal.g.d(1195530861, new defpackage.v(z, h1Var, function0, d0Var, function3, str, function1), i0Var), i0Var, 384);
            Unit unit = Unit.f87273a;
            boolean z2 = (i3 & 57344) == 16384;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new ReferralSearchScreenViewKt$ShowContactTab$2$1(function2, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.atlas.d(d0Var, h1Var, function1, str, function2, z, function3, function0, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x01ba  */
    public static final void C(e1 e1Var, Function2 function2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function2 function3;
        boolean zI;
        Object objU;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1614227640);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(e1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function3 = function2;
            i3 |= i0Var.i(function3) ? 32 : 16;
        } else {
            function3 = function2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = androidx.compose.animation.o.j(in.swiggy.android.composer.utils.a.d(nVar, "contact_tab_view"), null, 3);
            int i4 = 1043118094;
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarJ, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            Object objU2 = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            List list = e1Var.f38209l;
            int size = list != null ? list.size() : 0;
            i0Var.j0(325015137);
            List list2 = e1Var.f38209l;
            if (list2 == null) {
                i0Var.j0(597036273);
            } else {
                i0Var.j0(597036274);
                Iterator it = list2.iterator();
                int i5 = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        androidx.compose.ui.q qVarD2 = in.swiggy.android.composer.utils.a.d(nVar, "contact_detail_view");
                        i0Var.j0(i4);
                        in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                        i0Var.s(false);
                        d0Var2.getClass();
                        androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.o(qVarD2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 1.0f);
                        int i7 = size;
                        int i8 = i5;
                        b(qVarE, (in.swiggy.android.composer.feature.referral.data.b) next, function3, e1Var.f38203f, i0Var, (i3 << 3) & 896);
                        if (e1Var.a(i8, i7, ((Boolean) h1Var.getValue()).booleanValue())) {
                            i0Var.j0(1949881879);
                            y(function0, e1Var.f38204g, e1Var.r, i0Var, (i3 >> 6) & 14);
                            i0Var.s(false);
                            i0Var.s(false);
                            break;
                        }
                        i0Var.j0(1945810742);
                        i0Var.s(false);
                        size = i7;
                        i5 = i6;
                        i4 = 1043118094;
                        function3 = function2;
                    }
                }
                i0Var.s(false);
                i0Var.s(true);
                Unit unit = Unit.f87273a;
                zI = i0Var.i(e1Var);
                objU = i0Var.U();
                if (zI || objU == w0Var) {
                    objU = new ContactTabViewKt$ShowContactTabView$2$1(e1Var, null);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
            }
            i0Var.s(false);
            i0Var.s(false);
            i0Var.s(true);
            Unit unit2 = Unit.f87273a;
            zI = i0Var.i(e1Var);
            objU = i0Var.U();
            if (zI) {
                objU = new ContactTabViewKt$ShowContactTabView$2$1(e1Var, null);
                i0Var.t0(objU);
            } else {
                objU = new ContactTabViewKt$ShowContactTabView$2$1(e1Var, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit2, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je((Object) e1Var, (Object) function2, (Object) function0, i2, 3);
        }
    }

    public static final void D(in.swiggy.android.composer.feature.referral.data.b0 b0Var, Function1 function1, Function0 function0, h1 h1Var, androidx.compose.runtime.m mVar, int i2) {
        h1 h1Var2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(703051143);
        int i3 = (i0Var.i(b0Var) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.g(h1Var) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            ArrayList arrayList = b0Var.f38151a;
            in.swiggy.android.composer.feature.referral.data.p pVar = b0Var.f38152c;
            boolean zI = ((i3 & 112) == 32) | i0Var.i(b0Var) | ((i3 & 896) == 256);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.accounts.components.ui.header.m(29, b0Var, function1, function0);
                i0Var.t0(objU);
            }
            k(arrayList, pVar, h1Var, (Function0) objU, i0Var, (i3 >> 3) & 896);
            h1Var2 = h1Var;
        } else {
            h1Var2 = h1Var;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k(b0Var, function1, function0, h1Var2, i2);
        }
    }

    public static final void E(h1 h1Var, z0 z0Var, in.swiggy.android.composer.feature.referral.data.w wVar, Function2 function2, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        function2.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1312243390);
        int i3 = i2 | (i0Var.i(z0Var) ? 32 : 16) | (i0Var.i(wVar) ? 256 : 128) | (i0Var.i(function2) ? 2048 : 1024) | (i0Var.i(function1) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            boolean zI = ((i3 & 7168) == 2048) | i0Var.i(z0Var) | ((i3 & 57344) == 16384) | i0Var.i(wVar);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                androidx.activity.compose.c cVar = new androidx.activity.compose.c(h1Var, (Object) z0Var, (Object) function2, (Object) function1, (Object) wVar, 5);
                i0Var.t0(cVar);
                objU = cVar;
            }
            androidx.compose.foundation.lazy.s.a(androidx.compose.ui.n.b, null, null, null, null, null, false, null, (Function1) objU, i0Var, 6, 510);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(h1Var, z0Var, wVar, function2, function1, i2, 9);
        }
    }

    public static final void F(h1 h1Var, z0 z0Var, Function2 function2, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-760652049);
        int i3 = i2 | (i0Var.g(h1Var) ? 4 : 2) | (i0Var.i(z0Var) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_medium);
            androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ, fJ);
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "remainder_tab_view");
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            I(androidx.compose.foundation.layout.k.o(qVarD, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 2), fVarC, androidx.compose.runtime.internal.g.d(-2138914980, new g0(h1Var, z0Var, function1, function2), i0Var), i0Var, 384);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g0(h1Var, z0Var, function2, function1, i2);
        }
    }

    public static final void G(a1 a1Var, boolean z, Function1 function1, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1108904275);
        int i3 = i2 | (i0Var.i(a1Var) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function0) ? 2048 : 1024);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            String str = a1Var.f38143i;
            boolean zE = Intrinsics.e(str, "ReferralLink");
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zE) {
                i0Var.j0(1521441764);
                boolean zI = i0Var.i(a1Var) | ((i3 & 896) == 256);
                Object objU = i0Var.U();
                if (zI || objU == w0Var) {
                    objU = new l(a1Var, function1);
                    i0Var.t0(objU);
                }
                w(a1Var, (Function0) objU, i0Var, i3 & 14);
                i0Var.s(false);
            } else {
                if (Intrinsics.e(str, "ContactAccess")) {
                    i0Var.j0(1521716455);
                    if (z) {
                        i0Var.j0(1516258037);
                    } else {
                        i0Var.j0(1521753810);
                        com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
                        d(n2.e(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 16.0f, 2), 1.0f), false, com.google.android.gms.dynamite.f.b0(i0Var).w1(), i0Var, 0, 2);
                    }
                    i0Var.s(false);
                    boolean zI2 = i0Var.i(a1Var) | ((i3 & 7168) == 2048);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new n(i4, (Object) a1Var, (Object) function0);
                        i0Var.t0(objU2);
                    }
                    w(a1Var, (Function0) objU2, i0Var, i3 & 14);
                } else {
                    i0Var.j0(1516258037);
                }
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.o(a1Var, z, function1, function0, i2, 12);
        }
    }

    public static final void H(y0 y0Var, z0 z0Var, h1 h1Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2123126591);
        int i3 = i2 | (i0Var.g(y0Var) ? 4 : 2) | (i0Var.i(z0Var) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            String str = y0Var.b;
            if (str == null) {
                i0Var.j0(1919308527);
            } else {
                i0Var.j0(1919308528);
                i0Var.j0(1043118094);
                androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
                i0Var.s(false);
                d0Var.getClass();
                androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 17.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 17.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                kotlin.jvm.internal.u.b(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), null, 0L, 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(14384007, new k(y0Var, z0Var, h1Var, str), i0Var), i0Var, 1572864, 62);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(y0Var, z0Var, h1Var, i2, 7);
        }
    }

    public static final void I(androidx.compose.ui.q qVar, androidx.compose.foundation.shape.f fVar, androidx.compose.runtime.internal.f fVar2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.internal.f fVar3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1681877456);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.g(fVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            fVar3 = fVar2;
            kotlin.jvm.internal.u.b(n2.e(qVar, 1.0f), fVar, 0L, 0L, com.facebook.appevents.j.a(wVar.m1(), 1.0f), 1.0f, androidx.compose.runtime.internal.g.d(619306508, new androidx.compose.foundation.layout.s0(fVar3, 8), i0Var), i0Var, (i3 & 112) | 1769472, 12);
        } else {
            fVar3 = fVar2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(qVar, fVar, fVar3, i2, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094  */
    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    /* JADX WARN: Code duplicated, block: B:64:0x0127  */
    /* JADX WARN: Code duplicated, block: B:67:0x0155  */
    /* JADX WARN: Code duplicated, block: B:68:0x0193  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    public static final void J(final h1 h1Var, final String str, final String str2, final Function1 function1, final Function1 function2, final String str3, float f2, float f3, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        float f4;
        int i5;
        float f5;
        int i6;
        boolean z;
        final float f6;
        final float f7;
        y1 y1VarW;
        Function0 function0;
        boolean z2;
        h1Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1922026802);
        if ((i2 & 6) == 0) {
            i4 = i2 | (i0Var.g(h1Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i7 = i4 | (i0Var.g(str) ? 32 : 16) | (i0Var.g(str2) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192);
        int i8 = i3 & 64;
        if (i8 != 0) {
            i5 = i7 | 1572864;
            f4 = f2;
        } else {
            f4 = f2;
            i5 = i7 | (i0Var.d(f4) ? 1048576 : 524288);
        }
        if ((i3 & 128) == 0) {
            f5 = f3;
            int i9 = i0Var.d(f5) ? 8388608 : 4194304;
            i6 = i5 | i9;
            if ((4793491 & i6) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i6 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0 || i0Var.F()) {
                    if (i8 != 0) {
                        f4 = 0.0f;
                    }
                    if ((i3 & 128) != 0) {
                        i0Var.j0(1043118094);
                        in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                        i0Var.s(false);
                        d0Var.getClass();
                        i6 &= -29360129;
                        f5 = 24.0f;
                    }
                } else {
                    i0Var.c0();
                    if ((i3 & 128) != 0) {
                        i6 &= -29360129;
                    }
                }
                i0Var.t();
                androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "tab_widget");
                i0Var.j0(1043118094);
                androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
                i0Var.s(false);
                d0Var2.getClass();
                androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarD, 16.0f, f4, 16.0f, f5);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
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
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                if (Intrinsics.e(h1Var.getValue(), q0.f38580a)) {
                    i0Var.j0(-552533439);
                    final int i10 = 0;
                    z2 = true;
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-736014554, new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.v0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i11 = i10;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            switch (i11) {
                                case 0:
                                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        e.g(str, h1Var, function1, str3, i0Var2, 0);
                                    } else {
                                        i0Var2.c0();
                                    }
                                    break;
                                default:
                                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        e.h(str, h1Var, function1, str3, i0Var3, 0);
                                    } else {
                                        i0Var3.c0();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 54);
                    int i11 = i6 >> 6;
                    h(str2, h1Var, function2, str3, i0Var, ((i6 << 3) & 112) | (i11 & 14) | (i11 & 896) | 3072);
                    i0Var.s(false);
                } else {
                    z2 = true;
                    i0Var.j0(-552103903);
                    int i12 = i6 >> 3;
                    g(str, h1Var, function1, str3, i0Var, ((i6 << 3) & 112) | (i12 & 14) | (i12 & 896) | 3072);
                    final int i13 = 1;
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(765342383, new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.v0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i14 = i13;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            switch (i14) {
                                case 0:
                                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        e.g(str2, h1Var, function2, str3, i0Var2, 0);
                                    } else {
                                        i0Var2.c0();
                                    }
                                    break;
                                default:
                                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        e.h(str2, h1Var, function2, str3, i0Var3, 0);
                                    } else {
                                        i0Var3.c0();
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 54);
                    i0Var.s(false);
                }
                i0Var.s(z2);
            } else {
                i0Var.c0();
            }
            f6 = f5;
            f7 = f4;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.w0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        e.J(h1Var, str, str2, function1, function2, str3, f7, f6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        f5 = f3;
        i6 = i5 | i9;
        if ((4793491 & i6) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i6 & 1, z)) {
            i0Var.e0();
            if ((i2 & 1) != 0) {
                if (i8 != 0) {
                    f4 = 0.0f;
                }
                if ((i3 & 128) != 0) {
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var.s(false);
                    d0Var3.getClass();
                    i6 &= -29360129;
                    f5 = 24.0f;
                }
            } else {
                if (i8 != 0) {
                    f4 = 0.0f;
                }
                if ((i3 & 128) != 0) {
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var4 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var.s(false);
                    d0Var4.getClass();
                    i6 &= -29360129;
                    f5 = 24.0f;
                }
            }
            i0Var.t();
            androidx.compose.ui.q qVarD3 = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "tab_widget");
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var2 = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var5 = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var2), 1043118094, z2Var2);
            i0Var.s(false);
            d0Var5.getClass();
            androidx.compose.ui.q qVarN2 = androidx.compose.foundation.layout.k.n(qVarD3, 16.0f, f4, 16.0f, f5);
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarN2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
            if (Intrinsics.e(h1Var.getValue(), q0.f38580a)) {
                i0Var.j0(-552533439);
                final int i14 = 0;
                z2 = true;
                com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-736014554, new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.v0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i15 = i14;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        switch (i15) {
                            case 0:
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    e.g(str, h1Var, function1, str3, i0Var2, 0);
                                } else {
                                    i0Var2.c0();
                                }
                                break;
                            default:
                                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    e.h(str, h1Var, function1, str3, i0Var3, 0);
                                } else {
                                    i0Var3.c0();
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 54);
                int i15 = i6 >> 6;
                h(str2, h1Var, function2, str3, i0Var, ((i6 << 3) & 112) | (i15 & 14) | (i15 & 896) | 3072);
                i0Var.s(false);
            } else {
                z2 = true;
                i0Var.j0(-552103903);
                int i16 = i6 >> 3;
                g(str, h1Var, function1, str3, i0Var, ((i6 << 3) & 112) | (i16 & 14) | (i16 & 896) | 3072);
                final int i17 = 1;
                com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(765342383, new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.v0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i18 = i17;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        switch (i18) {
                            case 0:
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    e.g(str2, h1Var, function2, str3, i0Var2, 0);
                                } else {
                                    i0Var2.c0();
                                }
                                break;
                            default:
                                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    e.h(str2, h1Var, function2, str3, i0Var3, 0);
                                } else {
                                    i0Var3.c0();
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 54);
                i0Var.s(false);
            }
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        f6 = f5;
        f7 = f4;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e.J(h1Var, str, str2, function1, function2, str3, f7, f6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void K(final androidx.compose.foundation.lazy.d0 d0Var, final float f2, final Function1 function1, final float f3, final float f4, final androidx.compose.foundation.interaction.l lVar, final Function0 function0, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-799298681);
        int i3 = i2 | (i0Var2.g(d0Var) ? 4 : 2) | (i0Var2.d(f2) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.d(f3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.d(16.0f) ? 16384 : 8192) | (i0Var2.d(f4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function0) ? 8388608 : 4194304);
        int i4 = 0;
        int i5 = 1;
        if (i0Var2.Z(i3 & 1, (i3 & 4793491) != 4793490)) {
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.h(new in.swiggy.address.requestAddress.ui.b(d0Var, f2, i5));
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) objU;
            function1.invoke(Boolean.FALSE);
            i0Var = i0Var2;
            boolean z2 = true;
            androidx.compose.animation.o.d(((Boolean) y2Var.getValue()).booleanValue(), null, androidx.compose.animation.c0.e(null, 3), androidx.compose.animation.c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(1677668783, new v(f3, f4, i4), i0Var2), i0Var, 200064, 18);
            if (((Boolean) y2Var.getValue()).booleanValue()) {
                i0Var.j0(-607578380);
                in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                    in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
                }
                in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                z = false;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "referral_back_button"), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.ui.graphics.i0.b), 16.0f, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
                if ((i3 & 29360128) != 8388608) {
                    z2 = false;
                }
                Object objU2 = i0Var.U();
                if (z2 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(6, function0);
                    i0Var.t0(objU2);
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, androidx.compose.foundation.p.i(qVarO, lVar, null, false, null, null, (Function0) objU2, 28), IconColor.COLOR_BACKGROUND_PRIMARY, false, i0Var, 3120, 16);
            } else {
                z = false;
                i0Var.j0(-615294373);
            }
            i0Var.s(z);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(f2, function1, f3, f4, lVar, function0, i2) { // from class: in.swiggy.android.composer.feature.referral.ui.w
                public final /* synthetic */ float b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function1 f38771c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f38772d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f38773e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.foundation.interaction.l f38774f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function0 f38775g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1572865);
                    e.K(this.f38770a, this.b, this.f38771c, this.f38772d, this.f38773e, this.f38774f, this.f38775g, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final List L(SnapshotStateList snapshotStateList, String str) {
        snapshotStateList.getClass();
        str.getClass();
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = snapshotStateList.listIterator();
        while (true) {
            androidx.compose.runtime.snapshots.y yVar = (androidx.compose.runtime.snapshots.y) listIterator;
            if (!yVar.hasNext()) {
                return CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(22), arrayList);
            }
            Object next = yVar.next();
            in.swiggy.android.composer.feature.referral.data.b bVar = (in.swiggy.android.composer.feature.referral.data.b) next;
            bVar.getClass();
            boolean z = true;
            if (!StringsKt.K(bVar.f38145a, str, true) && !StringsKt.K(bVar.b, str, true)) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
    }

    public static final void M(SnapshotStateList snapshotStateList, List list) {
        snapshotStateList.getClass();
        list.getClass();
        LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(snapshotStateList);
        kotlin.collections.f0.u(list, linkedHashSetH0);
        snapshotStateList.clear();
        snapshotStateList.addAll(linkedHashSetH0);
    }

    public static final void a(androidx.compose.ui.q qVar, h1 h1Var, String str, b1 b1Var, s0 s0Var, androidx.compose.runtime.m mVar, int i2) {
        qVar.getClass();
        h1Var.getClass();
        s0Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-925561313);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.g(h1Var) ? 32 : 16) | (i0Var.g(str) ? 256 : 128) | (i0Var.g(b1Var) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(s0Var) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU);
            }
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU;
            boolean z = (57344 & i3) == 16384;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                h1Var.setValue("");
                objU2 = androidx.compose.runtime.t.p("");
                i0Var.t0(objU2);
            }
            h1 h1Var2 = (h1) objU2;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU3);
            }
            h1 h1Var3 = (h1) objU3;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarG = h2.g(n2.e(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 7), 1.0f), "edit_test_tag");
            String str2 = (String) h1Var2.getValue();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.graphics.b1 b1Var2 = new androidx.compose.ui.graphics.b1(wVar.I());
            boolean zG = i0Var.g(h1Var2) | i0Var.i(d0Var) | ((i3 & 112) == 32);
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                objU4 = new n0(h1Var2, h1Var3, d0Var, h1Var);
                i0Var.t0(objU4);
            }
            in.swiggy.dls.common_component_kit.view.a.a(str2, (Function1) objU4, qVarG, false, b1Var, null, null, true, 0, 0, null, null, b1Var2, null, false, i0Var, ((i3 << 6) & 458752) | 100663680, 114392);
            i0Var = i0Var;
            if (((CharSequence) h1Var2.getValue()).length() == 0) {
                i0Var.j0(-244008836);
                com.facebook.internal.x.f(str, TextStyle.BODY1_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, i0Var, ((i3 >> 6) & 14) | 432, 1016);
            } else {
                i0Var.j0(-250688995);
            }
            i0Var.s(false);
            i0Var.s(true);
            Unit unit = Unit.f87273a;
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = new androidx.compose.foundation.text.n(24, h1Var3);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.j.e(unit, (Function1) objU5, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(qVar, (Object) h1Var, (Object) str, (Object) b1Var, (Object) s0Var, i2, 11);
        }
    }

    public static final void b(androidx.compose.ui.q qVar, final in.swiggy.android.composer.feature.referral.data.b bVar, final Function2 function2, final String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        qVar.getClass();
        bVar.getClass();
        function2.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-462376115);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(bVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(str) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            z2 z2VarA = y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6, 0L, true);
            boolean zG = i0Var2.g(bVar.f38147d);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                String str2 = bVar.f38147d;
                if (str2 == null) {
                    str2 = "";
                }
                objU2 = androidx.compose.runtime.t.p(str2);
                i0Var2.t0(objU2);
            }
            final h1 h1Var = (h1) objU2;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarH = androidx.appcompat.widget.a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), true);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarH);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
            String str3 = bVar.f38145a;
            androidx.compose.ui.q qVarD3 = in.swiggy.android.composer.utils.a.d(nVar, "referral_detail_title_test_tag");
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            TextStyle textStyle = TextStyle.BODY2_BOLD;
            com.facebook.internal.x.f(str3, textStyle, textColor, qVarD3, 1, null, 2, false, null, false, i0Var2, 1597872, 928);
            n1.a(i0Var2, n2.g(nVar, 2.0f));
            com.facebook.internal.x.f(bVar.b, TextStyle.BODY3_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar, "referral_detail_subtitle_test_tag"), 0, null, 0, false, null, false, i0Var2, 432, 1008);
            i0Var2.s(true);
            String str4 = (String) h1Var.getValue();
            boolean zI = i0Var2.i(bVar) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | i0Var2.g(h1Var);
            Object objU3 = i0Var2.U();
            if (zI || objU3 == w0Var) {
                objU3 = new Function0() { // from class: in.swiggy.android.composer.feature.referral.ui.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        in.swiggy.android.composer.feature.referral.data.b bVar2 = bVar;
                        String str5 = bVar2.b;
                        String str6 = str;
                        if (str6 == null) {
                            str6 = "";
                        }
                        function2.invoke(str5, str6);
                        String str7 = bVar2.f38149f;
                        bVar2.f38147d = str7 == null ? "" : str7;
                        h1Var.setValue(str7 != null ? str7 : "");
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU3);
            }
            com.facebook.internal.x.f(str4, textStyle, TextColor.COLOR_PRIMARY, androidx.compose.foundation.p.i(nVar, lVar, z2VarA, false, null, null, (Function0) objU3, 28), 0, null, 0, false, null, false, i0Var2, 432, 1008);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 17, qVar, bVar, function2, str);
        }
    }

    public static final void c(h1 h1Var, e1 e1Var, Function0 function0, Function2 function2, Function1 function1, Function0 function3, androidx.compose.runtime.m mVar, int i2) {
        h1Var.getClass();
        e1Var.getClass();
        function0.getClass();
        function2.getClass();
        function1.getClass();
        function3.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2121786273);
        int i3 = (i0Var.g(h1Var) ? 4 : 2) | i2 | (i0Var.i(e1Var) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192) | (i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            in.swiggy.android.composer.feature.referral.data.j jVar = (in.swiggy.android.composer.feature.referral.data.j) h1Var.getValue();
            if (jVar instanceof in.swiggy.android.composer.feature.referral.data.d) {
                i0Var.j0(1101540115);
                c.p(null, 0, 0L, i0Var, 0, 7);
                i0Var.s(false);
            } else if (jVar instanceof in.swiggy.android.composer.feature.referral.data.h) {
                i0Var.j0(1101629984);
                C(e1Var, function2, function3, i0Var, ((i3 >> 9) & 896) | ((i3 >> 3) & 14) | ((i3 >> 6) & 112));
                i0Var.s(false);
            } else if (jVar instanceof in.swiggy.android.composer.feature.referral.data.c) {
                i0Var.j0(1101783496);
                z(function1, e1Var.f38203f, i0Var, (i3 >> 12) & 14);
                i0Var.s(false);
            } else if (jVar instanceof in.swiggy.android.composer.feature.referral.data.g) {
                i0Var.j0(1101932110);
                c.t(((in.swiggy.android.composer.feature.referral.data.g) jVar).f38214a, function0, i0Var, (i3 >> 3) & 112);
                i0Var.s(false);
            } else {
                i0Var.j0(1102091295);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.f(h1Var, e1Var, function0, function2, function1, function3, i2);
        }
    }

    public static final void d(final androidx.compose.ui.q qVar, boolean z, long j2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        long j3;
        int i5;
        final boolean z2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(454525038);
        if ((i2 & 6) == 0) {
            i4 = i2 | (i0Var.g(qVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= i0Var.h(z) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i5 = i4 | 384;
            j3 = j2;
        } else {
            j3 = j2;
            i5 = i4 | (i0Var.f(j3) ? 256 : 128);
        }
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            boolean z3 = i6 != 0 ? true : z;
            if (i7 != 0) {
                j3 = androidx.compose.ui.graphics.a0.b;
            }
            androidx.compose.ui.q qVarG = n2.g(in.swiggy.android.composer.utils.a.d(qVar, "dotted_line_view"), 1.0f);
            boolean z4 = ((i5 & 896) == 256) | ((i5 & 112) == 32);
            Object objU = i0Var.U();
            if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.compose.search.result.loading.b(j3, 1, z3);
                i0Var.t0(objU);
            }
            f2.c(qVarG, (Function1) objU, i0Var, 0);
            z2 = z3;
        } else {
            i0Var.c0();
            z2 = z;
        }
        final long j4 = j3;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e.d(qVar, z2, j4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(androidx.compose.ui.q qVar, in.swiggy.android.composer.feature.referral.data.m mVar, boolean z, androidx.compose.runtime.m mVar2, int i2) {
        androidx.compose.ui.n nVar;
        int i3;
        boolean z2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
        i0Var.l0(284722122);
        int i4 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.g(mVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            androidx.compose.ui.q qVarJ = androidx.compose.animation.o.j(androidx.compose.foundation.layout.k.o(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), null, 3);
            boolean z3 = (i4 & 112) == 32;
            Object objU3 = i0Var.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.commonapp.search.compose.result.r(29, mVar, h1Var);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarJ, lVar, null, false, null, null, (Function0) objU3, 28);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarI);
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
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str = mVar.f38251a;
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.facebook.internal.x.f(str, TextStyle.BODY2_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11).then(new r1(1.0f, true)), "faq_title"), 0, null, 0, false, null, false, i0Var, 432, 1008);
            in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.o.f12124c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_down_12dp);
                androidx.transition.o.f12124c = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "", in.swiggy.android.composer.utils.a.d(androidx.compose.ui.draw.h.d(nVar2, ((Boolean) h1Var.getValue()).booleanValue() ? 180.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), "faq_chevron"), IconColor.DIVIDER_COLOR, false, i0Var, 3120, 16);
            i0Var.s(true);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(614336600);
                String str2 = mVar.b;
                com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
                nVar = nVar2;
                i3 = 607045090;
                com.facebook.internal.x.f(str2, TextStyle.BODY3_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, in.swiggy.android.composer.utils.a.d(n2.e(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 36.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 1.0f), "faq_description"), 0, null, 0, false, null, false, i0Var, 432, 1008);
                z2 = false;
            } else {
                nVar = nVar2;
                i3 = 607045090;
                z2 = false;
                i0Var.j0(607045090);
            }
            i0Var.s(z2);
            if (z) {
                i0Var.j0(614886261);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                n1.a(i0Var, in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.p.d(n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 1.0f), com.google.android.gms.dynamite.f.b0(i0Var).m1(), androidx.compose.ui.graphics.i0.b), "faq_divider"));
            } else {
                i0Var.j0(i3);
            }
            i0Var.s(z2);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j(qVar, mVar, z, i2, 0);
        }
    }

    public static final void f(in.swiggy.android.composer.feature.referral.data.w wVar, Function0 function0, float f2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        wVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1850204438);
        int i3 = (i0Var.i(wVar) ? 4 : 2) | i2 | 1456 | (i0Var.g(qVar) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.e0();
            int i4 = i2 & 1;
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (i4 == 0 || i0Var.F()) {
                Object objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new in.swiggy.android.compose.search.screen.m(28);
                    i0Var.t0(objU);
                }
                function0 = (Function0) objU;
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                f2 = 16.0f;
            } else {
                i0Var.c0();
            }
            i0Var.t();
            com.facebook.appevents.c.a((in.swiggy.android.dls.cardcontainer.a) wVar.f38305d.getF87262a(), in.swiggy.android.composer.utils.a.d(qVar, "faq_card_container"), androidx.compose.runtime.internal.g.d(-1053395790, new in.swiggy.address.requestAddress.ui.common.a(wVar, function0, f2), i0Var), i0Var, 384);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(wVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new FAQViewKt$FAQView$3$1(wVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
        } else {
            i0Var.c0();
        }
        Function0 function1 = function0;
        float f3 = f2;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(wVar, function1, f3, qVar, i2);
        }
    }

    public static final void g(String str, h1 h1Var, Function1 function1, String str2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1925370478);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(h1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(str2) ? 2048 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            in.swiggy.android.dls.compose.filterchip.model.a aVar = new in.swiggy.android.dls.compose.filterchip.model.a(str == null ? "" : str);
            boolean z = ((i3 & 112) == 32) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new t0(h1Var, function1, str2, 0);
                i0Var.t0(objU);
            }
            in.swiggy.android.dls.compose.filterchip.model.d dVar = new in.swiggy.android.dls.compose.filterchip.model.d(aVar, (String) null, (UIType) null, (Function1) objU, 14);
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "invite_tab_view");
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            in.swiggy.android.widget.griddishfirst.view.di.a.c(dVar, false, androidx.compose.foundation.layout.k.o(qVarD, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), null, i0Var, 48, 120);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u0(str, h1Var, function1, str2, i2, 0);
        }
    }

    public static final void h(String str, h1 h1Var, Function1 function1, String str2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1173469602);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(h1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(str2) ? 2048 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            in.swiggy.android.dls.compose.filterchip.model.a aVar = new in.swiggy.android.dls.compose.filterchip.model.a(str == null ? "" : str);
            boolean z = ((i3 & 112) == 32) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new t0(h1Var, function1, str2, 1);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.griddishfirst.view.di.a.c(new in.swiggy.android.dls.compose.filterchip.model.d(aVar, (String) null, (UIType) null, (Function1) objU, 14), false, null, null, i0Var, 48, 124);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u0(str, h1Var, function1, str2, i2, 1);
        }
    }

    public static final void i(in.swiggy.android.composer.feature.referral.data.b0 b0Var, Function2 function2, Function1 function1, Function0 function0, h1 h1Var, Function1 function3, androidx.compose.runtime.m mVar, int i2) {
        function2.getClass();
        function1.getClass();
        function0.getClass();
        h1Var.getClass();
        function3.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(820571780);
        int i3 = i2 | (i0Var.i(b0Var) ? 4 : 2) | (i0Var.i(function2) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(h1Var) ? 16384 : 8192) | (i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            in.swiggy.android.dls.cardcontainer.a aVar = (in.swiggy.android.dls.cardcontainer.a) b0Var.f38157h.getF87262a();
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "invite_type_1_card_view");
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            com.facebook.appevents.c.a(aVar, n2.e(androidx.compose.foundation.layout.k.o(qVarD, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2), 1.0f), androidx.compose.runtime.internal.g.d(-1991087768, new m(b0Var, function3, function0, h1Var, function2, function1), i0Var), i0Var, 384);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new m(b0Var, function2, function1, function0, h1Var, function3, i2);
        }
    }

    public static final void j(in.swiggy.android.composer.feature.referral.data.d0 d0Var, Function1 function1, Function2 function2, Function2 function3, Function0 function0, Function0 function4, Function1 function5, androidx.compose.runtime.m mVar, int i2) {
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function0.getClass();
        function4.getClass();
        function5.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(591744721);
        int i3 = i2 | (i0Var.i(d0Var) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128) | (i0Var.i(function3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 16384 : 8192) | (i0Var.i(function4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function5) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            in.swiggy.android.dls.cardcontainer.a aVar = (in.swiggy.android.dls.cardcontainer.a) d0Var.f38186h.getF87262a();
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "invite_type_3_card_view");
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            com.facebook.appevents.c.a(aVar, n2.e(androidx.compose.foundation.layout.k.o(qVarD, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2), 1.0f), androidx.compose.runtime.internal.g.d(111840109, new p(d0Var, function5, function4, function0, function3, function2, function1), i0Var), i0Var, 384);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p(d0Var, function1, function2, function3, function0, function4, function5, i2);
        }
    }

    public static final void k(ArrayList arrayList, in.swiggy.android.composer.feature.referral.data.p pVar, h1 h1Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        h1 h1Var2;
        String str;
        h1Var.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1453302454);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(arrayList) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(pVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            h1Var2 = h1Var;
            i3 |= i0Var.g(h1Var2) ? 256 : 128;
        } else {
            h1Var2 = h1Var;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarD2 = in.swiggy.android.composer.utils.a.d(nVar, "multi_color_referral_textview");
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            c.f(arrayList, androidx.compose.foundation.layout.k.o(qVarD2, 16.0f, 24.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), com.google.android.gms.dynamite.f.q0(i0Var).f44741j, com.google.android.gms.dynamite.f.b0(i0Var).j(), androidx.compose.ui.text.font.t.f8453g, com.google.android.gms.dynamite.f.b0(i0Var).j(), com.google.android.gms.dynamite.f.q0(i0Var).f44735d.b.f8385c, androidx.compose.ui.text.font.t.f8458l, i0Var, (i3 & 14) | 12607488);
            i0Var = i0Var;
            androidx.compose.ui.q qVarD3 = in.swiggy.android.composer.utils.a.d(nVar, "multi_color_referral_text_primary_cta_button");
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarD3, 16.0f, 24.0f, 16.0f, 24.0f);
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            in.swiggy.android.dls.compose.superbutton.x xVar = ((Boolean) h1Var2.getValue()).booleanValue() ? in.swiggy.android.dls.compose.superbutton.v.f44518a : in.swiggy.android.dls.compose.superbutton.w.f44519a;
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            if (pVar == null || (str = pVar.b) == null) {
                str = "";
            }
            String str2 = str;
            int i4 = i3 & 112;
            boolean z = ((i3 & 7168) == 2048) | (i4 == 32);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new n(1, (Object) pVar, (Object) function0);
                i0Var.t0(objU);
            }
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, xVar, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str2, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU, 1792), qVarN, null, null, null, null, i0Var, 0, 60);
            i0Var.s(true);
            Unit unit = Unit.f87273a;
            boolean z2 = i4 == 32;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new MultilineTextAndBtnWidgetKt$PrimaryMultilineTxtAndBtnWidget$2$1(pVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 18, arrayList, pVar, h1Var, function0);
        }
    }

    public static final void l(ArrayList arrayList, String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1063019958);
        int i3 = (i0Var2.i(arrayList) ? 4 : 2) | i2 | (i0Var2.g(str) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar, 16.0f, 24.0f, 16.0f, 24.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            androidx.compose.ui.q qVarH = androidx.appcompat.widget.a1.h(1.0f, in.swiggy.android.composer.utils.a.d(nVar, "program_completion_txt_widget"), true);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarH);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            i0Var = i0Var2;
            c.f(arrayList, nVar, com.google.android.gms.dynamite.f.q0(i0Var2).f44741j, com.google.android.gms.dynamite.f.b0(i0Var2).j(), androidx.compose.ui.text.font.t.f8453g, com.google.android.gms.dynamite.f.b0(i0Var2).j(), com.google.android.gms.dynamite.f.q0(i0Var2).f44735d.b.f8385c, androidx.compose.ui.text.font.t.f8458l, i0Var, (i3 & 14) | 12607536);
            i0Var.s(true);
            coil.request.i iVar = new coil.request.i((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
            iVar.f13340c = str;
            iVar.c(0);
            int iIntValue = in.swiggy.android.commonsui.ui.h.green_placeholder;
            Integer num = com.bumptech.glide.d.f14991h;
            if (num != null) {
                iIntValue = num.intValue();
            }
            iVar.g(iIntValue);
            coil.compose.l.a(iVar.b(), null, n2.p(androidx.compose.foundation.layout.k.o(in.swiggy.android.composer.utils.a.d(nVar, "program_completion_txt_widget_image"), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 56.0f, 69.0f), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1572912, 952);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.filters.j0(arrayList, str, i2, 14);
        }
    }

    public static final void m(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1813493837);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.orderdetails.utils.b.f61197a;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_tick_12dp);
                in.swiggy.android.orderdetails.utils.b.f61197a = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 7), IconColor.COLOR_PRIMARY_SUB, false, i0Var, 3504, 16);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.e0(qVar, i2, 6);
        }
    }

    public static final void n(in.swiggy.android.composer.feature.referral.data.w0 w0Var, Function2 function2, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.w0 w0Var2;
        boolean z;
        boolean z2;
        w0Var.getClass();
        function2.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1723466813);
        int i3 = i2 | (i0Var.i(w0Var) ? 4 : 2) | (i0Var.i(function2) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var3) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = androidx.compose.animation.o.j(in.swiggy.android.composer.utils.a.d(nVar, "referral_data_card_view"), null, 3);
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarJ, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            String str = w0Var.f38306a;
            List list = w0Var.f38310f;
            com.facebook.internal.x.f(str, TextStyle.HEADER5, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar, "referral_title_test_tag"), 0, null, 0, false, null, false, i0Var, 432, 1008);
            n1.a(i0Var, n2.g(nVar, 4.0f));
            com.facebook.internal.x.f(w0Var.b, TextStyle.BODY2_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar, "referral_subtitle_test_tag"), 0, null, 0, false, null, false, i0Var, 432, 1008);
            i0Var = i0Var;
            n1.a(i0Var, n2.g(nVar, 20.0f));
            i0Var.j0(788578832);
            i0Var.j0(788580093);
            Iterator it = list.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    w0Var2 = w0Var3;
                    z = true;
                    z2 = false;
                    i0Var.s(false);
                    break;
                }
                Object next = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                List list2 = list;
                int i6 = i3;
                w0Var2 = w0Var3;
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                o((in.swiggy.android.composer.feature.referral.data.e0) next, function2, function1, w0Var.f38307c, i0Var2, i3 & 1008);
                if (!((Boolean) h1Var.getValue()).booleanValue()) {
                    int size = list2.size();
                    int i7 = w0Var.f38308d;
                    if (size > i7 && i4 == i7 - 1) {
                        i0Var2.j0(-1197685712);
                        z = true;
                        z2 = false;
                        i0Var = i0Var2;
                        x(h1Var, w0Var.f38309e, null, null, i0Var, 6, 12);
                        i0Var.s(false);
                        i0Var.s(false);
                        break;
                    }
                }
                i0Var = i0Var2;
                i0Var.j0(-1201606747);
                i0Var.s(false);
                h1Var = h1Var;
                i4 = i5;
                i3 = i6;
                list = list2;
                w0Var3 = w0Var2;
            }
            i0Var.s(z2);
            i0Var.s(z);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(w0Var);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var2) {
                objU2 = new ReferralDataCardViewKt$ReferralDataCardView$2$1(w0Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(w0Var, function2, function1, i2);
        }
    }

    public static final void o(in.swiggy.android.composer.feature.referral.data.e0 e0Var, Function2 function2, Function1 function1, String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        TextColor textColor;
        androidx.compose.ui.n nVar;
        e0Var.getClass();
        function2.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(659161471);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(e0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(str) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(in.swiggy.android.composer.utils.a.d(nVar2, "referral_detail_view"), 1.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, fVar, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            int i4 = i3;
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            androidx.compose.ui.q qVarA = j2.a(nVar2, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            boolean z = false;
            boolean z2 = true;
            com.facebook.internal.x.f(e0Var.f38193a, TextStyle.BODY2_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar2, "referral_detail_title_test_tag"), 1, null, 2, false, null, false, i0Var, 1597872, 928);
            n1.a(i0Var, n2.g(nVar2, 2.0f));
            String str2 = e0Var.f38197f;
            if (StringsKt.T(str2)) {
                str2 = e0Var.b;
            }
            String str3 = str2;
            androidx.compose.ui.q qVarD3 = in.swiggy.android.composer.utils.a.d(nVar2, "referral_detail_subtitle_test_tag");
            if (e0Var.f38195d.equals(STATE.EXPIRED.getState()) || !StringsKt.T(e0Var.f38197f)) {
                textColor = TextColor.COLOR_HIGHLIGHT;
            } else {
                textColor = e0Var.f38195d.equals(STATE.REDEEMED.getState()) ? TextColor.COLOR_POSITIVE : TextColor.TEXT_COLOR_LOW_EMPHASIS;
            }
            com.facebook.internal.x.f(str3, TextStyle.BODY3_REGULAR, textColor, qVarD3, 0, null, 0, false, null, false, i0Var, 48, 1008);
            i0Var.s(true);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            float f2 = 16.0f;
            if (e0Var.f38195d.equals(STATE.REDEEMED.getState())) {
                i0Var.j0(1098899016);
                androidx.compose.ui.q qVarThen = n2.o(androidx.compose.foundation.layout.k.o(in.swiggy.android.composer.utils.a.d(nVar2, "redeemed_tick_view"), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 18.0f).then(new v2(fVar));
                androidx.compose.foundation.shape.f fVar2 = androidx.compose.foundation.shape.g.f4514a;
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                m(androidx.compose.foundation.p.d(qVarThen, wVar.k(), fVar2), i0Var, 0);
                i0Var.s(false);
                nVar = nVar2;
                f2 = 16.0f;
            } else {
                i0Var.j0(1099293739);
                if (((Boolean) h1Var.getValue()).booleanValue()) {
                    i0Var.j0(1099618247);
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                    nVar = nVar2;
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var.s(false);
                    d0Var.getClass();
                    z2 = true;
                    in.swiggy.android.dls.compose.utils.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 15, 0L, 0L, i0Var, in.swiggy.android.composer.utils.a.d(n2.o(qVarO, 16.0f), "referral_circular_progress_bar"));
                    i0Var.s(false);
                } else {
                    i0Var.j0(1099325607);
                    int i5 = i4 << 3;
                    A(new v2(androidx.compose.ui.b.f6887j), e0Var, function2, function1, h1Var, str, i0Var, (i5 & 7168) | (i5 & 112) | 24576 | (i5 & 896) | (458752 & (i4 << 6)));
                    i0Var.s(false);
                    z2 = true;
                    z = false;
                    nVar = nVar2;
                }
                i0Var.s(z);
            }
            x0.u(i0Var, z2, nVar, f2, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 19, e0Var, function2, function1, str);
        }
    }

    public static final void p(final List list, final h1 h1Var, final Function1 function1, final Function1 function2, final Function1 function3, final Function0 function0, final Function2 function4, final Function0 function5, final Function0 function6, final Function0 function7, final float f2, final float f3, final Function2 function8, final Function1 function9, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var;
        list.getClass();
        h1Var.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function0.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1208905380);
        int i3 = i2 | (i0Var2.i(list) ? 4 : 2) | (i0Var2.g(h1Var) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.i(function2) ? 2048 : 1024) | (i0Var2.i(function3) ? 16384 : 8192) | (i0Var2.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function4) ? 1048576 : 524288) | (i0Var2.i(function5) ? 8388608 : 4194304) | (i0Var2.i(function6) ? 67108864 : 33554432) | (i0Var2.d(16.0f) ? 536870912 : 268435456);
        if (i0Var2.Z(i3 & 1, ((i3 & 306783379) == 306783378 && ((((((i0Var2.i(function7) ? (char) 4 : (char) 2) | (i0Var2.d(f2) ? SafeJsonPrimitive.NULL_CHAR : (char) 16)) | (i0Var2.d(f3) ? 256 : 128)) | (i0Var2.i(function8) ? (char) 2048 : (char) 1024)) | (i0Var2.i(function9) ? (char) 16384 : (char) 8192)) & 9363) == 9362) ? false : true)) {
            Object objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            final androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            final float fV0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(f2);
            i0Var = i0Var2;
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(621113671, new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Object obj3;
                    float f4;
                    Function0 function10;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.foundation.lazy.d0 d0VarA = androidx.compose.foundation.lazy.g0.a(0, 0, i0Var3, 3);
                        Object objU2 = i0Var3.U();
                        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU2 == w0Var) {
                            objU2 = new in.swiggy.android.compose.search.result.overlays.x(25);
                            i0Var3.t0(objU2);
                        }
                        androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.semantics.r.b(androidx.compose.ui.n.b, false, (Function1) objU2), "referral_flow");
                        i0Var3.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var3.s(false);
                        androidx.compose.ui.q qVarThen = androidx.compose.foundation.p.d(qVarD, wVar.r0(), androidx.compose.ui.graphics.i0.b).then(n2.f3607c);
                        final List list2 = list;
                        boolean zI = i0Var3.i(list2) | i0Var3.d(16.0f);
                        final float f5 = f2;
                        boolean zD = zI | i0Var3.d(f5);
                        final Function0 function11 = function6;
                        boolean zG = zD | i0Var3.g(function11);
                        final Function1 function12 = function1;
                        boolean zG2 = zG | i0Var3.g(function12);
                        final Function1 function13 = function3;
                        boolean zG3 = zG2 | i0Var3.g(function13);
                        final Function2 function14 = function8;
                        boolean zG4 = zG3 | i0Var3.g(function14);
                        final Function0 function15 = function5;
                        boolean zG5 = zG4 | i0Var3.g(function15);
                        final h1 h1Var2 = h1Var;
                        boolean zG6 = zG5 | i0Var3.g(h1Var2);
                        final Function1 function16 = function2;
                        boolean zG7 = zG6 | i0Var3.g(function16);
                        final Function2 function17 = function4;
                        boolean zG8 = zG7 | i0Var3.g(function17);
                        final Function0 function18 = function0;
                        boolean zG9 = zG8 | i0Var3.g(function18);
                        final Function0 function19 = function7;
                        boolean zG10 = zG9 | i0Var3.g(function19);
                        Object objU3 = i0Var3.U();
                        if (zG10 || objU3 == w0Var) {
                            obj3 = new Function1() { // from class: in.swiggy.android.composer.feature.referral.ui.z
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    androidx.compose.foundation.lazy.l lVar2 = (androidx.compose.foundation.lazy.l) obj4;
                                    lVar2.getClass();
                                    List list3 = list2;
                                    lVar2.n(list3.size(), null, new in.swiggy.address.ui.editaddressV2.j(list3, 7), new androidx.compose.runtime.internal.f(new a0(list3, f5, function11, function12, function13, function14, function15, h1Var2, function16, function17, function18, function19), true, 802480018));
                                    return Unit.f87273a;
                                }
                            };
                            f4 = f5;
                            function10 = function11;
                            i0Var3.t0(obj3);
                        } else {
                            obj3 = objU3;
                            f4 = f5;
                            function10 = function11;
                        }
                        androidx.compose.foundation.lazy.s.a(qVarThen, d0VarA, null, null, null, null, false, null, (Function1) obj3, i0Var3, 0, 508);
                        e.K(d0VarA, fV0, function9, f3, f4, lVar, function10, i0Var3, 1572864);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 54);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(list, h1Var, function1, function2, function3, function0, function4, function5, function6, function7, f2, f3, function8, function9, i2) { // from class: in.swiggy.android.composer.feature.referral.ui.y

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f38797a;
                public final /* synthetic */ h1 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function1 f38798c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function1 f38799d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function1 f38800e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f38801f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function2 f38802g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function0 f38803h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function0 f38804i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function0 f38805j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ float f38806k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ float f38807l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ Function2 f38808m;
                public final /* synthetic */ Function1 n;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    e.p(this.f38797a, this.b, this.f38798c, this.f38799d, this.f38800e, this.f38801f, this.f38802g, this.f38803h, this.f38804i, this.f38805j, this.f38806k, this.f38807l, this.f38808m, this.n, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void q(final int i2, final Function0 function0, final float f2, androidx.compose.runtime.m mVar, int i3) {
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1394148372);
        int i4 = (i0Var.e(i2) ? 4 : 2) | i3 | (i0Var.i(function0) ? 32 : 16) | (i0Var.d(16.0f) ? 256 : 128) | (i0Var.d(f2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            final androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            androidx.compose.foundation.layout.z2.a(in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "referral_loading_shimmer").then(n2.f3607c), null, false, androidx.compose.runtime.internal.g.d(905016426, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.feature.referral.ui.c0
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((androidx.compose.foundation.layout.y) obj).getClass();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                        androidx.compose.runtime.z2 z2Var = AndroidCompositionLocals_androidKt.b;
                        Context context = (Context) i0Var2.k(z2Var);
                        float f3 = ((Context) i0Var2.k(z2Var)).getResources().getDisplayMetrics().heightPixels - i2;
                        com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                        float dimensionPixelSize = (f3 - 72.0f) - context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_48dp);
                        float f4 = dimensionPixelSize / 4.0f;
                        float f5 = dimensionPixelSize / 2.0f;
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, nVar);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                            in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
                        }
                        in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                        androidx.compose.ui.q qVarD2 = in.swiggy.android.composer.utils.a.d(nVar, "referral_loading_shimmer_back_button");
                        com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarD2, 16.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 4);
                        Function0 function2 = function0;
                        boolean zG = i0Var2.g(function2);
                        Object objU2 = i0Var2.U();
                        if (zG || objU2 == androidx.compose.runtime.l.f6605a) {
                            objU2 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(7, function2);
                            i0Var2.t0(objU2);
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, "", androidx.compose.foundation.p.i(qVarO, lVar, null, false, null, null, (Function0) objU2, 28), IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var2, 3120, 16);
                        e.t(f4, i0Var2, 0);
                        com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                        n1.a(i0Var2, n2.g(nVar, 24.0f));
                        e.t(f5, i0Var2, 0);
                        com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                        n1.a(i0Var2, n2.g(nVar, 24.0f));
                        e.t(f4, i0Var2, 0);
                        com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                        com.swiggy.gandalf.widgets.v2.h.D(nVar, 24.0f, i0Var2, true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(i2, function0, f2, i3);
        }
    }

    public static final void r(in.swiggy.android.composer.feature.referral.data.o0 o0Var, Function1 function1, Function1 function2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        function1.getClass();
        function2.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-522589314);
        int i3 = i2 | (i0Var2.i(o0Var) ? 4 : 2) | (i0Var2.i(function1) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            float fN0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).n0(((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b)).getResources().getDisplayMetrics().widthPixels);
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            float f2 = (fN0 - 64.0f) - 20.0f;
            long jW1 = com.google.android.gms.dynamite.f.b0(i0Var2).w1();
            int i4 = o0Var.f38267g;
            int i5 = i4 < 0 ? 0 : i4;
            int iMin = Integer.min(o0Var.f38266f, i5);
            Object[] objArr = new Object[0];
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.compose.search.screen.m(29);
                i0Var2.t0(objU2);
            }
            h1 h1Var = (h1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU2, i0Var2, 48);
            androidx.compose.runtime.y2 y2VarB = androidx.compose.animation.core.e.b(((Number) h1Var.getValue()).floatValue(), androidx.compose.animation.core.c.i(1000, 0, null, 6), null, null, i0Var2, 48, 28);
            i0Var = i0Var2;
            in.swiggy.android.dls.cardcontainer.a aVar = (in.swiggy.android.dls.cardcontainer.a) o0Var.f38269i.getF87262a();
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "referral_progress_card");
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            com.facebook.appevents.c.a(aVar, n2.e(androidx.compose.foundation.layout.k.o(qVarD, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2), 1.0f), androidx.compose.runtime.internal.g.d(-328151710, new f0(o0Var, y2VarB, jW1, lVar, function1, f2), i0Var), i0Var, 384);
            Unit unit = Unit.f87273a;
            boolean zG = i0Var.g(h1Var) | i0Var.e(iMin) | i0Var.e(i5) | i0Var.i(o0Var);
            Object objU3 = i0Var.U();
            if (zG || objU3 == w0Var) {
                ReferralProgressCardViewKt$ReferralProgressCardView$2$1 referralProgressCardViewKt$ReferralProgressCardView$2$1 = new ReferralProgressCardViewKt$ReferralProgressCardView$2$1(h1Var, iMin, i5, o0Var, null);
                i0Var.t0(referralProgressCardViewKt$ReferralProgressCardView$2$1);
                objU3 = referralProgressCardViewKt$ReferralProgressCardView$2$1;
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU3);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(o0Var, function1, function2, i2, 6);
        }
    }

    public static final void s(final z0 z0Var, final in.swiggy.android.composer.feature.referral.data.w wVar, final int i2, final Function1 function1, final kotlin.jvm.functions.c cVar, final Function2 function2, final Function2 function3, final Function1 function4, final y0 y0Var, final Function0 function0, final kotlin.jvm.functions.c cVar2, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        int i5;
        Function1 function5;
        kotlin.jvm.functions.c cVar3;
        Function2 function6;
        Function2 function7;
        Function1 function8;
        y0 y0Var2;
        final kotlin.jvm.functions.c cVar4;
        int i6;
        function1.getClass();
        cVar.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function0.getClass();
        cVar2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-287768062);
        int i7 = (i0Var.i(z0Var) ? 4 : 2) | i3 | (i0Var.i(wVar) ? 32 : 16);
        if ((i3 & 384) == 0) {
            i5 = i2;
            i7 |= i0Var.e(i5) ? 256 : 128;
        } else {
            i5 = i2;
        }
        if ((i3 & 3072) == 0) {
            function5 = function1;
            i7 |= i0Var.i(function5) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function5 = function1;
        }
        if ((i3 & 24576) == 0) {
            cVar3 = cVar;
            i7 |= i0Var.i(cVar3) ? 16384 : 8192;
        } else {
            cVar3 = cVar;
        }
        if ((196608 & i3) == 0) {
            function6 = function2;
            i7 |= i0Var.i(function6) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            function6 = function2;
        }
        if ((1572864 & i3) == 0) {
            function7 = function3;
            i7 |= i0Var.i(function7) ? 1048576 : 524288;
        } else {
            function7 = function3;
        }
        if ((12582912 & i3) == 0) {
            function8 = function4;
            i7 |= i0Var.i(function8) ? 8388608 : 4194304;
        } else {
            function8 = function4;
        }
        if ((100663296 & i3) == 0) {
            y0Var2 = y0Var;
            i7 |= i0Var.g(y0Var2) ? 67108864 : 33554432;
        } else {
            y0Var2 = y0Var;
        }
        if ((805306368 & i3) == 0) {
            i7 |= i0Var.i(function0) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            cVar4 = cVar2;
            i6 = i4 | (i0Var.i(cVar4) ? 4 : 2);
        } else {
            cVar4 = cVar2;
            i6 = i4;
        }
        if (i0Var.Z(i7 & 1, ((i7 & 306783379) == 306783378 && (i6 & 3) == 2) ? false : true)) {
            final int i8 = i5;
            final Function1 function9 = function5;
            final kotlin.jvm.functions.c cVar5 = cVar3;
            final Function2 function10 = function6;
            final Function2 function11 = function7;
            final Function1 function12 = function8;
            final y0 y0Var3 = y0Var2;
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(1270042541, new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    h1 h1Var;
                    androidx.compose.foundation.lazy.d0 d0Var;
                    androidx.compose.runtime.y2 y2Var;
                    boolean z;
                    androidx.compose.runtime.i0 i0Var2;
                    z0 z0Var2;
                    SnapshotStateList snapshotStateList;
                    h1 h1Var2;
                    androidx.compose.foundation.lazy.d0 d0Var2;
                    y0 y0Var4 = y0Var3;
                    String str = y0Var4.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.foundation.lazy.d0 d0VarA = androidx.compose.foundation.lazy.g0.a(0, 0, i0Var3, 3);
                        z0 z0Var3 = z0Var;
                        e1 e1Var = z0Var3.f38318a;
                        Object objU = i0Var3.U();
                        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (objU == w0Var) {
                            objU = new SnapshotStateList();
                            i0Var3.t0(objU);
                        }
                        SnapshotStateList snapshotStateList2 = (SnapshotStateList) objU;
                        Object objU2 = i0Var3.U();
                        if (objU2 == w0Var) {
                            objU2 = new SnapshotStateList();
                            i0Var3.t0(objU2);
                        }
                        SnapshotStateList snapshotStateList3 = (SnapshotStateList) objU2;
                        Object objU3 = i0Var3.U();
                        if (objU3 == w0Var) {
                            objU3 = androidx.compose.runtime.t.p(in.swiggy.android.composer.feature.referral.data.h.f38225a);
                            i0Var3.t0(objU3);
                        }
                        h1 h1Var3 = (h1) objU3;
                        Unit unit = Unit.f87273a;
                        boolean zI = i0Var3.i(e1Var);
                        Object objU4 = i0Var3.U();
                        if (zI || objU4 == w0Var) {
                            objU4 = new ReferralSearchScreenViewKt$ReferralSearchScreenView$1$1$1(e1Var, snapshotStateList2, snapshotStateList3, null);
                            i0Var3.t0(objU4);
                        }
                        androidx.compose.runtime.j.g(i0Var3, unit, (Function2) objU4);
                        Object objU5 = i0Var3.U();
                        if (objU5 == w0Var) {
                            objU5 = androidx.compose.runtime.t.p(q0.f38580a);
                            i0Var3.t0(objU5);
                        }
                        h1 h1Var4 = (h1) objU5;
                        Object objU6 = i0Var3.U();
                        if (objU6 == w0Var) {
                            objU6 = androidx.compose.runtime.t.p("");
                            i0Var3.t0(objU6);
                        }
                        h1 h1Var5 = (h1) objU6;
                        Object objU7 = i0Var3.U();
                        if (objU7 == w0Var) {
                            objU7 = androidx.compose.runtime.t.p("");
                            i0Var3.t0(objU7);
                        }
                        h1 h1Var6 = (h1) objU7;
                        String str2 = e1Var != null ? e1Var.f38200c.b : null;
                        boolean zG = i0Var3.g((String) h1Var5.getValue());
                        Object objU8 = i0Var3.U();
                        if (zG || objU8 == w0Var) {
                            objU8 = com.google.android.play.core.appupdate.b.t0((String) h1Var5.getValue()) ? androidx.compose.runtime.t.h(new l0(snapshotStateList2, 0)) : androidx.compose.runtime.t.h(new n(4, snapshotStateList3, h1Var5));
                            i0Var3.t0(objU8);
                        }
                        androidx.compose.runtime.y2 y2Var2 = (androidx.compose.runtime.y2) objU8;
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
                        int iHashCode = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, androidx.compose.ui.n.b);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function13 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function13);
                        } else {
                            i0Var3.w0();
                        }
                        Function2 function14 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var3, a0VarA, function14);
                        Function2 function15 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var3, kVarM, function15);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function16 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var3, numValueOf, function16);
                        Function1 function17 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var3, function17);
                        Function2 function18 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var3, qVarD, function18);
                        c.l(h1Var4, h1Var5, h1Var6, i8, str2, function0, i0Var3, 438);
                        androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                        i0Var3.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var3.s(false);
                        androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(k0Var, wVar2.r0(), androidx.compose.ui.graphics.i0.b);
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode2 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarD2);
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function13);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, z0VarD, function14);
                        androidx.compose.runtime.j.r(i0Var3, kVarM2, function15);
                        androidx.activity.a.u(iHashCode2, i0Var3, function16, i0Var3, function17);
                        androidx.compose.runtime.j.r(i0Var3, qVarD3, function18);
                        s0 s0Var = (s0) h1Var4.getValue();
                        if (s0Var instanceof q0) {
                            i0Var3.j0(-344288033);
                            String str3 = e1Var != null ? e1Var.f38203f : null;
                            Function1 function19 = e1Var != null ? e1Var.n : null;
                            boolean z2 = str == null || str.length() == 0;
                            y2Var = y2Var2;
                            boolean zG2 = i0Var3.g(y2Var);
                            Object objU9 = i0Var3.U();
                            if (zG2 || objU9 == w0Var) {
                                objU9 = new in.swiggy.address.requestAddress.ui.d(y2Var, 6);
                                i0Var3.t0(objU9);
                            }
                            Function0 function20 = (Function0) objU9;
                            h1Var = h1Var4;
                            e.B(d0VarA, h1Var3, function12, str3, function19, z2, function11, function20, i0Var3, 48);
                            d0Var = d0VarA;
                            z = false;
                            h1Var3 = h1Var3;
                            i0Var3.s(false);
                            i0Var2 = i0Var3;
                            z0Var2 = z0Var3;
                        } else {
                            h1Var = h1Var4;
                            d0Var = d0VarA;
                            y2Var = y2Var2;
                            z = false;
                            if (!(s0Var instanceof r0)) {
                                throw defpackage.w.y(681628680, i0Var3, false);
                            }
                            i0Var3.j0(-343743487);
                            i0Var2 = i0Var3;
                            e.E(h1Var6, z0Var3, wVar, function10, function9, i0Var2, 6);
                            z0Var2 = z0Var3;
                            i0Var2.s(false);
                        }
                        if (str == null) {
                            i0Var2.j0(-343371147);
                        } else {
                            i0Var2.j0(-343371146);
                            e.H(y0Var4, z0Var2, h1Var, i0Var2, 384);
                        }
                        i0Var2.s(z);
                        i0Var2.s(true);
                        i0Var2.s(true);
                        Object value = h1Var5.getValue();
                        kotlin.jvm.functions.c cVar6 = cVar4;
                        boolean zG3 = i0Var2.g(cVar6);
                        Object objU10 = i0Var2.U();
                        if (zG3 || objU10 == w0Var) {
                            h1 h1Var7 = h1Var3;
                            snapshotStateList = snapshotStateList3;
                            ReferralSearchScreenViewKt$ReferralSearchScreenView$1$3$1 referralSearchScreenViewKt$ReferralSearchScreenView$1$3$1 = new ReferralSearchScreenViewKt$ReferralSearchScreenView$1$3$1(h1Var5, cVar6, snapshotStateList, h1Var7, null);
                            h1Var2 = h1Var5;
                            h1Var3 = h1Var7;
                            i0Var2.t0(referralSearchScreenViewKt$ReferralSearchScreenView$1$3$1);
                            objU10 = referralSearchScreenViewKt$ReferralSearchScreenView$1$3$1;
                        } else {
                            snapshotStateList = snapshotStateList3;
                            h1Var2 = h1Var5;
                        }
                        androidx.compose.runtime.j.g(i0Var2, value, (Function2) objU10);
                        boolean zG4 = i0Var2.g(d0Var) | i0Var2.g(y2Var);
                        kotlin.jvm.functions.c cVar7 = cVar5;
                        boolean zG5 = zG4 | i0Var2.g(cVar7);
                        Object objU11 = i0Var2.U();
                        if (zG5 || objU11 == w0Var) {
                            androidx.compose.foundation.lazy.d0 d0Var3 = d0Var;
                            ReferralSearchScreenViewKt$ReferralSearchScreenView$1$4$1 referralSearchScreenViewKt$ReferralSearchScreenView$1$4$1 = new ReferralSearchScreenViewKt$ReferralSearchScreenView$1$4$1(d0Var3, h1Var3, h1Var2, y2Var, cVar7, snapshotStateList2, snapshotStateList, null);
                            d0Var2 = d0Var3;
                            i0Var2.t0(referralSearchScreenViewKt$ReferralSearchScreenView$1$4$1);
                            objU11 = referralSearchScreenViewKt$ReferralSearchScreenView$1$4$1;
                        } else {
                            d0Var2 = d0Var;
                        }
                        androidx.compose.runtime.j.g(i0Var2, d0Var2, (Function2) objU11);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i4);
                    e.s(z0Var, wVar, i2, function1, cVar, function2, function3, function4, y0Var, function0, cVar2, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void t(float f2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1100862209);
        int i3 = (i0Var.d(f2) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.animation.core.h0 h0VarB = u1.b(u1.h(null, i0Var, 1), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1000.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1000, 0, androidx.compose.animation.core.a0.f2462a, 2), RepeatMode.Restart), null, i0Var, 4536, 8);
            List listJ = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(com.google.android.gms.dynamite.f.b0(i0Var).r0()), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.5f, com.google.android.gms.dynamite.f.b0(i0Var).r0(), 14)), new androidx.compose.ui.graphics.a0(com.google.android.gms.dynamite.f.b0(i0Var).r0()));
            androidx.compose.ui.graphics.m0 m0Var = new androidx.compose.ui.graphics.m0(0, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) & 4294967295L), null, listJ);
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "referral_loading_shimmer_item");
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            com.facebook.appevents.c.a(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, in.swiggy.android.dls.cardcontainer.f.f44051l, in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48), androidx.compose.foundation.layout.k.o(qVarD, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), androidx.compose.runtime.internal.g.d(1789612955, new in.swiggy.address.ui.editaddressV2.g(m0Var, f2), i0Var), i0Var, 384);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.mrocart.p(f2, i2, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:46:0x0117  */
    /* JADX WARN: Code duplicated, block: B:49:0x014e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0154  */
    /* JADX WARN: Code duplicated, block: B:53:0x015d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0169  */
    /* JADX WARN: Code duplicated, block: B:57:0x017d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0185  */
    /* JADX WARN: Code duplicated, block: B:61:0x018b  */
    /* JADX WARN: Code duplicated, block: B:62:0x018d  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:85:0x020e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0219  */
    /* JADX WARN: Code duplicated, block: B:91:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final void u(e1 e1Var, Function2 function2, Function1 function1, String str, boolean z, List list, androidx.compose.runtime.m mVar, int i2, int i3) {
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        String str2;
        y1 y1VarW;
        Object objU;
        androidx.compose.runtime.w0 w0Var;
        h1 h1Var;
        Function0 function0;
        String str3;
        int size;
        Iterator it;
        int i6;
        kotlin.coroutines.d dVar;
        boolean z4;
        Object next;
        int i7;
        String str4;
        String str5;
        boolean zI;
        Object objU2;
        e1Var.getClass();
        function2.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1854284073);
        int i8 = (i0Var.i(e1Var) ? 4 : 2) | i2 | (i0Var.i(function2) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        int i9 = i3 & 16;
        if (i9 == 0) {
            if ((i2 & 24576) == 0) {
                z2 = z;
                i8 |= i0Var.h(z2) ? 16384 : 8192;
            }
            if (i0Var.i(list)) {
                i4 = 131072;
            } else {
                i4 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i5 = i8 | i4;
            if ((74899 & i5) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var.Z(i5 & 1, z3)) {
                if (i9 != 0) {
                    z2 = false;
                }
                objU = i0Var.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var.t0(objU);
                }
                h1Var = (h1) objU;
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarJ = androidx.compose.animation.o.j(in.swiggy.android.composer.utils.a.d(nVar, "remainder_tab_view"), null, 3);
                i0Var.j0(1043118094);
                androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
                i0Var.s(false);
                d0Var.getClass();
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarJ, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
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
                str3 = e1Var.f38206i;
                if (str3 == null) {
                    str3 = "";
                }
                com.facebook.internal.x.f(str3, TextStyle.BODY2_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar, "referral_subtitle_test_tag"), 0, null, 0, false, null, false, i0Var, 432, 1008);
                i0Var = i0Var;
                n1.a(i0Var, n2.g(nVar, 20.0f));
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                i0Var.j0(-1598042559);
                if (list == null) {
                    i0Var.j0(-1291513720);
                    i0Var.s(false);
                    z4 = false;
                } else {
                    i0Var.j0(-1291513719);
                    it = list.iterator();
                    i6 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            dVar = null;
                            z4 = false;
                            i0Var.s(false);
                            break;
                        }
                        next = it.next();
                        i7 = i6 + 1;
                        if (i6 >= 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        in.swiggy.android.composer.feature.referral.data.e0 e0Var = (in.swiggy.android.composer.feature.referral.data.e0) next;
                        str4 = e1Var.f38203f;
                        if (str4 == null) {
                            str5 = "";
                        } else {
                            str5 = str4;
                        }
                        o(e0Var, function2, function1, str5, i0Var, i5 & 1008);
                        if (z2 && e1Var.a(i6, size, ((Boolean) h1Var.getValue()).booleanValue())) {
                            i0Var.j0(-989604725);
                            String str6 = e1Var.f38204g;
                            x(h1Var, str6 == null ? "" : str6, e1Var.r, str, i0Var, 3078, 0);
                            z4 = false;
                            i0Var.s(false);
                            i0Var.s(false);
                        } else {
                            i0Var.j0(-992348008);
                            i0Var.s(false);
                            h1Var = h1Var;
                            i6 = i7;
                        }
                    }
                    i0Var.s(z4);
                    i0Var.s(true);
                    Unit unit = Unit.f87273a;
                    zI = i0Var.i(e1Var);
                    objU2 = i0Var.U();
                    if (!zI || objU2 == w0Var) {
                        str2 = str;
                        objU2 = new RemainderTabViewKt$RemainderTabView$2$1(e1Var, str2, dVar);
                        i0Var.t0(objU2);
                    } else {
                        str2 = str;
                    }
                    androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
                }
                dVar = null;
                i0Var.s(z4);
                i0Var.s(true);
                Unit unit2 = Unit.f87273a;
                zI = i0Var.i(e1Var);
                objU2 = i0Var.U();
                if (zI) {
                    str2 = str;
                    objU2 = new RemainderTabViewKt$RemainderTabView$2$1(e1Var, str2, dVar);
                    i0Var.t0(objU2);
                } else {
                    str2 = str;
                    objU2 = new RemainderTabViewKt$RemainderTabView$2$1(e1Var, str2, dVar);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.j.g(i0Var, unit2, (Function2) objU2);
            } else {
                str2 = str;
                i0Var.c0();
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.c(e1Var, function2, function1, str2, z2, list, i2, i3);
            }
        }
        i8 |= 24576;
        z2 = z;
        if (i0Var.i(list)) {
            i4 = 131072;
        } else {
            i4 = Streams.DEFAULT_BUFFER_SIZE;
        }
        i5 = i8 | i4;
        if ((74899 & i5) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var.Z(i5 & 1, z3)) {
            if (i9 != 0) {
                z2 = false;
            }
            objU = i0Var.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1Var = (h1) objU;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ2 = androidx.compose.animation.o.j(in.swiggy.android.composer.utils.a.d(nVar2, "remainder_tab_view"), null, 3);
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var2 = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var2), 1043118094, z2Var2);
            i0Var.s(false);
            d0Var2.getClass();
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarJ2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            str3 = e1Var.f38206i;
            if (str3 == null) {
                str3 = "";
            }
            com.facebook.internal.x.f(str3, TextStyle.BODY2_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar2, "referral_subtitle_test_tag"), 0, null, 0, false, null, false, i0Var, 432, 1008);
            i0Var = i0Var;
            n1.a(i0Var, n2.g(nVar2, 20.0f));
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            i0Var.j0(-1598042559);
            if (list == null) {
                i0Var.j0(-1291513720);
                i0Var.s(false);
                z4 = false;
            } else {
                i0Var.j0(-1291513719);
                it = list.iterator();
                i6 = 0;
                while (true) {
                    if (it.hasNext()) {
                        dVar = null;
                        z4 = false;
                        i0Var.s(false);
                        break;
                    }
                    next = it.next();
                    i7 = i6 + 1;
                    if (i6 >= 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.composer.feature.referral.data.e0 e0Var2 = (in.swiggy.android.composer.feature.referral.data.e0) next;
                    str4 = e1Var.f38203f;
                    if (str4 == null) {
                        str5 = "";
                    } else {
                        str5 = str4;
                    }
                    o(e0Var2, function2, function1, str5, i0Var, i5 & 1008);
                    if (z2) {
                    }
                    i0Var.j0(-992348008);
                    i0Var.s(false);
                    h1Var = h1Var;
                    i6 = i7;
                }
                i0Var.s(z4);
                i0Var.s(true);
                Unit unit3 = Unit.f87273a;
                zI = i0Var.i(e1Var);
                objU2 = i0Var.U();
                if (zI) {
                    str2 = str;
                    objU2 = new RemainderTabViewKt$RemainderTabView$2$1(e1Var, str2, dVar);
                    i0Var.t0(objU2);
                } else {
                    str2 = str;
                    objU2 = new RemainderTabViewKt$RemainderTabView$2$1(e1Var, str2, dVar);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.j.g(i0Var, unit3, (Function2) objU2);
            }
            dVar = null;
            i0Var.s(z4);
            i0Var.s(true);
            Unit unit4 = Unit.f87273a;
            zI = i0Var.i(e1Var);
            objU2 = i0Var.U();
            if (zI) {
                str2 = str;
                objU2 = new RemainderTabViewKt$RemainderTabView$2$1(e1Var, str2, dVar);
                i0Var.t0(objU2);
            } else {
                str2 = str;
                objU2 = new RemainderTabViewKt$RemainderTabView$2$1(e1Var, str2, dVar);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit4, (Function2) objU2);
        } else {
            str2 = str;
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.c(e1Var, function2, function1, str2, z2, list, i2, i3);
        }
    }

    public static final void v(h1 h1Var, androidx.compose.ui.q qVar, h1 h1Var2, h1 h1Var3, String str, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        h1Var.getClass();
        h1Var3.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1431860110);
        int i3 = i2 | (i0Var.g(h1Var) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16) | (i0Var.g(h1Var2) ? 256 : 128) | (i0Var.g(h1Var3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(str) ? 16384 : 8192) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            androidx.compose.ui.q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.e(in.swiggy.android.composer.utils.a.d(qVar, "search_bar_view"), 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(androidx.compose.foundation.layout.k.o(qVarJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 50.0f), androidx.compose.foundation.shape.g.b(12.0f));
            long jQ1 = com.google.android.gms.dynamite.f.b0(i0Var).Q1();
            androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, jQ1, u0Var);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, k0Var);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.widget.list.label.di.a.f74607c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_left_16dp);
                in.swiggy.android.widget.list.label.di.a.f74607c = bVar;
            }
            in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD4 = in.swiggy.android.composer.utils.a.d(nVar, "back_button_icon_view");
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarD4, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            boolean z = (i3 & 458752) == 131072;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(9, function0);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, androidx.compose.foundation.p.k(qVarO, false, null, null, null, (Function0) objU, 15), IconColor.TEXT_COLOR_HIGH_EMPHASIS, false, i0Var, 3120, 16);
            a(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.c(in.swiggy.android.composer.utils.a.d(nVar, "search_edit_text_view").then(new r1(1.0f, true)), 1.0f)), com.google.android.gms.dynamite.f.b0(i0Var).Q1(), u0Var), Intrinsics.e(h1Var.getValue(), q0.f38580a) ? h1Var2 : h1Var3, str == null ? "" : str, new b1(com.google.android.gms.dynamite.f.b0(i0Var).B(), 0L, null, com.google.android.gms.dynamite.f.q0(i0Var).f44744m.f8379a.f8635d, null, 0L, 0L, null, null, 0, 0L, null, null, 0, 16777206), (s0) h1Var.getValue(), i0Var, 0);
            in.swiggy.android.dls.icon.compose.b bVar3 = in.swiggy.android.listingkit.e.b;
            if (bVar3 == null) {
                bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_search_20dp);
                in.swiggy.android.listingkit.e.b = bVar3;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, null, com.swiggy.gandalf.widgets.v2.h.j(i0Var, in.swiggy.android.composer.utils.a.d(nVar, "search_icon_view"), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var, 3120, 16);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.f(h1Var, qVar, h1Var2, h1Var3, str, function0, i2, 5);
        }
    }

    public static final void w(a1 a1Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1181335456);
        int i3 = (i0Var.i(a1Var) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "secondary_link_btn_widget");
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            com.google.accompanist.flowlayout.c.b(n2.e(androidx.compose.foundation.layout.k.o(qVarD, 30.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 2), 1.0f), null, MainAxisAlignment.Center, null, null, androidx.compose.runtime.internal.g.d(1442516186, new o0(a1Var, function0), i0Var), i0Var, 12583296);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(a1Var);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new SecondaryLinkBtnWidgetKt$SecondaryLinkBtnWidget$3$1(a1Var, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o0(a1Var, function0, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:74:0x0103  */
    /* JADX WARN: Code duplicated, block: B:76:0x0161  */
    /* JADX WARN: Code duplicated, block: B:79:0x016c  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void x(h1 h1Var, String str, Function2 function2, String str2, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        Function2 function3;
        int i5;
        String str3;
        int i6;
        int i7;
        boolean z;
        Function2 function4;
        String str4;
        y1 y1VarW;
        androidx.compose.runtime.w0 w0Var;
        String str5;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objU;
        Function0 function0;
        Object objU2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-973389143);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(h1Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(str) ? 32 : 16;
        }
        int i8 = i3 & 4;
        if (i8 == 0) {
            if ((i2 & 384) == 0) {
                function3 = function2;
                i4 |= i0Var.i(function3) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    str3 = str2;
                    if (i0Var.g(str3)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = 1;
                if ((i4 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    w0Var = androidx.compose.runtime.l.f6605a;
                    if (i8 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = new yf(12);
                            i0Var.t0(objU2);
                        }
                        function4 = (Function2) objU2;
                    } else {
                        function4 = function3;
                    }
                    if (i5 != 0) {
                        str5 = "";
                    } else {
                        str5 = str3;
                    }
                    IntrinsicSize intrinsicSize = IntrinsicSize.Max;
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarI = n1.i(nVar, intrinsicSize);
                    if ((i4 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i4 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z6 = z2 | z3;
                    if ((i4 & 7168) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z6 | z4;
                    objU = i0Var.U();
                    if (z5 || objU == w0Var) {
                        objU = new t(i7, h1Var, function4, str5);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarI, false, null, null, null, (Function0) objU, 15);
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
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
                    com.facebook.internal.x.f(str, TextStyle.BODY2_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar, "referral_see_more"), 0, null, 0, false, null, false, i0Var, ((i4 >> 3) & 14) | 432, 1008);
                    i0Var = i0Var;
                    d(n2.e(nVar, 1.0f), false, 0L, i0Var, 6, 6);
                    com.swiggy.gandalf.widgets.v2.h.D(nVar, 20.0f, i0Var, true);
                    str4 = str5;
                } else {
                    i0Var.c0();
                    function4 = function3;
                    str4 = str3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new q1(h1Var, str, function4, str4, i2, i3, 6);
                }
            }
            i4 |= 3072;
            str3 = str2;
            i7 = 1;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i8 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new yf(12);
                        i0Var.t0(objU2);
                    }
                    function4 = (Function2) objU2;
                } else {
                    function4 = function3;
                }
                if (i5 != 0) {
                    str5 = "";
                } else {
                    str5 = str3;
                }
                IntrinsicSize intrinsicSize2 = IntrinsicSize.Max;
                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarI2 = n1.i(nVar2, intrinsicSize2);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i4 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z7 = z2 | z3;
                if ((i4 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z7 | z4;
                objU = i0Var.U();
                if (z5) {
                    objU = new t(i7, h1Var, function4, str5);
                    i0Var.t0(objU);
                } else {
                    objU = new t(i7, h1Var, function4, str5);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarK2 = androidx.compose.foundation.p.k(qVarI2, false, null, null, null, (Function0) objU, 15);
                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK2);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                com.facebook.internal.x.f(str, TextStyle.BODY2_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar2, "referral_see_more"), 0, null, 0, false, null, false, i0Var, ((i4 >> 3) & 14) | 432, 1008);
                i0Var = i0Var;
                d(n2.e(nVar2, 1.0f), false, 0L, i0Var, 6, 6);
                com.swiggy.gandalf.widgets.v2.h.D(nVar2, 20.0f, i0Var, true);
                str4 = str5;
            } else {
                i0Var.c0();
                function4 = function3;
                str4 = str3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new q1(h1Var, str, function4, str4, i2, i3, 6);
            }
        }
        i4 |= 384;
        function3 = function2;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                str3 = str2;
                if (i0Var.g(str3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = 1;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                w0Var = androidx.compose.runtime.l.f6605a;
                if (i8 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new yf(12);
                        i0Var.t0(objU2);
                    }
                    function4 = (Function2) objU2;
                } else {
                    function4 = function3;
                }
                if (i5 != 0) {
                    str5 = "";
                } else {
                    str5 = str3;
                }
                IntrinsicSize intrinsicSize3 = IntrinsicSize.Max;
                androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarI3 = n1.i(nVar3, intrinsicSize3);
                if ((i4 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i4 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z8 = z2 | z3;
                if ((i4 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z8 | z4;
                objU = i0Var.U();
                if (z5) {
                    objU = new t(i7, h1Var, function4, str5);
                    i0Var.t0(objU);
                } else {
                    objU = new t(i7, h1Var, function4, str5);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarK3 = androidx.compose.foundation.p.k(qVarI3, false, null, null, null, (Function0) objU, 15);
                androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK3);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA3, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                com.facebook.internal.x.f(str, TextStyle.BODY2_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar3, "referral_see_more"), 0, null, 0, false, null, false, i0Var, ((i4 >> 3) & 14) | 432, 1008);
                i0Var = i0Var;
                d(n2.e(nVar3, 1.0f), false, 0L, i0Var, 6, 6);
                com.swiggy.gandalf.widgets.v2.h.D(nVar3, 20.0f, i0Var, true);
                str4 = str5;
            } else {
                i0Var.c0();
                function4 = function3;
                str4 = str3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new q1(h1Var, str, function4, str4, i2, i3, 6);
            }
        }
        i4 |= 3072;
        str3 = str2;
        i7 = 1;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            w0Var = androidx.compose.runtime.l.f6605a;
            if (i8 != 0) {
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new yf(12);
                    i0Var.t0(objU2);
                }
                function4 = (Function2) objU2;
            } else {
                function4 = function3;
            }
            if (i5 != 0) {
                str5 = "";
            } else {
                str5 = str3;
            }
            IntrinsicSize intrinsicSize4 = IntrinsicSize.Max;
            androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI4 = n1.i(nVar4, intrinsicSize4);
            if ((i4 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i4 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z9 = z2 | z3;
            if ((i4 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z9 | z4;
            objU = i0Var.U();
            if (z5) {
                objU = new t(i7, h1Var, function4, str5);
                i0Var.t0(objU);
            } else {
                objU = new t(i7, h1Var, function4, str5);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarK4 = androidx.compose.foundation.p.k(qVarI4, false, null, null, null, (Function0) objU, 15);
            androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarK4);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA4, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.f(str, TextStyle.BODY2_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar4, "referral_see_more"), 0, null, 0, false, null, false, i0Var, ((i4 >> 3) & 14) | 432, 1008);
            i0Var = i0Var;
            d(n2.e(nVar4, 1.0f), false, 0L, i0Var, 6, 6);
            com.swiggy.gandalf.widgets.v2.h.D(nVar4, 20.0f, i0Var, true);
            str4 = str5;
        } else {
            i0Var.c0();
            function4 = function3;
            str4 = str3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(h1Var, str, function4, str4, i2, i3, 6);
        }
    }

    public static final void y(Function0 function0, String str, Function2 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(647292597);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function2) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            IntrinsicSize intrinsicSize = IntrinsicSize.Max;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = n1.i(nVar, intrinsicSize);
            boolean z = ((i3 & 896) == 256) | ((i3 & 14) == 4);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.commonapp.search.compose.result.r(28, function0, function2);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarI, false, null, null, null, (Function0) objU, 15);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String str2 = str == null ? "" : str;
            com.facebook.internal.x.f(str2, TextStyle.BODY2_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar, "referral_see_more"), 0, null, 0, false, null, false, i0Var, 432, 1008);
            d(n2.e(nVar, 1.0f), false, 0L, i0Var, 6, 6);
            com.swiggy.gandalf.widgets.v2.h.D(nVar, 20.0f, i0Var, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je((Object) function0, (Object) str, (Object) function2, i2, 4);
        }
    }

    public static final void z(Function1 function1, String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function1 function2;
        int i4;
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(596835470);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.i(function1) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        int i5 = i3;
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.composer.utils.a.d(nVar, "all_contact_swiggy_error_view"), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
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
            androidx.compose.ui.q qVarD2 = in.swiggy.android.composer.utils.a.d(nVar, "all_contact_swiggy_error_emoji");
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.all_contacts_emoji, i0Var, 0), null, n2.o(androidx.compose.foundation.layout.k.o(qVarD2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 56.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            androidx.compose.ui.q qVarE = n2.e(in.swiggy.android.composer.utils.a.d(nVar, "all_contact_swiggy_error_title"), 1.0f);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            i0Var = i0Var;
            com.facebook.internal.x.f(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.all_of_your_contacts_are_using_swiggy), TextStyle.SUBHEADER1_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 976);
            androidx.compose.ui.q qVarE2 = n2.e(in.swiggy.android.composer.utils.a.d(nVar, "all_contact_swiggy_error_subtitle"), 1.0f);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var3.getClass();
            i4 = 0;
            com.facebook.internal.x.f(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.share_in_a_group_txt), TextStyle.BODY2_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 976);
            in.swiggy.android.dls.icon.compose.b bVar = com.google.android.play.core.splitinstall.o.f22830d;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_share_16dp);
                com.google.android.play.core.splitinstall.o.f22830d = bVar;
            }
            in.swiggy.android.dls.compose.superbutton.s sVar = new in.swiggy.android.dls.compose.superbutton.s(new in.swiggy.android.dls.compose.superbutton.t(bVar, IconColor.COLOR_BACKGROUND_PRIMARY, "Share"));
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.share_txt);
            boolean z = ((i5 & 112) == 32) | ((i5 & 14) == 4);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                function2 = function1;
                objU = new a(function2, str, 0);
                i0Var.t0(objU);
            } else {
                function2 = function1;
            }
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(in.swiggy.android.dls.compose.superbutton.n.f44511e, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, sVar, buttonElevationConfig, strA, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU, 1792), androidx.compose.foundation.layout.k.o(in.swiggy.android.composer.utils.a.d(nVar, "all_contact_swiggy_error_button"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 57.0f, 7), null, null, null, null, i0Var, 0, 60);
            i0Var.s(true);
        } else {
            function2 = function1;
            i4 = 0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(function2, str, i2, i4);
        }
    }
}
