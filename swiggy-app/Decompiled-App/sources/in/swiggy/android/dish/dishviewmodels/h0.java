package in.swiggy.android.dish.dishviewmodels;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.r1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.y2;
import androidx.compose.foundation.lazy.l;
import androidx.compose.material.w4;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.text.b1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.payuanalytics.analytics.factory.AnalyticsFactory;
import com.payu.payuanalytics.analytics.model.AnalyticsConfig;
import com.payu.payuanalytics.analytics.model.AnalyticsType;
import com.payu.payuanalytics.analytics.model.ClevertapAnalytics;
import com.payu.threeDS2.constants.LoggingConstants;
import com.swiggy.assure.v1.x0;
import com.swiggy.tns.duplix.v1.CloningSignals;
import in.swiggy.android.commonapp.databinding.c3;
import in.swiggy.android.commonapp.databinding.s0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.instamart_base.product.CartConstraintsInfo;
import in.swiggy.android.instamart_base.product.Dimension;
import in.swiggy.android.instamart_base.product.EmiInfo;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.HealthTag;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.OBDCalloutInfo;
import in.swiggy.android.instamart_base.product.Offer;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.PrintAttributes;
import in.swiggy.android.instamart_base.product.RxTag;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.SlotInfo;
import in.swiggy.android.instamart_base.product.StealDealInfo;
import in.swiggy.android.instamart_base.product.SwitchStyleAttributes;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.product.VariationStyleAttributes;
import in.swiggy.android.instamart_base.product.Weight;
import in.swiggy.android.instamart_base.utils.VegClassifier;
import in.swiggy.android.nux.utils.FraudDetectionUtils$ClonedAppStrings;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.freedel.DiscountCalloutInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.enums.SecondaryHeaderType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.OfferComm;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartFlashSalePriceDetails;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCartAllowedQty;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemDimension;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemPrice;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemVariation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartPrintAttributes;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartVariationIcon;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartVariationTags;
import in.swiggy.android.widget.collection.masthead.compose.kit.CollectionMastheadDisplayType;
import in.swiggy.android.widget.rig.compose.f1;
import in.swiggy.android.widget.widget.grid.dynamic.fliptext.compose.DynamicFlipTextAlignment;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import in.swiggy.dls.componentkit.overlay.OverlayGradient;
import in.swiggy.dls.im.componentkit.items.ItemBadgeType;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.v2.compose.factory.j f43564a = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(4);
    public static ClevertapAnalytics b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f43565c;

    public static final in.swiggy.dls.componentkit.srp.d A(String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        if (!z3) {
            return new in.swiggy.dls.componentkit.srp.d(z2 ? in.swiggy.android.dlsutils.e.f("secondary_one_blck", "button_background_primary") : in.swiggy.android.dlsutils.e.f("color_primary", "button_background_primary"), z2 ? in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color_blck : in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color, z2 ? in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color_blck : in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color, z2 ? TextColor.COLOR_SECONDARY_ONE_BLCK : TextColor.COLOR_PRIMARY, str, str2, str3, z);
        }
        TextColor textColor = z2 ? TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE : TextColor.COLOR_PRIMARY;
        int iF = z2 ? in.swiggy.android.dlsutils.e.f("text_color_highest_emphasis_inverse", "button_background_primary") : in.swiggy.android.dlsutils.e.f("color_primary", "button_background_primary");
        int i2 = in.swiggy.dls.componentkit.d.dls_ck_transparent;
        return new in.swiggy.dls.componentkit.srp.d(iF, i2, i2, textColor, str, str2, str3, z);
    }

    public static final int B(CharSequence charSequence, String str) {
        int i2;
        int length;
        CharSequence charSequence2;
        CharSequence charSequence3;
        int length2 = str.length();
        int length3 = charSequence.length();
        if (length2 == 0) {
            return length3;
        }
        if (length3 == 0) {
            return length2;
        }
        if (length2 > length3) {
            length = str.length();
            i2 = length3;
            charSequence3 = charSequence;
            charSequence2 = str;
        } else {
            i2 = length2;
            length = length3;
            charSequence2 = charSequence;
            charSequence3 = str;
        }
        int[] iArr = new int[i2 + 1];
        int i3 = 0;
        for (int i4 = 0; i4 <= i2; i4++) {
            iArr[i4] = i4;
        }
        int i5 = 1;
        int i6 = 1;
        while (i6 <= length) {
            int i7 = iArr[i3];
            char cCharAt = charSequence2.charAt(i6 - 1);
            iArr[i3] = i6;
            int i8 = i5;
            while (i8 <= i2) {
                int i9 = iArr[i8];
                int i10 = i8 - 1;
                iArr[i8] = (int) Math.min(Math.min(iArr[i10] + i5, iArr[i8] + i5), i7 + (charSequence3.charAt(i10) == cCharAt ? i3 : i5));
                i8++;
                i7 = i9;
                i3 = 0;
                i5 = 1;
            }
            i6++;
            i3 = 0;
            i5 = 1;
        }
        return iArr[i2];
    }

    public static final Map C(Restaurant restaurant, Map map, MenuItem menuItem, ICartService iCartService, IFeatureFlags iFeatureFlags) {
        LinkedHashMap linkedHashMap;
        restaurant.getClass();
        menuItem.getClass();
        iCartService.getClass();
        iFeatureFlags.getClass();
        boolean zE0 = e0(menuItem, restaurant);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        if (zE0) {
            boolean zU = u(restaurant, iCartService, iFeatureFlags);
            String strK = menuItem.k();
            strK.getClass();
            String strValueOf = String.valueOf(zU);
            strValueOf.getClass();
            if (map == null) {
                linkedHashMap = null;
            } else {
                linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put("extra_offer_price", strK);
                linkedHashMap.put("is_extra_offer_unlocked", strValueOf);
            }
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            ref$ObjectRef.f87429a = linkedHashMap;
        }
        MenuItemOfferCategory menuItemOfferCategory = menuItem.offerCategory;
        in.swiggy.android.discovery.b.D(menuItemOfferCategory != null ? menuItemOfferCategory.name() : null, new androidx.navigation.p0(6, ref$ObjectRef, menuItem));
        Map map2 = (Map) ref$ObjectRef.f87429a;
        return map2 == null ? new LinkedHashMap() : map2;
    }

    public static final LinkedHashMap D(Restaurant restaurant, LinkedHashMap linkedHashMap, MenuComboItem menuComboItem, ICartService iCartService, IFeatureFlags iFeatureFlags) {
        restaurant.getClass();
        menuComboItem.getClass();
        iCartService.getClass();
        iFeatureFlags.getClass();
        boolean zD0 = d0(restaurant, menuComboItem.isComboPotentialDiscountedPriceCorrect());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        if (!zD0) {
            return linkedHashMap2;
        }
        boolean zU = u(restaurant, iCartService, iFeatureFlags);
        Double comboPotentialDiscountPrice = menuComboItem.getComboPotentialDiscountPrice();
        String strValueOf = comboPotentialDiscountPrice != null ? String.valueOf(comboPotentialDiscountPrice.doubleValue()) : null;
        if (strValueOf == null) {
            strValueOf = "";
        }
        String strValueOf2 = String.valueOf(zU);
        strValueOf2.getClass();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap);
        linkedHashMap3.put("extra_offer_price", strValueOf);
        linkedHashMap3.put("is_extra_offer_unlocked", strValueOf2);
        return linkedHashMap3;
    }

    public static final LinkedHashMap E(Restaurant restaurant, LinkedHashMap linkedHashMap, MenuItem menuItem, ICartService iCartService, IFeatureFlags iFeatureFlags) {
        restaurant.getClass();
        menuItem.getClass();
        iCartService.getClass();
        iFeatureFlags.getClass();
        boolean zU = u(restaurant, iCartService, iFeatureFlags);
        String strK = menuItem.k();
        strK.getClass();
        String strValueOf = String.valueOf(zU);
        strValueOf.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("extra_offer_price", strK);
        linkedHashMap2.put("is_extra_offer_unlocked", strValueOf);
        return linkedHashMap2;
    }

    public static final String F(Restaurant restaurant) {
        List discountInfosList;
        Object next;
        restaurant.getClass();
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        if (aggregatedDiscountInfoV4 != null && (discountInfosList = aggregatedDiscountInfoV4.getDiscountInfosList()) != null) {
            Iterator it = discountInfosList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AggregatedDiscountInfoV3) next).getSecondaryHeaderType() != SecondaryHeaderType.SECONDARY_HEADER_TYPE_EO_OFFER);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) next;
            if (aggregatedDiscountInfoV3 != null) {
                return aggregatedDiscountInfoV3.getFooterText();
            }
        }
        return null;
    }

    public static final in.swiggy.dls.componentkit.restaurantlist.datamodels.j G(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return new in.swiggy.dls.componentkit.restaurantlist.datamodels.j(str);
    }

    public static final String H(Restaurant restaurant) {
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4;
        List<AggregatedDiscountInfoV3> discountInfosList;
        if (restaurant == null || (aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4) == null || (discountInfosList = aggregatedDiscountInfoV4.getDiscountInfosList()) == null) {
            return null;
        }
        while (true) {
            String message = null;
            for (AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 : discountInfosList) {
                if (aggregatedDiscountInfoV3.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO && aggregatedDiscountInfoV3.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREEBIE && aggregatedDiscountInfoV3.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT) {
                    if (aggregatedDiscountInfoV3.getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_FREE_DELIVERY) {
                        DiscountCalloutInfo discountCalloutInfo = aggregatedDiscountInfoV3.getDiscountCalloutInfo();
                        if (discountCalloutInfo != null) {
                            return discountCalloutInfo.getMessage();
                        }
                        return null;
                    }
                    DiscountCalloutInfo discountCalloutInfo2 = aggregatedDiscountInfoV3.getDiscountCalloutInfo();
                    if (discountCalloutInfo2 != null) {
                        message = discountCalloutInfo2.getMessage();
                    }
                }
            }
            return message;
        }
    }

    public static final String I(Restaurant restaurant) {
        List discountInfosList;
        Object next;
        DiscountCalloutInfo discountCalloutInfo;
        restaurant.getClass();
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        if (aggregatedDiscountInfoV4 != null && (discountInfosList = aggregatedDiscountInfoV4.getDiscountInfosList()) != null) {
            Iterator it = discountInfosList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AggregatedDiscountInfoV3) next).getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) next;
            if (aggregatedDiscountInfoV3 != null && (discountCalloutInfo = aggregatedDiscountInfoV3.getDiscountCalloutInfo()) != null) {
                return discountCalloutInfo.getMessage();
            }
        }
        return null;
    }

    public static final in.swiggy.dls.componentkit.restaurantcard.datamodel.g J(Restaurant restaurant, AggregatedDiscountInfoV3 aggregatedDiscountInfoV3, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar) {
        restaurant.getClass();
        jVar.getClass();
        iVar.getClass();
        if (aggregatedDiscountInfoV3 == null) {
            return null;
        }
        String strR = R(restaurant, aggregatedDiscountInfoV3);
        String logoImageId = aggregatedDiscountInfoV3.getLogoImageId();
        if (logoImageId == null) {
            logoImageId = "";
        }
        if (StringsKt.T(strR)) {
            return null;
        }
        return K(logoImageId, in.swiggy.android.dodineoutwidgets.di.a.j(strR), Q(restaurant), jVar, iVar);
    }

    public static final in.swiggy.dls.componentkit.restaurantcard.datamodel.g K(String str, String str2, int i2, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar) {
        return new in.swiggy.dls.componentkit.restaurantcard.datamodel.g(new in.swiggy.android.dls.imageloading.e(str, in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, true, 495), in.swiggy.android.commonsui.utils.dls.i.c(iVar, i2, false, null, false, 30)), str2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String L(Restaurant restaurant, boolean z, boolean z2, boolean z3) {
        String footerText;
        List discountInfosList;
        Object next;
        DiscountCalloutInfo discountCalloutInfo;
        List discountInfosList2;
        String footerText2;
        List discountInfosList3;
        Object next2;
        restaurant.getClass();
        Object[] objArr = T(restaurant) && z2 && z;
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        String message = null;
        Object obj = null;
        message = null;
        message = null;
        message = null;
        if (aggregatedDiscountInfoV4 == null || (discountInfosList3 = aggregatedDiscountInfoV4.getDiscountInfosList()) == null) {
            footerText = null;
        } else {
            Iterator it = discountInfosList3.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (((AggregatedDiscountInfoV3) next2).getSecondaryHeaderType() != SecondaryHeaderType.SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) next2;
            if (aggregatedDiscountInfoV3 != null) {
                footerText = aggregatedDiscountInfoV3.getFooterText();
            } else {
                footerText = null;
            }
        }
        Object[] objArr2 = footerText == null || StringsKt.T(footerText);
        String strF = F(restaurant);
        Object[] objArr3 = strF == null || StringsKt.T(strF);
        String strI = I(restaurant);
        if (!(strI == null || StringsKt.T(strI)) && z3) {
            String strI2 = I(restaurant);
            return strI2 == null ? "" : strI2;
        }
        if (objArr2 != true) {
            AggregatedDiscountInfoV4 aggregatedDiscountInfoV5 = restaurant.mAggregatedDiscountInfoV4;
            if (aggregatedDiscountInfoV5 == null || (discountInfosList2 = aggregatedDiscountInfoV5.getDiscountInfosList()) == null) {
                return "";
            }
            for (Object obj2 : discountInfosList2) {
                if (((AggregatedDiscountInfoV3) obj2).getSecondaryHeaderType() == SecondaryHeaderType.SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER) {
                    obj = obj2;
                    break;
                }
            }
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV6 = (AggregatedDiscountInfoV3) obj;
            return (aggregatedDiscountInfoV6 == null || (footerText2 = aggregatedDiscountInfoV6.getFooterText()) == null) ? "" : footerText2;
        }
        if (objArr3 != true) {
            String strF2 = F(restaurant);
            return strF2 == null ? "" : strF2;
        }
        if (objArr != true) {
            return "";
        }
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV7 = restaurant.mAggregatedDiscountInfoV4;
        if (aggregatedDiscountInfoV7 != null && (discountInfosList = aggregatedDiscountInfoV7.getDiscountInfosList()) != null) {
            Iterator it2 = discountInfosList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((AggregatedDiscountInfoV3) next).getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV8 = (AggregatedDiscountInfoV3) next;
            if (aggregatedDiscountInfoV8 != null && (discountCalloutInfo = aggregatedDiscountInfoV8.getDiscountCalloutInfo()) != null) {
                message = discountCalloutInfo.getMessage();
            }
        }
        return message == null ? "" : message;
    }

    public static final OfferType M(Restaurant restaurant, boolean z, boolean z2) {
        List discountInfosList;
        Object next;
        restaurant.getClass();
        boolean z3 = T(restaurant) && z;
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        String footerText = null;
        if (aggregatedDiscountInfoV4 != null && (discountInfosList = aggregatedDiscountInfoV4.getDiscountInfosList()) != null) {
            Iterator it = discountInfosList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AggregatedDiscountInfoV3) next).getSecondaryHeaderType() != SecondaryHeaderType.SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) next;
            if (aggregatedDiscountInfoV3 != null) {
                footerText = aggregatedDiscountInfoV3.getFooterText();
            }
        }
        boolean z4 = footerText == null || StringsKt.T(footerText);
        String strF = F(restaurant);
        boolean z5 = strF == null || StringsKt.T(strF);
        String strI = I(restaurant);
        if (!(strI == null || StringsKt.T(strI)) && z2) {
            return OfferType.NEXT_ORDER_BENEFIT;
        }
        if (!z4) {
            return OfferType.CRAZY_DEAL;
        }
        if (z3) {
            return OfferType.POCKET_HERO;
        }
        return !z5 ? OfferType.EO_OFFER : OfferType.INVALID;
    }

    public static final in.swiggy.dls.componentkit.restaurantlist.datamodels.k N(SwiggyOneInfo swiggyOneInfo, in.swiggy.android.mvvm.services.k kVar, boolean z) {
        in.swiggy.android.commons.utils.c cVar;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.g gVar = in.swiggy.dls.componentkit.restaurantlist.datamodels.g.f81870e;
        if (swiggyOneInfo != null) {
            String strB = swiggyOneInfo.getExclusiveOfferMessage();
            String strC = swiggyOneInfo.getFreeDelMessage();
            String strE = swiggyOneInfo.getNonSwiggyOneFreedelMessage();
            String strF = swiggyOneInfo.getOfferSubText();
            Integer numA = swiggyOneInfo.getBadgeType();
            int badgeType = SwiggyOneBadgeType.NOW_ON_ONE_BADGE.getBadgeType();
            in.swiggy.dls.componentkit.restaurantlist.datamodels.f fVar = in.swiggy.dls.componentkit.restaurantlist.datamodels.f.f81867d;
            if (numA != null && numA.intValue() == badgeType) {
                cVar = in.swiggy.dls.componentkit.restaurantlist.datamodels.g.f81869d;
            } else {
                int badgeType2 = SwiggyOneBadgeType.OFFER_PACK_BADGE.getBadgeType();
                if (numA != null && numA.intValue() == badgeType2) {
                    cVar = gVar;
                } else {
                    int badgeType3 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
                    if (numA != null && numA.intValue() == badgeType3) {
                        cVar = in.swiggy.dls.componentkit.restaurantlist.datamodels.g.f81872g;
                    } else {
                        cVar = (numA != null && numA.intValue() == SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) ? fVar : in.swiggy.dls.componentkit.restaurantlist.datamodels.g.f81871f;
                    }
                }
            }
            String strConcat = "";
            if (cVar.equals(gVar)) {
                if (!z) {
                    if (strE == null) {
                        strE = "";
                    }
                    return new in.swiggy.dls.componentkit.restaurantlist.datamodels.k(strE, null, strF, cVar);
                }
            } else {
                if (cVar.equals(fVar)) {
                    if (strC != null && !StringsKt.T(strC)) {
                        strConcat = strC.toString();
                    }
                    if (strB != null && !StringsKt.T(strB)) {
                        if (!StringsKt.T(strConcat)) {
                            strConcat = strConcat.concat(" + ");
                        }
                        strConcat = strConcat.concat(strB);
                    }
                    return new in.swiggy.dls.componentkit.restaurantlist.datamodels.k(strConcat, null, null, cVar);
                }
                if (strB != null && !StringsKt.T(strB) && strC != null && !StringsKt.T(strC)) {
                    String string = kVar != null ? kVar.getString(in.swiggy.android.apputils.w.one_label_free_delivery_prefix) : null;
                    if (string != null && !StringsKt.T(string)) {
                        strC = defpackage.w.m(string, " ", strC);
                    }
                    return new in.swiggy.dls.componentkit.restaurantlist.datamodels.k(strB, strC, null, cVar);
                }
                if (strB != null && !StringsKt.T(strB)) {
                    return new in.swiggy.dls.componentkit.restaurantlist.datamodels.k(strB, null, null, cVar);
                }
                if (strC != null && !StringsKt.T(strC)) {
                    return new in.swiggy.dls.componentkit.restaurantlist.datamodels.k(strC, null, null, cVar);
                }
            }
        }
        return null;
    }

    public static final in.swiggy.android.dls.onelabel.f O(SwiggyOneInfo swiggyOneInfo, in.swiggy.android.mvvm.services.k kVar) {
        kVar.getClass();
        if (swiggyOneInfo != null) {
            String strB = swiggyOneInfo.getExclusiveOfferMessage();
            if (strB == null) {
                strB = "";
            }
            String strD0 = com.bumptech.glide.d.D0(strB);
            String strC = swiggyOneInfo.getFreeDelMessage();
            String strO = strC != null ? com.payu.crashlogger.e.o(strC) : null;
            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            int i2 = in.swiggy.android.dls.i.one_label_component_background;
            int i3 = in.swiggy.android.dls.i.one_label_component_logo;
            Integer numA = swiggyOneInfo.getBadgeType();
            SwiggyOneBadgeType swiggyOneBadgeType = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK;
            int badgeType = swiggyOneBadgeType.getBadgeType();
            if (numA != null && numA.intValue() == badgeType) {
                iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                i2 = in.swiggy.android.dls.i.black_label_component_background;
                i3 = in.swiggy.android.dls.i.dls_ck_one_blck_star;
            }
            int i4 = iN;
            int i5 = i2;
            int i6 = i3;
            Integer numA2 = swiggyOneInfo.getBadgeType();
            boolean z = numA2 == null || numA2.intValue() != swiggyOneBadgeType.getBadgeType();
            if (!StringsKt.T(strD0) && strO != null && !StringsKt.T(strO)) {
                Integer numA3 = swiggyOneInfo.getBadgeType();
                return (numA3 != null && numA3.intValue() == swiggyOneBadgeType.getBadgeType()) ? new in.swiggy.android.dls.onelabel.f(i6, i4, i5, defpackage.w.m(kVar.d(in.swiggy.android.apputils.w.one_label_message, strD0), " ", strO), null, z) : new in.swiggy.android.dls.onelabel.f(i6, i4, i5, kVar.d(in.swiggy.android.apputils.w.one_label_message, strD0), strO, z);
            }
            if (strO != null && !StringsKt.T(strO)) {
                return new in.swiggy.android.dls.onelabel.f(i6, i4, i5, strO, null, z);
            }
            if (!StringsKt.T(strD0)) {
                return new in.swiggy.android.dls.onelabel.f(i6, i4, i5, strD0, null, z);
            }
        }
        return null;
    }

    public static final OfferComm P(Restaurant restaurant) {
        List offerComms;
        restaurant.getClass();
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        Object obj = null;
        if (aggregatedDiscountInfoV4 == null || (offerComms = aggregatedDiscountInfoV4.getOfferComms()) == null) {
            return null;
        }
        for (Object obj2 : offerComms) {
            if (((OfferComm) obj2).getOfferType() == HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO) {
                obj = obj2;
                break;
            }
        }
        return (OfferComm) obj;
    }

    public static final int Q(Restaurant restaurant) {
        restaurant.getClass();
        return StringsKt.T(com.bumptech.glide.f.u(restaurant)) ? in.swiggy.dls.componentkit.f.dls_ck_offers_icon : in.swiggy.dls.componentkit.f.dls_ck_flash_deal;
    }

    public static final String R(Restaurant restaurant, AggregatedDiscountInfoV3 aggregatedDiscountInfoV3) {
        restaurant.getClass();
        aggregatedDiscountInfoV3.getClass();
        String strU = com.bumptech.glide.f.u(restaurant);
        String header = aggregatedDiscountInfoV3.getHeader();
        if (header == null) {
            header = "";
        }
        String subHeader = aggregatedDiscountInfoV3.getSubHeader();
        String strM = defpackage.w.m(header, " ", subHeader != null ? subHeader : "");
        if (StringsKt.T(strU)) {
            return strM;
        }
        return !StringsKt.T(strM) ? defpackage.w.m(strM, " | ", strU) : strU;
    }

    public static final boolean S(CollectionFragment collectionFragment) {
        kotlinx.serialization.json.r rVar = in.swiggy.android.partialcart.r.f61710a;
        in.swiggy.android.partialcart.u uVarA = in.swiggy.android.partialcart.r.a(((in.swiggy.android.feature.collection.k0) collectionFragment.u1()).m4(), ((in.swiggy.android.feature.collection.k0) collectionFragment.u1()).u3);
        int i2 = 0;
        if (uVarA == null || StringsKt.T(uVarA.f61712a)) {
            return false;
        }
        String str = uVarA.f61713c;
        if (str.length() == 0) {
            str = "https://media-assets.swiggy.com/AIP/LeaveCart.png";
        }
        String string = collectionFragment.getString(in.swiggy.android.commonapp.m.collection_exit_dialog_stay);
        string.getClass();
        String string2 = collectionFragment.getString(in.swiggy.android.commonapp.m.collection_exit_dialog_go_back);
        string2.getClass();
        CustomDialogV4 customDialogV4M = in.swiggy.android.commonsui.ui.fragment.e.M(1, uVarA.f61712a, uVarA.b, string, string2, false, false, true, true, null, null, 29632);
        Context contextRequireContext = collectionFragment.requireContext();
        contextRequireContext.getClass();
        int i3 = (int) (80.0f * contextRequireContext.getResources().getDisplayMetrics().density);
        customDialogV4M.z1(i3, i3, str);
        Bundle arguments = customDialogV4M.getArguments();
        if (arguments != null) {
            arguments.putBoolean("headerCentered", true);
        }
        Bundle arguments2 = customDialogV4M.getArguments();
        if (arguments2 != null) {
            arguments2.putInt("textGravity", 17);
        }
        Bundle arguments3 = customDialogV4M.getArguments();
        if (arguments3 != null) {
            arguments3.putBoolean("titleCentered", true);
        }
        int i4 = in.swiggy.android.commonsui.ui.f.paleGreyThree;
        Bundle arguments4 = customDialogV4M.getArguments();
        if (arguments4 != null) {
            arguments4.putInt("closeIconBGTint", i4);
        }
        Bundle arguments5 = customDialogV4M.getArguments();
        if (arguments5 != null) {
            arguments5.putInt("titleLineHeight", 24);
        }
        Bundle arguments6 = customDialogV4M.getArguments();
        if (arguments6 != null) {
            arguments6.putInt("dialogWidth", 328);
        }
        Bundle arguments7 = customDialogV4M.getArguments();
        if (arguments7 != null) {
            arguments7.putInt("cornerRadius", 20);
        }
        Bundle arguments8 = customDialogV4M.getArguments();
        if (arguments8 != null) {
            arguments8.putInt("contentHorizontalPadding", 12);
        }
        Bundle arguments9 = customDialogV4M.getArguments();
        if (arguments9 != null) {
            arguments9.putInt("subtitleMarginTop", 3);
        }
        Bundle arguments10 = customDialogV4M.getArguments();
        if (arguments10 != null) {
            arguments10.putInt("buttonMarginTop", 28);
        }
        Bundle arguments11 = customDialogV4M.getArguments();
        if (arguments11 != null) {
            arguments11.putInt("buttonGap", 8);
        }
        NormalButtonSize normalButtonSize = NormalButtonSize.Large;
        normalButtonSize.getClass();
        Bundle arguments12 = customDialogV4M.getArguments();
        if (arguments12 != null) {
            arguments12.putSerializable("buttonSize", normalButtonSize);
        }
        V(collectionFragment.C1(), ((in.swiggy.android.feature.collection.k0) collectionFragment.u1()).Y1, null);
        customDialogV4M.Q = new org.jose4j.jwa.e(22, collectionFragment, string, string2);
        customDialogV4M.S = new in.swiggy.android.feature.collection.e(collectionFragment, i2);
        customDialogV4M.show(collectionFragment.getChildFragmentManager(), "collection_exit_dialog");
        return true;
    }

    public static final boolean T(Restaurant restaurant) {
        List discountInfosList;
        restaurant.getClass();
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
        Object obj = null;
        if (aggregatedDiscountInfoV4 != null && (discountInfosList = aggregatedDiscountInfoV4.getDiscountInfosList()) != null) {
            for (Object obj2 : discountInfosList) {
                if (((AggregatedDiscountInfoV3) obj2).getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO) {
                    obj = obj2;
                    break;
                }
            }
            obj = (AggregatedDiscountInfoV3) obj;
        }
        return obj != null;
    }

    public static final y0 U(y0 y0Var, y0 y0Var2, float f2) {
        long jK = androidx.compose.ui.graphics.i0.k(f2, y0Var.f7446a, y0Var2.f7446a);
        long j2 = y0Var.b;
        long j3 = y0Var2.b;
        float fH = in.swiggy.android.widget.list.expandable.cta.di.a.H(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j3 >> 32)), f2);
        float fH2 = in.swiggy.android.widget.list.expandable.cta.di.a.H(Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j3 & 4294967295L)), f2);
        return new y0(in.swiggy.android.widget.list.expandable.cta.di.a.H(y0Var.f7447c, y0Var2.f7447c, f2), jK, (Float.floatToRawIntBits(fH) << 32) | (Float.floatToRawIntBits(fH2) & 4294967295L));
    }

    public static final void V(in.swiggy.android.analytics.interfaces.a aVar, String str, String str2) {
        try {
            if (str2 == null) {
                aVar.a(aVar.t(str, "impression-captive-error", str, 9999));
            } else {
                aVar.d(aVar.t(str, "click-captive-error", str2, 9999));
            }
        } catch (Exception e2) {
            LogInstrumentation.e("CollectionExitDialog", "Failed to log analytics: " + e2.getMessage());
        }
    }

    public static final int W(int i2, String str) {
        if (str == null) {
            return i2;
        }
        try {
            if (StringsKt.T(str)) {
                return i2;
            }
            if (str.length() <= 7) {
                try {
                    return Color.parseColor(str);
                } catch (Exception unused) {
                    return i2;
                }
            }
            return Color.parseColor(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + str.substring(7) + kotlin.text.b0.E(2, kotlin.text.b0.D(1, str)));
        } catch (Exception unused2) {
            return i2;
        }
    }

    public static void X(float[] fArr, float f2) {
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Matrix.rotateM(fArr, 0, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public static void Y(float[] fArr) {
        Matrix.translateM(fArr, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.0f, -0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public static void Z(in.swiggy.android.discovery.usecases.q qVar, in.swiggy.android.splashcommon.b bVar, in.swiggy.android.commonapp.databinding.q0 q0Var, in.swiggy.android.discovery.fragment.b bVar2) {
        bVar.getClass();
        int[] iArr = new int[2];
        boolean zO = s.O(qVar);
        c3 c3Var = q0Var.L;
        (zO ? c3Var.x.getIconIvBinding() : c3Var.w.getIconIvBinding()).post(new in.juspay.hypersdk.safe.a(bVar, qVar, q0Var, iArr, bVar2, 3));
    }

    public static final void a(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(143787930);
        int i3 = i2 | 6 | (i0Var.g(str) ? 32 : 16) | (i0Var.g(str2) ? 256 : 128) | (i0Var.g(str3) ? Barcode.FORMAT_PDF417 : 1024) | 24576;
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-8845243, new in.swiggy.android.feature.collection.service.d(str, str2, str3), i0Var), i0Var, 54);
            qVar = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
        }
        androidx.compose.ui.q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.landing.plan.a(qVar2, str, str2, str3, i2);
        }
    }

    public static void a0(in.swiggy.android.discovery.usecases.q qVar, in.swiggy.android.splashcommon.b bVar, s0 s0Var, in.swiggy.android.discovery.fragment.b bVar2) {
        bVar.getClass();
        int[] iArr = new int[2];
        boolean zO = s.O(qVar);
        c3 c3Var = s0Var.H;
        (zO ? c3Var.x.getIconIvBinding() : c3Var.w.getIconIvBinding()).post(new in.juspay.hypersdk.safe.a(bVar, qVar, s0Var, iArr, bVar2, 2));
    }

    public static final void b(in.swiggy.android.track.addressUpdate.models.a aVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1887603226);
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        int i3 = i2 | (i0Var.g(nVar) ? 4 : 2) | (i0Var.g(aVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(aVar.f66222a, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            com.facebook.internal.x.g(aVar.b, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 3504, 0, 8144);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(aVar, i2, 19);
        }
    }

    public static okio.v b0(okio.d dVar) {
        return new okio.v(dVar);
    }

    public static final void c(androidx.compose.ui.text.h hVar, in.swiggy.android.tejas.feature.listing.collection.model.g gVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        gVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1727724771);
        int i3 = (i0Var.g(hVar) ? 4 : 2) | i2 | (i0Var.i(gVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(1985578514, new in.swiggy.android.composer.feature.landing.floatingbottom.c(hVar, gVar, function0), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.landing.floatingbottom.c(hVar, gVar, function0, i2);
        }
    }

    public static final boolean c0(MenuItem menuItem, Restaurant restaurant) {
        Double d2;
        menuItem.getClass();
        return Intrinsics.e(restaurant != null ? Boolean.valueOf(restaurant.showEoOffer) : null, Boolean.TRUE) && (restaurant != null ? restaurant.m() : null) != null && (d2 = menuItem.potentialDiscountedPrice) != null && d2.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:126:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:71:0x02a9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r13v3, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r13v5, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r23v0, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static final void d(androidx.compose.ui.text.h hVar, in.swiggy.android.tejas.feature.listing.collection.model.g gVar, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        Function0 function1;
        androidx.compose.ui.q qVar2;
        ?? r13;
        long jN;
        u0 u0Var;
        ?? r1;
        boolean z;
        ?? r14;
        androidx.compose.ui.graphics.a0 a0Var;
        long jG;
        androidx.compose.ui.graphics.a0 a0Var2;
        long jC1;
        Object failure;
        Object failure2;
        boolean z2;
        Object failure3;
        gVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1315577950);
        int i3 = i2 | (i0Var.g(hVar) ? 4 : 2) | (i0Var.i(gVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | 3072;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            long jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.color_D8D9DC);
            String strD = gVar.d();
            String strB = gVar.b();
            String strA = gVar.a();
            if (strA == null || !com.google.android.play.core.appupdate.b.z0(strA)) {
                i0Var.j0(1550047267);
                jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white);
                i0Var.s(false);
            } else {
                i0Var.j0(806669775);
                try {
                    kotlin.k kVar = Result.b;
                    failure3 = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(strA)));
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure3 = new Result.Failure(th);
                }
                if (failure3 instanceof Result.Failure) {
                    failure3 = null;
                }
                androidx.compose.ui.graphics.a0 a0Var3 = (androidx.compose.ui.graphics.a0) failure3;
                if (a0Var3 == null) {
                    i0Var.j0(1550044739);
                    jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1550042259);
                    i0Var.s(false);
                    jN = a0Var3.f7017a;
                }
                i0Var.s(false);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            u0 u0Var2 = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(nVar, jN, u0Var2);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarD, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 20.0f, 2);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.composer.utils.a.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
            boolean zT = StringsKt.T(gVar.f());
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zT) {
                i3 = i3;
                u0Var = u0Var2;
                r1 = 0;
                z = true;
                i0Var.j0(-1482721512);
                r14 = i0Var;
            } else {
                i0Var.j0(-1479371497);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                androidx.compose.ui.q qVarE2 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1.0f);
                boolean zF = i0Var.f(jN2);
                Object objU = i0Var.U();
                if (zF || objU == w0Var) {
                    objU = new androidx.compose.foundation.text.c(jN2, 11);
                    i0Var.t0(objU);
                }
                f2.c(qVarE2, (Function1) objU, i0Var, 0);
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.composer.utils.a.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
                androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function7);
                if (gVar.h() instanceof GridImageItem) {
                    Object objH = gVar.h();
                    GridImageItem gridImageItem = objH instanceof GridImageItem ? (GridImageItem) objH : null;
                    String imageId = gridImageItem != null ? gridImageItem.getImageId() : null;
                    if (imageId == null || imageId.length() == 0) {
                        u0Var = u0Var2;
                        z2 = false;
                        i0Var.j0(-428562311);
                    } else {
                        i0Var.j0(-424392191);
                        z2 z2Var = i1.f8066h;
                        int iB = kotlin.math.c.b(((androidx.compose.ui.unit.d) i0Var.k(z2Var)).l0() * 16.0f);
                        int iB2 = kotlin.math.c.b(((androidx.compose.ui.unit.d) i0Var.k(z2Var)).l0() * 15.0f);
                        Object objH2 = gVar.h();
                        objH2.getClass();
                        String strM = in.swiggy.android.commons.utils.imageutil.g.m(iB2, iB2, 480, null, ((GridImageItem) objH2).getImageId(), false, true, false, false);
                        androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 17.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                        int i4 = in.swiggy.android.commonsui.ui.h.ic_dbb_placeholder;
                        Object objH3 = gVar.h();
                        objH3.getClass();
                        u0Var = u0Var2;
                        z2 = false;
                        in.swiggy.android.composer.common.g.f(strM, iB, iB2, androidx.compose.ui.layout.o.b, i4, i4, null, qVarO3, in.swiggy.android.commons.utils.imageutil.g.f(((GridImageItem) objH3).getImageId(), false, null, 56), i0Var, 14158848);
                    }
                } else {
                    u0Var = u0Var2;
                    z2 = false;
                    i0Var.j0(-428562311);
                }
                i0Var.s(z2);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                z = true;
                r1 = z2;
                in.swiggy.android.commons.utils.c.q(hVar, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), com.google.android.gms.dynamite.f.b0(i0Var).j(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, com.google.android.gms.dynamite.f.q0(i0Var).n, false, i0Var, i3 & 14, 0, 393208);
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                i0Var2.s(true);
                r14 = i0Var2;
            }
            r14.s(r1);
            com.google.android.gms.dynamite.f.p0(r14).getClass();
            androidx.compose.ui.q qVarE3 = n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.composer.utils.a.b(24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f);
            com.google.android.gms.dynamite.f.p0(r14).getClass();
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarE3, androidx.compose.foundation.shape.g.b(12.0f));
            ?? r6 = (i3 & 896) == 256 ? z : r1;
            Object objU2 = r14.U();
            if (r6 != 0 || objU2 == w0Var) {
                function1 = function0;
                objU2 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(r1, function1);
                r14.t0(objU2);
            } else {
                function1 = function0;
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarA, false, null, null, null, (Function0) objU2, 15);
            if (strB == null) {
                a0Var = null;
            } else {
                if (!com.google.android.play.core.appupdate.b.z0(strB)) {
                    strB = null;
                }
                if (strB != null) {
                    try {
                        kotlin.k kVar3 = Result.b;
                        failure2 = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(strB)));
                    } catch (Throwable th2) {
                        kotlin.k kVar4 = Result.b;
                        failure2 = new Result.Failure(th2);
                    }
                    if (failure2 instanceof Result.Failure) {
                        failure2 = null;
                    }
                    a0Var = (androidx.compose.ui.graphics.a0) failure2;
                } else {
                    a0Var = null;
                }
            }
            if (a0Var == null) {
                r14.j0(229476513);
                r14.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) r14.k(in.swiggy.android.dls.compose.theme.i0.b);
                r14.s(r1);
                jG = wVar.g();
                r14.s(r1);
            } else {
                r14.j0(229470623);
                r14.s(r1);
                jG = a0Var.f7017a;
            }
            androidx.compose.ui.q qVarD5 = androidx.compose.foundation.p.d(qVarK, jG, u0Var);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, r1);
            int iHashCode4 = Long.hashCode(r14.T);
            androidx.compose.runtime.internal.k kVarM4 = r14.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(r14, qVarD5);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function8 = androidx.compose.ui.node.f.b;
            r14.n0();
            if (r14.S) {
                r14.l(function8);
            } else {
                r14.w0();
            }
            androidx.compose.runtime.j.r(r14, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(r14, kVarM4, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(r14, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(r14, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(r14, qVarD6, androidx.compose.ui.node.f.f7794d);
            r14.j0(1043118094);
            z2 z2Var2 = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(r14, r1, (in.swiggy.android.dls.compose.theme.d0) r14.k(z2Var2), 1043118094, z2Var2);
            r14.s(r1);
            d0Var.getClass();
            androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5);
            String strC = gVar.c();
            r14.j0(1076531830);
            in.swiggy.android.dls.compose.theme.g0 g0Var = (in.swiggy.android.dls.compose.theme.g0) r14.k(in.swiggy.android.dls.compose.theme.l0.f44793a);
            r14.s(r1);
            b1 b1Var = g0Var.w;
            if (strD == null) {
                a0Var2 = null;
            } else {
                if (!com.google.android.play.core.appupdate.b.z0(strD)) {
                    strD = null;
                }
                if (strD != null) {
                    try {
                        kotlin.k kVar5 = Result.b;
                        failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(strD)));
                    } catch (Throwable th3) {
                        kotlin.k kVar6 = Result.b;
                        failure = new Result.Failure(th3);
                    }
                    if (failure instanceof Result.Failure) {
                        failure = null;
                    }
                    a0Var2 = (androidx.compose.ui.graphics.a0) failure;
                } else {
                    a0Var2 = null;
                }
            }
            if (a0Var2 == null) {
                r14.j0(-198652639);
                r14.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) r14.k(in.swiggy.android.dls.compose.theme.i0.b);
                r14.s(r1);
                jC1 = wVar2.C1();
                r14.s(r1);
            } else {
                r14.j0(-198658405);
                r14.s(r1);
                jC1 = a0Var2.f7017a;
            }
            ?? r23 = r14;
            in.swiggy.android.commons.utils.c.p(strC, qVarO4, jC1, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, b1Var, false, r23, 0, 0, 196088);
            ?? r15 = r23;
            a1.x(r15, z, z, z);
            qVar2 = nVar;
            r13 = r15;
        } else {
            function1 = function0;
            i0Var.c0();
            qVar2 = qVar;
            r13 = i0Var;
        }
        y1 y1VarW = r13.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(hVar, gVar, function1, qVar2, i2, 14);
        }
    }

    public static final boolean d0(Restaurant restaurant, boolean z) {
        return Intrinsics.e(restaurant != null ? Boolean.valueOf(restaurant.showEoOffer) : null, Boolean.TRUE) && (restaurant != null ? restaurant.m() : null) != null && z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v10 */
    public static final void e(in.swiggy.android.widget.collection.masthead.compose.kit.a aVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.collection.masthead.compose.kit.a aVar2;
        ?? r14;
        androidx.compose.ui.q qVar2;
        boolean z;
        aVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2133429650);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(aVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            int i5 = aVar.f69504e;
            CollectionMastheadDisplayType collectionMastheadDisplayType = aVar.f69508i;
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i5, i0Var, 0);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            CollectionMastheadDisplayType collectionMastheadDisplayType2 = CollectionMastheadDisplayType.ImageWithText;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVarD, collectionMastheadDisplayType == collectionMastheadDisplayType2 ? "collection_mast_head_with_image_text" : "collection_mast_head_with_image");
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            String str = aVar.f69503d;
            String str2 = aVar.f69505f;
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            coil.compose.l.b(str, str2, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.c.a(aVar.f69507h, n2.e(nVar, 1.0f), false), "iv_entity_image"), cVarA0, cVarA0, null, null, null, null, androidx.compose.ui.layout.o.f7684g, null, i0Var, 36864, 6, 15328);
            if (collectionMastheadDisplayType == collectionMastheadDisplayType2) {
                i0Var.j0(167693979);
                aVar2 = aVar;
                g(aVar2, null, i0Var, i4 & 14);
                z = false;
            } else {
                z = false;
                aVar2 = aVar;
                i0Var.j0(165165278);
            }
            i0Var.s(z);
            i0Var.s(true);
            qVar2 = nVar;
            r14 = z;
        } else {
            aVar2 = aVar;
            r14 = 0;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.collection.masthead.compose.a(aVar2, qVar2, i2, r14);
        }
    }

    public static final boolean e0(MenuItem menuItem, Restaurant restaurant) {
        Double dB;
        Double d2;
        menuItem.getClass();
        RestaurantItemNudge restaurantItemNudgeM = restaurant != null ? restaurant.m() : null;
        return (restaurantItemNudgeM != null && (d2 = menuItem.potentialDiscountedPrice) != null && (d2.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (d2.doubleValue() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) > 0) && ((restaurantItemNudgeM == null || (dB = restaurantItemNudgeM.getMaxValue()) == null) ? 0.0d : dB.doubleValue()) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static final void f(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2072930719);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jW1 = wVar.w1();
            androidx.compose.ui.q qVarG = n2.g(n2.e(qVar, 1.0f), 1.0f);
            boolean zF = i0Var.f(jW1);
            Object objU = i0Var.U();
            if (zF || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.text.c(jW1, 20);
                i0Var.t0(objU);
            }
            f2.c(qVarG, (Function1) objU, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.e0(qVar, i2, 9);
        }
    }

    public static final ValueAnimator f0(View view, int i2, int i3) {
        view.getClass();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i3);
        valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 4));
        return valueAnimatorOfInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v23 */
    public static final void g(in.swiggy.android.widget.collection.masthead.compose.kit.a aVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        androidx.compose.ui.q qVar2;
        ?? r2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-892576065);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(aVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i5 = i3 | 48;
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            WeakHashMap weakHashMap = y2.v;
            float fD = androidx.compose.foundation.layout.z2.h(com.moengage.core.internal.utils.a.q(i0Var).n, i0Var).d();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "collection_metadata"), 16.0f, fD + 4.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(x0.k(aVar.f69505f), TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7), "tv_name"), 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            if (StringsKt.T(aVar.f69506g)) {
                r2 = 0;
                i0Var.j0(1900642093);
            } else {
                i0Var.j0(1904463649);
                com.facebook.internal.x.g(aVar.f69506g, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar, "tv_description"), 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                r2 = 0;
            }
            i0Var.s(r2);
            qVar2 = nVar;
            f(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(qVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "divider"), i0Var, r2);
            i4 = 1;
            i0Var.s(true);
        } else {
            i4 = 1;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.collection.masthead.compose.a(aVar, qVar2, i2, i4);
        }
    }

    public static final void g0(in.swiggy.android.menu.header.j jVar, io.reactivex.internal.disposables.a aVar, long j2, in.swiggy.android.menu.header.h hVar) {
        aVar.getClass();
        if (jVar.z) {
            return;
        }
        jVar.A = j2;
        jVar.z = true;
        int i2 = io.reactivex.d.f86431a;
        io.reactivex.disposables.b bVarK = new io.reactivex.internal.operators.flowable.f0(io.reactivex.d.q(1L, TimeUnit.SECONDS, io.reactivex.schedulers.f.b).i(io.reactivex.android.schedulers.b.a())).k(new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.dls.span.d(23, jVar, hVar), 29));
        jVar.y = (LambdaSubscriber) bVarK;
        aVar.b(bVarK);
    }

    /* JADX WARN: Code duplicated, block: B:144:0x03f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:147:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:148:0x0403  */
    /* JADX WARN: Code duplicated, block: B:150:0x0433  */
    /* JADX WARN: Code duplicated, block: B:151:0x0437  */
    /* JADX WARN: Code duplicated, block: B:154:0x0459  */
    /* JADX WARN: Code duplicated, block: B:168:0x04b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:178:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:181:0x04f8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v10, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v3, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v5, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v6, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v7, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.util.regex.Pattern] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [int] */
    public static final void h(in.swiggy.android.widget.widget.grid.dynamic.fliptext.compose.c cVar, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.widget.grid.dynamic.fliptext.compose.c cVar2;
        androidx.compose.ui.q qVar2;
        ?? r11;
        androidx.compose.ui.n nVar;
        boolean z;
        androidx.compose.ui.q qVarC;
        String str;
        ?? r12;
        ?? r1;
        Object obj;
        int iR;
        androidx.compose.ui.n nVar2;
        ?? r13;
        String str2;
        String strConcat;
        boolean z2;
        int i4;
        ?? r14;
        Function0 function0;
        ?? r15;
        ?? r16;
        boolean z3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        cVar.getClass();
        yVar.getClass();
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-1659491967);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var3.g(cVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.g(yVar) ? 32 : 16;
        }
        if (i0Var3.Z(i3 & 1, (i3 & 19) != 18)) {
            DynamicFlipTextAlignment dynamicFlipTextAlignment = cVar.f78986k;
            String str3 = cVar.f78984i;
            boolean z4 = dynamicFlipTextAlignment == DynamicFlipTextAlignment.CENTER;
            float f2 = z4 ? 13.0f : 68.0f;
            float f3 = z4 ? 13.0f : 32.0f;
            float f4 = z4 ? 32.0f : 10.0f;
            float f5 = z4 ? 16.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            char c2 = z4 ? (char) 3 : (char) 5;
            String strConcat2 = cVar.f78983h;
            if (strConcat2 == null) {
                strConcat2 = null;
            } else if (!kotlin.text.x.x(strConcat2, "http", false)) {
                strConcat2 = "https://media-assets.swiggy.com/swiggy/image/upload/".concat(strConcat2);
            }
            androidx.compose.ui.q qVarM = in.swiggy.android.widget.compose.kit.e.m(cVar.f78987l, cVar.f78988m, i0Var3);
            boolean z5 = (i3 & 112) == 32;
            Object objU = i0Var3.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z5 || objU == w0Var) {
                objU = new in.swiggy.android.widget.menu.header.compose.e0(yVar, 29);
                i0Var3.t0(objU);
            }
            Function0 function1 = (Function0) objU;
            qVarM.getClass();
            function1.getClass();
            androidx.compose.ui.q qVarA = androidx.compose.ui.j.a(qVarM, t1.a(), new androidx.compose.foundation.e0(8, function1));
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            if (strConcat2 != null) {
                i0Var3.j0(1444245836);
                z = false;
                qVarC = androidx.compose.ui.draw.n.c(nVar3, coil.compose.b.h(strConcat2, i0Var3, 0), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 54);
                nVar = nVar3;
                i0Var3.s(false);
            } else {
                nVar = nVar3;
                z = false;
                i0Var3.j0(-1338877943);
                i0Var3.s(false);
                qVarC = nVar;
            }
            androidx.compose.ui.q qVarThen = qVarA.then(qVarC);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function2);
            } else {
                i0Var3.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            float f6 = f3;
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function6);
            float f7 = f2;
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function7);
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            float f8 = f5;
            String str4 = "https://media-assets.swiggy.com/swiggy/image/upload/";
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, k0Var);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function2);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var3, function5, i0Var3, function6);
            androidx.compose.runtime.j.r(i0Var3, qVarD2, function7);
            String str5 = cVar.f78979d;
            String strConcat3 = cVar.f78980e;
            String str6 = "asset://";
            if ((str5 == null || StringsKt.T(str5)) && (strConcat3 == null || StringsKt.T(strConcat3))) {
                str = "http";
                boolean z6 = false;
                int i5 = -1925699541;
                i0Var3.j0(i5);
                r1 = z6;
                r12 = i0Var3;
            } else {
                i0Var3.j0(-1921454773);
                androidx.compose.ui.q qVarP = n2.p(nVar, 50.0f, 33.0f);
                nVar = nVar;
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                gVar = gVar;
                int iHashCode3 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarP);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function2);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, z0VarD2, function3);
                androidx.compose.runtime.j.r(i0Var3, kVarM3, function4);
                androidx.activity.a.u(iHashCode3, i0Var3, function5, i0Var3, function6);
                androidx.compose.runtime.j.r(i0Var3, qVarD3, function7);
                if (str5 == null || StringsKt.T(str5)) {
                    str = "http";
                    str6 = "asset://";
                    str4 = str4;
                    z3 = false;
                    if (strConcat3 == null || StringsKt.T(strConcat3)) {
                        i0Var3.j0(65843276);
                        i0Var = i0Var3;
                    } else {
                        i0Var3.j0(70752064);
                        if (!kotlin.text.x.x(strConcat3, str, false)) {
                            strConcat3 = str4.concat(strConcat3);
                        }
                        coil.compose.l.a(strConcat3, null, k0Var, null, null, null, null, i0Var3, 432, 1016);
                        i0Var = i0Var3;
                    }
                    i0Var.s(false);
                    i0Var2 = i0Var;
                } else {
                    i0Var3.j0(70241804);
                    boolean zG = i0Var3.g(str5);
                    Object objU2 = i0Var3.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = kotlin.text.x.x(str5, "asset://", false) ? new com.airbnb.lottie.compose.m(StringsKt.X(str5, "asset://")) : new com.airbnb.lottie.compose.r(str5);
                        i0Var3.t0(objU2);
                    }
                    com.airbnb.lottie.j jVarC = com.airbnb.lottie.compose.c.g((com.airbnb.lottie.compose.s) objU2, null, i0Var3, 0, 62).getValue();
                    str = "http";
                    str6 = "asset://";
                    z3 = false;
                    str4 = str4;
                    com.airbnb.lottie.compose.c.b(jVarC, k0Var, false, null, Integer.MAX_VALUE, false, null, false, i0Var3, 1572912, 0, 4194236);
                    i0Var3.s(false);
                    i0Var2 = i0Var3;
                }
                i0Var2.s(true);
                r1 = z3;
                r12 = i0Var2;
            }
            r12.s(r1);
            boolean zG2 = r12.g(r19);
            Object objU3 = r12.U();
            if (zG2) {
                obj = w0Var;
            } else {
                obj = w0Var;
                if (objU3 == obj) {
                }
                String str7 = str;
                ?? r17 = r12;
                Object obj2 = obj;
                nVar2 = nVar;
                com.facebook.internal.x.d(a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), true), (androidx.compose.ui.text.h) objU3, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_BUTTON_TERTIARY_LOW, 3, new androidx.compose.ui.text.style.j(r22), 0, false, null, null, false, r17, 28032, 1984);
                cVar2 = cVar;
                r13 = r17;
                str2 = cVar2.f78981f;
                strConcat = cVar2.f78982g;
                if (str2 != null || StringsKt.T(str2)) {
                    if (strConcat == null) {
                        z2 = true;
                        i4 = -1925699541;
                    } else if (StringsKt.T(strConcat)) {
                        i4 = -1925699541;
                        z2 = true;
                    } else {
                        r13.j0(-1919510546);
                        androidx.compose.ui.q qVarP2 = n2.p(nVar2, f7, f6);
                        z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, r1);
                        int iHashCode4 = Long.hashCode(r13.T);
                        androidx.compose.runtime.internal.k kVarM4 = r13.m();
                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(r13, qVarP2);
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        r13.n0();
                        if (r13.S) {
                            r13.l(function0);
                        } else {
                            r13.w0();
                        }
                        androidx.compose.runtime.j.r(r13, z0VarD3, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(r13, kVarM4, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(r13, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(r13, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(r13, qVarD4, androidx.compose.ui.node.f.f7794d);
                        if (str2 != null || StringsKt.T(str2)) {
                            if (strConcat != null || StringsKt.T(strConcat)) {
                                r13.j0(-307942621);
                                r15 = r13;
                            } else {
                                r13.j0(-301086723);
                                if (!kotlin.text.x.x(strConcat, str7, r1)) {
                                    strConcat = str4.concat(strConcat);
                                }
                                coil.compose.l.a(strConcat, null, n2.f3607c, null, null, null, null, r13, 432, 1016);
                                r15 = r13;
                            }
                            r15.s(r1);
                            r16 = r15;
                        } else {
                            r13.j0(-301593883);
                            boolean zG3 = r13.g(str2);
                            Object objU4 = r13.U();
                            if (zG3 || objU4 == obj2) {
                                String str8 = str6;
                                objU4 = kotlin.text.x.x(str2, str8, r1) ? new com.airbnb.lottie.compose.m(StringsKt.X(str2, str8)) : new com.airbnb.lottie.compose.r(str2);
                                r13.t0(objU4);
                            }
                            com.airbnb.lottie.compose.c.b(com.airbnb.lottie.compose.c.g((com.airbnb.lottie.compose.s) objU4, null, r13, r1, 62).getValue(), n2.f3607c, false, null, Integer.MAX_VALUE, false, null, false, r13, 1572912, 0, 4194236);
                            r13.s(r1);
                            r16 = r13;
                        }
                        z2 = true;
                        r16.s(true);
                        r14 = r16;
                    }
                    r13.j0(i4);
                    r14 = r13;
                } else {
                    r13.j0(-1919510546);
                    androidx.compose.ui.q qVarP3 = n2.p(nVar2, f7, f6);
                    z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar, r1);
                    int iHashCode5 = Long.hashCode(r13.T);
                    androidx.compose.runtime.internal.k kVarM5 = r13.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(r13, qVarP3);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    r13.n0();
                    if (r13.S) {
                        r13.l(function0);
                    } else {
                        r13.w0();
                    }
                    androidx.compose.runtime.j.r(r13, z0VarD4, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(r13, kVarM5, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(r13, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(r13, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(r13, qVarD5, androidx.compose.ui.node.f.f7794d);
                    if (str2 != null) {
                        if (strConcat != null) {
                            r13.j0(-307942621);
                            r15 = r13;
                        } else {
                            r13.j0(-307942621);
                            r15 = r13;
                        }
                        r15.s(r1);
                        r16 = r15;
                    } else {
                        if (strConcat != null) {
                            r13.j0(-307942621);
                            r15 = r13;
                        } else {
                            r13.j0(-307942621);
                            r15 = r13;
                        }
                        r15.s(r1);
                        r16 = r15;
                    }
                    z2 = true;
                    r16.s(true);
                    r14 = r16;
                }
                r14.s(r1);
                n1.a(r14, n2.s(nVar2, f8));
                r14.s(z2);
                r14.s(z2);
                qVar2 = nVar2;
                r11 = r14;
            }
            ?? r0 = r19;
            if (r19 == 0) {
                r0 = "";
            }
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            Matcher matcher = Pattern.compile("\\[\\[(.*?)]]").matcher(r0);
            ?? End = r1;
            while (matcher.find()) {
                dVar.c(r0.substring(End, matcher.start()));
                int i6 = dVar.i(new androidx.compose.ui.text.s0(0L, 0L, androidx.compose.ui.text.font.t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531));
                try {
                    String strGroup = matcher.group(1);
                    if (strGroup == null) {
                        strGroup = "";
                    }
                    dVar.c(strGroup);
                    dVar.f(i6);
                    End = matcher.end();
                } catch (Throwable th) {
                    dVar.f(i6);
                    throw th;
                }
            }
            dVar.c(r0.substring(End));
            String string = dVar.toString();
            if (StringsKt.K(string, "››", r1) && (iR = StringsKt.R(string, "››", r1, r1, 6)) != -1) {
                dVar.a(new androidx.compose.ui.text.s0(0L, com.google.android.gms.dynamite.f.o0(19), null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65533), iR, iR + 2);
            }
            objU3 = dVar.j();
            r12.t0(objU3);
            String str9 = str;
            ?? r18 = r12;
            Object obj3 = obj;
            nVar2 = nVar;
            com.facebook.internal.x.d(a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), true), (androidx.compose.ui.text.h) objU3, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_BUTTON_TERTIARY_LOW, 3, new androidx.compose.ui.text.style.j(r22), 0, false, null, null, false, r18, 28032, 1984);
            cVar2 = cVar;
            r13 = r18;
            str2 = cVar2.f78981f;
            strConcat = cVar2.f78982g;
            if (str2 != null) {
                if (strConcat == null) {
                    z2 = true;
                    i4 = -1925699541;
                } else if (StringsKt.T(strConcat)) {
                    i4 = -1925699541;
                    z2 = true;
                } else {
                    r13.j0(-1919510546);
                    androidx.compose.ui.q qVarP4 = n2.p(nVar2, f7, f6);
                    z0 z0VarD5 = androidx.compose.foundation.layout.r.d(gVar, r1);
                    int iHashCode6 = Long.hashCode(r13.T);
                    androidx.compose.runtime.internal.k kVarM6 = r13.m();
                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(r13, qVarP4);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    r13.n0();
                    if (r13.S) {
                        r13.l(function0);
                    } else {
                        r13.w0();
                    }
                    androidx.compose.runtime.j.r(r13, z0VarD5, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(r13, kVarM6, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(r13, Integer.valueOf(iHashCode6), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(r13, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(r13, qVarD6, androidx.compose.ui.node.f.f7794d);
                    if (str2 != null) {
                        if (strConcat != null) {
                            r13.j0(-307942621);
                            r15 = r13;
                        } else {
                            r13.j0(-307942621);
                            r15 = r13;
                        }
                        r15.s(r1);
                        r16 = r15;
                    } else {
                        if (strConcat != null) {
                            r13.j0(-307942621);
                            r15 = r13;
                        } else {
                            r13.j0(-307942621);
                            r15 = r13;
                        }
                        r15.s(r1);
                        r16 = r15;
                    }
                    z2 = true;
                    r16.s(true);
                    r14 = r16;
                }
                r13.j0(i4);
                r14 = r13;
            } else {
                if (strConcat == null) {
                    z2 = true;
                    i4 = -1925699541;
                } else if (StringsKt.T(strConcat)) {
                    i4 = -1925699541;
                    z2 = true;
                } else {
                    r13.j0(-1919510546);
                    androidx.compose.ui.q qVarP5 = n2.p(nVar2, f7, f6);
                    z0 z0VarD6 = androidx.compose.foundation.layout.r.d(gVar, r1);
                    int iHashCode7 = Long.hashCode(r13.T);
                    androidx.compose.runtime.internal.k kVarM7 = r13.m();
                    androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(r13, qVarP5);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    r13.n0();
                    if (r13.S) {
                        r13.l(function0);
                    } else {
                        r13.w0();
                    }
                    androidx.compose.runtime.j.r(r13, z0VarD6, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(r13, kVarM7, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(r13, Integer.valueOf(iHashCode7), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(r13, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(r13, qVarD7, androidx.compose.ui.node.f.f7794d);
                    if (str2 != null) {
                        if (strConcat != null) {
                            r13.j0(-307942621);
                            r15 = r13;
                        } else {
                            r13.j0(-307942621);
                            r15 = r13;
                        }
                        r15.s(r1);
                        r16 = r15;
                    } else {
                        if (strConcat != null) {
                            r13.j0(-307942621);
                            r15 = r13;
                        } else {
                            r13.j0(-307942621);
                            r15 = r13;
                        }
                        r15.s(r1);
                        r16 = r15;
                    }
                    z2 = true;
                    r16.s(true);
                    r14 = r16;
                }
                r13.j0(i4);
                r14 = r13;
            }
            r14.s(r1);
            n1.a(r14, n2.s(nVar2, f8));
            r14.s(z2);
            r14.s(z2);
            qVar2 = nVar2;
            r11 = r14;
        } else {
            cVar2 = cVar;
            i0Var3.c0();
            qVar2 = qVar;
            r11 = i0Var3;
        }
        y1 y1VarW = r11.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f1(cVar2, yVar, qVar2, i2, 4);
        }
    }

    public static String h0(int i2) {
        Object[] objArr = {Integer.valueOf(Color.red(i2)), Integer.valueOf(Color.green(i2)), Integer.valueOf(Color.blue(i2)), Double.valueOf(((double) Color.alpha(i2)) / 255.0d)};
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    public static final void i(List list, String str, boolean z, in.swiggy.address.requestAddress.actionHandler.a aVar, boolean z2, androidx.compose.runtime.m mVar, int i2) {
        list.getClass();
        aVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-124250671);
        int i3 = (i0Var.i(list) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z) ? 256 : 128;
        }
        int i4 = i3 | ((i2 & 4096) == 0 ? i0Var.g(aVar) : i0Var.i(aVar) ? Barcode.FORMAT_PDF417 : 1024);
        if ((i2 & 24576) == 0) {
            i4 |= i0Var.h(z2) ? 16384 : 8192;
        }
        int i5 = i4;
        int i6 = 0;
        int i7 = 1;
        if (i0Var.Z(i5 & 1, (i5 & 9363) != 9362)) {
            androidx.compose.foundation.lazy.d0 d0VarA = androidx.compose.foundation.lazy.g0.a(0, 0, i0Var, 3);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = Float.valueOf(dVar.v0(200.0f));
                i0Var.t0(objU);
            }
            float fFloatValue = ((Number) objU).floatValue();
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.h(new in.swiggy.address.requestAddress.ui.b(d0VarA, fFloatValue, i6));
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) objU2;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.h(new in.swiggy.address.requestAddress.ui.d(y2Var, i6));
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.y2 y2Var2 = (androidx.compose.runtime.y2) objU3;
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new defpackage.r(y2Var2, i7);
                i0Var.t0(objU4);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.h.b(k0Var, (Function1) objU4);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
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
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarL = com.facebook.appevents.codeless.i.L(n2.e(nVar, 1.0f), 2.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.b;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.q qVarA = wVar.a(qVarL, gVar);
            boolean z3 = (i5 & 7168) == 2048 || ((i5 & 4096) != 0 && i0Var.i(aVar));
            Object objU5 = i0Var.U();
            if (z3 || objU5 == w0Var) {
                objU5 = new in.swiggy.address.requestAddress.ui.c(aVar, 1);
                i0Var.t0(objU5);
            }
            in.swiggy.android.dodineoutwidgets.di.a.b(qVarA, d0VarA, (Function0) objU5, i0Var, 0);
            int i8 = i5 << 6;
            j(k0Var, d0VarA, list, str, aVar, i0Var, ((i5 << 3) & 57344) | (i8 & 7168) | (i8 & 896) | 6);
            androidx.compose.animation.o.d(z2, wVar.a(nVar, androidx.compose.ui.b.f6885h), androidx.compose.animation.c0.e(null, 3), androidx.compose.animation.c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(-1854912977, new w4(str, z, aVar, 1), i0Var), i0Var, ((i5 >> 12) & 14) | 200064, 16);
            i0Var.s(true);
            androidx.compose.animation.o.d(z, null, androidx.compose.animation.c0.e(null, 3), androidx.compose.animation.c0.f(null, 3), null, in.swiggy.address.requestAddress.ui.a.f28405a, i0Var, ((i5 >> 6) & 14) | 200064, 18);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.requestAddress.ui.e(list, str, z, aVar, z2, i2);
        }
    }

    public static Variation i0(InstamartItemVariation instamartItemVariation, double d2, String str, boolean z, boolean z2, boolean z3, String str2, String str3, String str4, String str5) {
        Price price;
        Dimension dimension;
        CartConstraintsInfo cartConstraintsInfo;
        RxTag rxTag;
        String creativeId;
        Integer volumeInCc;
        double dDoubleValue;
        FlashSalePrice flashSalePrice;
        FlashSalePrice flashSalePrice2;
        instamartItemVariation.getClass();
        str.getClass();
        str2.getClass();
        String spin = instamartItemVariation.getSpin();
        if (spin == null) {
            return null;
        }
        String displayName = instamartItemVariation.getDisplayName();
        String str6 = displayName == null ? "" : displayName;
        String quantityDescription = instamartItemVariation.getQuantityDescription();
        String str7 = (quantityDescription == null && (quantityDescription = instamartItemVariation.getQuantity()) == null) ? "" : quantityDescription;
        String secondaryQuantityDescription = instamartItemVariation.getSecondaryQuantityDescription();
        String str8 = secondaryQuantityDescription == null ? "" : secondaryQuantityDescription;
        String subCategoryType = instamartItemVariation.getSubCategoryType();
        String str9 = subCategoryType == null ? "" : subCategoryType;
        List<String> images = instamartItemVariation.getImages();
        if (images == null) {
            images = EmptyList.f87280a;
        }
        List<String> list = images;
        List<MediaItem> mediaItems = instamartItemVariation.getMediaItems();
        if (mediaItems == null) {
            mediaItems = EmptyList.f87280a;
        }
        List<MediaItem> list2 = mediaItems;
        String category = instamartItemVariation.getCategory();
        String str10 = category == null ? "" : category;
        boolean z4 = (str5 != null ? in.swiggy.android.widget.list.label.di.a.A(str5) : false) && instamartItemVariation.getPrintAttributes() != null;
        InstamartItemPrice price2 = instamartItemVariation.getPrice();
        if (price2 != null) {
            Double offerPrice = price2.getOfferPrice();
            double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            double dDoubleValue3 = offerPrice != null ? offerPrice.doubleValue() : 0.0d;
            if (z4) {
                Double offerPrice2 = price2.getOfferPrice();
                dDoubleValue = offerPrice2 != null ? offerPrice2.doubleValue() : 0.0d;
            } else {
                dDoubleValue = d2;
            }
            Double mrp = price2.getMrp();
            if (mrp != null) {
                dDoubleValue2 = mrp.doubleValue();
            }
            double d3 = dDoubleValue2;
            InstamartFlashSalePriceDetails flashSalePriceDetails = price2.getFlashSalePriceDetails();
            if (flashSalePriceDetails != null) {
                if (flashSalePriceDetails.getRedemptionUnits() == 0) {
                    flashSalePrice2 = null;
                } else {
                    double flashSalePrice3 = flashSalePriceDetails.getFlashSalePrice();
                    int redemptionUnits = flashSalePriceDetails.getRedemptionUnits();
                    double nonFlashSalePrice = flashSalePriceDetails.getNonFlashSalePrice();
                    String itemSubText = flashSalePriceDetails.getItemSubText();
                    String redemptionLimitExceededMessage = flashSalePriceDetails.getRedemptionLimitExceededMessage();
                    String str11 = redemptionLimitExceededMessage == null ? "" : redemptionLimitExceededMessage;
                    String unitLevelPrice = price2.getUnitLevelPrice();
                    flashSalePrice2 = new FlashSalePrice(flashSalePrice3, nonFlashSalePrice, "", str11, unitLevelPrice == null ? "" : unitLevelPrice, redemptionUnits, itemSubText, (String) null, (String) null, 384, (DefaultConstructorMarker) null);
                }
                flashSalePrice = flashSalePrice2;
            } else {
                flashSalePrice = null;
            }
            String unitLevelPrice2 = price2.getUnitLevelPrice();
            price = new Price(d3, dDoubleValue, unitLevelPrice2 == null ? "" : unitLevelPrice2, d3 - dDoubleValue3, new Offer(false, "", (List) null, 4, (DefaultConstructorMarker) null), (MaxSaverPrice) null, flashSalePrice, (SalePrice) null, price2.isVmPrice(), 128, (DefaultConstructorMarker) null);
        } else {
            price = new Price(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, d2, "", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, new Offer(z3, "", (List) null, 4, (DefaultConstructorMarker) null), (MaxSaverPrice) null, (FlashSalePrice) null, (SalePrice) null, false, 448, (DefaultConstructorMarker) null);
        }
        InstamartItemDimension dimensions = instamartItemVariation.getDimensions();
        if (dimensions != null) {
            Integer lengthInCm = dimensions.getLengthInCm();
            int iIntValue = lengthInCm != null ? lengthInCm.intValue() : 0;
            Integer widthInCm = dimensions.getWidthInCm();
            int iIntValue2 = widthInCm != null ? widthInCm.intValue() : 0;
            Integer heightInCm = dimensions.getHeightInCm();
            int iIntValue3 = heightInCm != null ? heightInCm.intValue() : 0;
            Integer volumeInCc2 = dimensions.getVolumeInCc();
            dimension = new Dimension(iIntValue, iIntValue2, iIntValue3, volumeInCc2 != null ? volumeInCc2.intValue() : 0);
        } else {
            dimension = new Dimension(0, 0, 0, 0);
        }
        Dimension dimension2 = dimension;
        InstamartItemCartAllowedQty cartAllowedQuantity = instamartItemVariation.getCartAllowedQuantity();
        if (cartAllowedQuantity != null) {
            Integer total = cartAllowedQuantity.getTotal();
            int iIntValue4 = total != null ? total.intValue() : 0;
            String message = cartAllowedQuantity.getMessage();
            if (message == null) {
                message = "";
            }
            cartConstraintsInfo = new CartConstraintsInfo(iIntValue4, message);
        } else {
            cartConstraintsInfo = new CartConstraintsInfo(0, "");
        }
        CartConstraintsInfo cartConstraintsInfo2 = cartConstraintsInfo;
        Integer weightInGrams = instamartItemVariation.getWeightInGrams();
        int iIntValue5 = weightInGrams != null ? weightInGrams.intValue() : 0;
        InstamartItemDimension dimensions2 = instamartItemVariation.getDimensions();
        Weight weight = new Weight(iIntValue5, (dimensions2 == null || (volumeInCc = dimensions2.getVolumeInCc()) == null) ? 0 : volumeInCc.intValue());
        List<String> couponLessOffers = instamartItemVariation.getCouponLessOffers();
        if (couponLessOffers == null) {
            couponLessOffers = EmptyList.f87280a;
        }
        List<String> list3 = couponLessOffers;
        Boolean boolIsRxRequired = instamartItemVariation.isRxRequired();
        boolean zBooleanValue = boolIsRxRequired != null ? boolIsRxRequired.booleanValue() : false;
        Boolean externalPharmacyItem = instamartItemVariation.getExternalPharmacyItem();
        boolean zBooleanValue2 = externalPharmacyItem != null ? externalPharmacyItem.booleanValue() : false;
        List<InstamartVariationTags> variationTags = instamartItemVariation.getVariationTags();
        if (variationTags != null) {
            Iterator it = variationTags.iterator();
            RxTag rxTag2 = null;
            while (it.hasNext()) {
                InstamartVariationTags instamartVariationTags = (InstamartVariationTags) it.next();
                Iterator it2 = it;
                RxTag rxTag3 = rxTag2;
                if (kotlin.text.x.q(instamartVariationTags.getType(), "RX", true)) {
                    String description = instamartVariationTags.getDescription();
                    if (description == null) {
                        description = "";
                    }
                    InstamartVariationIcon icon = instamartVariationTags.getIcon();
                    if (icon == null || (creativeId = icon.getCreativeId()) == null) {
                        creativeId = "";
                    }
                    rxTag2 = new RxTag(description, creativeId);
                } else {
                    rxTag2 = rxTag3;
                }
                it = it2;
            }
            rxTag = rxTag2;
        } else {
            rxTag = null;
        }
        List<String> attributeTags = instamartItemVariation.getAttributeTags();
        if (attributeTags == null) {
            attributeTags = EmptyList.f87280a;
        }
        List<String> list4 = attributeTags;
        SlotInfo slotInfo = new SlotInfo(true, "");
        InstamartPrintAttributes printAttributes = instamartItemVariation.getPrintAttributes();
        return new Variation(str, spin, str2, str6, str7, str8, str9, "", (List) list, (List) list2, true, z3, price, str10, dimension2, slotInfo, cartConstraintsInfo2, weight, z, (List) list3, z2, str3, (String) null, str4, zBooleanValue2, zBooleanValue, false, rxTag, (HealthTag) null, (List) null, (VegClassifier) null, (List) list4, z4, printAttributes != null ? new PrintAttributes(printAttributes.getDocId(), printAttributes.getItemId(), printAttributes.getCategory(), printAttributes.getNoOfPagesPerCopy(), printAttributes.getNoOfCopies(), printAttributes.getSubText(), printAttributes.getPrintIcon(), printAttributes.getOrientation(), printAttributes.getPrintSides(), printAttributes.getPrintColor()) : null, (VariantSla) null, (InstamartProductRating) null, false, (List) null, (EmiInfo) null, (List) null, (List) null, (StealDealInfo) null, (String) null, (OBDCalloutInfo) null, (PrebookInfo) null, (String) null, false, (SwitchStyleAttributes) null, (VariationStyleAttributes) null, 1950351360, 131068, (DefaultConstructorMarker) null);
    }

    public static final void j(androidx.compose.ui.q qVar, androidx.compose.foundation.lazy.d0 d0Var, final List list, final String str, final in.swiggy.address.requestAddress.actionHandler.a aVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        qVar.getClass();
        list.getClass();
        aVar.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1281193945);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(d0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(list) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(str) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (i2 & MessageValidator.MAX_MESSAGE_LEN) == 0 ? i0Var2.g(aVar) : i0Var2.i(aVar) ? 16384 : 8192;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (i4 & 9363) != 9362)) {
            final ThemeType themeType = (ThemeType) i0Var2.k(in.swiggy.android.composer.common.s.f37745a);
            WeakHashMap weakHashMap = y2.v;
            float fD = androidx.compose.foundation.layout.z2.h(com.moengage.core.internal.utils.a.q(i0Var2).f3698g, i0Var2).d();
            final Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            final View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            final int iS = dVar.S(302.0f);
            final int iS2 = dVar.S(186.0f);
            c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fD + 35.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 150.0f, 5);
            boolean zI = i0Var2.i(list) | i0Var2.i(context) | i0Var2.e(iS) | i0Var2.e(iS2) | i0Var2.e(themeType.ordinal()) | i0Var2.i(view) | ((57344 & i4) == 16384 || ((i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 && i0Var2.i(aVar))) | ((i4 & 7168) == 2048);
            Object objU = i0Var2.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                Function1 function1 = new Function1() { // from class: in.swiggy.address.requestAddress.ui.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        l lVar = (l) obj;
                        lVar.getClass();
                        com.mixpanel.android.sessionreplay.models.a aVar2 = new com.mixpanel.android.sessionreplay.models.a(14);
                        com.mixpanel.android.sessionreplay.models.a aVar3 = new com.mixpanel.android.sessionreplay.models.a(15);
                        List list2 = list;
                        lVar.n(list2.size(), new androidx.compose.runtime.s0(3, aVar2, list2), new androidx.compose.runtime.s0(4, aVar3, list2), new androidx.compose.runtime.internal.f(new j(list2, context, iS, iS2, themeType, view, aVar, str), true, 802480018));
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(function1);
                objU = function1;
            }
            i0Var = i0Var2;
            androidx.compose.foundation.lazy.s.a(qVar, d0Var, c2VarC, null, null, null, false, null, (Function1) objU, i0Var, i4 & 126, 504);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(qVar, d0Var, list, str, aVar, i2, 3);
        }
    }

    public static void k(Context context, String str, String str2, Boolean bool) {
        context.getClass();
        str.getClass();
        if (b == null) {
            AnalyticsConfig analyticsConfig = new AnalyticsConfig();
            analyticsConfig.setInitiatorIdentifier(LoggingConstants.THREE_DS_PACKAGE_CORE);
            analyticsConfig.setCtAccountId("WR7-R6W-646Z");
            analyticsConfig.setCtPassCode("IOQ-IIE-OAUL");
            b = (ClevertapAnalytics) new AnalyticsFactory(context, analyticsConfig).getAnalyticsClass(AnalyticsType.CLEVERTAP);
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        String str3 = in.swiggy.android.commons.utils.c.b;
        String str4 = in.swiggy.android.commons.utils.c.f31943a;
        map.put(LoggingConstants.THREE_DS_EVENT_NAME, str);
        map.put("identity", str3 + str4);
        map.put("type", LoggingConstants.THREE_DS_EVENT);
        if (str2.length() != 0) {
            map2.put("status", str2);
        }
        if (str4 != null) {
            map2.put(LoggingConstants.THREE_DS_MERCHANT_IDENTIFIER, str4);
        }
        map2.put(LoggingConstants.THREE_DS_DEVICE, LoggingConstants.THREE_DS_ANDROID);
        map2.put(LoggingConstants.THREE_DS_DEVICE_NAME, Build.MANUFACTURER + SafeJsonPrimitive.NULL_CHAR + Build.MODEL);
        String str5 = Build.VERSION.RELEASE;
        str5.getClass();
        map2.put(LoggingConstants.THREE_DS_DEVICE_VERSION, str5);
        map2.put("SDK version", "1.1.3");
        if (bool != null) {
            map2.put(LoggingConstants.THREE_DS_IS_SEAMLESS_FLOW, bool);
        }
        if (str3 != null) {
            map2.put(LoggingConstants.THREE_DS_TXNID, str3);
        }
        map.put(LoggingConstants.THREE_DS_EVENT_DATA, map2);
        ClevertapAnalytics clevertapAnalytics = b;
        if (clevertapAnalytics != null) {
            String string = JSONObjectInstrumentation.toString(new JSONObject(map));
            string.getClass();
            clevertapAnalytics.log(string);
        }
    }

    public static final void l(View view) {
        view.getClass();
        view.setOnTouchListener(new in.swiggy.android.a(12));
    }

    public static final GradientDrawable m(OverlayGradient overlayGradient, Context context) {
        overlayGradient.getClass();
        context.getClass();
        List listJ = overlayGradient.getIgnoreCenterColor() ? kotlin.collections.a0.j(Integer.valueOf(overlayGradient.getStartColor()), Integer.valueOf(overlayGradient.getEndColor())) : kotlin.collections.a0.j(Integer.valueOf(overlayGradient.getStartColor()), Integer.valueOf(overlayGradient.getCenterColor()), Integer.valueOf(overlayGradient.getEndColor()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (((Number) obj).intValue() != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(in.swiggy.android.feature.logout.a.g0(context, ((Number) it.next()).intValue())));
        }
        Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
        numArr.getClass();
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = numArr[i2].intValue();
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr);
        if (overlayGradient != OverlayGradient.Special && overlayGradient != OverlayGradient.SpecialLarge) {
            return gradientDrawable;
        }
        gradientDrawable.setGradientCenter(0.5f, 0.75f);
        return gradientDrawable;
    }

    public static final void n(View view, Long l2, Function0 function0) {
        view.getClass();
        ValueAnimator valueAnimatorF0 = f0(view, view.getHeight(), 0);
        valueAnimatorF0.addListener(new in.swiggy.android.apputils.animation.a(view, 2));
        if (l2 != null) {
            valueAnimatorF0.setStartDelay(l2.longValue());
        }
        valueAnimatorF0.addListener(new in.swiggy.android.activityservices.impl.quickOverlayAnimation.f(2, function0));
        valueAnimatorF0.start();
    }

    public static androidx.core.os.g o(Handler handler) {
        return new androidx.core.os.g(handler, 1);
    }

    public static String p(String str) {
        StringBuilder sb = new StringBuilder(str.length() + str.length() + 5);
        sb.append(CLConstants.DOT_SALT_DELIMETER);
        sb.append(str);
        sb.append(",.");
        sb.append(str);
        sb.append(" *");
        return sb.toString();
    }

    public static final String q(in.swiggy.android.searchsuggestion.commons.e eVar) {
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
        in.swiggy.android.feature.logout.a.S(fVar, "tid", eVar.b);
        in.swiggy.android.feature.logout.a.S(fVar, "query", eVar.f24767c);
        String str = eVar.f24768d;
        if (str != null) {
            in.swiggy.android.feature.logout.a.S(fVar, "categoryPage", str);
        }
        String str2 = eVar.f64169e;
        if (str2 != null) {
            in.swiggy.android.feature.logout.a.S(fVar, "metadata", str2);
        }
        String str3 = eVar.f64170f;
        if (str3 != null) {
            in.swiggy.android.feature.logout.a.S(fVar, "suggestionType", str3);
        }
        String str4 = eVar.f64171g;
        if (str4 != null) {
            in.swiggy.android.feature.logout.a.S(fVar, "asTab", str4);
        }
        String str5 = eVar.f64172h;
        if (str5 != null) {
            in.swiggy.android.feature.logout.a.S(fVar, "grid", str5);
        }
        String str6 = eVar.f64173i;
        if (str6 != null) {
            in.swiggy.android.feature.logout.a.S(fVar, "payment_flow", str6);
        }
        List<Map> list = eVar.f64174j;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Map map : list) {
                com.moengage.core.internal.utils.f fVar2 = new com.moengage.core.internal.utils.f(8);
                for (Map.Entry entry : map.entrySet()) {
                    String str7 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        in.swiggy.android.feature.logout.a.S(fVar2, str7, (String) value);
                    } else if (value instanceof Number) {
                        in.swiggy.android.feature.logout.a.R(fVar2, str7, (Number) value);
                    } else if (value instanceof Boolean) {
                        str7.getClass();
                        fVar2.f(str7, kotlinx.serialization.json.m.a((Boolean) value));
                    } else if (value == null) {
                        fVar2.f(str7, kotlinx.serialization.json.w.INSTANCE);
                    } else {
                        fVar2.f(str7, kotlinx.serialization.json.m.c(value.toString()));
                    }
                }
                arrayList.add(fVar2.b());
            }
            fVar.f("suggestionList", new kotlinx.serialization.json.d(arrayList));
        }
        String str8 = eVar.f64175k;
        if (str8 != null) {
            in.swiggy.android.feature.logout.a.S(fVar, "collection", str8);
        }
        return fVar.b().toString();
    }

    public static final void r(View view, Integer num, Long l2, Long l3, Function0 function0) {
        view.getClass();
        view.setVisibility(0);
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        ValueAnimator valueAnimatorF0 = f0(view, 1, num != null ? num.intValue() : view.getMeasuredHeight());
        valueAnimatorF0.setDuration(l2 != null ? l2.longValue() : (long) (view.getMeasuredHeight() / view.getContext().getResources().getDisplayMetrics().density));
        if (l3 != null) {
            valueAnimatorF0.setStartDelay(l3.longValue());
        }
        valueAnimatorF0.addListener(new in.swiggy.android.activityservices.impl.quickOverlayAnimation.f(3, function0));
        valueAnimatorF0.start();
    }

    public static final void s(View view) {
        view.getClass();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), in.swiggy.android.commonsui.ui.b.fade_in);
        animationLoadAnimation.setAnimationListener(new in.swiggy.android.adapters.c(view, 1));
        view.startAnimation(animationLoadAnimation);
    }

    public static final void t(View view) {
        view.getClass();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), in.swiggy.android.commonsui.ui.b.fade_out);
        animationLoadAnimation.setAnimationListener(new in.swiggy.android.adapters.c(view, 2));
        view.startAnimation(animationLoadAnimation);
    }

    public static final boolean u(Restaurant restaurant, ICartService iCartService, IFeatureFlags iFeatureFlags) {
        restaurant.getClass();
        iCartService.getClass();
        iFeatureFlags.getClass();
        double dW = restaurant.e() == MovComputationType.MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL ? iCartService.getCart().w() : iCartService.getCart().i0();
        String strG0 = iCartService.getCart().g0();
        String str = restaurant.mId;
        Double dF = restaurant.f();
        if (dF != null) {
            double dDoubleValue = dF.doubleValue();
            if (dW >= dDoubleValue && Intrinsics.e(strG0, str) && dDoubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return true;
            }
        }
        return false;
    }

    public static final ItemBadgeType v(BadgeType badgeType) {
        badgeType.getClass();
        switch (in.swiggy.android.widget.instamart.item.utils.g.f74450a[badgeType.ordinal()]) {
            case 1:
                return ItemBadgeType.BADGE_TYPE_AD;
            case 2:
                return ItemBadgeType.BADGE_TYPE_PREVIOUSLY_BOUGHT;
            case 3:
                return ItemBadgeType.BADGE_TYPE_SOURCE;
            case 4:
                return ItemBadgeType.BADGE_TYPE_INVALID;
            case 5:
                return ItemBadgeType.BADGE_TYPE_HANDPICKED;
            case 6:
                return ItemBadgeType.BADGE_TYPE_GOURMET;
            case 7:
                return ItemBadgeType.BADGE_TYPE_GIFTING;
            case 8:
                return ItemBadgeType.BADGE_TYPE_BEST_SELLER;
            case 9:
                return ItemBadgeType.BADGE_TYPE_TRENDING;
            case 10:
                return ItemBadgeType.BADGE_TYPE_INSTA_UPGRADE;
            case 11:
                return ItemBadgeType.BADGE_TYPE_DEFAULT;
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }

    public static final CloningSignals w(Context context, AppType appType, Function1 function1, in.swiggy.android.nux.feature.fraudDetection.d dVar) {
        context.getClass();
        appType.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        boolean zI = com.facebook.appevents.cloudbridge.c.i(applicationContext, appType);
        boolean zE = Intrinsics.e(com.facebook.appevents.cloudbridge.c.x(context).get(FraudDetectionUtils$ClonedAppStrings.IS_CORRECT.getValue()), FraudDetectionUtils$ClonedAppStrings.TRUE.getValue());
        boolean zG = com.facebook.appevents.cloudbridge.c.G(function1, dVar);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        boolean z = Settings.Secure.getInt(applicationContext2.getContentResolver(), "development_settings_enabled", 0) == 1;
        String packageName = context.getPackageName();
        packageName.getClass();
        return new CloningSignals(zI, zE, zG, z, packageName, androidx.work.impl.model.z.I(), null, 64, null);
    }

    public static final AggregatedDiscountInfoV3 x(Restaurant restaurant) {
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV4;
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV5;
        List<AggregatedDiscountInfoV3> discountInfosList;
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV6;
        List discountInfosList2 = (restaurant == null || (aggregatedDiscountInfoV6 = restaurant.mAggregatedDiscountInfoV4) == null) ? null : aggregatedDiscountInfoV6.getDiscountInfosList();
        if (discountInfosList2 == null || discountInfosList2.isEmpty()) {
            if (restaurant != null) {
                return restaurant.mAggregatedDiscountInfoV3;
            }
            return null;
        }
        if (restaurant == null || (aggregatedDiscountInfoV5 = restaurant.mAggregatedDiscountInfoV4) == null || (discountInfosList = aggregatedDiscountInfoV5.getDiscountInfosList()) == null) {
            aggregatedDiscountInfoV3 = null;
            aggregatedDiscountInfoV4 = null;
        } else {
            aggregatedDiscountInfoV3 = null;
            aggregatedDiscountInfoV4 = null;
            for (AggregatedDiscountInfoV3 aggregatedDiscountInfoV7 : discountInfosList) {
                if (aggregatedDiscountInfoV7.getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_FREEBIE) {
                    aggregatedDiscountInfoV3 = aggregatedDiscountInfoV7;
                } else if (aggregatedDiscountInfoV7.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO && aggregatedDiscountInfoV7.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT && aggregatedDiscountInfoV7.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREE_DELIVERY) {
                    aggregatedDiscountInfoV4 = aggregatedDiscountInfoV7;
                }
            }
        }
        if (aggregatedDiscountInfoV4 != null) {
            return aggregatedDiscountInfoV4;
        }
        if (aggregatedDiscountInfoV3 != null) {
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV8 = new AggregatedDiscountInfoV3();
            aggregatedDiscountInfoV8.m("FREE ITEM");
            return aggregatedDiscountInfoV8;
        }
        if (restaurant != null) {
            return restaurant.mAggregatedDiscountInfoV3;
        }
        return null;
    }

    public static final in.swiggy.dls.componentkit.srp.d y(Restaurant restaurant, MenuItem menuItem, ICartService iCartService, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar, boolean z) {
        restaurant.getClass();
        menuItem.getClass();
        iCartService.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        RestaurantItemNudge restaurantItemNudgeM = restaurant.m();
        boolean zE0 = z ? e0(menuItem, restaurant) : c0(menuItem, restaurant);
        String strA = restaurantItemNudgeM != null ? restaurantItemNudgeM.getLockedMessage() : null;
        String str = strA == null ? "" : strA;
        String strD = restaurantItemNudgeM != null ? restaurantItemNudgeM.getUnlockedMessage() : null;
        String str2 = strD == null ? "" : strD;
        String strJ = menuItem.j();
        boolean zU = u(restaurant, iCartService, iFeatureFlags);
        if (zE0) {
            return A(strJ, str, str2, zU, ((in.swiggy.android.repositories.saveablecontexts.f) aVar).Q().booleanValue(), false);
        }
        return null;
    }

    public static final in.swiggy.dls.componentkit.srp.d z(Restaurant restaurant, MenuComboItem menuComboItem, ICartService iCartService, in.swiggy.android.repositories.interfaces.a aVar, IFeatureFlags iFeatureFlags) {
        restaurant.getClass();
        menuComboItem.getClass();
        iCartService.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        RestaurantItemNudge restaurantItemNudgeM = restaurant.m();
        boolean zD0 = d0(restaurant, menuComboItem.isComboPotentialDiscountedPriceCorrect());
        String strA = restaurantItemNudgeM != null ? restaurantItemNudgeM.getLockedMessage() : null;
        String str = strA == null ? "" : strA;
        String strD = restaurantItemNudgeM != null ? restaurantItemNudgeM.getUnlockedMessage() : null;
        String str2 = strD == null ? "" : strD;
        String formattedComboPotentialDiscountPrice = menuComboItem.getFormattedComboPotentialDiscountPrice();
        boolean zU = u(restaurant, iCartService, iFeatureFlags);
        if (zD0) {
            return A(formattedComboPotentialDiscountPrice, str, str2, zU, ((in.swiggy.android.repositories.saveablecontexts.f) aVar).Q().booleanValue(), false);
        }
        return null;
    }
}
