package in.swiggy.android.widget.grid.meals;

import android.content.Context;
import androidx.camera.core.impl.utils.executor.i;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.j;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mvvm.h;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.widget.cart.crouton.compose.p;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.h0;
import in.swiggy.android.widget.item.meals.f;
import in.swiggy.swiggy.mxn_kit.common.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.gridsectionfactory.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72381a = 0;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f72382c;

    public b(h hVar, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar) {
        aVar.getClass();
        this.b = hVar;
        this.f72382c = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x037c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0380  */
    /* JADX WARN: Code duplicated, block: B:141:0x038c  */
    /* JADX WARN: Code duplicated, block: B:301:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x03af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x019b  */
    /* JADX WARN: Code duplicated, block: B:72:0x020a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0210  */
    @Override // in.swiggy.android.gridsectionfactory.interfaces.a
    public final in.swiggy.android.widget.commons.grid.a a(GridWidgetItem gridWidgetItem, in.swiggy.android.gridsectionfactory.models.a aVar, MapBuilder mapBuilder) {
        Map<String, String> extraData;
        ThemeType themeType;
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar2;
        boolean z;
        Long lA;
        String strC;
        Dimension dimension;
        Dimension height;
        Pair pair;
        Pair pair2;
        f0 f0Var;
        in.swiggy.android.widget.instamart.item.kit.interfaces.a aVarJ;
        int iMax;
        Variation variation;
        d dVar;
        float f2;
        float f3;
        IFeatureFlags iFeatureFlags;
        boolean z2;
        boolean z3;
        boolean z4;
        Integer numV;
        boolean z5;
        String str = "";
        switch (this.f72381a) {
            case 0:
                gridWidgetItem.getClass();
                GridMealsSection gridMealsSection = gridWidgetItem instanceof GridMealsSection ? (GridMealsSection) gridWidgetItem : null;
                if (gridMealsSection == null) {
                    return null;
                }
                c cVar = new c(gridMealsSection, aVar, (in.swiggy.android.commons.utils.contextservice.c) this.b);
                dagger.b bVar = (dagger.b) this.f72382c;
                if (bVar == null) {
                    Intrinsics.l("memberInjector");
                    throw null;
                }
                bVar.injectMembers(cVar);
                in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar.f72385g;
                in.swiggy.android.gridsectionfactory.models.a aVar3 = cVar.f72384f;
                GridMealsSection gridMealsSection2 = cVar.f72383e;
                FavouriteItemStyle itemStyle = gridMealsSection2.getItemStyle();
                if (itemStyle != null) {
                    d dVar2 = new d(aVar3.b, itemStyle.getWidth(), itemStyle.getHeight(), aVar3.x, 8);
                    dagger.b bVar2 = cVar.f72388j;
                    if (bVar2 == null) {
                        Intrinsics.l("dimensionHelperMembersInjector");
                        throw null;
                    }
                    bVar2.injectMembers(dVar2);
                    cVar.f72391m = dVar2.e();
                    cVar.n = dVar2.d();
                } else {
                    in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) cVar2;
                    j jVar = bVar3.b;
                    Context context = bVar3.f31949a;
                    int iD = jVar.d();
                    GridLayout gridLayout = aVar3.b;
                    int iQ = iD - com.google.android.play.core.appupdate.b.Q((gridLayout.getContainerStyle().getContainerPadding().getRight() + (gridLayout.getContainerStyle().getContainerPadding().getLeft() + (gridLayout.getWidgetPadding().getRight() + gridLayout.getWidgetPadding().getLeft()))) + aVar3.x, context);
                    if (iQ < 0) {
                        iQ = 0;
                    }
                    cVar.f72391m = iQ;
                    cVar.n = com.google.android.play.core.appupdate.b.Q(320.0f, context);
                }
                List<MealEntity> items = gridMealsSection2.getItems();
                ArrayList arrayList = new ArrayList();
                Iterator it = items.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    MealEntity mealEntity = (MealEntity) next;
                    in.swiggy.android.widget.item.meals.d dVar3 = cVar.f72387i;
                    if (dVar3 == null) {
                        Intrinsics.l("mealItemViewModelFactory");
                        throw null;
                    }
                    d0 d0Var = cVar.f72386h;
                    if (d0Var == null) {
                        Intrinsics.l("themeManager");
                        throw null;
                    }
                    ThemeInfo defaultMode = aVar3.r;
                    Map map = aVar3.u;
                    GridLayout gridLayout2 = aVar3.b;
                    if (defaultMode == null) {
                        WidgetTheme widgetTheme = gridLayout2.getWidgetTheme();
                        defaultMode = widgetTheme != null ? widgetTheme.getDefaultMode() : null;
                    }
                    in.swiggy.android.dls.theme.ThemeType themeTypeG = d0Var.g(defaultMode, aVar3.f51715h);
                    int i4 = cVar.f72391m;
                    int i5 = cVar.n;
                    String str2 = aVar3.f51709a;
                    String str3 = aVar3.f51713f;
                    kotlin.jvm.functions.d dVar4 = aVar3.f51717j;
                    String theme = gridMealsSection2.getTheme();
                    Iterator it2 = it;
                    int i6 = aVar3.f51712e;
                    boolean z6 = aVar3.q;
                    String str4 = aVar3.f51714g;
                    String str5 = aVar3.p;
                    BusinessLine businessLine = aVar3.f51715h;
                    int i7 = aVar3.f51711d;
                    int i8 = aVar3.f51710c;
                    Map map2 = aVar3.f51718k;
                    GridItemOrdering itemOrdering = gridLayout2.getItemOrdering();
                    Function0 function0 = aVar3.f51719l;
                    CTA cta = gridMealsSection2.getCta();
                    CTA cta2 = cta == null ? new CTA(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null) : cta;
                    in.swiggy.android.cartkit.interfaces.a aVar4 = cVar.f72389k;
                    String str6 = map != null ? (String) map.get("collection_id") : null;
                    String str7 = str6 == null ? str : str6;
                    String collectionId = gridMealsSection2.getCollectionId();
                    GridMealsSection gridMealsSection3 = gridMealsSection2;
                    MapBuilder mapBuilder2 = new MapBuilder();
                    String str8 = str;
                    AnalyticsData analyticsData = aVar3.o;
                    if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                        mapBuilder2.putAll(extraData);
                    }
                    if (map != null) {
                        mapBuilder2.putAll(p0.h("collection_id", map));
                    }
                    String strP = i.p(gridMealsSection3.getType());
                    if (strP != null) {
                        mapBuilder2.put("meal_card_type", strP);
                    }
                    in.swiggy.android.widget.item.meals.c cVarA = dVar3.a(mealEntity, new f(themeTypeG, i4, i5, str2, str3, dVar4, theme, i6, i2, z6, str4, str5, businessLine, i7, i8, map2, itemOrdering, function0, cta2, aVar4, str7, collectionId, mapBuilder2.b()));
                    if (cVarA != null) {
                        arrayList.add(cVarA);
                    }
                    it = it2;
                    i2 = i3;
                    gridMealsSection2 = gridMealsSection3;
                    str = str8;
                }
                cVar.f72390l.addAll(cVar.a(new ArrayList(arrayList), cVar.n, cVar.f72391m));
                return cVar;
            default:
                gridWidgetItem.getClass();
                if (gridWidgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a) {
                    Object obj = mapBuilder.get("INSTAMART_CART_UPDATE_MANAGER");
                    k kVar = obj instanceof k ? (k) obj : null;
                    if (kVar != null) {
                        Object obj2 = mapBuilder.get("INSTAMART_ACTION_EVENT");
                        Function1 function1 = u.H(1, obj2) ? (Function1) obj2 : null;
                        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar5 = (in.swiggy.android.tejas.commons.instamart.grid.models.a) gridWidgetItem;
                        Map map3 = aVar.f51718k;
                        int i9 = aVar.f51710c;
                        int i10 = aVar.f51711d;
                        GridLayout gridLayout3 = aVar.b;
                        kotlin.jvm.functions.d dVar5 = aVar.f51717j;
                        String str9 = aVar.f51713f;
                        int i11 = aVar.f51712e;
                        String str10 = aVar.f51709a;
                        String str11 = aVar.f51714g;
                        h hVar = (h) this.b;
                        BusinessLine businessLine2 = aVar.f51715h;
                        Function0 function2 = aVar.f51719l;
                        HashMap map4 = aVar.n;
                        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar6 = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.f72382c;
                        ThemeInfo themeInfo = aVar.r;
                        if (themeInfo == null || (themeType = themeInfo.getThemeType()) == null) {
                            themeType = ThemeType.THEME_TYPE_LIGHT;
                        }
                        ThemeType themeType2 = themeType;
                        float f4 = aVar.x;
                        k kVar2 = kVar;
                        in.swiggy.android.widget.instamart.grid.viewModel.section.h hVar2 = new in.swiggy.android.widget.instamart.grid.viewModel.section.h(aVar5, map3, i9, i10, gridLayout3, dVar5, function1, str9, i11, str10, str11, hVar, businessLine2, kVar2, function2, map4, aVar6, themeType2, f4);
                        String str12 = str10;
                        ItemStyle style = aVar5.getStyle();
                        float f5 = 1.0f;
                        if (style != null) {
                            Dimension width = style.getWidth();
                            Dimension height2 = style.getHeight();
                            d dVar6 = new d(gridLayout3, width, height2, f4, 8);
                            aVar2 = aVar5;
                            hVar.a(dVar6);
                            hVar2.f73690m = dVar6.e();
                            hVar2.n = dVar6.d();
                            if (map4 != null) {
                                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                dVar = dVar6;
                                if (map4.containsKey(q.a(in.swiggy.android.widget.instamart.item.kit.marker.d.class))) {
                                    int iD2 = ((in.swiggy.android.commons.utils.contextservice.b) dVar.c()).b.d();
                                    int iQ2 = width.getReference() == DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH ? iD2 - ((com.google.android.play.core.appupdate.b.Q(gridLayout3.getWidgetPadding().getLeft(), ((in.swiggy.android.commons.utils.contextservice.b) dVar.c()).f31949a) - com.google.android.play.core.appupdate.b.Q(gridLayout3.getContainerStyle().getContainerPadding().getLeft(), ((in.swiggy.android.commons.utils.contextservice.b) dVar.c()).f31949a)) - com.google.android.play.core.appupdate.b.Q(f4, ((in.swiggy.android.commons.utils.contextservice.b) dVar.c()).f31949a)) : iD2;
                                    int iQ3 = com.google.android.play.core.appupdate.b.Q(640.0f, ((in.swiggy.android.commons.utils.contextservice.b) dVar.c()).f31949a);
                                    in.swiggy.android.commons.utils.contextservice.c cVarC = dVar.c();
                                    if (com.facebook.appevents.c.f15950a) {
                                        in.swiggy.android.commons.utils.contextservice.b bVar4 = (in.swiggy.android.commons.utils.contextservice.b) cVarC;
                                        float fT = bVar4.t();
                                        if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                            z5 = false;
                                        } else {
                                            j jVar2 = bVar4.b;
                                            z5 = l.z((int) (Math.min(jVar2.d(), jVar2.c()) / fT));
                                        }
                                        z4 = z5;
                                        if (z4 && (numV = b0.V(((in.swiggy.android.commons.utils.contextservice.b) dVar.c()).b.d())) != null) {
                                            iQ3 = numV.intValue();
                                        }
                                        if (iQ2 > 0) {
                                            float f6 = iQ3 / iQ2;
                                            hVar2.f73690m = (int) (hVar2.f73690m * f6);
                                            hVar2.n = (int) (hVar2.n * f6);
                                        }
                                    } else {
                                        str12 = str12;
                                    }
                                    if (z4) {
                                        iQ3 = numV.intValue();
                                    }
                                    if (iQ2 > 0) {
                                        float f7 = iQ3 / iQ2;
                                        hVar2.f73690m = (int) (hVar2.f73690m * f7);
                                        hVar2.n = (int) (hVar2.n * f7);
                                    }
                                }
                                hVar2.o = in.swiggy.android.instamart.utils.b.b(width, aVar2.getItems().size());
                            } else {
                                dVar = dVar6;
                                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            str12 = str12;
                            in.swiggy.android.commons.utils.contextservice.c cVarC2 = dVar.c();
                            DimensionType type = width != null ? width.getType() : null;
                            DimensionType dimensionType = DimensionType.TYPE_ABSOLUTE;
                            if (type != dimensionType) {
                                f3 = 1.0f;
                            } else if ((height2 != null ? height2.getType() : null) != dimensionType || (iFeatureFlags = aVar6.b.f74126d) == null) {
                                f3 = 1.0f;
                            } else {
                                if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_im_large_screen_revamp"), true)) {
                                    in.swiggy.android.commons.utils.contextservice.b bVar5 = (in.swiggy.android.commons.utils.contextservice.b) cVarC2;
                                    float fT2 = bVar5.t();
                                    if (fT2 <= f2) {
                                        z3 = false;
                                    } else {
                                        j jVar3 = bVar5.b;
                                        z3 = l.z((int) (Math.min(jVar3.d(), jVar3.c()) / fT2));
                                    }
                                    if (z3) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    f3 = 1.5f;
                                } else {
                                    f3 = 1.0f;
                                }
                            }
                            hVar2.p = f3;
                            hVar2.f73690m = (int) (hVar2.f73690m * f3);
                            hVar2.n = (int) (hVar2.n * f3);
                            hVar2.o = in.swiggy.android.instamart.utils.b.b(width, aVar2.getItems().size());
                        } else {
                            aVar2 = aVar5;
                            str12 = str12;
                        }
                        ItemWidgetType itemWidgetTypeK = aVar2.k();
                        int i12 = hVar2.f73690m;
                        int i13 = hVar2.n;
                        Integer numG = aVar2.g();
                        hVar2.f73688k = new f0(map3, itemWidgetTypeK, i12, i13, numG != null ? numG.intValue() : i11, str9, str12, dVar5, function1, kVar2, i9, i10, gridLayout3.getItemOrdering(), function2, map4, aVar2.d(), aVar6.b, themeType2, hVar2.o);
                        ArrayList arrayList2 = hVar2.f73689l;
                        in.swiggy.android.widget.instamart.item.kit.model.a aVar7 = new in.swiggy.android.widget.instamart.item.kit.model.a();
                        List items2 = aVar2.getItems();
                        if ((items2 instanceof Collection) && items2.isEmpty()) {
                            z = false;
                        } else {
                            Iterator it3 = items2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    List<Variation> variations = ((IMProductWithAnalytics) it3.next()).getItem().getVariations();
                                    if (!(variations instanceof Collection) || !variations.isEmpty()) {
                                        Iterator<T> it4 = variations.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                String quantityLeftText = ((Variation) it4.next()).getQuantityLeftText();
                                                if (quantityLeftText != null && quantityLeftText.length() > 0) {
                                                    z = true;
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        }
                        aVar7.f74441f = z;
                        int i14 = 0;
                        for (Object obj3 : aVar2.getItems()) {
                            int i15 = i14 + 1;
                            if (i14 < 0) {
                                a0.p();
                                throw null;
                            }
                            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj3;
                            aVar7.f74437a = androidx.camera.camera2.internal.l.o(aVar7.f74437a, iMProductWithAnalytics.getItem().getBrand());
                            aVar7.f74438c = aVar7.f74438c || iMProductWithAnalytics.getItem().getInStock();
                            String str13 = aVar7.f74439d;
                            if (Intrinsics.e(hVar2.f73682e, "store-menu-search-instamart")) {
                                InstamartProduct item = iMProductWithAnalytics.getItem();
                                if (n0.A(item)) {
                                    variation = null;
                                } else {
                                    Iterator<T> it5 = item.getVariations().iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            variation = (Variation) it5.next();
                                            if (variation.isListingVariant()) {
                                            }
                                        } else {
                                            variation = item.getVariations().get(0);
                                        }
                                    }
                                    if (variation != null || (shortDescription = variation.getShortDescription()) == null) {
                                    }
                                    aVar7.f74439d = str13.concat(shortDescription);
                                    if (!iMProductWithAnalytics.getItem().getVariations().isEmpty()) {
                                        f0Var = hVar2.f73688k;
                                        if (f0Var == null) {
                                            Intrinsics.l("genericInstamartItemViewModelFactory");
                                            throw null;
                                        }
                                        aVarJ = f0Var.j(i14, hVar2.r, hVar2.f73685h, iMProductWithAnalytics, aVar7);
                                        if ((aVarJ instanceof in.swiggy.android.widget.instamart.item.kit.c) && aVar7.f74440e != (iMax = Math.max(aVar7.f74440e, ((in.swiggy.android.widget.instamart.item.kit.c) aVarJ).b()))) {
                                            aVar7.f74440e = iMax;
                                            aVar7.f74442g.f(iMax);
                                        }
                                        arrayList2.add(aVarJ);
                                    }
                                    i14 = i15;
                                }
                                if (variation != null) {
                                }
                                aVar7.f74439d = str13.concat(shortDescription);
                                if (!iMProductWithAnalytics.getItem().getVariations().isEmpty()) {
                                    f0Var = hVar2.f73688k;
                                    if (f0Var == null) {
                                        Intrinsics.l("genericInstamartItemViewModelFactory");
                                        throw null;
                                    }
                                    aVarJ = f0Var.j(i14, hVar2.r, hVar2.f73685h, iMProductWithAnalytics, aVar7);
                                    if (aVarJ instanceof in.swiggy.android.widget.instamart.item.kit.c) {
                                        aVar7.f74440e = iMax;
                                        aVar7.f74442g.f(iMax);
                                    }
                                    arrayList2.add(aVarJ);
                                }
                                i14 = i15;
                            }
                            String shortDescription = "";
                            aVar7.f74439d = str13.concat(shortDescription);
                            if (!iMProductWithAnalytics.getItem().getVariations().isEmpty()) {
                                f0Var = hVar2.f73688k;
                                if (f0Var == null) {
                                    Intrinsics.l("genericInstamartItemViewModelFactory");
                                    throw null;
                                }
                                aVarJ = f0Var.j(i14, hVar2.r, hVar2.f73685h, iMProductWithAnalytics, aVar7);
                                if (aVarJ instanceof in.swiggy.android.widget.instamart.item.kit.c) {
                                    aVar7.f74440e = iMax;
                                    aVar7.f74442g.f(iMax);
                                }
                                arrayList2.add(aVarJ);
                            }
                            i14 = i15;
                        }
                        aVar7.f74443h = new p(17, hVar2, aVar7);
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar8 = hVar2.f73687j.b;
                        in.swiggy.android.tejas.commons.instamart.grid.models.b bVarF = aVar2.f();
                        if (bVarF != null && (lA = bVarF.a()) != null) {
                            long jLongValue = lA.longValue();
                            if (jLongValue > 0 && (strC = bVarF.c()) != null) {
                                String str14 = strC.length() > 0 ? strC : null;
                                if (str14 != null) {
                                    Dimension dimensionD = bVarF.d();
                                    if (dimensionD != null) {
                                        dimension = dimensionD;
                                    } else {
                                        ItemStyle style2 = aVar2.getStyle();
                                        if (style2 != null) {
                                            dimensionD = style2.getWidth();
                                            dimension = dimensionD;
                                        } else {
                                            dimension = null;
                                        }
                                    }
                                    Dimension dimensionB = bVarF.b();
                                    if (dimensionB == null) {
                                        ItemStyle style3 = aVar2.getStyle();
                                        height = style3 != null ? style3.getHeight() : null;
                                    } else {
                                        height = dimensionB;
                                    }
                                    if (dimension == null || height == null) {
                                        pair = new Pair(Integer.valueOf(hVar2.f73690m), Integer.valueOf(hVar2.n));
                                    } else {
                                        d dVar7 = new d(hVar2.f73680c, dimension, height, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                                        hVar2.f73684g.a(dVar7);
                                        DimensionType type2 = dimension.getType();
                                        DimensionType dimensionType2 = DimensionType.TYPE_ABSOLUTE;
                                        if (type2 == dimensionType2 && height.getType() == dimensionType2) {
                                            f5 = hVar2.p;
                                        }
                                        pair = new Pair(Integer.valueOf((int) (dVar7.e() * f5)), Integer.valueOf((int) (dVar7.d() * f5)));
                                    }
                                    int iIntValue = ((Number) pair.f87263a).intValue();
                                    int iIntValue2 = ((Number) pair.b).intValue();
                                    int i16 = hVar2.f73690m;
                                    int i17 = hVar2.n;
                                    if (iIntValue <= 0 || iIntValue2 <= 0 || i16 <= 0 || i17 <= 0) {
                                        if (i16 < 1) {
                                            i16 = 1;
                                        }
                                        Integer numValueOf = Integer.valueOf(i16);
                                        if (i17 < 1) {
                                            i17 = 1;
                                        }
                                        pair2 = new Pair(numValueOf, Integer.valueOf(i17));
                                    } else if (iIntValue > i16 || iIntValue2 > i17) {
                                        float f8 = iIntValue;
                                        float f9 = iIntValue2;
                                        float fMin = Math.min(i16 / f8, i17 / f9);
                                        pair2 = new Pair(Integer.valueOf(Math.max(1, (int) (f8 * fMin))), Integer.valueOf(Math.max(1, (int) (f9 * fMin))));
                                    } else {
                                        pair2 = new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                                    }
                                    int iIntValue3 = ((Number) pair2.f87263a).intValue();
                                    int iIntValue4 = ((Number) pair2.b).intValue();
                                    int i18 = aVar7.f74440e;
                                    if (i18 <= 0) {
                                        i18 = hVar2.n;
                                    }
                                    int i19 = i18;
                                    int i20 = (int) jLongValue;
                                    if (i20 < 0) {
                                        i20 = 0;
                                    }
                                    ArrayList arrayList3 = new ArrayList(i20);
                                    for (int i21 = 0; i21 < i20; i21++) {
                                        arrayList3.add(new h0(aVar8, hVar2.f73685h, str14, iIntValue3, iIntValue4, hVar2.f73690m, hVar2.n, i19));
                                    }
                                    arrayList2.addAll(arrayList3);
                                }
                            }
                        }
                        if (!hVar2.q) {
                            if (hVar2.f73690m == 0 || hVar2.n == 0) {
                                hVar2.a("itemSize_zero");
                            } else if (hVar2.f73689l.isEmpty()) {
                                hVar2.a("count_zero");
                            }
                        }
                        return hVar2;
                    }
                }
                return null;
        }
    }

    public b(in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        this.b = cVar;
    }
}
