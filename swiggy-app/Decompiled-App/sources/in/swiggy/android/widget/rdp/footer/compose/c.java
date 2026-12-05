package in.swiggy.android.widget.rdp.footer.compose;

import android.view.View;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.work.impl.model.p;
import com.facebook.appevents.codeless.i;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.restaurant.model.r;
import in.swiggy.android.tejas.feature.restaurant.model.s;
import in.swiggy.android.tejas.feature.restaurant.model.t;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e0;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.g2;
import in.swiggy.android.widget.compose.kit.h2;
import in.swiggy.android.widget.compose.kit.i2;
import in.swiggy.android.widget.compose.kit.j2;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.rdp.footer.compose.c;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.f;
import in.swiggy.android.widget.rig.compose.kit.c1;
import in.swiggy.android.widget.rig.compose.t0;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.android.widget.searchsuggestion.loading.compose.k;
import in.swiggy.android.widget.supersavings.card.compose.d;
import in.swiggy.android.widget.supersavings.card.compose.e;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76681a;

    public /* synthetic */ c(int i2) {
        this.f76681a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    private final void b(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        CTA cta;
        String str;
        s sVar;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1770102015);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            d dVar = ((e) c2Var).f78794d;
            String str2 = dVar.f78785a;
            String str3 = dVar.b;
            String str4 = dVar.f78786c;
            String str5 = dVar.f78787d;
            String str6 = dVar.f78788e;
            String str7 = dVar.f78789f;
            String str8 = dVar.f78790g;
            String str9 = dVar.f78791h;
            if (str9 == null) {
                cta = null;
            } else {
                String str10 = !StringsKt.T(str9) ? str9 : null;
                if (str10 != null) {
                    cta = new CTA(null, str10, null, null, null, null, null, null, null, null, null, null, 4093, null);
                } else {
                    cta = null;
                }
            }
            in.swiggy.android.widget.supersavings.card.compose.b bVar = dVar.f78792i;
            if (bVar != null) {
                String str11 = bVar.f78781a;
                ArrayList arrayList = bVar.b;
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    in.swiggy.android.widget.supersavings.card.compose.c cVar = (in.swiggy.android.widget.supersavings.card.compose.c) it.next();
                    arrayList2.add(new r(cVar.f78782a, cVar.b, cVar.f78783c, cVar.f78784d));
                    it = it;
                    str7 = str7;
                }
                str = str7;
                sVar = new s(str11, arrayList2);
            } else {
                str = str7;
                sVar = null;
            }
            t tVar = new t(str2, str3, str4, str5, str6, str, str8, cta, sVar);
            boolean z = (i3 & 896) == 256;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 26);
                i0Var.t0(objU);
            }
            in.swiggy.android.composer.feature.landing.plan.savings.a.a(tVar, n.b, (Function0) objU, i0Var, 48, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.p003super.savings.compose.c(this, c2Var, k0Var, yVar, i2, 1);
        }
    }

    private final void c(final c2 c2Var, final k0 k0Var, final y yVar, m mVar, final int i2) {
        int i3;
        y yVar2;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1069679878);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.text.info.widget.compose.kit.b bVar = c2Var instanceof in.swiggy.android.widget.text.info.widget.compose.kit.b ? (in.swiggy.android.widget.text.info.widget.compose.kit.b) c2Var : null;
            if (bVar == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.text.info.widget.compose.a
                        public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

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
            com.facebook.appevents.internal.e.e(bVar.s, g.d(391165743, new in.swiggy.android.widget.restaurant.collection.header.compose.a(23, bVar, yVar2), i0Var), i0Var, 48);
        } else {
            yVar2 = yVar;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final y yVar3 = yVar2;
            final int i5 = 1;
            y1VarW2.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.text.info.widget.compose.a
                public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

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

    private final void d(final c2 c2Var, final k0 k0Var, final y yVar, m mVar, final int i2) {
        int i3;
        final y yVar2;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(601656726);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            in.swiggy.android.widget.unserviceable.restaurant.compose.c cVar = c2Var instanceof in.swiggy.android.widget.unserviceable.restaurant.compose.c ? (in.swiggy.android.widget.unserviceable.restaurant.compose.c) c2Var : null;
            if (cVar == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.unserviceable.restaurant.compose.b
                        public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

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
            if ((i3 & 896) != 256) {
                z = false;
            }
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.widget.menu.header.compose.e0(yVar2, 28);
                i0Var.t0(objU);
            }
            in.swiggy.android.widgetlist.menufooter.di.a.g(cVar, (Function0) objU, null, i0Var, 0);
        } else {
            yVar2 = yVar;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i5 = 1;
            y1VarW2.f6839d = new Function2(this) { // from class: in.swiggy.android.widget.unserviceable.restaurant.compose.b
                public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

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

    /* JADX WARN: Code duplicated, block: B:645:0x097d  */
    /* JADX WARN: Code duplicated, block: B:647:0x0985  */
    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(final c2 c2Var, final k0 k0Var, final y yVar, m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        i0 i0Var;
        y1 y1VarW2;
        Function2 function3;
        boolean z;
        boolean z2;
        y1 y1VarW3;
        Function2 function4;
        y1 y1VarW4;
        Function2 function5;
        boolean z3;
        y1 y1VarW5;
        Function2 function6;
        y1 y1VarW6;
        Function2 function7;
        y1 y1VarW7;
        Function2 function8;
        y1 y1VarW8;
        Function2 function9;
        y1 y1VarW9;
        Function2 function10;
        y1 y1VarW10;
        Function2 function11;
        y1 y1VarW11;
        Function2 function12;
        q qVarM;
        int i3 = this.f76681a;
        l2 l2Var = l2.b;
        int i4 = 21;
        q qVarC = n.b;
        w0 w0Var = l.f6605a;
        int i5 = 4;
        switch (i3) {
            case 0:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var2 = (i0) mVar;
                i0Var2.l0(-784426804);
                int i6 = (i2 & 6) == 0 ? i2 | (i0Var2.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i6 |= i0Var2.g(yVar) ? 256 : 128;
                }
                if (i0Var2.Z(i6 & 1, (i6 & 131) != 130)) {
                    in.swiggy.android.widget.rdp.footer.compose.kit.c cVar = c2Var instanceof in.swiggy.android.widget.rdp.footer.compose.kit.c ? (in.swiggy.android.widget.rdp.footer.compose.kit.c) c2Var : null;
                    if (cVar == null) {
                        y1VarW = i0Var2.w();
                        if (y1VarW != null) {
                            final int i7 = 0;
                            function2 = new Function2(this) { // from class: in.swiggy.android.widget.rdp.footer.compose.a
                                public final /* synthetic */ c b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i8 = i7;
                                    int i9 = i2;
                                    switch (i8) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i9 | 1));
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i9 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        com.facebook.appevents.internal.e.e(cVar.f76707g, g.d(-646815999, new b(cVar, yVar), i0Var2), i0Var2, 48);
                    }
                    y1VarW.f6839d = function2;
                } else {
                    i0Var2.c0();
                }
                y1VarW = i0Var2.w();
                if (y1VarW != null) {
                    final int i8 = 1;
                    function2 = new Function2(this) { // from class: in.swiggy.android.widget.rdp.footer.compose.a
                        public final /* synthetic */ c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i9 = i8;
                            int i10 = i2;
                            switch (i9) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i10 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i10 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW.f6839d = function2;
                }
                break;
            case 1:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var3 = (i0) mVar;
                i0Var3.l0(-264645100);
                int i9 = (i2 & 6) == 0 ? i2 | (i0Var3.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i9 |= i0Var3.g(yVar) ? 256 : 128;
                }
                if (i0Var3.Z(i9 & 1, (i9 & 131) != 130)) {
                    in.swiggy.android.widget.reminder.nudge.v2.compose.kit.b bVar = c2Var instanceof in.swiggy.android.widget.reminder.nudge.v2.compose.kit.b ? (in.swiggy.android.widget.reminder.nudge.v2.compose.kit.b) c2Var : null;
                    if (bVar == null) {
                        y1VarW2 = i0Var3.w();
                        if (y1VarW2 != null) {
                            final int i10 = 0;
                            function3 = new Function2(this) { // from class: in.swiggy.android.widget.reminder.nudge.v2.compose.c
                                public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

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
                        }
                    } else {
                        if (bVar.f76746m) {
                            in.swiggy.android.widget.griddishfirst.view.di.a aVar = bVar.f76738e;
                            if (aVar instanceof l2) {
                                z = false;
                            } else if (aVar instanceof e2) {
                                if (((e2) aVar).b > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else if (aVar instanceof f2) {
                                if (((f2) aVar).b > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else if (aVar instanceof i2) {
                                if (((i2) aVar).b > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else if (!(aVar instanceof k2)) {
                                if (!Intrinsics.e(aVar, l2Var)) {
                                    if (!(aVar instanceof g2)) {
                                        if (!(aVar instanceof h2)) {
                                            if (!(aVar instanceof j2)) {
                                                p.j();
                                            } else if (((j2) aVar).b > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                                z = true;
                                            }
                                        } else if (((h2) aVar).b > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                            z = true;
                                        }
                                    } else if (((g2) aVar).b > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        z = true;
                                    }
                                }
                                z = false;
                                break;
                            } else if (((k2) aVar).b > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        q qVarE = n2.e(qVarC, 1.0f);
                        if (z) {
                            qVarC = n2.c(qVarC, 1.0f);
                        }
                        q qVarThen = qVarE.then(qVarC);
                        Object objU = i0Var3.U();
                        if (objU == w0Var) {
                            objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(13);
                            i0Var3.t0(objU);
                        }
                        Function1 function1 = (Function1) objU;
                        boolean zG = i0Var3.g(bVar) | i0Var3.h(z) | ((i9 & 896) == 256);
                        Object objU2 = i0Var3.U();
                        if (zG || objU2 == w0Var) {
                            objU2 = new androidx.compose.foundation.pager.s(bVar, z, yVar, 6);
                            i0Var3.t0(objU2);
                        }
                        i0Var = i0Var3;
                        androidx.compose.ui.viewinterop.g.a(function1, qVarThen, (Function1) objU2, i0Var, 6, 0);
                    }
                    y1VarW2.f6839d = function3;
                } else {
                    i0Var = i0Var3;
                    i0Var.c0();
                }
                y1VarW2 = i0Var.w();
                if (y1VarW2 != null) {
                    final int i11 = 1;
                    function3 = new Function2(this) { // from class: in.swiggy.android.widget.reminder.nudge.v2.compose.c
                        public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i12 = i11;
                            int i13 = i2;
                            switch (i12) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i13 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i13 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW2.f6839d = function3;
                }
                break;
            case 2:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var4 = (i0) mVar;
                i0Var4.l0(-444268878);
                int i12 = (i2 & 6) == 0 ? i2 | (i0Var4.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i12 |= i0Var4.g(yVar) ? 256 : 128;
                }
                if (i0Var4.Z(i12 & 1, (i12 & 131) != 130)) {
                    in.swiggy.android.widget.removefilter.v3.compose.kit.b bVar2 = (in.swiggy.android.widget.removefilter.v3.compose.kit.b) c2Var;
                    z2 = (i12 & 896) == 256;
                    Object objU3 = i0Var4.U();
                    if (z2 || objU3 == w0Var) {
                        objU3 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 18);
                        i0Var4.t0(objU3);
                    }
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.h.f(bVar2, null, (Function0) objU3, i0Var4, i12 & 14);
                } else {
                    i0Var4.c0();
                }
                y1 y1VarW12 = i0Var4.w();
                if (y1VarW12 != null) {
                    y1VarW12.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 11, this, c2Var, k0Var, yVar);
                }
                break;
            case 3:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var5 = (i0) mVar;
                i0Var5.l0(-1259882812);
                int i13 = (i2 & 6) == 0 ? i2 | (i0Var5.g(c2Var) ? 4 : 2) : i2;
                if (i0Var5.Z(i13 & 1, (i13 & 3) != 2)) {
                    in.swiggy.android.menu.header.s.b(((in.swiggy.android.widget.restaurant.address.compose.kit.b) c2Var).f76777f, null, i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                y1 y1VarW13 = i0Var5.w();
                if (y1VarW13 != null) {
                    y1VarW13.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 12, this, c2Var, k0Var, yVar);
                }
                break;
            case 4:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var6 = (i0) mVar;
                i0Var6.l0(-1948581729);
                int i14 = (i2 & 6) == 0 ? i2 | (i0Var6.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i14 |= i0Var6.g(yVar) ? 256 : 128;
                }
                if (i0Var6.Z(i14 & 1, (i14 & 131) != 130)) {
                    f fVar = (f) c2Var;
                    z2 = (i14 & 896) == 256;
                    Object objU4 = i0Var6.U();
                    if (z2 || objU4 == w0Var) {
                        objU4 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 19);
                        i0Var6.t0(objU4);
                    }
                    in.swiggy.android.widget.restaurant.collection.header.compose.c.d(fVar, (Function0) objU4, null, i0Var6, i14 & 14);
                } else {
                    i0Var6.c0();
                }
                y1 y1VarW14 = i0Var6.w();
                if (y1VarW14 != null) {
                    y1VarW14.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 17, this, c2Var, k0Var, yVar);
                }
                break;
            case 5:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var7 = (i0) mVar;
                i0Var7.l0(-1763770927);
                int i15 = (i2 & 6) == 0 ? i2 | (i0Var7.g(c2Var) ? 4 : 2) : i2;
                if (i0Var7.Z(i15 & 1, (i15 & 3) != 2)) {
                    in.swiggy.android.widget.restaurant.highlights.compose.kit.e eVar = c2Var instanceof in.swiggy.android.widget.restaurant.highlights.compose.kit.e ? (in.swiggy.android.widget.restaurant.highlights.compose.kit.e) c2Var : null;
                    if (eVar == null) {
                        y1VarW3 = i0Var7.w();
                        if (y1VarW3 != null) {
                            final int i16 = 0;
                            function4 = new Function2(this) { // from class: in.swiggy.android.widget.restaurant.highlights.compose.a
                                public final /* synthetic */ c b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i17 = i16;
                                    int i18 = i2;
                                    switch (i17) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i18 | 1));
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i18 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        com.facebook.appevents.internal.e.e(eVar.f77297l, g.d(-632319428, new j0(eVar, 19), i0Var7), i0Var7, 48);
                    }
                    y1VarW3.f6839d = function4;
                } else {
                    i0Var7.c0();
                }
                y1VarW3 = i0Var7.w();
                if (y1VarW3 != null) {
                    final int i17 = 1;
                    function4 = new Function2(this) { // from class: in.swiggy.android.widget.restaurant.highlights.compose.a
                        public final /* synthetic */ c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i18 = i17;
                            int i19 = i2;
                            switch (i18) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i19 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i19 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW3.f6839d = function4;
                }
                break;
            case 6:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var8 = (i0) mVar;
                i0Var8.l0(-801729135);
                int i18 = (i2 & 6) == 0 ? i2 | (i0Var8.g(c2Var) ? 4 : 2) : i2;
                if (i0Var8.Z(i18 & 1, (i18 & 3) != 2)) {
                    in.swiggy.android.widget.restaurant.highlights.compose.kit.f fVar2 = c2Var instanceof in.swiggy.android.widget.restaurant.highlights.compose.kit.f ? (in.swiggy.android.widget.restaurant.highlights.compose.kit.f) c2Var : null;
                    if (fVar2 == null) {
                        y1VarW4 = i0Var8.w();
                        if (y1VarW4 != null) {
                            final int i19 = 0;
                            function5 = new Function2(this) { // from class: in.swiggy.android.widget.restaurant.highlights.compose.b
                                public final /* synthetic */ c b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i20 = i19;
                                    int i21 = i2;
                                    switch (i20) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i21 | 1));
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i21 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        com.facebook.appevents.internal.e.e(fVar2.f77307k, g.d(119602300, new j0(fVar2, i4), i0Var8), i0Var8, 48);
                    }
                    y1VarW4.f6839d = function5;
                } else {
                    i0Var8.c0();
                }
                y1VarW4 = i0Var8.w();
                if (y1VarW4 != null) {
                    final int i20 = 1;
                    function5 = new Function2(this) { // from class: in.swiggy.android.widget.restaurant.highlights.compose.b
                        public final /* synthetic */ c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i21 = i20;
                            int i22 = i2;
                            switch (i21) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i22 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i22 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW4.f6839d = function5;
                }
                break;
            case 7:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var9 = (i0) mVar;
                i0Var9.l0(-400330383);
                int i21 = (i2 & 6) == 0 ? i2 | (i0Var9.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i21 |= i0Var9.g(yVar) ? 256 : 128;
                }
                if (i0Var9.Z(i21 & 1, (i21 & 131) != 130)) {
                    in.swiggy.android.widget.restaurant.license.compose.kit.b bVar3 = ((in.swiggy.android.widget.restaurant.license.compose.kit.c) c2Var).f77335f;
                    z3 = (i21 & 896) == 256;
                    Object objU5 = i0Var9.U();
                    if (z3 || objU5 == w0Var) {
                        objU5 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 20);
                        i0Var9.t0(objU5);
                    }
                    in.swiggy.android.widget.restaurant.license.compose.c.f(bVar3, null, (Function0) objU5, i0Var9, 0);
                } else {
                    i0Var9.c0();
                }
                y1 y1VarW15 = i0Var9.w();
                if (y1VarW15 != null) {
                    y1VarW15.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 18, this, c2Var, k0Var, yVar);
                }
                break;
            case 8:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var10 = (i0) mVar;
                i0Var10.l0(1801783049);
                int i22 = (i2 & 6) == 0 ? i2 | (i0Var10.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i22 |= i0Var10.g(yVar) ? 256 : 128;
                }
                if (i0Var10.Z(i22 & 1, (i22 & 131) != 130)) {
                    final c1 c1Var = (c1) c2Var;
                    t0.v(c1Var, yVar.f69998a, new androidx.compose.ui.m("in.swiggy.android.widget.rig.compose.trackRestaurantCardVisibility", c1Var.f77659c, t1.a(), new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.rig.compose.d0
                        /* JADX WARN: Code duplicated, block: B:73:0x0321  */
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Object rigRestaurantCardRendererKt$trackRestaurantCardVisibility$1$1$1;
                            Object obj4;
                            androidx.compose.runtime.h1 h1Var;
                            androidx.compose.runtime.h1 h1Var2;
                            androidx.compose.runtime.h1 h1Var3;
                            final androidx.compose.runtime.h1 h1Var4;
                            final androidx.compose.runtime.h1 h1Var5;
                            androidx.compose.runtime.w0 w0Var2;
                            androidx.compose.runtime.h1 h1Var6;
                            androidx.compose.runtime.h1 h1Var7;
                            Object obj5;
                            androidx.compose.runtime.h1 h1Var8;
                            androidx.compose.runtime.h1 h1Var9;
                            androidx.compose.runtime.h1 h1Var10;
                            androidx.compose.runtime.h1 h1Var11;
                            boolean zG2;
                            final androidx.compose.runtime.h1 h1Var12;
                            Object objU6;
                            androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj;
                            ((Integer) obj3).getClass();
                            qVar.getClass();
                            androidx.compose.runtime.i0 i0Var11 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                            i0Var11.j0(344879174);
                            in.swiggy.android.widget.rig.compose.kit.c1 c1Var2 = c1Var;
                            String str = c1Var2.f77659c;
                            in.swiggy.android.widget.rig.compose.kit.a0 a0Var = c1Var2.f77661e;
                            boolean zG3 = i0Var11.g(str);
                            Object objU7 = i0Var11.U();
                            androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                            if (zG3 || objU7 == w0Var3) {
                                objU7 = com.airbnb.lottie.compose.a.c(a0Var.f77635e, i0Var11);
                            }
                            final androidx.compose.runtime.h1 h1Var13 = (androidx.compose.runtime.h1) objU7;
                            boolean zG4 = i0Var11.g(str);
                            Object objU8 = i0Var11.U();
                            if (zG4 || objU8 == w0Var3) {
                                objU8 = androidx.compose.runtime.t.p(Boolean.FALSE);
                                i0Var11.t0(objU8);
                            }
                            final androidx.compose.runtime.h1 h1Var14 = (androidx.compose.runtime.h1) objU8;
                            boolean zG5 = i0Var11.g(str);
                            Object objU9 = i0Var11.U();
                            if (zG5 || objU9 == w0Var3) {
                                objU9 = com.airbnb.lottie.compose.a.c(a0Var.f77636f, i0Var11);
                            }
                            final androidx.compose.runtime.h1 h1Var15 = (androidx.compose.runtime.h1) objU9;
                            boolean zG6 = i0Var11.g(str);
                            Object objU10 = i0Var11.U();
                            if (zG6 || objU10 == w0Var3) {
                                objU10 = androidx.compose.runtime.t.p(null);
                                i0Var11.t0(objU10);
                            }
                            final androidx.compose.runtime.h1 h1Var16 = (androidx.compose.runtime.h1) objU10;
                            final y2 y2Var = (y2) i0Var11.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
                            boolean zG7 = i0Var11.g(str);
                            Object objU11 = i0Var11.U();
                            if (zG7 || objU11 == w0Var3) {
                                objU11 = androidx.compose.runtime.t.p(Boolean.FALSE);
                                i0Var11.t0(objU11);
                            }
                            androidx.compose.runtime.h1 h1Var17 = (androidx.compose.runtime.h1) objU11;
                            boolean zG8 = i0Var11.g(str);
                            Object objU12 = i0Var11.U();
                            if (zG8 || objU12 == w0Var3) {
                                objU12 = androidx.compose.runtime.t.p(Boolean.FALSE);
                                i0Var11.t0(objU12);
                            }
                            final androidx.compose.runtime.h1 h1Var18 = (androidx.compose.runtime.h1) objU12;
                            boolean zG9 = i0Var11.g(str);
                            Object objU13 = i0Var11.U();
                            if (zG9 || objU13 == w0Var3) {
                                objU13 = androidx.compose.runtime.t.p(Boolean.FALSE);
                                i0Var11.t0(objU13);
                            }
                            final androidx.compose.runtime.h1 h1Var19 = (androidx.compose.runtime.h1) objU13;
                            boolean zG10 = i0Var11.g(str);
                            Object objU14 = i0Var11.U();
                            if (zG10 || objU14 == w0Var3) {
                                objU14 = androidx.compose.runtime.t.p(Boolean.FALSE);
                                i0Var11.t0(objU14);
                            }
                            androidx.compose.runtime.h1 h1Var20 = (androidx.compose.runtime.h1) objU14;
                            boolean zG11 = i0Var11.g(str);
                            Object objU15 = i0Var11.U();
                            if (zG11 || objU15 == w0Var3) {
                                objU15 = androidx.compose.runtime.t.p(Boolean.FALSE);
                                i0Var11.t0(objU15);
                            }
                            final androidx.compose.runtime.h1 h1Var21 = (androidx.compose.runtime.h1) objU15;
                            boolean zG12 = i0Var11.g(str);
                            Object objU16 = i0Var11.U();
                            if (zG12 || objU16 == w0Var3) {
                                objU16 = androidx.compose.runtime.t.p(null);
                                i0Var11.t0(objU16);
                            }
                            final androidx.compose.runtime.h1 h1Var22 = (androidx.compose.runtime.h1) objU16;
                            boolean zG13 = i0Var11.g(str);
                            Object objU17 = i0Var11.U();
                            if (zG13 || objU17 == w0Var3) {
                                objU17 = androidx.compose.runtime.t.p(null);
                                i0Var11.t0(objU17);
                            }
                            final androidx.compose.runtime.h1 h1Var23 = (androidx.compose.runtime.h1) objU17;
                            boolean zG14 = i0Var11.g(str);
                            Object objU18 = i0Var11.U();
                            if (zG14 || objU18 == w0Var3) {
                                objU18 = androidx.compose.runtime.t.p(null);
                                i0Var11.t0(objU18);
                            }
                            final androidx.compose.runtime.h1 h1Var24 = (androidx.compose.runtime.h1) objU18;
                            androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(c1Var2.f77668l, i0Var11);
                            Object value = y2Var.getValue();
                            boolean zG15 = i0Var11.g(y2Var) | i0Var11.g(h1Var17) | i0Var11.g(h1Var15) | i0Var11.g(h1Var13) | i0Var11.g(h1Var14) | i0Var11.g(h1Var16) | i0Var11.g(h1VarW);
                            Object objU19 = i0Var11.U();
                            if (zG15 || objU19 == w0Var3) {
                                obj4 = value;
                                h1Var = h1Var20;
                                rigRestaurantCardRendererKt$trackRestaurantCardVisibility$1$1$1 = new RigRestaurantCardRendererKt$trackRestaurantCardVisibility$1$1$1(y2Var, h1Var17, h1Var15, h1Var13, h1Var14, h1Var16, h1VarW, null);
                                y2Var = y2Var;
                                h1Var2 = h1Var17;
                                h1Var15 = h1Var15;
                                h1Var3 = h1VarW;
                                i0Var11.t0(rigRestaurantCardRendererKt$trackRestaurantCardVisibility$1$1$1);
                            } else {
                                h1Var2 = h1Var17;
                                h1Var = h1Var20;
                                obj4 = value;
                                rigRestaurantCardRendererKt$trackRestaurantCardVisibility$1$1$1 = objU19;
                                h1Var3 = h1VarW;
                            }
                            androidx.compose.runtime.j.g(i0Var11, obj4, (Function2) rigRestaurantCardRendererKt$trackRestaurantCardVisibility$1$1$1);
                            boolean zG16 = i0Var11.g(h1Var23) | i0Var11.g(h1Var14) | i0Var11.g(h1Var19) | i0Var11.g(h1Var21) | i0Var11.g(h1Var18) | i0Var11.g(h1Var) | i0Var11.g(h1Var2) | i0Var11.g(y2Var) | i0Var11.g(h1Var15) | i0Var11.g(h1Var13) | i0Var11.g(h1Var16) | i0Var11.g(h1Var3);
                            Object objU20 = i0Var11.U();
                            if (zG16 || objU20 == w0Var3) {
                                final int i23 = 0;
                                final androidx.compose.runtime.h1 h1Var25 = h1Var2;
                                final androidx.compose.runtime.h1 h1Var26 = h1Var15;
                                h1Var4 = h1Var3;
                                final androidx.compose.runtime.h1 h1Var27 = h1Var;
                                objU20 = new Function1() { // from class: in.swiggy.android.widget.rig.compose.r0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj6) {
                                        int i24 = i23;
                                        androidx.compose.runtime.h1 h1Var28 = h1Var23;
                                        Boolean bool = (Boolean) obj6;
                                        bool.getClass();
                                        switch (i24) {
                                            case 0:
                                                if (!Intrinsics.e((Boolean) h1Var28.getValue(), bool)) {
                                                    h1Var28.setValue(bool);
                                                    androidx.compose.runtime.h1 h1Var29 = h1Var14;
                                                    h1Var29.setValue(bool);
                                                    Boolean bool2 = Boolean.TRUE;
                                                    androidx.compose.runtime.h1 h1Var30 = h1Var19;
                                                    h1Var30.setValue(bool2);
                                                    t0.w(h1Var21, h1Var30, h1Var18, h1Var27, y2Var, h1Var25, h1Var26, h1Var13, h1Var29, h1Var16, h1Var4);
                                                }
                                                break;
                                            case 1:
                                                if (!Intrinsics.e((Boolean) h1Var28.getValue(), bool)) {
                                                    h1Var28.setValue(bool);
                                                    androidx.compose.runtime.h1 h1Var31 = h1Var14;
                                                    h1Var31.setValue(bool);
                                                    Boolean bool3 = Boolean.TRUE;
                                                    androidx.compose.runtime.h1 h1Var32 = h1Var19;
                                                    h1Var32.setValue(bool3);
                                                    t0.w(h1Var21, h1Var18, h1Var32, h1Var27, y2Var, h1Var25, h1Var26, h1Var31, h1Var13, h1Var16, h1Var4);
                                                }
                                                break;
                                            default:
                                                if (!Intrinsics.e((Boolean) h1Var28.getValue(), bool)) {
                                                    h1Var28.setValue(bool);
                                                    androidx.compose.runtime.h1 h1Var33 = h1Var14;
                                                    h1Var33.setValue(bool);
                                                    Boolean bool4 = Boolean.TRUE;
                                                    androidx.compose.runtime.h1 h1Var34 = h1Var19;
                                                    h1Var34.setValue(bool4);
                                                    t0.w(h1Var21, h1Var18, h1Var27, h1Var34, y2Var, h1Var25, h1Var33, h1Var26, h1Var13, h1Var16, h1Var4);
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                h1Var5 = h1Var18;
                                h1Var2 = h1Var25;
                                h1Var13 = h1Var13;
                                h1Var16 = h1Var16;
                                h1Var14 = h1Var14;
                                h1Var15 = h1Var26;
                                i0Var11.t0(objU20);
                            } else {
                                h1Var4 = h1Var3;
                                h1Var5 = h1Var18;
                            }
                            final androidx.compose.runtime.h1 h1Var28 = h1Var14;
                            final androidx.compose.runtime.h1 h1Var29 = h1Var16;
                            final androidx.compose.runtime.h1 h1Var30 = h1Var4;
                            final androidx.compose.runtime.h1 h1Var31 = h1Var;
                            androidx.compose.ui.q qVarH = androidx.compose.ui.layout.i0.h(qVar, 0L, 0.05f, (Function1) objU20, 4);
                            boolean zG17 = i0Var11.g(h1Var22) | i0Var11.g(h1Var13) | i0Var11.g(h1Var5) | i0Var11.g(h1Var21) | i0Var11.g(h1Var19) | i0Var11.g(h1Var31) | i0Var11.g(h1Var2) | i0Var11.g(y2Var) | i0Var11.g(h1Var15) | i0Var11.g(h1Var28) | i0Var11.g(h1Var29) | i0Var11.g(h1Var30);
                            Object objU21 = i0Var11.U();
                            if (!zG17) {
                                w0Var2 = w0Var3;
                                if (objU21 != w0Var2) {
                                    h1Var10 = h1Var30;
                                    h1Var11 = h1Var19;
                                    obj5 = objU21;
                                    h1Var7 = h1Var28;
                                    h1Var8 = h1Var21;
                                    h1Var6 = h1Var29;
                                    h1Var9 = h1Var31;
                                }
                                androidx.compose.ui.q qVarH2 = androidx.compose.ui.layout.i0.h(qVarH, 0L, 0.7f, (Function1) obj5, 4);
                                zG2 = i0Var11.g(h1Var24) | i0Var11.g(h1Var15) | i0Var11.g(h1Var9) | i0Var11.g(h1Var8) | i0Var11.g(h1Var11) | i0Var11.g(h1Var5) | i0Var11.g(h1Var2) | i0Var11.g(y2Var) | i0Var11.g(h1Var13) | i0Var11.g(h1Var7) | i0Var11.g(h1Var6) | i0Var11.g(h1Var10);
                                h1Var12 = h1Var11;
                                objU6 = i0Var11.U();
                                if (zG2 || objU6 == w0Var2) {
                                    final int i24 = 2;
                                    final androidx.compose.runtime.h1 h1Var32 = h1Var10;
                                    final androidx.compose.runtime.h1 h1Var33 = h1Var13;
                                    final androidx.compose.runtime.h1 h1Var34 = h1Var7;
                                    final androidx.compose.runtime.h1 h1Var35 = h1Var6;
                                    final androidx.compose.runtime.h1 h1Var36 = h1Var8;
                                    final androidx.compose.runtime.h1 h1Var37 = h1Var2;
                                    final androidx.compose.runtime.h1 h1Var38 = h1Var5;
                                    final androidx.compose.runtime.h1 h1Var39 = h1Var9;
                                    Function1 function13 = new Function1() { // from class: in.swiggy.android.widget.rig.compose.r0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj6) {
                                            int i25 = i24;
                                            androidx.compose.runtime.h1 h1Var210 = h1Var24;
                                            Boolean bool = (Boolean) obj6;
                                            bool.getClass();
                                            switch (i25) {
                                                case 0:
                                                    if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                        h1Var210.setValue(bool);
                                                        androidx.compose.runtime.h1 h1Var211 = h1Var15;
                                                        h1Var211.setValue(bool);
                                                        Boolean bool2 = Boolean.TRUE;
                                                        androidx.compose.runtime.h1 h1Var310 = h1Var39;
                                                        h1Var310.setValue(bool2);
                                                        t0.w(h1Var36, h1Var310, h1Var12, h1Var38, y2Var, h1Var37, h1Var33, h1Var34, h1Var211, h1Var35, h1Var32);
                                                    }
                                                    break;
                                                case 1:
                                                    if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                        h1Var210.setValue(bool);
                                                        androidx.compose.runtime.h1 h1Var311 = h1Var15;
                                                        h1Var311.setValue(bool);
                                                        Boolean bool3 = Boolean.TRUE;
                                                        androidx.compose.runtime.h1 h1Var312 = h1Var39;
                                                        h1Var312.setValue(bool3);
                                                        t0.w(h1Var36, h1Var12, h1Var312, h1Var38, y2Var, h1Var37, h1Var33, h1Var311, h1Var34, h1Var35, h1Var32);
                                                    }
                                                    break;
                                                default:
                                                    if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                        h1Var210.setValue(bool);
                                                        androidx.compose.runtime.h1 h1Var313 = h1Var15;
                                                        h1Var313.setValue(bool);
                                                        Boolean bool4 = Boolean.TRUE;
                                                        androidx.compose.runtime.h1 h1Var314 = h1Var39;
                                                        h1Var314.setValue(bool4);
                                                        t0.w(h1Var36, h1Var12, h1Var38, h1Var314, y2Var, h1Var37, h1Var313, h1Var33, h1Var34, h1Var35, h1Var32);
                                                    }
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var11.t0(function13);
                                    objU6 = function13;
                                }
                                androidx.compose.ui.q qVarH3 = androidx.compose.ui.layout.i0.h(qVarH2, 0L, 1.0f, (Function1) objU6, 4);
                                i0Var11.s(false);
                                return qVarH3;
                            }
                            w0Var2 = w0Var3;
                            final int i25 = 1;
                            final androidx.compose.runtime.h1 h1Var40 = h1Var2;
                            final androidx.compose.runtime.h1 h1Var41 = h1Var15;
                            final androidx.compose.runtime.h1 h1Var42 = h1Var13;
                            obj5 = new Function1() { // from class: in.swiggy.android.widget.rig.compose.r0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    int i26 = i25;
                                    androidx.compose.runtime.h1 h1Var210 = h1Var22;
                                    Boolean bool = (Boolean) obj6;
                                    bool.getClass();
                                    switch (i26) {
                                        case 0:
                                            if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                h1Var210.setValue(bool);
                                                androidx.compose.runtime.h1 h1Var211 = h1Var42;
                                                h1Var211.setValue(bool);
                                                Boolean bool2 = Boolean.TRUE;
                                                androidx.compose.runtime.h1 h1Var310 = h1Var5;
                                                h1Var310.setValue(bool2);
                                                t0.w(h1Var21, h1Var310, h1Var19, h1Var31, y2Var, h1Var40, h1Var41, h1Var28, h1Var211, h1Var29, h1Var30);
                                            }
                                            break;
                                        case 1:
                                            if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                h1Var210.setValue(bool);
                                                androidx.compose.runtime.h1 h1Var311 = h1Var42;
                                                h1Var311.setValue(bool);
                                                Boolean bool3 = Boolean.TRUE;
                                                androidx.compose.runtime.h1 h1Var312 = h1Var5;
                                                h1Var312.setValue(bool3);
                                                t0.w(h1Var21, h1Var19, h1Var312, h1Var31, y2Var, h1Var40, h1Var41, h1Var311, h1Var28, h1Var29, h1Var30);
                                            }
                                            break;
                                        default:
                                            if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                h1Var210.setValue(bool);
                                                androidx.compose.runtime.h1 h1Var313 = h1Var42;
                                                h1Var313.setValue(bool);
                                                Boolean bool4 = Boolean.TRUE;
                                                androidx.compose.runtime.h1 h1Var314 = h1Var5;
                                                h1Var314.setValue(bool4);
                                                t0.w(h1Var21, h1Var19, h1Var31, h1Var314, y2Var, h1Var40, h1Var313, h1Var41, h1Var28, h1Var29, h1Var30);
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            h1Var8 = h1Var21;
                            h1Var11 = h1Var19;
                            h1Var9 = h1Var31;
                            h1Var2 = h1Var40;
                            h1Var7 = h1Var28;
                            h1Var6 = h1Var29;
                            h1Var10 = h1Var30;
                            h1Var13 = h1Var42;
                            h1Var15 = h1Var41;
                            i0Var11.t0(obj5);
                            androidx.compose.ui.q qVarH4 = androidx.compose.ui.layout.i0.h(qVarH, 0L, 0.7f, (Function1) obj5, 4);
                            zG2 = i0Var11.g(h1Var24) | i0Var11.g(h1Var15) | i0Var11.g(h1Var9) | i0Var11.g(h1Var8) | i0Var11.g(h1Var11) | i0Var11.g(h1Var5) | i0Var11.g(h1Var2) | i0Var11.g(y2Var) | i0Var11.g(h1Var13) | i0Var11.g(h1Var7) | i0Var11.g(h1Var6) | i0Var11.g(h1Var10);
                            h1Var12 = h1Var11;
                            objU6 = i0Var11.U();
                            if (zG2) {
                                final int i26 = 2;
                                final androidx.compose.runtime.h1 h1Var310 = h1Var10;
                                final androidx.compose.runtime.h1 h1Var311 = h1Var13;
                                final androidx.compose.runtime.h1 h1Var312 = h1Var7;
                                final androidx.compose.runtime.h1 h1Var313 = h1Var6;
                                final androidx.compose.runtime.h1 h1Var314 = h1Var8;
                                final androidx.compose.runtime.h1 h1Var315 = h1Var2;
                                final androidx.compose.runtime.h1 h1Var316 = h1Var5;
                                final androidx.compose.runtime.h1 h1Var317 = h1Var9;
                                Function1 function14 = new Function1() { // from class: in.swiggy.android.widget.rig.compose.r0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj6) {
                                        int i27 = i26;
                                        androidx.compose.runtime.h1 h1Var210 = h1Var24;
                                        Boolean bool = (Boolean) obj6;
                                        bool.getClass();
                                        switch (i27) {
                                            case 0:
                                                if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                    h1Var210.setValue(bool);
                                                    androidx.compose.runtime.h1 h1Var211 = h1Var15;
                                                    h1Var211.setValue(bool);
                                                    Boolean bool2 = Boolean.TRUE;
                                                    androidx.compose.runtime.h1 h1Var318 = h1Var317;
                                                    h1Var318.setValue(bool2);
                                                    t0.w(h1Var314, h1Var318, h1Var12, h1Var316, y2Var, h1Var315, h1Var311, h1Var312, h1Var211, h1Var313, h1Var310);
                                                }
                                                break;
                                            case 1:
                                                if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                    h1Var210.setValue(bool);
                                                    androidx.compose.runtime.h1 h1Var319 = h1Var15;
                                                    h1Var319.setValue(bool);
                                                    Boolean bool3 = Boolean.TRUE;
                                                    androidx.compose.runtime.h1 h1Var3110 = h1Var317;
                                                    h1Var3110.setValue(bool3);
                                                    t0.w(h1Var314, h1Var12, h1Var3110, h1Var316, y2Var, h1Var315, h1Var311, h1Var319, h1Var312, h1Var313, h1Var310);
                                                }
                                                break;
                                            default:
                                                if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                    h1Var210.setValue(bool);
                                                    androidx.compose.runtime.h1 h1Var3111 = h1Var15;
                                                    h1Var3111.setValue(bool);
                                                    Boolean bool4 = Boolean.TRUE;
                                                    androidx.compose.runtime.h1 h1Var3112 = h1Var317;
                                                    h1Var3112.setValue(bool4);
                                                    t0.w(h1Var314, h1Var12, h1Var316, h1Var3112, y2Var, h1Var315, h1Var3111, h1Var311, h1Var312, h1Var313, h1Var310);
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var11.t0(function14);
                                objU6 = function14;
                            } else {
                                final int i27 = 2;
                                final androidx.compose.runtime.h1 h1Var318 = h1Var10;
                                final androidx.compose.runtime.h1 h1Var319 = h1Var13;
                                final androidx.compose.runtime.h1 h1Var3110 = h1Var7;
                                final androidx.compose.runtime.h1 h1Var3111 = h1Var6;
                                final androidx.compose.runtime.h1 h1Var3112 = h1Var8;
                                final androidx.compose.runtime.h1 h1Var3113 = h1Var2;
                                final androidx.compose.runtime.h1 h1Var3114 = h1Var5;
                                final androidx.compose.runtime.h1 h1Var3115 = h1Var9;
                                Function1 function15 = new Function1() { // from class: in.swiggy.android.widget.rig.compose.r0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj6) {
                                        int i28 = i27;
                                        androidx.compose.runtime.h1 h1Var210 = h1Var24;
                                        Boolean bool = (Boolean) obj6;
                                        bool.getClass();
                                        switch (i28) {
                                            case 0:
                                                if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                    h1Var210.setValue(bool);
                                                    androidx.compose.runtime.h1 h1Var211 = h1Var15;
                                                    h1Var211.setValue(bool);
                                                    Boolean bool2 = Boolean.TRUE;
                                                    androidx.compose.runtime.h1 h1Var3116 = h1Var3115;
                                                    h1Var3116.setValue(bool2);
                                                    t0.w(h1Var3112, h1Var3116, h1Var12, h1Var3114, y2Var, h1Var3113, h1Var319, h1Var3110, h1Var211, h1Var3111, h1Var318);
                                                }
                                                break;
                                            case 1:
                                                if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                    h1Var210.setValue(bool);
                                                    androidx.compose.runtime.h1 h1Var3117 = h1Var15;
                                                    h1Var3117.setValue(bool);
                                                    Boolean bool3 = Boolean.TRUE;
                                                    androidx.compose.runtime.h1 h1Var3118 = h1Var3115;
                                                    h1Var3118.setValue(bool3);
                                                    t0.w(h1Var3112, h1Var12, h1Var3118, h1Var3114, y2Var, h1Var3113, h1Var319, h1Var3117, h1Var3110, h1Var3111, h1Var318);
                                                }
                                                break;
                                            default:
                                                if (!Intrinsics.e((Boolean) h1Var210.getValue(), bool)) {
                                                    h1Var210.setValue(bool);
                                                    androidx.compose.runtime.h1 h1Var3119 = h1Var15;
                                                    h1Var3119.setValue(bool);
                                                    Boolean bool4 = Boolean.TRUE;
                                                    androidx.compose.runtime.h1 h1Var31110 = h1Var3115;
                                                    h1Var31110.setValue(bool4);
                                                    t0.w(h1Var3112, h1Var12, h1Var3114, h1Var31110, y2Var, h1Var3113, h1Var3119, h1Var319, h1Var3110, h1Var3111, h1Var318);
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var11.t0(function15);
                                objU6 = function15;
                            }
                            androidx.compose.ui.q qVarH5 = androidx.compose.ui.layout.i0.h(qVarH4, 0L, 1.0f, (Function1) objU6, 4);
                            i0Var11.s(false);
                            return qVarH5;
                        }
                    }), i0Var10, i22 & 14);
                } else {
                    i0Var10.c0();
                }
                y1 y1VarW16 = i0Var10.w();
                if (y1VarW16 != null) {
                    y1VarW16.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 21, this, c2Var, k0Var, yVar);
                }
                break;
            case 9:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var11 = (i0) mVar;
                i0Var11.l0(-2071038237);
                int i23 = (i2 & 6) == 0 ? i2 | (i0Var11.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i23 |= i0Var11.g(yVar) ? 256 : 128;
                }
                if (i0Var11.Z(i23 & 1, (i23 & 131) != 130)) {
                    in.swiggy.android.widget.search.error.compose.d dVar = c2Var instanceof in.swiggy.android.widget.search.error.compose.d ? (in.swiggy.android.widget.search.error.compose.d) c2Var : null;
                    if (dVar == null) {
                        y1VarW5 = i0Var11.w();
                        if (y1VarW5 != null) {
                            final int i24 = 0;
                            function6 = new Function2(this) { // from class: in.swiggy.android.widget.search.error.compose.h
                                public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i25 = i24;
                                    int i26 = i2;
                                    switch (i25) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i26 | 1));
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i26 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        z2 = (i23 & 896) == 256;
                        Object objU6 = i0Var11.U();
                        if (z2 || objU6 == w0Var) {
                            objU6 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 21);
                            i0Var11.t0(objU6);
                        }
                        i.i(dVar, (Function0) objU6, n2.f3607c, i0Var11, 384);
                    }
                    y1VarW5.f6839d = function6;
                } else {
                    i0Var11.c0();
                }
                y1VarW5 = i0Var11.w();
                if (y1VarW5 != null) {
                    final int i25 = 1;
                    function6 = new Function2(this) { // from class: in.swiggy.android.widget.search.error.compose.h
                        public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i26 = i25;
                            int i27 = i2;
                            switch (i26) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i27 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj, j.t(i27 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW5.f6839d = function6;
                }
                break;
            case 10:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var12 = (i0) mVar;
                i0Var12.l0(670177636);
                int i26 = (i2 & 6) == 0 ? i2 | (i0Var12.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i26 |= i0Var12.g(yVar) ? 256 : 128;
                }
                if (i0Var12.Z(i26 & 1, (i26 & 131) != 130)) {
                    in.swiggy.android.widget.searchlanding.loading.compose.f fVar3 = c2Var instanceof in.swiggy.android.widget.searchlanding.loading.compose.f ? (in.swiggy.android.widget.searchlanding.loading.compose.f) c2Var : null;
                    if (fVar3 == null) {
                        y1VarW6 = i0Var12.w();
                        if (y1VarW6 != null) {
                            final int i27 = 0;
                            function7 = new Function2(this) { // from class: in.swiggy.android.widget.searchlanding.loading.compose.k
                                public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i28 = i27;
                                    int i29 = i2;
                                    switch (i28) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i29 | 1));
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i29 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        z2 = (i26 & 896) == 256;
                        Object objU7 = i0Var12.U();
                        if (z2 || objU7 == w0Var) {
                            objU7 = new in.swiggy.android.widget.dish.compose.a(yVar, 22);
                            i0Var12.t0(objU7);
                        }
                        in.swiggy.android.widget.searchlanding.loading.compose.j.d(fVar3, (Function1) objU7, n2.e(qVarC, 1.0f), i0Var12, 384);
                    }
                    y1VarW6.f6839d = function7;
                } else {
                    i0Var12.c0();
                }
                y1VarW6 = i0Var12.w();
                if (y1VarW6 != null) {
                    final int i28 = 1;
                    function7 = new Function2(this) { // from class: in.swiggy.android.widget.searchlanding.loading.compose.k
                        public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i29 = i28;
                            int i210 = i2;
                            switch (i29) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i210 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i210 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW6.f6839d = function7;
                }
                break;
            case 11:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var13 = (i0) mVar;
                i0Var13.l0(1903026732);
                int i29 = (i2 & 6) == 0 ? i2 | (i0Var13.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i29 |= i0Var13.g(yVar) ? 256 : 128;
                }
                if (i0Var13.Z(i29 & 1, (i29 & 131) != 130)) {
                    in.swiggy.android.widget.searchsuggestion.itemnew.compose.l lVar = c2Var instanceof in.swiggy.android.widget.searchsuggestion.itemnew.compose.l ? (in.swiggy.android.widget.searchsuggestion.itemnew.compose.l) c2Var : null;
                    if (lVar == null) {
                        y1VarW7 = i0Var13.w();
                        if (y1VarW7 != null) {
                            final int i30 = 0;
                            function8 = new Function2(this) { // from class: in.swiggy.android.widget.searchsuggestion.itemnew.compose.p
                                public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i31 = i30;
                                    int i32 = i2;
                                    switch (i31) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i32 | 1));
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i32 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        View view = (View) i0Var13.k(AndroidCompositionLocals_androidKt.f7936f);
                        boolean zI = i0Var13.i(view) | ((i29 & 896) == 256);
                        Object objU8 = i0Var13.U();
                        Object obj = objU8;
                        if (zI || objU8 == w0Var) {
                            in.swiggy.android.widget.grid.restaurant.collection.item.compose.a aVar2 = new in.swiggy.android.widget.grid.restaurant.collection.item.compose.a(view, yVar, i5);
                            i0Var13.t0(aVar2);
                            obj = aVar2;
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.m(lVar, (Function0) obj, null, i0Var13, 0);
                    }
                    y1VarW7.f6839d = function8;
                } else {
                    i0Var13.c0();
                }
                y1VarW7 = i0Var13.w();
                if (y1VarW7 != null) {
                    final int i31 = 1;
                    function8 = new Function2(this) { // from class: in.swiggy.android.widget.searchsuggestion.itemnew.compose.p
                        public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            int i32 = i31;
                            int i33 = i2;
                            switch (i32) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i33 | 1));
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i33 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW7.f6839d = function8;
                }
                break;
            case 12:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var14 = (i0) mVar;
                i0Var14.l0(-1363418213);
                int i32 = (i2 & 6) == 0 ? i2 | (i0Var14.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i32 |= i0Var14.g(yVar) ? 256 : 128;
                }
                if (i0Var14.Z(i32 & 1, (i32 & 131) != 130)) {
                    k kVar = c2Var instanceof k ? (k) c2Var : null;
                    if (kVar == null) {
                        y1VarW8 = i0Var14.w();
                        if (y1VarW8 != null) {
                            final int i33 = 0;
                            function9 = new Function2(this) { // from class: in.swiggy.android.widget.searchsuggestion.loading.compose.m
                                public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    int i34 = i33;
                                    int i35 = i2;
                                    switch (i34) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i35 | 1));
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i35 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        z2 = (i32 & 896) == 256;
                        Object objU9 = i0Var14.U();
                        if (z2 || objU9 == w0Var) {
                            objU9 = new in.swiggy.android.widget.dish.compose.a(yVar, 23);
                            i0Var14.t0(objU9);
                        }
                        in.swiggy.android.widget.searchsuggestion.loading.compose.l.d(kVar, (Function1) objU9, n2.f3607c, i0Var14, 384);
                    }
                    y1VarW8.f6839d = function9;
                } else {
                    i0Var14.c0();
                }
                y1VarW8 = i0Var14.w();
                if (y1VarW8 != null) {
                    final int i34 = 1;
                    function9 = new Function2(this) { // from class: in.swiggy.android.widget.searchsuggestion.loading.compose.m
                        public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            int i35 = i34;
                            int i36 = i2;
                            switch (i35) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i36 | 1));
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i36 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW8.f6839d = function9;
                }
                break;
            case 13:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var15 = (i0) mVar;
                i0Var15.l0(209358362);
                int i35 = (i2 & 6) == 0 ? i2 | (i0Var15.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i35 |= i0Var15.g(yVar) ? 256 : 128;
                }
                if (i0Var15.Z(i35 & 1, (i35 & 131) != 130)) {
                    in.swiggy.android.widget.searchsuggestion.nudge.compose.b bVar4 = c2Var instanceof in.swiggy.android.widget.searchsuggestion.nudge.compose.b ? (in.swiggy.android.widget.searchsuggestion.nudge.compose.b) c2Var : null;
                    if (bVar4 == null) {
                        y1VarW9 = i0Var15.w();
                        if (y1VarW9 != null) {
                            final int i36 = 0;
                            function10 = new Function2(this) { // from class: in.swiggy.android.widget.searchsuggestion.nudge.compose.h
                                public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    int i37 = i36;
                                    int i38 = i2;
                                    switch (i37) {
                                        case 0:
                                            ((Integer) obj3).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj2, j.t(i38 | 1));
                                            break;
                                        default:
                                            ((Integer) obj3).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj2, j.t(i38 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        View view2 = (View) i0Var15.k(AndroidCompositionLocals_androidKt.f7936f);
                        boolean zI2 = i0Var15.i(view2) | ((i35 & 896) == 256);
                        Object objU10 = i0Var15.U();
                        Object obj2 = objU10;
                        if (zI2 || objU10 == w0Var) {
                            in.swiggy.android.widget.grid.restaurant.collection.item.compose.a aVar3 = new in.swiggy.android.widget.grid.restaurant.collection.item.compose.a(view2, yVar, 5);
                            i0Var15.t0(aVar3);
                            obj2 = aVar3;
                        }
                        in.swiggy.android.widget.searchsuggestion.nudge.compose.g.c(bVar4, (Function0) obj2, null, i0Var15, 0);
                    }
                    y1VarW9.f6839d = function10;
                } else {
                    i0Var15.c0();
                }
                y1VarW9 = i0Var15.w();
                if (y1VarW9 != null) {
                    final int i37 = 1;
                    function10 = new Function2(this) { // from class: in.swiggy.android.widget.searchsuggestion.nudge.compose.h
                        public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            int i38 = i37;
                            int i39 = i2;
                            switch (i38) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj3, j.t(i39 | 1));
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj3, j.t(i39 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW9.f6839d = function10;
                }
                break;
            case 14:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var16 = (i0) mVar;
                i0Var16.l0(-257831157);
                int i38 = (i2 & 6) == 0 ? i2 | (i0Var16.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i38 |= i0Var16.g(yVar) ? 256 : 128;
                }
                if (i0Var16.Z(i38 & 1, (i38 & 131) != 130)) {
                    in.swiggy.android.widget.searchsuggestion.showall.v2.compose.c cVar2 = c2Var instanceof in.swiggy.android.widget.searchsuggestion.showall.v2.compose.c ? (in.swiggy.android.widget.searchsuggestion.showall.v2.compose.c) c2Var : null;
                    if (cVar2 == null) {
                        y1VarW10 = i0Var16.w();
                        if (y1VarW10 != null) {
                            final int i39 = 0;
                            function11 = new Function2(this) { // from class: in.swiggy.android.widget.searchsuggestion.showall.v2.compose.f
                                public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    int i40 = i39;
                                    int i41 = i2;
                                    switch (i40) {
                                        case 0:
                                            ((Integer) obj4).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj3, j.t(i41 | 1));
                                            break;
                                        default:
                                            ((Integer) obj4).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj3, j.t(i41 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        z3 = (i38 & 896) == 256;
                        Object objU11 = i0Var16.U();
                        if (z3 || objU11 == w0Var) {
                            objU11 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 22);
                            i0Var16.t0(objU11);
                        }
                        in.swiggy.android.widget.list.expandable.cta.di.a.h(cVar2, (Function0) objU11, null, i0Var16, 0);
                    }
                    y1VarW10.f6839d = function11;
                } else {
                    i0Var16.c0();
                }
                y1VarW10 = i0Var16.w();
                if (y1VarW10 != null) {
                    final int i40 = 1;
                    function11 = new Function2(this) { // from class: in.swiggy.android.widget.searchsuggestion.showall.v2.compose.f
                        public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            int i41 = i40;
                            int i42 = i2;
                            switch (i41) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj3, j.t(i42 | 1));
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj3, j.t(i42 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW10.f6839d = function11;
                }
                break;
            case 15:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var17 = (i0) mVar;
                i0Var17.l0(-1485274999);
                int i41 = (i2 & 6) == 0 ? i2 | (i0Var17.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i41 |= i0Var17.g(yVar) ? 256 : 128;
                }
                if (i0Var17.Z(i41 & 1, (i41 & 131) != 130)) {
                    in.swiggy.android.widget.staggered.grid.compose.kit.h hVar = c2Var instanceof in.swiggy.android.widget.staggered.grid.compose.kit.h ? (in.swiggy.android.widget.staggered.grid.compose.kit.h) c2Var : null;
                    if (hVar == null) {
                        y1VarW11 = i0Var17.w();
                        if (y1VarW11 != null) {
                            final int i42 = 0;
                            function12 = new Function2(this) { // from class: in.swiggy.android.widget.staggered.grid.compose.b
                                public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj3, Object obj4) {
                                    int i43 = i42;
                                    int i44 = i2;
                                    switch (i43) {
                                        case 0:
                                            ((Integer) obj4).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj3, j.t(i44 | 1));
                                            break;
                                        default:
                                            ((Integer) obj4).getClass();
                                            this.b.a(c2Var, k0Var, yVar, (m) obj3, j.t(i44 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    } else {
                        com.facebook.appevents.internal.e.e(hVar.v, g.d(-1286365378, new in.swiggy.android.widget.restaurant.collection.header.compose.a(21, hVar, yVar), i0Var17), i0Var17, 48);
                    }
                    y1VarW11.f6839d = function12;
                } else {
                    i0Var17.c0();
                }
                y1VarW11 = i0Var17.w();
                if (y1VarW11 != null) {
                    final int i43 = 1;
                    function12 = new Function2(this) { // from class: in.swiggy.android.widget.staggered.grid.compose.b
                        public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.c b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            int i44 = i43;
                            int i45 = i2;
                            switch (i44) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj3, j.t(i45 | 1));
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (m) obj3, j.t(i45 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW11.f6839d = function12;
                }
                break;
            case 16:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var18 = (i0) mVar;
                i0Var18.l0(-925815227);
                int i44 = (i2 & 6) == 0 ? i2 | (i0Var18.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i44 |= i0Var18.g(yVar) ? 256 : 128;
                }
                if (i0Var18.Z(i44 & 1, (i44 & 131) != 130)) {
                    in.swiggy.android.widget.stores.compose.kit.d dVar2 = (in.swiggy.android.widget.stores.compose.kit.d) c2Var;
                    in.swiggy.android.widget.griddishfirst.view.di.a aVar4 = dVar2.f78759l;
                    z3 = (i44 & 896) == 256;
                    Object objU12 = i0Var18.U();
                    if (z3 || objU12 == w0Var) {
                        objU12 = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 25);
                        i0Var18.t0(objU12);
                    }
                    Function0 function0 = (Function0) objU12;
                    if (Intrinsics.e(aVar4, l2Var)) {
                        i0Var18.j0(1318856582);
                        i0Var18.s(false);
                        qVarM = n2.e(qVarC, 1.0f);
                    } else {
                        i0Var18.j0(1318918396);
                        qVarM = in.swiggy.android.widget.compose.kit.e.m(dVar2.f78758k, aVar4, i0Var18);
                        i0Var18.s(false);
                    }
                    o.f(dVar2, function0, qVarM, i0Var18, i44 & 14);
                } else {
                    i0Var18.c0();
                }
                y1 y1VarW17 = i0Var18.w();
                if (y1VarW17 != null) {
                    y1VarW17.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 29, this, c2Var, k0Var, yVar);
                }
                break;
            case 17:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var19 = (i0) mVar;
                i0Var19.l0(1018331803);
                int i45 = (i2 & 6) == 0 ? i2 | (i0Var19.g(c2Var) ? 4 : 2) : i2;
                if (i0Var19.Z(i45 & 1, (i45 & 3) != 2)) {
                    com.google.android.play.core.splitinstall.l.f((in.swiggy.android.widget.p003super.savings.compose.b) c2Var, qVarC, i0Var19, (i45 & 14) | 48);
                } else {
                    i0Var19.c0();
                }
                y1 y1VarW18 = i0Var19.w();
                if (y1VarW18 != null) {
                    y1VarW18.f6839d = new in.swiggy.android.widget.p003super.savings.compose.c(this, c2Var, k0Var, yVar, i2, 0);
                }
                break;
            case 18:
                b(c2Var, k0Var, yVar, mVar, i2);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                c(c2Var, k0Var, yVar, mVar, i2);
                break;
            case 20:
                d(c2Var, k0Var, yVar, mVar, i2);
                break;
            default:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var20 = (i0) mVar;
                i0Var20.l0(-732345496);
                int i46 = (i2 & 6) == 0 ? (i0Var20.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i46 |= i0Var20.g(yVar) ? 256 : 128;
                }
                if (i0Var20.Z(i46 & 1, (i46 & 131) != 130)) {
                    h0.h((in.swiggy.android.widget.widget.grid.dynamic.fliptext.compose.c) c2Var, yVar, null, i0Var20, ((i46 >> 3) & 112) | (i46 & 14));
                } else {
                    i0Var20.c0();
                }
                y1 y1VarW19 = i0Var20.w();
                if (y1VarW19 != null) {
                    y1VarW19.f6839d = new in.swiggy.android.widget.p003super.savings.compose.c(this, c2Var, k0Var, yVar, i2, 2);
                }
                break;
        }
    }
}
