package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import androidx.compose.foundation.g2;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSectionItem;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DineoutRestaurantSection f46977a;
    public final GridLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f46979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f46980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f46981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.jvm.functions.c f46982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dodineoutwidgets.factories.c f46983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dodineoutwidgets.factories.j f46984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.address.formV2.ui.buildingPhoto.e f46985j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f46986k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.swiggy.mxn_kit.common.d f46987l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f46988m;
    public final androidx.compose.foundation.lazy.staggeredgrid.j n;

    public q(DineoutRestaurantSection dineoutRestaurantSection, GridLayout gridLayout, int i2, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.e eVar, kotlin.jvm.functions.c cVar2, in.swiggy.android.dodineoutwidgets.factories.c cVar3, in.swiggy.android.dodineoutwidgets.factories.j jVar, in.swiggy.address.formV2.ui.buildingPhoto.e eVar2, d0 d0Var) {
        dineoutRestaurantSection.getClass();
        gridLayout.getClass();
        businessLine.getClass();
        cVar.getClass();
        this.f46977a = dineoutRestaurantSection;
        this.b = gridLayout;
        this.f46978c = i2;
        this.f46979d = businessLine;
        this.f46980e = cVar;
        this.f46981f = eVar;
        this.f46982g = cVar2;
        this.f46983h = cVar3;
        this.f46984i = jVar;
        this.f46985j = eVar2;
        this.f46986k = d0Var;
        this.f46987l = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, dineoutRestaurantSection.getItemStyle().getWidth(), dineoutRestaurantSection.getItemStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        this.f46988m = new ArrayList();
        this.n = new androidx.compose.foundation.lazy.staggeredgrid.j(12);
    }

    public final void a() {
        int i2;
        int i3;
        q qVar = this;
        in.swiggy.android.mvvm.e eVar = qVar.f46981f;
        in.swiggy.swiggy.mxn_kit.common.d dVar = qVar.f46987l;
        eVar.g(dVar);
        int iE = dVar.e();
        int iD = dVar.d();
        ArrayList arrayList = new ArrayList();
        DineoutRestaurantSection dineoutRestaurantSection = qVar.f46977a;
        Integer num = (Integer) kotlin.sequences.s.h(kotlin.sequences.s.m(kotlin.sequences.s.f(CollectionsKt.L(dineoutRestaurantSection.getItems()), p.f46976a), new in.swiggy.android.dodigitalmenu.navigator.b(qVar, 7)));
        int iIntValue = num != null ? num.intValue() : iD;
        Iterator<T> it = dineoutRestaurantSection.getItems().iterator();
        int i4 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            androidx.compose.foundation.lazy.staggeredgrid.j jVar = qVar.n;
            if (!zHasNext) {
                jVar.getClass();
                if (arrayList.size() <= 1) {
                    arrayList = null;
                }
                jVar.f4174c = arrayList;
                return;
            }
            Object next = it.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                a0.p();
                throw null;
            }
            DineoutRestaurantSectionItem dineoutRestaurantSectionItem = (DineoutRestaurantSectionItem) next;
            boolean z = dineoutRestaurantSectionItem instanceof DineoutRestaurantSectionItem.Restaurant;
            ArrayList arrayList2 = qVar.f46988m;
            if (z) {
                DineoutRestaurantSectionItem.Restaurant restaurant = (DineoutRestaurantSectionItem.Restaurant) dineoutRestaurantSectionItem;
                DineoutRestaurantSmallTileData data = restaurant.getEntity().getData();
                int i6 = qVar.f46978c + i4;
                if (StringsKt.T(restaurant.getLuxeEntity().getData().getId())) {
                    t tVar = (t) qVar.f46984i.invoke(restaurant.getEntity(), Integer.valueOf(i6), Integer.valueOf(iE), Integer.valueOf(iD));
                    in.swiggy.android.mvvm.base.a uVar = tVar;
                    if (data.getPrimaryButton() != null) {
                        uVar = new u(data, tVar, qVar.f46980e, new DineoutRestaurantSectionViewModel$init$1$viewModel$1(1, qVar, q.class, "onPrimaryButtonClick", "onPrimaryButtonClick(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileData;)V", 0));
                    }
                    uVar.init();
                    arrayList2.add(uVar);
                } else {
                    o oVar = (o) qVar.f46985j.invoke(restaurant.getLuxeEntity(), Integer.valueOf(i6), Integer.valueOf(iE), Integer.valueOf(iD));
                    oVar.f46970h = jVar;
                    arrayList.add(oVar);
                    oVar.init();
                    arrayList2.add(oVar);
                }
            } else {
                if (dineoutRestaurantSectionItem instanceof DineoutRestaurantSectionItem.ExploreMoreCard) {
                    arrayList2.add(new k(((DineoutRestaurantSectionItem.ExploreMoreCard) dineoutRestaurantSectionItem).getData(), qVar.f46979d, qVar.f46980e, iIntValue, new DineoutRestaurantSectionViewModel$init$1$3(1, qVar, q.class, "onExploreMoreClick", "onExploreMoreClick(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantExploreMoreCardData;)V", 0), qVar.f46986k));
                } else {
                    if (!(dineoutRestaurantSectionItem instanceof DineoutRestaurantSectionItem.ContentBanner)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    DineoutRestaurantSectionItem.ContentBanner contentBanner = (DineoutRestaurantSectionItem.ContentBanner) dineoutRestaurantSectionItem;
                    i2 = iD;
                    i3 = iE;
                    arrayList2.add(new in.swiggy.android.dodineoutwidgets.viewmodels.c(contentBanner.getEntity().getData(), i2, i3, qVar.f46979d, qVar.f46980e, new g2(qVar, contentBanner, i4, 6), new com.moengage.pushbase.internal.r(qVar, contentBanner, i4, 9)));
                }
                qVar = this;
                iD = i2;
                iE = i3;
                i4 = i5;
            }
            i3 = iE;
            i2 = iD;
            qVar = this;
            iD = i2;
            iE = i3;
            i4 = i5;
        }
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f46987l.e();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f46987l.d();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f46988m;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.b.getRows() * this.f46987l.d();
    }
}
