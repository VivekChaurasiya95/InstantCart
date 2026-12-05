package in.swiggy.android.accounts.components.ui.screen;

import androidx.compose.runtime.i0;
import in.swiggy.android.accounts.components.data.header.w;
import in.swiggy.android.accounts.components.data.header.x;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f29570a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f29571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f29572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThemeType f29573e;

    public t(ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ThemeType themeType) {
        this.f29570a = arrayList;
        this.b = z;
        this.f29571c = i2;
        this.f29572d = arrayList2;
        this.f29573e = themeType;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i2 = (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
        } else {
            i2 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
        }
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            in.swiggy.android.accounts.dataModel.d dVar2 = (in.swiggy.android.accounts.dataModel.d) this.f29570a.get(iIntValue);
            i0Var.j0(2107062486);
            if (dVar2 instanceof w) {
                i0Var.j0(-486220248);
                in.swiggy.android.accounts.components.ui.header.t.n((w) dVar2, null, i0Var, 0);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.q) {
                i0Var.j0(-486217599);
                in.swiggy.android.accounts.components.ui.header.g.k((in.swiggy.android.accounts.components.data.header.q) dVar2, null, i0Var, 0);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.f) {
                i0Var.j0(-486214903);
                in.swiggy.android.accounts.components.ui.header.g.d((in.swiggy.android.accounts.components.data.header.f) dVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 0, 6);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.n) {
                i0Var.j0(-486212124);
                in.swiggy.android.accounts.components.ui.header.t.h((in.swiggy.android.accounts.components.data.header.n) dVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 0, 6);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.j) {
                i0Var.j0(-486209468);
                in.swiggy.android.accounts.components.ui.header.g.f((in.swiggy.android.accounts.components.data.header.j) dVar2, null, i0Var, 0);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.m) {
                i0Var.j0(-486206878);
                in.swiggy.android.accounts.components.ui.header.g.g((in.swiggy.android.accounts.components.data.header.m) dVar2, null, i0Var, 0);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.l) {
                i0Var.j0(-486204281);
                in.swiggy.android.accounts.components.ui.header.t.g((in.swiggy.android.accounts.components.data.header.l) dVar2, null, i0Var, 0);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.b) {
                i0Var.j0(-486201319);
                in.swiggy.android.accounts.components.ui.header.t.b((in.swiggy.android.accounts.components.data.header.b) dVar2, this.b, null, i0Var, 0, 4);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.d) {
                i0Var.j0(-486195100);
                in.swiggy.android.accounts.components.ui.header.g.c((in.swiggy.android.accounts.components.data.header.d) dVar2, i0Var, 0);
                i0Var.s(false);
            } else if (dVar2 instanceof x) {
                i0Var.j0(-486192502);
                x xVar = (x) dVar2;
                if (xVar.f29409a.isEmpty()) {
                    i0Var.j0(2092455192);
                } else {
                    i0Var.j0(-486191200);
                    in.swiggy.android.accounts.components.ui.header.g.n(xVar, i0Var, 0);
                }
                i0Var.s(false);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.v) {
                i0Var.j0(-486186453);
                in.swiggy.android.accounts.components.ui.header.g.m((in.swiggy.android.accounts.components.data.header.v) dVar2, null, i0Var, 0);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.a) {
                i0Var.j0(-486183579);
                in.swiggy.android.accounts.components.ui.header.g.a((in.swiggy.android.accounts.components.data.header.a) dVar2, null, i0Var, 0);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.e) {
                i0Var.j0(-486180859);
                in.swiggy.android.accounts.components.ui.header.t.d((in.swiggy.android.accounts.components.data.header.e) dVar2, null, i0Var, 0);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.s) {
                i0Var.j0(-486177896);
                in.swiggy.android.accounts.components.ui.header.g.l(0, i0Var, ((in.swiggy.android.accounts.components.data.header.s) dVar2).f29387a);
                i0Var.s(false);
            } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.header.t) {
                i0Var.j0(-486174516);
                in.swiggy.android.accounts.components.ui.header.t.m((in.swiggy.android.accounts.components.data.header.t) dVar2, null, i0Var, 0);
                i0Var.s(false);
            } else {
                boolean z = dVar2 instanceof in.swiggy.android.accounts.components.data.activeOrder.b;
                int i3 = -1;
                ArrayList arrayList = this.f29572d;
                int i4 = this.f29571c;
                if (z) {
                    i0Var.j0(-486171285);
                    in.swiggy.android.accounts.components.data.activeOrder.b bVar = (in.swiggy.android.accounts.components.data.activeOrder.b) dVar2;
                    Iterator it = arrayList.iterator();
                    int i5 = 0;
                    while (it.hasNext()) {
                        if (((in.swiggy.android.accounts.dataModel.d) it.next()) instanceof in.swiggy.android.accounts.components.data.activeOrder.b) {
                            i3 = i5;
                            break;
                        }
                        i5++;
                    }
                    in.swiggy.android.widget.list.label.di.a.a(bVar, i4 == i3, i0Var, 0);
                    i0Var.s(false);
                } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.activeOrder.a) {
                    i0Var.j0(-486163518);
                    in.swiggy.android.widget.multisizemxn.item.n.a((in.swiggy.android.accounts.components.data.activeOrder.a) dVar2, i0Var, 0);
                    i0Var.s(false);
                } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.pastOrder.b) {
                    i0Var.j0(-486160631);
                    in.swiggy.android.accounts.components.data.pastOrder.b bVar2 = (in.swiggy.android.accounts.components.data.pastOrder.b) dVar2;
                    Iterator it2 = arrayList.iterator();
                    int i6 = 0;
                    while (it2.hasNext()) {
                        if (((in.swiggy.android.accounts.dataModel.d) it2.next()) instanceof in.swiggy.android.accounts.components.data.activeOrder.b) {
                            i3 = i6;
                            break;
                        }
                        i6++;
                    }
                    k.a.m(bVar2, i4 == i3, i0Var, 0);
                    i0Var.s(false);
                } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.pastOrdersServiceLines.b) {
                    i0Var.j0(-486152373);
                    in.swiggy.android.accounts.components.data.pastOrdersServiceLines.b bVar3 = (in.swiggy.android.accounts.components.data.pastOrdersServiceLines.b) dVar2;
                    Iterator it3 = arrayList.iterator();
                    int i7 = 0;
                    while (it3.hasNext()) {
                        if (((in.swiggy.android.accounts.dataModel.d) it3.next()) instanceof in.swiggy.android.accounts.components.data.activeOrder.b) {
                            i3 = i7;
                            break;
                        }
                        i7++;
                    }
                    in.swiggy.android.accounts.components.ui.pastOrdersServiceLines.a.a(bVar3, null, i4 == i3, i0Var, 0);
                    i0Var.s(false);
                } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.pastOrder.a) {
                    i0Var.j0(-486143680);
                    in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.c((in.swiggy.android.accounts.components.data.pastOrder.a) dVar2, i0Var, 0);
                    i0Var.s(false);
                } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.footer.a) {
                    i0Var.j0(-486141120);
                    in.swiggy.android.widget.rxcards.viewmodels.rig.o.d(null, i0Var, 0);
                    i0Var.s(false);
                } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.footer.d) {
                    i0Var.j0(-486138414);
                    in.swiggy.android.widget.rxcards.viewmodels.rig.h.e((in.swiggy.android.accounts.components.data.footer.d) dVar2, null, this.f29573e, i0Var, 0);
                    i0Var.s(false);
                } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.footer.b) {
                    i0Var.j0(-486131455);
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.h.a((in.swiggy.android.accounts.components.data.footer.b) dVar2, i0Var, 0);
                    i0Var.s(false);
                } else if (dVar2 instanceof in.swiggy.android.accounts.components.data.footer.g) {
                    i0Var.j0(-486129188);
                    in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.e((in.swiggy.android.accounts.components.data.footer.g) dVar2, null, null, i0Var, 0);
                    i0Var.s(false);
                } else {
                    if (dVar2 instanceof in.swiggy.android.accounts.components.data.footer.f) {
                        i0Var.j0(-486126845);
                        in.swiggy.android.widget.rxcards.viewmodels.rig.o.c((in.swiggy.android.accounts.components.data.footer.f) dVar2, null, null, i0Var, 0);
                    } else {
                        i0Var.j0(2092455192);
                    }
                    i0Var.s(false);
                }
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
