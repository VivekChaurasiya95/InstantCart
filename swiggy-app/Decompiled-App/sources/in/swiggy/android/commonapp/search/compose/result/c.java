package in.swiggy.android.commonapp.search.compose.result;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonapp.search.compose.result.c;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements in.swiggy.android.widget.compose.kit.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31473a;

    private final void b(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1552675117);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.dish.compose.kit.j0 j0Var = ((in.swiggy.android.widget.dish.compose.kit.k0) c2Var).f70920f;
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 10);
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            boolean z2 = i4 == 256;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 11);
                i0Var.t0(objU2);
            }
            com.facebook.appevents.iap.t.g(j0Var, null, function0, (Function0) objU2, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 13, this, c2Var, k0Var, yVar);
        }
    }

    private final void c(final c2 c2Var, final in.swiggy.android.widget.compose.kit.k0 k0Var, final in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final in.swiggy.android.widget.compose.kit.y yVar2;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-319345604);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.dynamic.banner.compose.kit.b bVar = c2Var instanceof in.swiggy.android.widget.dynamic.banner.compose.kit.b ? (in.swiggy.android.widget.dynamic.banner.compose.kit.b) c2Var : null;
            if (bVar == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.dynamic.banner.compose.g
                        public final /* synthetic */ in.swiggy.android.commonapp.search.compose.result.c b;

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
            boolean z = true;
            yVar2 = yVar;
            in.swiggy.dls.componentkit.eatapp.datamodel.a aVar = bVar.f71104f;
            androidx.compose.ui.q qVarM = in.swiggy.android.widget.compose.kit.e.m(bVar.f71102d, bVar.f71103e, i0Var);
            if ((i3 & 896) != 256) {
                z = false;
            }
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar2, 12);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.dynamic.banner.compose.f.b(aVar, qVarM, (Function0) objU, i0Var, 0);
        } else {
            yVar2 = yVar;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i5 = 1;
            y1VarW2.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.dynamic.banner.compose.g
                public final /* synthetic */ in.swiggy.android.commonapp.search.compose.result.c b;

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
                            this.b.a(c2Var, k0Var, yVar2, (m) obj, j.t(i7 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            this.b.a(c2Var, k0Var, yVar2, (m) obj, j.t(i7 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    private final void d(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1649256532);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.dynamic.widget.compose.kit.e eVar = (in.swiggy.android.widget.dynamic.widget.compose.kit.e) c2Var;
            androidx.compose.ui.q qVarM = in.swiggy.android.widget.compose.kit.e.m(eVar.f71249h, eVar.f71250i, i0Var);
            boolean z = (i3 & 896) == 256;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 13);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.dynamic.widget.compose.g.a(eVar, qVarM, (Function0) objU, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 14, this, c2Var, k0Var, yVar);
        }
    }

    private final void e(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-653047207);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            defpackage.e.c();
            return;
        }
        i0Var.c0();
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 15, this, c2Var, k0Var, yVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    private final void f(final c2 c2Var, final in.swiggy.android.widget.compose.kit.k0 k0Var, final in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        in.swiggy.android.widget.compose.kit.y yVar2;
        ThemeColorMode themeColorMode;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1613322143);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.entity.masthead.compose.kit.i iVar = c2Var instanceof in.swiggy.android.widget.entity.masthead.compose.kit.i ? (in.swiggy.android.widget.entity.masthead.compose.kit.i) c2Var : null;
            if (iVar == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.entity.masthead.compose.a
                        public final /* synthetic */ in.swiggy.android.commonapp.search.compose.result.c b;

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
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i6 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i6 | 1));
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
            androidx.compose.ui.graphics.a0 a0VarV = in.swiggy.android.widget.entity.masthead.compose.m.v(iVar.p);
            if (a0VarV == null) {
                themeColorMode = ThemeColorMode.Light;
            } else {
                long j2 = a0VarV.f7017a;
                if ((androidx.compose.ui.graphics.a0.f(j2) * 0.114f) + (androidx.compose.ui.graphics.a0.h(j2) * 0.587f) + (androidx.compose.ui.graphics.a0.i(j2) * 0.299f) < 0.5f) {
                    themeColorMode = ThemeColorMode.Dark;
                } else {
                    themeColorMode = ThemeColorMode.Light;
                }
            }
            com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1343295884, new in.swiggy.android.widget.entity.masthead.compose.b(iVar, yVar2), i0Var), i0Var, 48);
        } else {
            yVar2 = yVar;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final in.swiggy.android.widget.compose.kit.y yVar3 = yVar2;
            final int i5 = 1;
            y1VarW2.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.entity.masthead.compose.a
                public final /* synthetic */ in.swiggy.android.commonapp.search.compose.result.c b;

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
                            this.b.a(c2Var, k0Var, yVar3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            this.b.a(c2Var, k0Var, yVar3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    private final void g(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(103373428);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            com.google.android.play.core.splitinstall.o.h((in.swiggy.android.widget.explore.full.menu.compose.kit.e) c2Var, yVar.f69998a, null, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 16, this, c2Var, k0Var, yVar);
        }
    }

    private final void h(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1767065144);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.d((in.swiggy.android.widget.explore.full.menu.v2.compose.kit.e) c2Var, yVar.f69998a, null, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 17, this, c2Var, k0Var, yVar);
        }
    }

    private final void i(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1960292381);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.faq.compose.k kVar = (in.swiggy.android.widget.faq.compose.k) c2Var;
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.widget.faq.compose.a(c2Var, 1);
                i0Var.t0(objU);
            }
            Function1 function1 = (Function1) objU;
            int i5 = i3 & 896;
            boolean z2 = i5 == 256;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.dish.compose.a(yVar, 2);
                i0Var.t0(objU2);
            }
            Function1 function2 = (Function1) objU2;
            boolean z3 = i5 == 256;
            Object objU3 = i0Var.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.dish.compose.a(yVar, 3);
                i0Var.t0(objU3);
            }
            com.google.common.util.concurrent.c.d(kVar, function1, function2, (Function1) objU3, i0Var, i4 | 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 18, this, c2Var, k0Var, yVar);
        }
    }

    private final void j(final c2 c2Var, final in.swiggy.android.widget.compose.kit.k0 k0Var, final in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final in.swiggy.android.widget.compose.kit.y yVar2;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1871793605);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.d dVar = c2Var instanceof in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.d ? (in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.d) c2Var : null;
            if (dVar == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.grid.dinersone.restaurant.compose.b
                        public final /* synthetic */ c b;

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
            in.swiggy.android.discovery.services.b0.b(dVar, yVar2, null, i0Var, (i3 >> 3) & 112);
        } else {
            yVar2 = yVar;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i5 = 1;
            y1VarW2.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.grid.dinersone.restaurant.compose.b
                public final /* synthetic */ c b;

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
                            this.b.a(c2Var, k0Var, yVar2, (m) obj, j.t(i7 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            this.b.a(c2Var, k0Var, yVar2, (m) obj, j.t(i7 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    private final void k(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1111809604);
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
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.j jVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) c2Var;
            in.swiggy.android.widget.griddishfirst.view.di.a aVar = jVar.x;
            boolean z = aVar instanceof e2;
            androidx.compose.ui.q qVarG = androidx.compose.ui.n.b;
            if (z) {
                qVarG = n2.g(qVarG, ((e2) aVar).b);
            }
            in.swiggy.android.widget.grid.open.item.v4.compose.i0.b(jVar, yVar.f69998a, k0Var.f69920e, yVar.f70000d, qVarG, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 2, this, c2Var, k0Var, yVar);
        }
    }

    private final void l(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(940274788);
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
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.k kVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.k) c2Var;
            in.swiggy.android.widget.griddishfirst.view.di.a aVar = kVar.w;
            boolean z = aVar instanceof e2;
            androidx.compose.ui.q qVarG = androidx.compose.ui.n.b;
            if (z) {
                qVarG = n2.g(qVarG, ((e2) aVar).b);
            }
            in.swiggy.android.widget.grid.open.item.v4.compose.y.f(kVar, yVar.f69998a, k0Var.f69920e, yVar.f69999c, yVar.f70000d, qVarG, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 3, this, c2Var, k0Var, yVar);
        }
    }

    private final void m(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1715102445);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            in.swiggy.android.widget.grid.restaurant.collection.item.compose.b bVar = (in.swiggy.android.widget.grid.restaurant.collection.item.compose.b) c2Var;
            androidx.compose.foundation.layout.k0 k0Var2 = n2.f3607c;
            boolean zI = ((i3 & 896) == 256) | i0Var.i(view);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.grid.restaurant.collection.item.compose.a(view, yVar, 0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(k0Var2, (Function0) objU);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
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
            coil.compose.l.a(in.swiggy.android.utils.toolargetool.d.C(in.swiggy.android.widget.compose.kit.r.a(bVar.f72855g, bVar.f72856h, 248, null, bVar.f72853e, false, false, false, false), ImageBucket.MODERATE_HIGH, i0Var, 48), bVar.f72852d, k0Var2, null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573248, 952);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 4, this, c2Var, k0Var, yVar);
        }
    }

    private final void n(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2004394887);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.grid.restaurant.collection.item.compose.f fVar = ((in.swiggy.android.widget.grid.restaurant.collection.item.compose.d) c2Var).f72860d;
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.widget.grid.dish.first.compose.u(yVar, 28);
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            boolean z2 = i4 == 256;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.grid.dish.first.compose.u(yVar, 29);
                i0Var.t0(objU2);
            }
            in.swiggy.android.widget.grid.restaurant.collection.item.compose.c.b(fVar, null, function0, (Function0) objU2, i0Var, 8);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 5, this, c2Var, k0Var, yVar);
        }
    }

    private final void o(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-371567143);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            in.swiggy.android.nux.loginlimit.h.d((in.swiggy.android.widget.grid.text.box.v2.compose.kit.b) c2Var, null, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 6, this, c2Var, k0Var, yVar);
        }
    }

    private final void p(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(899134263);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.horizontal.menu.item.compose.f.a((in.swiggy.android.widget.horizontal.menu.item.compose.kit.w) c2Var, yVar.f69998a, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 7, this, c2Var, k0Var, yVar);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(final c2 c2Var, final in.swiggy.android.widget.compose.kit.k0 k0Var, final in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        in.swiggy.android.widget.compose.kit.y yVar2;
        y1 y1VarW2;
        Function2 function3;
        int i3;
        androidx.compose.runtime.i0 i0Var;
        y1 y1VarW3;
        Function2 function4;
        y1 y1VarW4;
        Function2 function5;
        int i4 = this.f31473a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        switch (i4) {
            case 0:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                i0Var2.l0(368255384);
                int i5 = (i2 & 6) == 0 ? i2 | (i0Var2.g(c2Var) ? 4 : 2) : i2;
                if (i0Var2.Z(i5 & 1, (i5 & 3) != 2)) {
                    d dVar = c2Var instanceof d ? (d) c2Var : null;
                    if (dVar == null) {
                        y1VarW = i0Var2.w();
                        if (y1VarW == null) {
                            return;
                        }
                        final int i6 = 0;
                        function2 = new Function2(this) { // from class: in.swiggy.android.commonapp.search.compose.result.a
                            public final /* synthetic */ c b;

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
                                        this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i8 | 1));
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i8 | 1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    } else {
                        androidx.compose.foundation.layout.k0 k0Var2 = n2.f3607c;
                        androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(k0Var2, androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                        com.airbnb.lottie.j value = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.searchresults.l.ai_search_loader), null, i0Var2, 0, 62).getValue();
                        Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                        float fL0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).l0();
                        Map map = dVar.f31478d;
                        boolean zI = i0Var2.i(value) | i0Var2.i(context) | i0Var2.g(dVar) | i0Var2.d(fL0);
                        Object objU = i0Var2.U();
                        Object obj = objU;
                        if (zI || objU == w0Var) {
                            b bVar = new b(value, context, dVar, fL0);
                            i0Var2.t0(bVar);
                            obj = bVar;
                        }
                        androidx.compose.runtime.j.d(value, map, (Function1) obj, i0Var2);
                        com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(value, true, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var2, 956);
                        Object objU2 = i0Var2.U();
                        Object obj2 = objU2;
                        if (objU2 == w0Var) {
                            in.swiggy.android.analytics.thirdparty.moengage.a aVar = new in.swiggy.android.analytics.thirdparty.moengage.a(18);
                            i0Var2.t0(aVar);
                            obj2 = aVar;
                        }
                        androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(k0Var2, (Function1) obj2);
                        Object objU3 = i0Var2.U();
                        Object obj3 = objU3;
                        if (objU3 == w0Var) {
                            in.swiggy.android.analytics.thirdparty.moengage.a aVar2 = new in.swiggy.android.analytics.thirdparty.moengage.a(19);
                            i0Var2.t0(aVar2);
                            obj3 = aVar2;
                        }
                        androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarH, (Function1) obj3);
                        boolean zG = i0Var2.g(fVarA);
                        Object objU4 = i0Var2.U();
                        Object obj4 = objU4;
                        if (zG || objU4 == w0Var) {
                            in.swiggy.address.ui.editaddressV2.a aVar3 = new in.swiggy.address.ui.editaddressV2.a(fVarA, 3);
                            i0Var2.t0(aVar3);
                            obj4 = aVar3;
                        }
                        com.airbnb.lottie.compose.c.c(value, (Function0) obj4, qVarA, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7679a, false, false, null, null, false, i0Var2, 0, 48, 129016);
                        i0Var2.s(true);
                    }
                    y1VarW.f6839d = function2;
                    return;
                }
                i0Var2.c0();
                y1VarW = i0Var2.w();
                if (y1VarW != null) {
                    final int i7 = 1;
                    function2 = new Function2(this) { // from class: in.swiggy.android.commonapp.search.compose.result.a
                        public final /* synthetic */ c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj5, Object obj6) {
                            int i8 = i7;
                            int i9 = i2;
                            switch (i8) {
                                case 0:
                                    ((Integer) obj6).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj5, androidx.compose.runtime.j.t(i9 | 1));
                                    break;
                                default:
                                    ((Integer) obj6).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj5, androidx.compose.runtime.j.t(i9 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW.f6839d = function2;
                    return;
                }
                return;
            case 1:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
                i0Var3.l0(294708097);
                int i8 = (i2 & 6) == 0 ? i2 | (i0Var3.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i8 |= i0Var3.g(yVar) ? 256 : 128;
                }
                if (i0Var3.Z(i8 & 1, (i8 & 131) != 130)) {
                    in.swiggy.android.commonapp.search.compose.suggestion.p pVar = c2Var instanceof in.swiggy.android.commonapp.search.compose.suggestion.p ? (in.swiggy.android.commonapp.search.compose.suggestion.p) c2Var : null;
                    if (pVar == null) {
                        y1VarW2 = i0Var3.w();
                        if (y1VarW2 == null) {
                            return;
                        }
                        final int i9 = 0;
                        function3 = new Function2(this) { // from class: in.swiggy.android.commonapp.search.compose.suggestion.k
                            public final /* synthetic */ in.swiggy.android.commonapp.search.compose.result.c b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj5, Object obj6) {
                                int i10 = i9;
                                int i11 = i2;
                                switch (i10) {
                                    case 0:
                                        ((Integer) obj6).getClass();
                                        this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj5, androidx.compose.runtime.j.t(i11 | 1));
                                        break;
                                    default:
                                        ((Integer) obj6).getClass();
                                        this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj5, androidx.compose.runtime.j.t(i11 | 1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    } else {
                        Object objU5 = i0Var3.U();
                        if (objU5 == w0Var) {
                            objU5 = androidx.camera.camera2.internal.l.e(i0Var3);
                        }
                        androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU5;
                        androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                        androidx.compose.ui.graphics.m0 m0Var = in.swiggy.android.commonapp.search.compose.suggestion.o.f31792a;
                        androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarE), androidx.compose.foundation.shape.g.b(16.0f)), in.swiggy.android.commonapp.search.compose.suggestion.o.f31792a, null, 6);
                        int i10 = i8 & 896;
                        boolean z = i10 == 256;
                        Object objU6 = i0Var3.U();
                        if (z || objU6 == w0Var) {
                            objU6 = new in.swiggy.android.commonapp.search.compose.suggestion.e(yVar, 2);
                            i0Var3.t0(objU6);
                        }
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.i(qVarC, lVar, null, false, null, null, (Function0) objU6, 28), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 16.0f, 12.0f, 1);
                        i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
                        int iHashCode2 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarO);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function1);
                        } else {
                            i0Var3.w0();
                        }
                        Function2 function6 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var3, i2VarA, function6);
                        Function2 function7 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var3, kVarM2, function7);
                        Integer numValueOf = Integer.valueOf(iHashCode2);
                        Function2 function8 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var3, numValueOf, function8);
                        Function1 function9 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var3, function9);
                        Function2 function10 = androidx.compose.ui.node.f.f7794d;
                        r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var3, qVarD3, function10, 1.0f, true);
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
                        int iHashCode3 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, r1VarH);
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function1);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, a0VarA, function6);
                        androidx.compose.runtime.j.r(i0Var3, kVarM3, function7);
                        androidx.activity.a.u(iHashCode3, i0Var3, function8, i0Var3, function9);
                        androidx.compose.runtime.j.r(i0Var3, qVarD4, function10);
                        in.swiggy.android.widget.label.compose.f fVar = pVar.f31794d;
                        if (fVar == null) {
                            i0Var3.j0(-667240945);
                            i0Var3.s(false);
                        } else {
                            i0Var3.j0(-667240944);
                            in.swiggy.android.commonapp.search.compose.suggestion.o.b(fVar, i0Var3, 0);
                            com.swiggy.gandalf.widgets.v2.h.D(nVar, 6.0f, i0Var3, false);
                        }
                        i0Var3.j0(-575705412);
                        int i11 = 0;
                        for (Object obj5 : pVar.f31795e) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                kotlin.collections.a0.p();
                                throw null;
                            }
                            in.swiggy.android.widget.label.compose.f fVar2 = (in.swiggy.android.widget.label.compose.f) obj5;
                            boolean zE = (i10 == 256) | i0Var3.e(i11);
                            Object objU7 = i0Var3.U();
                            if (zE || objU7 == w0Var) {
                                i3 = 0;
                                objU7 = new in.swiggy.android.commonapp.search.compose.suggestion.l(yVar, i11, 0);
                                i0Var3.t0(objU7);
                            } else {
                                i3 = 0;
                            }
                            in.swiggy.android.commonapp.search.compose.suggestion.o.a(fVar2, (Function0) objU7, i0Var3, i3);
                            i11 = i12;
                        }
                        yVar2 = yVar;
                        i0Var3.s(false);
                        i0Var3.s(true);
                        n1.a(i0Var3, n2.s(nVar, 8.0f));
                        in.swiggy.android.dls.icon.compose.b bVar2 = androidx.camera.core.impl.utils.p.f1631e;
                        if (bVar2 == null) {
                            bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_front_16dp);
                            androidx.camera.core.impl.utils.p.f1631e = bVar2;
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, n2.o(nVar, 20.0f), IconColor.TEXT_COLOR_LOW_EMPHASIS, false, i0Var3, 3504, 16);
                        i0Var3.s(true);
                    }
                    y1VarW2.f6839d = function3;
                    return;
                }
                yVar2 = yVar;
                i0Var3.c0();
                y1VarW2 = i0Var3.w();
                if (y1VarW2 != null) {
                    final int i13 = 1;
                    final in.swiggy.android.widget.compose.kit.y yVar3 = yVar2;
                    function3 = new Function2(this) { // from class: in.swiggy.android.commonapp.search.compose.suggestion.k
                        public final /* synthetic */ in.swiggy.android.commonapp.search.compose.result.c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            int i14 = i13;
                            int i15 = i2;
                            switch (i14) {
                                case 0:
                                    ((Integer) obj7).getClass();
                                    this.b.a(c2Var, k0Var, yVar3, (androidx.compose.runtime.m) obj6, androidx.compose.runtime.j.t(i15 | 1));
                                    break;
                                default:
                                    ((Integer) obj7).getClass();
                                    this.b.a(c2Var, k0Var, yVar3, (androidx.compose.runtime.m) obj6, androidx.compose.runtime.j.t(i15 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW2.f6839d = function3;
                    return;
                }
                return;
            case 2:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
                i0Var4.l0(267120474);
                int i14 = (i2 & 6) == 0 ? i2 | (i0Var4.g(c2Var) ? 4 : 2) : i2;
                if (i0Var4.Z(i14 & 1, (i14 & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1346923761, new in.swiggy.android.commonsui.ui.view.quickfilter.d(androidx.compose.runtime.t.w((in.swiggy.android.compose.search.result.a) c2Var, i0Var4), 9), i0Var4), i0Var4, 54);
                } else {
                    i0Var4.c0();
                }
                y1 y1VarW5 = i0Var4.w();
                if (y1VarW5 != null) {
                    y1VarW5.f6839d = new androidx.compose.runtime.internal.d(i2, 12, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
            case 3:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
                i0Var5.l0(-475076252);
                int i15 = (i2 & 6) == 0 ? i2 | (i0Var5.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i15 |= i0Var5.g(yVar) ? 256 : 128;
                }
                if (i0Var5.Z(i15 & 1, (i15 & 131) != 130)) {
                    in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c cVar = (in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c) c2Var;
                    int i16 = i15 & 896;
                    boolean z2 = i16 == 256;
                    Object objU8 = i0Var5.U();
                    if (z2 || objU8 == w0Var) {
                        objU8 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 0);
                        i0Var5.t0(objU8);
                    }
                    Function0 function11 = (Function0) objU8;
                    boolean z3 = i16 == 256;
                    Object objU9 = i0Var5.U();
                    if (z3 || objU9 == w0Var) {
                        objU9 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 1);
                        i0Var5.t0(objU9);
                    }
                    i0Var = i0Var5;
                    in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.c.c(cVar, function11, (Function0) objU9, null, i0Var, i15 & 14);
                } else {
                    i0Var = i0Var5;
                    i0Var.c0();
                }
                y1 y1VarW6 = i0Var.w();
                if (y1VarW6 != null) {
                    y1VarW6.f6839d = new androidx.compose.runtime.internal.d(i2, 28, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
            case 4:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar;
                i0Var6.l0(-1137826060);
                int i17 = (i2 & 6) == 0 ? i2 | (i0Var6.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i17 |= i0Var6.g(yVar) ? 256 : 128;
                }
                if (i0Var6.Z(i17 & 1, (i17 & 131) != 130)) {
                    in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.e eVar = (in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.e) c2Var;
                    androidx.compose.foundation.layout.k0 k0Var3 = n2.f3607c;
                    boolean z4 = (i17 & 896) == 256;
                    Object objU10 = i0Var6.U();
                    if (z4 || objU10 == w0Var) {
                        objU10 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 2);
                        i0Var6.t0(objU10);
                    }
                    androidx.compose.ui.q qVarC2 = in.swiggy.android.widget.compose.kit.e.c(k0Var3, (Function0) objU10);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode4 = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var6.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var6, qVarC2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function12 = androidx.compose.ui.node.f.b;
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function12);
                    } else {
                        i0Var6.w0();
                    }
                    Function2 function13 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var6, z0VarD2, function13);
                    Function2 function14 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var6, kVarM4, function14);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    Function2 function15 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var6, numValueOf2, function15);
                    Function1 function16 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var6, function16);
                    Function2 function17 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var6, qVarD5, function17);
                    i0Var6.j0(468356887);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var6.k(z2Var);
                    i0Var6.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.f(k0Var3, 1.0f, wVar.m1(), androidx.compose.foundation.shape.g.b(16.0f)), i0Var6, 0);
                    String str = eVar.f68752e;
                    in.swiggy.android.dls.imageloading.a aVar4 = eVar.f68753f;
                    String str2 = eVar.f68751d;
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.b;
                    androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
                    androidx.compose.ui.q qVarP = n2.p(androidx.compose.foundation.layout.k.o(wVar2.a(nVar, gVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 76.0f, 86.0f);
                    i0Var6.j0(1866375751);
                    in.swiggy.android.dls.compose.theme.b0 b0Var = (in.swiggy.android.dls.compose.theme.b0) i0Var6.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
                    i0Var6.s(false);
                    in.swiggy.android.dls.compose.imagecard.g.b(str, aVar4, qVarP, com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var6, 0), str2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var6, 4096, 16352);
                    com.facebook.internal.x.g(eVar.f68751d, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(androidx.compose.foundation.layout.k.m(10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(wVar2.a(nVar, gVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 108.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13)), 1.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var6, 432, 0, 8144);
                    i0Var6 = i0Var6;
                    androidx.compose.ui.q qVarP2 = n2.p(androidx.compose.foundation.layout.k.o(wVar2.a(nVar, gVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 114.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 30.0f, 20.0f);
                    i0Var6.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var6.k(z2Var);
                    i0Var6.s(false);
                    androidx.compose.ui.q qVarD6 = androidx.compose.foundation.p.d(qVarP2, wVar3.I(), androidx.compose.foundation.shape.g.b(37.0f));
                    z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode5 = Long.hashCode(i0Var6.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var6.m();
                    androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var6, qVarD6);
                    i0Var6.n0();
                    if (i0Var6.S) {
                        i0Var6.l(function12);
                    } else {
                        i0Var6.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var6, z0VarD3, function13);
                    androidx.compose.runtime.j.r(i0Var6, kVarM5, function14);
                    androidx.activity.a.u(iHashCode5, i0Var6, function15, i0Var6, function16);
                    androidx.compose.runtime.j.r(i0Var6, qVarD7, function17);
                    androidx.compose.ui.q qVarO2 = n2.o(nVar, 12.0f);
                    in.swiggy.android.dls.icon.compose.b bVar3 = androidx.transition.h.f12101d;
                    if (bVar3 == null) {
                        bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                        androidx.transition.h.f12101d = bVar3;
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, null, qVarO2, IconColor.COLOR_BACKGROUND_PRIMARY, false, i0Var6, 3504, 16);
                    i0Var6.s(true);
                    i0Var6.s(true);
                } else {
                    i0Var6.c0();
                }
                y1 y1VarW7 = i0Var6.w();
                if (y1VarW7 != null) {
                    y1VarW7.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 0, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
            case 5:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar;
                i0Var7.l0(1945198870);
                int i18 = (i2 & 6) == 0 ? i2 | (i0Var7.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i18 |= i0Var7.g(yVar) ? 256 : 128;
                }
                if (i0Var7.Z(i18 & 1, (i18 & 131) != 130)) {
                    in.swiggy.android.widget.animated.carousel.compose.p.a((in.swiggy.android.widget.animated.carousel.compose.kit.n) c2Var, yVar.f69998a, null, i0Var7, i18 & 14);
                } else {
                    i0Var7.c0();
                }
                y1 y1VarW8 = i0Var7.w();
                if (y1VarW8 != null) {
                    y1VarW8.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 1, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
            case 6:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar;
                i0Var8.l0(-1461238724);
                int i19 = (i2 & 6) == 0 ? i2 | (i0Var8.g(c2Var) ? 4 : 2) : i2;
                if (i0Var8.Z(i19 & 1, (i19 & 3) != 2)) {
                    in.swiggy.android.dish.dishviewmodels.h0.e((in.swiggy.android.widget.collection.masthead.compose.kit.a) c2Var, null, i0Var8, i19 & 14);
                } else {
                    i0Var8.c0();
                }
                y1 y1VarW9 = i0Var8.w();
                if (y1VarW9 != null) {
                    y1VarW9.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 4, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
            case 7:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar;
                i0Var9.l0(1682303647);
                int i20 = (i2 & 6) == 0 ? i2 | (i0Var9.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i20 |= i0Var9.g(yVar) ? 256 : 128;
                }
                if (i0Var9.Z(i20 & 1, (i20 & 131) != 130)) {
                    in.swiggy.android.widget.compact.item.compose.h.a((in.swiggy.android.widget.compact.item.compose.kit.i) c2Var, yVar.f69998a, null, i0Var9, i20 & 14);
                } else {
                    i0Var9.c0();
                }
                y1 y1VarW10 = i0Var9.w();
                if (y1VarW10 != null) {
                    y1VarW10.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 5, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
            case 8:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar;
                i0Var10.l0(2025932923);
                int i21 = (i2 & 6) == 0 ? i2 | (i0Var10.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i21 |= i0Var10.g(yVar) ? 256 : 128;
                }
                if (i0Var10.Z(i21 & 1, (i21 & 131) != 130)) {
                    in.swiggy.android.widget.compact.item.v2.compose.g.a((in.swiggy.android.widget.compact.item.v2.compose.kit.j) c2Var, yVar.f69998a, null, i0Var10, i21 & 14);
                } else {
                    i0Var10.c0();
                }
                y1 y1VarW11 = i0Var10.w();
                if (y1VarW11 != null) {
                    y1VarW11.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 6, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
            case 9:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var11 = (androidx.compose.runtime.i0) mVar;
                i0Var11.l0(-1426997354);
                int i22 = (i2 & 6) == 0 ? i2 | (i0Var11.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i22 |= i0Var11.g(yVar) ? 256 : 128;
                }
                if (i0Var11.Z(i22 & 1, (i22 & 131) != 130)) {
                    in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar2 = c2Var instanceof in.swiggy.android.widget.deal.and.offer.compose.kit.l ? (in.swiggy.android.widget.deal.and.offer.compose.kit.l) c2Var : null;
                    if (lVar2 == null) {
                        y1VarW3 = i0Var11.w();
                        if (y1VarW3 == null) {
                            return;
                        }
                        final int i23 = 0;
                        function4 = new Function2(this) { // from class: in.swiggy.android.widget.deal.and.offer.compose.a
                            public final /* synthetic */ in.swiggy.android.commonapp.search.compose.result.c b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj6, Object obj7) {
                                int i24 = i23;
                                int i25 = i2;
                                switch (i24) {
                                    case 0:
                                        ((Integer) obj7).getClass();
                                        this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj6, androidx.compose.runtime.j.t(i25 | 1));
                                        break;
                                    default:
                                        ((Integer) obj7).getClass();
                                        this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj6, androidx.compose.runtime.j.t(i25 | 1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    } else {
                        com.facebook.appevents.internal.e.e(lVar2.s, androidx.compose.runtime.internal.g.d(83822475, new in.swiggy.android.instamartcommons.fragments.b(13, lVar2, yVar), i0Var11), i0Var11, 48);
                    }
                    y1VarW3.f6839d = function4;
                    return;
                }
                i0Var11.c0();
                y1VarW3 = i0Var11.w();
                if (y1VarW3 != null) {
                    final int i24 = 1;
                    function4 = new Function2(this) { // from class: in.swiggy.android.widget.deal.and.offer.compose.a
                        public final /* synthetic */ in.swiggy.android.commonapp.search.compose.result.c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            int i25 = i24;
                            int i26 = i2;
                            switch (i25) {
                                case 0:
                                    ((Integer) obj7).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj6, androidx.compose.runtime.j.t(i26 | 1));
                                    break;
                                default:
                                    ((Integer) obj7).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj6, androidx.compose.runtime.j.t(i26 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW3.f6839d = function4;
                    return;
                }
                return;
            case 10:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var12 = (androidx.compose.runtime.i0) mVar;
                i0Var12.l0(1704095597);
                int i25 = (i2 & 6) == 0 ? i2 | (i0Var12.g(c2Var) ? 4 : 2) : i2;
                if (i0Var12.Z(i25 & 1, (i25 & 3) != 2)) {
                    in.swiggy.android.widget.deal.note.compose.kit.a aVar5 = c2Var instanceof in.swiggy.android.widget.deal.note.compose.kit.a ? (in.swiggy.android.widget.deal.note.compose.kit.a) c2Var : null;
                    if (aVar5 == null) {
                        y1VarW4 = i0Var12.w();
                        if (y1VarW4 == null) {
                            return;
                        }
                        final int i26 = 0;
                        function5 = new Function2(this) { // from class: in.swiggy.android.widget.deal.note.compose.a
                            public final /* synthetic */ c b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj6, Object obj7) {
                                int i27 = i26;
                                int i28 = i2;
                                switch (i27) {
                                    case 0:
                                        ((Integer) obj7).getClass();
                                        this.b.a(c2Var, k0Var, yVar, (m) obj6, j.t(i28 | 1));
                                        break;
                                    default:
                                        ((Integer) obj7).getClass();
                                        this.b.a(c2Var, k0Var, yVar, (m) obj6, j.t(i28 | 1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    } else {
                        com.facebook.appevents.internal.e.e(aVar5.f70228j, androidx.compose.runtime.internal.g.d(212229464, new in.swiggy.android.widget.deal.note.compose.b(aVar5), i0Var12), i0Var12, 48);
                    }
                    y1VarW4.f6839d = function5;
                    return;
                }
                i0Var12.c0();
                y1VarW4 = i0Var12.w();
                if (y1VarW4 != null) {
                    final int i27 = 1;
                    function5 = new Function2(this) { // from class: in.swiggy.android.widget.deal.note.compose.a
                        public final /* synthetic */ c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            int i28 = i27;
                            int i29 = i2;
                            switch (i28) {
                                case 0:
                                    ((Integer) obj7).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj6, j.t(i29 | 1));
                                    break;
                                default:
                                    ((Integer) obj7).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj6, j.t(i29 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW4.f6839d = function5;
                    return;
                }
                return;
            case 11:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var13 = (androidx.compose.runtime.i0) mVar;
                i0Var13.l0(1321623387);
                int i28 = (i2 & 6) == 0 ? i2 | (i0Var13.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i28 |= i0Var13.g(yVar) ? 256 : 128;
                }
                if (i0Var13.Z(i28 & 1, (i28 & 131) != 130)) {
                    in.swiggy.android.widget.didyoumean.v3.compose.kit.b bVar4 = (in.swiggy.android.widget.didyoumean.v3.compose.kit.b) c2Var;
                    boolean z5 = (i28 & 896) == 256;
                    Object objU11 = i0Var13.U();
                    if (z5 || objU11 == w0Var) {
                        objU11 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 3);
                        i0Var13.t0(objU11);
                    }
                    androidx.camera.core.impl.utils.executor.i.e(bVar4, null, (Function0) objU11, i0Var13, i28 & 14);
                } else {
                    i0Var13.c0();
                }
                y1 y1VarW12 = i0Var13.w();
                if (y1VarW12 != null) {
                    y1VarW12.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 9, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
            case 12:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var14 = (androidx.compose.runtime.i0) mVar;
                i0Var14.l0(1152105327);
                int i29 = (i2 & 6) == 0 ? i2 | (i0Var14.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i29 |= i0Var14.g(yVar) ? 256 : 128;
                }
                if (i0Var14.Z(i29 & 1, (i29 & 131) != 130)) {
                    in.swiggy.android.widget.discovery.card.compose.k.c((in.swiggy.android.widget.discovery.card.compose.kit.k) c2Var, yVar.f69998a, null, i0Var14, i29 & 14);
                } else {
                    i0Var14.c0();
                }
                y1 y1VarW13 = i0Var14.w();
                if (y1VarW13 != null) {
                    y1VarW13.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 10, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
            case 13:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var15 = (androidx.compose.runtime.i0) mVar;
                i0Var15.l0(911243661);
                int i30 = (i2 & 6) == 0 ? i2 | (i0Var15.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i30 |= i0Var15.g(yVar) ? 256 : 128;
                }
                if (i0Var15.Z(i30 & 1, (i30 & 131) != 130)) {
                    in.swiggy.android.widget.dish.compose.kit.b0 b0Var2 = (in.swiggy.android.widget.dish.compose.kit.b0) c2Var;
                    int i31 = i30 & 896;
                    boolean z6 = i31 == 256;
                    Object objU12 = i0Var15.U();
                    if (z6 || objU12 == w0Var) {
                        objU12 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 4);
                        i0Var15.t0(objU12);
                    }
                    Function0 function18 = (Function0) objU12;
                    boolean z7 = i31 == 256;
                    Object objU13 = i0Var15.U();
                    if (z7 || objU13 == w0Var) {
                        objU13 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 5);
                        i0Var15.t0(objU13);
                    }
                    Function0 function19 = (Function0) objU13;
                    boolean z8 = i31 == 256;
                    Object objU14 = i0Var15.U();
                    if (z8 || objU14 == w0Var) {
                        objU14 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 6);
                        i0Var15.t0(objU14);
                    }
                    Function0 function20 = (Function0) objU14;
                    boolean z9 = i31 == 256;
                    Object objU15 = i0Var15.U();
                    if (z9 || objU15 == w0Var) {
                        objU15 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 7);
                        i0Var15.t0(objU15);
                    }
                    Function0 function21 = (Function0) objU15;
                    boolean z10 = i31 == 256;
                    Object objU16 = i0Var15.U();
                    if (z10 || objU16 == w0Var) {
                        objU16 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 8);
                        i0Var15.t0(objU16);
                    }
                    Function0 function22 = (Function0) objU16;
                    boolean z11 = (i31 == 256) | ((i30 & 14) == 4);
                    Object objU17 = i0Var15.U();
                    if (z11 || objU17 == w0Var) {
                        objU17 = new in.swiggy.android.widget.cart.crouton.compose.p(4, yVar, b0Var2);
                        i0Var15.t0(objU17);
                    }
                    Function0 function23 = (Function0) objU17;
                    boolean z12 = i31 == 256;
                    Object objU18 = i0Var15.U();
                    if (z12 || objU18 == w0Var) {
                        objU18 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 9);
                        i0Var15.t0(objU18);
                    }
                    Function0 function24 = (Function0) objU18;
                    w1 w1VarA = in.swiggy.android.widget.dish.compose.kit.a.f70839a.a(b0Var2.f70858h.c0);
                    androidx.compose.runtime.x xVar = in.swiggy.android.widget.dish.compose.t.f71041a;
                    boolean z13 = i31 == 256;
                    Object objU19 = i0Var15.U();
                    if (z13 || objU19 == w0Var) {
                        objU19 = new in.swiggy.android.widget.dish.compose.a(yVar, 0);
                        i0Var15.t0(objU19);
                    }
                    androidx.compose.runtime.j.b(new w1[]{w1VarA, xVar.a((Function1) objU19)}, androidx.compose.runtime.internal.g.d(-861479347, new in.swiggy.address.v5.ui.c(b0Var2, function18, function19, function22, function23, function24, function20, function21), i0Var15), i0Var15, 56);
                } else {
                    i0Var15.c0();
                }
                y1 y1VarW14 = i0Var15.w();
                if (y1VarW14 != null) {
                    y1VarW14.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 12, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
            case 14:
                b(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 15:
                c(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 16:
                d(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 17:
                e(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 18:
                f(c2Var, k0Var, yVar, mVar, i2);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                g(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 20:
                h(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 21:
                i(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 22:
                j(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 23:
                k(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 24:
                l(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 25:
                m(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 26:
                n(c2Var, k0Var, yVar, mVar, i2);
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                o(c2Var, k0Var, yVar, mVar, i2);
                return;
            case 28:
                p(c2Var, k0Var, yVar, mVar, i2);
                return;
            default:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var16 = (androidx.compose.runtime.i0) mVar;
                i0Var16.l0(-1393950097);
                int i32 = (i2 & 6) == 0 ? i2 | (i0Var16.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i32 |= i0Var16.g(yVar) ? 256 : 128;
                }
                if (i0Var16.Z(i32 & 1, (i32 & 131) != 130)) {
                    in.swiggy.android.widget.horizontal.menu.item.v2.compose.d.a((in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.u) c2Var, yVar.f69998a, i0Var16, i32 & 14);
                } else {
                    i0Var16.c0();
                }
                y1 y1VarW15 = i0Var16.w();
                if (y1VarW15 != null) {
                    y1VarW15.f6839d = new t0(i2, 8, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
        }
    }
}
