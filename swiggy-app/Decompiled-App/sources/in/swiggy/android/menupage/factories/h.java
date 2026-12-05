package in.swiggy.android.menupage.factories;

import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dish.dishviewmodels.p0;
import in.swiggy.android.menu.category.j;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.menupage.widgetviewmodel.k;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.commons.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements in.swiggy.android.viewmodelfactoryutils.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f56271a;
    public final in.swiggy.android.menupage.factories.providers.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f56272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f56273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.viewmodelfactories.c f56274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.feature.listing.factories.c f56275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f56276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.b f56277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.b f56278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.b f56279j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.b f56280k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.b f56281l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f56282m;

    public h(in.swiggy.android.listingkit.interfaces.e eVar, in.swiggy.android.menupage.factories.providers.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, h1 h1Var, in.swiggy.android.viewmodelfactories.c cVar2, in.swiggy.android.feature.listing.factories.c cVar3, IFeatureFlags iFeatureFlags, dagger.b bVar, dagger.b bVar2, dagger.b bVar3, dagger.b bVar4, dagger.b bVar5) {
        eVar.getClass();
        aVar.getClass();
        cVar.getClass();
        h1Var.getClass();
        cVar3.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        this.f56271a = eVar;
        this.b = aVar;
        this.f56272c = cVar;
        this.f56273d = h1Var;
        this.f56274e = cVar2;
        this.f56275f = cVar3;
        this.f56276g = iFeatureFlags;
        this.f56277h = bVar;
        this.f56278i = bVar2;
        this.f56279j = bVar3;
        this.f56280k = bVar4;
        this.f56281l = bVar5;
        this.f56282m = LazyKt.lazy(new in.swiggy.android.instamart_widgets.pdp.infocard.d(this, 17));
    }

    public static boolean e(int i2, List list) {
        if (i2 <= 0) {
            return false;
        }
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i2 - 1, list);
        return ((aVar instanceof u) || (aVar instanceof in.swiggy.android.menupage.widgetviewmodel.c) || (aVar instanceof in.swiggy.android.menu.category.h) || (aVar instanceof j) || (aVar instanceof in.swiggy.android.dish.toppicks.a) || (aVar instanceof k)) ? false : true;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(in.swiggy.android.tejas.feature.menu.itemcategory.models.d.class), q.a(in.swiggy.android.tejas.feature.menu.virtualcombos.model.a.class)});
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cb  */
    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        boolean z;
        dagger.b bVar;
        in.swiggy.android.tejas.feature.menu.itemcategory.models.a aVarE;
        in.swiggy.android.menu.category.d dVar;
        Object objPrevious;
        i iVar;
        ArrayList arrayList;
        AnalyticsData analyticsData;
        ArrayList arrayList2;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        AnalyticsData analyticsData2 = (AnalyticsData) this.f56271a.a(i2, listingCardEntity);
        Object obj = null;
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d)) {
            h hVar = this;
            if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a)) {
                return null;
            }
            ArrayList arrayList3 = new ArrayList();
            in.swiggy.android.tejas.feature.menu.virtualcombos.model.a aVar = (in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity;
            Iterator it = aVar.d().iterator();
            while (it.hasNext()) {
                in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(hVar.f56274e, arrayList3.size() + 1, (ListingCardEntity) it.next(), list, null, null, null, null, 120);
                if (aVarB != null) {
                    arrayList3.add(aVarB);
                }
                hVar = this;
            }
            h hVar2 = hVar;
            j jVar = new j(aVar, arrayList3, analyticsData2, hVar2.d(listingCardEntity), e(i2, list));
            hVar2.f56279j.injectMembers(jVar);
            jVar.n();
            if (jVar.f55705i) {
                in.swiggy.android.commons.utils.a aVar2 = jVar.n;
                if (aVar2 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar2).a())) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            jVar.f55705i = z;
            ListIterator listIterator = arrayList3.listIterator(arrayList3.size());
            while (listIterator.hasPrevious()) {
                Object objPrevious2 = listIterator.previous();
                if (((in.swiggy.android.mvvm.base.a) objPrevious2) instanceof p0) {
                    obj = objPrevious2;
                    break;
                }
            }
            in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) obj;
            if (aVar3 != null && (aVar3 instanceof p0)) {
                ((p0) aVar3).r = ((i) jVar.s.getF87262a()).f69581a;
            }
            return jVar;
        }
        this.f56273d.getClass();
        ArrayList arrayList4 = new ArrayList();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar2 = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity;
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG = dVar2.c().g();
        dagger.b bVar2 = this.f56278i;
        if (dVarG != null) {
            bVar = bVar2;
            in.swiggy.android.menu.category.h hVar3 = new in.swiggy.android.menu.category.h(dVarG.a(), listingCardEntity, d(listingCardEntity), e(i2, list), null, dVar2.c().c(), dVar2.e(), 100);
            bVar.injectMembers(hVar3);
            ref$ObjectRef.f87429a = hVar3;
        } else {
            bVar = bVar2;
        }
        Integer numK = dVar2.c().k();
        int iIntValue = numK != null ? numK.intValue() : 0;
        if ((map != null ? (WidgetVariant) map.get(q.a(MenuItemV2Entity.class)) : null) == WidgetVariant.VARIANT_V3) {
            List listH = dVar2.c().h();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : listH) {
                if (obj2 instanceof MenuItemV2Entity) {
                    arrayList5.add(obj2);
                }
            }
            MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) CollectionsKt.d0(arrayList5);
            if (menuItemV2Entity != null) {
                menuItemV2Entity.setLastItem(true);
            }
        }
        if (dVar2.getWidgetType() == WidgetType.WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT) {
            if (map != null) {
            }
        } else if (dVar2.getWidgetType() == WidgetType.WIDGET_TYPE_DIGITAL_MENU && (aVarE = dVar2.c().e()) != null) {
            in.swiggy.android.dish.dishviewmodels.f fVar = new in.swiggy.android.dish.dishviewmodels.f(aVarE);
            this.f56280k.injectMembers(fVar);
            arrayList4.add(fVar);
        }
        dagger.b bVar3 = bVar;
        List listH2 = g0.h(dVar2.c().h(), dVar2.c().h().size() > 2 && !((Boolean) this.f56282m.getF87262a()).booleanValue(), new androidx.navigation3.ui.h(iIntValue, ref$ObjectRef, listingCardEntity, this, analyticsData2, list, map, businessLine));
        in.swiggy.android.menu.category.h hVar4 = (in.swiggy.android.menu.category.h) ref$ObjectRef.f87429a;
        if (hVar4 != null && (arrayList2 = hVar4.f55691f) != null) {
            arrayList2.addAll(listH2);
        }
        in.swiggy.android.menu.category.h hVar5 = (in.swiggy.android.menu.category.h) ref$ObjectRef.f87429a;
        ArrayList arrayList6 = hVar5 != null ? hVar5.f55691f : null;
        FooterEntity footerEntityF = dVar2.c().f();
        if (footerEntityF != null) {
            int size = dVar2.c().h().size();
            Integer numK2 = dVar2.c().k();
            if (size > (numK2 != null ? numK2.intValue() : 0)) {
                if (arrayList6 != null && !arrayList6.isEmpty() && (arrayList6.get(arrayList6.size() - 1) instanceof c0)) {
                    Object obj3 = arrayList6.get(arrayList6.size() - 1);
                    obj3.getClass();
                    ((c0) obj3).C1.f(false);
                }
                LabelEntity label = footerEntityF.getLabel();
                if (label != null && (analyticsData = label.getAnalyticsData()) != null) {
                    analyticsData.setPosition(Integer.valueOf(i2));
                }
                dVar = new in.swiggy.android.menu.category.d(footerEntityF, dVar2.e());
                this.f56277h.injectMembers(dVar);
            } else {
                dVar = null;
            }
        } else {
            dVar = null;
        }
        if (dVar != null) {
            in.swiggy.android.menu.category.h hVar6 = (in.swiggy.android.menu.category.h) ref$ObjectRef.f87429a;
            if (hVar6 != null && (arrayList = hVar6.f55691f) != null) {
                arrayList.add(dVar);
            }
            in.swiggy.android.menu.category.h hVar7 = (in.swiggy.android.menu.category.h) ref$ObjectRef.f87429a;
            if (hVar7 != null) {
                hVar7.f55698m = 2;
            }
        }
        in.swiggy.android.menu.category.h hVar8 = (in.swiggy.android.menu.category.h) ref$ObjectRef.f87429a;
        if (hVar8 != null) {
            arrayList4.add(hVar8);
            bVar3.injectMembers(hVar8);
            ArrayList arrayList7 = hVar8.f55691f;
            ListIterator listIterator2 = arrayList7.listIterator(arrayList7.size());
            do {
                if (!listIterator2.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator2.previous();
            } while (!(((in.swiggy.android.mvvm.base.a) objPrevious) instanceof c0));
            in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) objPrevious;
            if (aVar4 != null && (aVar4 instanceof c0)) {
                c0 c0Var = (c0) aVar4;
                in.swiggy.android.menu.category.h hVar9 = (in.swiggy.android.menu.category.h) ref$ObjectRef.f87429a;
                SeparatorStyle separatorStyle = (hVar9 == null || (iVar = (i) hVar9.S.getF87262a()) == null) ? null : iVar.f69581a;
                if (c0Var.R != BusinessLine.DigitalMenu) {
                    c0Var.T = separatorStyle;
                }
            }
        }
        if (dVar2.getWidgetType() != WidgetType.WIDGET_TYPE_DIGITAL_MENU_SPOTLIGHT) {
            return new in.swiggy.android.menu.category.k(arrayList4, dVar2.c().j());
        }
        in.swiggy.android.menu.category.b bVar4 = new in.swiggy.android.menu.category.b(dVar2.c().e(), this.f56272c, arrayList4);
        this.f56281l.injectMembers(bVar4);
        return bVar4;
    }

    public final boolean d(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        if (!((in.swiggy.android.commons.utils.contextservice.b) this.f56272c).H()) {
            if (com.facebook.appevents.j.O(this.f56276g.getValue("menu_expanded_dish_category"), false)) {
                return true;
            }
            boolean z = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d;
            h1 h1Var = this.f56273d;
            if (z) {
                if (((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity).c().b()) {
                    Restaurant restaurantA = h1Var.a();
                    if (restaurantA != null ? restaurantA.q() : false) {
                        return true;
                    }
                }
            } else if ((listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) && ((in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity).b()) {
                Restaurant restaurantA2 = h1Var.a();
                if (restaurantA2 != null ? restaurantA2.q() : false) {
                    return true;
                }
            }
        }
        return false;
    }
}
