package in.swiggy.android.menupage.usecase;

import in.swiggy.android.apputils.c0;
import in.swiggy.android.menu.category.h;
import in.swiggy.android.menu.category.j;
import in.swiggy.android.menu.category.m;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f56700a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.mvvm.base.a f56701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f56702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f56703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f56704f;

    public c(c0 c0Var) {
        this.f56700a = c0Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    public final void a(in.swiggy.android.mvvm.base.a aVar, boolean z) {
        String scrollIdentifier;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVarA;
        String str;
        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items;
        String str2;
        aVar.getClass();
        if (this.f56701c != null) {
            return;
        }
        boolean z2 = aVar instanceof h;
        if (z2) {
            scrollIdentifier = ((h) aVar).f55689d.d();
        } else if (aVar instanceof m) {
            in.swiggy.android.tejas.feature.menu.nestedCategory.model.c cVarE = ((m) aVar).f55713e.b().e();
            scrollIdentifier = (cVarE == null || (bVarA = cVarE.a()) == null) ? null : bVarA.c();
        } else if (aVar instanceof j) {
            scrollIdentifier = ((j) aVar).f55700d.e().getScrollIdentifier();
        } else if (aVar instanceof in.swiggy.android.dish.toppicks.a) {
            scrollIdentifier = ((in.swiggy.android.dish.toppicks.a) aVar).f43841h;
        } else if (aVar instanceof u) {
            GridEntity gridEntity = ((u) aVar).f59351a;
            if (gridEntity.getData().getWidgetItem() instanceof GridDishFirstSection) {
                GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                widgetItem.getClass();
                scrollIdentifier = ((GridDishFirstSection) widgetItem).getScrollIdentifier();
            } else {
                scrollIdentifier = "";
            }
        } else {
            scrollIdentifier = "";
        }
        if (Intrinsics.e(scrollIdentifier, this.f56702d) || (str2 = this.f56702d) == null || str2.length() == 0) {
            String str3 = this.b;
            if ((str3 == null || str3.length() == 0) && (str = this.f56702d) != null && str.length() != 0) {
                this.f56701c = aVar;
            }
            if (z2) {
                items = ((h) aVar).f55691f;
            } else if (aVar instanceof m) {
                items = ((m) aVar).f55714f;
            } else if (aVar instanceof j) {
                items = ((j) aVar).f55701e;
            } else if (aVar instanceof in.swiggy.android.dish.toppicks.a) {
                items = ((in.swiggy.android.dish.toppicks.a) aVar).f43838e;
            } else if (aVar instanceof u) {
                GridEntity gridEntity2 = ((u) aVar).f59351a;
                if (gridEntity2.getData().getWidgetItem() instanceof GridDishFirstSection) {
                    GridWidgetItem widgetItem2 = gridEntity2.getData().getWidgetItem();
                    widgetItem2.getClass();
                    items = ((GridDishFirstSection) widgetItem2).getItems();
                } else {
                    items = EmptyList.f87280a;
                }
            } else {
                items = EmptyList.f87280a;
            }
            for (Object obj : items) {
                if (obj instanceof u) {
                    u uVar = (u) obj;
                    GridWidgetItem widgetItem3 = uVar.G.getWidgetItem();
                    if (widgetItem3 instanceof GridDishFirstSection) {
                        Iterator<T> it = ((GridDishFirstSection) widgetItem3).getItems().iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.e(((in.swiggy.android.tejas.commons.feature.dishfirst.a) it.next()).getMenuItem().getMenuItem().mId, this.b) && this.f56701c == null) {
                                this.f56701c = uVar;
                                this.f56703e = z;
                            }
                        }
                    }
                } else if ((obj instanceof in.swiggy.android.dish.reorder.d) && (aVar instanceof in.swiggy.android.dish.toppicks.a)) {
                    in.swiggy.android.dish.reorder.d dVar = (in.swiggy.android.dish.reorder.d) obj;
                    in.swiggy.android.dish.toppicks.a aVar2 = (in.swiggy.android.dish.toppicks.a) aVar;
                    String str4 = this.f56702d;
                    if (str4 != null && str4.length() != 0 && Intrinsics.e(dVar.f43692j.mId, this.b) && this.f56701c == null) {
                        this.f56701c = aVar2;
                        this.f56703e = z;
                    }
                } else if (obj instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                    in.swiggy.android.dish.dishviewmodels.c0 c0Var = (in.swiggy.android.dish.dishviewmodels.c0) obj;
                    if (Intrinsics.e(c0Var.f43692j.mId, this.b) && this.f56701c == null) {
                        this.f56701c = c0Var;
                        this.f56703e = z;
                    }
                } else if ((obj instanceof in.swiggy.android.tejas.commons.feature.dishfirst.a) && (aVar instanceof u)) {
                    u uVar2 = (u) aVar;
                    if (Intrinsics.e(((in.swiggy.android.tejas.commons.feature.dishfirst.a) obj).getMenuItem().getMenuItem().mId, this.b) && this.f56701c == null) {
                        this.f56701c = uVar2;
                        this.f56703e = z;
                    }
                }
            }
        }
    }
}
