package in.swiggy.android.search.query.compose;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.text.g1;
import androidx.compose.foundation.text.selection.c1;
import androidx.compose.foundation.text.selection.d1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.input.y;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f63440a = new androidx.compose.runtime.internal.f(new androidx.compose.animation.graphics.res.e(12), false, 1255939190);

    public static final void a(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, Function0 function0) {
        int i3;
        Function0 function1;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1204786364);
        int i4 = (i0Var2.i(function0) ? 4 : 2) | i2 | (i0Var2.g(qVar) ? 32 : 16);
        if (i0Var2.Z(i4 & 1, (i4 & 19) != 18)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, b.search_query_clear_content_description);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, b.search_query_clear_action);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(n2.c(n2.s(qVar, 48.0f), 1.0f), (androidx.compose.foundation.interaction.l) objU, null, false, null, new androidx.compose.ui.semantics.k(0), function0, 12);
            boolean zG = i0Var2.g(strA) | i0Var2.g(strA2) | ((i4 & 14) == 4);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = new in.swiggy.android.search.navigation.tabs.compose.h(2, strA, strA2, function0);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU2), "toolbar_close_action_icon");
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            i3 = 5;
            i0Var = i0Var2;
            function1 = function0;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_cancel_20dp, i0Var2, 0), null, n2.o(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 20.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(com.facebook.appevents.ml.g.T(IconColor.TEXT_COLOR_LOW_EMPHASIS, i0Var2), 5), i0Var, 440, 56);
            i0Var.s(true);
        } else {
            i3 = 5;
            function1 = function0;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.g(function1, qVar, i2, i3);
        }
    }

    public static final void b(final r rVar, final androidx.compose.ui.focus.r rVar2, Function1 function1, final androidx.compose.ui.q qVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        String strA;
        String str;
        long jW1;
        rVar2.getClass();
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(91111878);
        int i3 = i2 | (i0Var2.g(rVar) ? 4 : 2) | (i0Var2.g(rVar2) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.g(qVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.h(z) ? 16384 : 8192);
        final int i4 = 0;
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            String str2 = rVar.f63475a;
            String str3 = rVar.f63478e.f63471a;
            final String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, str2.length() == 0 ? b.search_query_action_search : b.search_query_action_edit);
            if (str2.length() > 0) {
                i0Var2.j0(1659185547);
                i0Var2.s(false);
                str = str2;
            } else {
                if (StringsKt.T(str3)) {
                    i0Var2.j0(1659192517);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, b.search_query_input_content_description);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(1659187756);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.z(b.search_query_empty_content_description, new Object[]{str3}, i0Var2);
                    i0Var2.s(false);
                }
                str = strA;
            }
            com.google.android.gms.dynamite.f.c0(i0Var2).getClass();
            final androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(12.0f);
            if (rVar.b) {
                i0Var2.j0(-104449369);
                jW1 = com.google.android.gms.dynamite.f.b0(i0Var2).z0();
                i0Var2.s(false);
            } else {
                i0Var2.j0(-104391182);
                jW1 = com.google.android.gms.dynamite.f.b0(i0Var2).w1();
                i0Var2.s(false);
            }
            final long j2 = jW1;
            com.google.android.gms.dynamite.f.c0(i0Var2).getClass();
            androidx.compose.ui.q qVarC = androidx.compose.ui.n.b;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z) {
                i0Var2.j0(-103828036);
                boolean zD = i0Var2.d(12.0f);
                Object objU = i0Var2.U();
                if (zD || objU == w0Var) {
                    objU = new in.swiggy.android.referral.c(7);
                    i0Var2.t0(objU);
                }
                qVarC = androidx.compose.ui.draw.h.c(qVarC, (Function1) objU);
                i0Var2.s(false);
            } else {
                i0Var2.j0(-102068476);
                i0Var2.s(false);
            }
            final androidx.compose.ui.q qVar2 = qVarC;
            final c1 c1Var = new c1(a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.google.android.gms.dynamite.f.b0(i0Var2).Q1(), 14), com.google.android.gms.dynamite.f.b0(i0Var2).X());
            Object[] objArr = new Object[0];
            int i5 = i3 & 14;
            boolean z2 = i5 == 4;
            Object objU2 = i0Var2.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new Function0() { // from class: in.swiggy.android.search.query.compose.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i4;
                        r rVar3 = rVar;
                        switch (i6) {
                            case 0:
                                String str4 = rVar3.f63475a;
                                int length = str4.length();
                                return t.p(new y(4, str4, com.facebook.appevents.j.e(length, length)));
                            default:
                                return t.n(rVar3.f63477d);
                        }
                    }
                };
                i0Var2.t0(objU2);
            }
            final h1 h1Var = (h1) androidx.compose.runtime.saveable.k.c(Arrays.copyOf(objArr, 0), new androidx.work.impl.model.e(1, new k2(8), new androidx.compose.foundation.lazy.grid.o(26)), (Function0) objU2, i0Var2, 384, 0);
            Object[] objArr2 = new Object[0];
            boolean z3 = i5 == 4;
            Object objU3 = i0Var2.U();
            if (z3 || objU3 == w0Var) {
                final int i6 = 1;
                objU3 = new Function0() { // from class: in.swiggy.android.search.query.compose.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i7 = i6;
                        r rVar3 = rVar;
                        switch (i7) {
                            case 0:
                                String str4 = rVar3.f63475a;
                                int length = str4.length();
                                return t.p(new y(4, str4, com.facebook.appevents.j.e(length, length)));
                            default:
                                return t.n(rVar3.f63477d);
                        }
                    }
                };
                i0Var2.t0(objU3);
            }
            u2 u2Var = (u2) androidx.compose.runtime.saveable.k.d(objArr2, (Function0) objU3, i0Var2, 0);
            final h1 h1VarW = t.w(function1, i0Var2);
            Long lValueOf = Long.valueOf(rVar.f63477d);
            boolean zG = i0Var2.g(u2Var) | (i5 == 4) | i0Var2.g(h1Var);
            Object objU4 = i0Var2.U();
            if (zG || objU4 == w0Var) {
                objU4 = new SearchQueryFieldKt$SearchQueryField$1$1(rVar, u2Var, h1Var, null);
                i0Var2.t0(objU4);
            }
            androidx.compose.runtime.j.i(str2, lValueOf, (Function2) objU4, i0Var2);
            i0Var = i0Var2;
            final String str4 = str;
            in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.TextViewParity, androidx.compose.runtime.internal.g.d(1840367613, new Function2() { // from class: in.swiggy.android.search.query.compose.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        w1 w1VarA = d1.f5144a.a(c1Var);
                        final androidx.compose.ui.q qVar3 = qVar;
                        final androidx.compose.foundation.shape.f fVar = fVarB;
                        final long j3 = j2;
                        final androidx.compose.ui.q qVar4 = qVar2;
                        final r rVar3 = rVar;
                        final h1 h1Var2 = h1VarW;
                        final androidx.compose.ui.focus.r rVar4 = rVar2;
                        final String str5 = str4;
                        final String str6 = strA2;
                        final h1 h1Var3 = h1Var;
                        androidx.compose.runtime.j.a(w1VarA, androidx.compose.runtime.internal.g.d(1202687165, new Function2() { // from class: in.swiggy.android.search.query.compose.n
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                i0 i0Var4 = (i0) mVar3;
                                if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(qVar3, 1.0f), 50.0f), "layout_search_query_container");
                                    long jQ1 = com.google.android.gms.dynamite.f.b0(i0Var4).Q1();
                                    androidx.compose.foundation.shape.f fVar2 = fVar;
                                    androidx.compose.ui.q qVarThen = androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(qVarJ, jQ1, fVar2), 1.0f, j3, fVar2).then(qVar4);
                                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var4, 48);
                                    int iHashCode = Long.hashCode(i0Var4.T);
                                    androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarThen);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function0 = androidx.compose.ui.node.f.b;
                                    i0Var4.n0();
                                    if (i0Var4.S) {
                                        i0Var4.l(function0);
                                    } else {
                                        i0Var4.w0();
                                    }
                                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                                    androidx.compose.runtime.j.r(i0Var4, i2VarA, function2);
                                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                                    androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                                    androidx.compose.runtime.j.r(i0Var4, numValueOf, function4);
                                    Function1 function5 = androidx.compose.ui.node.f.f7801k;
                                    androidx.compose.runtime.j.q(i0Var4, function5);
                                    Function2 function6 = androidx.compose.ui.node.f.f7794d;
                                    androidx.compose.runtime.j.r(i0Var4, qVarD, function6);
                                    androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(n2.c(new r1(1.0f, true), 1.0f), "search_query_container");
                                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                    int iHashCode2 = Long.hashCode(i0Var4.T);
                                    androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarJ2);
                                    i0Var4.n0();
                                    if (i0Var4.S) {
                                        i0Var4.l(function0);
                                    } else {
                                        i0Var4.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var4, z0VarD, function2);
                                    androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
                                    androidx.activity.a.u(iHashCode2, i0Var4, function4, i0Var4, function5);
                                    androidx.compose.runtime.j.r(i0Var4, qVarD2, function6);
                                    h1 h1Var4 = h1Var3;
                                    y yVar = (y) h1Var4.getValue();
                                    androidx.compose.ui.q qVarC2 = androidx.compose.ui.focus.t.c(in.swiggy.android.widget.compose.kit.e.j(n2.f3607c, "et_search_query_v2"), rVar4);
                                    h1 h1Var5 = h1Var2;
                                    boolean zG2 = i0Var4.g(h1Var5);
                                    Object objU5 = i0Var4.U();
                                    int i7 = 7;
                                    w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                                    if (zG2 || objU5 == w0Var2) {
                                        objU5 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(7, h1Var5);
                                        i0Var4.t0(objU5);
                                    }
                                    androidx.compose.ui.q qVarB = androidx.compose.ui.focus.c.b(qVarC2, (Function1) objU5);
                                    Object objU6 = i0Var4.U();
                                    if (objU6 == w0Var2) {
                                        objU6 = new in.swiggy.android.referral.c(10);
                                        i0Var4.t0(objU6);
                                    }
                                    androidx.compose.ui.q qVarB2 = androidx.compose.foundation.text.contextmenu.modifier.m.b(qVarB, (Function1) objU6);
                                    String str7 = str5;
                                    boolean zG3 = i0Var4.g(str7);
                                    String str8 = str6;
                                    boolean zG4 = zG3 | i0Var4.g(str8) | i0Var4.g(h1Var5);
                                    Object objU7 = i0Var4.U();
                                    if (zG4 || objU7 == w0Var2) {
                                        objU7 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(20, str7, str8, h1Var5);
                                        i0Var4.t0(objU7);
                                    }
                                    androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVarB2, false, (Function1) objU7);
                                    b1 b1VarB = b1.b(androidx.compose.ui.text.android.k.b(com.google.android.gms.dynamite.f.r0(i0Var4).o, i0Var4), com.google.android.gms.dynamite.f.b0(i0Var4).j(), 0L, null, null, 0L, 0, 0L, new h0(false), null, 16252926);
                                    androidx.compose.ui.graphics.b1 b1Var = new androidx.compose.ui.graphics.b1(com.google.android.gms.dynamite.f.b0(i0Var4).T0());
                                    androidx.compose.foundation.text.h1 h1Var6 = new androidx.compose.foundation.text.h1(2, 1, 3, 112);
                                    boolean zG5 = i0Var4.g(h1Var5);
                                    Object objU8 = i0Var4.U();
                                    if (zG5 || objU8 == w0Var2) {
                                        objU8 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(8, h1Var5);
                                        i0Var4.t0(objU8);
                                    }
                                    g1 g1Var = new g1((Function1) null, (Function1) null, (Function1) null, (Function1) objU8, (Function1) null, 47);
                                    boolean zG6 = i0Var4.g(h1Var4);
                                    r rVar5 = rVar3;
                                    boolean zG7 = zG6 | i0Var4.g(rVar5) | i0Var4.g(h1Var5);
                                    Object objU9 = i0Var4.U();
                                    if (zG7 || objU9 == w0Var2) {
                                        objU9 = new com.swiggy.android.dw.renderer.compose.view.e(rVar5, h1Var4, h1Var5);
                                        i0Var4.t0(objU9);
                                    }
                                    androidx.compose.foundation.text.k.a(yVar, (Function1) objU9, qVarB3, false, b1VarB, h1Var6, g1Var, true, 0, 0, null, null, null, b1Var, androidx.compose.runtime.internal.g.d(204453668, new in.swiggy.android.accounts.components.ui.screen.i(i7, rVar5, h1Var5, h1Var4), i0Var4), i0Var4, 102236160, 196608, 15896);
                                    i0Var4.s(true);
                                    i0Var4.j0(-1880240366);
                                    androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(n2.g(n2.s(androidx.compose.ui.n.b, 1.0f), 22.0f), com.google.android.gms.dynamite.f.b0(i0Var4).w1(), androidx.compose.ui.graphics.i0.b);
                                    Object objU10 = i0Var4.U();
                                    if (objU10 == w0Var2) {
                                        objU10 = new in.swiggy.android.referral.c(8);
                                        i0Var4.t0(objU10);
                                    }
                                    androidx.compose.foundation.layout.r.a(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarD3, (Function1) objU10), "mic_divider"), i0Var4, 0);
                                    boolean zG8 = i0Var4.g(h1Var5);
                                    Object objU11 = i0Var4.U();
                                    if (zG8 || objU11 == w0Var2) {
                                        objU11 = new androidx.compose.foundation.lazy.o(27, h1Var5);
                                        i0Var4.t0(objU11);
                                    }
                                    a.e(0, i0Var4, null, (Function0) objU11);
                                    i0Var4.s(false);
                                    i0Var4.s(true);
                                } else {
                                    i0Var4.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var3), i0Var3, 56);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 54, 0);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(rVar, rVar2, function1, qVar, z, i2, 9);
        }
    }

    public static final void c(q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        kotlinx.collections.immutable.b bVar = qVar.b;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1048034672);
        int i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = i0Var.g(context);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                Object systemService = context.getSystemService("accessibility");
                objU = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
                i0Var.t0(objU);
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) objU;
            boolean zG2 = i0Var.g(accessibilityManager);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = com.airbnb.lottie.compose.a.c(accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled(), i0Var);
            }
            h1 h1Var = (h1) objU2;
            boolean zI = i0Var.i(accessibilityManager) | i0Var.g(h1Var);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new in.swiggy.android.compose.search.result.overlays.y(accessibilityManager, h1Var, 1);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.e(accessibilityManager, (Function1) objU3, i0Var);
            boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU4);
            }
            androidx.compose.ui.r rVar = (androidx.compose.ui.r) ((d0) objU4).getCoroutineContext().get(androidx.compose.ui.b.p);
            boolean zC = Intrinsics.c(rVar != null ? Float.valueOf(rVar.u()) : null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            String str = qVar.f63471a;
            i3 = 14;
            long j2 = qVar.f63474e;
            boolean z = qVar.f63473d;
            boolean z2 = qVar.f63472c;
            boolean z3 = (bVar.isEmpty() || !z2 || z || zC || zBooleanValue) ? false : true;
            boolean zF = i0Var.f(j2) | i0Var.g(str) | i0Var.g(bVar);
            Object objU5 = i0Var.U();
            if (zF || objU5 == w0Var) {
                objU5 = t.n(0L);
                i0Var.t0(objU5);
            }
            u2 u2Var = (u2) objU5;
            long jI = u2Var.i();
            if (!bVar.isEmpty() && z3 && jI > 0) {
                str = (String) bVar.get((int) ((jI - 1) % ((long) bVar.size())));
            }
            p pVar = new p(str, u2Var.i());
            boolean z4 = (!z2 || z || bVar.isEmpty() || zC || zBooleanValue) ? false : true;
            Long lValueOf = Long.valueOf(j2);
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean zH = i0Var.h(z4) | ((i4 & 14) == 4) | i0Var.g(u2Var);
            Object objU6 = i0Var.U();
            if (zH || objU6 == w0Var) {
                objU6 = new SearchQueryFieldKt$SearchQueryHint$1$1(z4, qVar, u2Var, null);
                i0Var.t0(objU6);
            }
            androidx.compose.runtime.j.h(lValueOf, bVar, boolValueOf, (Function2) objU6, i0Var);
            if (z3) {
                i0Var.j0(1885618807);
                int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(20.0f);
                androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(androidx.compose.ui.n.b);
                boolean zE = i0Var.e(iS);
                Object objU7 = i0Var.U();
                if (zE || objU7 == w0Var) {
                    objU7 = new in.swiggy.android.cappingsdk.data.dao.b(iS, 8);
                    i0Var.t0(objU7);
                }
                androidx.compose.animation.f.b(pVar, qVarB, (Function1) objU7, null, "SearchQueryHint", null, f63440a, i0Var, 1597488, 40);
                i0Var.s(false);
            } else {
                i0Var.j0(1886636506);
                d(str, i0Var, 0);
                i0Var.s(false);
            }
        } else {
            i3 = 14;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(qVar, i2, i3);
        }
    }

    public static final void d(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-289991985);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            x.g(str, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 0, true, null, false, null, null, null, i0Var, (i3 & 14) | 12607920, 0, 8040);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 10);
        }
    }

    public static final void e(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, Function0 function0) {
        androidx.compose.ui.q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1934238979);
        int i3 = (i0Var.i(function0) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, b.search_query_microphone_content_description);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, b.search_query_microphone_action);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zG = ((i3 & 14) == 4) | i0Var.g(view);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(11, view, function0);
                i0Var.t0(objU2);
            }
            Function0 function1 = (Function0) objU2;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(n2.g(n2.s(nVar, 44.0f), 40.0f), lVar, null, false, null, new androidx.compose.ui.semantics.k(0), function1, 12);
            boolean zG2 = i0Var.g(strA) | i0Var.g(strA2) | i0Var.g(function1);
            Object objU3 = i0Var.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.search.navigation.tabs.compose.h(1, strA, strA2, function1);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU3), "microphone_icon");
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.dls.icon.compose.b bVar = org.slf4j.helpers.g.f90834d;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_mic_20dp);
                org.slf4j.helpers.g.f90834d = bVar;
            }
            qVar2 = nVar;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, androidx.compose.foundation.layout.k.n(nVar, 9.0f, 9.0f, 13.0f, 9.0f), IconColor.SPECIAL_BUTTON_TEXT, false, i0Var, 3504, 16);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.g(function0, qVar2, i2, 4);
        }
    }
}
