package com.swiggy.gandalf.widgets.v2;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class rg extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26838a;

    public rg(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.OrderItem", syntax, (Object) null, "swiggy/gandalf/widgets/v2/order_details.proto");
        this.f26838a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(19));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        String strDecode12 = strDecode11;
        String strDecode13 = strDecode12;
        String strDecode14 = strDecode13;
        String strDecode15 = strDecode14;
        String strDecode16 = strDecode15;
        String strDecode17 = strDecode16;
        String strDecode18 = strDecode17;
        String strDecode19 = strDecode18;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        int iIntValue = 0;
        long jLongValue = 0;
        CategoryDetails categoryDetailsDecode = null;
        EntityCharges entityChargesDecode = null;
        EntityTaxDefinition entityTaxDefinitionDecode = null;
        EntityGSTDetails entityGSTDetailsDecode = null;
        Attributes attributesDecode = null;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 0.0f;
        float fFloatValue5 = 0.0f;
        float fFloatValue6 = 0.0f;
        float fFloatValue7 = 0.0f;
        float fFloatValue8 = 0.0f;
        float fFloatValue9 = 0.0f;
        String strDecode20 = strDecode19;
        String strDecode21 = strDecode20;
        String strDecode22 = strDecode21;
        String strDecode23 = strDecode22;
        String strDecode24 = strDecode23;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode20;
            if (iNextTag == -1) {
                return new OrderItem(strDecode19, zBooleanValue, str, jLongValue, strDecode21, linkedHashMap, strDecode22, strDecode23, strDecode24, strDecode, arrayList, arrayList2, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, strDecode8, strDecode9, strDecode10, categoryDetailsDecode, strDecode11, strDecode12, entityChargesDecode, entityTaxDefinitionDecode, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, fFloatValue6, fFloatValue7, fFloatValue8, fFloatValue9, entityGSTDetailsDecode, strDecode13, strDecode14, strDecode15, strDecode16, strDecode17, strDecode18, zBooleanValue2, attributesDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode19 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 2:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode20 = str;
                    break;
                case 3:
                    strDecode20 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode20 = str;
                    break;
                case 5:
                    strDecode21 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 6:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26838a.getF87262a()).decode(protoReader));
                    strDecode20 = str;
                    break;
                case 7:
                    strDecode22 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 8:
                    strDecode23 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 9:
                    strDecode24 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 10:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 11:
                    arrayList.add(CartItemVariant.ADAPTER.decode(protoReader));
                    strDecode20 = str;
                    break;
                case 12:
                    arrayList2.add(CartItemAddon.ADAPTER.decode(protoReader));
                    strDecode20 = str;
                    break;
                case 13:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 14:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 15:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 16:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 17:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 18:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 20:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 21:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 22:
                    categoryDetailsDecode = CategoryDetails.ADAPTER.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 23:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 24:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 25:
                    entityChargesDecode = EntityCharges.ADAPTER.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 26:
                    entityTaxDefinitionDecode = EntityTaxDefinition.ADAPTER.decode(protoReader);
                    strDecode20 = str;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    strDecode20 = str;
                    break;
                case 28:
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    strDecode20 = str;
                    break;
                case 29:
                    fFloatValue3 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    strDecode20 = str;
                    break;
                case 30:
                    fFloatValue4 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    strDecode20 = str;
                    break;
                case 31:
                    fFloatValue5 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    strDecode20 = str;
                    break;
                case 32:
                    fFloatValue6 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    strDecode20 = str;
                    break;
                case 33:
                    fFloatValue7 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    strDecode20 = str;
                    break;
                case 34:
                    fFloatValue8 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    strDecode20 = str;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    fFloatValue9 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    strDecode20 = str;
                    break;
                case 36:
                    entityGSTDetailsDecode = EntityGSTDetails.ADAPTER.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 37:
                    strDecode13 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 38:
                    strDecode14 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 39:
                    strDecode15 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 40:
                    strDecode16 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    strDecode17 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 42:
                    strDecode18 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 43:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode20 = str;
                    break;
                case 44:
                    attributesDecode = Attributes.ADAPTER.decode(protoReader);
                    strDecode20 = str;
                    break;
                case 45:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    strDecode20 = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode20 = str;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderItem orderItem = (OrderItem) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!Intrinsics.e(orderItem.getItem_key(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderItem.getItem_key());
        }
        if (orderItem.getHas_variant_v2()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(orderItem.getHas_variant_v2()));
        }
        if (!Intrinsics.e(orderItem.getItem_group_tag_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, orderItem.getItem_group_tag_id());
        }
        if (orderItem.getAdded_by_user_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(orderItem.getAdded_by_user_id()));
        }
        if (!Intrinsics.e(orderItem.getAdded_by_username(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, orderItem.getAdded_by_username());
        }
        ((ProtoAdapter) this.f26838a.getF87262a()).encodeWithTag(protoWriter, 6, orderItem.getGroup_user_item_map());
        if (!Intrinsics.e(orderItem.getItem_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, orderItem.getItem_id());
        }
        if (!Intrinsics.e(orderItem.getExternal_item_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, orderItem.getExternal_item_id());
        }
        if (!Intrinsics.e(orderItem.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, orderItem.getName());
        }
        if (!Intrinsics.e(orderItem.getIs_veg(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, orderItem.getIs_veg());
        }
        CartItemVariant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, orderItem.getVariants());
        CartItemAddon.ADAPTER.asRepeated().encodeWithTag(protoWriter, 12, orderItem.getAddons());
        if (!Intrinsics.e(orderItem.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, orderItem.getImage_id());
        }
        if (!Intrinsics.e(orderItem.getQuantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, orderItem.getQuantity());
        }
        if (!Intrinsics.e(orderItem.getFree_item_quantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, orderItem.getFree_item_quantity());
        }
        if (!Intrinsics.e(orderItem.getTotal(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, orderItem.getTotal());
        }
        if (!Intrinsics.e(orderItem.getSubtotal(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, orderItem.getSubtotal());
        }
        if (!Intrinsics.e(orderItem.getFinal_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, orderItem.getFinal_price());
        }
        if (!Intrinsics.e(orderItem.getBase_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 19, orderItem.getBase_price());
        }
        if (!Intrinsics.e(orderItem.getEffective_item_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 20, orderItem.getEffective_item_price());
        }
        if (!Intrinsics.e(orderItem.getPacking_charges(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, orderItem.getPacking_charges());
        }
        if (orderItem.getCategory_details() != null) {
            CategoryDetails.ADAPTER.encodeWithTag(protoWriter, 22, orderItem.getCategory_details());
        }
        if (!Intrinsics.e(orderItem.getGlobal_main_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 23, orderItem.getGlobal_main_category());
        }
        if (!Intrinsics.e(orderItem.getGlobal_sub_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 24, orderItem.getGlobal_sub_category());
        }
        if (orderItem.getItem_charges() != null) {
            EntityCharges.ADAPTER.encodeWithTag(protoWriter, 25, orderItem.getItem_charges());
        }
        if (orderItem.getItem_tax_expressions() != null) {
            EntityTaxDefinition.ADAPTER.encodeWithTag(protoWriter, 26, orderItem.getItem_tax_expressions());
        }
        if (!Float.valueOf(orderItem.getItem_total_discount()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 27, Float.valueOf(orderItem.getItem_total_discount()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_discount_hit()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 28, Float.valueOf(orderItem.getItem_swiggy_discount_hit()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_discount_hit_effective()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 29, Float.valueOf(orderItem.getItem_swiggy_discount_hit_effective()));
        }
        if (!Float.valueOf(orderItem.getItem_restaurant_discount_hit()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 30, Float.valueOf(orderItem.getItem_restaurant_discount_hit()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_offers_discount()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 31, Float.valueOf(orderItem.getItem_swiggy_offers_discount()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_offers_discount_effective()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 32, Float.valueOf(orderItem.getItem_swiggy_offers_discount_effective()));
        }
        if (!Float.valueOf(orderItem.getItem_restaurant_offers_discount()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 33, Float.valueOf(orderItem.getItem_restaurant_offers_discount()));
        }
        if (!Float.valueOf(orderItem.getItem_alliance_offers_discount()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 34, Float.valueOf(orderItem.getItem_alliance_offers_discount()));
        }
        if (!Float.valueOf(orderItem.getItem_delivery_fee_reversal()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 35, Float.valueOf(orderItem.getItem_delivery_fee_reversal()));
        }
        if (orderItem.getGst_details() != null) {
            EntityGSTDetails.ADAPTER.encodeWithTag(protoWriter, 36, orderItem.getGst_details());
        }
        if (!Intrinsics.e(orderItem.getReward_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 37, orderItem.getReward_type());
        }
        if (!Intrinsics.e(orderItem.getCommission_expression(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 38, orderItem.getCommission_expression());
        }
        if (!Intrinsics.e(orderItem.getItem_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 39, orderItem.getItem_type());
        }
        if (!Intrinsics.e(orderItem.getMeal_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 40, orderItem.getMeal_id());
        }
        if (!Intrinsics.e(orderItem.getMeal_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 41, orderItem.getMeal_name());
        }
        if (!Intrinsics.e(orderItem.getMeal_quantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 42, orderItem.getMeal_quantity());
        }
        if (orderItem.getSingle_variant()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 43, Boolean.valueOf(orderItem.getSingle_variant()));
        }
        if (orderItem.getAttributes() != null) {
            Attributes.ADAPTER.encodeWithTag(protoWriter, 44, orderItem.getAttributes());
        }
        if (orderItem.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 45, Integer.valueOf(orderItem.getIn_stock()));
        }
        protoWriter.writeBytes(orderItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderItem orderItem = (OrderItem) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = orderItem.unknownFields().e();
        if (!Intrinsics.e(orderItem.getItem_key(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, orderItem.getItem_key());
        }
        if (orderItem.getHas_variant_v2()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(orderItem.getHas_variant_v2()));
        }
        if (!Intrinsics.e(orderItem.getItem_group_tag_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, orderItem.getItem_group_tag_id());
        }
        if (orderItem.getAdded_by_user_id() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(orderItem.getAdded_by_user_id()));
        }
        if (!Intrinsics.e(orderItem.getAdded_by_username(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, orderItem.getAdded_by_username());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f26838a.getF87262a()).encodedSizeWithTag(6, orderItem.getGroup_user_item_map()) + iE;
        if (!Intrinsics.e(orderItem.getItem_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, orderItem.getItem_id());
        }
        if (!Intrinsics.e(orderItem.getExternal_item_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, orderItem.getExternal_item_id());
        }
        if (!Intrinsics.e(orderItem.getName(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, orderItem.getName());
        }
        if (!Intrinsics.e(orderItem.getIs_veg(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(10, orderItem.getIs_veg());
        }
        int iEncodedSizeWithTag2 = CartItemAddon.ADAPTER.asRepeated().encodedSizeWithTag(12, orderItem.getAddons()) + CartItemVariant.ADAPTER.asRepeated().encodedSizeWithTag(11, orderItem.getVariants()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(orderItem.getImage_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(13, orderItem.getImage_id());
        }
        if (!Intrinsics.e(orderItem.getQuantity(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(14, orderItem.getQuantity());
        }
        if (!Intrinsics.e(orderItem.getFree_item_quantity(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(15, orderItem.getFree_item_quantity());
        }
        if (!Intrinsics.e(orderItem.getTotal(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(16, orderItem.getTotal());
        }
        if (!Intrinsics.e(orderItem.getSubtotal(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(17, orderItem.getSubtotal());
        }
        if (!Intrinsics.e(orderItem.getFinal_price(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(18, orderItem.getFinal_price());
        }
        if (!Intrinsics.e(orderItem.getBase_price(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(19, orderItem.getBase_price());
        }
        if (!Intrinsics.e(orderItem.getEffective_item_price(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(20, orderItem.getEffective_item_price());
        }
        if (!Intrinsics.e(orderItem.getPacking_charges(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(21, orderItem.getPacking_charges());
        }
        if (orderItem.getCategory_details() != null) {
            iEncodedSizeWithTag2 += CategoryDetails.ADAPTER.encodedSizeWithTag(22, orderItem.getCategory_details());
        }
        if (!Intrinsics.e(orderItem.getGlobal_main_category(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(23, orderItem.getGlobal_main_category());
        }
        if (!Intrinsics.e(orderItem.getGlobal_sub_category(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(24, orderItem.getGlobal_sub_category());
        }
        if (orderItem.getItem_charges() != null) {
            iEncodedSizeWithTag2 += EntityCharges.ADAPTER.encodedSizeWithTag(25, orderItem.getItem_charges());
        }
        if (orderItem.getItem_tax_expressions() != null) {
            iEncodedSizeWithTag2 += EntityTaxDefinition.ADAPTER.encodedSizeWithTag(26, orderItem.getItem_tax_expressions());
        }
        if (!Float.valueOf(orderItem.getItem_total_discount()).equals(fValueOf)) {
            iEncodedSizeWithTag2 += ProtoAdapter.FLOAT.encodedSizeWithTag(27, Float.valueOf(orderItem.getItem_total_discount()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_discount_hit()).equals(fValueOf)) {
            iEncodedSizeWithTag2 += ProtoAdapter.FLOAT.encodedSizeWithTag(28, Float.valueOf(orderItem.getItem_swiggy_discount_hit()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_discount_hit_effective()).equals(fValueOf)) {
            iEncodedSizeWithTag2 += ProtoAdapter.FLOAT.encodedSizeWithTag(29, Float.valueOf(orderItem.getItem_swiggy_discount_hit_effective()));
        }
        if (!Float.valueOf(orderItem.getItem_restaurant_discount_hit()).equals(fValueOf)) {
            iEncodedSizeWithTag2 += ProtoAdapter.FLOAT.encodedSizeWithTag(30, Float.valueOf(orderItem.getItem_restaurant_discount_hit()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_offers_discount()).equals(fValueOf)) {
            iEncodedSizeWithTag2 += ProtoAdapter.FLOAT.encodedSizeWithTag(31, Float.valueOf(orderItem.getItem_swiggy_offers_discount()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_offers_discount_effective()).equals(fValueOf)) {
            iEncodedSizeWithTag2 += ProtoAdapter.FLOAT.encodedSizeWithTag(32, Float.valueOf(orderItem.getItem_swiggy_offers_discount_effective()));
        }
        if (!Float.valueOf(orderItem.getItem_restaurant_offers_discount()).equals(fValueOf)) {
            iEncodedSizeWithTag2 += ProtoAdapter.FLOAT.encodedSizeWithTag(33, Float.valueOf(orderItem.getItem_restaurant_offers_discount()));
        }
        if (!Float.valueOf(orderItem.getItem_alliance_offers_discount()).equals(fValueOf)) {
            iEncodedSizeWithTag2 += ProtoAdapter.FLOAT.encodedSizeWithTag(34, Float.valueOf(orderItem.getItem_alliance_offers_discount()));
        }
        if (!Float.valueOf(orderItem.getItem_delivery_fee_reversal()).equals(fValueOf)) {
            iEncodedSizeWithTag2 += ProtoAdapter.FLOAT.encodedSizeWithTag(35, Float.valueOf(orderItem.getItem_delivery_fee_reversal()));
        }
        if (orderItem.getGst_details() != null) {
            iEncodedSizeWithTag2 += EntityGSTDetails.ADAPTER.encodedSizeWithTag(36, orderItem.getGst_details());
        }
        if (!Intrinsics.e(orderItem.getReward_type(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(37, orderItem.getReward_type());
        }
        if (!Intrinsics.e(orderItem.getCommission_expression(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(38, orderItem.getCommission_expression());
        }
        if (!Intrinsics.e(orderItem.getItem_type(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(39, orderItem.getItem_type());
        }
        if (!Intrinsics.e(orderItem.getMeal_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(40, orderItem.getMeal_id());
        }
        if (!Intrinsics.e(orderItem.getMeal_name(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(41, orderItem.getMeal_name());
        }
        if (!Intrinsics.e(orderItem.getMeal_quantity(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(42, orderItem.getMeal_quantity());
        }
        if (orderItem.getSingle_variant()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(43, Boolean.valueOf(orderItem.getSingle_variant()));
        }
        if (orderItem.getAttributes() != null) {
            iEncodedSizeWithTag2 += Attributes.ADAPTER.encodedSizeWithTag(44, orderItem.getAttributes());
        }
        return orderItem.getIn_stock() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(45, Integer.valueOf(orderItem.getIn_stock())) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderItem orderItem = (OrderItem) obj;
        List listM256redactElements = Internal.m256redactElements(orderItem.getVariants(), CartItemVariant.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(orderItem.getAddons(), CartItemAddon.ADAPTER);
        CategoryDetails category_details = orderItem.getCategory_details();
        CategoryDetails categoryDetailsRedact = category_details != null ? CategoryDetails.ADAPTER.redact(category_details) : null;
        EntityCharges item_charges = orderItem.getItem_charges();
        EntityCharges entityChargesRedact = item_charges != null ? EntityCharges.ADAPTER.redact(item_charges) : null;
        EntityTaxDefinition item_tax_expressions = orderItem.getItem_tax_expressions();
        EntityTaxDefinition entityTaxDefinitionRedact = item_tax_expressions != null ? EntityTaxDefinition.ADAPTER.redact(item_tax_expressions) : null;
        EntityGSTDetails gst_details = orderItem.getGst_details();
        EntityGSTDetails entityGSTDetailsRedact = gst_details != null ? EntityGSTDetails.ADAPTER.redact(gst_details) : null;
        Attributes attributes = orderItem.getAttributes();
        return OrderItem.a(orderItem, listM256redactElements, listM256redactElements2, categoryDetailsRedact, entityChargesRedact, entityTaxDefinitionRedact, entityGSTDetailsRedact, attributes != null ? Attributes.ADAPTER.redact(attributes) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderItem orderItem = (OrderItem) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(orderItem.unknownFields());
        if (orderItem.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 45, Integer.valueOf(orderItem.getIn_stock()));
        }
        if (orderItem.getAttributes() != null) {
            Attributes.ADAPTER.encodeWithTag(reverseProtoWriter, 44, orderItem.getAttributes());
        }
        if (orderItem.getSingle_variant()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 43, Boolean.valueOf(orderItem.getSingle_variant()));
        }
        if (!Intrinsics.e(orderItem.getMeal_quantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 42, orderItem.getMeal_quantity());
        }
        if (!Intrinsics.e(orderItem.getMeal_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 41, orderItem.getMeal_name());
        }
        if (!Intrinsics.e(orderItem.getMeal_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 40, orderItem.getMeal_id());
        }
        if (!Intrinsics.e(orderItem.getItem_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 39, orderItem.getItem_type());
        }
        if (!Intrinsics.e(orderItem.getCommission_expression(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 38, orderItem.getCommission_expression());
        }
        if (!Intrinsics.e(orderItem.getReward_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 37, orderItem.getReward_type());
        }
        if (orderItem.getGst_details() != null) {
            EntityGSTDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 36, orderItem.getGst_details());
        }
        if (!Float.valueOf(orderItem.getItem_delivery_fee_reversal()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 35, Float.valueOf(orderItem.getItem_delivery_fee_reversal()));
        }
        if (!Float.valueOf(orderItem.getItem_alliance_offers_discount()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 34, Float.valueOf(orderItem.getItem_alliance_offers_discount()));
        }
        if (!Float.valueOf(orderItem.getItem_restaurant_offers_discount()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 33, Float.valueOf(orderItem.getItem_restaurant_offers_discount()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_offers_discount_effective()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 32, Float.valueOf(orderItem.getItem_swiggy_offers_discount_effective()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_offers_discount()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 31, Float.valueOf(orderItem.getItem_swiggy_offers_discount()));
        }
        if (!Float.valueOf(orderItem.getItem_restaurant_discount_hit()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 30, Float.valueOf(orderItem.getItem_restaurant_discount_hit()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_discount_hit_effective()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 29, Float.valueOf(orderItem.getItem_swiggy_discount_hit_effective()));
        }
        if (!Float.valueOf(orderItem.getItem_swiggy_discount_hit()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 28, Float.valueOf(orderItem.getItem_swiggy_discount_hit()));
        }
        if (!Float.valueOf(orderItem.getItem_total_discount()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 27, Float.valueOf(orderItem.getItem_total_discount()));
        }
        if (orderItem.getItem_tax_expressions() != null) {
            EntityTaxDefinition.ADAPTER.encodeWithTag(reverseProtoWriter, 26, orderItem.getItem_tax_expressions());
        }
        if (orderItem.getItem_charges() != null) {
            EntityCharges.ADAPTER.encodeWithTag(reverseProtoWriter, 25, orderItem.getItem_charges());
        }
        if (!Intrinsics.e(orderItem.getGlobal_sub_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 24, orderItem.getGlobal_sub_category());
        }
        if (!Intrinsics.e(orderItem.getGlobal_main_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 23, orderItem.getGlobal_main_category());
        }
        if (orderItem.getCategory_details() != null) {
            CategoryDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 22, orderItem.getCategory_details());
        }
        if (!Intrinsics.e(orderItem.getPacking_charges(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, orderItem.getPacking_charges());
        }
        if (!Intrinsics.e(orderItem.getEffective_item_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 20, orderItem.getEffective_item_price());
        }
        if (!Intrinsics.e(orderItem.getBase_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 19, orderItem.getBase_price());
        }
        if (!Intrinsics.e(orderItem.getFinal_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, orderItem.getFinal_price());
        }
        if (!Intrinsics.e(orderItem.getSubtotal(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, orderItem.getSubtotal());
        }
        if (!Intrinsics.e(orderItem.getTotal(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, orderItem.getTotal());
        }
        if (!Intrinsics.e(orderItem.getFree_item_quantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, orderItem.getFree_item_quantity());
        }
        if (!Intrinsics.e(orderItem.getQuantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, orderItem.getQuantity());
        }
        if (!Intrinsics.e(orderItem.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, orderItem.getImage_id());
        }
        CartItemAddon.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 12, orderItem.getAddons());
        CartItemVariant.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 11, orderItem.getVariants());
        if (!Intrinsics.e(orderItem.getIs_veg(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, orderItem.getIs_veg());
        }
        if (!Intrinsics.e(orderItem.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, orderItem.getName());
        }
        if (!Intrinsics.e(orderItem.getExternal_item_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, orderItem.getExternal_item_id());
        }
        if (!Intrinsics.e(orderItem.getItem_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, orderItem.getItem_id());
        }
        ((ProtoAdapter) this.f26838a.getF87262a()).encodeWithTag(reverseProtoWriter, 6, orderItem.getGroup_user_item_map());
        if (!Intrinsics.e(orderItem.getAdded_by_username(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, orderItem.getAdded_by_username());
        }
        if (orderItem.getAdded_by_user_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 4, Long.valueOf(orderItem.getAdded_by_user_id()));
        }
        if (!Intrinsics.e(orderItem.getItem_group_tag_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, orderItem.getItem_group_tag_id());
        }
        if (orderItem.getHas_variant_v2()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(orderItem.getHas_variant_v2()));
        }
        if (Intrinsics.e(orderItem.getItem_key(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderItem.getItem_key());
    }
}
