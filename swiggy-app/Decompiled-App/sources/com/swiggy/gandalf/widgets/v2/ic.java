package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ic extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0031. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        Price priceDecode = null;
        Inventory inventoryDecode = null;
        Dimensions dimensionsDecode = null;
        Meta metaDecode = null;
        SkuSlotInfo skuSlotInfoDecode = null;
        CartAllowedQuantity cartAllowedQuantityDecode = null;
        float fFloatValue = 0.0f;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode4;
            if (iNextTag == -1) {
                return new ItemVariation(str, str2, strDecode5, strDecode6, iIntValue, iIntValue2, iIntValue3, iIntValue4, strDecode2, strDecode3, arrayList, priceDecode, inventoryDecode, dimensionsDecode, metaDecode, skuSlotInfoDecode, cartAllowedQuantityDecode, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 4:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 6:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 7:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 8:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 10:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 11:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    strDecode = str;
                    strDecode4 = str2;
                    break;
                case 12:
                    priceDecode = Price.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 13:
                    inventoryDecode = Inventory.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 14:
                    dimensionsDecode = Dimensions.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 15:
                    metaDecode = Meta.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 16:
                    skuSlotInfoDecode = SkuSlotInfo.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 17:
                    cartAllowedQuantityDecode = CartAllowedQuantity.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 18:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode4 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemVariation itemVariation = (ItemVariation) obj;
        if (!Intrinsics.e(itemVariation.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, itemVariation.getId());
        }
        if (!Intrinsics.e(itemVariation.getSpin(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, itemVariation.getSpin());
        }
        if (!Intrinsics.e(itemVariation.getQuantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, itemVariation.getQuantity());
        }
        if (!Intrinsics.e(itemVariation.getDisplay_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, itemVariation.getDisplay_name());
        }
        if (itemVariation.getMax_allowed_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(itemVariation.getMax_allowed_quantity()));
        }
        if (itemVariation.getWeight_in_grams() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(itemVariation.getWeight_in_grams()));
        }
        if (itemVariation.getVolumetric_weight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(itemVariation.getVolumetric_weight()));
        }
        if (itemVariation.getAlcohol_content_percentage() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(itemVariation.getAlcohol_content_percentage()));
        }
        if (!Intrinsics.e(itemVariation.getContainer_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, itemVariation.getContainer_type());
        }
        if (!Intrinsics.e(itemVariation.getSub_category_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, itemVariation.getSub_category_type());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 11, itemVariation.getImages());
        if (itemVariation.getPrice() != null) {
            Price.ADAPTER.encodeWithTag(protoWriter, 12, itemVariation.getPrice());
        }
        if (itemVariation.getInventory() != null) {
            Inventory.ADAPTER.encodeWithTag(protoWriter, 13, itemVariation.getInventory());
        }
        if (itemVariation.getDimensions() != null) {
            Dimensions.ADAPTER.encodeWithTag(protoWriter, 14, itemVariation.getDimensions());
        }
        if (itemVariation.getMeta() != null) {
            Meta.ADAPTER.encodeWithTag(protoWriter, 15, itemVariation.getMeta());
        }
        if (itemVariation.getSku_slot_info() != null) {
            SkuSlotInfo.ADAPTER.encodeWithTag(protoWriter, 16, itemVariation.getSku_slot_info());
        }
        if (itemVariation.getCart_allowed_quantity() != null) {
            CartAllowedQuantity.ADAPTER.encodeWithTag(protoWriter, 17, itemVariation.getCart_allowed_quantity());
        }
        if (!Float.valueOf(itemVariation.getAlcohol_content_percentage_float()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 18, Float.valueOf(itemVariation.getAlcohol_content_percentage_float()));
        }
        protoWriter.writeBytes(itemVariation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemVariation itemVariation = (ItemVariation) obj;
        int iE = itemVariation.unknownFields().e();
        if (!Intrinsics.e(itemVariation.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, itemVariation.getId());
        }
        if (!Intrinsics.e(itemVariation.getSpin(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, itemVariation.getSpin());
        }
        if (!Intrinsics.e(itemVariation.getQuantity(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, itemVariation.getQuantity());
        }
        if (!Intrinsics.e(itemVariation.getDisplay_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, itemVariation.getDisplay_name());
        }
        if (itemVariation.getMax_allowed_quantity() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(itemVariation.getMax_allowed_quantity()));
        }
        if (itemVariation.getWeight_in_grams() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(itemVariation.getWeight_in_grams()));
        }
        if (itemVariation.getVolumetric_weight() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(itemVariation.getVolumetric_weight()));
        }
        if (itemVariation.getAlcohol_content_percentage() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(itemVariation.getAlcohol_content_percentage()));
        }
        if (!Intrinsics.e(itemVariation.getContainer_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, itemVariation.getContainer_type());
        }
        if (!Intrinsics.e(itemVariation.getSub_category_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, itemVariation.getSub_category_type());
        }
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(11, itemVariation.getImages()) + iE;
        if (itemVariation.getPrice() != null) {
            iEncodedSizeWithTag += Price.ADAPTER.encodedSizeWithTag(12, itemVariation.getPrice());
        }
        if (itemVariation.getInventory() != null) {
            iEncodedSizeWithTag += Inventory.ADAPTER.encodedSizeWithTag(13, itemVariation.getInventory());
        }
        if (itemVariation.getDimensions() != null) {
            iEncodedSizeWithTag += Dimensions.ADAPTER.encodedSizeWithTag(14, itemVariation.getDimensions());
        }
        if (itemVariation.getMeta() != null) {
            iEncodedSizeWithTag += Meta.ADAPTER.encodedSizeWithTag(15, itemVariation.getMeta());
        }
        if (itemVariation.getSku_slot_info() != null) {
            iEncodedSizeWithTag += SkuSlotInfo.ADAPTER.encodedSizeWithTag(16, itemVariation.getSku_slot_info());
        }
        if (itemVariation.getCart_allowed_quantity() != null) {
            iEncodedSizeWithTag += CartAllowedQuantity.ADAPTER.encodedSizeWithTag(17, itemVariation.getCart_allowed_quantity());
        }
        return !Float.valueOf(itemVariation.getAlcohol_content_percentage_float()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(18, Float.valueOf(itemVariation.getAlcohol_content_percentage_float())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemVariation itemVariation = (ItemVariation) obj;
        Price price = itemVariation.getPrice();
        Price priceRedact = price != null ? Price.ADAPTER.redact(price) : null;
        Inventory inventory = itemVariation.getInventory();
        Inventory inventoryRedact = inventory != null ? Inventory.ADAPTER.redact(inventory) : null;
        Dimensions dimensions = itemVariation.getDimensions();
        Dimensions dimensionsRedact = dimensions != null ? Dimensions.ADAPTER.redact(dimensions) : null;
        Meta meta = itemVariation.getMeta();
        Meta metaRedact = meta != null ? Meta.ADAPTER.redact(meta) : null;
        SkuSlotInfo sku_slot_info = itemVariation.getSku_slot_info();
        SkuSlotInfo skuSlotInfoRedact = sku_slot_info != null ? SkuSlotInfo.ADAPTER.redact(sku_slot_info) : null;
        CartAllowedQuantity cart_allowed_quantity = itemVariation.getCart_allowed_quantity();
        return ItemVariation.a(itemVariation, priceRedact, inventoryRedact, dimensionsRedact, metaRedact, skuSlotInfoRedact, cart_allowed_quantity != null ? CartAllowedQuantity.ADAPTER.redact(cart_allowed_quantity) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemVariation itemVariation = (ItemVariation) obj;
        reverseProtoWriter.writeBytes(itemVariation.unknownFields());
        if (!Float.valueOf(itemVariation.getAlcohol_content_percentage_float()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 18, Float.valueOf(itemVariation.getAlcohol_content_percentage_float()));
        }
        if (itemVariation.getCart_allowed_quantity() != null) {
            CartAllowedQuantity.ADAPTER.encodeWithTag(reverseProtoWriter, 17, itemVariation.getCart_allowed_quantity());
        }
        if (itemVariation.getSku_slot_info() != null) {
            SkuSlotInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 16, itemVariation.getSku_slot_info());
        }
        if (itemVariation.getMeta() != null) {
            Meta.ADAPTER.encodeWithTag(reverseProtoWriter, 15, itemVariation.getMeta());
        }
        if (itemVariation.getDimensions() != null) {
            Dimensions.ADAPTER.encodeWithTag(reverseProtoWriter, 14, itemVariation.getDimensions());
        }
        if (itemVariation.getInventory() != null) {
            Inventory.ADAPTER.encodeWithTag(reverseProtoWriter, 13, itemVariation.getInventory());
        }
        if (itemVariation.getPrice() != null) {
            Price.ADAPTER.encodeWithTag(reverseProtoWriter, 12, itemVariation.getPrice());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 11, itemVariation.getImages());
        if (!Intrinsics.e(itemVariation.getSub_category_type(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 10, itemVariation.getSub_category_type());
        }
        if (!Intrinsics.e(itemVariation.getContainer_type(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 9, itemVariation.getContainer_type());
        }
        if (itemVariation.getAlcohol_content_percentage() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(itemVariation.getAlcohol_content_percentage()));
        }
        if (itemVariation.getVolumetric_weight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(itemVariation.getVolumetric_weight()));
        }
        if (itemVariation.getWeight_in_grams() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(itemVariation.getWeight_in_grams()));
        }
        if (itemVariation.getMax_allowed_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(itemVariation.getMax_allowed_quantity()));
        }
        if (!Intrinsics.e(itemVariation.getDisplay_name(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, itemVariation.getDisplay_name());
        }
        if (!Intrinsics.e(itemVariation.getQuantity(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, itemVariation.getQuantity());
        }
        if (!Intrinsics.e(itemVariation.getSpin(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, itemVariation.getSpin());
        }
        if (Intrinsics.e(itemVariation.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, itemVariation.getId());
    }
}
