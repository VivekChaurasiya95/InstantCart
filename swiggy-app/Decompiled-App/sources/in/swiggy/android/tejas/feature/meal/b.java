package in.swiggy.android.tejas.feature.meal;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.CreativeTemplateLoadType;
import com.swiggy.gandalf.widgets.v2.CreativeType;
import com.swiggy.gandalf.widgets.v2.DynamicWidget;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.MastheadPresentation;
import com.swiggy.presentation.food.v2.Meal;
import com.swiggy.presentation.food.v2.MealInfo;
import com.swiggy.presentation.food.v2.Restaurant;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetLoadType;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.MealCreativeType;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.MealMastheadPresentation;
import in.swiggy.android.tejas.commons.listing.grid.model.MealThemeType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.feature.deferredaction.e;
import in.swiggy.android.tejas.feature.listing.dish.transformer.j;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.commons.utils.contextservice.c contextService;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dishTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.dynamicwidget.transformer.b dynamicWidgetTransformer;

    @NotNull
    private final IFeatureFlags featureFlags;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantTransformer;

    public b(j jVar, p0 p0Var, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.feature.dynamicwidget.transformer.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar2) {
        cVar.getClass();
        this.dishTransformer = jVar;
        this.restaurantTransformer = p0Var;
        this.analyticsTransformer = cVar;
        this.dynamicWidgetTransformer = bVar;
        this.featureFlags = iFeatureFlags;
        this.contextService = cVar2;
    }

    public static String a(float f2) {
        return f2 % 100.0f == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? String.format(Locale.US, "₹%.0f", Arrays.copyOf(new Object[]{Float.valueOf(f2 / 100.0f)}, 1)) : String.format(Locale.US, "₹%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f2 / 100.0f)}, 1));
    }

    public final MealEntity b(Meal meal, CTA cta) {
        MealMastheadPresentation mealMastheadPresentation;
        boolean z;
        MealInfo mealInfo;
        boolean z2;
        boolean z3;
        String creative_id;
        String str;
        DynamicWidgetConfig dynamicWidgetConfig;
        RestaurantSla restaurantSla;
        DishInfo info;
        DishInfo info2;
        DishInfo info3;
        String name;
        MealCreativeType mealCreativeType;
        MealThemeType mealThemeType;
        meal.getClass();
        MealInfo info4 = meal.getInfo();
        String str2 = null;
        if (info4 != null) {
            List<Dish> dishes = info4.getDishes();
            in.swiggy.android.tejas.commons.transformers.c cVar = this.dishTransformer;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = dishes.iterator();
            while (it.hasNext()) {
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) cVar.transform((Dish) it.next());
                if (menuItemV2Entity != null) {
                    arrayList.add(menuItemV2Entity);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((MenuItemV2Entity) it2.next()).getData().getMenuItem().mIsMealItem = true;
            }
            ArrayList arrayList2 = !arrayList.isEmpty() ? arrayList : null;
            if (arrayList2 != null) {
                in.swiggy.android.tejas.commons.transformers.c cVar2 = this.restaurantTransformer;
                Restaurant restaurant = meal.getRestaurant();
                if (restaurant == null) {
                    restaurant = new Restaurant(null, null, null, null, null, null, null, null, null, 511, null);
                }
                RestaurantEntity restaurantEntity = (RestaurantEntity) cVar2.transform(restaurant);
                if (restaurantEntity != null) {
                    String id = info4.getId();
                    float price = info4.getPrice();
                    float final_price = info4.getFinal_price();
                    MastheadPresentation masthead_presentation = info4.getMasthead_presentation();
                    if (masthead_presentation != null) {
                        String creative_id2 = masthead_presentation.getCreative_id();
                        CreativeType creative_type = masthead_presentation.getCreative_type();
                        if (Intrinsics.e(creative_type, CreativeType.CREATIVE_TYPE_LOTTE.INSTANCE)) {
                            mealCreativeType = MealCreativeType.LOTTIE;
                        } else if (Intrinsics.e(creative_type, CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE)) {
                            mealCreativeType = MealCreativeType.IMAGE;
                        } else if (Intrinsics.e(creative_type, CreativeType.CREATIVE_TYPE_VIDEO.INSTANCE)) {
                            mealCreativeType = MealCreativeType.VIDEO;
                        } else {
                            mealCreativeType = Intrinsics.e(creative_type, CreativeType.CREATIVE_TYPE_ICON.INSTANCE) ? MealCreativeType.ICON : MealCreativeType.INVALID;
                        }
                        MealCreativeType mealCreativeType2 = mealCreativeType;
                        String thumbnail = masthead_presentation.getThumbnail();
                        String duration = masthead_presentation.getDuration();
                        ThemeType theme = masthead_presentation.getTheme();
                        if (Intrinsics.e(theme, ThemeType.THEME_TYPE_LIGHT.INSTANCE)) {
                            mealThemeType = MealThemeType.LIGHT;
                        } else if (Intrinsics.e(theme, ThemeType.THEME_TYPE_DARK.INSTANCE)) {
                            mealThemeType = MealThemeType.DARK;
                        } else if (Intrinsics.e(theme, ThemeType.THEME_TYPE_ACTIVE.INSTANCE)) {
                            mealThemeType = MealThemeType.ACTIVE;
                        } else {
                            mealThemeType = Intrinsics.e(theme, ThemeType.THEME_TYPE_INACTIVE.INSTANCE) ? MealThemeType.INACTIVE : MealThemeType.INVALID;
                        }
                        mealMastheadPresentation = new MealMastheadPresentation(creative_id2, mealCreativeType2, thumbnail, duration, mealThemeType);
                    } else {
                        mealMastheadPresentation = null;
                    }
                    in.swiggy.android.tejas.commons.transformers.c cVar3 = this.analyticsTransformer;
                    Analytics analytics = meal.getAnalytics();
                    if (analytics == null) {
                        analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                    }
                    AnalyticsData analyticsData = (AnalyticsData) cVar3.transform(analytics);
                    in.swiggy.android.tejas.feature.dynamicwidget.transformer.b bVar = this.dynamicWidgetTransformer;
                    DynamicWidget dynamic_widget = meal.getDynamic_widget();
                    if (dynamic_widget == null) {
                        dynamic_widget = new DynamicWidget(null, null, null, null, null, null, 63, null);
                    }
                    List<Dish> dishes2 = info4.getDishes();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<T> it3 = dishes2.iterator();
                    while (it3.hasNext()) {
                        DishInfo info5 = ((Dish) it3.next()).getInfo();
                        if (info5 != null && (name = info5.getName()) != null && !StringsKt.T(name)) {
                            str2 = name;
                        }
                        if (str2 != null) {
                            arrayList3.add(str2);
                        }
                        str2 = null;
                    }
                    List<Dish> dishes3 = info4.getDishes();
                    if ((dishes3 instanceof Collection) && dishes3.isEmpty()) {
                        z = true;
                    } else {
                        Iterator<T> it4 = dishes3.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                DishInfo info6 = ((Dish) it4.next()).getInfo();
                                if (info6 == null || info6.getIs_veg() != 1) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                    List<Dish> dishes4 = info4.getDishes();
                    if (!(dishes4 instanceof Collection) || !dishes4.isEmpty()) {
                        Iterator<T> it5 = dishes4.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                mealInfo = info4;
                                z2 = false;
                                break;
                            }
                            DishInfo info7 = ((Dish) it5.next()).getInfo();
                            if (info7 != null) {
                                mealInfo = info4;
                                if (info7.getIs_promoted()) {
                                    z2 = true;
                                    break;
                                }
                            } else {
                                mealInfo = info4;
                            }
                            info4 = mealInfo;
                        }
                    } else {
                        mealInfo = info4;
                        z2 = false;
                        break;
                    }
                    List<Dish> dishes5 = mealInfo.getDishes();
                    if (!(dishes5 instanceof Collection) || !dishes5.isEmpty()) {
                        Iterator<T> it6 = dishes5.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                z3 = false;
                                break;
                            }
                            DishInfo info8 = ((Dish) it6.next()).getInfo();
                            if (info8 != null ? info8.getIs_bestseller() : false) {
                                z3 = true;
                                break;
                            }
                        }
                    } else {
                        z3 = false;
                        break;
                    }
                    MastheadPresentation masthead_presentation2 = mealInfo.getMasthead_presentation();
                    if (masthead_presentation2 == null || (creative_id = masthead_presentation2.getCreative_id()) == null || StringsKt.T(creative_id)) {
                        creative_id = null;
                    }
                    boolean z4 = z3;
                    Dish dish = (Dish) CollectionsKt.W(0, mealInfo.getDishes());
                    String image_id = (dish == null || (info3 = dish.getInfo()) == null) ? null : info3.getImage_id();
                    if (image_id == null) {
                        image_id = "";
                    }
                    String str3 = image_id;
                    Dish dish2 = (Dish) CollectionsKt.W(1, mealInfo.getDishes());
                    String image_id2 = (dish2 == null || (info2 = dish2.getInfo()) == null) ? null : info2.getImage_id();
                    Dish dish3 = (Dish) CollectionsKt.W(2, mealInfo.getDishes());
                    String image_id3 = (dish3 == null || (info = dish3.getInfo()) == null) ? null : info.getImage_id();
                    ArrayList arrayList4 = new ArrayList();
                    if (creative_id == null) {
                        creative_id = str3;
                    }
                    arrayList4.add(creative_id);
                    if (image_id2 != null) {
                        arrayList4.add(image_id2);
                    }
                    if (image_id3 != null) {
                        arrayList4.add(image_id3);
                    }
                    e eVar = e.INSTANCE;
                    String link = cta != null ? cta.getLink() : null;
                    in.swiggy.android.tejas.feature.deferredaction.a aVar = new in.swiggy.android.tejas.feature.deferredaction.a(mealInfo.getId());
                    eVar.getClass();
                    String strB = e.b(link, aVar);
                    boolean z5 = z;
                    String strB2 = e.b(cta != null ? cta.getLink() : null, new in.swiggy.android.tejas.feature.deferredaction.c(mealInfo.getId()));
                    in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) this.contextService;
                    Integer numZ = bVar2.u().z();
                    numZ.getClass();
                    float fN = bVar2.N(numZ.intValue());
                    in.swiggy.android.commons.utils.gson.c cVarC = in.swiggy.android.tejas.commons.utils.a.c();
                    Pair pair = new Pair("images", arrayList4);
                    int size = arrayList3.size();
                    if (size == 0) {
                        str = "";
                    } else if (size != 1) {
                        str = CollectionsKt.b0(CollectionsKt.Q(arrayList3), ", ", null, null, null, 62) + " & " + CollectionsKt.c0(arrayList3);
                    } else {
                        str = (String) CollectionsKt.U(arrayList3);
                    }
                    Pair pair2 = new Pair("name", str);
                    Pair pair3 = new Pair("isVeg", Boolean.valueOf(z5));
                    Pair pair4 = new Pair("isPromoted", Boolean.valueOf(z2));
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant data = restaurantEntity.getData();
                    String str4 = data != null ? data.mName : null;
                    if (str4 == null) {
                        str4 = "";
                    }
                    Pair pair5 = new Pair(EntityTileTextContainer.RX_NAME, str4);
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant data2 = restaurantEntity.getData();
                    String str5 = data2 != null ? data2.averageRating : null;
                    if (str5 == null) {
                        str5 = "";
                    }
                    Pair pair6 = new Pair("rating", str5);
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant data3 = restaurantEntity.getData();
                    String str6 = (data3 == null || (restaurantSla = data3.sla) == null) ? null : restaurantSla.slaString;
                    if (str6 == null) {
                        str6 = "";
                    }
                    Pair pair7 = new Pair("sla", str6);
                    Pair pair8 = new Pair("originalPrice", (mealInfo.getFinal_price() > mealInfo.getPrice() ? 1 : (mealInfo.getFinal_price() == mealInfo.getPrice() ? 0 : -1)) == 0 ? "" : a(mealInfo.getPrice()));
                    Pair pair9 = new Pair("finalPrice", a(mealInfo.getFinal_price()));
                    a aVar2 = a.INSTANCE;
                    IFeatureFlags iFeatureFlags = this.featureFlags;
                    aVar2.getClass();
                    String strC = cVarC.c(kotlin.collections.p0.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair("finalPriceLabel", a.a(iFeatureFlags)), new Pair("isBestseller", Boolean.valueOf(z4)), new Pair("externalCTA", strB), new Pair("pdpDeferredCTA", strB2), new Pair("statusBarHeight", Float.valueOf(fN))));
                    strC.getClass();
                    bVar.getClass();
                    if (dynamic_widget.equals(new DynamicWidget(null, null, null, null, null, null, 63, null))) {
                        dynamicWidgetConfig = null;
                    } else {
                        String template_schema_version = dynamic_widget.getTemplate_schema_version();
                        CreativeTemplateLoadType load_type = dynamic_widget.getLoad_type();
                        load_type.getClass();
                        DynamicWidgetLoadType dynamicWidgetLoadType = load_type.equals(CreativeTemplateLoadType.CREATIVE_TEMPLATE_LOAD_TYPE_FROM_CDN.INSTANCE) ? DynamicWidgetLoadType.CDN.INSTANCE : DynamicWidgetLoadType.BACKEND.INSTANCE;
                        String creative_template = dynamic_widget.getCreative_template();
                        LinkedHashMap linkedHashMapA = in.swiggy.android.tejas.feature.dynamicwidget.transformer.b.a(dynamic_widget.getTemplate_values());
                        if (!StringsKt.T(dynamic_widget.getProto_binding_json())) {
                            strC = dynamic_widget.getProto_binding_json();
                        }
                        dynamicWidgetConfig = new DynamicWidgetConfig(template_schema_version, dynamicWidgetLoadType, creative_template, linkedHashMapA, strC);
                    }
                    return new MealEntity(id, arrayList2, price, final_price, mealMastheadPresentation, analyticsData, restaurantEntity, dynamicWidgetConfig);
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Meal meal = (Meal) obj;
        meal.getClass();
        return b(meal, null);
    }
}
