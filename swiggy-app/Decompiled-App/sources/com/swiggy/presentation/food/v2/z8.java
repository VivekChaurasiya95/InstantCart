package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        PriceComparisonCommElement.AssetType assetTypeDecode = PriceComparisonCommElement.AssetType.ASSET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TextBoxV2 textBoxV2Decode = null;
        boolean zBooleanValue = false;
        String strDecode = "";
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PriceComparisonCommElement(strDecode, assetTypeDecode, textBoxV2Decode, zBooleanValue, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    assetTypeDecode = PriceComparisonCommElement.AssetType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 3) {
                textBoxV2Decode = TextBoxV2.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PriceComparisonCommElement priceComparisonCommElement = (PriceComparisonCommElement) obj;
        if (!Intrinsics.e(priceComparisonCommElement.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, priceComparisonCommElement.getAsset_id());
        }
        if (!Intrinsics.e(priceComparisonCommElement.getAsset_type(), PriceComparisonCommElement.AssetType.ASSET_TYPE_INVALID.INSTANCE)) {
            PriceComparisonCommElement.AssetType.ADAPTER.encodeWithTag(protoWriter, 2, priceComparisonCommElement.getAsset_type());
        }
        if (priceComparisonCommElement.getTextbox() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(protoWriter, 3, priceComparisonCommElement.getTextbox());
        }
        if (priceComparisonCommElement.getShow_tool_tip()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(priceComparisonCommElement.getShow_tool_tip()));
        }
        if (!Intrinsics.e(priceComparisonCommElement.getIdentifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, priceComparisonCommElement.getIdentifier());
        }
        protoWriter.writeBytes(priceComparisonCommElement.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PriceComparisonCommElement priceComparisonCommElement = (PriceComparisonCommElement) obj;
        int iE = priceComparisonCommElement.unknownFields().e();
        if (!Intrinsics.e(priceComparisonCommElement.getAsset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, priceComparisonCommElement.getAsset_id());
        }
        if (!Intrinsics.e(priceComparisonCommElement.getAsset_type(), PriceComparisonCommElement.AssetType.ASSET_TYPE_INVALID.INSTANCE)) {
            iE += PriceComparisonCommElement.AssetType.ADAPTER.encodedSizeWithTag(2, priceComparisonCommElement.getAsset_type());
        }
        if (priceComparisonCommElement.getTextbox() != null) {
            iE += TextBoxV2.ADAPTER.encodedSizeWithTag(3, priceComparisonCommElement.getTextbox());
        }
        if (priceComparisonCommElement.getShow_tool_tip()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(priceComparisonCommElement.getShow_tool_tip()));
        }
        return !Intrinsics.e(priceComparisonCommElement.getIdentifier(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, priceComparisonCommElement.getIdentifier()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PriceComparisonCommElement priceComparisonCommElement = (PriceComparisonCommElement) obj;
        TextBoxV2 textbox = priceComparisonCommElement.getTextbox();
        return PriceComparisonCommElement.a(priceComparisonCommElement, textbox != null ? TextBoxV2.ADAPTER.redact(textbox) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PriceComparisonCommElement priceComparisonCommElement = (PriceComparisonCommElement) obj;
        reverseProtoWriter.writeBytes(priceComparisonCommElement.unknownFields());
        if (!Intrinsics.e(priceComparisonCommElement.getIdentifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, priceComparisonCommElement.getIdentifier());
        }
        if (priceComparisonCommElement.getShow_tool_tip()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(priceComparisonCommElement.getShow_tool_tip()));
        }
        if (priceComparisonCommElement.getTextbox() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(reverseProtoWriter, 3, priceComparisonCommElement.getTextbox());
        }
        if (!Intrinsics.e(priceComparisonCommElement.getAsset_type(), PriceComparisonCommElement.AssetType.ASSET_TYPE_INVALID.INSTANCE)) {
            PriceComparisonCommElement.AssetType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, priceComparisonCommElement.getAsset_type());
        }
        if (Intrinsics.e(priceComparisonCommElement.getAsset_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, priceComparisonCommElement.getAsset_id());
    }
}
