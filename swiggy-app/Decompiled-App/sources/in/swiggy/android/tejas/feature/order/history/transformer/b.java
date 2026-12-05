package in.swiggy.android.tejas.feature.order.history.transformer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.gandalf.widgets.v2.Attributes;
import com.swiggy.gandalf.widgets.v2.CartItemAddon;
import com.swiggy.gandalf.widgets.v2.CartItemVariant;
import com.swiggy.gandalf.widgets.v2.CategoryDetails;
import com.swiggy.gandalf.widgets.v2.MealGroup;
import com.swiggy.gandalf.widgets.v2.MealItem;
import com.swiggy.gandalf.widgets.v2.OrderDetails;
import com.swiggy.gandalf.widgets.v2.OrderItem;
import com.swiggy.gandalf.widgets.v2.PastOrderCTA;
import com.swiggy.gandalf.widgets.v2.PastOrderCTAEnum;
import com.swiggy.gandalf.widgets.v2.RatingCTAMeta;
import com.swiggy.gandalf.widgets.v2.RatingInfo;
import com.swiggy.gandalf.widgets.v2.RefundDetailsCTAMeta;
import com.swiggy.gandalf.widgets.v2.ReorderCTAMeta;
import com.swiggy.gandalf.widgets.v2.Shipment;
import com.swiggy.gandalf.widgets.v2.SpiceLevel;
import com.swiggy.gandalf.widgets.v2.VegClassifier;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuAttributes;
import in.swiggy.android.tejas.feature.order.history.model.h;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.models.order.i;
import in.swiggy.android.tejas.oldapi.models.order.k;
import in.swiggy.android.tejas.oldapi.models.order.l;
import in.swiggy.android.tejas.oldapi.models.order.m;
import in.swiggy.android.tejas.oldapi.models.order.o;
import in.swiggy.android.tejas.oldapi.models.order.p;
import in.swiggy.android.tejas.oldapi.models.order.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final a Companion = new a(0);
    public static final double DEFAULT_DOUBLE = 0.0d;
    public static final int DEFAULT_INT = 0;

    public static in.swiggy.android.tejas.feature.order.history.model.b a(PastOrderCTA pastOrderCTA) {
        ReorderCTAMeta reorder_meta = pastOrderCTA.getReorder_meta();
        RatingCTAMeta rate_delivery_meta = pastOrderCTA.getRate_delivery_meta();
        RatingCTAMeta rate_food_meta = pastOrderCTA.getRate_food_meta();
        RatingCTAMeta rate_order_meta = pastOrderCTA.getRate_order_meta();
        RefundDetailsCTAMeta refund_details_meta = pastOrderCTA.getRefund_details_meta();
        if (reorder_meta == null) {
            if (rate_delivery_meta != null) {
                return c(rate_delivery_meta);
            }
            if (rate_food_meta != null) {
                return c(rate_food_meta);
            }
            if (rate_order_meta != null) {
                return c(rate_order_meta);
            }
            if (refund_details_meta != null) {
                return new in.swiggy.android.tejas.feature.order.history.model.b.c(refund_details_meta.getComposite_refund_id());
            }
            return null;
        }
        List<OrderItem> order_items = reorder_meta.getOrder_items();
        ArrayList arrayList = new ArrayList(b0.q(order_items, 10));
        Iterator<T> it = order_items.iterator();
        while (it.hasNext()) {
            arrayList.add(b((OrderItem) it.next()));
        }
        List<MealItem> meal_items = reorder_meta.getMeal_items();
        ArrayList arrayList2 = new ArrayList(b0.q(meal_items, 10));
        for (MealItem mealItem : meal_items) {
            l lVar = new l();
            List<MealGroup> groups = mealItem.getGroups();
            ArrayList arrayList3 = new ArrayList(b0.q(groups, 10));
            for (MealGroup mealGroup : groups) {
                m mVar = new m();
                mVar.mMealGroupId = String.valueOf(mealGroup.getGroup_id());
                List<OrderItem> items = mealGroup.getItems();
                ArrayList arrayList4 = new ArrayList(b0.q(items, 10));
                Iterator<T> it2 = items.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(b((OrderItem) it2.next()));
                }
                mVar.mGroupMealItems = arrayList4;
                arrayList3.add(mVar);
            }
            lVar.mMealItems = arrayList3;
            arrayList2.add(lVar);
        }
        return new in.swiggy.android.tejas.feature.order.history.model.b.C0118b(arrayList, arrayList2, reorder_meta.getRestaurant_cover_image_id());
    }

    public static in.swiggy.android.tejas.oldapi.models.order.OrderItem b(OrderItem orderItem) {
        VegClassifier veg_classifier;
        SpiceLevel spice_level;
        in.swiggy.android.tejas.oldapi.models.order.OrderItem orderItem2 = new in.swiggy.android.tejas.oldapi.models.order.OrderItem();
        orderItem2.mId = Integer.parseInt(orderItem.getItem_id());
        Integer intOrNull = StringsKt.toIntOrNull(orderItem.getQuantity());
        orderItem2.mQuantity = intOrNull != null ? intOrNull.intValue() : 0;
        orderItem2.mMenuItemName = orderItem.getName();
        Double dF = w.f(orderItem.getTotal());
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        orderItem2.mTotal = dF != null ? dF.doubleValue() : 0.0d;
        orderItem2.mIsVeg = orderItem.getIs_veg();
        Double dF2 = w.f(orderItem.getSubtotal());
        orderItem2.mSubtotal = dF2 != null ? dF2.doubleValue() : 0.0d;
        Double dF3 = w.f(orderItem.getPacking_charges());
        if (dF3 != null) {
            dDoubleValue = dF3.doubleValue();
        }
        orderItem2.mPackingCharges = dDoubleValue;
        List<CartItemVariant> variants = orderItem.getVariants();
        ArrayList arrayList = new ArrayList(b0.q(variants, 10));
        for (CartItemVariant cartItemVariant : variants) {
            q qVar = new q();
            qVar.mGroupId = String.valueOf(cartItemVariant.getGroup_id());
            qVar.mVariationId = String.valueOf(cartItemVariant.getVariation_id());
            qVar.mPrice = cartItemVariant.getPrice();
            qVar.mName = cartItemVariant.getName();
            arrayList.add(qVar);
        }
        orderItem2.mVariants = arrayList;
        List<CartItemAddon> addons = orderItem.getAddons();
        ArrayList arrayList2 = new ArrayList(b0.q(addons, 10));
        for (CartItemAddon cartItemAddon : addons) {
            i iVar = new i();
            iVar.mGroupId = String.valueOf(cartItemAddon.getGroup_id());
            iVar.mPrice = cartItemAddon.getPrice();
            iVar.mChoiceId = String.valueOf(cartItemAddon.getChoice_id());
            iVar.mName = cartItemAddon.getName();
            arrayList2.add(iVar);
        }
        orderItem2.mAddons = arrayList2;
        orderItem2.mRewardType = orderItem.getReward_type();
        orderItem2.mItemType = orderItem.getItem_type();
        MenuAttributes menuAttributes = new MenuAttributes();
        Attributes attributes = orderItem.getAttributes();
        if (attributes == null || (veg_classifier = attributes.getVeg_classifier()) == null) {
            veg_classifier = VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE;
        }
        menuAttributes.vegClassifier = veg_classifier.toString();
        Attributes attributes2 = orderItem.getAttributes();
        if (attributes2 == null || (spice_level = attributes2.getSpice_level()) == null) {
            spice_level = SpiceLevel.SPICE_LEVEL_INVALID.INSTANCE;
        }
        menuAttributes.spiceLevel = spice_level.toString();
        Attributes attributes3 = orderItem.getAttributes();
        String portion_size = attributes3 != null ? attributes3.getPortion_size() : null;
        if (portion_size == null) {
            portion_size = "";
        }
        menuAttributes.portionSize = portion_size;
        Attributes attributes4 = orderItem.getAttributes();
        String accompaniments = attributes4 != null ? attributes4.getAccompaniments() : null;
        if (accompaniments == null) {
            accompaniments = "";
        }
        menuAttributes.accompaniments = accompaniments;
        orderItem2.itemAttributes = menuAttributes;
        in.swiggy.android.tejas.feature.order.legacy.model.f fVar = new in.swiggy.android.tejas.feature.order.legacy.model.f(0);
        CategoryDetails category_details = orderItem.getCategory_details();
        String category = category_details != null ? category_details.getCategory() : null;
        if (category == null) {
            category = "";
        }
        fVar.b(category);
        CategoryDetails category_details2 = orderItem.getCategory_details();
        String sub_category = category_details2 != null ? category_details2.getSub_category() : null;
        fVar.c(sub_category != null ? sub_category : "");
        orderItem2.categoryDetails = fVar;
        return orderItem2;
    }

    public static in.swiggy.android.tejas.feature.order.history.model.b.a c(RatingCTAMeta ratingCTAMeta) {
        String rating_type = ratingCTAMeta.getRating_type();
        return new in.swiggy.android.tejas.feature.order.history.model.b.a(ratingCTAMeta.getRating(), rating_type, ratingCTAMeta.getRating_title(), ratingCTAMeta.getRate_all());
    }

    public static Order d(OrderDetails orderDetails) {
        RatingInfo delivery_rating;
        RatingInfo food_rating;
        Unit unit;
        orderDetails.getClass();
        Order order = new Order();
        order.mRestaurantAreaName = orderDetails.getRestaurant_area_name();
        order.mOrderId = orderDetails.getOrder_id();
        order.mRestaurantId = orderDetails.getRestaurant_id();
        long brand_id = orderDetails.getBrand_id();
        Long lValueOf = Long.valueOf(brand_id);
        if (brand_id <= 0) {
            lValueOf = null;
        }
        order.brandId = lValueOf != null ? String.valueOf(lValueOf.longValue()) : null;
        order.mRestaurantName = orderDetails.getRestaurant_name();
        order.mOrderStatus = orderDetails.getOrder_status();
        order.mOrderDeliveryStatus = orderDetails.getOrder_delivery_status();
        order.categoryInfo = orderDetails.getCategory_info();
        RatingInfo food_rating2 = orderDetails.getFood_rating();
        String strValueOf = String.valueOf(food_rating2 != null ? food_rating2.getRating() : 0);
        RatingInfo food_rating3 = orderDetails.getFood_rating();
        String rating_text = food_rating3 != null ? food_rating3.getRating_text() : null;
        if (rating_text == null) {
            rating_text = "";
        }
        o oVar = new o(strValueOf, rating_text);
        RatingInfo delivery_rating2 = orderDetails.getDelivery_rating();
        String strValueOf2 = String.valueOf(delivery_rating2 != null ? delivery_rating2.getRating() : 0);
        RatingInfo delivery_rating3 = orderDetails.getDelivery_rating();
        String rating_text2 = delivery_rating3 != null ? delivery_rating3.getRating_text() : null;
        if (rating_text2 == null) {
            rating_text2 = "";
        }
        o oVar2 = new o(strValueOf2, rating_text2);
        RatingInfo delivery_rating4 = orderDetails.getDelivery_rating();
        String asset_id = delivery_rating4 != null ? delivery_rating4.getAsset_id() : null;
        if (asset_id == null) {
            asset_id = "";
        }
        order.orderRatingMeta = new p(oVar, oVar2, asset_id);
        String order_total = orderDetails.getOrder_total();
        String ordered_items = orderDetails.getOrdered_items();
        String ordered_time = orderDetails.getOrdered_time();
        boolean is_active_order = orderDetails.getIs_active_order();
        RatingInfo food_rating4 = orderDetails.getFood_rating();
        boolean zIs_rating_applicable = food_rating4 != null ? food_rating4.getIs_rating_applicable() : false;
        RatingInfo food_rating5 = orderDetails.getFood_rating();
        String text = food_rating5 != null ? food_rating5.getText() : null;
        String str = text == null ? "" : text;
        RatingInfo food_rating6 = orderDetails.getFood_rating();
        int rating = food_rating6 != null ? food_rating6.getRating() : 0;
        RatingInfo food_rating7 = orderDetails.getFood_rating();
        String rating_text3 = food_rating7 != null ? food_rating7.getRating_text() : null;
        String str2 = rating_text3 == null ? "" : rating_text3;
        RatingInfo food_rating8 = orderDetails.getFood_rating();
        String asset_id2 = food_rating8 != null ? food_rating8.getAsset_id() : null;
        h hVar = new h(str, str2, rating, asset_id2 == null ? "" : asset_id2, zIs_rating_applicable);
        RatingInfo delivery_rating5 = orderDetails.getDelivery_rating();
        boolean zIs_rating_applicable2 = delivery_rating5 != null ? delivery_rating5.getIs_rating_applicable() : false;
        RatingInfo delivery_rating6 = orderDetails.getDelivery_rating();
        String text2 = delivery_rating6 != null ? delivery_rating6.getText() : null;
        String str3 = text2 == null ? "" : text2;
        RatingInfo delivery_rating7 = orderDetails.getDelivery_rating();
        int rating2 = delivery_rating7 != null ? delivery_rating7.getRating() : 0;
        RatingInfo delivery_rating8 = orderDetails.getDelivery_rating();
        String rating_text4 = delivery_rating8 != null ? delivery_rating8.getRating_text() : null;
        String str4 = rating_text4 == null ? "" : rating_text4;
        RatingInfo delivery_rating9 = orderDetails.getDelivery_rating();
        String asset_id3 = delivery_rating9 != null ? delivery_rating9.getAsset_id() : null;
        h hVar2 = new h(str3, str4, rating2, asset_id3 == null ? "" : asset_id3, zIs_rating_applicable2);
        ArrayList arrayList = new ArrayList();
        List<PastOrderCTA> actions = orderDetails.getActions();
        ArrayList arrayList2 = new ArrayList(b0.q(actions, 10));
        for (PastOrderCTA pastOrderCTA : actions) {
            arrayList2.add(Boolean.valueOf(arrayList.add(new in.swiggy.android.tejas.feature.order.history.model.a(pastOrderCTA.getType(), pastOrderCTA.getPriority(), pastOrderCTA.getTitle(), pastOrderCTA.getSub_title(), pastOrderCTA.getSuper_script_text(), pastOrderCTA.getIs_enabled(), pastOrderCTA.getLink(), a(pastOrderCTA)))));
        }
        order.mPLData = new in.swiggy.android.tejas.feature.order.history.model.f(order_total, ordered_items, ordered_time, is_active_order, hVar, hVar2, arrayList);
        boolean zIs_enabled = false;
        boolean z = false;
        for (PastOrderCTA pastOrderCTA2 : orderDetails.getActions()) {
            if (Intrinsics.e(pastOrderCTA2.getType(), PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_REORDER.INSTANCE)) {
                zIs_enabled = pastOrderCTA2.getIs_enabled();
            } else if (Intrinsics.e(pastOrderCTA2.getType(), PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_HELP.INSTANCE)) {
                z = true;
            }
        }
        k kVar = new k();
        kVar.d(!zIs_enabled);
        kVar.c(!z);
        order.j(kVar);
        ArrayList<in.swiggy.android.tejas.feature.order.history.model.a> arrayListA = order.mPLData.a();
        ArrayList arrayList3 = new ArrayList(b0.q(arrayListA, 10));
        for (in.swiggy.android.tejas.feature.order.history.model.a aVar : arrayListA) {
            if (Intrinsics.e(aVar.c(), PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_REORDER.INSTANCE)) {
                in.swiggy.android.tejas.feature.order.history.model.b bVarA = aVar.a();
                if (bVarA != null) {
                    in.swiggy.android.tejas.feature.order.history.model.b.C0118b c0118b = (in.swiggy.android.tejas.feature.order.history.model.b.C0118b) bVarA;
                    List<in.swiggy.android.tejas.oldapi.models.order.OrderItem> orderItems = c0118b.getOrderItems();
                    if (orderItems == null) {
                        orderItems = new ArrayList<>();
                    }
                    order.mOrderItems = orderItems;
                    List<l> mealItems = c0118b.getMealItems();
                    if (mealItems == null) {
                        mealItems = new ArrayList<>();
                    }
                    order.mMealItems = mealItems;
                    String restaurantCoverImage = c0118b.getRestaurantCoverImage();
                    if (restaurantCoverImage == null) {
                        restaurantCoverImage = " ";
                    }
                    order.mRestaurantCoverImageId = restaurantCoverImage;
                    unit = Unit.f87273a;
                } else {
                    unit = null;
                }
            } else {
                unit = Unit.f87273a;
            }
            arrayList3.add(unit);
        }
        List<Shipment> shipments = orderDetails.getShipments();
        List listJ = a0.j(PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_RATE_ORDER.INSTANCE, PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_RATE_DELIVERY.INSTANCE, PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_RATE_FOOD.INSTANCE);
        ListBuilder listBuilderB = z.b();
        for (Shipment shipment : shipments) {
            h hVar3 = (shipment.getFood_rating() == null || (food_rating = shipment.getFood_rating()) == null) ? null : new h(food_rating.getText(), food_rating.getRating_text(), food_rating.getRating(), food_rating.getAsset_id(), food_rating.getIs_rating_applicable());
            h hVar4 = (shipment.getDelivery_rating() == null || (delivery_rating = shipment.getDelivery_rating()) == null) ? null : new h(delivery_rating.getText(), delivery_rating.getRating_text(), delivery_rating.getRating(), delivery_rating.getAsset_id(), delivery_rating.getIs_rating_applicable());
            String order_id = shipment.getOrder_id();
            String title = shipment.getTitle();
            String order_status = shipment.getOrder_status();
            String ordered_items2 = shipment.getOrdered_items();
            boolean zIs_active_order = shipment.getIs_active_order();
            List<PastOrderCTA> actions2 = shipment.getActions();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : actions2) {
                if (listJ.contains(((PastOrderCTA) obj).getType())) {
                    arrayList4.add(obj);
                }
            }
            PastOrderCTA pastOrderCTA3 = (PastOrderCTA) CollectionsKt.W(0, arrayList4);
            listBuilderB.add(new in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b(order_id, title, order_status, ordered_items2, zIs_active_order, pastOrderCTA3 != null ? new in.swiggy.android.tejas.feature.order.history.model.a(pastOrderCTA3.getType(), pastOrderCTA3.getPriority(), pastOrderCTA3.getTitle(), pastOrderCTA3.getSub_title(), pastOrderCTA3.getSuper_script_text(), pastOrderCTA3.getIs_enabled(), pastOrderCTA3.getLink(), a(pastOrderCTA3)) : null, hVar3, hVar4, 32));
        }
        order.shipments = z.a(listBuilderB);
        return order;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return d((OrderDetails) obj);
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
