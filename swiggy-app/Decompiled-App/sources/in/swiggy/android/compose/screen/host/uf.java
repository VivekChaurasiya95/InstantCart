package in.swiggy.android.compose.screen.host;

import android.view.View;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class uf {
    public static final void a(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(502410755);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 96.0f);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD, function5, 1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(8.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(2.0f, androidx.compose.foundation.layout.n2.o(nVar, 16.0f), i0Var, 468356887);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jR0 = wVar.r0();
            androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarI, jR0, u0Var), i0Var, 0);
            kc.i(176.0f, 16.0f, i0Var, 54);
            kc.i(130.0f, 16.0f, i0Var, 54);
            kc.i(184.0f, 12.0f, i0Var, 54);
            i0Var.s(true);
            androidx.compose.ui.q qVarI2 = com.swiggy.gandalf.widgets.v2.h.i(16.0f, androidx.compose.foundation.layout.n2.o(nVar, 96.0f), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarI2, wVar2.r0(), u0Var), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.f(i2, 27);
        }
    }

    public static final void b(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1612041866);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(qVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 16.0f, 46.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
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
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.compose.menu.c.menu_search_no_results, new Object[]{str}, i0Var), TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(str, qVar, i2, 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:128:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:134:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:137:0x0407  */
    /* JADX WARN: Code duplicated, block: B:138:0x0409  */
    /* JADX WARN: Code duplicated, block: B:140:0x040c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0434  */
    /* JADX WARN: Code duplicated, block: B:146:0x0450  */
    /* JADX WARN: Code duplicated, block: B:147:0x0452  */
    /* JADX WARN: Code duplicated, block: B:153:0x0460  */
    /* JADX WARN: Code duplicated, block: B:156:0x048c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0494  */
    /* JADX WARN: Code duplicated, block: B:160:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:162:0x052d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0533  */
    /* JADX WARN: Code duplicated, block: B:168:0x0581  */
    /* JADX WARN: Code duplicated, block: B:171:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:174:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:175:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:181:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:184:0x0622  */
    /* JADX WARN: Code duplicated, block: B:186:0x0628  */
    /* JADX WARN: Code duplicated, block: B:190:0x0646  */
    /* JADX WARN: Code duplicated, block: B:193:0x0664  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(vf vfVar, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function0 function4, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function1 function5;
        Function0 function6;
        int i4;
        androidx.compose.runtime.w0 w0Var;
        Object[] objArr;
        Object objU;
        boolean z;
        View view;
        androidx.compose.ui.n nVar;
        Function0 function7;
        androidx.compose.ui.g gVar;
        Function2 function8;
        Function2 function9;
        Function1 function10;
        Function2 function11;
        Function2 function12;
        boolean z2;
        boolean zG;
        Object objU2;
        boolean z3;
        boolean z4;
        Object objU3;
        in.swiggy.android.dls.icon.compose.b bVar;
        boolean zG2;
        Object objU4;
        boolean z5;
        boolean z6;
        Object objU5;
        Function0 function13;
        vfVar.getClass();
        String str = vfVar.b;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-504441812);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(vfVar) : i0Var.i(vfVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            Object objU6 = i0Var.U();
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU6 == w0Var2) {
                objU6 = defpackage.w.d(i0Var);
            }
            androidx.compose.ui.focus.r rVar = (androidx.compose.ui.focus.r) objU6;
            androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var.k(androidx.compose.ui.platform.i1.f8067i);
            androidx.compose.ui.platform.f2 f2Var = (androidx.compose.ui.platform.f2) i0Var.k(androidx.compose.ui.platform.i1.q);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            View view2 = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            in.swiggy.android.dls.compose.theme.j0 j0Var = (in.swiggy.android.dls.compose.theme.j0) i0Var.k(in.swiggy.android.dls.compose.theme.k0.f44780a);
            int i5 = i3;
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_voice_search_content_description);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_toolbar_back_content_description);
            String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_action_go_to_search);
            String strA4 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_mic_content_description);
            String strA5 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_search_clear_content_description);
            String strA6 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.menu.c.menu_search_icon_content_description);
            Object objU7 = i0Var.U();
            if (objU7 == w0Var2) {
                int length = str.length();
                long jE = com.facebook.appevents.j.e(length, length);
                i4 = 4;
                objU7 = androidx.compose.runtime.t.p(new androidx.compose.ui.text.input.y(4, str, jE));
                i0Var.t0(objU7);
            } else {
                i4 = 4;
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU7;
            int i6 = i5 & 14;
            boolean z7 = i6 == i4 || ((i5 & 8) != 0 && i0Var.i(vfVar));
            Object objU8 = i0Var.U();
            if (z7 || objU8 == w0Var2) {
                objU8 = new MenuSearchUiKt$MenuSearchHeader$1$1(vfVar, h1Var, null);
                i0Var.t0(objU8);
            }
            androidx.compose.runtime.j.g(i0Var, str, (Function2) objU8);
            Boolean boolValueOf = Boolean.valueOf(vfVar.f35810a);
            Boolean boolValueOf2 = Boolean.valueOf(vfVar.f35813e);
            boolean zG3 = (i6 == 4 || ((i5 & 8) != 0 && i0Var.i(vfVar))) | i0Var.g(f2Var);
            Object objU9 = i0Var.U();
            if (zG3 || objU9 == w0Var2) {
                objU9 = new MenuSearchUiKt$MenuSearchHeader$2$1(vfVar, rVar, f2Var, null);
                i0Var.t0(objU9);
            }
            androidx.compose.runtime.j.i(boolValueOf, boolValueOf2, (Function2) objU9, i0Var);
            boolean zI = i0Var.i(jVar) | i0Var.g(f2Var) | i0Var.i(lifecycleOwner);
            Object objU10 = i0Var.U();
            if (zI || objU10 == w0Var2) {
                objU10 = new g(8, lifecycleOwner, jVar, f2Var);
                i0Var.t0(objU10);
            }
            androidx.compose.runtime.j.c(lifecycleOwner, jVar, f2Var, (Function1) objU10, i0Var);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar2, 1.0f);
            long jQ1 = com.google.android.gms.dynamite.f.b0(i0Var).Q1();
            androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarE, jQ1, u0Var), 16.0f, 52.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, j0Var.f44774d))), in.swiggy.android.dls.compose.theme.a.r0, u0Var), 56.0f);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function14 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function14);
            } else {
                i0Var.w0();
            }
            Function2 function15 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function15);
            Function2 function16 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function16);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function17 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function17);
            Function1 function18 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function18);
            Function2 function19 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function19);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.c(androidx.compose.foundation.layout.n2.s(nVar2, 44.0f), 1.0f), "toolbar_action_icon");
            boolean zG4 = i0Var.g(strA2);
            Object objU11 = i0Var.U();
            if (zG4 || objU11 == w0Var2) {
                objU11 = new s3(strA2, 12);
                i0Var.t0(objU11);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarJ, false, (Function1) objU11);
            boolean zI2 = i0Var.i(view2) | ((i5 & 112) == 32);
            Object objU12 = i0Var.U();
            if (zI2 || objU12 == w0Var2) {
                objU12 = new t8(8, view2, function0);
                i0Var.t0(objU12);
            }
            androidx.compose.ui.q qVarF = in.swiggy.android.widget.compose.kit.e.f(qVarB, null, strA3, (Function0) objU12);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarF);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function14);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function15);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function16);
            androidx.activity.a.u(iHashCode2, i0Var, function17, i0Var, function18);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function19);
            androidx.compose.material.k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_chevron_left_16dp, i0Var, 0), null, null, com.google.android.gms.dynamite.f.b0(i0Var).j(), i0Var, 56, 4);
            i0Var.s(true);
            androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) h1Var.getValue();
            androidx.compose.ui.q qVarC = androidx.compose.ui.focus.t.c(new androidx.compose.foundation.layout.r1(1.0f, true), rVar);
            androidx.compose.ui.text.b1 b1VarB = androidx.compose.ui.text.b1.b(androidx.compose.ui.text.android.k.f(TextStyleV2.BODY1_NEUTRAL_REGULAR, i0Var), com.google.android.gms.dynamite.f.b0(i0Var).j(), 0L, null, null, 0L, 0, 0L, null, null, 16777214);
            androidx.compose.ui.graphics.b1 b1Var = new androidx.compose.ui.graphics.b1(com.google.android.gms.dynamite.f.b0(i0Var).I());
            androidx.compose.foundation.text.h1 h1Var2 = new androidx.compose.foundation.text.h1(2, 0, 3, 116);
            boolean zI3 = i0Var.i(jVar) | ((57344 & i5) == 16384) | i0Var.g(f2Var);
            Object objU13 = i0Var.U();
            if (zI3) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU13 == w0Var) {
                }
                androidx.compose.foundation.text.g1 g1Var = new androidx.compose.foundation.text.g1((Function1) null, (Function1) null, (Function1) null, (Function1) objU13, (Function1) null, 47);
                if ((i5 & 896) == 256) {
                    objArr = true;
                } else {
                    objArr = false;
                }
                objU = i0Var.U();
                if (!objArr == true || objU == w0Var) {
                    function5 = function1;
                    objU = new o3(function5, h1Var, 1);
                    i0Var.t0(objU);
                } else {
                    function5 = function1;
                }
                androidx.compose.foundation.text.k.a(yVar, (Function1) objU, qVarC, false, b1VarB, h1Var2, g1Var, true, 0, 0, null, null, null, b1Var, androidx.compose.runtime.internal.g.d(1346540907, new m0(vfVar, 7), i0Var), i0Var, 102236160, 196608, 15896);
                i0Var = i0Var;
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i0Var.j0(1853507896);
                    nVar = nVar2;
                    androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.c(androidx.compose.foundation.layout.n2.s(nVar, 52.0f), 1.0f), "search_query_clear_icon");
                    zG2 = i0Var.g(strA5);
                    objU4 = i0Var.U();
                    if (zG2 || objU4 == w0Var) {
                        objU4 = new s3(strA5, 10);
                        i0Var.t0(objU4);
                    }
                    androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarJ2, false, (Function1) objU4);
                    view = view2;
                    boolean zI4 = i0Var.i(view);
                    if ((i5 & 7168) == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = zI4 | z5;
                    objU5 = i0Var.U();
                    if (z6 || objU5 == w0Var) {
                        objU5 = new t8(6, view, function2);
                        i0Var.t0(objU5);
                    }
                    androidx.compose.ui.q qVarC2 = in.swiggy.android.widget.compose.kit.e.c(qVarB2, (Function0) objU5);
                    androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, false);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarC2);
                    i0Var.n0();
                    if (i0Var.S) {
                        function13 = function14;
                        i0Var.l(function13);
                    } else {
                        function13 = function14;
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, function15);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function16);
                    androidx.activity.a.u(iHashCode3, i0Var, function17, i0Var, function18);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function19);
                    function7 = function13;
                    androidx.compose.material.k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_cancel_20dp, i0Var, 0), null, null, com.google.android.gms.dynamite.f.b0(i0Var).j(), i0Var, 56, 4);
                    i0Var.s(true);
                    i0Var.s(false);
                    function12 = function15;
                    function11 = function16;
                    function9 = function17;
                    function10 = function18;
                    function8 = function19;
                    gVar = gVar2;
                    z2 = true;
                } else {
                    view = view2;
                    nVar = nVar2;
                    function7 = function14;
                    i0Var.j0(1854365945);
                    androidx.compose.ui.q qVarC3 = androidx.compose.foundation.layout.n2.c(androidx.compose.foundation.layout.n2.s(nVar, 44.0f), 1.0f);
                    androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar2, false);
                    int iHashCode4 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarC3);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function7);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD3, function15);
                    androidx.compose.runtime.j.r(i0Var, kVarM4, function16);
                    androidx.activity.a.u(iHashCode4, i0Var, function17, i0Var, function18);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function19);
                    gVar = gVar2;
                    function8 = function19;
                    function9 = function17;
                    function10 = function18;
                    function11 = function16;
                    function12 = function15;
                    androidx.compose.material.k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_search_20dp, i0Var, 0), strA6, null, com.google.android.gms.dynamite.f.b0(i0Var).f(), i0Var, 8, 4);
                    z2 = true;
                    i0Var.s(true);
                    i0Var.s(false);
                }
                if (vfVar.f35812d) {
                    i0Var.j0(1855059880);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, z2 ? 1 : 0, androidx.compose.foundation.layout.n2.c(androidx.compose.foundation.layout.n2.s(nVar, 1.0f), 1.0f)), com.google.android.gms.dynamite.f.b0(i0Var).X1(), u0Var), i0Var, 0);
                    androidx.compose.ui.q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.c(androidx.compose.foundation.layout.n2.s(nVar, 44.0f), 1.0f), "microphone_icon");
                    zG = i0Var.g(strA4);
                    objU2 = i0Var.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new s3(strA4, 11);
                        i0Var.t0(objU2);
                    }
                    androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVarJ3, false, (Function1) objU2);
                    boolean zI5 = i0Var.i(view);
                    if ((i5 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zI5 | z3;
                    objU3 = i0Var.U();
                    if (!z4 || objU3 == w0Var) {
                        function6 = function4;
                        objU3 = new t8(7, view, function6);
                        i0Var.t0(objU3);
                    } else {
                        function6 = function4;
                    }
                    androidx.compose.ui.q qVarF2 = in.swiggy.android.widget.compose.kit.e.f(qVarB3, null, strA, (Function0) objU3);
                    androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode5 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarF2);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function7);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD4, function12);
                    androidx.compose.runtime.j.r(i0Var, kVarM5, function11);
                    androidx.activity.a.u(iHashCode5, i0Var, function9, i0Var, function10);
                    androidx.compose.runtime.j.r(i0Var, qVarD5, function8);
                    bVar = org.slf4j.helpers.g.f90834d;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_mic_20dp);
                        org.slf4j.helpers.g.f90834d = bVar;
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, null, IconColor.COLOR_PRIMARY, false, i0Var, 3120, 20);
                    z2 = true;
                    i0Var.s(true);
                } else {
                    function6 = function4;
                    i0Var.j0(1837814394);
                }
                i0Var.s(false);
                i0Var.s(z2);
            }
            objU13 = new g(9, function3, jVar, f2Var);
            i0Var.t0(objU13);
            androidx.compose.foundation.text.g1 g1Var2 = new androidx.compose.foundation.text.g1((Function1) null, (Function1) null, (Function1) null, (Function1) objU13, (Function1) null, 47);
            if ((i5 & 896) == 256) {
                objArr = true;
            } else {
                objArr = false;
            }
            objU = i0Var.U();
            if (objArr == true) {
                function5 = function1;
                objU = new o3(function5, h1Var, 1);
                i0Var.t0(objU);
            } else {
                function5 = function1;
                objU = new o3(function5, h1Var, 1);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.text.k.a(yVar, (Function1) objU, qVarC, false, b1VarB, h1Var2, g1Var2, true, 0, 0, null, null, null, b1Var, androidx.compose.runtime.internal.g.d(1346540907, new m0(vfVar, 7), i0Var), i0Var, 102236160, 196608, 15896);
            i0Var = i0Var;
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i0Var.j0(1853507896);
                nVar = nVar2;
                androidx.compose.ui.q qVarJ4 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.c(androidx.compose.foundation.layout.n2.s(nVar, 52.0f), 1.0f), "search_query_clear_icon");
                zG2 = i0Var.g(strA5);
                objU4 = i0Var.U();
                if (zG2) {
                    objU4 = new s3(strA5, 10);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new s3(strA5, 10);
                    i0Var.t0(objU4);
                }
                androidx.compose.ui.q qVarB4 = androidx.compose.ui.semantics.r.b(qVarJ4, false, (Function1) objU4);
                view = view2;
                boolean zI6 = i0Var.i(view);
                if ((i5 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zI6 | z5;
                objU5 = i0Var.U();
                if (z6) {
                    objU5 = new t8(6, view, function2);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new t8(6, view, function2);
                    i0Var.t0(objU5);
                }
                androidx.compose.ui.q qVarC4 = in.swiggy.android.widget.compose.kit.e.c(qVarB4, (Function0) objU5);
                androidx.compose.ui.layout.z0 z0VarD5 = androidx.compose.foundation.layout.r.d(gVar2, false);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarC4);
                i0Var.n0();
                if (i0Var.S) {
                    function13 = function14;
                    i0Var.l(function13);
                } else {
                    function13 = function14;
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD5, function15);
                androidx.compose.runtime.j.r(i0Var, kVarM6, function16);
                androidx.activity.a.u(iHashCode6, i0Var, function17, i0Var, function18);
                androidx.compose.runtime.j.r(i0Var, qVarD6, function19);
                function7 = function13;
                androidx.compose.material.k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_cancel_20dp, i0Var, 0), null, null, com.google.android.gms.dynamite.f.b0(i0Var).j(), i0Var, 56, 4);
                i0Var.s(true);
                i0Var.s(false);
                function12 = function15;
                function11 = function16;
                function9 = function17;
                function10 = function18;
                function8 = function19;
                gVar = gVar2;
                z2 = true;
            } else {
                view = view2;
                nVar = nVar2;
                function7 = function14;
                i0Var.j0(1854365945);
                androidx.compose.ui.q qVarC5 = androidx.compose.foundation.layout.n2.c(androidx.compose.foundation.layout.n2.s(nVar, 44.0f), 1.0f);
                androidx.compose.ui.layout.z0 z0VarD6 = androidx.compose.foundation.layout.r.d(gVar2, false);
                int iHashCode7 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarC5);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function7);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD6, function15);
                androidx.compose.runtime.j.r(i0Var, kVarM7, function16);
                androidx.activity.a.u(iHashCode7, i0Var, function17, i0Var, function18);
                androidx.compose.runtime.j.r(i0Var, qVarD7, function19);
                gVar = gVar2;
                function8 = function19;
                function9 = function17;
                function10 = function18;
                function11 = function16;
                function12 = function15;
                androidx.compose.material.k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_search_20dp, i0Var, 0), strA6, null, com.google.android.gms.dynamite.f.b0(i0Var).f(), i0Var, 8, 4);
                z2 = true;
                i0Var.s(true);
                i0Var.s(false);
            }
            if (vfVar.f35812d) {
                i0Var.j0(1855059880);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, z2 ? 1 : 0, androidx.compose.foundation.layout.n2.c(androidx.compose.foundation.layout.n2.s(nVar, 1.0f), 1.0f)), com.google.android.gms.dynamite.f.b0(i0Var).X1(), u0Var), i0Var, 0);
                androidx.compose.ui.q qVarJ5 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.c(androidx.compose.foundation.layout.n2.s(nVar, 44.0f), 1.0f), "microphone_icon");
                zG = i0Var.g(strA4);
                objU2 = i0Var.U();
                if (zG) {
                    objU2 = new s3(strA4, 11);
                    i0Var.t0(objU2);
                } else {
                    objU2 = new s3(strA4, 11);
                    i0Var.t0(objU2);
                }
                androidx.compose.ui.q qVarB5 = androidx.compose.ui.semantics.r.b(qVarJ5, false, (Function1) objU2);
                boolean zI7 = i0Var.i(view);
                if ((i5 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zI7 | z3;
                objU3 = i0Var.U();
                if (z4) {
                    function6 = function4;
                    objU3 = new t8(7, view, function6);
                    i0Var.t0(objU3);
                } else {
                    function6 = function4;
                    objU3 = new t8(7, view, function6);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.q qVarF3 = in.swiggy.android.widget.compose.kit.e.f(qVarB5, null, strA, (Function0) objU3);
                androidx.compose.ui.layout.z0 z0VarD7 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode8 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
                androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarF3);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function7);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD7, function12);
                androidx.compose.runtime.j.r(i0Var, kVarM8, function11);
                androidx.activity.a.u(iHashCode8, i0Var, function9, i0Var, function10);
                androidx.compose.runtime.j.r(i0Var, qVarD8, function8);
                bVar = org.slf4j.helpers.g.f90834d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_mic_20dp);
                    org.slf4j.helpers.g.f90834d = bVar;
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, null, IconColor.COLOR_PRIMARY, false, i0Var, 3120, 20);
                z2 = true;
                i0Var.s(true);
            } else {
                function6 = function4;
                i0Var.j0(1837814394);
            }
            i0Var.s(false);
            i0Var.s(z2);
        } else {
            function5 = function1;
            function6 = function4;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.b3(vfVar, function0, function5, function2, function3, function6, i2, 7);
        }
    }

    public static final void d(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-215270964);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.platform.f2 f2Var = (androidx.compose.ui.platform.f2) i0Var.k(androidx.compose.ui.platform.i1.q);
            androidx.compose.animation.core.h0 h0VarB = androidx.compose.animation.core.u1.b(androidx.compose.animation.core.u1.h("menu_search_shimmer", i0Var, 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1000, 0, androidx.compose.animation.core.a0.f2464d, 2), RepeatMode.Restart), "menu_search_shimmer_progress", i0Var, 29112, 0);
            androidx.compose.ui.q qVarThen = qVar.then(androidx.compose.foundation.layout.n2.f3607c);
            i0Var.j0(468356887);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarThen, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 16.0f, 32.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            boolean zG = i0Var.g(h0VarB);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new r6(h0VarB, 5);
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jQ1 = wVar2.Q1();
            qVarO.getClass();
            function0.getClass();
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.h.b(androidx.compose.ui.graphics.i0.h(qVarO, new a8(25)), new jc(jQ1, function0));
            boolean zG2 = i0Var.g(f2Var);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new me(f2Var, 1);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarB, f2Var, (PointerInputEventHandler) objU2);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new le(4);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(qVarA, (Function1) objU3);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(36.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA2);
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
            i0Var.j0(365580380);
            for (int i4 = 0; i4 < 2; i4++) {
                a(i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p4(qVar, i2, 2);
        }
    }

    public static final void e(vf vfVar, kotlinx.collections.immutable.b bVar, List list, pb pbVar, in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar, in.swiggy.android.widget.compose.kit.h0 h0Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        vf vfVar2;
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        Object menuSearchUiKt$MenuSearchPage$2$4$1;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.ui.n nVar;
        vfVar.getClass();
        bVar.getClass();
        list.getClass();
        h0Var.getClass();
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-200054000);
        int i3 = i2 | (i0Var3.g(vfVar) ? 4 : 2) | (i0Var3.g(bVar) ? 32 : 16) | (i0Var3.i(list) ? 256 : 128) | (i0Var3.i(pbVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var3.i(aVar) ? 16384 : 8192) | (i0Var3.i(fVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var3.g(h0Var) ? 1048576 : 524288);
        if (i0Var3.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            boolean zI = i0Var3.i(pbVar);
            Object objU = i0Var3.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new la(pbVar, 17);
                i0Var3.t0(objU);
            }
            coil3.svg.internal.a.a(false, (Function0) objU, i0Var3, 0, 1);
            androidx.compose.ui.q qVarI = androidx.compose.foundation.layout.z2.i(qVar.then(androidx.compose.foundation.layout.n2.f3607c));
            i0Var3.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var3.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarI, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
            boolean zI2 = i0Var3.i(pbVar);
            Object objU2 = i0Var3.U();
            if (zI2 || objU2 == w0Var) {
                z = false;
                objU2 = new MenuSearchUiKt$MenuSearchPage$2$1$1(0, pbVar, pb.class, "onSearchBackClick", "onSearchBackClick()V", 0);
                i0Var3.t0(objU2);
            } else {
                z = false;
            }
            Function0 function1 = (Function0) ((kotlin.reflect.f) objU2);
            boolean zI3 = i0Var3.i(pbVar);
            Object objU3 = i0Var3.U();
            if (zI3 || objU3 == w0Var) {
                MenuSearchUiKt$MenuSearchPage$2$2$1 menuSearchUiKt$MenuSearchPage$2$2$1 = new MenuSearchUiKt$MenuSearchPage$2$2$1(1, pbVar, pb.class, "onSearchQueryChange", "onSearchQueryChange(Ljava/lang/String;)V", 0);
                i0Var3.t0(menuSearchUiKt$MenuSearchPage$2$2$1);
                objU3 = menuSearchUiKt$MenuSearchPage$2$2$1;
            }
            Function1 function2 = (Function1) ((kotlin.reflect.f) objU3);
            boolean zI4 = i0Var3.i(pbVar);
            Object objU4 = i0Var3.U();
            if (zI4 || objU4 == w0Var) {
                MenuSearchUiKt$MenuSearchPage$2$3$1 menuSearchUiKt$MenuSearchPage$2$3$1 = new MenuSearchUiKt$MenuSearchPage$2$3$1(0, pbVar, pb.class, "onSearchClearClick", "onSearchClearClick()V", 0);
                i0Var3.t0(menuSearchUiKt$MenuSearchPage$2$3$1);
                objU4 = menuSearchUiKt$MenuSearchPage$2$3$1;
            }
            Function0 function3 = (Function0) ((kotlin.reflect.f) objU4);
            boolean zI5 = i0Var3.i(pbVar);
            Object objU5 = i0Var3.U();
            if (zI5 || objU5 == w0Var) {
                menuSearchUiKt$MenuSearchPage$2$4$1 = new MenuSearchUiKt$MenuSearchPage$2$4$1(0, pbVar, pb.class, "onSearchSubmit", "onSearchSubmit()V", 0);
                i0Var3.t0(menuSearchUiKt$MenuSearchPage$2$4$1);
            } else {
                menuSearchUiKt$MenuSearchPage$2$4$1 = objU5;
            }
            Function0 function4 = (Function0) ((kotlin.reflect.f) menuSearchUiKt$MenuSearchPage$2$4$1);
            boolean zI6 = i0Var3.i(r3);
            Object objU6 = i0Var3.U();
            if (zI6 || objU6 == w0Var) {
                objU6 = new la(r3, 18);
                i0Var3.t0(objU6);
            }
            boolean z2 = z;
            c(vfVar, function1, function2, function3, function4, (Function0) objU6, i0Var3, i3 & 14);
            vfVar2 = vfVar;
            qf qfVar = vfVar2.f35814f;
            boolean zE = Intrinsics.e(qfVar, of.f35350a);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (zE) {
                i0Var3.j0(-1633035181);
                if (((Boolean) pbVar.y3.getF87262a()).booleanValue()) {
                    com.swiggy.assure.v1.x0.D(i0Var3, -1632983442, nVar2, 20.0f, i0Var3);
                    boolean zI7 = i0Var3.i(pbVar);
                    Object objU7 = i0Var3.U();
                    if (zI7 || objU7 == w0Var) {
                        nVar = nVar2;
                        i0Var2 = i0Var3;
                        MenuSearchUiKt$MenuSearchPage$2$6$1 menuSearchUiKt$MenuSearchPage$2$6$1 = new MenuSearchUiKt$MenuSearchPage$2$6$1(1, pbVar, pb.class, "onPreSearchItemClick", "onPreSearchItemClick(Ljava/lang/String;)V", 0);
                        i0Var2.t0(menuSearchUiKt$MenuSearchPage$2$6$1);
                        objU7 = menuSearchUiKt$MenuSearchPage$2$6$1;
                    } else {
                        i0Var2 = i0Var3;
                        nVar = nVar2;
                    }
                    s0.n(list, (Function1) ((kotlin.reflect.f) objU7), androidx.compose.foundation.layout.b0.a(nVar), i0Var2, (i3 >> 6) & 14);
                    i0Var2.s(z2);
                } else {
                    i0Var2 = i0Var3;
                    i0Var2.j0(-1632642566);
                    androidx.compose.foundation.layout.n1.a(i0Var2, androidx.compose.foundation.layout.b0.a(nVar2));
                    i0Var2.s(z2);
                }
                i0Var2.s(z2);
            } else {
                i0Var2 = i0Var3;
                if (Intrinsics.e(qfVar, nf.f35315a)) {
                    com.swiggy.assure.v1.x0.D(i0Var2, -1632500772, nVar2, 20.0f, i0Var2);
                    d(androidx.compose.foundation.layout.b0.a(nVar2), i0Var2, z2 ? 1 : 0);
                    i0Var2.s(z2);
                } else if (Intrinsics.e(qfVar, pf.f35398a)) {
                    com.swiggy.assure.v1.x0.D(i0Var2, -1632275433, nVar2, 20.0f, i0Var2);
                    int i4 = i3 >> 9;
                    f(bVar, aVar, fVar, h0Var, androidx.compose.foundation.layout.b0.a(nVar2), i0Var2, ((i3 >> 3) & 14) | 64 | (i4 & 112) | (i4 & 896) | (i4 & 7168));
                    i0Var = i0Var2;
                    i0Var.s(z2);
                } else {
                    i0Var = i0Var2;
                    if (!Intrinsics.e(qfVar, mf.f35271a)) {
                        throw defpackage.w.y(1332793258, i0Var, z2);
                    }
                    i0Var.j0(1332833300);
                    b(z2 ? 1 : 0, i0Var, androidx.compose.foundation.layout.b0.a(nVar2), vfVar2.b);
                    i0Var.s(z2);
                }
                i0Var.s(true);
            }
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            vfVar2 = vfVar;
            i0Var = i0Var3;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.c(vfVar2, bVar, list, pbVar, aVar, fVar, h0Var, qVar, i2, 1);
        }
    }

    public static final void f(final kotlinx.collections.immutable.b bVar, final in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar, in.swiggy.android.widget.compose.kit.h0 h0Var, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.compose.kit.h0 h0Var2;
        ExecutorService executorService;
        in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar2;
        androidx.compose.foundation.lazy.grid.y yVar;
        bVar.getClass();
        h0Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2026850305);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var.g(aVar) : i0Var.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(fVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            h0Var2 = h0Var;
            i3 |= i0Var.g(h0Var2) ? 2048 : 1024;
        } else {
            h0Var2 = h0Var;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.foundation.lazy.grid.y yVarA = androidx.compose.foundation.lazy.grid.z.a(i0Var);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
                i0Var.t0(objU);
            }
            final in.swiggy.android.widget.compose.kit.k0 k0Var = (in.swiggy.android.widget.compose.kit.k0) objU;
            final androidx.compose.ui.platform.f2 f2Var = (androidx.compose.ui.platform.f2) i0Var.k(androidx.compose.ui.platform.i1.q);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = Executors.newSingleThreadExecutor();
                i0Var.t0(objU2);
            }
            ExecutorService executorService2 = (ExecutorService) objU2;
            androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(bVar, i0Var);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zI = i0Var.i(fVar) | i0Var.i(view) | ((i3 & 7168) == 2048) | i0Var.g(h1VarW) | i0Var.g(yVarA);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                executorService = executorService2;
                MenuSearchUiKt$MenuSearchResultList$1$1 menuSearchUiKt$MenuSearchResultList$1$1 = new MenuSearchUiKt$MenuSearchResultList$1$1(fVar, h0Var2, h1VarW, yVarA, view, null);
                fVar2 = fVar;
                yVar = yVarA;
                i0Var.t0(menuSearchUiKt$MenuSearchResultList$1$1);
                objU3 = menuSearchUiKt$MenuSearchResultList$1$1;
            } else {
                yVar = yVarA;
                executorService = executorService2;
                fVar2 = fVar;
            }
            androidx.compose.runtime.j.g(i0Var, fVar2, (Function2) objU3);
            boolean zG = i0Var.g(yVar) | i0Var.g(r17);
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                objU4 = new MenuSearchUiKt$MenuSearchResultList$2$1(yVar, r17, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.i(yVar, r17, (Function2) objU4, i0Var);
            boolean zI2 = i0Var.i(executorService);
            Object objU5 = i0Var.U();
            if (zI2 || objU5 == w0Var) {
                objU5 = new ra(executorService, 1);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.j.e(executorService, (Function1) objU5, i0Var);
            final androidx.compose.foundation.lazy.grid.y yVar2 = yVar;
            androidx.compose.runtime.j.a(androidx.compose.foundation.text.s.f5033a.a(executorService), androidx.compose.runtime.internal.g.d(-1849799873, new Function2() { // from class: in.swiggy.android.compose.screen.host.rf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.foundation.layout.z2.a(in.swiggy.android.widget.compose.kit.e.l(qVar.then(androidx.compose.foundation.layout.n2.f3607c)), null, false, androidx.compose.runtime.internal.g.d(-940736087, new za(f2Var, yVar2, bVar, aVar, k0Var), i0Var2), i0Var2, 3072, 6);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.r1(bVar, aVar, fVar, h0Var, qVar, i2, 4);
        }
    }
}
