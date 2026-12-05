package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.cms.catalogintelligence.entityattributes.v1.ItemCartCategoryType;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class qc extends ProtoAdapter {
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11301. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r52) {
        /*
            Method dump skipped, instruction units count: 1130
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.presentation.food.v2.qc.decode(com.squareup.wire.ProtoReader):java.lang.Object");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StaticDishInfo staticDishInfo = (StaticDishInfo) obj;
        if (!Intrinsics.e(staticDishInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, staticDishInfo.getId());
        }
        if (!Intrinsics.e(staticDishInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, staticDishInfo.getName());
        }
        if (!Intrinsics.e(staticDishInfo.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, staticDishInfo.getCategory());
        }
        if (!Intrinsics.e(staticDishInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, staticDishInfo.getDescription());
        }
        if (!Intrinsics.e(staticDishInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, staticDishInfo.getImage_id());
        }
        if (staticDishInfo.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(staticDishInfo.getIn_stock()));
        }
        if (staticDishInfo.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(staticDishInfo.getIs_veg()));
        }
        if (staticDishInfo.getVariants() != null) {
            Variant.ADAPTER.encodeWithTag(protoWriter, 8, staticDishInfo.getVariants());
        }
        if (staticDishInfo.getVariants_v2() != null) {
            VariantsV2.ADAPTER.encodeWithTag(protoWriter, 9, staticDishInfo.getVariants_v2());
        }
        if (staticDishInfo.getMax_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 10, Integer.valueOf(staticDishInfo.getMax_addons()));
        }
        if (staticDishInfo.getMax_free_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 11, Integer.valueOf(staticDishInfo.getMax_free_addons()));
        }
        AddonGroup.ADAPTER.asRepeated().encodeWithTag(protoWriter, 12, staticDishInfo.getAddons());
        if (staticDishInfo.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(protoWriter, 13, staticDishInfo.getItem_attribute());
        }
        if (staticDishInfo.getRibbon() != null) {
            Ribbon.ADAPTER.encodeWithTag(protoWriter, 14, staticDishInfo.getRibbon());
        }
        if (!Intrinsics.e(staticDishInfo.getReward_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, staticDishInfo.getReward_type());
        }
        if (!Intrinsics.e(staticDishInfo.getRest_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, staticDishInfo.getRest_id());
        }
        if (staticDishInfo.getShow_image()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 17, Boolean.valueOf(staticDishInfo.getShow_image()));
        }
        if (!Intrinsics.e(staticDishInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, staticDishInfo.getType());
        }
        if (!Intrinsics.e(staticDishInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 19, staticDishInfo.getText());
        }
        if (!Intrinsics.e(staticDishInfo.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 20, staticDishInfo.getSub_text());
        }
        if (staticDishInfo.getShow_ribbon()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 21, Boolean.valueOf(staticDishInfo.getShow_ribbon()));
        }
        if (staticDishInfo.getItem_badge() != null) {
            SpecialCategoryTag.ADAPTER.encodeWithTag(protoWriter, 22, staticDishInfo.getItem_badge());
        }
        if (!Intrinsics.e(staticDishInfo.getQuantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 23, staticDishInfo.getQuantity());
        }
        if (!Intrinsics.e(staticDishInfo.getItem_nudge_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 24, staticDishInfo.getItem_nudge_type());
        }
        if (!Intrinsics.e(staticDishInfo.getAlt_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 25, staticDishInfo.getAlt_text());
        }
        if (staticDishInfo.getAccessibility() != null) {
            StaticDishInfo.Accessibility.ADAPTER.encodeWithTag(protoWriter, 26, staticDishInfo.getAccessibility());
        }
        ItemInfoTag.ADAPTER.asRepeated().encodeWithTag(protoWriter, 27, staticDishInfo.getItem_info_tags());
        SpecialCategoryTag.ADAPTER.asRepeated().encodeWithTag(protoWriter, 28, staticDishInfo.getSpecial_category_tags());
        if (staticDishInfo.getIs_healthy()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 29, Boolean.valueOf(staticDishInfo.getIs_healthy()));
        }
        if (!Intrinsics.e(staticDishInfo.getImage_view(), ImageView.IMAGE_VIEW_INVALID.INSTANCE)) {
            ImageView.ADAPTER.encodeWithTag(protoWriter, 30, staticDishInfo.getImage_view());
        }
        if (staticDishInfo.getIs_bestseller()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 31, Boolean.valueOf(staticDishInfo.getIs_bestseller()));
        }
        if (staticDishInfo.getIs_guiltfree()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 32, Boolean.valueOf(staticDishInfo.getIs_guiltfree()));
        }
        if (staticDishInfo.getRatings() != null) {
            Ratings.ADAPTER.encodeWithTag(protoWriter, 33, staticDishInfo.getRatings());
        }
        if (staticDishInfo.getPre_added_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 34, Integer.valueOf(staticDishInfo.getPre_added_quantity()));
        }
        if (!Intrinsics.e(staticDishInfo.getItem_cart_category_type(), ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE)) {
            ItemCartCategoryType.ADAPTER.encodeWithTag(protoWriter, 35, staticDishInfo.getItem_cart_category_type());
        }
        if (staticDishInfo.getIs_kidcategory()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 36, Boolean.valueOf(staticDishInfo.getIs_kidcategory()));
        }
        if (!Intrinsics.e(staticDishInfo.getOut_of_stock_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 37, staticDishInfo.getOut_of_stock_image_id());
        }
        if (!Intrinsics.e(staticDishInfo.getCart_context(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 38, staticDishInfo.getCart_context());
        }
        if (!Intrinsics.e(staticDishInfo.getImage_overlay_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 39, staticDishInfo.getImage_overlay_text());
        }
        if (!Intrinsics.e(staticDishInfo.getBolt_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 40, staticDishInfo.getBolt_image_id());
        }
        ImageBadges.ADAPTER.asRepeated().encodeWithTag(protoWriter, 41, staticDishInfo.getImage_badges());
        if (!Intrinsics.e(staticDishInfo.getParent_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 42, staticDishInfo.getParent_id());
        }
        if (staticDishInfo.getHide_description()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 43, Boolean.valueOf(staticDishInfo.getHide_description()));
        }
        if (staticDishInfo.getDish_of_the_day_presentation() != null) {
            DishOfTheDayPresentation.ADAPTER.encodeWithTag(protoWriter, 44, staticDishInfo.getDish_of_the_day_presentation());
        }
        protoWriter.writeBytes(staticDishInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StaticDishInfo staticDishInfo = (StaticDishInfo) obj;
        int iE = staticDishInfo.unknownFields().e();
        if (!Intrinsics.e(staticDishInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, staticDishInfo.getId());
        }
        if (!Intrinsics.e(staticDishInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, staticDishInfo.getName());
        }
        if (!Intrinsics.e(staticDishInfo.getCategory(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, staticDishInfo.getCategory());
        }
        if (!Intrinsics.e(staticDishInfo.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, staticDishInfo.getDescription());
        }
        if (!Intrinsics.e(staticDishInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, staticDishInfo.getImage_id());
        }
        if (staticDishInfo.getIn_stock() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(staticDishInfo.getIn_stock()));
        }
        if (staticDishInfo.getIs_veg() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(staticDishInfo.getIs_veg()));
        }
        if (staticDishInfo.getVariants() != null) {
            iE += Variant.ADAPTER.encodedSizeWithTag(8, staticDishInfo.getVariants());
        }
        if (staticDishInfo.getVariants_v2() != null) {
            iE += VariantsV2.ADAPTER.encodedSizeWithTag(9, staticDishInfo.getVariants_v2());
        }
        if (staticDishInfo.getMax_addons() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(10, Integer.valueOf(staticDishInfo.getMax_addons()));
        }
        if (staticDishInfo.getMax_free_addons() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(11, Integer.valueOf(staticDishInfo.getMax_free_addons()));
        }
        int iEncodedSizeWithTag = AddonGroup.ADAPTER.asRepeated().encodedSizeWithTag(12, staticDishInfo.getAddons()) + iE;
        if (staticDishInfo.getItem_attribute() != null) {
            iEncodedSizeWithTag += DishAttribute.ADAPTER.encodedSizeWithTag(13, staticDishInfo.getItem_attribute());
        }
        if (staticDishInfo.getRibbon() != null) {
            iEncodedSizeWithTag += Ribbon.ADAPTER.encodedSizeWithTag(14, staticDishInfo.getRibbon());
        }
        if (!Intrinsics.e(staticDishInfo.getReward_type(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(15, staticDishInfo.getReward_type());
        }
        if (!Intrinsics.e(staticDishInfo.getRest_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(16, staticDishInfo.getRest_id());
        }
        if (staticDishInfo.getShow_image()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(17, Boolean.valueOf(staticDishInfo.getShow_image()));
        }
        if (!Intrinsics.e(staticDishInfo.getType(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(18, staticDishInfo.getType());
        }
        if (!Intrinsics.e(staticDishInfo.getText(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(19, staticDishInfo.getText());
        }
        if (!Intrinsics.e(staticDishInfo.getSub_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(20, staticDishInfo.getSub_text());
        }
        if (staticDishInfo.getShow_ribbon()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(21, Boolean.valueOf(staticDishInfo.getShow_ribbon()));
        }
        if (staticDishInfo.getItem_badge() != null) {
            iEncodedSizeWithTag += SpecialCategoryTag.ADAPTER.encodedSizeWithTag(22, staticDishInfo.getItem_badge());
        }
        if (!Intrinsics.e(staticDishInfo.getQuantity(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(23, staticDishInfo.getQuantity());
        }
        if (!Intrinsics.e(staticDishInfo.getItem_nudge_type(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(24, staticDishInfo.getItem_nudge_type());
        }
        if (!Intrinsics.e(staticDishInfo.getAlt_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(25, staticDishInfo.getAlt_text());
        }
        if (staticDishInfo.getAccessibility() != null) {
            iEncodedSizeWithTag += StaticDishInfo.Accessibility.ADAPTER.encodedSizeWithTag(26, staticDishInfo.getAccessibility());
        }
        int iEncodedSizeWithTag2 = SpecialCategoryTag.ADAPTER.asRepeated().encodedSizeWithTag(28, staticDishInfo.getSpecial_category_tags()) + ItemInfoTag.ADAPTER.asRepeated().encodedSizeWithTag(27, staticDishInfo.getItem_info_tags()) + iEncodedSizeWithTag;
        if (staticDishInfo.getIs_healthy()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(29, Boolean.valueOf(staticDishInfo.getIs_healthy()));
        }
        if (!Intrinsics.e(staticDishInfo.getImage_view(), ImageView.IMAGE_VIEW_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += ImageView.ADAPTER.encodedSizeWithTag(30, staticDishInfo.getImage_view());
        }
        if (staticDishInfo.getIs_bestseller()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(31, Boolean.valueOf(staticDishInfo.getIs_bestseller()));
        }
        if (staticDishInfo.getIs_guiltfree()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(32, Boolean.valueOf(staticDishInfo.getIs_guiltfree()));
        }
        if (staticDishInfo.getRatings() != null) {
            iEncodedSizeWithTag2 += Ratings.ADAPTER.encodedSizeWithTag(33, staticDishInfo.getRatings());
        }
        if (staticDishInfo.getPre_added_quantity() != 0) {
            iEncodedSizeWithTag2 += ProtoAdapter.INT32.encodedSizeWithTag(34, Integer.valueOf(staticDishInfo.getPre_added_quantity()));
        }
        if (!Intrinsics.e(staticDishInfo.getItem_cart_category_type(), ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += ItemCartCategoryType.ADAPTER.encodedSizeWithTag(35, staticDishInfo.getItem_cart_category_type());
        }
        if (staticDishInfo.getIs_kidcategory()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(36, Boolean.valueOf(staticDishInfo.getIs_kidcategory()));
        }
        if (!Intrinsics.e(staticDishInfo.getOut_of_stock_image_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(37, staticDishInfo.getOut_of_stock_image_id());
        }
        if (!Intrinsics.e(staticDishInfo.getCart_context(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(38, staticDishInfo.getCart_context());
        }
        if (!Intrinsics.e(staticDishInfo.getImage_overlay_text(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(39, staticDishInfo.getImage_overlay_text());
        }
        if (!Intrinsics.e(staticDishInfo.getBolt_image_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(40, staticDishInfo.getBolt_image_id());
        }
        int iEncodedSizeWithTag3 = ImageBadges.ADAPTER.asRepeated().encodedSizeWithTag(41, staticDishInfo.getImage_badges()) + iEncodedSizeWithTag2;
        if (!Intrinsics.e(staticDishInfo.getParent_id(), "")) {
            iEncodedSizeWithTag3 += ProtoAdapter.STRING.encodedSizeWithTag(42, staticDishInfo.getParent_id());
        }
        if (staticDishInfo.getHide_description()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(43, Boolean.valueOf(staticDishInfo.getHide_description()));
        }
        return staticDishInfo.getDish_of_the_day_presentation() != null ? DishOfTheDayPresentation.ADAPTER.encodedSizeWithTag(44, staticDishInfo.getDish_of_the_day_presentation()) + iEncodedSizeWithTag3 : iEncodedSizeWithTag3;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StaticDishInfo staticDishInfo = (StaticDishInfo) obj;
        Variant variants = staticDishInfo.getVariants();
        Variant variantRedact = variants != null ? Variant.ADAPTER.redact(variants) : null;
        VariantsV2 variants_v2 = staticDishInfo.getVariants_v2();
        VariantsV2 variantsV2Redact = variants_v2 != null ? VariantsV2.ADAPTER.redact(variants_v2) : null;
        List listM256redactElements = Internal.m256redactElements(staticDishInfo.getAddons(), AddonGroup.ADAPTER);
        DishAttribute item_attribute = staticDishInfo.getItem_attribute();
        DishAttribute dishAttributeRedact = item_attribute != null ? DishAttribute.ADAPTER.redact(item_attribute) : null;
        Ribbon ribbon = staticDishInfo.getRibbon();
        Ribbon ribbonRedact = ribbon != null ? Ribbon.ADAPTER.redact(ribbon) : null;
        SpecialCategoryTag item_badge = staticDishInfo.getItem_badge();
        SpecialCategoryTag specialCategoryTagRedact = item_badge != null ? SpecialCategoryTag.ADAPTER.redact(item_badge) : null;
        StaticDishInfo.Accessibility accessibility = staticDishInfo.getAccessibility();
        StaticDishInfo.Accessibility accessibilityRedact = accessibility != null ? StaticDishInfo.Accessibility.ADAPTER.redact(accessibility) : null;
        List listM256redactElements2 = Internal.m256redactElements(staticDishInfo.getItem_info_tags(), ItemInfoTag.ADAPTER);
        List listM256redactElements3 = Internal.m256redactElements(staticDishInfo.getSpecial_category_tags(), SpecialCategoryTag.ADAPTER);
        Ratings ratings = staticDishInfo.getRatings();
        Ratings ratingsRedact = ratings != null ? Ratings.ADAPTER.redact(ratings) : null;
        List listM256redactElements4 = Internal.m256redactElements(staticDishInfo.getImage_badges(), ImageBadges.ADAPTER);
        DishOfTheDayPresentation dish_of_the_day_presentation = staticDishInfo.getDish_of_the_day_presentation();
        return StaticDishInfo.a(staticDishInfo, variantRedact, variantsV2Redact, listM256redactElements, dishAttributeRedact, ribbonRedact, specialCategoryTagRedact, accessibilityRedact, listM256redactElements2, listM256redactElements3, ratingsRedact, listM256redactElements4, dish_of_the_day_presentation != null ? DishOfTheDayPresentation.ADAPTER.redact(dish_of_the_day_presentation) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StaticDishInfo staticDishInfo = (StaticDishInfo) obj;
        reverseProtoWriter.writeBytes(staticDishInfo.unknownFields());
        if (staticDishInfo.getDish_of_the_day_presentation() != null) {
            DishOfTheDayPresentation.ADAPTER.encodeWithTag(reverseProtoWriter, 44, staticDishInfo.getDish_of_the_day_presentation());
        }
        if (staticDishInfo.getHide_description()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 43, Boolean.valueOf(staticDishInfo.getHide_description()));
        }
        if (!Intrinsics.e(staticDishInfo.getParent_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 42, staticDishInfo.getParent_id());
        }
        ImageBadges.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 41, staticDishInfo.getImage_badges());
        if (!Intrinsics.e(staticDishInfo.getBolt_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 40, staticDishInfo.getBolt_image_id());
        }
        if (!Intrinsics.e(staticDishInfo.getImage_overlay_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 39, staticDishInfo.getImage_overlay_text());
        }
        if (!Intrinsics.e(staticDishInfo.getCart_context(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 38, staticDishInfo.getCart_context());
        }
        if (!Intrinsics.e(staticDishInfo.getOut_of_stock_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 37, staticDishInfo.getOut_of_stock_image_id());
        }
        if (staticDishInfo.getIs_kidcategory()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 36, Boolean.valueOf(staticDishInfo.getIs_kidcategory()));
        }
        if (!Intrinsics.e(staticDishInfo.getItem_cart_category_type(), ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE)) {
            ItemCartCategoryType.ADAPTER.encodeWithTag(reverseProtoWriter, 35, staticDishInfo.getItem_cart_category_type());
        }
        if (staticDishInfo.getPre_added_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 34, Integer.valueOf(staticDishInfo.getPre_added_quantity()));
        }
        if (staticDishInfo.getRatings() != null) {
            Ratings.ADAPTER.encodeWithTag(reverseProtoWriter, 33, staticDishInfo.getRatings());
        }
        if (staticDishInfo.getIs_guiltfree()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 32, Boolean.valueOf(staticDishInfo.getIs_guiltfree()));
        }
        if (staticDishInfo.getIs_bestseller()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 31, Boolean.valueOf(staticDishInfo.getIs_bestseller()));
        }
        if (!Intrinsics.e(staticDishInfo.getImage_view(), ImageView.IMAGE_VIEW_INVALID.INSTANCE)) {
            ImageView.ADAPTER.encodeWithTag(reverseProtoWriter, 30, staticDishInfo.getImage_view());
        }
        if (staticDishInfo.getIs_healthy()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 29, Boolean.valueOf(staticDishInfo.getIs_healthy()));
        }
        ProtoAdapter<SpecialCategoryTag> protoAdapter = SpecialCategoryTag.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 28, staticDishInfo.getSpecial_category_tags());
        ItemInfoTag.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 27, staticDishInfo.getItem_info_tags());
        if (staticDishInfo.getAccessibility() != null) {
            StaticDishInfo.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 26, staticDishInfo.getAccessibility());
        }
        if (!Intrinsics.e(staticDishInfo.getAlt_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 25, staticDishInfo.getAlt_text());
        }
        if (!Intrinsics.e(staticDishInfo.getItem_nudge_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 24, staticDishInfo.getItem_nudge_type());
        }
        if (!Intrinsics.e(staticDishInfo.getQuantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 23, staticDishInfo.getQuantity());
        }
        if (staticDishInfo.getItem_badge() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 22, staticDishInfo.getItem_badge());
        }
        if (staticDishInfo.getShow_ribbon()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 21, Boolean.valueOf(staticDishInfo.getShow_ribbon()));
        }
        if (!Intrinsics.e(staticDishInfo.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 20, staticDishInfo.getSub_text());
        }
        if (!Intrinsics.e(staticDishInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 19, staticDishInfo.getText());
        }
        if (!Intrinsics.e(staticDishInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, staticDishInfo.getType());
        }
        if (staticDishInfo.getShow_image()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 17, Boolean.valueOf(staticDishInfo.getShow_image()));
        }
        if (!Intrinsics.e(staticDishInfo.getRest_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, staticDishInfo.getRest_id());
        }
        if (!Intrinsics.e(staticDishInfo.getReward_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, staticDishInfo.getReward_type());
        }
        if (staticDishInfo.getRibbon() != null) {
            Ribbon.ADAPTER.encodeWithTag(reverseProtoWriter, 14, staticDishInfo.getRibbon());
        }
        if (staticDishInfo.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(reverseProtoWriter, 13, staticDishInfo.getItem_attribute());
        }
        AddonGroup.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 12, staticDishInfo.getAddons());
        if (staticDishInfo.getMax_free_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 11, Integer.valueOf(staticDishInfo.getMax_free_addons()));
        }
        if (staticDishInfo.getMax_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 10, Integer.valueOf(staticDishInfo.getMax_addons()));
        }
        if (staticDishInfo.getVariants_v2() != null) {
            VariantsV2.ADAPTER.encodeWithTag(reverseProtoWriter, 9, staticDishInfo.getVariants_v2());
        }
        if (staticDishInfo.getVariants() != null) {
            Variant.ADAPTER.encodeWithTag(reverseProtoWriter, 8, staticDishInfo.getVariants());
        }
        if (staticDishInfo.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(staticDishInfo.getIs_veg()));
        }
        if (staticDishInfo.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(staticDishInfo.getIn_stock()));
        }
        if (!Intrinsics.e(staticDishInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, staticDishInfo.getImage_id());
        }
        if (!Intrinsics.e(staticDishInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, staticDishInfo.getDescription());
        }
        if (!Intrinsics.e(staticDishInfo.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, staticDishInfo.getCategory());
        }
        if (!Intrinsics.e(staticDishInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, staticDishInfo.getName());
        }
        if (Intrinsics.e(staticDishInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, staticDishInfo.getId());
    }
}
