package in.swiggy.android.menupage.factories;

import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.menu.category.j;
import in.swiggy.android.menu.category.m;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.menupage.widgetviewmodel.k;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.viewmodelfactoryutils.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f56262a;
    public final in.swiggy.android.menupage.factories.providers.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f56263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f56264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1 f56265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.viewmodelfactories.c f56266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.b f56267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.b f56268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f56269i;

    public f(in.swiggy.android.listingkit.interfaces.e eVar, in.swiggy.android.menupage.factories.providers.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar, h1 h1Var, in.swiggy.android.viewmodelfactories.c cVar2, dagger.b bVar, dagger.b bVar2) {
        eVar.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        cVar.getClass();
        h1Var.getClass();
        bVar.getClass();
        bVar2.getClass();
        this.f56262a = eVar;
        this.b = aVar;
        this.f56263c = iFeatureFlags;
        this.f56264d = cVar;
        this.f56265e = h1Var;
        this.f56266f = cVar2;
        this.f56267g = bVar;
        this.f56268h = bVar2;
        this.f56269i = LazyKt.lazy(new in.swiggy.android.instamart_widgets.pdp.infocard.d(this, 16));
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.menu.nestedCategory.model.a.class));
    }

    /* JADX WARN: Code duplicated, block: B:76:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fa  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [in.swiggy.android.menu.category.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v10 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r28v9 */
    /* JADX WARN: Type inference failed for: r32v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v0, types: [in.swiggy.android.menupage.factories.providers.a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        List list2;
        in.swiggy.android.menu.category.h hVar;
        String str;
        ?? r28;
        boolean z;
        ?? r0;
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.b bVarA;
        ?? D;
        boolean z2;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        AnalyticsData analyticsData = (AnalyticsData) this.f56262a.a(i2, listingCardEntity);
        String str2 = null;
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a)) {
            return null;
        }
        in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity;
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.tejas.feature.menu.header.model.d dVarG = aVar.b().g();
        ?? r13 = 0;
        boolean z3 = true;
        if (dVarG != null) {
            int i3 = i2 - 1;
            if (i3 < list.size() && i2 > 0) {
                list2 = list;
                in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) list2.get(i3);
                if (!(aVar2 instanceof u) && !(aVar2 instanceof j) && !(aVar2 instanceof in.swiggy.android.menu.category.h) && !(aVar2 instanceof k)) {
                    z2 = true;
                }
                hVar = new in.swiggy.android.menu.category.h(dVarG.a(), null, false, z2, null, null, null, 494);
                this.f56268h.injectMembers(hVar);
                arrayList.add(hVar);
            } else {
                list2 = list;
            }
            z2 = false;
            hVar = new in.swiggy.android.menu.category.h(dVarG.a(), null, false, z2, null, null, null, 494);
            this.f56268h.injectMembers(hVar);
            arrayList.add(hVar);
        } else {
            list2 = list;
            hVar = null;
        }
        int i4 = 0;
        int size = 0;
        for (Object obj : aVar.b().h()) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                ?? r32 = str2;
                a0.p();
                throw r32;
            }
            ListingCardEntity listingCardEntityB = this.b.b((ListingCardEntity) obj, analyticsData != null ? analyticsData.getContext() : str2, str2, r13);
            if (listingCardEntityB != null) {
                RestaurantEntity restaurantEntityI = aVar.b().i();
                ?? r24 = a0.i(aVar.b().h()) == i4 ? z3 : r13;
                if (listingCardEntityB instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
                    in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVar = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntityB;
                    in.swiggy.android.tejas.feature.menu.nestedCategory.model.c cVarE = eVar.b().e();
                    if (cVarE == null || (bVarA = cVarE.a()) == null) {
                        str = str2;
                        r28 = r13;
                        z = z3;
                        r0 = str;
                    } else {
                        h1 h1Var = this.f56265e;
                        h1Var.getClass();
                        if (businessLine == BusinessLine.DigitalMenu) {
                            D = eVar.b().d() ^ z3;
                        } else if (((in.swiggy.android.commons.utils.contextservice.b) this.f56264d).H()) {
                            D = r13;
                        } else {
                            if (!com.facebook.appevents.j.O(this.f56263c.getValue("menu_expanded_dish_category"), r13)) {
                                if (eVar.b().b()) {
                                    Restaurant restaurantA = h1Var.a();
                                    if ((restaurantA != null ? restaurantA.q() : r13) != 0) {
                                    }
                                }
                                D = r13;
                            }
                            D = z3;
                        }
                        if (r24 == 0) {
                            str = str2;
                        } else if ((map != 0 ? (WidgetVariant) map.get(q.a(MenuItemV2Entity.class)) : str2) == WidgetVariant.VARIANT_V3) {
                            List listF = eVar.b().f();
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : listF) {
                                String str3 = str2;
                                if (obj2 instanceof MenuItemV2Entity) {
                                    arrayList2.add(obj2);
                                }
                                str2 = str3;
                            }
                            str = str2;
                            MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) CollectionsKt.d0(arrayList2);
                            if (menuItemV2Entity != null) {
                                menuItemV2Entity.setLastItem(z3);
                            }
                        } else {
                            str = str2;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ?? r29 = r13;
                        arrayList3.addAll(g0.h(eVar.b().f(), (eVar.b().f().size() <= 2 || ((Boolean) this.f56269i.getF87262a()).booleanValue()) ? r13 : z3, new in.swiggy.address.formV2.ui.f(restaurantEntityI, this, eVar, list2, map, businessLine, 9)));
                        m mVar = new m(bVarA, eVar, arrayList3, D, r24, businessLine == BusinessLine.DigitalMenu ? true : r29 == true ? 1 : 0);
                        this.f56267g.injectMembers(mVar);
                        if (((Boolean) mVar.s.getF87262a()).booleanValue()) {
                            z = true;
                            mVar.r.f(true);
                            r0 = mVar;
                            r28 = r29;
                        } else {
                            z = true;
                            r0 = mVar;
                            r28 = r29;
                        }
                    }
                } else {
                    str = str2;
                    r28 = r13;
                    z = z3;
                    r0 = str;
                }
                if (r0 != 0) {
                    size = r0.f55714f.size() + size;
                    arrayList.add(r0);
                }
            } else {
                str = str2;
                r28 = r13;
                z = z3;
            }
            r13 = r28;
            list2 = list;
            str2 = str;
            z3 = z;
            i4 = i5;
        }
        ?? r210 = r13;
        if (hVar != null) {
            hVar.t.q(hVar, in.swiggy.android.menu.category.h.p0[r210 == true ? 1 : 0], Integer.valueOf(size));
        }
        return new in.swiggy.android.menu.category.k(arrayList, aVar.b().j());
    }
}
