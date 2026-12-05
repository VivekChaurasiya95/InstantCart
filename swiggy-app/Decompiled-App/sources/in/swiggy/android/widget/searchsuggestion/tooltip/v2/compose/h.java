package in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e0;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements e0 {
    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(final c2 c2Var, final k0 k0Var, final y yVar, m mVar, final int i2) {
        int i3;
        final y yVar2;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1645763458);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            c cVar = c2Var instanceof c ? (c) c2Var : null;
            if (cVar == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.g
                        public final /* synthetic */ h b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = i4;
                            int i6 = i2;
                            switch (i5) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i6 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i6 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            yVar2 = yVar;
            boolean z = true;
            String str = cVar.f78309c;
            int i5 = i3 & 896;
            boolean z2 = i5 == 256;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new SuggestionTooltipV2WidgetRenderer$Render$1$1(yVar2, null);
                i0Var.t0(objU);
            }
            j.g(i0Var, str, (Function2) objU);
            if (i5 != 256) {
                z = false;
            }
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.menu.header.compose.e0(yVar2, 23);
                i0Var.t0(objU2);
            }
            f.a(cVar, (Function0) objU2, null, i0Var, 0);
        } else {
            yVar2 = yVar;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i6 = 1;
            y1VarW2.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.g
                public final /* synthetic */ h b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = i6;
                    int i8 = i2;
                    switch (i7) {
                        case 0:
                            ((Integer) obj2).getClass();
                            this.b.a(c2Var, k0Var, yVar2, (m) obj, j.t(i8 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            this.b.a(c2Var, k0Var, yVar2, (m) obj, j.t(i8 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }
}
