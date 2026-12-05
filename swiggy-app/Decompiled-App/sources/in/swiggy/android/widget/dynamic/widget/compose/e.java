package in.swiggy.android.widget.dynamic.widget.compose;

import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.android.exoplayer2.text.cea.i;
import com.swiggy.android.dw.renderer.compose.h;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.dynamic.widget.compose.kit.DwBadgeSeparatorUi$Kind;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f71119a = new c(0);

    public static final void a(final in.swiggy.android.widget.dynamic.widget.compose.kit.a aVar, m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1340087660);
        int i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        final int i4 = 1;
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            h1 h1VarN = coil3.network.g.N(aVar.b, i0Var);
            Object value = h1VarN.getValue();
            boolean zG = ((i3 & 14) == 4) | i0Var.g(h1VarN);
            Object objU = i0Var.U();
            if (zG || objU == l.f6605a) {
                objU = new DwBadgeSlotStripKt$DwBadge$1$1(h1VarN, aVar, null);
                i0Var.t0(objU);
            }
            j.g(i0Var, value, (Function2) objU);
            com.swiggy.android.dw.schema.model.v2.l lVar = (com.swiggy.android.dw.schema.model.v2.l) h1VarN.getValue();
            if (lVar == null) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(aVar, i2, i5) { // from class: in.swiggy.android.widget.dynamic.widget.compose.b

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f71116a;
                        public final /* synthetic */ in.swiggy.android.widget.dynamic.widget.compose.kit.a b;

                        {
                            this.f71116a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f71116a;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    e.a(this.b, mVar2, j.t(1));
                                    break;
                                default:
                                    e.a(this.b, mVar2, j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                com.swiggy.android.dw.renderer.compose.c.a((h) aVar.f71234c.invoke(f71119a), new i(lVar).z(aVar.f71235d), i0Var, 8);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(aVar, i2, i4) { // from class: in.swiggy.android.widget.dynamic.widget.compose.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f71116a;
                public final /* synthetic */ in.swiggy.android.widget.dynamic.widget.compose.kit.a b;

                {
                    this.f71116a = i4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f71116a;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            e.a(this.b, mVar2, j.t(1));
                            break;
                        default:
                            e.a(this.b, mVar2, j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void b(in.swiggy.android.widget.dynamic.widget.compose.kit.b bVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1758175915);
        int i3 = i2 | (i0Var.g(bVar) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            DwBadgeSeparatorUi$Kind dwBadgeSeparatorUi$Kind = bVar.f71237a;
            float f2 = bVar.f71240e;
            int i4 = d.f71118a[dwBadgeSeparatorUi$Kind.ordinal()];
            n nVar = n.b;
            if (i4 == 1) {
                x0.t(i0Var, 692644424, nVar, f2, i0Var);
                String str = bVar.b;
                if (str == null) {
                    str = "";
                }
                TextStyleV2 textStyleV2 = bVar.f71239d;
                if (textStyleV2 == null) {
                    textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                }
                TextColor textColor = bVar.f71238c;
                if (textColor == null) {
                    textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
                x.g(str, textStyleV2, textColor, null, 1, null, 0, false, null, false, null, null, null, i0Var, 24576, 0, 8168);
                com.swiggy.gandalf.widgets.v2.h.v(nVar, f2, i0Var, false);
            } else {
                if (i4 != 2) {
                    throw w.y(1684909509, i0Var, false);
                }
                x0.t(i0Var, 1684927173, nVar, f2, i0Var);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(bVar, i2, 27);
        }
    }

    public static final void c(final in.swiggy.android.widget.dynamic.widget.compose.kit.c cVar, final q qVar, androidx.compose.foundation.layout.g gVar, m mVar, final int i2, final int i3) {
        int i4;
        final androidx.compose.foundation.layout.g gVar2;
        y1 y1VarW;
        Function2 function2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(260779516);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(cVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.g(gVar) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.foundation.layout.g gVar3 = i5 != 0 ? k.f3586a : gVar;
            if (cVar == null || cVar.f71241a.isEmpty()) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i6 = 0;
                final androidx.compose.foundation.layout.g gVar4 = gVar3;
                function2 = new Function2() { // from class: in.swiggy.android.widget.dynamic.widget.compose.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i6) {
                            case 0:
                                ((Integer) obj2).getClass();
                                e.c(cVar, qVar, gVar4, (m) obj, j.t(i2 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                e.c(cVar, qVar, gVar4, (m) obj, j.t(i2 | 1), i3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-1531880276, new in.swiggy.android.mvvm.viewmodels.address.e(cVar, 26), i0Var);
                if (cVar.f71242c) {
                    i0Var.j0(-712706658);
                    int i7 = i4 >> 3;
                    z2.c(qVar, gVar3, new androidx.compose.foundation.layout.h(4.0f, true, new c0(false)), null, 0, 0, androidx.compose.runtime.internal.g.d(-1729096219, new in.swiggy.android.dogallery.ui.gallery.tab.a(fVarD, 19), i0Var), i0Var, (i7 & 14) | 1573248 | (i7 & 112), 56);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-712369223);
                    int i8 = i4 >> 3;
                    i2 i2VarA = g2.a(gVar3, androidx.compose.ui.b.f6888k, i0Var, ((((i8 & 112) | ((i8 & 14) | 384)) >> 3) & 14) | 48);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                    j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    fVarD.invoke(i0Var, 6);
                    i0Var.s(true);
                    i0Var.s(false);
                }
                gVar2 = gVar3;
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        gVar2 = gVar;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i9 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.widget.dynamic.widget.compose.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (i9) {
                        case 0:
                            ((Integer) obj2).getClass();
                            e.c(cVar, qVar, gVar2, (m) obj, j.t(i2 | 1), i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            e.c(cVar, qVar, gVar2, (m) obj, j.t(i2 | 1), i3);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }
}
