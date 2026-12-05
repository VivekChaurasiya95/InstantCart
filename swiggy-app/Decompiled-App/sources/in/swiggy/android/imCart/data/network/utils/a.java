package in.swiggy.android.imCart.data.network.utils;

import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.imCart.data.GiftBagType;
import in.swiggy.android.imCart.data.i;
import in.swiggy.android.imCart.data.network.PostCartSource;
import in.swiggy.android.imCart.data.o;
import in.swiggy.android.imCart.models.discount.BxGyOfferStatus;
import in.swiggy.android.imCart.models.discount.c;
import in.swiggy.android.imCart.models.discount.d;
import in.swiggy.android.imCart.operations.BulkAdditionType;
import in.swiggy.android.imCart.operations.e;
import in.swiggy.android.imCart.operations.f;
import in.swiggy.android.instamart_base.product.AdditionalInfo;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.PrintAttributes;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_base.store.data.CTA;
import in.swiggy.android.instamart_base.store.l;
import in.swiggy.android.instamart_base.store.m;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.BillDetails;
import in.swiggy.android.tejas.im.feature.model.cartdata.BillItem;
import in.swiggy.android.tejas.im.feature.model.cartdata.BulkCartConstraints;
import in.swiggy.android.tejas.im.feature.model.cartdata.CartAnalyticsMetaInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.CartMetaData;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.ImCartItemDiscount;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartMetaData;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartStoresInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartSuperData;
import in.swiggy.android.tejas.im.feature.model.cartdata.InventoryInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.Item;
import in.swiggy.android.tejas.im.feature.model.cartdata.ItemInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.Location;
import in.swiggy.android.tejas.im.feature.model.cartdata.Meta;
import in.swiggy.android.tejas.im.feature.model.cartdata.MetaDataValues;
import in.swiggy.android.tejas.im.feature.model.cartdata.PackagingInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.PostCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.PostCustomisationDetails;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.BxGyOfferComm;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.Comms;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.CroutonComms;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartCoupon;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItem;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCustomisationDetails;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemMetadata;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemVariation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.NudgeComms;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.OfferToastCta;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.PostNudgeComm;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.ProgressBar;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.ProgressBarData;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.ProgressNudgeComm;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.QuantityThresholdHalfCard;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.SuccessNudge;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.Title;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.ToastComm;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers.CouponLessNudgeComms;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers.CouponLessOffer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.couponlessoffers.StealDealOffer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastType;
import in.swiggy.dls.im.componentkit.croutons.cart.d0;
import in.swiggy.dls.im.componentkit.croutons.cart.e0;
import in.swiggy.dls.im.componentkit.croutons.cart.f0;
import in.swiggy.dls.im.componentkit.croutons.cart.h0;
import in.swiggy.dls.im.componentkit.croutons.cart.i0;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static LinkedHashMap a(GetIMCartData getIMCartData) {
        Map<String, BxGyOfferComm> bxGyComms;
        BxGyOfferStatus bxGyOfferStatus;
        Comms comms = getIMCartData.getComms();
        if (comms == null || (bxGyComms = comms.getBxGyComms()) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(bxGyComms.size()));
        Iterator<T> it = bxGyComms.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            BxGyOfferComm bxGyOfferComm = (BxGyOfferComm) entry.getValue();
            String status = bxGyOfferComm.getStatus();
            if (Intrinsics.e(status, "UNLOCKED")) {
                bxGyOfferStatus = BxGyOfferStatus.UNLOCKED;
            } else {
                bxGyOfferStatus = Intrinsics.e(status, "CLAIMED") ? BxGyOfferStatus.CLAIMED : BxGyOfferStatus.INVALID;
            }
            List<String> items = bxGyOfferComm.getItems();
            if (items == null) {
                items = EmptyList.f87280a;
            }
            linkedHashMap.put(key, new in.swiggy.android.imCart.models.discount.a(bxGyOfferStatus, items));
        }
        return linkedHashMap;
    }

    public static CouponLessCroutonData b(GetIMCartData getIMCartData, m mVar) {
        CouponLessNudgeComms couponLessNudgeComm;
        LinkedHashMap linkedHashMap;
        Comms comms = getIMCartData.getComms();
        if (comms == null || (couponLessNudgeComm = comms.getCouponLessNudgeComm()) == null) {
            return null;
        }
        if (mVar != null) {
            LinkedHashMap linkedHashMap2 = mVar.f54252a;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(o0.a(linkedHashMap2.size()));
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                linkedHashMap3.put(entry.getKey(), ((l) CollectionsKt.U((List) entry.getValue())).f54244a);
            }
            linkedHashMap = linkedHashMap3;
        } else {
            linkedHashMap = null;
        }
        String title = couponLessNudgeComm.getTitle();
        String offerId = couponLessNudgeComm.getOfferId();
        String text = couponLessNudgeComm.getText();
        String image = couponLessNudgeComm.getImage();
        Integer timeout = couponLessNudgeComm.getTimeout();
        Boolean movCrossed = couponLessNudgeComm.getMovCrossed();
        CTA cta = couponLessNudgeComm.getCta();
        return new CouponLessCroutonData(linkedHashMap, title, text, image, offerId, timeout, movCrossed, cta != null ? new in.swiggy.android.couponless_offers_kit.data.discount.CTA(cta.getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String(), cta.getLink()) : null);
    }

    public static d c(GetIMCartData getIMCartData) {
        Map<String, CouponLessOffer> couponLessOffersComms;
        Comms comms = getIMCartData.getComms();
        if (comms == null || (couponLessOffersComms = comms.getCouponLessOffersComms()) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(couponLessOffersComms.size()));
        Iterator<T> it = couponLessOffersComms.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            CouponLessOffer couponLessOffer = (CouponLessOffer) entry.getValue();
            linkedHashMap.put(key, new c(couponLessOffer.getText(), couponLessOffer.getProgressiveBarPercentage(), couponLessOffer.getTimeout(), couponLessOffer.getMovCrossed(), null, null, null));
        }
        return new d(linkedHashMap);
    }

    public static in.swiggy.dls.im.componentkit.croutons.cart.a d(GetIMCartData getIMCartData) {
        d0 d0Var;
        e0 e0Var;
        CroutonComms croutonComms;
        i0 i0Var;
        h0 h0Var;
        ArrayList arrayList;
        NudgeComms nudge;
        SuccessNudge success;
        String text;
        String text2;
        Double barLength;
        ProgressNudgeComm progressNudgeComm;
        String text3;
        NudgeComms nudge2;
        SuccessNudge success2;
        String image;
        Comms comms = getIMCartData.getComms();
        if (comms == null || (nudge2 = comms.getNudge()) == null || (success2 = nudge2.getSuccess()) == null || (image = success2.getImage()) == null) {
            d0Var = null;
        } else {
            String offerId = success2.getOfferId();
            double progressiveBarPercentage = success2.getProgressiveBarPercentage();
            String text4 = success2.getText();
            boolean movCrossed = success2.getMovCrossed();
            boolean movCrossed2 = success2.getMovCrossed();
            Integer timeout = success2.getTimeout();
            String textColor = success2.getTextColor();
            String backgroundColor = success2.getBackgroundColor();
            String progressiveBarColor = success2.getProgressiveBarColor();
            Boolean maxSaverUnlocked = getIMCartData.getMaxSaverUnlocked();
            Boolean bool = Boolean.TRUE;
            d0Var = new d0(offerId, progressiveBarPercentage, text4, image, movCrossed, movCrossed2, textColor, backgroundColor, progressiveBarColor, timeout, success2.getType(), Intrinsics.e(maxSaverUnlocked, bool), Intrinsics.e(getIMCartData.getMaxSaverUnlocked(), bool));
        }
        Comms comms2 = getIMCartData.getComms();
        if (comms2 == null || (croutonComms = comms2.getCroutonComms()) == null) {
            e0Var = null;
        } else {
            List<ProgressNudgeComm> progressingNudgeComms = croutonComms.getProgressingNudgeComms();
            if (progressingNudgeComms == null || (progressNudgeComm = (ProgressNudgeComm) CollectionsKt.firstOrNull(progressingNudgeComms)) == null) {
                i0Var = null;
            } else {
                Double progressPercentage = progressNudgeComm.getProgressPercentage();
                float fDoubleValue = progressPercentage != null ? (float) progressPercentage.doubleValue() : b.DEFAULT_ASPECT_RATIO;
                Boolean expanded = progressNudgeComm.getExpanded();
                boolean zBooleanValue = expanded != null ? expanded.booleanValue() : false;
                Integer timeout2 = progressNudgeComm.getTimeout();
                int iIntValue = timeout2 != null ? timeout2.intValue() : 3000;
                Title title = progressNudgeComm.getTitle();
                if (title == null || (text3 = title.getText()) == null) {
                    text3 = "";
                }
                Title title2 = progressNudgeComm.getTitle();
                i0Var = new i0(fDoubleValue, zBooleanValue, iIntValue, text3, title2 != null ? title2.getColor() : null);
            }
            ProgressBarData progressBarData = croutonComms.getProgressBarData();
            if (progressBarData != null) {
                Integer progressBarCount = progressBarData.getProgressBarCount();
                int iIntValue2 = progressBarCount != null ? progressBarCount.intValue() : 1;
                Integer activeProgressBarPosition = progressBarData.getActiveProgressBarPosition();
                int iIntValue3 = activeProgressBarPosition != null ? activeProgressBarPosition.intValue() : 0;
                ProgressBar activeProgressBar = progressBarData.getActiveProgressBar();
                float fDoubleValue2 = (activeProgressBar == null || (barLength = activeProgressBar.getBarLength()) == null) ? 1.0f : (float) barLength.doubleValue();
                ProgressBar activeProgressBar2 = progressBarData.getActiveProgressBar();
                String barColor = activeProgressBar2 != null ? activeProgressBar2.getBarColor() : null;
                ProgressBar completedProgressBar = progressBarData.getCompletedProgressBar();
                h0Var = new h0(iIntValue2, iIntValue3, fDoubleValue2, barColor, completedProgressBar != null ? completedProgressBar.getBarColor() : null);
            } else {
                h0Var = null;
            }
            List<PostNudgeComm> postNudgeComms = croutonComms.getPostNudgeComms();
            if (postNudgeComms != null) {
                List<PostNudgeComm> list = postNudgeComms;
                ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
                for (PostNudgeComm postNudgeComm : list) {
                    Title title3 = postNudgeComm.getTitle();
                    if (title3 == null || (text = title3.getText()) == null) {
                        text = "";
                    }
                    Title subtitle = postNudgeComm.getSubtitle();
                    if (subtitle == null || (text2 = subtitle.getText()) == null) {
                        text2 = "";
                    }
                    Integer timeout3 = postNudgeComm.getTimeout();
                    arrayList2.add(new f0(timeout3 != null ? timeout3.intValue() : 3000, text, text2, postNudgeComm.getType()));
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            Comms comms3 = getIMCartData.getComms();
            e0Var = new e0(i0Var, h0Var, arrayList, (comms3 == null || (nudge = comms3.getNudge()) == null || (success = nudge.getSuccess()) == null) ? null : success.getText(), Double.valueOf(getIMCartData.getBill().getItemTotal()));
        }
        if (d0Var == null && e0Var == null) {
            return null;
        }
        return new in.swiggy.dls.im.componentkit.croutons.cart.a(d0Var, e0Var);
    }

    public static String e(Variation variation) {
        if (!variation.isPrintItem()) {
            return variation.getItemId();
        }
        PrintAttributes printAttributes = variation.getPrintAttributes();
        if (printAttributes != null) {
            String itemId = printAttributes.getItemId();
            if (itemId == null) {
                itemId = variation.getItemId();
            }
            if (itemId != null) {
                return itemId;
            }
        }
        return variation.getItemId();
    }

    public static OfferToastInfo f(GetIMCartData getIMCartData) {
        List<ToastComm> toastComms;
        ToastComm toastComm;
        Comms comms = getIMCartData.getComms();
        if (comms != null && (toastComms = comms.getToastComms()) != null) {
            LinkedHashSet linkedHashSet = in.swiggy.android.imCart.h0.f52339a;
            List<ToastComm> list = toastComms;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String type = ((ToastComm) it.next()).getType();
                        if (type != null && !StringsKt.T(type)) {
                            Iterator<T> it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    toastComm = (ToastComm) it2.next();
                                    OfferToastType offerToastTypeFrom = OfferToastType.INSTANCE.from(toastComm.getType());
                                    if (!in.swiggy.android.imCart.b0.c1 && offerToastTypeFrom != OfferToastType.INVALID) {
                                        LinkedHashSet linkedHashSet2 = in.swiggy.android.imCart.h0.f52339a;
                                        if (!linkedHashSet2.contains(offerToastTypeFrom)) {
                                            linkedHashSet2.add(offerToastTypeFrom);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    toastComm = null;
                    break;
                }
            }
            toastComm = null;
            break;
            if (toastComm != null) {
                String text = toastComm.getText();
                OfferToastType offerToastTypeFrom2 = OfferToastType.INSTANCE.from(toastComm.getType());
                String icon = toastComm.getIcon();
                OfferToastCta cta = toastComm.getCta();
                return new OfferToastInfo(text, offerToastTypeFrom2, icon, cta != null ? new OfferToastCta(cta.getLink(), cta.getText()) : null, toastComm.getTimeout(), toastComm.getOfferId(), Intrinsics.e(getIMCartData.getMaxSaverUnlocked(), Boolean.TRUE), null, toastComm.getLottie(), toastComm.getMov(), 0, 1152, null);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0185  */
    public static PostCartData g(i iVar, PostCartSource postCartSource, j jVar, m mVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, String str, String str2, in.swiggy.android.imCart.operations.i iVar2) {
        CartAnalyticsMetaInfo cartAnalyticsMetaInfo;
        ArrayList arrayList;
        String str3;
        Variation variation;
        Double dValueOf;
        iVar.getClass();
        postCartSource.getClass();
        jVar.getClass();
        mVar.getClass();
        String value = postCartSource.getValue();
        if (iVar2 == null) {
            cartAnalyticsMetaInfo = new CartAnalyticsMetaInfo(null, null, "SYNC_CART", 3, null);
        } else if (iVar2 instanceof f) {
            f fVar = (f) iVar2;
            in.swiggy.android.imCart.data.l lVar = fVar.b;
            int i2 = lVar.b;
            Variation variation2 = lVar.f52274c;
            Integer numValueOf = Integer.valueOf(i2);
            String itemId = variation2.getItemId();
            String spinId = variation2.getSpinId();
            String str4 = fVar.f52421a;
            Double dValueOf2 = Double.valueOf(variation2.getPrice().getDiscounted());
            MaxSaverPrice maxSaverPrice = variation2.getPrice().getMaxSaverPrice();
            Double dValueOf3 = maxSaverPrice != null ? Double.valueOf(maxSaverPrice.getPrice()) : null;
            FlashSalePrice flashSalePrice = variation2.getPrice().getFlashSalePrice();
            if (flashSalePrice != null) {
                dValueOf = Double.valueOf(flashSalePrice.getFlashSalePrice());
                variation = variation2;
            } else {
                variation = variation2;
                dValueOf = null;
            }
            cartAnalyticsMetaInfo = new CartAnalyticsMetaInfo(new ItemInfo(numValueOf, itemId, spinId, str4, dValueOf2, dValueOf3, dValueOf), new InventoryInfo(Integer.valueOf(variation.getCartConstraintsInfo().getMaxAllowedQuantity()), Integer.valueOf(variation.getCartConstraintsInfo().getMaxAllowedQuantity() - lVar.b)), "ADD_ITEMS");
        } else if (iVar2 instanceof e) {
            e eVar = (e) iVar2;
            cartAnalyticsMetaInfo = new CartAnalyticsMetaInfo(new ItemInfo(Integer.valueOf(eVar.f52419d), eVar.b, null, eVar.f52417a, null, null, null, 116, null), null, "REMOVE_ITEMS", 2, null);
        } else {
            cartAnalyticsMetaInfo = new CartAnalyticsMetaInfo(null, null, "SYNC_CART", 3, null);
        }
        in.swiggy.koordinates.core.e eVar2 = jVar.f84864a;
        Location location = new Location(Double.valueOf(eVar2.b), Double.valueOf(eVar2.f85061a));
        List<in.swiggy.android.imCart.data.l> list = iVar.b;
        ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
        for (in.swiggy.android.imCart.data.l lVar2 : list) {
            String str5 = lVar2.f52273a;
            Variation variation3 = lVar2.f52274c;
            arrayList2.add(new Item(str5, e(variation3), Integer.valueOf(lVar2.b), OrderInfo.JOB_TYPE_INSTAMART, k(lVar2), variation3.getSpinId()));
        }
        boolean z = iVar2 instanceof in.swiggy.android.imCart.operations.b;
        if (z) {
            in.swiggy.android.imCart.operations.b bVar = (in.swiggy.android.imCart.operations.b) iVar2;
            if (bVar.b != BulkAdditionType.ADD) {
                ArrayList<in.swiggy.android.imCart.data.l> arrayList3 = bVar.f52410a;
                arrayList = new ArrayList(b0.q(arrayList3, 10));
                for (in.swiggy.android.imCart.data.l lVar3 : arrayList3) {
                    String str6 = lVar3.f52273a;
                    Variation variation4 = lVar3.f52274c;
                    arrayList.add(new Item(str6, e(variation4), Integer.valueOf(lVar3.b), OrderInfo.JOB_TYPE_INSTAMART, k(lVar3), variation4.getSpinId()));
                }
            } else {
                arrayList = null;
            }
        } else {
            arrayList = null;
        }
        Boolean bool = iVar.f52267i;
        String str7 = iVar.f52265g;
        Boolean bool2 = iVar.f52263e;
        Boolean bool3 = iVar.f52268j;
        String str8 = iVar.f52264f;
        if (str8 == null) {
            q qVar = jVar.b;
            in.swiggy.koordinates.compass.core.dataModels.l lVar4 = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? (in.swiggy.koordinates.compass.core.dataModels.l) qVar : null;
            if (lVar4 != null) {
                str8 = lVar4.f84868a;
                str3 = str8;
            } else {
                str3 = null;
            }
        } else {
            str3 = str8;
        }
        String str9 = iVar.f52261c;
        String strC = mVar.c(StoreType.PRIMARY);
        ArrayList arrayList4 = mVar.f54253c;
        ArrayList arrayList5 = new ArrayList(b0.q(arrayList4, 10));
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            arrayList5.add(((l) it.next()).f54244a);
        }
        Boolean bool4 = iVar.f52269k;
        EmptyList emptyList = EmptyList.f87280a;
        return new PostCartData(value, cartAnalyticsMetaInfo, location, arrayList2, arrayList, new CartMetaData(bool, str7, bool2, bool3, "APP", str3, str9, strC, arrayList5, bool4, emptyList, emptyList, str, str2, z ? Boolean.TRUE : null, null, null, null, iVar.n, null, 753664, null), OrderInfo.JOB_TYPE_INSTAMART);
    }

    public static in.swiggy.android.imCart.models.discount.e h(GetIMCartData getIMCartData) {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Map<String, Map<String, StealDealOffer>> rupeeXOfferComms;
        Map<String, StealDealOffer> stealDealOffersComms;
        Comms comms = getIMCartData.getComms();
        if (comms == null || (stealDealOffersComms = comms.getStealDealOffersComms()) == null) {
            linkedHashMap = null;
        } else {
            linkedHashMap = new LinkedHashMap(o0.a(stealDealOffersComms.size()));
            Iterator<T> it = stealDealOffersComms.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), i((StealDealOffer) entry.getValue(), getIMCartData.getMaxItemsReached(), getIMCartData.getSampleItemsMaxAdded()));
            }
        }
        Comms comms2 = getIMCartData.getComms();
        if (comms2 == null || (rupeeXOfferComms = comms2.getRupeeXOfferComms()) == null) {
            linkedHashMap2 = null;
        } else {
            linkedHashMap2 = new LinkedHashMap(o0.a(rupeeXOfferComms.size()));
            Iterator<T> it2 = rupeeXOfferComms.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                Object key = entry2.getKey();
                Map map = (Map) entry2.getValue();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(o0.a(map.size()));
                for (Map.Entry entry3 : map.entrySet()) {
                    linkedHashMap3.put(entry3.getKey(), i((StealDealOffer) entry3.getValue(), getIMCartData.getMaxItemsReached(), getIMCartData.getSampleItemsMaxAdded()));
                }
                linkedHashMap2.put(key, linkedHashMap3);
            }
        }
        if (linkedHashMap == null && linkedHashMap2 == null) {
            return null;
        }
        return new in.swiggy.android.imCart.models.discount.e(linkedHashMap, linkedHashMap2, null, 12);
    }

    public static c i(StealDealOffer stealDealOffer, Boolean bool, Boolean bool2) {
        String text = stealDealOffer.getText();
        Float progressiveBarPercentage = stealDealOffer.getProgressiveBarPercentage();
        return new c(text, Integer.valueOf(progressiveBarPercentage != null ? (int) progressiveBarPercentage.floatValue() : 0), stealDealOffer.getTimeout(), stealDealOffer.getMovCrossed(), stealDealOffer.getIcon(), bool, bool2);
    }

    public static NudgeComms j(d0 d0Var) {
        String str = d0Var.f83488a;
        double d2 = d0Var.b;
        return new NudgeComms(new SuccessNudge(str, d0Var.f83489c, d0Var.f83490d, d2, d0Var.f83491e, d0Var.f83493g, d0Var.f83494h, d0Var.f83495i, d0Var.f83496j, (String) null, 512, (DefaultConstructorMarker) null));
    }

    public static Meta k(in.swiggy.android.imCart.data.l lVar) {
        Boolean boolValueOf = Boolean.valueOf(lVar.f52275d);
        Integer intOrNull = StringsKt.toIntOrNull(lVar.f52276e);
        Variation variation = lVar.f52274c;
        PrintAttributes printAttributes = variation.getPrintAttributes();
        String docId = printAttributes != null ? printAttributes.getDocId() : null;
        String str = lVar.f52278g;
        PrintAttributes printAttributes2 = variation.getPrintAttributes();
        Integer numValueOf = printAttributes2 != null ? Integer.valueOf(printAttributes2.getNoOfPagesPerCopy()) : null;
        String str2 = lVar.f52284m;
        List<o> list = lVar.p;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (o oVar : list) {
            arrayList.add(new PostCustomisationDetails(oVar.f52316a, oVar.f52317c, oVar.f52318d, oVar.f52319e, oVar.f52321g, oVar.f52322h));
        }
        return new Meta("structure", boolValueOf, intOrNull, docId, str, numValueOf, str2, !arrayList.isEmpty() ? arrayList : null);
    }

    public static m l(List list) {
        List<InstamartStoresInfo> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (InstamartStoresInfo instamartStoresInfo : list2) {
            instamartStoresInfo.getClass();
            String strValueOf = String.valueOf(instamartStoresInfo.getId());
            String storeType = instamartStoresInfo.getStoreType();
            String string = storeType != null ? StringsKt.u0(storeType).toString() : null;
            StoreType storeType2 = Intrinsics.e(string, "PRIMARY") ? StoreType.PRIMARY : Intrinsics.e(string, "SECONDARY") ? StoreType.SECONDARY : StoreType.INVALID;
            Integer maxAllowedItemsInCart = instamartStoresInfo.getMaxAllowedItemsInCart();
            int iIntValue = maxAllowedItemsInCart != null ? maxAllowedItemsInCart.intValue() : 200;
            Integer maxAllowedCartWeightInGrams = instamartStoresInfo.getMaxAllowedCartWeightInGrams();
            double dIntValue = maxAllowedCartWeightInGrams != null ? maxAllowedCartWeightInGrams.intValue() : 25000.0d;
            Integer maxAllowedCartVolumeInCc = instamartStoresInfo.getMaxAllowedCartVolumeInCc();
            double dIntValue2 = maxAllowedCartVolumeInCc != null ? maxAllowedCartVolumeInCc.intValue() : 100000.0d;
            BulkCartConstraints bulkConstraints = instamartStoresInfo.getBulkConstraints();
            int minItemCount = bulkConstraints != null ? bulkConstraints.getMinItemCount() : 100000;
            BulkCartConstraints bulkConstraints2 = instamartStoresInfo.getBulkConstraints();
            arrayList.add(new l(strValueOf, iIntValue, dIntValue, dIntValue2, new in.swiggy.android.instamart_base.store.c(minItemCount, bulkConstraints2 != null ? bulkConstraints2.getMinWeightInGrams() : 9999999.0d), storeType2, 352));
        }
        return new m(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:163:0x030e  */
    public static i m(GetIMCartData getIMCartData, m mVar) {
        MetaDataValues values;
        MetaDataValues values2;
        MetaDataValues values3;
        Integer storeId;
        Iterator<InstamartItem> it;
        String productId;
        BillItem billItem;
        GiftBagType giftBagType;
        InstamartItemVariation instamartItemVariation;
        List list;
        String upperCase;
        String string;
        BillDetails bill;
        List<ImCartItemDiscount> discounts;
        ImCartItemDiscount imCartItemDiscount;
        List<InstamartItemVariation> variations;
        Object next;
        Boolean boolIsGiftBag;
        GiftBagType giftBagType2;
        MetaDataValues values4;
        BillDetails bill2;
        BillDetails bill3;
        Object next2;
        ArrayList arrayList = new ArrayList();
        Iterator<InstamartItem> it2 = getIMCartData.getItems().iterator();
        while (it2.hasNext()) {
            InstamartItem next3 = it2.next();
            String itemId = next3.getItemId();
            if (itemId != null && (storeId = next3.getStoreId()) != null) {
                int iIntValue = storeId.intValue();
                Integer quantity = next3.getQuantity();
                if (quantity != null) {
                    int iIntValue2 = quantity.intValue();
                    InstamartItemMetadata metadata = next3.getMetadata();
                    if (metadata == null || (productId = metadata.getProductId()) == null) {
                        it = it2;
                    } else {
                        InstamartItemMetadata metadata2 = next3.getMetadata();
                        String parentProductId = metadata2 != null ? metadata2.getParentProductId() : null;
                        String shipmentId = next3.getShipmentId();
                        String shipmentIdV2 = next3.getShipmentIdV2();
                        List<BillItem> billedItems = getIMCartData.getBill().getBilledItems();
                        if (billedItems != null) {
                            Iterator<T> it3 = billedItems.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it3.next();
                            } while (!Intrinsics.e(((BillItem) next2).getItem().getItemId(), itemId));
                            billItem = (BillItem) next2;
                        } else {
                            billItem = null;
                        }
                        double totalCost = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        double price = (billItem == null || (bill3 = billItem.getBill()) == null) ? 0.0d : bill3.getPrice();
                        if (billItem != null && (bill2 = billItem.getBill()) != null) {
                            totalCost = bill2.getTotalCost();
                        }
                        InstamartItemMetadata metadata3 = next3.getMetadata();
                        if (metadata3 == null || (boolIsGiftBag = metadata3.isGiftBag()) == null) {
                            giftBagType = null;
                        } else {
                            if (boolIsGiftBag.booleanValue()) {
                                InstamartMetaData metaData = getIMCartData.getMetaData();
                                giftBagType2 = (metaData == null || (values4 = metaData.getValues()) == null) ? false : Intrinsics.e(values4.getUseGiftBagPackaging(), Boolean.TRUE) ? GiftBagType.WITH_PACKAGING : GiftBagType.SEPERATE;
                            } else {
                                giftBagType2 = null;
                            }
                            giftBagType = giftBagType2;
                        }
                        String itemType = next3.getItemType();
                        InstamartItemMetadata metadata4 = next3.getMetadata();
                        AdditionalInfo additionalInfo = (metadata4 == null || (metadata4.getBadgeText() == null && metadata4.getBadgeBackgroundColor() == null && metadata4.getBadgeTextColor() == null)) ? null : new AdditionalInfo(metadata4.getBadgeBackgroundColor(), metadata4.getBadgeText(), metadata4.getBadgeTextColor(), (String) null, 8, (DefaultConstructorMarker) null);
                        InstamartItemMetadata metadata5 = next3.getMetadata();
                        if (metadata5 == null || (variations = metadata5.getVariations()) == null) {
                            instamartItemVariation = null;
                        } else {
                            Iterator<T> it4 = variations.iterator();
                            do {
                                if (!it4.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it4.next();
                            } while (!Intrinsics.e(((InstamartItemVariation) next).getId(), itemId));
                            instamartItemVariation = (InstamartItemVariation) next;
                        }
                        if (instamartItemVariation != null) {
                            Boolean outOfStock = next3.getOutOfStock();
                            boolean z = true;
                            if (outOfStock != null && outOfStock.booleanValue()) {
                                z = false;
                            }
                            Boolean stockLimited = next3.getStockLimited();
                            boolean zBooleanValue = stockLimited != null ? stockLimited.booleanValue() : false;
                            boolean superOffer = (billItem == null || (bill = billItem.getBill()) == null || (discounts = bill.getDiscounts()) == null || (imCartItemDiscount = (ImCartItemDiscount) CollectionsKt.firstOrNull(discounts)) == null) ? false : imCartItemDiscount.getSuperOffer();
                            String strValueOf = String.valueOf(iIntValue);
                            it = it2;
                            double d2 = totalCost;
                            InstamartItemVariation instamartItemVariation2 = instamartItemVariation;
                            Variation variationI0 = in.swiggy.android.dish.dishviewmodels.h0.i0(instamartItemVariation2, price, itemId, z, zBooleanValue, superOffer, strValueOf, shipmentId, shipmentIdV2, itemType);
                            if (variationI0 != null) {
                                List<InstamartItemCustomisationDetails> customisationDetails = instamartItemVariation2.getCustomisationDetails();
                                String name = variationI0.isPrintItem() ? variationI0.getName() : next3.getName();
                                Variation variationCopy = variationI0.copy(((-9) & 1) != 0 ? variationI0.itemId : null, ((-9) & 2) != 0 ? variationI0.spinId : null, ((-9) & 4) != 0 ? variationI0.storeId : null, ((-9) & 8) != 0 ? variationI0.name : name == null ? "" : name, ((-9) & 16) != 0 ? variationI0.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationI0.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationI0.subCategoryType : null, ((-9) & 128) != 0 ? variationI0.brandName : null, ((-9) & 256) != 0 ? variationI0.images : null, ((-9) & 512) != 0 ? variationI0.mediaItems : null, ((-9) & 1024) != 0 ? variationI0.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationI0.isSuperSaver : false, ((-9) & 4096) != 0 ? variationI0.price : null, ((-9) & 8192) != 0 ? variationI0.category : null, ((-9) & 16384) != 0 ? variationI0.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationI0.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationI0.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationI0.weightInfo : null, ((-9) & 262144) != 0 ? variationI0.inStock : false, ((-9) & 524288) != 0 ? variationI0.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationI0.isStockLimited : false, ((-9) & 2097152) != 0 ? variationI0.shipmentId : null, ((-9) & 4194304) != 0 ? variationI0.shortDescription : null, ((-9) & 8388608) != 0 ? variationI0.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationI0.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationI0.isRxRequired : false, ((-9) & 67108864) != 0 ? variationI0.isKycRequired : false, ((-9) & 134217728) != 0 ? variationI0.rxTag : null, ((-9) & 268435456) != 0 ? variationI0.healthTag : null, ((-9) & 536870912) != 0 ? variationI0.defaultTag : null, ((-9) & 1073741824) != 0 ? variationI0.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationI0.attributeTags : null, (131071 & 1) != 0 ? variationI0.isPrintItem : false, (131071 & 2) != 0 ? variationI0.printAttributes : null, (131071 & 4) != 0 ? variationI0.sla : null, (131071 & 8) != 0 ? variationI0.instamartProductRating : null, (131071 & 16) != 0 ? variationI0.isWishListed : false, (131071 & 32) != 0 ? variationI0.aiAttributeTags : null, (131071 & 64) != 0 ? variationI0.emiInfo : null, (131071 & 128) != 0 ? variationI0.offerPanels : null, (131071 & 256) != 0 ? variationI0.offerCallout : null, (131071 & 512) != 0 ? variationI0.stealDealInfo : null, (131071 & 1024) != 0 ? variationI0.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationI0.obdCallOut : null, (131071 & 4096) != 0 ? variationI0.prebookInfo : null, (131071 & 8192) != 0 ? variationI0.quantityLeftText : null, (131071 & 16384) != 0 ? variationI0.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationI0.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationI0.styleAttributes : null);
                                Boolean freebie = next3.getFreebie();
                                boolean zBooleanValue2 = freebie != null ? freebie.booleanValue() : false;
                                String unavailableErrorMsg = getIMCartData.getUnavailableErrorMsg();
                                InstamartItemMetadata metadata6 = next3.getMetadata();
                                in.swiggy.android.imCart.data.l lVarF = in.swiggy.android.imCart.utils.a.f(variationCopy, productId, zBooleanValue2, 0, itemType, unavailableErrorMsg, parentProductId, metadata6 != null ? metadata6.getFlashSaleSubText() : null, null, 132);
                                int i2 = (int) d2;
                                String itemType2 = next3.getItemType();
                                String freebieType = next3.getFreebieType();
                                String adTrackingId = next3.getAdTrackingId();
                                InstamartItemMetadata metadata7 = next3.getMetadata();
                                QuantityThresholdHalfCard quantityThresholdHalfCard = metadata7 != null ? metadata7.getQuantityThresholdHalfCard() : null;
                                if (customisationDetails != null) {
                                    List<InstamartItemCustomisationDetails> list2 = customisationDetails;
                                    ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
                                    for (InstamartItemCustomisationDetails instamartItemCustomisationDetails : list2) {
                                        String recipientType = instamartItemCustomisationDetails.getRecipientType();
                                        if (recipientType == null || (string = StringsKt.u0(recipientType).toString()) == null) {
                                            upperCase = null;
                                        } else {
                                            upperCase = string.toUpperCase(Locale.ROOT);
                                            upperCase.getClass();
                                        }
                                        String str = upperCase == null ? "" : upperCase;
                                        String recipientNumber = instamartItemCustomisationDetails.getRecipientNumber();
                                        String str2 = recipientNumber == null ? "" : recipientNumber;
                                        String message = instamartItemCustomisationDetails.getMessage();
                                        String str3 = message == null ? "" : message;
                                        String themeId = instamartItemCustomisationDetails.getThemeId();
                                        String str4 = themeId == null ? "" : themeId;
                                        String recipientName = instamartItemCustomisationDetails.getRecipientName();
                                        String str5 = recipientName == null ? "" : recipientName;
                                        String imageUrl = instamartItemCustomisationDetails.getImageUrl();
                                        arrayList2.add(new o(str2, str3, str4, str5, str, imageUrl == null ? "" : imageUrl));
                                    }
                                    list = arrayList2;
                                } else {
                                    list = null;
                                }
                                if (list == null) {
                                    list = EmptyList.f87280a;
                                }
                                arrayList.add(in.swiggy.android.imCart.data.l.a(lVarF, iIntValue2, null, giftBagType, itemType2, i2, additionalInfo, adTrackingId, quantityThresholdHalfCard, freebieType, list, 1693));
                            }
                        } else {
                            it = it2;
                        }
                    }
                    it2 = it;
                }
            }
        }
        ArrayList arrayList3 = mVar.f54253c;
        InstamartCoupon coupon = getIMCartData.getCoupon();
        String coupon2 = coupon != null ? coupon.getCoupon() : null;
        InstamartSuperData superData = getIMCartData.getSuperData();
        String subscriptionPlanId = superData != null ? superData.getSubscriptionPlanId() : null;
        InstamartMetaData metaData2 = getIMCartData.getMetaData();
        Boolean contactlessDelivery = (metaData2 == null || (values3 = metaData2.getValues()) == null) ? null : values3.getContactlessDelivery();
        String addressId = getIMCartData.getAddressId();
        String str6 = coupon2;
        String str7 = subscriptionPlanId;
        Boolean bool = contactlessDelivery;
        String deliveryType = getIMCartData.getDeliveryType();
        String slotId = getIMCartData.getSlotId();
        String str8 = slotId != null ? slotId : "";
        InstamartMetaData metaData3 = getIMCartData.getMetaData();
        Boolean ageConsent = (metaData3 == null || (values2 = metaData3.getValues()) == null) ? null : values2.getAgeConsent();
        PackagingInfo packagingInfo = getIMCartData.getPackagingInfo();
        Boolean useReusablePackaging = packagingInfo != null ? packagingInfo.getUseReusablePackaging() : null;
        InstamartMetaData metaData4 = getIMCartData.getMetaData();
        return new i(arrayList3, arrayList, str6, str7, bool, addressId, deliveryType, str8, ageConsent, useReusablePackaging, (metaData4 == null || (values = metaData4.getValues()) == null) ? null : values.getUseGiftBagPackaging(), getIMCartData.getMaxSaverUnlocked(), getIMCartData.getTotalItemCount(), (List) null, 8192);
    }
}
