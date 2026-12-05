package in.swiggy.android.widget.animated.carousel.compose.factory;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.exoplayer2.util.r;
import com.google.common.collect.ImmutableSet;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.c6;
import com.swiggy.gandalf.widgets.v2.Media;
import in.swiggy.android.accounts.components.ui.header.m;
import in.swiggy.android.commonapp.search.compose.result.o;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.referral.y;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.container.model.AnimationType;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedCarouselCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedCarouselCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.CarouselInfoItem;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.MealCollectionType;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.animated.carousel.compose.kit.k;
import in.swiggy.android.widget.animated.carousel.compose.kit.l;
import in.swiggy.android.widget.animated.carousel.compose.kit.n;
import in.swiggy.android.widget.animated.carousel.compose.kit.p;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.i2;
import in.swiggy.android.widget.compose.kit.k2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.theme.d f68845a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f68846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f68847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ICartServiceProvider f68848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f68849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b2 f68850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f68851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f68852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f68853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f68854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f68855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Set f68856m;
    public final dagger.a n;
    public final dagger.a o;
    public final i p;
    public final in.swiggy.android.tejas.feature.dynamicwidget.network.a q;
    public final dagger.a r;
    public final dagger.a s;
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.a t;
    public final IFeatureFlags u;
    public final in.swiggy.android.cappingsdk.b v;
    public final in.swiggy.android.dish.impl.a w;

    public f(in.swiggy.android.dynamicwidget.common.theme.d dVar, Context context, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.cartkit.interfaces.a aVar, ICartServiceProvider iCartServiceProvider, in.swiggy.android.analytics.interfaces.a aVar2, b2 b2Var, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, io.reactivex.internal.disposables.a aVar3, String str, ImmutableSet immutableSet, dagger.a aVar4, dagger.a aVar5, i iVar, in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar6, dagger.a aVar7, dagger.a aVar8, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar9, IFeatureFlags iFeatureFlags, in.swiggy.android.cappingsdk.b bVar3, in.swiggy.android.dish.impl.a aVar10) {
        context.getClass();
        cVar.getClass();
        aVar.getClass();
        iCartServiceProvider.getClass();
        aVar2.getClass();
        b2Var.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        bVar2.getClass();
        aVar3.getClass();
        str.getClass();
        immutableSet.getClass();
        aVar4.getClass();
        aVar5.getClass();
        iVar.getClass();
        aVar6.getClass();
        aVar7.getClass();
        aVar8.getClass();
        aVar9.getClass();
        iFeatureFlags.getClass();
        bVar3.getClass();
        this.f68845a = dVar;
        this.b = context;
        this.f68846c = cVar;
        this.f68847d = aVar;
        this.f68848e = iCartServiceProvider;
        this.f68849f = aVar2;
        this.f68850g = b2Var;
        this.f68851h = sharedPreferences;
        this.f68852i = bVar;
        this.f68853j = bVar2;
        this.f68854k = aVar3;
        this.f68855l = str;
        this.f68856m = immutableSet;
        this.n = aVar4;
        this.o = aVar5;
        this.p = iVar;
        this.q = aVar6;
        this.r = aVar7;
        this.s = aVar8;
        this.t = aVar9;
        this.u = iFeatureFlags;
        this.v = bVar3;
        this.w = aVar10;
    }

    public static void e(in.swiggy.android.widget.dynamic.widget.compose.factory.f fVar, ArrayList arrayList, ArrayList arrayList2) {
        e0 e0Var;
        c2 c2Var = (fVar == null || (e0Var = fVar.Z) == null) ? null : (c2) e0Var.f87960a.getValue();
        in.swiggy.android.widget.dynamic.widget.compose.kit.e eVar = c2Var instanceof in.swiggy.android.widget.dynamic.widget.compose.kit.e ? (in.swiggy.android.widget.dynamic.widget.compose.kit.e) c2Var : null;
        if (eVar == null) {
            return;
        }
        AccessibilityData accessibility = fVar.f71195a.getAccessibility();
        String altText = accessibility != null ? accessibility.getAltText() : null;
        if (altText == null) {
            altText = "";
        }
        arrayList.add(new k(eVar, altText));
        arrayList2.add(fVar);
    }

    public static h0 f(f fVar, AnimatedCarouselCardEntity animatedCarouselCardEntity, h hVar, x xVar, o oVar, b2 b2Var, m mVar) {
        ThemeType themeType = ThemeType.LIGHT;
        xVar.getClass();
        b2Var.getClass();
        themeType.getClass();
        return fVar.g(animatedCarouselCardEntity, hVar, xVar, b2Var, oVar, mVar, themeType);
    }

    public static p j(Padding padding) {
        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float left = padding != null ? padding.getLeft() : 0.0f;
        float top = padding != null ? padding.getTop() : 0.0f;
        float right = padding != null ? padding.getRight() : 0.0f;
        if (padding != null) {
            bottom = padding.getBottom();
        }
        return new p(left, top, right, bottom);
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(AnimatedCarouselCardEntity.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        AnimatedCarouselCardEntity animatedCarouselCardEntity = listingCardEntity instanceof AnimatedCarouselCardEntity ? (AnimatedCarouselCardEntity) listingCardEntity : null;
        if (animatedCarouselCardEntity == null) {
            return null;
        }
        return g(animatedCarouselCardEntity, hVar, null, this.f68850g, null, new defpackage.h(23), ThemeType.GOURMET_DARK);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0227  */
    /* JADX WARN: Code duplicated, block: B:126:0x023d  */
    /* JADX WARN: Code duplicated, block: B:130:0x025c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:294:0x070a  */
    /* JADX WARN: Code duplicated, block: B:341:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:343:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:348:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:350:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:362:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:372:0x0806  */
    /* JADX WARN: Code duplicated, block: B:378:0x081c  */
    /* JADX WARN: Code duplicated, block: B:381:0x0824  */
    /* JADX WARN: Code duplicated, block: B:383:0x082b  */
    /* JADX WARN: Code duplicated, block: B:386:0x0832  */
    /* JADX WARN: Code duplicated, block: B:387:0x0835  */
    /* JADX WARN: Code duplicated, block: B:389:0x0839  */
    /* JADX WARN: Code duplicated, block: B:391:0x0861  */
    /* JADX WARN: Code duplicated, block: B:392:0x0864  */
    /* JADX WARN: Code duplicated, block: B:394:0x086c  */
    /* JADX WARN: Code duplicated, block: B:475:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x0256 A[SYNTHETIC] */
    public final h0 g(AnimatedCarouselCardEntity animatedCarouselCardEntity, final h hVar, x xVar, b2 b2Var, o oVar, Function0 function0, ThemeType themeType) throws Throwable {
        float fFloatValue;
        float fFloatValue2;
        String strI;
        long j2;
        ContainerAnimation animationConfig;
        long j3;
        Long duration;
        long jLongValue;
        ContainerAnimation animationConfig2;
        long jLongValue2;
        long jIntValue;
        ContainerAnimation animationConfig3;
        int iIntValue;
        ContainerAnimation animationConfig4;
        AnimationType type;
        GridScrollDotIndicator gridScrollDotIndicator;
        boolean z;
        in.swiggy.android.widget.animated.carousel.compose.kit.o oVar2;
        e eVar;
        String textColor;
        String str;
        Integer frequencyCapping;
        AutoscrollConfig autoscrollConfig;
        Long startDelay;
        AutoscrollConfig autoscrollConfig2;
        AutoscrollConfig autoscrollConfig3;
        WidgetMargin margin;
        WidgetMargin margin2;
        ScrollBarStyling scrollPadding;
        ContainerStyle containerStyle;
        String backgroundAsset;
        WidgetTheme widgetTheme;
        ThemeInfo defaultMode;
        HeaderStyling headerStyling;
        ArrayList<in.swiggy.android.widget.dynamic.widget.compose.factory.f> arrayList;
        io.reactivex.disposables.a aVar;
        Object failure;
        Object failure2;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList2;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList3;
        AnimatedCarouselCardData animatedCarouselCardData;
        ArrayList arrayList4;
        int i5;
        String requestId;
        String str5;
        String str6;
        String strC;
        in.swiggy.android.widget.dynamic.widget.compose.factory.f fVarH;
        Map<String, String> extraData;
        String str7;
        Map<String, String> extraData2;
        Map<String, String> metaData;
        c6 c6Var;
        String str8;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3;
        boolean z2;
        boolean z3;
        Integer numP;
        boolean z4;
        ArrayList arrayList5;
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4;
        List discountInfosList;
        Object next;
        FavouriteItemStyle dimension;
        Dimension height;
        FavouriteItemStyle dimension2;
        Dimension width;
        f fVar = this;
        h hVar2 = hVar;
        String str9 = hVar2.f69878c;
        AnimatedCarouselCardData data = animatedCarouselCardEntity.getData();
        GridLayout layout = data.getLayout();
        ContainerStyleV2 style = data.getStyle();
        if (style == null || (dimension2 = style.getDimension()) == null || (width = dimension2.getWidth()) == null) {
            fFloatValue = 0.784f;
        } else {
            float value = width.getValue();
            Float fValueOf = Float.valueOf(value);
            if (value <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 0.784f;
            }
        }
        float f2 = fFloatValue;
        if (style == null || (dimension = style.getDimension()) == null || (height = dimension.getHeight()) == null) {
            fFloatValue2 = 1.6f;
        } else {
            float value2 = height.getValue();
            Float fValueOf2 = Float.valueOf(value2);
            if (value2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fValueOf2 = null;
            }
            if (fValueOf2 != null) {
                fFloatValue2 = fValueOf2.floatValue();
            } else {
                fFloatValue2 = 1.6f;
            }
        }
        float f3 = fFloatValue2;
        int iD = ((in.swiggy.android.commons.utils.contextservice.b) fVar.f68846c).b.d();
        int iB = kotlin.math.c.b(iD * f2);
        int iB2 = kotlin.math.c.b(iB * f3);
        String str10 = fVar.f68855l;
        String str11 = StringsKt.T(str10) ? str9 : str10;
        int i6 = hVar2.f69877a;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(Boolean.TRUE);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(p0.c());
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        Iterator<T> it = data.getInfo().iterator();
        int i7 = 0;
        String str12 = null;
        while (true) {
            if (it.hasNext()) {
                Object next2 = it.next();
                int i8 = i7 + 1;
                if (i7 < 0) {
                    a0.p();
                    throw null;
                }
                CarouselInfoItem carouselInfoItem = (CarouselInfoItem) next2;
                if (carouselInfoItem instanceof CarouselInfoItem.FoodBytes) {
                    ReelListingEntity reelEntity = ((CarouselInfoItem.FoodBytes) carouselInfoItem).getReelEntity();
                    reelEntity.setContextMetadata(animatedCarouselCardEntity.getContextMetadata());
                    int size = arrayList7.size();
                    arrayList7.add(reelEntity);
                    int i9 = iD;
                    in.swiggy.android.tejas.commons.feature.reels.d data2 = reelEntity.getData();
                    MenuItem menuItemG = data2.g();
                    int i10 = iB;
                    Restaurant restaurantJ = data2.j();
                    if (restaurantJ == null || (aggregatedDiscountInfoV4 = restaurantJ.mAggregatedDiscountInfoV4) == null || (discountInfosList = aggregatedDiscountInfoV4.getDiscountInfosList()) == null) {
                        str8 = str10;
                        aggregatedDiscountInfoV3 = null;
                    } else {
                        Iterator it2 = discountInfosList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                str8 = str10;
                                next = null;
                                break;
                            }
                            next = it2.next();
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV5 = (AggregatedDiscountInfoV3) next;
                            Iterator it3 = it2;
                            str8 = str10;
                            if (aggregatedDiscountInfoV5.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO && aggregatedDiscountInfoV5.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREEBIE && aggregatedDiscountInfoV5.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT && aggregatedDiscountInfoV5.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREE_DELIVERY) {
                                break;
                            }
                            it2 = it3;
                            str10 = str8;
                        }
                        aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) next;
                    }
                    String strJ = aggregatedDiscountInfoV3 != null ? in.swiggy.android.dodineoutwidgets.di.a.j(in.swiggy.android.dish.dishviewmodels.h0.R(restaurantJ, aggregatedDiscountInfoV3)) : null;
                    String str13 = strJ == null ? "" : strJ;
                    String strO = menuItemG != null ? menuItemG.mName : null;
                    if (strO == null) {
                        strO = "";
                    }
                    if (StringsKt.T(strO)) {
                        strO = data2.o();
                    }
                    String strM = data2.m();
                    if (StringsKt.T(strM)) {
                        strM = restaurantJ != null ? restaurantJ.mName : null;
                        if (strM == null) {
                            strM = "";
                        }
                    }
                    String strI2 = restaurantJ != null ? restaurantJ.averageRating : null;
                    if (strI2 == null) {
                        strI2 = "";
                    }
                    if (StringsKt.T(strI2)) {
                        strI2 = data2.i();
                    }
                    String strB = data2.b();
                    String str14 = str11;
                    if (StringsKt.T(strB)) {
                        strB = androidx.compose.ui.unit.a.i(size, data2.e(), "-");
                    }
                    String str15 = strB;
                    String strN = data2.n();
                    BusinessLine businessLine = BusinessLine.Food;
                    String strI3 = in.swiggy.android.commons.utils.contextservice.c.i(i10, iB2, 192, fVar.f68846c, businessLine, strN, false, true);
                    int i11 = iB2;
                    String strS = g.s(data2.q(), fVar.b, i11, i10, false, businessLine, false, 64);
                    i3 = i11;
                    i4 = i10;
                    String strD = data2.d();
                    String strH = menuItemG != null ? menuItemG.h() : null;
                    String str16 = strH == null ? "" : strH;
                    String strF = menuItemG != null ? menuItemG.f() : null;
                    String str17 = strF == null ? "" : strF;
                    if (menuItemG != null) {
                        z2 = true;
                        boolean z5 = menuItemG.u();
                        if (menuItemG == null && menuItemG.mIsVeg == z2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        numP = data2.p();
                        int i12 = Media.BytesVideoSource.BYTES_VIDEO_SOURCE_AI.INSTANCE.f26765a;
                        if (numP == null && numP.intValue() == i12) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List listJ = a0.j(strO, strM, strI2, data2.d());
                        arrayList5 = new ArrayList();
                        for (Object obj : listJ) {
                            if (!StringsKt.T((String) obj)) {
                                arrayList5.add(obj);
                            }
                        }
                        arrayList6.add(new l(new in.swiggy.android.widget.animated.carousel.compose.kit.a(str15, strI3, strS, strO, strM, strI2, strD, str16, str17, z5, str13, z3, z4, CollectionsKt.b0(arrayList5, ", ", null, null, null, 62))));
                        arrayList8.add(null);
                        hVar2 = hVar;
                        arrayList2 = arrayList7;
                        str2 = str9;
                        str3 = str8;
                        str4 = str14;
                        i2 = i9;
                        i5 = i6;
                        arrayList3 = arrayList6;
                        animatedCarouselCardData = data;
                        arrayList4 = arrayList8;
                    } else {
                        z2 = true;
                    }
                    if (menuItemG == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    numP = data2.p();
                    int i13 = Media.BytesVideoSource.BYTES_VIDEO_SOURCE_AI.INSTANCE.f26765a;
                    if (numP == null) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    List listJ2 = a0.j(strO, strM, strI2, data2.d());
                    arrayList5 = new ArrayList();
                    while (r2.hasNext()) {
                        if (!StringsKt.T((String) obj)) {
                            arrayList5.add(obj);
                        }
                    }
                    arrayList6.add(new l(new in.swiggy.android.widget.animated.carousel.compose.kit.a(str15, strI3, strS, strO, strM, strI2, strD, str16, str17, z5, str13, z3, z4, CollectionsKt.b0(arrayList5, ", ", null, null, null, 62))));
                    arrayList8.add(null);
                    hVar2 = hVar;
                    arrayList2 = arrayList7;
                    str2 = str9;
                    str3 = str8;
                    str4 = str14;
                    i2 = i9;
                    i5 = i6;
                    arrayList3 = arrayList6;
                    animatedCarouselCardData = data;
                    arrayList4 = arrayList8;
                } else {
                    i2 = iD;
                    String str18 = str10;
                    String str19 = str11;
                    int i14 = i6;
                    i3 = iB2;
                    i4 = iB;
                    if (carouselInfoItem instanceof CarouselInfoItem.DynamicWidget) {
                        CarouselInfoItem.DynamicWidget dynamicWidget = (CarouselInfoItem.DynamicWidget) carouselInfoItem;
                        DynamicCreativeConfig config = dynamicWidget.getConfig();
                        DynamicWidgetConfig dynamicWidgetConfig = dynamicWidget.getConfig().getDynamicWidgetConfig();
                        dynamicWidgetConfig.getClass();
                        m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerEntityType");
                        a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
                        String strM2 = (a1Var == null || (c6Var = a1Var.f25993d) == null) ? null : in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(c6Var);
                        FrequencyCapping frequencyCapping2 = dynamicWidget.getConfig().getFrequencyCapping();
                        boolean cappingEnabled = frequencyCapping2 != null ? frequencyCapping2.getCappingEnabled() : false;
                        DynamicWidgetConfig dynamicWidgetConfig2 = dynamicWidget.getConfig().getDynamicWidgetConfig();
                        dynamicWidgetConfig2.getClass();
                        m1 m1Var2 = dynamicWidgetConfig2.getTemplatingConfig().get("bannerId");
                        a1 a1Var2 = m1Var2 instanceof a1 ? (a1) m1Var2 : null;
                        String strM3 = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var2 != null ? a1Var2.f25993d : null);
                        str4 = str19;
                        String strA = coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(strM2, cappingEnabled, strM3 == null ? "" : strM3, str19, ""));
                        ArrayList arrayList9 = arrayList8;
                        EmptyList emptyList = EmptyList.f87280a;
                        hVar2 = hVar;
                        arrayList2 = arrayList7;
                        str2 = str9;
                        str3 = str18;
                        arrayList3 = arrayList6;
                        animatedCarouselCardData = data;
                        arrayList4 = arrayList9;
                        e(fVar.h(config, animatedCarouselCardEntity, hVar2, str4, i14, "", strA, i7, f2, f3, emptyList, emptyList), arrayList3, arrayList4);
                        i2 = i2;
                        i5 = i14;
                        fVar = this;
                    } else {
                        arrayList2 = arrayList7;
                        str2 = str9;
                        int i15 = i7;
                        str3 = str18;
                        str4 = str19;
                        arrayList3 = arrayList6;
                        animatedCarouselCardData = data;
                        arrayList4 = arrayList8;
                        if (carouselInfoItem instanceof CarouselInfoItem.Meal) {
                            if (str12 == null) {
                                str12 = ((CarouselInfoItem.Meal) carouselInfoItem).getEntity().getRestaurant().getData().mId;
                            }
                            MealEntity entity = ((CarouselInfoItem.Meal) carouselInfoItem).getEntity();
                            DynamicWidgetConfig dynamicWidgetConfig3 = entity.getDynamicWidgetConfig();
                            if (dynamicWidgetConfig3 == null) {
                                hVar2 = hVar;
                                fVarH = null;
                                i5 = i14;
                                fVar = this;
                            } else {
                                RequestContextMetadata contextMetadata = animatedCarouselCardEntity.getContextMetadata();
                                String str20 = (contextMetadata == null || (metaData = contextMetadata.getMetaData()) == null) ? null : metaData.get("collection_id");
                                if (str20 == null) {
                                    str20 = "";
                                }
                                RequestContextMetadata contextMetadata2 = animatedCarouselCardEntity.getContextMetadata();
                                String str21 = "null";
                                if (contextMetadata2 == null || (requestId = contextMetadata2.getRequestId()) == null) {
                                    requestId = "null";
                                }
                                MapBuilder mapBuilder = new MapBuilder();
                                AnalyticsData analyticsData = animatedCarouselCardEntity.getAnalyticsData();
                                if (analyticsData != null && (extraData2 = analyticsData.getExtraData()) != null) {
                                    mapBuilder.putAll(extraData2);
                                }
                                mapBuilder.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, animatedCarouselCardEntity.getWidgetId());
                                mapBuilder.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
                                HashMap map = hVar.f69881f;
                                if (map == null || (str5 = (String) map.get("filter_state")) == null) {
                                    str5 = "0";
                                }
                                mapBuilder.put("filter_state", str5);
                                if (map != null && (str7 = (String) map.get("filter_applied")) != null) {
                                    str21 = str7;
                                }
                                mapBuilder.put("filter_applied", str21);
                                if (map == null || (str6 = (String) map.get("veg_mode_state")) == null) {
                                    str6 = "VEG_MODE_TYPE_INVALID";
                                }
                                mapBuilder.put("veg_mode_state", str6);
                                String strP = androidx.camera.core.impl.utils.executor.i.p(MealCollectionType.IMMERSIVE_INLINE);
                                if (strP == null) {
                                    strP = "";
                                }
                                mapBuilder.put("meal_card_type", strP);
                                MapBuilder mapBuilderB = mapBuilder.b();
                                String strA2 = in.swiggy.android.widget.instamart.item.kit.marker.c.A(entity.getRestaurant().getData().mId, entity.getId());
                                if (StringsKt.T(str20)) {
                                    AnalyticsData analyticsData2 = entity.getAnalyticsData();
                                    strC = analyticsData2 != null ? analyticsData2.getContext() : null;
                                } else {
                                    in.swiggy.android.commons.utils.gson.c cVarC = in.swiggy.android.tejas.commons.utils.a.c();
                                    Pair pair = new Pair("collection_id", str20);
                                    GridHeaderData header = animatedCarouselCardEntity.getData().getHeader();
                                    String title = header != null ? header.getTitle() : null;
                                    if (title == null) {
                                        title = "";
                                    }
                                    Pair pair2 = new Pair("category_name", title);
                                    List<MenuItemV2Entity> dishes = entity.getDishes();
                                    ArrayList arrayList10 = new ArrayList();
                                    Iterator it4 = dishes.iterator();
                                    while (it4.hasNext()) {
                                        String str22 = ((MenuItemV2Entity) it4.next()).getData().getMenuItem().mId;
                                        Iterator it5 = it4;
                                        Long lS0 = str22 != null ? StringsKt.s0(10, str22) : null;
                                        if (lS0 != null) {
                                            arrayList10.add(lS0);
                                        }
                                        it4 = it5;
                                    }
                                    strC = cVarC.c(p0.g(pair, pair2, new Pair("constituent_items", arrayList10), new Pair("base_price", Float.valueOf(entity.getPrice() / 100.0f)), new Pair("final_price", Float.valueOf(entity.getFinalPrice() / 100.0f))));
                                }
                                MapBuilder mapBuilder2 = new MapBuilder();
                                AnalyticsData analyticsData3 = entity.getAnalyticsData();
                                if (analyticsData3 != null && (extraData = analyticsData3.getExtraData()) != null) {
                                    mapBuilder2.putAll(extraData);
                                }
                                mapBuilder2.putAll(mapBuilderB);
                                AnalyticsData analyticsData4 = new AnalyticsData(str4, strA2, strC, "impression-meal-item", "click-meal-item", null, null, mapBuilder2.b(), 96, null);
                                in.swiggy.android.composer.feature.remindNudge.d dVar = new in.swiggy.android.composer.feature.remindNudge.d(i15, i14, 1, this, analyticsData4);
                                fVar = this;
                                in.swiggy.android.widget.item.meals.g gVar = new in.swiggy.android.widget.item.meals.g(entity, new in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.b(hVar, animatedCarouselCardEntity, i14, 2), new AnimatedCarouselComposeWidgetFactory$createMealDynamicWidgetViewModel$pdpClickHandler$2(1, fVar.w, in.swiggy.android.dish.impl.a.class, "launchComboPdp", "launchComboPdp(Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;)V", 0), new s(dVar, 5));
                                IFeatureFlags iFeatureFlags = fVar.u;
                                final int i16 = 0;
                                final int i17 = 1;
                                List listJ3 = a0.j(new in.swiggy.android.widget.meals.compose.factory.g(entity, fVar.f68848e, true, dVar, in.swiggy.android.widget.instamart.item.kit.marker.c.s(iFeatureFlags), new Function1() { // from class: in.swiggy.android.widget.animated.carousel.compose.factory.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i18 = i16;
                                        h hVar3 = hVar;
                                        in.swiggy.android.widget.meals.compose.kit.b bVar = (in.swiggy.android.widget.meals.compose.kit.b) obj2;
                                        switch (i18) {
                                            case 0:
                                                bVar.getClass();
                                                hVar3.p.invoke(new in.swiggy.android.widget.meals.compose.kit.a(bVar));
                                                break;
                                            default:
                                                bVar.getClass();
                                                hVar3.p.invoke(new in.swiggy.android.widget.meals.compose.kit.a(bVar));
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                }), new in.swiggy.android.widget.meals.compose.factory.g(entity, fVar.f68848e, false, dVar, in.swiggy.android.widget.instamart.item.kit.marker.c.s(iFeatureFlags), new Function1() { // from class: in.swiggy.android.widget.animated.carousel.compose.factory.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i18 = i17;
                                        h hVar3 = hVar;
                                        in.swiggy.android.widget.meals.compose.kit.b bVar = (in.swiggy.android.widget.meals.compose.kit.b) obj2;
                                        switch (i18) {
                                            case 0:
                                                bVar.getClass();
                                                hVar3.p.invoke(new in.swiggy.android.widget.meals.compose.kit.a(bVar));
                                                break;
                                            default:
                                                bVar.getClass();
                                                hVar3.p.invoke(new in.swiggy.android.widget.meals.compose.kit.a(bVar));
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                }));
                                DynamicCreativeConfig dynamicCreativeConfig = new DynamicCreativeConfig(dynamicWidgetConfig3, new CTA(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null), analyticsData4, false, null, false, null, null, 248, null);
                                String widgetId = animatedCarouselCardEntity.getWidgetId();
                                String context = analyticsData4.getContext();
                                String str23 = context != null ? context : "";
                                hVar2 = hVar;
                                str4 = str4;
                                i5 = i14;
                                fVarH = fVar.h(dynamicCreativeConfig, animatedCarouselCardEntity, hVar2, str4, i5, widgetId, str23, i15, f2, f3, z.c(gVar), listJ3);
                            }
                            e(fVarH, arrayList3, arrayList4);
                        } else {
                            hVar2 = hVar;
                            i2 = i2;
                            i5 = i14;
                            fVar = this;
                            if (carouselInfoItem != null) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                        }
                    }
                }
                i6 = i5;
                arrayList6 = arrayList3;
                arrayList8 = arrayList4;
                iD = i2;
                iB = i4;
                i7 = i8;
                data = animatedCarouselCardData;
                iB2 = i3;
                str9 = str2;
                arrayList7 = arrayList2;
                str11 = str4;
                str10 = str3;
            } else {
                int i18 = iD;
                String str24 = str10;
                ArrayList arrayList11 = arrayList7;
                String str25 = str9;
                AnimatedCarouselCardData animatedCarouselCardData2 = data;
                b bVar = null;
                ArrayList arrayList12 = arrayList6;
                ArrayList arrayList13 = arrayList8;
                if (arrayList12.isEmpty()) {
                    eVar = null;
                } else {
                    GridHeaderData header2 = animatedCarouselCardData2.getHeader();
                    Padding padding = (header2 == null || (headerStyling = header2.getHeaderStyling()) == null) ? null : headerStyling.getPadding();
                    GridScrollDotIndicator scrollDotIndicator = layout != null ? layout.getScrollDotIndicator() : null;
                    ThemeColorMode themeColorMode = ((layout == null || (widgetTheme = layout.getWidgetTheme()) == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK ? ThemeColorMode.GourmetDark : ThemeColorMode.Light;
                    String widgetId2 = animatedCarouselCardEntity.getWidgetId();
                    if (StringsKt.T(widgetId2)) {
                        widgetId2 = "animated-carousel";
                    }
                    GridHeaderData header3 = animatedCarouselCardData2.getHeader();
                    String title2 = header3 != null ? header3.getTitle() : null;
                    if (title2 == null) {
                        title2 = "";
                    }
                    GridHeaderData header4 = animatedCarouselCardData2.getHeader();
                    String subtitle = header4 != null ? header4.getSubtitle() : null;
                    if (subtitle == null) {
                        subtitle = "";
                    }
                    if (layout == null || (backgroundAsset = layout.getBackgroundAsset()) == null) {
                        strI = null;
                    } else {
                        String str26 = !StringsKt.T(backgroundAsset) ? backgroundAsset : null;
                        if (str26 != null) {
                            strI = in.swiggy.android.commons.utils.contextservice.c.i(i18, 0, 192, fVar.f68846c, BusinessLine.Food, str26, false, false);
                        } else {
                            strI = null;
                        }
                    }
                    p pVarJ = j(padding);
                    p pVarJ2 = j(layout != null ? layout.getWidgetPadding() : null);
                    p pVarJ3 = j((layout == null || (containerStyle = layout.getContainerStyle()) == null) ? null : containerStyle.getContainerPadding());
                    p pVarJ4 = j((scrollDotIndicator == null || (scrollPadding = scrollDotIndicator.getScrollPadding()) == null) ? null : scrollPadding.getPadding());
                    float top = (style == null || (margin2 = style.getMargin()) == null) ? 0.0f : margin2.getTop();
                    float bottom = (style == null || (margin = style.getMargin()) == null) ? 0.0f : margin.getBottom();
                    if (layout != null && (autoscrollConfig3 = layout.getAutoscrollConfig()) != null) {
                        boolean z6 = autoscrollConfig3.isEnabled();
                        if (layout != null || (autoscrollConfig2 = layout.getAutoscrollConfig()) == null) {
                            j2 = 0;
                            animationConfig = animatedCarouselCardData2.getAnimationConfig();
                            if (animationConfig != null && (duration = animationConfig.getDuration()) != null) {
                                if (duration.longValue() <= 0) {
                                    duration = null;
                                }
                                if (duration != null) {
                                    jLongValue = duration.longValue();
                                    j3 = jLongValue * 1000;
                                }
                            }
                            j3 = 5000;
                        } else {
                            int durationInSec = autoscrollConfig2.getDurationInSec();
                            Integer numValueOf = durationInSec > 0 ? Integer.valueOf(durationInSec) : null;
                            if (numValueOf != null) {
                                j2 = 0;
                                jLongValue = numValueOf.intValue();
                            } else {
                                j2 = 0;
                                animationConfig = animatedCarouselCardData2.getAnimationConfig();
                                if (animationConfig != null) {
                                    if (duration.longValue() <= 0) {
                                        duration = null;
                                    }
                                    if (duration != null) {
                                        jLongValue = duration.longValue();
                                    }
                                }
                                j3 = 5000;
                            }
                            j3 = jLongValue * 1000;
                        }
                        animationConfig2 = animatedCarouselCardData2.getAnimationConfig();
                        if (animationConfig2 != null || (startDelay = animationConfig2.getStartDelay()) == null) {
                            jLongValue2 = j2;
                        } else {
                            if (startDelay.longValue() <= j2) {
                                startDelay = null;
                            }
                            if (startDelay != null) {
                                jLongValue2 = startDelay.longValue() * 1000;
                            } else {
                                jLongValue2 = j2;
                            }
                        }
                        if (layout != null || (autoscrollConfig = layout.getAutoscrollConfig()) == null) {
                            jIntValue = j2;
                        } else {
                            int resetDurationInSec = autoscrollConfig.getResetDurationInSec();
                            Integer numValueOf2 = resetDurationInSec > 0 ? Integer.valueOf(resetDurationInSec) : null;
                            if (numValueOf2 != null) {
                                jIntValue = ((long) numValueOf2.intValue()) * 1000;
                            } else {
                                jIntValue = j2;
                            }
                        }
                        animationConfig3 = animatedCarouselCardData2.getAnimationConfig();
                        if (animationConfig3 != null || (frequencyCapping = animationConfig3.getFrequencyCapping()) == null) {
                            iIntValue = 0;
                        } else {
                            iIntValue = frequencyCapping.intValue();
                        }
                        animationConfig4 = animatedCarouselCardData2.getAnimationConfig();
                        if (animationConfig4 != null) {
                            type = animationConfig4.getType();
                        } else {
                            type = null;
                        }
                        gridScrollDotIndicator = scrollDotIndicator;
                        if (type == AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (gridScrollDotIndicator != null) {
                            float activeHeight = gridScrollDotIndicator.getActiveHeight();
                            float inactiveMediumHeight = gridScrollDotIndicator.getInactiveMediumHeight();
                            float inactiveSmallHeight = gridScrollDotIndicator.getInactiveSmallHeight();
                            float dotSpacing = gridScrollDotIndicator.getDotSpacing();
                            int windowSize = gridScrollDotIndicator.getWindowSize();
                            boolean showCount = gridScrollDotIndicator.getShowCount();
                            String activeColor = gridScrollDotIndicator.getActiveColor();
                            String inactiveColor = gridScrollDotIndicator.getInactiveColor();
                            textColor = gridScrollDotIndicator.getTextColor();
                            if (textColor == null) {
                                str = "";
                            } else {
                                str = textColor;
                            }
                            oVar2 = new in.swiggy.android.widget.animated.carousel.compose.kit.o(activeHeight, inactiveMediumHeight, inactiveSmallHeight, dotSpacing, windowSize, showCount, activeColor, inactiveColor, str);
                        } else {
                            oVar2 = null;
                        }
                        eVar = new e(new n(widgetId2, title2, subtitle, strI, arrayList12, pVarJ, pVarJ2, pVarJ3, pVarJ4, f2, f3, top, bottom, z6, j3, jLongValue2, jIntValue, iIntValue, z, oVar2, themeColorMode, q0VarA, q0VarA2, q0VarA3), arrayList11, arrayList13, str12, q0VarA, q0VarA2, q0VarA3);
                    }
                    if (layout != null) {
                        j2 = 0;
                        animationConfig = animatedCarouselCardData2.getAnimationConfig();
                        if (animationConfig != null) {
                            if (duration.longValue() <= 0) {
                                duration = null;
                            }
                            if (duration != null) {
                                jLongValue = duration.longValue();
                                j3 = jLongValue * 1000;
                            }
                        }
                        j3 = 5000;
                    } else {
                        j2 = 0;
                        animationConfig = animatedCarouselCardData2.getAnimationConfig();
                        if (animationConfig != null) {
                            if (duration.longValue() <= 0) {
                                duration = null;
                            }
                            if (duration != null) {
                                jLongValue = duration.longValue();
                                j3 = jLongValue * 1000;
                            }
                        }
                        j3 = 5000;
                    }
                    animationConfig2 = animatedCarouselCardData2.getAnimationConfig();
                    if (animationConfig2 != null) {
                        jLongValue2 = j2;
                    } else {
                        jLongValue2 = j2;
                    }
                    if (layout != null) {
                        jIntValue = j2;
                    } else {
                        jIntValue = j2;
                    }
                    animationConfig3 = animatedCarouselCardData2.getAnimationConfig();
                    if (animationConfig3 != null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = 0;
                    }
                    animationConfig4 = animatedCarouselCardData2.getAnimationConfig();
                    if (animationConfig4 != null) {
                        type = animationConfig4.getType();
                    } else {
                        type = null;
                    }
                    gridScrollDotIndicator = scrollDotIndicator;
                    if (type == AnimationType.ANIMATION_TYPE_ENTRY_SLIDE_RIGHT_LEFT) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (gridScrollDotIndicator != null) {
                        float activeHeight2 = gridScrollDotIndicator.getActiveHeight();
                        float inactiveMediumHeight2 = gridScrollDotIndicator.getInactiveMediumHeight();
                        float inactiveSmallHeight2 = gridScrollDotIndicator.getInactiveSmallHeight();
                        float dotSpacing2 = gridScrollDotIndicator.getDotSpacing();
                        int windowSize2 = gridScrollDotIndicator.getWindowSize();
                        boolean showCount2 = gridScrollDotIndicator.getShowCount();
                        String activeColor2 = gridScrollDotIndicator.getActiveColor();
                        String inactiveColor2 = gridScrollDotIndicator.getInactiveColor();
                        textColor = gridScrollDotIndicator.getTextColor();
                        if (textColor == null) {
                            str = "";
                        } else {
                            str = textColor;
                        }
                        oVar2 = new in.swiggy.android.widget.animated.carousel.compose.kit.o(activeHeight2, inactiveMediumHeight2, inactiveSmallHeight2, dotSpacing2, windowSize2, showCount2, activeColor2, inactiveColor2, str);
                    } else {
                        oVar2 = null;
                    }
                    eVar = new e(new n(widgetId2, title2, subtitle, strI, arrayList12, pVarJ, pVarJ2, pVarJ3, pVarJ4, f2, f3, top, bottom, z6, j3, jLongValue2, jIntValue, iIntValue, z, oVar2, themeColorMode, q0VarA, q0VarA2, q0VarA3), arrayList11, arrayList13, str12, q0VarA, q0VarA2, q0VarA3);
                }
                if (eVar == null) {
                    return null;
                }
                ArrayList arrayList14 = eVar.f68840c;
                io.reactivex.disposables.a aVar2 = new io.reactivex.disposables.a();
                try {
                    fVar.f68854k.b(aVar2);
                    arrayList = arrayList14;
                    try {
                        b bVar2 = new b(eVar.f68839a, animatedCarouselCardEntity, eVar.b, arrayList, hVar2.f69877a, StringsKt.T(str25) ? str24 : str25, hVar2.f69881f, hVar2.f69882g, fVar.f68847d, new c(fVar, eVar), fVar.f68849f, b2Var, fVar.f68851h, fVar.f68852i, fVar.f68853j, eVar.f68842e, eVar.f68843f, eVar.f68844g, aVar2, fVar.f68856m, xVar, oVar, function0, themeType);
                        aVar = aVar2;
                        try {
                            bVar2.init();
                            e0 e0Var = bVar2.y;
                            b bVar3 = bVar2;
                            try {
                                AnimatedCarouselComposeWidgetFactory$createOwnedItemSlot$2 animatedCarouselComposeWidgetFactory$createOwnedItemSlot$2 = new AnimatedCarouselComposeWidgetFactory$createOwnedItemSlot$2(1, bVar3, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
                                bVar3 = bVar2;
                                return new h0(e0Var, animatedCarouselComposeWidgetFactory$createOwnedItemSlot$2, new AnimatedCarouselComposeWidgetFactory$createOwnedItemSlot$3(0, bVar3, b.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, new y(20, bVar2, fVar, aVar), null, null, null, 61432);
                            } catch (Throwable th) {
                                th = th;
                                bVar2 = bVar3;
                                bVar = bVar2;
                                Throwable th2 = th;
                                try {
                                    kotlin.k kVar = Result.b;
                                    if (bVar != null) {
                                        bVar.a();
                                    } else {
                                        for (in.swiggy.android.widget.dynamic.widget.compose.factory.f fVar2 : arrayList) {
                                            if (fVar2 != null) {
                                                fVar2.a();
                                            }
                                        }
                                    }
                                    failure = Unit.f87273a;
                                } catch (Throwable th3) {
                                    kotlin.k kVar2 = Result.b;
                                    failure = new Result.Failure(th3);
                                }
                                Throwable thA = Result.a(failure);
                                if (thA != null) {
                                    th2.addSuppressed(thA);
                                }
                                try {
                                    fVar.i(aVar);
                                    failure2 = Unit.f87273a;
                                } catch (Throwable th4) {
                                    kotlin.k kVar3 = Result.b;
                                    failure2 = new Result.Failure(th4);
                                }
                                Throwable thA2 = Result.a(failure2);
                                if (thA2 == null) {
                                    throw th2;
                                }
                                th2.addSuppressed(thA2);
                                throw th2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        aVar = aVar2;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    arrayList = arrayList14;
                    aVar = aVar2;
                }
            }
        }
    }

    public final in.swiggy.android.widget.dynamic.widget.compose.factory.f h(DynamicCreativeConfig dynamicCreativeConfig, AnimatedCarouselCardEntity animatedCarouselCardEntity, h hVar, String str, int i2, String str2, String str3, int i3, float f2, float f3, List list, List list2) {
        ThemeType themeType;
        String requestId;
        boolean z = hVar.f69879d;
        ThemeCategories themeCategories = hVar.r;
        BusinessLine businessLine = hVar.f69886k;
        themeCategories.getClass();
        businessLine.getClass();
        if (themeCategories == ThemeCategories.THEME_GOURMET) {
            themeType = ThemeType.GOURMET_DARK;
        } else if (themeCategories == ThemeCategories.THEME_DINEOUT_DARK) {
            themeType = ThemeType.DINEOUT_DARK;
        } else if (businessLine == BusinessLine.Dineout) {
            themeType = z ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
        } else if (z) {
            themeType = ThemeType.DARK;
        } else {
            if (z) {
                androidx.work.impl.model.p.j();
                return null;
            }
            themeType = ThemeType.LIGHT;
        }
        in.swiggy.android.dynamicwidget.common.theme.b bVarB = this.f68845a.b(themeType);
        r rVar = bVarB.f47581a;
        SystemTheme systemTheme = bVarB.b;
        String strG = androidx.compose.ui.unit.a.g();
        RequestContextMetadata contextMetadata = animatedCarouselCardEntity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        String str4 = requestId;
        BusinessLine businessLine2 = BusinessLine.Food;
        Function0 function0 = hVar.f69882g;
        k2 k2Var = new k2(f2);
        i2 i2Var = new i2(f3);
        Object obj = this.r.get();
        obj.getClass();
        in.swiggy.android.widget.dynamic.widget.compose.factory.a aVar = (in.swiggy.android.widget.dynamic.widget.compose.factory.a) obj;
        Object obj2 = this.s.get();
        obj2.getClass();
        return new in.swiggy.android.widget.dynamic.widget.compose.factory.f(dynamicCreativeConfig, this.n, this.o, this.p, this.q, this.t, this.u, str2, str, str3, i2, i3, this.f68853j, strG, str4, null, businessLine2, 1, 1, null, null, false, function0, this.f68849f, k2Var, i2Var, this.f68850g, this.v, aVar, (in.swiggy.android.widget.dynamic.widget.compose.factory.b) obj2, list2, list, null, rVar, systemTheme, 0, 3);
    }

    public final void i(io.reactivex.disposables.a aVar) {
        try {
            this.f68854k.c(aVar);
        } finally {
            aVar.dispose();
        }
    }
}
