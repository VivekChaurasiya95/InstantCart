package in.swiggy.android.track.v4.ui.orderinfo.widgets;

import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.material.w4;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.text.android.k;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f67328a = i0.b(1929512460);

    public static final void a(String str, float f2, m mVar, int i2) {
        float f3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(768365519);
        int i3 = (i0Var2.g(str) ? 4 : 2) | i2 | (i0Var2.d(f2) ? 256 : 128);
        if (!i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            f3 = f2;
            i0Var = i0Var2;
            i0Var.c0();
        } else if (str == null || StringsKt.T(str)) {
            i0Var = i0Var2;
            i0Var.j0(-1798263707);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.dodineoutwidgets.di.a.f46552e;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_info_20dp);
                in.swiggy.android.dodineoutwidgets.di.a.f46552e = bVar;
            }
            f3 = f2;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, i0.j(n2.o(n.b, 20.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 524283), IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var, 3120, 16);
            i0Var.s(false);
        } else {
            i0Var2.j0(-1798409996);
            in.swiggy.android.foodcartcommons.services.c.b(str, 20.0f, f2, null, i0Var2, i3 & 1022, 8);
            i0Var = i0Var2;
            i0Var.s(false);
            f3 = f2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.d(str, f3, i2, 1);
        }
    }

    public static final void b(String str, m mVar, int i2) {
        String str2;
        in.swiggy.android.composer.feature.appUpdate.a aVar;
        y1 y1VarW;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1507985654);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            if (str == null || StringsKt.T(str)) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    aVar = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 11);
                }
            } else {
                str2 = str;
                in.swiggy.android.foodcartcommons.services.c.b(str2, 36.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, o.f7679a, i0Var, (i3 & 14) | 3120, 4);
            }
            y1VarW.f6839d = aVar;
        }
        str2 = str;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            aVar = new in.swiggy.android.composer.feature.appUpdate.a(str2, i2, 12);
            y1VarW.f6839d = aVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0107  */
    /* JADX WARN: Code duplicated, block: B:40:0x012f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0133  */
    /* JADX WARN: Code duplicated, block: B:44:0x0185  */
    /* JADX WARN: Code duplicated, block: B:47:0x019b  */
    /* JADX WARN: Code duplicated, block: B:48:0x019d  */
    /* JADX WARN: Code duplicated, block: B:52:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x0204  */
    /* JADX WARN: Code duplicated, block: B:61:0x0209  */
    /* JADX WARN: Code duplicated, block: B:64:0x026b  */
    /* JADX WARN: Code duplicated, block: B:66:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x02de  */
    /* JADX WARN: Code duplicated, block: B:81:0x0301  */
    public static final void c(in.swiggy.android.track.v4.data.trackactions.e eVar, boolean z, Function0 function0, m mVar, int i2) {
        long jC;
        long jQ1;
        float f2;
        long jC2;
        n nVar;
        Function0 function1;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function1 function5;
        Function2 function6;
        Object objU;
        w0 w0Var;
        boolean z2;
        boolean z3;
        Object objU2;
        String str;
        boolean z4;
        in.swiggy.android.dls.icon.compose.b bVar;
        boolean z5 = eVar.f66719f;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-192835030);
        int i3 = i2 | (i0Var.i(eVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.google.android.gms.dynamite.f.c0(i0Var).getClass();
            if (z) {
                i0Var.j0(-630862760);
                jC = com.google.android.gms.dynamite.f.b0(i0Var).N1();
                i0Var.s(false);
            } else if (z5) {
                i0Var.j0(-630857891);
                jC = a0.c(0.15f, com.google.android.gms.dynamite.f.b0(i0Var).X1(), 14);
                i0Var.s(false);
            } else {
                i0Var.j0(-630860067);
                jC = a0.c(0.08f, com.google.android.gms.dynamite.f.b0(i0Var).X1(), 14);
                i0Var.s(false);
            }
            if (z) {
                i0Var.j0(-630854947);
                jQ1 = a0.c(0.08f, com.google.android.gms.dynamite.f.b0(i0Var).I(), 14);
            } else {
                i0Var.j0(-630853541);
                jQ1 = com.google.android.gms.dynamite.f.b0(i0Var).Q1();
            }
            i0Var.s(false);
            if (z) {
                i0Var.j0(-630850605);
                long jE = k.e(TextColor.SPECIAL_BUTTON_TEXT, i0Var);
                i0Var.s(false);
                jC2 = jE;
            } else {
                if (z5) {
                    i0Var.j0(-630845732);
                    f2 = 0.6f;
                    jC2 = a0.c(0.6f, k.e(TextColor.TEXT_COLOR_MED_EMPHASIS, i0Var), 14);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-630848164);
                    jC2 = a0.c(0.3f, com.google.android.gms.dynamite.f.b0(i0Var).s1(), 14);
                    i0Var.s(false);
                }
                if (z) {
                    f2 = 1.0f;
                }
                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                nVar = n.b;
                q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                long j2 = jC2;
                function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                function5 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function5);
                function6 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function6);
                androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
                float f3 = f2;
                q qVarD2 = p.d(p.f(n2.g(n2.s(nVar, 80.0f), 96.0f), 1.0f, jC, androidx.compose.foundation.shape.g.b(12.0f)), jQ1, androidx.compose.foundation.shape.g.b(12.0f));
                objU = i0Var.U();
                w0Var = l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
                boolean z6 = eVar.f66719f;
                boolean zI = i0Var.i(eVar);
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zI;
                objU2 = i0Var.U();
                if (z3 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.payment.utility.placeorder.e(18, eVar, function0);
                    i0Var.t0(objU2);
                }
                q qVarI = p.i(qVarD2, lVar, null, z6, null, null, (Function0) objU2, 24);
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                q qVarN = androidx.compose.foundation.layout.k.n(qVarI, 8.0f, 24.0f, 8.0f, 12.0f);
                androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, eVar2, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarN);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
                if (z) {
                    str = eVar.b;
                } else {
                    str = eVar.f66716c;
                }
                a(str, f3, i0Var, 48);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                n1.a(i0Var, n2.g(nVar, 8.0f));
                x.g(eVar.f66717d, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 2, new androidx.compose.ui.text.style.j(5), 0, false, null, false, null, new a0(j2), null, i0Var, 25008, 0, 6088);
                i0Var = i0Var;
                i0Var.s(true);
                if (z) {
                    i0Var.j0(1780083772);
                    q qVarA = w.f3660a.a(nVar, androidx.compose.ui.b.f6880c);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    q qVarO = n2.o(androidx.compose.foundation.layout.k.k(qVarA, 8.0f), 12.0f);
                    z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                    androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
                    if (eVar.f66721h != null) {
                        bVar = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79014c;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_outlined_edit_12dp);
                            in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79014c = bVar;
                        }
                    } else {
                        bVar = in.swiggy.android.accounts.utils.b.b;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_12dp);
                            in.swiggy.android.accounts.utils.b.b = bVar;
                        }
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(nVar, 8.0f), IconColor.SPECIAL_BUTTON_TEXT, false, i0Var, 3504, 16);
                    i0Var.s(true);
                    z4 = false;
                } else {
                    z4 = false;
                    i0Var.j0(1766719858);
                }
                i0Var.s(z4);
                i0Var.s(true);
            }
            f2 = 0.6f;
            if (z) {
                f2 = 1.0f;
            }
            z0 z0VarD3 = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            nVar = n.b;
            q qVarD5 = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD3, function2);
            function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            long j3 = jC2;
            function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf2, function4);
            function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD5, function6);
            androidx.compose.ui.e eVar3 = androidx.compose.ui.b.f6890m;
            float f4 = f2;
            q qVarD6 = p.d(p.f(n2.g(n2.s(nVar, 80.0f), 96.0f), 1.0f, jC, androidx.compose.foundation.shape.g.b(12.0f)), jQ1, androidx.compose.foundation.shape.g.b(12.0f));
            objU = i0Var.U();
            w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU;
            boolean z7 = eVar.f66719f;
            boolean zI2 = i0Var.i(eVar);
            if ((i3 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | zI2;
            objU2 = i0Var.U();
            if (z3) {
                objU2 = new in.swiggy.android.payment.utility.placeorder.e(18, eVar, function0);
                i0Var.t0(objU2);
            } else {
                objU2 = new in.swiggy.android.payment.utility.placeorder.e(18, eVar, function0);
                i0Var.t0(objU2);
            }
            q qVarI2 = p.i(qVarD6, lVar2, null, z7, null, null, (Function0) objU2, 24);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            q qVarN2 = androidx.compose.foundation.layout.k.n(qVarI2, 8.0f, 24.0f, 8.0f, 12.0f);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, eVar3, i0Var, 48);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarN2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function3);
            androidx.activity.a.u(iHashCode5, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD7, function6);
            if (z) {
                str = eVar.b;
            } else {
                str = eVar.f66716c;
            }
            a(str, f4, i0Var, 48);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar, 8.0f));
            x.g(eVar.f66717d, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 2, new androidx.compose.ui.text.style.j(5), 0, false, null, false, null, new a0(j3), null, i0Var, 25008, 0, 6088);
            i0Var = i0Var;
            i0Var.s(true);
            if (z) {
                i0Var.j0(1780083772);
                q qVarA2 = w.f3660a.a(nVar, androidx.compose.ui.b.f6880c);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                q qVarO2 = n2.o(androidx.compose.foundation.layout.k.k(qVarA2, 8.0f), 12.0f);
                z0 z0VarD4 = r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarO2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD4, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM6, function3);
                androidx.activity.a.u(iHashCode6, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD8, function6);
                if (eVar.f66721h != null) {
                    bVar = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79014c;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_outlined_edit_12dp);
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79014c = bVar;
                    }
                } else {
                    bVar = in.swiggy.android.accounts.utils.b.b;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_12dp);
                        in.swiggy.android.accounts.utils.b.b = bVar;
                    }
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(nVar, 8.0f), IconColor.SPECIAL_BUTTON_TEXT, false, i0Var, 3504, 16);
                i0Var.s(true);
                z4 = false;
            } else {
                z4 = false;
                i0Var.j0(1766719858);
            }
            i0Var.s(z4);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.l(eVar, z, function0, i2, 7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static final void d(in.swiggy.android.track.v4.data.trackactions.j jVar, q qVar, m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        n nVar;
        List list;
        ?? r1;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-922366975);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var3.i(jVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.g(qVar) ? 32 : 16;
        }
        if (i0Var3.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarE = n2.e(qVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            q qVarD = androidx.compose.ui.j.d(i0Var3, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function5);
            String str = jVar.f66744a;
            List list2 = jVar.f66746d;
            b(str, i0Var3, 48);
            i0Var3.j0(1043118094);
            v1 v1Var = e0.f44707a;
            d0 d0Var = (d0) i0Var3.k(v1Var);
            i0Var3.s(false);
            d0Var.getClass();
            n nVar2 = n.b;
            n1.a(i0Var3, n2.s(nVar2, 16.0f));
            r1 r1Var = new r1(1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var3, r1Var);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function1);
            androidx.compose.runtime.j.r(i0Var3, qVarD2, function5);
            if (StringsKt.T(jVar.f66745c)) {
                nVar = nVar2;
                list = list2;
                r1 = 0;
                i0Var3.j0(-802560281);
                i0Var3.s(false);
                i0Var2 = i0Var3;
            } else {
                i0Var3.j0(-793596259);
                androidx.compose.runtime.i0 i0Var4 = i0Var3;
                list = list2;
                nVar = nVar2;
                r1 = 0;
                x.g(jVar.f66745c, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var4, 25008, 0, 8168);
                com.swiggy.gandalf.widgets.v2.h.D(nVar, 2.0f, i0Var4, false);
                i0Var2 = i0Var4;
            }
            x.g(jVar.b, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8168);
            androidx.compose.runtime.i0 i0Var5 = i0Var2;
            i0Var5.s(true);
            if (list.isEmpty()) {
                i0Var5.j0(-672094851);
            } else {
                i0Var5.j0(-662525988);
                i0Var5.j0(1043118094);
                d0 d0Var2 = (d0) i0Var5.k(v1Var);
                i0Var5.s(r1);
                d0Var2.getClass();
                n1.a(i0Var5, n2.s(nVar, 16.0f));
                f(list, i0Var5, r1);
            }
            i0Var5.s(r1);
            i0Var5.s(true);
            i0Var = i0Var5;
        } else {
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.e0(jVar, qVar, i2, 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v21 */
    public static final void e(in.swiggy.android.track.v4.data.trackactions.j jVar, Function1 function1, Function0 function0, boolean z, q qVar, m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        boolean z2;
        n nVar;
        float f2;
        ?? r0;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        function1.getClass();
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(287762623);
        int i3 = i2 | (i0Var4.i(jVar) ? 4 : 2) | (i0Var4.i(function1) ? 32 : 16) | (i0Var4.i(function0) ? 256 : 128) | (i0Var4.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var4.g(qVar) ? 16384 : 8192);
        if (i0Var4.Z(i3 & 1, (i3 & 9363) != 9362)) {
            Unit unit = Unit.f87273a;
            boolean zI = i0Var4.i(jVar);
            Object objU = i0Var4.U();
            Object obj = l.f6605a;
            if (zI || objU == obj) {
                objU = new OrderInfoInstructionsWidgetKt$OrderInfoInstructionsWidget$2$1(jVar, null);
                i0Var4.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var4, unit, (Function2) objU);
            Object obj2 = jVar.f66747e;
            boolean zG = i0Var4.g(obj2);
            Object objU2 = i0Var4.U();
            Object obj3 = objU2;
            if (zG || objU2 == obj) {
                List<in.swiggy.android.track.v4.data.trackactions.e> list = (Iterable) obj2;
                ArrayList arrayList = new ArrayList(b0.q(list, 10));
                for (in.swiggy.android.track.v4.data.trackactions.e eVar : list) {
                    arrayList.add(new Pair(eVar.f66715a, Boolean.valueOf(eVar.f66718e)));
                }
                Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
                s sVar = new s();
                sVar.putAll(p0.q(pairArr2));
                i0Var4.t0(sVar);
                obj3 = sVar;
            }
            s sVar2 = (s) obj3;
            List list2 = (Iterable) obj2;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    in.swiggy.android.track.v4.data.trackactions.e eVar2 = (in.swiggy.android.track.v4.data.trackactions.e) it.next();
                    if (eVar2.f66721h == null && !Intrinsics.e(sVar2.get(eVar2.f66715a), Boolean.valueOf(eVar2.f66718e))) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var4, n2.e(qVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            long jQ1 = com.google.android.gms.dynamite.f.b0(i0Var4).Q1();
            com.google.android.gms.dynamite.f.c0(i0Var4).getClass();
            q qVarD = p.d(qVarJ, jQ1, androidx.compose.foundation.shape.g.b(16.0f));
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function2);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var4, qVarD2, androidx.compose.ui.node.f.f7794d);
            com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
            n nVar2 = n.b;
            d(jVar, androidx.compose.foundation.layout.k.k(nVar2, 16.0f), i0Var4, i3 & 14);
            if (((Collection) obj2).isEmpty()) {
                nVar = nVar2;
                androidx.compose.runtime.i0 i0Var5 = i0Var4;
                f2 = 16.0f;
                r0 = 0;
                i0Var5.j0(1946764185);
                i0Var2 = i0Var5;
            } else {
                i0Var4.j0(1950967382);
                com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(8.0f, true, new c0(false));
                com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                c2 c2VarB = androidx.compose.foundation.layout.k.b(16.0f, 2);
                q qVarE = n2.e(nVar2, 1.0f);
                boolean zI2 = i0Var4.i(jVar) | i0Var4.g(sVar2) | ((i3 & 896) == 256);
                Object objU3 = i0Var4.U();
                if (zI2 || objU3 == obj) {
                    objU3 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(26, jVar, sVar2, function0);
                    i0Var4.t0(objU3);
                }
                androidx.compose.runtime.i0 i0Var6 = i0Var4;
                nVar = nVar2;
                f2 = 16.0f;
                androidx.compose.foundation.lazy.s.c(qVarE, null, c2VarB, hVar, null, null, false, null, (Function1) objU3, i0Var6, 6, 490);
                com.google.android.gms.dynamite.f.p0(i0Var6).getClass();
                n1.a(i0Var6, n2.g(nVar, 16.0f));
                androidx.compose.animation.o.f(z2, null, androidx.compose.animation.c0.d(null, 15).a(androidx.compose.animation.c0.e(null, 3)), androidx.compose.animation.c0.n(null, 15).a(androidx.compose.animation.c0.f(null, 3)), null, androidx.compose.runtime.internal.g.d(272831414, new w4(z, function1, sVar2, 5), i0Var6), i0Var6, 1600518, 18);
                r0 = 0;
                i0Var2 = i0Var6;
            }
            i0Var2.s(r0);
            String str = jVar.f66748f;
            if (str == null || StringsKt.T(str)) {
                i0Var2.j0(1946764185);
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(1954697736);
                com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                e.m(r0, r0, i0Var2, androidx.compose.foundation.layout.k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar));
                String str2 = jVar.f66748f;
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
                androidx.compose.runtime.i0 i0Var7 = i0Var2;
                x.g(str2, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.n(nVar, f2, 11.0f, f2, 18.0f), 0, null, 0, false, null, false, null, null, null, i0Var7, 432, 0, 8176);
                i0Var3 = i0Var7;
            }
            i0Var3.s(r0);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            androidx.compose.runtime.i0 i0Var8 = i0Var4;
            i0Var8.c0();
            i0Var = i0Var8;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(jVar, function1, function0, z, qVar, i2, 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static final void f(List list, m mVar, int i2) {
        ?? r15 = (androidx.compose.runtime.i0) mVar;
        r15.l0(-366940039);
        int i3 = 2;
        int i4 = (r15.i(list) ? 4 : 2) | i2;
        boolean z = true;
        ?? r6 = 0;
        if (r15.Z(i4 & 1, (i4 & 3) != 2)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
            int iHashCode = Long.hashCode(r15.T);
            androidx.compose.runtime.internal.k kVarM = r15.m();
            n nVar = n.b;
            q qVarD = androidx.compose.ui.j.d(r15, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            r15.n0();
            if (r15.S) {
                r15.l(function0);
            } else {
                r15.w0();
            }
            androidx.compose.runtime.j.r(r15, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(r15, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(r15, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(r15, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(r15, qVarD, androidx.compose.ui.node.f.f7794d);
            r15.j0(1042252391);
            int i5 = 0;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.track.v4.data.trackactions.h hVar = (in.swiggy.android.track.v4.data.trackactions.h) obj;
                if (i5 > 0) {
                    r15.j0(1183836516);
                    r15.j0(1043118094);
                    d0 d0Var = (d0) r15.k(e0.f44707a);
                    r15.s(r6);
                    d0Var.getClass();
                    q qVarG = n2.g(n2.s(androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i3, nVar), 1.0f), 9.0f);
                    r15.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r15.s(r6);
                    r.a(p.d(qVarG, wVar.K(), i0.b), r15, r6);
                } else {
                    r15.j0(1173706150);
                }
                r15.s(r6);
                Object objU = r15.U();
                w0 w0Var = l.f6605a;
                Object objE = objU;
                if (objU == w0Var) {
                    objE = androidx.camera.camera2.internal.l.e(r15);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objE;
                boolean zG = r15.g(hVar);
                Object objU2 = r15.U();
                if (zG || objU2 == w0Var) {
                    objU2 = new f(hVar, r6);
                    r15.t0(objU2);
                }
                n nVar2 = nVar;
                x.g(hVar.f66739a, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.SPECIAL_BUTTON_TEXT, p.i(nVar2, lVar, null, false, null, null, (Function0) objU2, 28), 0, null, 0, false, null, false, null, null, null, r15, 432, 0, 8176);
                z = true;
                r6 = r6 == true ? 1 : 0;
                nVar = nVar2;
                i3 = i3;
                i5 = i6;
            }
            r15.s(r6);
            r15.s(true);
        } else {
            r15.c0();
        }
        y1 y1VarW = r15.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.mrocart.n(i2, 5, list);
        }
    }
}
