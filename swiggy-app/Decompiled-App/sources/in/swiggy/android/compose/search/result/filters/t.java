package in.swiggy.android.compose.search.result.filters;

import android.content.Context;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes5.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f36827a = new Regex("\\{\\{.*?\\}\\}");

    public static final void a(final String str, final n nVar, final Function0 function0, final Function0 function1, final Function1 function2, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        y1 y1VarW;
        Function2 function3;
        int i4;
        Object searchOneFilterTooltipKt$SearchOneFilterTooltip$2$1;
        h1 h1Var;
        function1.getClass();
        function2.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1141040055);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var2.g(nVar) : i0Var2.i(nVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.i(function2) ? 16384 : 8192;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            h1 h1VarW = androidx.compose.runtime.t.w(function0, i0Var2);
            h1 h1VarW2 = androidx.compose.runtime.t.w(function1, i0Var2);
            h1 h1VarW3 = androidx.compose.runtime.t.w(function2, i0Var2);
            y2 y2Var = (y2) i0Var2.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var2.t0(objU);
            }
            h1 h1Var2 = (h1) objU;
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            int i5 = (int) (((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b)).getResources().getDisplayMetrics().widthPixels * 0.8f);
            int iS = dVar.S(9.0f);
            boolean zE = i0Var2.e(iS);
            Object objU2 = i0Var2.U();
            if (zE || objU2 == w0Var) {
                objU2 = new s(iS);
                i0Var2.t0(objU2);
            }
            s sVar = (s) objU2;
            boolean z = ((Boolean) y2Var.getValue()).booleanValue() && ((Boolean) ((Function0) h1VarW.getValue()).invoke()).booleanValue();
            boolean zG = i0Var2.g(y2Var) | i0Var2.g(h1VarW) | i0Var2.g(h1VarW3);
            Object objU3 = i0Var2.U();
            if (zG || objU3 == w0Var) {
                i4 = 0;
                objU3 = new o(y2Var, h1VarW, h1VarW3, 0);
                i0Var2.t0(objU3);
            } else {
                i4 = 0;
            }
            coil3.svg.internal.a.a(z, (Function0) objU3, i0Var2, i4, i4);
            Unit unit = Unit.f87273a;
            boolean zG2 = i0Var2.g(y2Var) | i0Var2.g(h1VarW) | i0Var2.g(h1VarW2);
            Object objU4 = i0Var2.U();
            if (zG2 || objU4 == w0Var) {
                searchOneFilterTooltipKt$SearchOneFilterTooltip$2$1 = new SearchOneFilterTooltipKt$SearchOneFilterTooltip$2$1(y2Var, h1Var2, h1VarW, h1VarW2, null);
                h1Var = h1VarW;
                i0Var2.t0(searchOneFilterTooltipKt$SearchOneFilterTooltip$2$1);
            } else {
                searchOneFilterTooltipKt$SearchOneFilterTooltip$2$1 = objU4;
                h1Var = h1VarW;
            }
            androidx.compose.runtime.j.g(i0Var2, unit, (Function2) searchOneFilterTooltipKt$SearchOneFilterTooltip$2$1);
            if (((Boolean) y2Var.getValue()).booleanValue() && ((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                androidx.compose.ui.window.v vVar = new androidx.compose.ui.window.v(14, false, false, false);
                boolean zG3 = i0Var2.g(y2Var) | i0Var2.g(h1Var) | i0Var2.g(h1VarW3);
                Object objU5 = i0Var2.U();
                if (zG3 || objU5 == w0Var) {
                    objU5 = new o(y2Var, h1Var, h1VarW3, 1);
                    i0Var2.t0(objU5);
                }
                androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(752526041, new q(h1Var2, dVar, nVar, i5, y2Var, h1Var, h1VarW3, str), i0Var2);
                i0Var = i0Var2;
                androidx.compose.ui.window.f.a(sVar, (Function0) objU5, vVar, fVarD, i0Var, 3456, 0);
            } else {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                final int i6 = 0;
                function3 = new Function2() { // from class: in.swiggy.android.compose.search.result.filters.p
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i7 = i6;
                        int i8 = i2;
                        switch (i7) {
                            case 0:
                                ((Integer) obj2).getClass();
                                t.a(str, nVar, function0, function1, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i8 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                t.a(str, nVar, function0, function1, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i8 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function3;
        }
        i0Var = i0Var2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i7 = 1;
            function3 = new Function2() { // from class: in.swiggy.android.compose.search.result.filters.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = i7;
                    int i9 = i2;
                    switch (i8) {
                        case 0:
                            ((Integer) obj2).getClass();
                            t.a(str, nVar, function0, function1, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i9 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            t.a(str, nVar, function0, function1, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i9 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function3;
        }
    }
}
