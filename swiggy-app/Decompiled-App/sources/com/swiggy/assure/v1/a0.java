package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        InventoryStatus inventoryStatusDecode = InventoryStatus.INVENTORY_STATUS_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        Variation.Price priceDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VariantAttributeOption(strDecode5, strDecode, strDecode2, strDecode3, priceDecode, strDecode4, inventoryStatusDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    priceDecode = Variation.Price.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    try {
                        inventoryStatusDecode = InventoryStatus.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 8:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VariantAttributeOption variantAttributeOption = (VariantAttributeOption) obj;
        if (!Intrinsics.e(variantAttributeOption.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, variantAttributeOption.getId());
        }
        if (!Intrinsics.e(variantAttributeOption.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, variantAttributeOption.getImage_id());
        }
        if (!Intrinsics.e(variantAttributeOption.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, variantAttributeOption.getText());
        }
        if (!Intrinsics.e(variantAttributeOption.getHex_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, variantAttributeOption.getHex_color());
        }
        if (variantAttributeOption.getPrice() != null) {
            Variation.Price.ADAPTER.encodeWithTag(protoWriter, 5, variantAttributeOption.getPrice());
        }
        if (!Intrinsics.e(variantAttributeOption.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, variantAttributeOption.getSubtext());
        }
        if (!Intrinsics.e(variantAttributeOption.getInventory_status(), InventoryStatus.INVENTORY_STATUS_INVALID.INSTANCE)) {
            InventoryStatus.ADAPTER.encodeWithTag(protoWriter, 7, variantAttributeOption.getInventory_status());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 8, variantAttributeOption.getSpin_ids());
        protoWriter.writeBytes(variantAttributeOption.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VariantAttributeOption variantAttributeOption = (VariantAttributeOption) obj;
        int iE = variantAttributeOption.unknownFields().e();
        if (!Intrinsics.e(variantAttributeOption.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, variantAttributeOption.getId());
        }
        if (!Intrinsics.e(variantAttributeOption.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, variantAttributeOption.getImage_id());
        }
        if (!Intrinsics.e(variantAttributeOption.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, variantAttributeOption.getText());
        }
        if (!Intrinsics.e(variantAttributeOption.getHex_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, variantAttributeOption.getHex_color());
        }
        if (variantAttributeOption.getPrice() != null) {
            iE += Variation.Price.ADAPTER.encodedSizeWithTag(5, variantAttributeOption.getPrice());
        }
        if (!Intrinsics.e(variantAttributeOption.getSubtext(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, variantAttributeOption.getSubtext());
        }
        if (!Intrinsics.e(variantAttributeOption.getInventory_status(), InventoryStatus.INVENTORY_STATUS_INVALID.INSTANCE)) {
            iE += InventoryStatus.ADAPTER.encodedSizeWithTag(7, variantAttributeOption.getInventory_status());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(8, variantAttributeOption.getSpin_ids()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VariantAttributeOption variantAttributeOption = (VariantAttributeOption) obj;
        Variation.Price price = variantAttributeOption.getPrice();
        return VariantAttributeOption.a(variantAttributeOption, price != null ? Variation.Price.ADAPTER.redact(price) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VariantAttributeOption variantAttributeOption = (VariantAttributeOption) obj;
        reverseProtoWriter.writeBytes(variantAttributeOption.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 8, variantAttributeOption.getSpin_ids());
        if (!Intrinsics.e(variantAttributeOption.getInventory_status(), InventoryStatus.INVENTORY_STATUS_INVALID.INSTANCE)) {
            InventoryStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 7, variantAttributeOption.getInventory_status());
        }
        if (!Intrinsics.e(variantAttributeOption.getSubtext(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, variantAttributeOption.getSubtext());
        }
        if (variantAttributeOption.getPrice() != null) {
            Variation.Price.ADAPTER.encodeWithTag(reverseProtoWriter, 5, variantAttributeOption.getPrice());
        }
        if (!Intrinsics.e(variantAttributeOption.getHex_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, variantAttributeOption.getHex_color());
        }
        if (!Intrinsics.e(variantAttributeOption.getText(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, variantAttributeOption.getText());
        }
        if (!Intrinsics.e(variantAttributeOption.getImage_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, variantAttributeOption.getImage_id());
        }
        if (Intrinsics.e(variantAttributeOption.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, variantAttributeOption.getId());
    }
}
