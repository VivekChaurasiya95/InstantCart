package in.swiggy.android.widget.menu.cross.sell.compose;

import android.content.Context;
import android.content.res.Configuration;
import androidx.appcompat.app.c0;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.m;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.s0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.compose.theme.b0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menu.common.components.compose.MenuItemGradientDirection;
import in.swiggy.android.widget.compose.kit.d0;
import in.swiggy.android.widget.compose.kit.v;
import in.swiggy.android.widget.grid.dish.first.compose.e0;
import in.swiggy.android.widget.grid.dish.first.compose.t;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellDietaryType;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellDishBadge;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellHeaderVersion;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellPointerSide;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.l;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.o;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.p;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.s;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c f75097a = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c(2);
    public static final v b = new v(1.0f, null, 5);

    public static final void a(l lVar, q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1317647599);
        int i3 = (i0Var.g(lVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (!i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.c0();
        } else if (lVar instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.j) {
            i0Var.j0(-756003293);
            q qVarP = n2.p(qVar, 72.0f, 46.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarP);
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
            in.swiggy.android.widget.menu.cross.sell.compose.kit.j jVar = (in.swiggy.android.widget.menu.cross.sell.compose.kit.j) lVar;
            String str = jVar.f75106a;
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
            w wVar = w.f3660a;
            n nVar = n.b;
            h(str, 40.0f, wVar.a(nVar, gVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 48, 8);
            h(jVar.b, 46.0f, wVar.a(nVar, androidx.compose.ui.b.f6883f), 3.0f, i0Var, 3120, 0);
            i0Var.s(true);
            i0Var.s(false);
        } else {
            if (!lVar.equals(in.swiggy.android.widget.menu.cross.sell.compose.kit.k.f75107a)) {
                throw defpackage.w.y(-756005149, i0Var, false);
            }
            i0Var.j0(-1960626598);
            com.airbnb.lottie.compose.c.b(com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/cross_sell_icon_lottie.lottie"), null, i0Var, 6, 62).getValue(), n2.o(qVar, 46.0f), false, null, Integer.MAX_VALUE, false, null, false, i0Var, 1572864, 0, 4194236);
            i0Var = i0Var;
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(lVar, qVar, i2, 17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(List list, l2 l2Var, Function1 function1, q qVar, m mVar, int i2) {
        int i3;
        boolean z;
        Object obj;
        char c2;
        Object obj2;
        int i4;
        int i5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1523112684);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(l2Var) ? 32 : 16;
        }
        int i6 = 256;
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i7 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, f2.g(qVar, l2Var, false));
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(16.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(1723489237);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                in.swiggy.android.widget.menu.cross.sell.compose.kit.m mVar2 = (in.swiggy.android.widget.menu.cross.sell.compose.kit.m) it.next();
                in.swiggy.android.widget.grid.dish.first.compose.kit.m mVar3 = mVar2.p;
                if (mVar3 == null) {
                    i4 = i6;
                    i5 = i7;
                } else {
                    String str = mVar2.f75108a;
                    int i8 = i3 & 896;
                    int i9 = (i8 == i6 ? 1 : i7) | (i0Var.g(mVar2) ? 1 : 0);
                    Object objU = i0Var.U();
                    Object obj3 = androidx.compose.runtime.l.f6605a;
                    Object obj4 = objU;
                    if (i9 != 0 || objU == obj3) {
                        Object cVar = new c(function1, mVar2, i7);
                        i0Var.t0(cVar);
                        obj4 = cVar;
                    }
                    q qVarC = d0.c(n.b, str, b, (Function0) obj4, 4);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    k kVarM2 = i0Var.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarC);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function2 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    boolean zG = (i8 == 256) | i0Var.g(mVar2);
                    Object objU2 = i0Var.U();
                    if (zG || objU2 == obj3) {
                        z = true;
                        Object cVar2 = new c(function1, mVar2, 1);
                        i0Var.t0(cVar2);
                        obj = cVar2;
                    } else {
                        z = true;
                        obj = objU2;
                    }
                    Function0 function3 = (Function0) obj;
                    boolean zG2 = (i8 == 256 ? z : false) | i0Var.g(mVar2);
                    Object objU3 = i0Var.U();
                    if (zG2 || objU3 == obj3) {
                        c2 = 2;
                        Object cVar3 = new c(function1, mVar2, 2);
                        i0Var.t0(cVar3);
                        obj2 = cVar3;
                    } else {
                        c2 = 2;
                        obj2 = objU3;
                    }
                    Function0 function4 = (Function0) obj2;
                    boolean zG3 = (i8 == 256 ? z : false) | i0Var.g(mVar2);
                    Object objU4 = i0Var.U();
                    Object obj5 = objU4;
                    if (zG3 || objU4 == obj3) {
                        Object cVar4 = new c(function1, mVar2, 3);
                        i0Var.t0(cVar4);
                        obj5 = cVar4;
                    }
                    Function0 function5 = (Function0) obj5;
                    boolean z2 = i8 == 256 ? z : false;
                    Object objU5 = i0Var.U();
                    Object obj6 = objU5;
                    if (z2 || objU5 == obj3) {
                        Object eVar = new in.swiggy.android.widget.entity.masthead.compose.e(26, function1);
                        i0Var.t0(eVar);
                        obj6 = eVar;
                    }
                    i4 = 256;
                    boolean z3 = z;
                    i5 = 0;
                    t.h(mVar3, null, function3, function4, function5, (Function0) obj6, i0Var, 0);
                    i0Var.s(z3);
                }
                i7 = i5;
                i6 = i4;
                i3 = i3;
            }
            i0Var.s(i7);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 19, list, l2Var, function1, qVar);
        }
    }

    public static final void c(final List list, final o oVar, final l2 l2Var, final Function1 function1, final q qVar, m mVar, final int i2) {
        i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1249016892);
        int i3 = i2 | (i0Var2.i(list) ? 4 : 2) | (i0Var2.g(oVar) ? 32 : 16) | (i0Var2.g(l2Var) ? 256 : 128) | (i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(qVar) ? 16384 : 8192);
        boolean z = true;
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z2 = oVar.f75133e;
            int i4 = oVar.b;
            int i5 = oVar.f75131c;
            if (z2) {
                i0Var2.j0(-2134140994);
                int i6 = i3 & 14;
                int i7 = i3 >> 3;
                b(list, l2Var, function1, qVar, i0Var2, (i7 & 7168) | i6 | (i7 & 112) | (i7 & 896));
                i0Var2.s(false);
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                final int i8 = 0;
                function2 = new Function2(list, oVar, l2Var, function1, qVar, i2, i8) { // from class: in.swiggy.android.widget.menu.cross.sell.compose.b

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f75041a;
                    public final /* synthetic */ List b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ o f75042c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ l2 f75043d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Function1 f75044e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ q f75045f;

                    {
                        this.f75041a = i8;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f75041a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(1);
                                i.c(this.b, this.f75042c, this.f75043d, this.f75044e, this.f75045f, (m) obj, iT);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(1);
                                i.c(this.b, this.f75042c, this.f75043d, this.f75044e, this.f75045f, (m) obj, iT2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var = i0Var2;
                i0Var.j0(2138105286);
                i0Var.s(false);
                int i9 = oVar.f75132d - (i5 * i4);
                if (i9 < 0) {
                    i9 = 0;
                }
                float f2 = i9 + (i4 > 1 ? 3.0f : 0.0f);
                q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, f2.g(qVar, l2Var, false));
                i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
                int iHashCode = Long.hashCode(i0Var.T);
                k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(125950794);
                List list2 = list;
                if (i4 < 1) {
                    i4 = 1;
                }
                for (List<in.swiggy.android.widget.menu.cross.sell.compose.kit.m> list3 : CollectionsKt.M(list2, i4)) {
                    a0 a0VarA = z.a(new androidx.compose.foundation.layout.h(f2, z, new c0(false)), androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    k kVarM2 = i0Var.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var, n.b);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function3 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function3);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    i0Var.j0(-2050053125);
                    for (in.swiggy.android.widget.menu.cross.sell.compose.kit.m mVar2 : list3) {
                        int i10 = mVar2.o;
                        Integer numValueOf = Integer.valueOf(i10);
                        if (i10 <= 0) {
                            numValueOf = null;
                        }
                        o(mVar2, numValueOf != null ? numValueOf.intValue() : i5, function1, i0Var, (i3 >> 3) & 896);
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                    z = true;
                }
                i0Var.s(false);
                i0Var.s(z);
            }
            y1VarW.f6839d = function2;
        }
        i0Var = i0Var2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i11 = 1;
            function2 = new Function2(list, oVar, l2Var, function1, qVar, i2, i11) { // from class: in.swiggy.android.widget.menu.cross.sell.compose.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f75041a;
                public final /* synthetic */ List b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ o f75042c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ l2 f75043d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function1 f75044e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ q f75045f;

                {
                    this.f75041a = i11;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f75041a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            i.c(this.b, this.f75042c, this.f75043d, this.f75044e, this.f75045f, (m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            i.c(this.b, this.f75042c, this.f75043d, this.f75044e, this.f75045f, (m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void d(final p pVar, m mVar, final int i2) {
        final int i3;
        y1 y1VarW;
        Function2 function2;
        TextColor textColor;
        MenuItemGradientDirection menuItemGradientDirection;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1305784256);
        int i4 = (i0Var.g(pVar) ? 4 : 2) | i2;
        final int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            boolean z = pVar.f75142j;
            String str = pVar.f75134a;
            String str2 = pVar.b;
            String strD = null;
            if (z) {
                i0Var.j0(1100083125);
                if (str2 != null) {
                    if (StringsKt.T(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        strD = defpackage.w.D("(", str2, ")");
                    }
                }
                String str3 = strD;
                List list = pVar.f75135c;
                switch (h.f75096c[pVar.f75136d.ordinal()]) {
                    case 1:
                        menuItemGradientDirection = MenuItemGradientDirection.LEFT_TO_RIGHT;
                        break;
                    case 2:
                        menuItemGradientDirection = MenuItemGradientDirection.RIGHT_TO_LEFT;
                        break;
                    case 3:
                        menuItemGradientDirection = MenuItemGradientDirection.TOP_TO_BOTTOM;
                        break;
                    case 4:
                        menuItemGradientDirection = MenuItemGradientDirection.BOTTOM_TO_TOP;
                        break;
                    case 5:
                        menuItemGradientDirection = MenuItemGradientDirection.TOP_LEFT_TO_BOTTOM_RIGHT;
                        break;
                    case 6:
                        menuItemGradientDirection = MenuItemGradientDirection.TOP_RIGHT_TO_BOTTOM_LEFT;
                        break;
                    case 7:
                        menuItemGradientDirection = MenuItemGradientDirection.BOTTOM_RIGHT_TO_TOP_LEFT;
                        break;
                    case 8:
                        menuItemGradientDirection = MenuItemGradientDirection.BOTTOM_LEFT_TO_TOP_RIGHT;
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return;
                }
                org.slf4j.helpers.g.f(str, str3, list, menuItemGradientDirection, pVar.f75137e, pVar.f75138f, pVar.f75139g, pVar.f75140h, pVar.f75141i, true, null, i0Var, 805306368);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(pVar, i2, i5) { // from class: in.swiggy.android.widget.menu.cross.sell.compose.f

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f75060a;
                        public final /* synthetic */ p b;

                        {
                            this.f75060a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f75060a;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    i.d(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    i.d(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                i0Var.j0(1065553186);
                i0Var.s(false);
                Float fG = kotlin.text.w.g(str);
                if (fG == null || fG.floatValue() < 4.0f) {
                    Float fG2 = kotlin.text.w.g(str);
                    textColor = (fG2 == null || fG2.floatValue() < 3.0f) ? TextColor.RATING_LOW : TextColor.RATING_VERY_GOOD;
                } else {
                    textColor = TextColor.RATING_EXCELLENT;
                }
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                k kVarM = i0Var.m();
                n nVar = n.b;
                q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(textColor, i0Var), 5), i0Var, 440, 56);
                n1.a(i0Var, n2.s(nVar, 2.0f));
                TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                i0Var = i0Var;
                x.g(str, textStyleV2, textColor, null, 1, null, 0, false, null, false, null, null, null, i0Var, 24624, 0, 8168);
                String str4 = (str2 == null || StringsKt.T(str2)) ? null : str2;
                if (str4 == null) {
                    i0Var.j0(1433370704);
                } else {
                    i0Var.j0(1433370705);
                    n1.a(i0Var, n2.s(nVar, 2.0f));
                    x.g(defpackage.w.D("(", str4, ")"), textStyleV2, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8168);
                }
                i0Var.s(false);
                i3 = 1;
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i3 = 1;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(pVar, i2, i3) { // from class: in.swiggy.android.widget.menu.cross.sell.compose.f

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f75060a;
                public final /* synthetic */ p b;

                {
                    this.f75060a = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f75060a;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            i.d(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            i.d(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v8 */
    public static final void e(in.swiggy.android.widget.menu.cross.sell.compose.kit.n nVar, boolean z, Function0 function0, m mVar, int i2) {
        i0 i0Var;
        int i3;
        int i4;
        i0 i0Var2;
        Function2 function2;
        Function2 function3;
        Function1 function1;
        n nVar2;
        boolean z2;
        i0 i0Var3;
        ?? r15;
        i0 i0Var4;
        boolean z3;
        i0 i0Var5;
        ?? r12;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.n nVar3 = nVar;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6880c;
        i0 i0Var6 = (i0) mVar;
        i0Var6.l0(552453134);
        int i5 = i2 | (i0Var6.g(nVar3) ? 4 : 2) | (i0Var6.h(z) ? 32 : 16) | (i0Var6.i(function0) ? 256 : 128);
        if (i0Var6.Z(i5 & 1, (i5 & 147) != 146)) {
            n nVar4 = n.b;
            q qVarThen = androidx.compose.foundation.layout.k.o(n2.e(nVar4, 1.0f), z ? 16.0f : 12.0f, z ? 20.0f : 18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12).then(z ? in.swiggy.android.widget.compose.kit.e.c(nVar4, function0) : nVar4);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var6.T);
            k kVarM = i0Var6.m();
            q qVarD = androidx.compose.ui.j.d(i0Var6, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var6.n0();
            if (i0Var6.S) {
                i0Var6.l(function4);
            } else {
                i0Var6.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var6, z0VarD, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var6, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var6, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var6, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var6, qVarD, function9);
            q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar4, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (z || nVar3.f75129k) ? 4.0f : 94.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var6, 48);
            int iHashCode2 = Long.hashCode(i0Var6.T);
            k kVarM2 = i0Var6.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var6, qVarO);
            i0Var6.n0();
            if (i0Var6.S) {
                i0Var6.l(function4);
            } else {
                i0Var6.w0();
            }
            androidx.compose.runtime.j.r(i0Var6, i2VarA, function5);
            androidx.compose.runtime.j.r(i0Var6, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var6, function7, i0Var6, function8);
            androidx.compose.runtime.j.r(i0Var6, qVarD2, function9);
            MenuCrossSellHeaderVersion menuCrossSellHeaderVersion = nVar3.f75120a;
            int i6 = nVar3.f75123e;
            boolean z4 = nVar3.f75129k;
            if (menuCrossSellHeaderVersion == MenuCrossSellHeaderVersion.V2 && z) {
                i0Var6.j0(1216283422);
                i3 = 0;
                m(nVar3.f75124f, i0Var6, 0);
                com.swiggy.gandalf.widgets.v2.h.v(nVar4, 8.0f, i0Var6, false);
            } else {
                i3 = 0;
                i0Var6.j0(1200855466);
                i0Var6.s(false);
            }
            q qVarA = j2.a(nVar4, 1.0f);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var6, i3);
            int iHashCode3 = Long.hashCode(i0Var6.T);
            k kVarM3 = i0Var6.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var6, qVarA);
            i0Var6.n0();
            if (i0Var6.S) {
                i0Var6.l(function4);
            } else {
                i0Var6.w0();
            }
            androidx.compose.runtime.j.r(i0Var6, a0VarA, function5);
            androidx.compose.runtime.j.r(i0Var6, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var6, function7, i0Var6, function8);
            androidx.compose.runtime.j.r(i0Var6, qVarD3, function9);
            in.swiggy.android.widget.menu.cross.sell.compose.kit.q qVar = nVar3.b;
            x.g(qVar.f75143a, qVar.b, qVar.f75144c, null, 1, null, 2, false, null, false, null, null, null, i0Var6, 1597440, 0, 8104);
            i0 i0Var7 = i0Var6;
            if (!z || z4) {
                i4 = 1531122132;
                i0Var7.j0(1531122132);
                i0Var2 = i0Var7;
            } else {
                i0Var7.j0(1712479484);
                in.swiggy.android.widget.menu.cross.sell.compose.kit.q qVar2 = nVar3.f75121c;
                if (qVar2 == null) {
                    i0Var7.j0(1547256453);
                    i0Var7.s(false);
                    i4 = 1531122132;
                    i0Var2 = i0Var7;
                } else {
                    i0Var7.j0(1547256454);
                    i4 = 1531122132;
                    x.g(qVar2.f75143a, qVar2.b, qVar2.f75144c, null, 2, null, 2, false, null, false, null, null, null, i0Var7, 1597440, 0, 8104);
                    i0 i0Var8 = i0Var7;
                    i0Var8.s(false);
                    i0Var2 = i0Var8;
                }
            }
            i0Var2.s(false);
            if (!z || z4) {
                x0.D(i0Var2, 1547847004, nVar4, 2.0f, i0Var2);
                i2 i2VarA2 = g2.a(fVar2, fVar, i0Var2, 48);
                int iHashCode4 = Long.hashCode(i0Var2.T);
                k kVarM4 = i0Var2.m();
                q qVarD4 = androidx.compose.ui.j.d(i0Var2, nVar4);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function4);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA2, function5);
                function2 = function6;
                androidx.compose.runtime.j.r(i0Var2, kVarM4, function2);
                androidx.activity.a.u(iHashCode4, i0Var2, function7, i0Var2, function8);
                function3 = function9;
                androidx.compose.runtime.j.r(i0Var2, qVarD4, function3);
                String str = nVar.f75122d;
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                }
                i0 i0Var9 = i0Var2;
                function1 = function8;
                nVar2 = nVar4;
                x.g(str, textStyleV2, textColor, new r1(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), 1, null, 2, false, null, false, null, null, null, i0Var9, 1597872, 0, 8096);
                i0 i0Var10 = i0Var9;
                if (i6 > 0) {
                    i0Var10.j0(-265405835);
                    n1.a(i0Var10, n2.s(nVar2, 4.0f));
                    x.g(androidx.camera.camera2.internal.l.j(i6, "+", " more"), TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, null, 1, null, 0, false, null, false, null, null, null, i0Var10, 25008, 0, 8168);
                    i0Var3 = i0Var10;
                    z2 = false;
                } else {
                    z2 = false;
                    i0Var10.j0(-282843490);
                    i0Var3 = i0Var10;
                }
                i0Var3.s(z2);
                r15 = 1;
                i0Var3.s(true);
                i0Var3.s(z2);
                i0Var4 = i0Var3;
            } else {
                i0Var2.j0(i4);
                i0Var2.s(false);
                function2 = function6;
                function1 = function8;
                function3 = function9;
                nVar2 = nVar4;
                r15 = 1;
                i0Var4 = i0Var2;
            }
            i0Var4.s(r15);
            i0Var4.s(r15);
            w wVar = w.f3660a;
            if (z && z4) {
                i0Var4.j0(288898574);
                q qVarC = in.swiggy.android.widget.compose.kit.e.c(n2.p(wVar.a(nVar2, gVar2), 48.0f, 24.0f), function0);
                z0 z0VarD2 = r.d(gVar, false);
                int iHashCode5 = Long.hashCode(i0Var4.T);
                k kVarM5 = i0Var4.m();
                q qVarD5 = androidx.compose.ui.j.d(i0Var4, qVarC);
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function4);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, z0VarD2, function5);
                androidx.compose.runtime.j.r(i0Var4, kVarM5, function2);
                androidx.activity.a.u(iHashCode5, i0Var4, function7, i0Var4, function1);
                androidx.compose.runtime.j.r(i0Var4, qVarD5, function3);
                in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.accounts.utils.b.b;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_12dp);
                    in.swiggy.android.accounts.utils.b.b = bVar;
                }
                i0 i0Var11 = i0Var4;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "Close Icon", null, null, false, i0Var11, 48, 28);
                i0 i0Var12 = i0Var11;
                i0Var12.s(r15);
                i0Var12.s(false);
                r12 = i0Var12;
            } else {
                Function1 function10 = function1;
                if (z) {
                    i0Var4.j0(289429604);
                    q qVarP = n2.p(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -4.0f, r15, wVar.a(nVar2, gVar2)), 48.0f, 24.0f);
                    z0 z0VarD3 = r.d(gVar, false);
                    int iHashCode6 = Long.hashCode(i0Var4.T);
                    k kVarM6 = i0Var4.m();
                    q qVarD6 = androidx.compose.ui.j.d(i0Var4, qVarP);
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function4);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, z0VarD3, function5);
                    androidx.compose.runtime.j.r(i0Var4, kVarM6, function2);
                    androidx.activity.a.u(iHashCode6, i0Var4, r30, i0Var4, function10);
                    androidx.compose.runtime.j.r(i0Var4, qVarD6, function3);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_chevron_up_16dp, i0Var4, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var4, j.menu_cross_sell_collapse), n2.o(nVar2, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 392, 120);
                    i0Var4.s(r15);
                    i0Var4.s(false);
                    r12 = i0Var4;
                } else {
                    if (z4) {
                        z3 = false;
                        nVar3 = nVar;
                        i0Var4.j0(270832270);
                    } else {
                        i0Var4.j0(290066096);
                        nVar3 = nVar;
                        z3 = false;
                        a(nVar3.f75125g, androidx.compose.foundation.layout.k.o(wVar.a(nVar2, androidx.compose.ui.b.f6883f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), i0Var4, 0);
                    }
                    i0Var4.s(z3);
                    i0Var5 = i0Var4;
                }
                i0Var5.s(r15);
                i0Var = i0Var5;
            }
            nVar3 = nVar;
            i0Var5 = r12;
            i0Var5.s(r15);
            i0Var = i0Var5;
        } else {
            i0Var6.c0();
            i0Var = i0Var6;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.l(nVar3, z, function0, i2, 12);
        }
    }

    public static final void f(in.swiggy.android.widget.menu.cross.sell.compose.kit.m mVar, Function1 function1, q qVar, m mVar2, int i2) {
        int i3;
        i0 i0Var;
        boolean z;
        i0 i0Var2 = (i0) mVar2;
        i0Var2.l0(370454818);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(mVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = mVar.f75117k;
            in.swiggy.android.widget.menu.cross.sell.compose.kit.a aVar = mVar.f75119m;
            if (z2) {
                i0Var2.j0(-1846237350);
                in.swiggy.android.dls.addbutton.v vVar = new in.swiggy.android.dls.addbutton.v(u.f43985c);
                int i4 = mVar.f75118l;
                ItemEmphasis itemEmphasis = ItemEmphasis.LOW;
                ThemeType themeType = ThemeType.DEFAULT;
                AddItemButtonV2Variant addItemButtonV2Variant = AddItemButtonV2Variant.DEFAULT;
                Integer num = aVar.b;
                String str = aVar.f75098a;
                int i5 = i3 & 112;
                int i6 = i3 & 14;
                boolean z3 = (i5 == 32) | (i6 == 4);
                Object objU = i0Var2.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (z3 || objU == w0Var) {
                    objU = new c(function1, mVar, 5);
                    i0Var2.t0(objU);
                }
                Function0 function0 = (Function0) objU;
                boolean z4 = (i5 == 32) | (i6 == 4);
                Object objU2 = i0Var2.U();
                if (z4 || objU2 == w0Var) {
                    objU2 = new c(function1, mVar, 6);
                    i0Var2.t0(objU2);
                }
                Function0 function2 = (Function0) objU2;
                boolean z5 = i5 == 32;
                Object objU3 = i0Var2.U();
                if (z5 || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.widget.entity.masthead.compose.e(28, function1);
                    i0Var2.t0(objU3);
                }
                in.swiggy.android.dls.addbutton.g gVar = new in.swiggy.android.dls.addbutton.g(vVar, function0, function2, (Function0) objU3, "", i4, null, itemEmphasis, null, addItemButtonV2Variant, themeType, str, null, null, num, null, null, 222016);
                int i7 = mVar.f75118l;
                q qVarC = n.b;
                if (i7 == 0) {
                    i0Var2.j0(-1844931909);
                    boolean z6 = (i5 == 32) | (i6 == 4);
                    Object objU4 = i0Var2.U();
                    if (z6 || objU4 == w0Var) {
                        objU4 = new c(function1, mVar, 7);
                        i0Var2.t0(objU4);
                    }
                    qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarC, (Function0) objU4);
                    z = false;
                    i0Var2.s(false);
                } else {
                    z = false;
                    i0Var2.j0(-1844765904);
                    i0Var2.s(false);
                }
                i0Var = i0Var2;
                in.swiggy.android.dls.compose.addbutton.n.d(gVar, i7, qVar.then(qVarC), null, null, i0Var, 8, 40);
                i0Var.s(z);
            } else {
                i0Var2.j0(-1844667479);
                in.swiggy.android.dls.compose.addbutton.p.d(androidx.compose.foundation.layout.k.k(qVar, 8.0f), ItemButtonSize.NORMAL, null, i0Var2, 48, 252);
                i0Var = i0Var2;
                i0Var.s(false);
            }
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(mVar, function1, qVar, i2, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    public static final void g(final String str, final float f2, final TextStyleV2 textStyleV2, final TextColor textColor, q qVar, final int i2, int i3, androidx.compose.ui.text.style.k kVar, m mVar, final int i4, final int i5) {
        androidx.compose.ui.text.style.k kVar2;
        boolean z;
        final q qVar2;
        final int i6;
        final androidx.compose.ui.text.style.k kVar3;
        y1 y1VarW;
        androidx.compose.ui.text.d dVar;
        int i7;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1777400273);
        int i8 = i4 | (i0Var.g(str) ? 4 : 2);
        int i9 = 1597440 | i8;
        int i10 = i5 & 128;
        if (i10 == 0) {
            if ((i4 & 12582912) == 0) {
                kVar2 = kVar;
                i9 |= i0Var.g(kVar2) ? 8388608 : 4194304;
            }
            if ((4793491 & i9) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i9 & 1, z)) {
                if (i10 != 0) {
                    kVar2 = null;
                }
                androidx.compose.ui.text.style.k kVar4 = kVar2;
                dVar = new androidx.compose.ui.text.d();
                i7 = dVar.i(new s0(0L, 0L, null, null, null, null, null, com.google.android.gms.dynamite.f.F0(8589934592L, f2), null, null, null, 0L, kVar4, null, 61311));
                try {
                    dVar.c(str);
                    dVar.f(i7);
                    androidx.compose.ui.text.h hVarJ = dVar.j();
                    n nVar = n.b;
                    x.d(nVar, hVarJ, textStyleV2, textColor, i2, null, 2, false, null, null, false, i0Var, 1600902, 1952);
                    qVar2 = nVar;
                    i6 = 2;
                    kVar3 = kVar4;
                } catch (Throwable th) {
                    dVar.f(i7);
                    throw th;
                }
            } else {
                i0Var.c0();
                qVar2 = qVar;
                i6 = i3;
                kVar3 = kVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.cross.sell.compose.e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        i.g(str, f2, textStyleV2, textColor, qVar2, i2, i6, kVar3, (m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i9 = 14180352 | i8;
        kVar2 = kVar;
        if ((4793491 & i9) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i9 & 1, z)) {
            if (i10 != 0) {
                kVar2 = null;
            }
            androidx.compose.ui.text.style.k kVar5 = kVar2;
            dVar = new androidx.compose.ui.text.d();
            i7 = dVar.i(new s0(0L, 0L, null, null, null, null, null, com.google.android.gms.dynamite.f.F0(8589934592L, f2), null, null, null, 0L, kVar5, null, 61311));
            dVar.c(str);
            dVar.f(i7);
            androidx.compose.ui.text.h hVarJ2 = dVar.j();
            n nVar2 = n.b;
            x.d(nVar2, hVarJ2, textStyleV2, textColor, i2, null, 2, false, null, null, false, i0Var, 1600902, 1952);
            qVar2 = nVar2;
            i6 = 2;
            kVar3 = kVar5;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            i6 = i3;
            kVar3 = kVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.cross.sell.compose.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    i.g(str, f2, textStyleV2, textColor, qVar2, i2, i6, kVar3, (m) obj, androidx.compose.runtime.j.t(i4 | 1), i5);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    public static final void h(String str, float f2, q qVar, float f3, m mVar, int i2, int i3) {
        float f4;
        boolean z;
        float f5;
        y1 y1VarW;
        float f6;
        androidx.compose.foundation.shape.f fVar;
        z2 z2Var;
        int iB;
        q qVarF;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1812060662);
        int i4 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 256 : 128);
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                f4 = f3;
                i4 |= i0Var.d(f4) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i5 != 0) {
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    f6 = f4;
                }
                coil.compose.j jVarR = r(str, f2, new androidx.compose.ui.unit.g(44.0f), null, i0Var, 8);
                f5 = f2;
                q qVarO = n2.o(qVar, f5);
                fVar = androidx.compose.foundation.shape.g.f4514a;
                q qVarA = androidx.compose.ui.draw.n.a(qVarO, fVar);
                i0Var.j0(468356887);
                z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                q qVarD = androidx.compose.foundation.p.d(qVarA, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
                iB = androidx.compose.ui.unit.g.b(f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                qVarF = n.b;
                if (iB > 0) {
                    i0Var.j0(-344030893);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    qVarF = androidx.compose.foundation.p.f(qVarF, f6, wVar2.r0(), fVar);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-343907172);
                    i0Var.s(false);
                }
                in.swiggy.android.dls.compose.imagecard.g.a(jVarR, qVarD.then(qVarF), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 224256, 0, 1988);
                i0Var = i0Var;
                f4 = f6;
            } else {
                f5 = f2;
                i0Var.c0();
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.address.v5.ui.map.f(str, f5, qVar, f4, i2, i3);
            }
        }
        i4 |= 3072;
        f4 = f3;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i5 != 0) {
                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                f6 = f4;
            }
            coil.compose.j jVarR2 = r(str, f2, new androidx.compose.ui.unit.g(44.0f), null, i0Var, 8);
            f5 = f2;
            q qVarO2 = n2.o(qVar, f5);
            fVar = androidx.compose.foundation.shape.g.f4514a;
            q qVarA2 = androidx.compose.ui.draw.n.a(qVarO2, fVar);
            i0Var.j0(468356887);
            z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            q qVarD2 = androidx.compose.foundation.p.d(qVarA2, wVar3.Q1(), androidx.compose.ui.graphics.i0.b);
            iB = androidx.compose.ui.unit.g.b(f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            qVarF = n.b;
            if (iB > 0) {
                i0Var.j0(-344030893);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                qVarF = androidx.compose.foundation.p.f(qVarF, f6, wVar4.r0(), fVar);
                i0Var.s(false);
            } else {
                i0Var.j0(-343907172);
                i0Var.s(false);
            }
            in.swiggy.android.dls.compose.imagecard.g.a(jVarR2, qVarD2.then(qVarF), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 224256, 0, 1988);
            i0Var = i0Var;
            f4 = f6;
        } else {
            f5 = f2;
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.map.f(str, f5, qVar, f4, i2, i3);
        }
    }

    public static final void i(int i2, m mVar, q qVar, String str, boolean z) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-296693504);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = androidx.compose.foundation.p.d(qVar, wVar.r0(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            in.swiggy.android.dls.compose.imagecard.g.a(r(str, 112.0f, null, in.swiggy.android.widget.compose.kit.r.a(dVar.S(128.0f), dVar.S(128.0f), 232, null, str, true, false, false, false), i0Var, 4), n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, ((i3 << 15) & 3670016) | 224304, 0, 1924);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamart.discovery.landing.compose.screen.n(i2, 2, qVar, str, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    public static final void j(in.swiggy.android.widget.menu.cross.sell.compose.kit.m mVar, q qVar, m mVar2, int i2) {
        int i3;
        ?? r3;
        i0 i0Var;
        n nVar;
        boolean z;
        i0 i0Var2;
        float f2;
        i0 i0Var3;
        boolean z2;
        i0 i0Var4 = (i0) mVar2;
        i0Var4.l0(-623770775);
        if ((i2 & 6) == 0) {
            i3 = (i0Var4.g(mVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var4.g(qVar) ? 32 : 16;
        }
        if (i0Var4.Z(i3 & 1, (i3 & 19) != 18)) {
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6890m, i0Var4, 6);
            int iHashCode = Long.hashCode(i0Var4.T);
            k kVarM = i0Var4.m();
            q qVarD = androidx.compose.ui.j.d(i0Var4, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD, function5);
            MenuCrossSellDietaryType menuCrossSellDietaryType = mVar.f75109c;
            p pVar = mVar.f75115i;
            String str = mVar.f75113g;
            MenuCrossSellDietaryType menuCrossSellDietaryType2 = MenuCrossSellDietaryType.NONE;
            n nVar2 = n.b;
            if (menuCrossSellDietaryType == menuCrossSellDietaryType2 && mVar.f75110d == null) {
                x0.D(i0Var4, 1190678552, nVar2, 16.0f, i0Var4);
                i0Var4.s(false);
            } else {
                i0Var4.j0(1190575136);
                k(mVar, i0Var4, i3 & 14);
                com.swiggy.gandalf.widgets.v2.h.D(nVar2, 4.0f, i0Var4, false);
            }
            i0 i0Var5 = i0Var4;
            g(mVar.b, -0.03f, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 2, 0, null, i0Var5, 200112, 208);
            String str2 = mVar.f75111e;
            if (str2 == null) {
                i0Var5.j0(1191168878);
                i0Var5.s(false);
                z = false;
                nVar = nVar2;
                i0Var2 = i0Var5;
            } else {
                x0.D(i0Var5, 1191168879, nVar2, 2.0f, i0Var5);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var5, 48);
                int iHashCode2 = Long.hashCode(i0Var5.T);
                k kVarM2 = i0Var5.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var5, nVar2);
                i0Var5.n0();
                if (i0Var5.S) {
                    i0Var5.l(function0);
                } else {
                    i0Var5.w0();
                }
                androidx.compose.runtime.j.r(i0Var5, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var5, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var5, function4, i0Var5, function1);
                androidx.compose.runtime.j.r(i0Var5, qVarD2, function5);
                nVar = nVar2;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_sild_offer, i0Var5, 0), null, n2.o(nVar2, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var5, 440, 120);
                i0 i0Var6 = i0Var5;
                n1.a(i0Var6, n2.s(nVar, 2.0f));
                g(str2, -0.04f, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, 0, null, i0Var6, 200112, 208);
                i0Var6.s(true);
                z = false;
                i0Var6.s(false);
                i0Var2 = i0Var6;
            }
            if (str != null) {
                i0Var2.j0(592646758);
                if (pVar == null) {
                    i0Var2.j0(1192180315);
                    i0Var2.s(z);
                    f2 = 4.0f;
                } else {
                    f2 = 4.0f;
                    x0.D(i0Var2, 1192180316, nVar, 4.0f, i0Var2);
                    d(pVar, i0Var2, z ? 1 : 0);
                    i0Var2.s(z);
                }
            } else {
                f2 = 4.0f;
                i0Var2.j0(1160963843);
            }
            i0Var2.s(z);
            n1.a(i0Var2, n2.g(nVar, 12.0f));
            l(mVar.f75112f, str, str == null ? pVar : null, i0Var2, z ? 1 : 0);
            s sVar = mVar.f75114h;
            if (sVar == null) {
                i0Var2.j0(1192584524);
                z2 = z;
                i0Var3 = i0Var2;
            } else {
                x0.D(i0Var2, 1192584525, nVar, f2, i0Var2);
                String str3 = sVar.f75154a;
                String str4 = sVar.b;
                i0 i0Var7 = i0Var2;
                com.google.android.play.core.splitinstall.l.d(str3, str4, str4, sVar.f75155c, null, false, sVar.f75156d, i0Var7, 0, 48);
                i0Var3 = i0Var7;
                z2 = false;
            }
            i0Var3.s(z2);
            i0Var3.s(true);
            r3 = z2;
            i0Var = i0Var3;
        } else {
            i0 i0Var8 = i0Var4;
            r3 = 0;
            i0Var8.c0();
            i0Var = i0Var8;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(mVar, qVar, i2, (int) r3);
        }
    }

    public static final void k(in.swiggy.android.widget.menu.cross.sell.compose.kit.m mVar, m mVar2, int i2) {
        int i3;
        Integer numValueOf;
        int i4;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(-277337767);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(mVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            n nVar = n.b;
            q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i5 = h.f75095a[mVar.f75109c.ordinal()];
            if (i5 == 1) {
                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.dls_ic_veg_16dp);
            } else if (i5 == 2) {
                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.dls_ic_non_veg_16dp);
            } else if (i5 == 3) {
                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.dls_ic_egg_16dp);
            } else {
                if (i5 != 4) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                numValueOf = null;
            }
            Integer num = numValueOf;
            if (num == null) {
                i0Var.j0(-1741114201);
            } else {
                i0Var.j0(-1741114200);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var, 0), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            }
            i0Var.s(false);
            MenuCrossSellDishBadge menuCrossSellDishBadge = mVar.f75110d;
            if (menuCrossSellDishBadge == null) {
                i0Var.j0(-1740884677);
            } else {
                i0Var.j0(-1740884676);
                if (num != null) {
                    x0.t(i0Var, -447707941, nVar, 4.0f, i0Var);
                } else {
                    i0Var.j0(-1026832981);
                }
                i0Var.s(false);
                int i6 = h.b[menuCrossSellDishBadge.ordinal()];
                if (i6 == 1) {
                    i4 = in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller;
                } else if (i6 == 2) {
                    i4 = in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1;
                } else {
                    if (i6 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    i4 = in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1;
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i4, i0Var, 0), null, n2.g(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(mVar, i2, 22);
        }
    }

    public static final void l(String str, String str2, p pVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-418743290);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.g(pVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            n nVar = n.b;
            q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            g(str, -0.03f, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, 0, null, i0Var, (i3 & 14) | 200112, 208);
            if (str2 == null) {
                i0Var.j0(1817262931);
            } else {
                x0.t(i0Var, 1817262932, nVar, 4.0f, i0Var);
                q(str2, i0Var, 0);
            }
            i0Var.s(false);
            if (pVar == null) {
                i0Var.j0(1817388295);
            } else {
                x0.t(i0Var, 1817388296, nVar, 6.0f, i0Var);
                q qVarG = n2.g(n2.s(nVar, 1.0f), 10.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                r.a(androidx.compose.foundation.p.d(qVarG, wVar.X1(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
                n1.a(i0Var, n2.s(nVar, 6.0f));
                d(pVar, i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(str, str2, pVar, i2, 24);
        }
    }

    public static final void m(String str, m mVar, int i2) {
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1457709832);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            q qVarO = n2.o(n.b, 32.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = androidx.compose.foundation.p.d(qVarO, wVar.r0(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (str == null) {
                i0Var.j0(-1173881885);
                i0Var.s(false);
                z = true;
            } else {
                i0Var.j0(-1173881884);
                z = true;
                in.swiggy.android.dls.compose.imagecard.g.a(r(str, 32.0f, new androidx.compose.ui.unit.g(64.0f), null, i0Var, 8), n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 224304, 0, 1988);
                i0Var.s(false);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 23);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    public static final void n(in.swiggy.android.widget.menu.cross.sell.compose.kit.r rVar, Function1 function1, m mVar, int i2) {
        int i3;
        Function1 function2;
        int i4;
        i0 i0Var;
        float f2;
        float f3;
        ?? r0;
        Function1 function3;
        q qVarC;
        int i5;
        u0 u0Var;
        y2 y2Var;
        boolean z;
        i0 i0Var2;
        boolean z2;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.r rVar2 = rVar;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-1535488285);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var3.g(rVar2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.i(function1) ? 32 : 16;
        }
        int i6 = i3;
        if (i0Var3.Z(i6 & 1, (i6 & 19) != 18)) {
            p0 p0Var = rVar2.f75149g;
            o oVar = rVar2.f75147e;
            in.swiggy.android.widget.menu.cross.sell.compose.kit.n nVar = rVar2.f75146d;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            w1 w1VarI = androidx.compose.animation.core.c.i(150, 0, f75097a, 2);
            if (((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue()) {
                f2 = 16.0f;
                f3 = 0.0f;
            } else {
                f2 = 16.0f;
                f3 = 16.0f;
            }
            float f4 = f2;
            y2 y2VarA = androidx.compose.animation.core.e.a(f3, w1VarI, "menu-cross-sell-margin", i0Var3, 432, 8);
            y2 y2VarA2 = androidx.compose.animation.core.e.a(((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue() ? oVar.f75132d + f4 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, w1VarI, "menu-cross-sell-list-height", i0Var3, 432, 8);
            i0 i0Var4 = i0Var3;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue() ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.animation.core.c.i(150, 0, null, 6), "menu-cross-sell-list-alpha", null, i0Var4, 3120, 20);
            Object objU = i0Var4.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (objU == obj) {
                Boolean bool = (Boolean) y2VarCollectAsStateWithLifecycle.getValue();
                bool.getClass();
                objU = androidx.compose.runtime.t.p(bool);
                i0Var4.t0(objU);
            }
            h1 h1Var = (h1) objU;
            Boolean bool2 = (Boolean) y2VarCollectAsStateWithLifecycle.getValue();
            bool2.getClass();
            boolean zG = i0Var4.g(y2VarCollectAsStateWithLifecycle);
            Object objU2 = i0Var4.U();
            if (zG || objU2 == obj) {
                objU2 = new MenuCrossSellRendererKt$MenuCrossSell$1$1(h1Var, y2VarCollectAsStateWithLifecycle, null);
                i0Var4.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var4, bool2, (Function2) objU2);
            boolean z3 = ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue() || ((Boolean) h1Var.getValue()).booleanValue();
            n nVar2 = n.b;
            q qVarE = n2.e(nVar2, 1.0f);
            i0Var4.j0(468356887);
            v1 v1Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(v1Var);
            i0Var4.s(false);
            long jQ1 = wVar.Q1();
            u0 u0Var2 = androidx.compose.ui.graphics.i0.b;
            q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarE, jQ1, u0Var2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            boolean z4 = z3;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var4.T);
            k kVarM = i0Var4.m();
            q qVarD = androidx.compose.ui.j.d(i0Var4, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD, function8);
            if (nVar.f75129k) {
                r0 = 0;
                i0Var4.j0(1645354425);
            } else {
                i0Var4.j0(1654386430);
                p(nVar.f75126h, nVar.f75127i, com.facebook.appevents.codeless.i.L(nVar2, 1.0f), i0Var4, 384);
                r0 = 0;
            }
            i0Var4.s(r0);
            q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var4, r0);
            int iHashCode2 = Long.hashCode(i0Var4.T);
            k kVarM2 = i0Var4.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarO2);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, a0VarA, function4);
            androidx.compose.runtime.j.r(i0Var4, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var4, function6, i0Var4, function7);
            androidx.compose.runtime.j.r(i0Var4, qVarD2, function8);
            q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.m(((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar2, 1.0f)), ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue() ? androidx.compose.foundation.shape.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : androidx.compose.foundation.shape.g.b(12.0f));
            i0Var4.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(v1Var);
            i0Var4.s(false);
            q qVarD3 = androidx.compose.foundation.p.d(qVarA, wVar2.r0(), u0Var2);
            if (((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue()) {
                function3 = function1;
                i0Var4.j0(1440925059);
                i0Var4.s(false);
                qVarC = nVar2;
            } else {
                i0Var4.j0(1440786427);
                boolean z5 = (i6 & 112) == 32;
                Object objU3 = i0Var4.U();
                if (z5 || objU3 == obj) {
                    function3 = function1;
                    objU3 = new in.swiggy.android.widget.entity.masthead.compose.e(27, function3);
                    i0Var4.t0(objU3);
                } else {
                    function3 = function1;
                }
                qVarC = in.swiggy.android.widget.compose.kit.e.c(nVar2, (Function0) objU3);
                i0Var4.s(false);
            }
            q qVarThen = qVarD3.then(qVarC);
            ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).getClass();
            q qVarO3 = androidx.compose.foundation.layout.k.o(qVarThen, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7);
            a0 a0VarA2 = z.a(dVar, eVar, i0Var4, 0);
            int iHashCode3 = Long.hashCode(i0Var4.T);
            k kVarM3 = i0Var4.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarO3);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, a0VarA2, function4);
            androidx.compose.runtime.j.r(i0Var4, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var4, function6, i0Var4, function7);
            androidx.compose.runtime.j.r(i0Var4, qVarD4, function8);
            boolean zBooleanValue = ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue();
            int i7 = i6 & 112;
            boolean z6 = i7 == 32;
            Object objU4 = i0Var4.U();
            if (z6 || objU4 == obj) {
                objU4 = new in.swiggy.android.widget.entity.masthead.compose.e(29, function3);
                i0Var4.t0(objU4);
            }
            e(nVar, zBooleanValue, (Function0) objU4, i0Var4, 0);
            q qVarB = androidx.compose.ui.draw.n.b(com.facebook.appevents.codeless.i.L(n2.g(n2.e(nVar2, 1.0f), ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a), ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue() ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : -1.0f));
            z0 z0VarD2 = r.d(gVar, false);
            int iHashCode4 = Long.hashCode(i0Var4.T);
            k kVarM4 = i0Var4.m();
            q qVarD5 = androidx.compose.ui.j.d(i0Var4, qVarB);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, z0VarD2, function4);
            androidx.compose.runtime.j.r(i0Var4, kVarM4, function5);
            androidx.activity.a.u(iHashCode4, i0Var4, function6, i0Var4, function7);
            androidx.compose.runtime.j.r(i0Var4, qVarD5, function8);
            if (z4) {
                i0Var4.j0(-1852092880);
                rVar2 = rVar;
                boolean zG2 = i0Var4.g(rVar2.f75145c);
                Object objU5 = i0Var4.U();
                if (zG2 || objU5 == obj) {
                    objU5 = new l2(0);
                    i0Var4.t0(objU5);
                }
                l2 l2Var = (l2) objU5;
                List list = rVar2.f75148f;
                o oVar2 = rVar2.f75147e;
                y2Var = y2VarCollectAsStateWithLifecycle;
                boolean zG3 = (i7 == 32) | i0Var4.g(y2Var);
                Object objU6 = i0Var4.U();
                if (zG3 || objU6 == obj) {
                    function2 = function1;
                    objU6 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(16, function2, y2Var);
                    i0Var4.t0(objU6);
                } else {
                    function2 = function1;
                }
                Function1 function9 = (Function1) objU6;
                q qVarA2 = w.f3660a.a(n2.g(n2.e(nVar2, 1.0f), oVar.f75132d), androidx.compose.ui.b.f6885h);
                boolean zG4 = i0Var4.g(y2VarB);
                Object objU7 = i0Var4.U();
                if (zG4 || objU7 == obj) {
                    objU7 = new defpackage.r(y2VarB, 28);
                    i0Var4.t0(objU7);
                }
                u0Var = u0Var2;
                i5 = 468356887;
                c(list, oVar2, l2Var, function9, androidx.compose.ui.graphics.i0.h(qVarA2, (Function1) objU7), i0Var4, 0);
                i0Var2 = i0Var4;
                z = false;
            } else {
                i5 = 468356887;
                rVar2 = rVar;
                function2 = function1;
                u0Var = u0Var2;
                y2Var = y2VarCollectAsStateWithLifecycle;
                z = false;
                i0Var4.j0(-1863046265);
                i0Var2 = i0Var4;
            }
            i0Var2.s(z);
            i0Var2.s(true);
            i0Var2.s(true);
            if (((Boolean) y2Var.getValue()).booleanValue() || !nVar.f75128j) {
                z2 = false;
                i0Var2.j0(1430806659);
            } else {
                x0.D(i0Var2, 1442777960, nVar2, 18.0f, i0Var2);
                q qVarG = n2.g(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar2, 1.0f)), 1.0f);
                i0Var2.j0(i5);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(v1Var);
                z2 = false;
                i0Var2.s(false);
                n1.a(i0Var2, androidx.compose.foundation.p.d(qVarG, wVar3.w1(), u0Var));
            }
            i0Var2.s(z2);
            i4 = 1;
            i0Var2.s(true);
            i0Var2.s(true);
            i0Var = i0Var2;
        } else {
            function2 = function1;
            i0 i0Var5 = i0Var3;
            i4 = 1;
            i0Var5.c0();
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(rVar2, function2, i2, i4);
        }
    }

    public static final void o(in.swiggy.android.widget.menu.cross.sell.compose.kit.m mVar, float f2, Function1 function1, m mVar2, int i2) {
        int i3;
        n nVar;
        String str = mVar.f75116j;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(1998206930);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(mVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            float f3 = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp * 0.75f;
            if (com.facebook.appevents.c.E((Context) i0Var.k(AndroidCompositionLocals_androidKt.b))) {
                f3 /= 2.0f;
            }
            n nVar2 = n.b;
            q qVarI = com.swiggy.gandalf.widgets.v2.h.i(12.0f, n2.g(n2.s(nVar2, f3), f2), i0Var, 468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            q qVarD = androidx.compose.foundation.p.d(qVarI, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            q qVarF = androidx.compose.foundation.p.f(qVarD, 0.5f, wVar2.X1(), androidx.compose.foundation.shape.g.b(12.0f));
            int i4 = i3 & 14;
            boolean z = ((i3 & 896) == 256) | (i4 == 4);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new c(function1, mVar, 4);
                i0Var.t0(objU);
            }
            q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarF, (Function0) objU);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarC);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            w wVar3 = w.f3660a;
            if (str == null) {
                i0Var.j0(1182379833);
                i0Var.s(false);
                nVar = nVar2;
            } else {
                i0Var.j0(1182379834);
                nVar = nVar2;
                i(0, i0Var, n2.c(n2.s(wVar3.a(nVar, androidx.compose.ui.b.f6883f), 112.0f), 1.0f), str, mVar.n);
                i0Var.s(false);
            }
            j(mVar, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.o(n2.c(nVar, 1.0f), 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str == null ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 112.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), i0Var, i4);
            f(mVar, function1, wVar3.a(nVar, androidx.compose.ui.b.f6886i), i0Var, ((i3 >> 3) & 112) | i4);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.l(mVar, f2, function1, i2, 5);
        }
    }

    public static final void p(final MenuCrossSellPointerSide menuCrossSellPointerSide, final Float f2, final q qVar, m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(550128856);
        int i3 = i2 | (i0Var.e(menuCrossSellPointerSide.ordinal()) ? 4 : 2) | (i0Var.g(f2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jR0 = wVar.r0();
            if (f2 != null) {
                i0Var.j0(-706210080);
                androidx.compose.foundation.layout.z2.a(n2.e(qVar, 1.0f), gVar, false, androidx.compose.runtime.internal.g.d(-1063902903, new defpackage.t(f2, jR0), i0Var), i0Var, 3120, 4);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2(menuCrossSellPointerSide, f2, qVar, i2, i4) { // from class: in.swiggy.android.widget.menu.cross.sell.compose.g

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f75092a;
                    public final /* synthetic */ MenuCrossSellPointerSide b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ Float f75093c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ q f75094d;

                    {
                        this.f75092a = i4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = this.f75092a;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).getClass();
                        switch (i5) {
                            case 0:
                                i.p(this.b, this.f75093c, this.f75094d, mVar2, androidx.compose.runtime.j.t(385));
                                break;
                            default:
                                i.p(this.b, this.f75093c, this.f75094d, mVar2, androidx.compose.runtime.j.t(385));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(-718827638);
                i0Var.s(false);
                MenuCrossSellPointerSide menuCrossSellPointerSide2 = MenuCrossSellPointerSide.LEFT;
                q qVarG = n1.g(qVar, menuCrossSellPointerSide == menuCrossSellPointerSide2 ? 42.0f : -42.0f, 1.0f);
                n nVar = n.b;
                q qVarThen = qVarG.then(menuCrossSellPointerSide == menuCrossSellPointerSide2 ? nVar : n2.e(nVar, 1.0f));
                if (menuCrossSellPointerSide != menuCrossSellPointerSide2) {
                    gVar = androidx.compose.ui.b.f6880c;
                }
                z0 z0VarD = r.d(gVar, false);
                int iHashCode = Long.hashCode(i0Var.T);
                k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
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
                q qVarO = n2.o(nVar, 12.0f);
                boolean zF = i0Var.f(jR0);
                Object objU = i0Var.U();
                if (zF || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.grid.open.item.v4.compose.o(jR0, 3);
                    i0Var.t0(objU);
                }
                n1.a(i0Var, androidx.compose.ui.draw.h.a(qVarO, (Function1) objU));
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2(menuCrossSellPointerSide, f2, qVar, i2, i5) { // from class: in.swiggy.android.widget.menu.cross.sell.compose.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f75092a;
                public final /* synthetic */ MenuCrossSellPointerSide b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Float f75093c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ q f75094d;

                {
                    this.f75092a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f75092a;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            i.p(this.b, this.f75093c, this.f75094d, mVar2, androidx.compose.runtime.j.t(385));
                            break;
                        default:
                            i.p(this.b, this.f75093c, this.f75094d, mVar2, androidx.compose.runtime.j.t(385));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void q(String str, m mVar, int i2) {
        String str2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1551622176);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            str2 = str;
            g(str2, -0.03f, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, 0, androidx.compose.ui.text.style.k.f8661d, i0Var, (i3 & 14) | 12783024, 80);
        } else {
            str2 = str;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str2, i2, 24);
        }
    }

    public static final coil.compose.j r(String str, float f2, androidx.compose.ui.unit.g gVar, String str2, m mVar, int i2) {
        String strA;
        if ((i2 & 4) != 0) {
            gVar = null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        i0 i0Var = (i0) mVar;
        coil.request.i iVar = new coil.request.i((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
        if (str2 == null) {
            i0Var.j0(1027990118);
            float f3 = gVar != null ? gVar.f8729a : f2;
            if (gVar != null) {
                f2 = gVar.f8729a;
            }
            i0Var.j0(2050621391);
            if (kotlin.text.x.x(str, "http://", false) || kotlin.text.x.x(str, "https://", false)) {
                i0Var.s(false);
                strA = str;
            } else {
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                strA = in.swiggy.android.widget.compose.kit.r.a(dVar.S(f3), dVar.S(f2), 232, null, str, true, false, false, false);
                i0Var.s(false);
            }
            i0Var.s(false);
            str2 = strA;
        } else {
            i0Var.j0(1027989653);
            i0Var.s(false);
        }
        iVar.f13340c = str2;
        i0Var.j0(1866375751);
        z2 z2Var = in.swiggy.android.dls.compose.theme.c0.f44682a;
        b0 b0Var = (b0) i0Var.k(z2Var);
        i0Var.s(false);
        iVar.g(b0Var.f44669a);
        i0Var.j0(1866375751);
        b0 b0Var2 = (b0) i0Var.k(z2Var);
        i0Var.s(false);
        iVar.u = Integer.valueOf(b0Var2.f44669a);
        return coil.compose.b.h(iVar.b(), i0Var, 0);
    }
}
