package in.swiggy.android.search.navigation.tabs.compose;

import android.view.View;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.search.result.overlays.n0;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.x;
import in.swiggy.android.dls.compose.theme.y;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public abstract class o {
    public static final void a(p pVar, l2 l2Var, y2 y2Var, int i2, int i3, Map map, Function1 function1, androidx.compose.runtime.m mVar, int i4) {
        int i5;
        y2 y2Var2;
        int i6;
        int i7;
        i0 i0Var = (i0) mVar;
        i0Var.l0(420622706);
        if ((i4 & 6) == 0) {
            i5 = (i0Var.g(pVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var.g(l2Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            y2Var2 = y2Var;
            i5 |= i0Var.g(y2Var2) ? 256 : 128;
        } else {
            y2Var2 = y2Var;
        }
        if ((i4 & 3072) == 0) {
            i6 = i2;
            i5 |= i0Var.e(i6) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            i6 = i2;
        }
        if ((i4 & 24576) == 0) {
            i7 = i3;
            i5 |= i0Var.e(i7) ? 16384 : 8192;
        } else {
            i7 = i3;
        }
        if ((196608 & i4) == 0) {
            i5 |= i0Var.i(map) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i4) == 0) {
            i5 |= i0Var.i(function1) ? 1048576 : 524288;
        }
        if (i0Var.Z(i5 & 1, (599187 & i5) != 599186)) {
            h1 h1VarW = t.w(function1, i0Var);
            Object[] objArr = {pVar.f63432a, l2Var, Integer.valueOf(i6), Integer.valueOf(i7)};
            boolean zI = ((i5 & 14) == 4) | ((i5 & 112) == 32) | i0Var.i(map) | ((i5 & 896) == 256) | ((i5 & 7168) == 2048) | ((i5 & 57344) == 16384) | i0Var.g(h1VarW);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1 simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1 = new SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1(l2Var, pVar, map, y2Var2, i2, i7, h1VarW, null);
                i0Var.t0(simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1);
                objU = simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k(pVar, l2Var, y2Var, i2, i3, map, function1, i4);
        }
    }

    public static final void b(c cVar, boolean z, Function0 function0, Function0 function1, q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        q qVarA;
        int i3;
        int i4;
        long jE;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1702462204);
        int i5 = i2 | (i0Var2.g(cVar) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128) | (i0Var2.i(function1) ? 2048 : 1024) | (i0Var2.g(qVar) ? 16384 : 8192);
        if (i0Var2.Z(i5 & 1, (i5 & 9363) != 9362)) {
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(z ? a.search_navigation_tab_selected_description : a.search_navigation_tab_unselected_description, new Object[]{cVar.b}, i0Var2);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, a.search_navigation_tab_select_action);
            TextColor textColor = z ? cVar.f63398c : cVar.f63399d;
            i0Var2.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) i0Var2.k(z2Var);
            i0Var2.s(false);
            d0Var.getClass();
            i0Var2.j0(49132942);
            x xVar = (x) i0Var2.k(y.f44895a);
            i0Var2.s(false);
            xVar.getClass();
            boolean z2 = ((i5 & 7168) == 2048) | ((i5 & 896) == 256);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new in.swiggy.address.v5.ui.permissionCard.c(function0, function1, 3);
                i0Var2.t0(objU);
            }
            Function0 function2 = (Function0) objU;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z) {
                i0Var2.j0(-1216292864);
                boolean zG = i0Var2.g(strZ);
                Object objU2 = i0Var2.U();
                if (zG || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.header_widget.c(strZ, 8);
                    i0Var2.t0(objU2);
                }
                qVarA = r.a(nVar, (Function1) objU2);
                i0Var2.s(false);
            } else {
                i0Var2.j0(-1216182442);
                boolean zG2 = i0Var2.g(strZ) | i0Var2.g(strA) | i0Var2.g(function2);
                Object objU3 = i0Var2.U();
                if (zG2 || objU3 == w0Var) {
                    objU3 = new h(0, strZ, strA, function2);
                    i0Var2.t0(objU3);
                }
                qVarA = r.a(nVar, (Function1) objU3);
                i0Var2.s(false);
            }
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.z(qVar, null, 3), "tab_itemlayout");
            i0Var2.j0(1043118094);
            d0 d0Var2 = (d0) i0Var2.k(z2Var);
            i0Var2.s(false);
            d0Var2.getClass();
            q qVarO = androidx.compose.foundation.layout.k.o(qVarJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            String str = cVar.f63397a;
            boolean zG3 = i0Var2.g(function2);
            Object objU4 = i0Var2.U();
            if (zG3 || objU4 == w0Var) {
                objU4 = new n(function2, 1);
                i0Var2.t0(objU4);
            }
            q qVarThen = f0.b(qVarO, str, function2, (PointerInputEventHandler) objU4).then(qVarA);
            boolean zD = i0Var2.d(4.0f);
            Object objU5 = i0Var2.U();
            if (zD || objU5 == w0Var) {
                i3 = 1;
                objU5 = new n0(i3);
                i0Var2.t0(objU5);
            } else {
                i3 = 1;
            }
            z0 z0Var = (z0) objU5;
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            String str2 = cVar.b;
            TextColor textColor2 = textColor;
            com.facebook.internal.x.g(str2, z ? TextStyleV2.BODY1_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_REGULAR, textColor2, in.swiggy.android.widget.compose.kit.e.j(nVar, "tab_item_text"), 0, null, 0, false, null, false, null, null, null, i0Var2, 0, 0, 8176);
            i0Var = i0Var2;
            q qVarA2 = androidx.compose.ui.draw.n.a(nVar, androidx.compose.foundation.shape.g.d(4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12));
            if (z) {
                i0Var.j0(643094404);
                jE = androidx.compose.ui.text.android.k.e(textColor2, i0Var);
                i4 = 0;
                i0Var.s(false);
            } else {
                i4 = 0;
                i0Var.j0(643174694);
                i0Var.s(false);
                jE = a0.f7014j;
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA2, jE, androidx.compose.ui.graphics.i0.b), i0Var, i4);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(cVar, z, function0, function1, qVar, i2, 8);
        }
    }

    public static final void c(p pVar, Function1 function1, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1827497119);
        int i3 = (i0Var.g(pVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zI = i0Var.i(view);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.food.utils.a(view, 3);
                i0Var.t0(objU);
            }
            d(pVar, function1, (Function0) objU, null, i0Var, (i3 & 126) | 3072);
            qVar2 = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(pVar, function1, qVar2, i2, 5);
        }
    }

    public static final void d(final p pVar, final Function1 function1, final Function0 function0, l2 l2Var, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        i0 i0Var;
        final l2 l2Var2;
        y1 y1VarW;
        Function2 function2;
        final l2 l2VarF;
        int i4;
        function1.getClass();
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1441117222);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(pVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(androidx.compose.ui.n.b) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= 8192;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var2.e0();
            if ((i2 & 1) == 0 || i0Var2.F()) {
                l2VarF = f2.f(i0Var2);
                i4 = i3 & (-57345);
            } else {
                i0Var2.c0();
                i4 = i3 & (-57345);
                l2VarF = l2Var;
            }
            i0Var2.t();
            kotlinx.collections.immutable.b bVar = pVar.f63432a;
            if (bVar.size() < 2) {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.search.navigation.tabs.compose.i
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i6 = i5;
                        int i7 = i2;
                        switch (i6) {
                            case 0:
                                ((Integer) obj2).getClass();
                                o.d(pVar, function1, function0, l2VarF, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                o.d(pVar, function1, function0, l2VarF, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                l2 l2Var3 = l2VarF;
                boolean zG = i0Var2.g(bVar);
                Object objU = i0Var2.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (zG || objU == w0Var) {
                    objU = new s();
                    i0Var2.t0(objU);
                }
                s sVar = (s) objU;
                Object objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.compose.runtime.j.p(0);
                    i0Var2.t0(objU2);
                }
                g1 g1Var = (g1) objU2;
                i0Var2.j0(1043118094);
                z2 z2Var = e0.f44707a;
                d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (d0) i0Var2.k(z2Var), 1043118094, z2Var);
                i0Var2.s(false);
                d0Var.getClass();
                z2 z2Var2 = i1.f8066h;
                int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var2)).S(16.0f);
                int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var2)).S(16.0f);
                h1 h1VarW = t.w(function1, i0Var2);
                a(pVar, l2Var3, g1Var, iS, iS2, sVar, function1, i0Var2, (i4 & 14) | 384 | ((i4 << 15) & 3670016));
                i0Var = i0Var2;
                in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.TextViewParity, androidx.compose.runtime.internal.g.d(1479973777, new j(h1VarW, l2Var3, g1Var, pVar, sVar, function0, 0), i0Var), i0Var, 54, 0);
                l2Var2 = l2Var3;
            }
            y1VarW.f6839d = function2;
        }
        i0Var = i0Var2;
        i0Var.c0();
        l2Var2 = l2Var;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.search.navigation.tabs.compose.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = i6;
                    int i8 = i2;
                    switch (i7) {
                        case 0:
                            ((Integer) obj2).getClass();
                            o.d(pVar, function1, function0, l2Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i8 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            o.d(pVar, function1, function0, l2Var2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i8 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }
}
