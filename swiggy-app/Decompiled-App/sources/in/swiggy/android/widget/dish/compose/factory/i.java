package in.swiggy.android.widget.dish.compose.factory;

import android.content.SharedPreferences;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.dish.compose.kit.DishBadgeSlotPosition;
import in.swiggy.android.widget.dish.compose.kit.DishCartMutation;
import in.swiggy.android.widget.dish.compose.kit.DishValueOfferKind;
import in.swiggy.android.widget.dish.compose.kit.b0;
import in.swiggy.android.widget.dish.compose.kit.c0;
import in.swiggy.android.widget.dish.compose.kit.n0;
import in.swiggy.android.widget.dish.compose.kit.r0;
import in.swiggy.android.widget.dish.compose.kit.s0;
import in.swiggy.android.widget.dish.compose.kit.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends o {
    public static final List F = a0.j(new Pair(DishBadgeSlotPosition.ABOVE_TITLE, a0.j(new g(BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME, true), new g(BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME, false))), new Pair(DishBadgeSlotPosition.IMAGE_TOP_LEFT, a0.j(new g(BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT, true), new g(BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT, false))), new Pair(DishBadgeSlotPosition.IMAGE_TOP_RIGHT, a0.j(new g(BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT, true), new g(BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT, false))), new Pair(DishBadgeSlotPosition.BELOW_DISH_RATING, z.c(new g(BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING, true))), new Pair(DishBadgeSlotPosition.BELOW_DISH_TITLE, z.c(new g(BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE, false))), new Pair(DishBadgeSlotPosition.ABOVE_DESCRIPTION, a0.j(new g(BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION, true), new g(BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION, false))));
    public final Lazy A;
    public final Lazy B;
    public final q0 C;
    public final e0 D;
    public DishComposeViewModel$HostCartTransition E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItemV2Entity f70777a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f70778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f70779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a f70780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2 f70781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f70782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f70783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f70784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f70785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ThemeType f70786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f70787l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ICartService f70788m;
    public final in.swiggy.android.repositories.interfaces.a n;
    public final BusinessLine o;
    public final boolean p;
    public final SeparatorStyle q;
    public final List r;
    public final in.swiggy.android.widget.dynamic.widget.compose.factory.c s;
    public final SharedPreferences t;
    public final in.swiggy.android.dish.impl.c u;
    public final MenuItem v;
    public final Restaurant w;
    public final HashMap x;
    public final Lazy y;
    public final Lazy z;

    /* JADX WARN: Failed to calculate best type for var: r19v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r19v12 ??, new type: in.swiggy.android.tejas.commons.listing.grid.model.Padding
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r19v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r19v13 ??, new type: in.swiggy.android.tejas.commons.listing.grid.model.Padding
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r19v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r19v14 ??, new type: in.swiggy.android.tejas.commons.listing.grid.model.Padding
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r49v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r49v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r49v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r49v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r49v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r49v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r49v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v102 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v102 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v105 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v105 ??, new type: in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v92 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v92 ??, new type: in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v93 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v93 ??, new type: in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r49v0 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public i(in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity r78, in.swiggy.android.analytics.interfaces.a r79, int r80, in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData r81, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a r82, io.reactivex.internal.disposables.a r83, in.swiggy.android.widget.compose.kit.b2 r84, java.lang.String r85, java.lang.String r86, kotlin.jvm.functions.Function1 r87, in.swiggy.android.commons.featureFlags.IFeatureFlags r88, in.swiggy.android.repositories.interfaces.b r89, in.swiggy.android.commons.utils.contextservice.c r90, in.swiggy.android.menucommons.datamodel.h1 r91, in.swiggy.android.dls.theme.ThemeType r92, in.swiggy.android.mvvm.services.k r93, in.swiggy.android.repositories.cart.services.ICartService r94, in.swiggy.android.repositories.interfaces.a r95, in.swiggy.android.commons.utils.imageutil.BusinessLine r96, boolean r97, in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle r98, java.util.List r99, in.swiggy.android.widget.dynamic.widget.compose.factory.c r100, android.content.SharedPreferences r101, in.swiggy.android.dish.impl.c r102) {
        /*
            Method dump skipped, instruction units count: 3100
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.dish.compose.factory.i.<init>(in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity, in.swiggy.android.analytics.interfaces.a, int, in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a, io.reactivex.internal.disposables.a, in.swiggy.android.widget.compose.kit.b2, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, in.swiggy.android.commons.featureFlags.IFeatureFlags, in.swiggy.android.repositories.interfaces.b, in.swiggy.android.commons.utils.contextservice.c, in.swiggy.android.menucommons.datamodel.h1, in.swiggy.android.dls.theme.ThemeType, in.swiggy.android.mvvm.services.k, in.swiggy.android.repositories.cart.services.ICartService, in.swiggy.android.repositories.interfaces.a, in.swiggy.android.commons.utils.imageutil.BusinessLine, boolean, in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle, java.util.List, in.swiggy.android.widget.dynamic.widget.compose.factory.c, android.content.SharedPreferences, in.swiggy.android.dish.impl.c):void");
    }

    public static void p(i iVar, DishCartMutation dishCartMutation, Function0 function0) {
        iVar.f70784i.invoke(new in.swiggy.android.widget.dish.compose.kit.b(new in.swiggy.android.widget.dish.compose.kit.c(iVar.v, iVar.w, dishCartMutation, function0, new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(12))));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.D;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01de  */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        in.swiggy.android.widget.dish.compose.kit.a0 a0Var;
        String str;
        Integer position;
        String str2;
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.dish.compose.kit.j.f70903a);
        HashMap map = this.x;
        String strConcat = "click-item";
        int iIntValue = this.f70778c;
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        AnalyticsData analyticsData = this.f70779d;
        MenuItem menuItem = this.v;
        if (zEquals) {
            String clickObjectName = analyticsData.getClickObjectName();
            strConcat = clickObjectName != null ? clickObjectName : "click-item";
            String screenName = analyticsData.getScreenName();
            String value = analyticsData.getValue();
            if (value == null) {
                value = menuItem.mId;
            }
            Integer position2 = analyticsData.getPosition();
            if (position2 != null) {
                iIntValue = position2.intValue();
            }
            int i2 = iIntValue;
            String context = analyticsData.getContext();
            aVar.d(this.b.s(screenName, strConcat, value, i2, context == null ? "-" : context, map));
            return;
        }
        boolean zEquals2 = bVar.equals(in.swiggy.android.widget.dish.compose.kit.k.f70916a);
        IFeatureFlags iFeatureFlags = this.f70785j;
        ICartService iCartService = this.f70788m;
        Restaurant restaurant = this.w;
        if (zEquals2) {
            String screenName2 = analyticsData.getScreenName();
            String str3 = menuItem.mId;
            Integer position3 = analyticsData.getPosition();
            if (position3 != null) {
                iIntValue = position3.intValue();
            }
            int i3 = iIntValue;
            String context2 = analyticsData.getContext();
            if (context2 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(context2);
                    jSONObject.put("Source", "null");
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    context2 = string;
                } catch (JSONException e2) {
                    w.l("DishUtils", e2);
                }
                str2 = context2;
            } else {
                str2 = "-";
            }
            aVar.d(this.b.s(screenName2, "click-item-image", str3, i3, str2, h0.C(restaurant, map, menuItem, iCartService, iFeatureFlags)));
            o();
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.dish.compose.kit.m.f70924a)) {
            String str4 = menuItem.mId;
            str4.getClass();
            String strK = androidx.camera.core.impl.utils.executor.i.k("{}", "item_id", str4);
            String str5 = this.f70782g;
            String strM = androidx.camera.core.impl.utils.executor.i.m(strK, "section", str5 != null ? str5 : "");
            String screenName3 = analyticsData.getScreenName();
            String str6 = restaurant.mId;
            if (str6 == null) {
                str6 = "-";
            }
            Integer position4 = analyticsData.getPosition();
            aVar.d(this.b.s(screenName3, "click-item-info", str6, position4 != null ? position4.intValue() : 9999, strM, map));
            o();
            return;
        }
        boolean zEquals3 = bVar.equals(in.swiggy.android.widget.dish.compose.kit.n.f70928a);
        b2 b2Var = this.f70781f;
        if (zEquals3) {
            if (menuItem.B()) {
                return;
            }
            MenuItemV2Entity menuItemV2Entity = this.f70777a;
            AnalyticsData restaurantAnalyticsData = menuItemV2Entity.getRestaurantAnalyticsData();
            h(restaurantAnalyticsData != null ? restaurantAnalyticsData.getClickObjectName() : null, new DishComposeViewModel$sendRestaurantClickEvent$1(1, this.b, in.swiggy.android.analytics.interfaces.a.class, "handleOnClickEvent", "handleOnClickEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0));
            CTA cta = menuItemV2Entity.getCta();
            if (cta != null) {
                b2Var.f69854a.a(new h1(cta.getType(), cta.getLink(), null, null, null, null, null, null, 252));
            }
            if (cta == null) {
                String screenName4 = analyticsData.getScreenName();
                String str7 = screenName4 == null ? "menu" : screenName4;
                Integer numValueOf = Integer.valueOf(iIntValue);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String widgetId = menuItemV2Entity.getWidgetId();
                aVar2.getClass();
                HashMap mapB = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(menuItemV2Entity, widgetId);
                String str8 = restaurant.campaignId;
                FeaturedSection featuredSection = restaurant.featuredSectionInfo;
                aVar.k(in.swiggy.android.listingkit.providers.a.a(this.w, null, str7, "dish_view", numValueOf, mapB, str8, featuredSection != null ? featuredSection.getSectionTitle() : null));
                return;
            }
            return;
        }
        int i4 = 0;
        if (bVar.equals(in.swiggy.android.widget.dish.compose.kit.e.f70884a)) {
            if (i()) {
                return;
            }
            String strG = g("-add");
            if (this.o == BusinessLine.DigitalMenu) {
                String clickObjectName2 = analyticsData.getClickObjectName();
                if (clickObjectName2 != null) {
                    str = clickObjectName2;
                }
                String screenName5 = analyticsData.getScreenName();
                String str9 = menuItem.mId;
                position = analyticsData.getPosition();
                if (position != null) {
                    iIntValue = position.intValue();
                }
                aVar.d(this.b.s(screenName5, str, str9, iIntValue, strG, h0.C(restaurant, map, menuItem, iCartService, iFeatureFlags)));
                p(this, DishCartMutation.ADD, new a(this, i4));
                return;
            }
            String clickObjectName3 = analyticsData.getClickObjectName();
            strConcat = (clickObjectName3 != null ? clickObjectName3 : "click-item").concat("-add");
            str = strConcat;
            String screenName6 = analyticsData.getScreenName();
            String str10 = menuItem.mId;
            position = analyticsData.getPosition();
            if (position != null) {
                iIntValue = position.intValue();
            }
            aVar.d(this.b.s(screenName6, str, str10, iIntValue, strG, h0.C(restaurant, map, menuItem, iCartService, iFeatureFlags)));
            p(this, DishCartMutation.ADD, new a(this, i4));
            return;
        }
        boolean zEquals4 = bVar.equals(in.swiggy.android.widget.dish.compose.kit.l.f70922a);
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = this.f70780e;
        int i5 = 1;
        if (zEquals4) {
            if (i()) {
                return;
            }
            int iL = aVar3.L(menuItem) + 1;
            p(this, DishCartMutation.INCREMENT, new a(this, i5));
            t(iL, "click-item-increment");
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.dish.compose.kit.i.f70902a)) {
            if (i()) {
                return;
            }
            int iL2 = aVar3.L(menuItem) - 1;
            p(this, DishCartMutation.DECREMENT, new a(this, 2));
            t(iL2, "click-item-decrement");
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.dish.compose.kit.f.f70887a)) {
            b2Var.f69854a.a(new h1("web_cart", null, kotlin.collections.p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility")), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT));
            return;
        }
        if (bVar instanceof in.swiggy.android.widget.dish.compose.kit.o) {
            in.swiggy.android.widget.dish.compose.kit.o oVar = (in.swiggy.android.widget.dish.compose.kit.o) bVar;
            Object value2 = this.C.getValue();
            b0 b0Var = value2 instanceof b0 ? (b0) value2 : null;
            c0 c0Var = (b0Var == null || (a0Var = b0Var.f70858h) == null) ? null : a0Var.b0;
            Double dF = restaurant.f();
            String strValueOf = dF != null ? String.valueOf((int) dF.doubleValue()) : null;
            String str11 = strValueOf == null ? "" : strValueOf;
            if ((c0Var != null ? c0Var.f70863a : null) == DishValueOfferKind.VALUE_SAVER && !c0Var.f70867f && restaurant.q() && menuItem.mIsInStock && !StringsKt.T(str11)) {
                i4 = 1;
            }
            String str12 = menuItem.mId;
            String str13 = str12 == null ? "" : str12;
            in.swiggy.android.widget.compose.kit.c cVar = i4 != 0 ? oVar.f70934a : null;
            boolean zBooleanValue = ((in.swiggy.android.repositories.saveablecontexts.f) this.n).Q().booleanValue();
            String screenName7 = analyticsData.getScreenName();
            String str14 = screenName7 == null ? "menu" : screenName7;
            String value3 = analyticsData.getValue();
            this.f70784i.invoke(new r0(new s0(this.f70783h, str13, cVar, str11, zBooleanValue, str14, value3 == null ? "-" : value3)));
        }
    }

    public final String g(String str) {
        List list;
        AnalyticsData analyticsData = this.f70779d;
        String context = analyticsData.getContext();
        if (this.o == BusinessLine.DigitalMenu) {
            if (context == null) {
                context = "";
            }
            try {
                JSONObject jSONObject = new JSONObject(context);
                jSONObject.put("addButtonAction", str);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                return string;
            } catch (JSONException e2) {
                w.l("DishUtils", e2);
                return context;
            }
        }
        if (context == null) {
            return "-";
        }
        String str2 = this.w.mId;
        String strK = androidx.camera.core.impl.utils.executor.i.k(context, "restaurantid", str2 != null ? str2 : "");
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.f70788m.getCart();
        if (cart == null) {
            list = EmptyList.f87280a;
        } else {
            ArrayList arrayListB = cart.B();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(arrayListB, 10));
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                arrayList.add(((MenuItemInCart) it.next()).m().mId);
            }
            ArrayList arrayListG0 = CollectionsKt.G0(arrayList);
            for (ComboItemInCart comboItemInCart : cart.I()) {
                in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
                ArrayList comboItems = comboItemInCart.getComboItems();
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(comboItems, 10));
                Iterator it2 = comboItems.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((MenuItemInCart) it2.next()).m().mId);
                }
                arrayListG0.add(cVarT.c(arrayList2));
            }
            list = arrayListG0;
        }
        String strN = androidx.camera.core.impl.utils.executor.i.n(strK, list);
        Integer position = analyticsData.getPosition();
        return androidx.camera.core.impl.utils.executor.i.j(androidx.camera.core.impl.utils.executor.i.o(strN, String.valueOf(position != null ? position.intValue() : 9999)), this.v);
    }

    public final void h(String str, Function1 function1) {
        String str2;
        AnalyticsData restaurantAnalyticsData = this.f70777a.getRestaurantAnalyticsData();
        if (restaurantAnalyticsData == null) {
            return;
        }
        String context = restaurantAnalyticsData.getContext();
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject(context);
                jSONObject.put("Source", "null");
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                context = string;
            } catch (JSONException e2) {
                w.l("DishUtils", e2);
            }
            str2 = context;
        } else {
            str2 = "-";
        }
        String screenName = restaurantAnalyticsData.getScreenName();
        if (str == null) {
            return;
        }
        String value = restaurantAnalyticsData.getValue();
        String str3 = value == null ? "-" : value;
        Integer position = this.f70779d.getPosition();
        in.swiggy.android.analytics.gtm.c cVarS = this.b.s(screenName, str, str3, position != null ? position.intValue() : 9999, str2, this.x);
        cVarS.getClass();
        function1.invoke(cVarS);
    }

    public final boolean i() {
        in.swiggy.android.dish.impl.c cVar = this.u;
        if (cVar == null || !cVar.f43728a) {
            return false;
        }
        cVar.a();
        return true;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        AnalyticsData analyticsData = this.f70779d;
        String impressionObjectName = analyticsData.getImpressionObjectName();
        if (impressionObjectName != null) {
            String screenName = analyticsData.getScreenName();
            String value = analyticsData.getValue();
            Integer position = analyticsData.getPosition();
            int iIntValue = position != null ? position.intValue() : this.f70778c;
            String context = analyticsData.getContext();
            if (context == null) {
                context = "-";
            }
            String str = context;
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData == null) {
                extraData = this.x;
            }
            this.b.a(this.b.s(screenName, impressionObjectName, value, iIntValue, str, extraData));
        }
        AnalyticsData restaurantAnalyticsData = this.f70777a.getRestaurantAnalyticsData();
        h(restaurantAnalyticsData != null ? restaurantAnalyticsData.getImpressionObjectName() : null, new DishComposeViewModel$onImpression$1(1, this.b, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0));
    }

    public final void o() {
        MenuItem menuItem = this.v;
        String str = menuItem.mId;
        if (str == null) {
            str = "";
        }
        String str2 = menuItem.mName;
        this.f70784i.invoke(new n0(menuItem, this.w, this.f70779d, (in.swiggy.android.tejas.commons.feature.dishfirst.a) null, new u(str, this.f70783h, this.f70782g, this.f70778c, 0, false, str2, 112), 24));
    }

    public final c0 s() {
        in.swiggy.dls.componentkit.srp.d dVarY;
        if (this.f70788m.getCart() != null) {
            dVarY = h0.y(this.w, this.v, this.f70788m, this.f70785j, this.n, false);
        } else {
            dVarY = null;
        }
        if (dVarY == null) {
            MenuItem menuItem = this.v;
            if (menuItem.offerCategory == MenuItemOfferCategory.DEALRUSH && menuItem.u()) {
                return new c0(DishValueOfferKind.DEAL_RUSH, menuItem.offerHeader, menuItem.offerSubHeader, menuItem.f(), null, false, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, null, false);
            }
            return null;
        }
        DishValueOfferKind dishValueOfferKind = DishValueOfferKind.VALUE_SAVER;
        String str = dVarY.f82102e;
        boolean z = dVarY.f82105h;
        String str2 = z ? dVarY.f82104g : dVarY.f82103f;
        TextColor textColor = dVarY.f82099a;
        int i2 = dVarY.f82100c;
        in.swiggy.android.mvvm.services.k kVar = this.f70787l;
        return new c0(dishValueOfferKind, null, null, str, str2, z, textColor, Integer.valueOf(kVar.a(i2)), Integer.valueOf(kVar.a(dVarY.f82101d)), ((in.swiggy.android.repositories.saveablecontexts.f) this.n).Q().booleanValue());
    }

    public final void t(int i2, String str) {
        String str2;
        AnalyticsData analyticsData = this.f70779d;
        String screenName = analyticsData.getScreenName();
        if (this.o == BusinessLine.DigitalMenu) {
            String clickObjectName = analyticsData.getClickObjectName();
            if (clickObjectName == null) {
                clickObjectName = "click-item";
            }
            str2 = clickObjectName;
        } else {
            str2 = str;
        }
        MenuItem menuItem = this.v;
        this.b.d(this.b.s(screenName, str2, menuItem.mId, i2, g(str), h0.C(this.w, this.x, menuItem, this.f70788m, this.f70785j)));
    }
}
