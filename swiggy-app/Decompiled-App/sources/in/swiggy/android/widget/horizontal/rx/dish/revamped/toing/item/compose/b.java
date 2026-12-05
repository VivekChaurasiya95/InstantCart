package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose;

import android.content.Context;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.material.f0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.core.File;
import com.facebook.appevents.iap.t;
import com.facebook.internal.x;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.a1;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e0;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.grid.dish.first.compose.kit.m0;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import in.swiggy.android.widget.lottie.compose.i;
import in.swiggy.android.widget.menu.reorder.compose.a0;
import in.swiggy.android.widget.menu.reorder.compose.d0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73371a;

    private final void b(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        i0 i0Var;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-403870771);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(yVar) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 131) != 130)) {
            a0 a0Var = (a0) c2Var;
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.widget.dish.compose.a(yVar, 9);
                i0Var2.t0(objU);
            }
            Function1 function1 = (Function1) objU;
            boolean z2 = i4 == 256;
            Object objU2 = i0Var2.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.dish.compose.a(yVar, 10);
                i0Var2.t0(objU2);
            }
            Function1 function2 = (Function1) objU2;
            boolean z3 = i4 == 256;
            Object objU3 = i0Var2.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.dish.compose.a(yVar, 11);
                i0Var2.t0(objU3);
            }
            Function1 function3 = (Function1) objU3;
            boolean z4 = i4 == 256;
            Object objU4 = i0Var2.U();
            if (z4 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.widget.dish.compose.a(yVar, 12);
                i0Var2.t0(objU4);
            }
            Function1 function4 = (Function1) objU4;
            int i5 = i3 & 14;
            boolean z5 = (i4 == 256) | (i5 == 4);
            Object objU5 = i0Var2.U();
            if (z5 || objU5 == w0Var) {
                objU5 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(20, yVar, a0Var);
                i0Var2.t0(objU5);
            }
            Function1 function5 = (Function1) objU5;
            boolean z6 = i4 == 256;
            Object objU6 = i0Var2.U();
            if (z6 || objU6 == w0Var) {
                objU6 = new in.swiggy.android.widget.dish.compose.a(yVar, 13);
                i0Var2.t0(objU6);
            }
            Function1 function6 = (Function1) objU6;
            boolean z7 = i4 == 256;
            Object objU7 = i0Var2.U();
            if (z7 || objU7 == w0Var) {
                objU7 = new in.swiggy.android.widget.dish.compose.a(yVar, 14);
                i0Var2.t0(objU7);
            }
            Function1 function7 = (Function1) objU7;
            boolean z8 = i4 == 256;
            Object objU8 = i0Var2.U();
            if (z8 || objU8 == w0Var) {
                objU8 = new in.swiggy.android.widget.discovery.facets.compose.a(yVar, 4);
                i0Var2.t0(objU8);
            }
            i0Var = i0Var2;
            in.swiggy.android.widget.menu.reorder.compose.y.b(a0Var, null, function1, function2, function3, function4, function5, function6, function7, (Function2) objU8, i0Var, i5);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 25, this, c2Var, k0Var, yVar);
        }
    }

    private final void c(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1803052209);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.menu.vertical.item.compose.kit.e eVar = (in.swiggy.android.widget.menu.vertical.item.compose.kit.e) c2Var;
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 3);
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            boolean z2 = i4 == 256;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 4);
                i0Var.t0(objU2);
            }
            Function0 function1 = (Function0) objU2;
            boolean z3 = i4 == 256;
            Object objU3 = i0Var.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 5);
                i0Var.t0(objU3);
            }
            in.swiggy.android.orderdetails.utils.b.c(eVar, null, function0, function1, (Function0) objU3, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 28, this, c2Var, k0Var, yVar);
        }
    }

    private final void d(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(13399384);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.discovery.b.e((in.swiggy.android.widget.page.header.compose.a) c2Var, yVar, null, i0Var, ((i3 >> 3) & 112) | (i3 & 14));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 29, this, c2Var, k0Var, yVar);
        }
    }

    private final void e(final c2 c2Var, final k0 k0Var, final y yVar, m mVar, final int i2) {
        int i3;
        y yVar2;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1701599990);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.page.section.navigator.compose.kit.e eVar = c2Var instanceof in.swiggy.android.widget.page.section.navigator.compose.kit.e ? (in.swiggy.android.widget.page.section.navigator.compose.kit.e) c2Var : null;
            if (eVar == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.page.section.navigator.compose.a
                        public final /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b b;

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
            com.facebook.appevents.internal.e.e(eVar.f76070k, androidx.compose.runtime.internal.g.d(-986341889, new in.swiggy.android.widget.page.section.navigator.compose.b(eVar, yVar2), i0Var), i0Var, 48);
        } else {
            yVar2 = yVar;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final y yVar3 = yVar2;
            final int i5 = 1;
            y1VarW2.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.page.section.navigator.compose.a
                public final /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i5;
                    int i7 = i2;
                    switch (i6) {
                        case 0:
                            ((Integer) obj2).getClass();
                            this.b.a(c2Var, k0Var, yVar3, (m) obj, j.t(i7 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            this.b.a(c2Var, k0Var, yVar3, (m) obj, j.t(i7 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    private final void f(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1198020841);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            q qVarE = n2.e(n.b, 1.0f);
            int i4 = ((in.swiggy.android.widget.pagination.compose.b) c2Var).f76079d;
            if (i4 < 0) {
                i4 = 0;
            }
            q qVarG = n2.g(qVarE, i4);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            n1.a(i0Var, p.d(qVarG, wVar.r0(), androidx.compose.ui.graphics.i0.b));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 0, this, c2Var, k0Var, yVar);
        }
    }

    private final void g(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1085455475);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            b0.i(wVar.I(), androidx.compose.ui.graphics.a0.f7014j, i0Var, 390);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 1, this, c2Var, k0Var, yVar);
        }
    }

    private final void h(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(116561403);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.widget.pagination.compose.j.pagination_retry_content_description);
            q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 23.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 62.0f, 5);
            boolean z = (i3 & 896) == 256;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 6);
                i0Var.t0(objU);
            }
            q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarO, (Function0) objU);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            f0.c(qVarC, androidx.compose.foundation.shape.g.b(18.0f), wVar.Q1(), null, 4.0f, androidx.compose.runtime.internal.g.d(-1554843932, new in.swiggy.android.widget.pagination.compose.f(strA), i0Var), i0Var, 1769472, 24);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 2, this, c2Var, k0Var, yVar);
        }
    }

    private final void i(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2009079905);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(c2Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            in.swiggy.android.widget.pagination.compose.g gVar = (in.swiggy.android.widget.pagination.compose.g) c2Var;
            String str = gVar.f76086e;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            n nVar = n.b;
            if (str == null || StringsKt.T(str)) {
                i0Var.j0(-2129993783);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(gVar.f76085d, i0Var, 0);
                q qVarA = androidx.compose.foundation.layout.c.a(Float.intBitsToFloat((int) (cVarA0.i() >> 32)) / Float.intBitsToFloat((int) (cVarA0.i() & 4294967295L)), n2.e(nVar, 1.0f), false);
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                p.a(cVarA0, null, p.d(qVarA, wVar.r0(), u0Var), null, o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
            } else {
                i0Var.j0(-2129491242);
                String str2 = gVar.f76086e;
                q qVarE = n2.e(nVar, 1.0f);
                i0Var.j0(468356887);
                w wVar2 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                coil.compose.l.a(str2, null, p.d(qVarE, wVar2.r0(), u0Var), null, null, o.f7681d, null, i0Var, 1572912, 952);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 3, this, c2Var, k0Var, yVar);
        }
    }

    private final void j(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(2014572486);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.clustercard.di.a.d((in.swiggy.android.widget.paybill.generation.compose.p) c2Var, yVar, null, null, i0Var, (i3 & 14) | ((i3 >> 3) & 112), 12);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 4, this, c2Var, k0Var, yVar);
        }
    }

    private final void k(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        c2Var.getClass();
        k0Var.getClass();
        a1 a1Var = k0Var.f69919d;
        yVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1262047406);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(k0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.widget.primary.filters.compose.kit.l lVar = (in.swiggy.android.widget.primary.filters.compose.kit.l) c2Var;
            y2 y2Var = a1Var.b;
            float fFloatValue = y2Var != null ? ((Number) y2Var.getValue()).floatValue() : 1.0f;
            boolean z = a1Var.f69847a;
            int i4 = i3 & 896;
            boolean z2 = ((i3 & 112) == 32) | (i4 == 256);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new in.swiggy.android.widget.animated.carousel.compose.factory.a(24, yVar, k0Var);
                i0Var.t0(objU);
            }
            Function1 function1 = (Function1) objU;
            boolean z3 = i4 == 256;
            Object objU2 = i0Var.U();
            if (z3 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 12);
                i0Var.t0(objU2);
            }
            Function0 function0 = (Function0) objU2;
            boolean z4 = i4 == 256;
            Object objU3 = i0Var.U();
            if (z4 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.dish.compose.a(yVar, 16);
                i0Var.t0(objU3);
            }
            Function1 function2 = (Function1) objU3;
            boolean z5 = i4 == 256;
            Object objU4 = i0Var.U();
            if (z5 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.widget.dish.compose.a(yVar, 17);
                i0Var.t0(objU4);
            }
            in.swiggy.android.widget.primary.filters.compose.l.h(lVar, function1, function0, function2, (Function1) objU4, null, fFloatValue, z, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 5, this, c2Var, k0Var, yVar);
        }
    }

    private final void l(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(-533563508);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.quick.item.compose.kit.j jVar = ((in.swiggy.android.widget.quick.item.compose.kit.k) c2Var).f76548f;
            boolean z = (i3 & 896) == 256;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 13);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.instamart.item.kit.marker.c.f(null, jVar, null, (Function0) objU, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 6, this, c2Var, k0Var, yVar);
        }
    }

    private final void m(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        i0 i0Var;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1917875669);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(yVar) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.quick.item.compose.kit.l lVar = ((in.swiggy.android.widget.quick.item.compose.kit.m) c2Var).f76565f;
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 14);
                i0Var2.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            boolean z2 = i4 == 256;
            Object objU2 = i0Var2.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 15);
                i0Var2.t0(objU2);
            }
            Function0 function1 = (Function0) objU2;
            boolean z3 = i4 == 256;
            Object objU3 = i0Var2.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 16);
                i0Var2.t0(objU3);
            }
            Function0 function2 = (Function0) objU3;
            boolean z4 = i4 == 256;
            Object objU4 = i0Var2.U();
            if (z4 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.widget.dish.compose.a(yVar, 18);
                i0Var2.t0(objU4);
            }
            Function1 function3 = (Function1) objU4;
            boolean z5 = i4 == 256;
            Object objU5 = i0Var2.U();
            if (z5 || objU5 == w0Var) {
                objU5 = new in.swiggy.android.widget.dish.compose.a(yVar, 19);
                i0Var2.t0(objU5);
            }
            Function1 function4 = (Function1) objU5;
            boolean z6 = i4 == 256;
            Object objU6 = i0Var2.U();
            if (z6 || objU6 == w0Var) {
                objU6 = new in.swiggy.android.widget.dish.compose.a(yVar, 20);
                i0Var2.t0(objU6);
            }
            Function1 function5 = (Function1) objU6;
            boolean z7 = i4 == 256;
            Object objU7 = i0Var2.U();
            if (z7 || objU7 == w0Var) {
                objU7 = new in.swiggy.android.widget.dish.compose.a(yVar, 21);
                i0Var2.t0(objU7);
            }
            i0Var = i0Var2;
            in.swiggy.android.widget.quick.item.compose.e.f(null, lVar, null, function0, function1, function2, function3, function4, function5, (Function1) objU7, i0Var, 0);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 7, this, c2Var, k0Var, yVar);
        }
    }

    private final void n(c2 c2Var, k0 k0Var, final y yVar, m mVar, int i2) {
        int i3;
        i0 i0Var;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1150762619);
        final int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(yVar) ? 256 : 128;
        }
        final int i5 = 0;
        final int i6 = 1;
        if (i0Var2.Z(i3 & 1, (i3 & 131) != 130)) {
            final in.swiggy.android.widget.rdg.compose.kit.a aVar = (in.swiggy.android.widget.rdg.compose.kit.a) c2Var;
            in.swiggy.android.widget.grid.dish.first.compose.kit.a aVarA = in.swiggy.android.widget.grid.dish.first.compose.kit.a.a(aVar.f76635e, ((androidx.compose.ui.unit.g) i0Var2.k(in.swiggy.android.widget.rdg.compose.c.f76590a)).f8729a);
            int i7 = i3 & 896;
            int i8 = i3 & 14;
            boolean z = (i7 == 256) | (i8 == 4);
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new Function0() { // from class: in.swiggy.android.widget.rdg.compose.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i9 = i5;
                        in.swiggy.android.widget.rdg.compose.kit.a aVar2 = aVar;
                        y yVar2 = yVar;
                        switch (i9) {
                            case 0:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.e(aVar2.f76634d));
                                break;
                            case 1:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.d(aVar2.f76634d));
                                break;
                            case 2:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.b(aVar2.f76634d));
                                break;
                            default:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.c(aVar2.f76634d));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            boolean z2 = (i7 == 256) | (i8 == 4);
            Object objU2 = i0Var2.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new Function0() { // from class: in.swiggy.android.widget.rdg.compose.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i9 = i6;
                        in.swiggy.android.widget.rdg.compose.kit.a aVar2 = aVar;
                        y yVar2 = yVar;
                        switch (i9) {
                            case 0:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.e(aVar2.f76634d));
                                break;
                            case 1:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.d(aVar2.f76634d));
                                break;
                            case 2:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.b(aVar2.f76634d));
                                break;
                            default:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.c(aVar2.f76634d));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU2);
            }
            Function0 function1 = (Function0) objU2;
            boolean z3 = (i7 == 256) | (i8 == 4);
            Object objU3 = i0Var2.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new Function0() { // from class: in.swiggy.android.widget.rdg.compose.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i9 = i4;
                        in.swiggy.android.widget.rdg.compose.kit.a aVar2 = aVar;
                        y yVar2 = yVar;
                        switch (i9) {
                            case 0:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.e(aVar2.f76634d));
                                break;
                            case 1:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.d(aVar2.f76634d));
                                break;
                            case 2:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.b(aVar2.f76634d));
                                break;
                            default:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.c(aVar2.f76634d));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU3);
            }
            Function0 function2 = (Function0) objU3;
            boolean z4 = (i7 == 256) | (i8 == 4);
            Object objU4 = i0Var2.U();
            if (z4 || objU4 == w0Var) {
                final int i9 = 3;
                objU4 = new Function0() { // from class: in.swiggy.android.widget.rdg.compose.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i10 = i9;
                        in.swiggy.android.widget.rdg.compose.kit.a aVar2 = aVar;
                        y yVar2 = yVar;
                        switch (i10) {
                            case 0:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.e(aVar2.f76634d));
                                break;
                            case 1:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.d(aVar2.f76634d));
                                break;
                            case 2:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.b(aVar2.f76634d));
                                break;
                            default:
                                yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.c(aVar2.f76634d));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU4);
            }
            i0Var = i0Var2;
            in.swiggy.android.widget.grid.dish.first.compose.j.i(aVarA, null, null, function0, function1, null, function2, (Function0) objU4, null, 4.0f, i0Var, 805306368, 294);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 8, this, c2Var, k0Var, yVar);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(final c2 c2Var, final k0 k0Var, final y yVar, m mVar, final int i2) {
        int i3;
        int i4;
        i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        RiveAnimationView riveAnimationView;
        boolean z;
        i0 i0Var2;
        y1 y1VarW2;
        Function2 function3;
        y1 y1VarW3;
        Function2 function4;
        boolean z2;
        i0 i0Var3;
        int i5 = this.f73371a;
        n nVar = n.b;
        w0 w0Var = l.f6605a;
        boolean z3 = true;
        final int i6 = 0;
        final int i7 = 2;
        switch (i5) {
            case 0:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var4 = (i0) mVar;
                i0Var4.l0(-1655386925);
                if ((i2 & 6) == 0) {
                    i3 = i2 | (i0Var4.g(c2Var) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 384) == 0) {
                    i3 |= i0Var4.g(yVar) ? 256 : 128;
                }
                if (i0Var4.Z(i3 & 1, (i3 & 131) != 130)) {
                    g.a((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.h) c2Var, yVar.f69998a, null, i0Var4, i3 & 14);
                } else {
                    i0Var4.c0();
                }
                y1 y1VarW4 = i0Var4.w();
                if (y1VarW4 != null) {
                    y1VarW4.f6839d = new t0(i2, 9, this, c2Var, k0Var, yVar);
                }
                break;
            case 1:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var5 = (i0) mVar;
                i0Var5.l0(-1186357050);
                if ((i2 & 6) == 0) {
                    i4 = i2 | (i0Var5.g(c2Var) ? 4 : 2);
                } else {
                    i4 = i2;
                }
                if ((i2 & 384) == 0) {
                    i4 |= i0Var5.g(yVar) ? 256 : 128;
                }
                if (i0Var5.Z(i4 & 1, (i4 & 131) != 130)) {
                    in.swiggy.android.widget.image.compose.f fVar = (in.swiggy.android.widget.image.compose.f) c2Var;
                    com.facebook.appevents.ml.g.c(fVar.f73548c, fVar.f73554i, fVar.f73549d, fVar.f73552g, fVar.f73553h, yVar, fVar.f73555j, fVar.f73556k, fVar.f73557l, in.swiggy.android.widget.compose.kit.e.m(fVar.f73550e, fVar.f73551f, i0Var5), i0Var5, 458752 & (i4 << 9));
                } else {
                    i0Var5.c0();
                }
                y1 y1VarW5 = i0Var5.w();
                if (y1VarW5 != null) {
                    y1VarW5.f6839d = new t0(i2, 11, this, c2Var, k0Var, yVar);
                }
                break;
            case 2:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var6 = (i0) mVar;
                i0Var6.l0(-661902537);
                int i8 = (i2 & 6) == 0 ? (i0Var6.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i8 |= i0Var6.g(yVar) ? 256 : 128;
                }
                if (i0Var6.Z(i8 & 1, (i8 & 131) != 130)) {
                    in.swiggy.android.widget.label.compose.f fVar2 = c2Var instanceof in.swiggy.android.widget.label.compose.f ? (in.swiggy.android.widget.label.compose.f) c2Var : null;
                    if (fVar2 == null) {
                        y1VarW = i0Var6.w();
                        if (y1VarW != null) {
                            final int i9 = 0;
                            function2 = new Function2(this) { // from class: in.swiggy.android.widget.label.compose.h
                                public final /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i10 = i9;
                                    int i11 = i2;
                                    switch (i10) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i11 | 1));
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i11 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        boolean z4 = (i8 & 896) == 256;
                        Object objU = i0Var6.U();
                        if (z4 || objU == w0Var) {
                            objU = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 1);
                            i0Var6.t0(objU);
                        }
                        i0Var = i0Var6;
                        t.d(fVar2, (Function0) objU, null, i0Var, 0, 4);
                    }
                    y1VarW.f6839d = function2;
                } else {
                    i0Var = i0Var6;
                    i0Var.c0();
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i10 = 1;
                    function2 = new Function2(this) { // from class: in.swiggy.android.widget.label.compose.h
                        public final /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i11 = i10;
                            int i12 = i2;
                            switch (i11) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i12 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i12 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW.f6839d = function2;
                }
                break;
            case 3:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var7 = (i0) mVar;
                i0Var7.l0(1614806788);
                int i11 = (i2 & 6) == 0 ? (i0Var7.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i11 |= i0Var7.g(yVar) ? 256 : 128;
                }
                if (i0Var7.Z(i11 & 1, (i11 & 131) != 130)) {
                    in.swiggy.android.widget.lottie.compose.a aVar = (in.swiggy.android.widget.lottie.compose.a) c2Var;
                    Context context = (Context) i0Var7.k(AndroidCompositionLocals_androidKt.b);
                    in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = aVar.o;
                    String str = aVar.f74751l;
                    String str2 = aVar.f74752m;
                    q qVarM = in.swiggy.android.widget.compose.kit.e.m(aVar2, aVar.p, i0Var7);
                    boolean z5 = (i11 & 896) == 256;
                    int i12 = i11 & 14;
                    boolean z6 = z5 | (i12 == 4);
                    Object objU2 = i0Var7.U();
                    Object obj = objU2;
                    if (z6 || objU2 == w0Var) {
                        in.swiggy.android.widget.cart.crouton.compose.p pVar = new in.swiggy.android.widget.cart.crouton.compose.p(29, yVar, aVar);
                        i0Var7.t0(pVar);
                        obj = pVar;
                    }
                    q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarM, (Function0) obj);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var7.T);
                    k kVarM = i0Var7.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var7, qVarC);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function0);
                    } else {
                        i0Var7.w0();
                    }
                    j.r(i0Var7, z0VarD, androidx.compose.ui.node.f.f7797g);
                    j.r(i0Var7, kVarM, androidx.compose.ui.node.f.f7796f);
                    j.r(i0Var7, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    j.q(i0Var7, androidx.compose.ui.node.f.f7801k);
                    j.r(i0Var7, qVarD, androidx.compose.ui.node.f.f7794d);
                    i0Var7.j0(715439137);
                    byte[] bArr = aVar.f74744e;
                    if (bArr == null) {
                        i0Var7.j0(715432564);
                        if (str2 == null || StringsKt.T(str2)) {
                            z = false;
                            i0Var7.j0(713726200);
                        } else {
                            i0Var7.j0(715490875);
                            z = false;
                            in.swiggy.android.widget.lottie.compose.f.a(str2, aVar.n, i0Var7, 0);
                        }
                        i0Var7.s(z);
                        i0Var7.s(z);
                        i0Var7.s(z);
                    } else {
                        i0Var7.j0(713726200);
                        i0Var7.s(false);
                        boolean zG = i0Var7.g(aVar.f74743d);
                        Object objU3 = i0Var7.U();
                        if (zG || objU3 == w0Var) {
                            RiveAnimationView riveAnimationView2 = new RiveAnimationView(context, null, 2, null);
                            File file = aVar.f74745f;
                            String str3 = aVar.f74747h;
                            String str4 = aVar.f74748i;
                            if (file != null) {
                                riveAnimationView = riveAnimationView2;
                                RiveAnimationView.setRiveFile$default(riveAnimationView, file, str3, str4, aVar.f74749j, true, aVar.f74750k, null, null, i.b(str), 192, null);
                            } else {
                                riveAnimationView = riveAnimationView2;
                                RiveAnimationView.setRiveBytes$default(riveAnimationView, bArr, str3, str4, aVar.f74749j, true, aVar.f74750k, null, null, i.b(str), 192, null);
                            }
                            objU3 = riveAnimationView;
                            i0Var7.t0(objU3);
                        }
                        RiveAnimationView riveAnimationView3 = (RiveAnimationView) objU3;
                        boolean zI = i0Var7.i(riveAnimationView3);
                        Object objU4 = i0Var7.U();
                        Object obj2 = objU4;
                        if (zI || objU4 == w0Var) {
                            in.swiggy.android.widget.lottie.compose.b bVar = new in.swiggy.android.widget.lottie.compose.b(riveAnimationView3, 0);
                            i0Var7.t0(bVar);
                            obj2 = bVar;
                        }
                        RiveAnimationView.Companion companion = RiveAnimationView.INSTANCE;
                        j.e(riveAnimationView3, (Function1) obj2, i0Var7);
                        boolean zI2 = i0Var7.i(riveAnimationView3) | (i12 == 4);
                        Object objU5 = i0Var7.U();
                        Object obj3 = objU5;
                        if (zI2 || objU5 == w0Var) {
                            in.swiggy.android.widget.animated.carousel.compose.factory.a aVar3 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(15, riveAnimationView3, aVar);
                            i0Var7.t0(aVar3);
                            obj3 = aVar3;
                        }
                        androidx.compose.ui.viewinterop.g.a((Function1) obj3, n2.f3607c, null, i0Var7, 48, 4);
                        i0Var7.s(false);
                    }
                    i0Var7.s(true);
                } else {
                    i0Var7.c0();
                }
                y1 y1VarW6 = i0Var7.w();
                if (y1VarW6 != null) {
                    final int i13 = 0;
                    y1VarW6.f6839d = new Function2() { // from class: in.swiggy.android.widget.lottie.compose.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            int i14 = i13;
                            int i15 = i2;
                            e0 e0Var = this;
                            switch (i14) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) e0Var).a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i15 | 1));
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) e0Var).a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i15 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
                break;
            case 4:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var8 = (i0) mVar;
                i0Var8.l0(1958906014);
                int i14 = (i2 & 6) == 0 ? (i0Var8.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i14 |= i0Var8.g(yVar) ? 256 : 128;
                }
                if (i0Var8.Z(i14 & 1, (i14 & 131) != 130)) {
                    in.swiggy.android.widget.lottie.compose.n nVar2 = (in.swiggy.android.widget.lottie.compose.n) c2Var;
                    in.swiggy.android.widget.lottie.compose.f.b(nVar2.f74802d, nVar2.f74803e, nVar2.f74804f, nVar2.f74805g, nVar2.f74806h, nVar2.f74801c, yVar, in.swiggy.android.widget.compose.kit.e.m(nVar2.p, nVar2.q, i0Var8), nVar2.f74807i, nVar2.f74808j, nVar2.f74809k, nVar2.f74810l, nVar2.f74811m, nVar2.n, nVar2.o, i0Var8, (i14 << 12) & 3670016);
                } else {
                    i0Var8.c0();
                }
                y1 y1VarW7 = i0Var8.w();
                if (y1VarW7 != null) {
                    final int i15 = 1;
                    y1VarW7.f6839d = new Function2() { // from class: in.swiggy.android.widget.lottie.compose.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            int i16 = i15;
                            int i17 = i2;
                            e0 e0Var = this;
                            switch (i16) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) e0Var).a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i17 | 1));
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b) e0Var).a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i17 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
                break;
            case 5:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var9 = (i0) mVar;
                i0Var9.l0(-594765727);
                int i16 = (i2 & 6) == 0 ? (i0Var9.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i16 |= i0Var9.g(yVar) ? 256 : 128;
                }
                if (i0Var9.Z(i16 & 1, (i16 & 131) != 130)) {
                    in.swiggy.android.widget.loud.offer.compose.kit.d dVar = (in.swiggy.android.widget.loud.offer.compose.kit.d) c2Var;
                    boolean z7 = (i16 & 896) == 256;
                    Object objU6 = i0Var9.U();
                    if (z7 || objU6 == w0Var) {
                        objU6 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 2);
                        i0Var9.t0(objU6);
                    }
                    in.swiggy.android.widget.loud.offer.compose.a.a(dVar, (Function0) objU6, i0Var9, i16 & 14);
                } else {
                    i0Var9.c0();
                }
                y1 y1VarW8 = i0Var9.w();
                if (y1VarW8 != null) {
                    y1VarW8.f6839d = new t0(i2, 13, this, c2Var, k0Var, yVar);
                }
                break;
            case 6:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var10 = (i0) mVar;
                i0Var10.l0(-1813553449);
                int i17 = (i2 & 6) == 0 ? i2 | (i0Var10.g(c2Var) ? 4 : 2) : i2;
                if (i0Var10.Z(i17 & 1, (i17 & 3) != 2)) {
                    in.swiggy.android.feature.egregiouscart.d.a((in.swiggy.android.widget.menu.category.footer.compose.kit.a) c2Var, null, i0Var10, i17 & 14);
                } else {
                    i0Var10.c0();
                }
                y1 y1VarW9 = i0Var10.w();
                if (y1VarW9 != null) {
                    y1VarW9.f6839d = new t0(i2, 15, this, c2Var, k0Var, yVar);
                }
                break;
            case 7:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var11 = (i0) mVar;
                i0Var11.l0(1835752303);
                int i18 = (i2 & 6) == 0 ? (i0Var11.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i18 |= i0Var11.g(yVar) ? 256 : 128;
                }
                if (i0Var11.Z(i18 & 1, (i18 & 131) != 130)) {
                    in.swiggy.android.widget.menu.category.footer.compose.kit.c cVar = (in.swiggy.android.widget.menu.category.footer.compose.kit.c) c2Var;
                    boolean z8 = (i18 & 896) == 256;
                    Object objU7 = i0Var11.U();
                    if (z8 || objU7 == w0Var) {
                        objU7 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 3);
                        i0Var11.t0(objU7);
                    }
                    in.swiggy.android.feature.egregiouscart.d.b(cVar, null, (Function0) objU7, i0Var11, i18 & 14);
                } else {
                    i0Var11.c0();
                }
                y1 y1VarW10 = i0Var11.w();
                if (y1VarW10 != null) {
                    y1VarW10.f6839d = new t0(i2, 16, this, c2Var, k0Var, yVar);
                }
                break;
            case 8:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var12 = (i0) mVar;
                i0Var12.l0(-1307304227);
                int i19 = (i2 & 6) == 0 ? i2 | (i0Var12.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i19 |= i0Var12.g(yVar) ? 256 : 128;
                }
                if (i0Var12.Z(i19 & 1, (i19 & 131) != 130)) {
                    in.swiggy.android.widget.menu.combo.item.compose.kit.d dVar2 = ((in.swiggy.android.widget.menu.combo.item.compose.kit.e) c2Var).f75003f;
                    boolean z9 = (i19 & 896) == 256;
                    Object objU8 = i0Var12.U();
                    if (z9 || objU8 == w0Var) {
                        objU8 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 4);
                        i0Var12.t0(objU8);
                    }
                    com.google.android.play.core.splitinstall.o.i(dVar2, null, (Function0) objU8, i0Var12, 0);
                } else {
                    i0Var12.c0();
                }
                y1 y1VarW11 = i0Var12.w();
                if (y1VarW11 != null) {
                    y1VarW11.f6839d = new t0(i2, 17, this, c2Var, k0Var, yVar);
                }
                break;
            case 9:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var13 = (i0) mVar;
                i0Var13.l0(1291180433);
                int i20 = (i2 & 6) == 0 ? (i0Var13.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i20 |= i0Var13.g(yVar) ? 256 : 128;
                }
                if (i0Var13.Z(i20 & 1, (i20 & 131) != 130)) {
                    in.swiggy.android.widget.menu.combo.item.compose.kit.k kVar = ((in.swiggy.android.widget.menu.combo.item.compose.kit.l) c2Var).f75025f;
                    int i21 = i20 & 896;
                    boolean z10 = i21 == 256;
                    Object objU9 = i0Var13.U();
                    if (z10 || objU9 == w0Var) {
                        objU9 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 5);
                        i0Var13.t0(objU9);
                    }
                    Function0 function1 = (Function0) objU9;
                    boolean z11 = i21 == 256;
                    Object objU10 = i0Var13.U();
                    if (z11 || objU10 == w0Var) {
                        objU10 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 6);
                        i0Var13.t0(objU10);
                    }
                    Function0 function5 = (Function0) objU10;
                    boolean z12 = i21 == 256;
                    Object objU11 = i0Var13.U();
                    if (z12 || objU11 == w0Var) {
                        objU11 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 7);
                        i0Var13.t0(objU11);
                    }
                    Function0 function6 = (Function0) objU11;
                    boolean z13 = i21 == 256;
                    Object objU12 = i0Var13.U();
                    if (z13 || objU12 == w0Var) {
                        objU12 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 8);
                        i0Var13.t0(objU12);
                    }
                    Function0 function7 = (Function0) objU12;
                    boolean z14 = i21 == 256;
                    Object objU13 = i0Var13.U();
                    if (z14 || objU13 == w0Var) {
                        objU13 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 9);
                        i0Var13.t0(objU13);
                    }
                    i0Var2 = i0Var13;
                    in.swiggy.android.feature.fingerprint.e.n(kVar, null, function1, function5, function6, function7, (Function0) objU13, i0Var2, 0);
                } else {
                    i0Var2 = i0Var13;
                    i0Var2.c0();
                }
                y1 y1VarW12 = i0Var2.w();
                if (y1VarW12 != null) {
                    y1VarW12.f6839d = new t0(i2, 18, this, c2Var, k0Var, yVar);
                }
                break;
            case 10:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var14 = (i0) mVar;
                i0Var14.l0(-184522372);
                int i22 = (i2 & 6) == 0 ? (i0Var14.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i22 |= i0Var14.g(yVar) ? 256 : 128;
                }
                if (i0Var14.Z(i22 & 1, (i22 & 131) != 130)) {
                    in.swiggy.android.widget.menu.cross.sell.compose.kit.r rVar = (in.swiggy.android.widget.menu.cross.sell.compose.kit.r) c2Var;
                    if (rVar.f75148f.isEmpty()) {
                        y1VarW2 = i0Var14.w();
                        if (y1VarW2 != null) {
                            final int i23 = 0;
                            function3 = new Function2(this) { // from class: in.swiggy.android.widget.menu.cross.sell.compose.a
                                public final /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    int i24 = i23;
                                    int i25 = i2;
                                    switch (i24) {
                                        case 0:
                                            ((Integer) obj5).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj4, androidx.compose.runtime.j.t(i25 | 1));
                                            break;
                                        default:
                                            ((Integer) obj5).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj4, androidx.compose.runtime.j.t(i25 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        in.swiggy.android.widget.menu.cross.sell.compose.i.n(rVar, yVar.f69998a, i0Var14, i22 & 14);
                    }
                    y1VarW2.f6839d = function3;
                } else {
                    i0Var14.c0();
                }
                y1VarW2 = i0Var14.w();
                if (y1VarW2 != null) {
                    final int i24 = 1;
                    function3 = new Function2(this) { // from class: in.swiggy.android.widget.menu.cross.sell.compose.a
                        public final /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            int i25 = i24;
                            int i26 = i2;
                            switch (i25) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj4, androidx.compose.runtime.j.t(i26 | 1));
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj4, androidx.compose.runtime.j.t(i26 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW2.f6839d = function3;
                }
                break;
            case 11:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var15 = (i0) mVar;
                i0Var15.l0(1556280004);
                int i25 = (i2 & 6) == 0 ? i2 | (i0Var15.g(c2Var) ? 4 : 2) : i2;
                if (i0Var15.Z(i25 & 1, (i25 & 3) != 2)) {
                    in.swiggy.android.listingkit.e.e(((in.swiggy.android.widget.menu.freebie.compose.kit.b) c2Var).f75333f, null, i0Var15, 0);
                } else {
                    i0Var15.c0();
                }
                y1 y1VarW13 = i0Var15.w();
                if (y1VarW13 != null) {
                    y1VarW13.f6839d = new t0(i2, 22, this, c2Var, k0Var, yVar);
                }
                break;
            case 12:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var16 = (i0) mVar;
                i0Var16.l0(1455746778);
                int i26 = (i2 & 6) == 0 ? (i0Var16.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i26 |= i0Var16.g(yVar) ? 256 : 128;
                }
                if (i0Var16.Z(i26 & 1, (i26 & 131) != 130)) {
                    in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c cVar2 = (in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c) c2Var;
                    boolean z15 = (i26 & 896) == 256;
                    Object objU14 = i0Var16.U();
                    if (z15 || objU14 == w0Var) {
                        objU14 = new in.swiggy.android.widget.dish.compose.a(yVar, 8);
                        i0Var16.t0(objU14);
                    }
                    in.swiggy.android.widget.menu.horizontal.carousel.compose.g.a(cVar2, null, (Function1) objU14, i0Var16, i26 & 14);
                } else {
                    i0Var16.c0();
                }
                y1 y1VarW14 = i0Var16.w();
                if (y1VarW14 != null) {
                    y1VarW14.f6839d = new t0(i2, 24, this, c2Var, k0Var, yVar);
                }
                break;
            case 13:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var17 = (i0) mVar;
                i0Var17.l0(814727981);
                int i27 = (i2 & 6) == 0 ? (i0Var17.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i27 |= i0Var17.g(yVar) ? 256 : 128;
                }
                if (i0Var17.Z(i27 & 1, (i27 & 131) != 130)) {
                    in.swiggy.android.widget.menu.reorder.compose.m mVar2 = c2Var instanceof in.swiggy.android.widget.menu.reorder.compose.m ? (in.swiggy.android.widget.menu.reorder.compose.m) c2Var : null;
                    if (mVar2 == null) {
                        y1VarW3 = i0Var17.w();
                        if (y1VarW3 != null) {
                            final int i28 = 0;
                            function4 = new Function2(this) { // from class: in.swiggy.android.widget.menu.reorder.compose.l
                                public final /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    int i29 = i28;
                                    int i30 = i2;
                                    switch (i29) {
                                        case 0:
                                            ((Integer) obj5).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i30 | 1));
                                            break;
                                        default:
                                            ((Integer) obj5).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i30 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        q qVarE = n2.e(nVar, 1.0f);
                        boolean z16 = (i27 & 896) == 256;
                        Object objU15 = i0Var17.U();
                        if (z16 || objU15 == w0Var) {
                            objU15 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 2);
                            i0Var17.t0(objU15);
                        }
                        q qVarC2 = in.swiggy.android.widget.compose.kit.e.c(qVarE, (Function0) objU15);
                        androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var17, 0);
                        int iHashCode2 = Long.hashCode(i0Var17.T);
                        k kVarM2 = i0Var17.m();
                        q qVarD2 = androidx.compose.ui.j.d(i0Var17, qVarC2);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function8 = androidx.compose.ui.node.f.b;
                        i0Var17.n0();
                        if (i0Var17.S) {
                            i0Var17.l(function8);
                        } else {
                            i0Var17.w0();
                        }
                        Function2 function9 = androidx.compose.ui.node.f.f7797g;
                        j.r(i0Var17, a0VarA, function9);
                        Function2 function10 = androidx.compose.ui.node.f.f7796f;
                        j.r(i0Var17, kVarM2, function10);
                        Integer numValueOf = Integer.valueOf(iHashCode2);
                        Function2 function11 = androidx.compose.ui.node.f.f7800j;
                        j.r(i0Var17, numValueOf, function11);
                        Function1 function12 = androidx.compose.ui.node.f.f7801k;
                        j.q(i0Var17, function12);
                        Function2 function13 = androidx.compose.ui.node.f.f7794d;
                        j.r(i0Var17, qVarD2, function13);
                        q qVarB = n2.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 48.0f, 1, n2.e(nVar, 1.0f));
                        z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
                        int iHashCode3 = Long.hashCode(i0Var17.T);
                        k kVarM3 = i0Var17.m();
                        q qVarD3 = androidx.compose.ui.j.d(i0Var17, qVarB);
                        i0Var17.n0();
                        if (i0Var17.S) {
                            i0Var17.l(function8);
                        } else {
                            i0Var17.w0();
                        }
                        j.r(i0Var17, z0VarD2, function9);
                        j.r(i0Var17, kVarM3, function10);
                        androidx.activity.a.u(iHashCode3, i0Var17, function11, i0Var17, function12);
                        j.r(i0Var17, qVarD3, function13);
                        x.g(mVar2.f75795e, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, null, 1, null, 0, false, null, false, null, null, null, i0Var17, 25008, 0, 8168);
                        i0Var17.s(true);
                        i0Var17.s(true);
                    }
                    y1VarW3.f6839d = function4;
                } else {
                    i0Var17.c0();
                }
                y1VarW3 = i0Var17.w();
                if (y1VarW3 != null) {
                    final int i29 = 1;
                    function4 = new Function2(this) { // from class: in.swiggy.android.widget.menu.reorder.compose.l
                        public final /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.b b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            int i210 = i29;
                            int i30 = i2;
                            switch (i210) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i30 | 1));
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj4, androidx.compose.runtime.j.t(i30 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW3.f6839d = function4;
                }
                break;
            case 14:
                b(c2Var, k0Var, yVar, mVar, i2);
                break;
            case 15:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var18 = (i0) mVar;
                i0Var18.l0(-288608667);
                int i30 = (i2 & 6) == 0 ? i2 | (i0Var18.g(c2Var) ? 4 : 2) : i2;
                if (i0Var18.Z(i30 & 1, (i30 & 3) != 2)) {
                    if (c2Var instanceof d0) {
                        i0Var18.j0(583849393);
                        r.a(n2.g(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), i0Var18, 6);
                        z2 = false;
                    } else {
                        z2 = false;
                        i0Var18.j0(580948413);
                    }
                    i0Var18.s(z2);
                } else {
                    i0Var18.c0();
                }
                y1 y1VarW15 = i0Var18.w();
                if (y1VarW15 != null) {
                    y1VarW15.f6839d = new t0(i2, 26, this, c2Var, k0Var, yVar);
                }
                break;
            case 16:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var19 = (i0) mVar;
                i0Var19.l0(-775953615);
                int i31 = (i2 & 6) == 0 ? (i0Var19.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i31 |= i0Var19.g(yVar) ? 256 : 128;
                }
                if (!i0Var19.Z(i31 & 1, (i31 & 131) != 130)) {
                    i0Var19.c0();
                    y1 y1VarW16 = i0Var19.w();
                    if (y1VarW16 != null) {
                        y1VarW16.f6839d = new t0(i2, 27, this, c2Var, k0Var, yVar);
                    }
                } else {
                    defpackage.e.c();
                }
                break;
            case 17:
                c(c2Var, k0Var, yVar, mVar, i2);
                break;
            case 18:
                d(c2Var, k0Var, yVar, mVar, i2);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                e(c2Var, k0Var, yVar, mVar, i2);
                break;
            case 20:
                f(c2Var, k0Var, yVar, mVar, i2);
                break;
            case 21:
                g(c2Var, k0Var, yVar, mVar, i2);
                break;
            case 22:
                h(c2Var, k0Var, yVar, mVar, i2);
                break;
            case 23:
                i(c2Var, k0Var, yVar, mVar, i2);
                break;
            case 24:
                j(c2Var, k0Var, yVar, mVar, i2);
                break;
            case 25:
                k(c2Var, k0Var, yVar, mVar, i2);
                break;
            case 26:
                l(c2Var, k0Var, yVar, mVar, i2);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                m(c2Var, k0Var, yVar, mVar, i2);
                break;
            case 28:
                n(c2Var, k0Var, yVar, mVar, i2);
                break;
            default:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var20 = (i0) mVar;
                i0Var20.l0(1051481728);
                int i32 = (i2 & 6) == 0 ? (i0Var20.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i32 |= i0Var20.g(yVar) ? 256 : 128;
                }
                if (i0Var20.Z(i32 & 1, (i32 & 131) != 130)) {
                    final in.swiggy.android.widget.rdg.compose.kit.k kVar2 = (in.swiggy.android.widget.rdg.compose.kit.k) c2Var;
                    in.swiggy.android.widget.grid.dish.first.compose.kit.a aVarA = in.swiggy.android.widget.grid.dish.first.compose.kit.a.a(kVar2.f76665e, ((androidx.compose.ui.unit.g) i0Var20.k(in.swiggy.android.widget.rdg.compose.c.f76590a)).f8729a);
                    m0 m0Var = kVar2.f76666f;
                    int i33 = i32 & 896;
                    int i34 = i32 & 14;
                    boolean z17 = (i33 == 256) | (i34 == 4);
                    Object objU16 = i0Var20.U();
                    if (z17 || objU16 == w0Var) {
                        objU16 = new Function0() { // from class: in.swiggy.android.widget.rdg.compose.g
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i35 = i6;
                                in.swiggy.android.widget.rdg.compose.kit.k kVar3 = kVar2;
                                y yVar2 = yVar;
                                switch (i35) {
                                    case 0:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.e(kVar3.f76664d));
                                        break;
                                    case 1:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.d(kVar3.f76664d));
                                        break;
                                    case 2:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.b(kVar3.f76664d));
                                        break;
                                    default:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.c(kVar3.f76664d));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var20.t0(objU16);
                    }
                    Function0 function14 = (Function0) objU16;
                    boolean z18 = (i33 == 256) | (i34 == 4);
                    Object objU17 = i0Var20.U();
                    if (z18 || objU17 == w0Var) {
                        final int i35 = z3 ? 1 : 0;
                        objU17 = new Function0() { // from class: in.swiggy.android.widget.rdg.compose.g
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i36 = i35;
                                in.swiggy.android.widget.rdg.compose.kit.k kVar3 = kVar2;
                                y yVar2 = yVar;
                                switch (i36) {
                                    case 0:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.e(kVar3.f76664d));
                                        break;
                                    case 1:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.d(kVar3.f76664d));
                                        break;
                                    case 2:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.b(kVar3.f76664d));
                                        break;
                                    default:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.c(kVar3.f76664d));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var20.t0(objU17);
                    }
                    Function0 function15 = (Function0) objU17;
                    boolean z19 = (i33 == 256) | (i34 == 4);
                    Object objU18 = i0Var20.U();
                    if (z19 || objU18 == w0Var) {
                        objU18 = new Function0() { // from class: in.swiggy.android.widget.rdg.compose.g
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i36 = i7;
                                in.swiggy.android.widget.rdg.compose.kit.k kVar3 = kVar2;
                                y yVar2 = yVar;
                                switch (i36) {
                                    case 0:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.e(kVar3.f76664d));
                                        break;
                                    case 1:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.d(kVar3.f76664d));
                                        break;
                                    case 2:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.b(kVar3.f76664d));
                                        break;
                                    default:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.c(kVar3.f76664d));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var20.t0(objU18);
                    }
                    Function0 function16 = (Function0) objU18;
                    int i36 = (i33 == 256 ? (char) 1 : (char) 0) | (i34 != 4 ? (char) 0 : (char) 1);
                    Object objU19 = i0Var20.U();
                    if (i36 != 0 || objU19 == w0Var) {
                        final int i37 = 3;
                        objU19 = new Function0() { // from class: in.swiggy.android.widget.rdg.compose.g
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i38 = i37;
                                in.swiggy.android.widget.rdg.compose.kit.k kVar3 = kVar2;
                                y yVar2 = yVar;
                                switch (i38) {
                                    case 0:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.e(kVar3.f76664d));
                                        break;
                                    case 1:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.d(kVar3.f76664d));
                                        break;
                                    case 2:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.b(kVar3.f76664d));
                                        break;
                                    default:
                                        yVar2.f69998a.invoke(new in.swiggy.android.widget.rdg.compose.kit.c(kVar3.f76664d));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var20.t0(objU19);
                    }
                    i0Var3 = i0Var20;
                    in.swiggy.android.widget.grid.dish.first.compose.p.a(aVarA, m0Var, null, null, function14, function15, function16, (Function0) objU19, null, null, null, null, kVar2.f76667g, kVar2.f76668h, kVar2.f76671k, kVar2.f76669i, kVar2.f76670j, null, i0Var3, 0, 64, 25296652);
                } else {
                    i0Var3 = i0Var20;
                    i0Var3.c0();
                }
                y1 y1VarW17 = i0Var3.w();
                if (y1VarW17 != null) {
                    y1VarW17.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 10, this, c2Var, k0Var, yVar);
                }
                break;
        }
    }
}
