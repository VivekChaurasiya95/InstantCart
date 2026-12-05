package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ud extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        DishAttribute dishAttributeDecode = null;
        float fFloatValue = 0.0f;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        int iIntValue5 = 0;
        VariantIdentifier variantIdentifierDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VariantVariationStaticInfo(strDecode, fFloatValue, iIntValue, strDecode2, iIntValue2, iIntValue3, iIntValue4, iIntValue5, dishAttributeDecode, variantIdentifierDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 7:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 8:
                    iIntValue5 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 9:
                    dishAttributeDecode = DishAttribute.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    variantIdentifierDecode = VariantIdentifier.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VariantVariationStaticInfo variantVariationStaticInfo = (VariantVariationStaticInfo) obj;
        if (!Intrinsics.e(variantVariationStaticInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, variantVariationStaticInfo.getName());
        }
        if (!Float.valueOf(variantVariationStaticInfo.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(variantVariationStaticInfo.getPrice()));
        }
        if (variantVariationStaticInfo.getDefault() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(variantVariationStaticInfo.getDefault()));
        }
        if (!Intrinsics.e(variantVariationStaticInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, variantVariationStaticInfo.getId());
        }
        if (variantVariationStaticInfo.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(variantVariationStaticInfo.getIn_stock()));
        }
        if (variantVariationStaticInfo.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(variantVariationStaticInfo.getIs_veg()));
        }
        if (variantVariationStaticInfo.getIs_enabled() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(variantVariationStaticInfo.getIs_enabled()));
        }
        if (variantVariationStaticInfo.getIs_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(variantVariationStaticInfo.getIs_selected()));
        }
        if (variantVariationStaticInfo.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(protoWriter, 9, variantVariationStaticInfo.getItem_attribute());
        }
        if (variantVariationStaticInfo.getDependant_variation() != null) {
            VariantIdentifier.ADAPTER.encodeWithTag(protoWriter, 10, variantVariationStaticInfo.getDependant_variation());
        }
        protoWriter.writeBytes(variantVariationStaticInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VariantVariationStaticInfo variantVariationStaticInfo = (VariantVariationStaticInfo) obj;
        int iE = variantVariationStaticInfo.unknownFields().e();
        if (!Intrinsics.e(variantVariationStaticInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, variantVariationStaticInfo.getName());
        }
        if (!Float.valueOf(variantVariationStaticInfo.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(variantVariationStaticInfo.getPrice()));
        }
        if (variantVariationStaticInfo.getDefault() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(variantVariationStaticInfo.getDefault()));
        }
        if (!Intrinsics.e(variantVariationStaticInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, variantVariationStaticInfo.getId());
        }
        if (variantVariationStaticInfo.getIn_stock() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(variantVariationStaticInfo.getIn_stock()));
        }
        if (variantVariationStaticInfo.getIs_veg() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(variantVariationStaticInfo.getIs_veg()));
        }
        if (variantVariationStaticInfo.getIs_enabled() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(variantVariationStaticInfo.getIs_enabled()));
        }
        if (variantVariationStaticInfo.getIs_selected() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(variantVariationStaticInfo.getIs_selected()));
        }
        if (variantVariationStaticInfo.getItem_attribute() != null) {
            iE += DishAttribute.ADAPTER.encodedSizeWithTag(9, variantVariationStaticInfo.getItem_attribute());
        }
        return variantVariationStaticInfo.getDependant_variation() != null ? VariantIdentifier.ADAPTER.encodedSizeWithTag(10, variantVariationStaticInfo.getDependant_variation()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VariantVariationStaticInfo variantVariationStaticInfo = (VariantVariationStaticInfo) obj;
        DishAttribute item_attribute = variantVariationStaticInfo.getItem_attribute();
        DishAttribute dishAttributeRedact = item_attribute != null ? DishAttribute.ADAPTER.redact(item_attribute) : null;
        VariantIdentifier dependant_variation = variantVariationStaticInfo.getDependant_variation();
        return VariantVariationStaticInfo.a(variantVariationStaticInfo, dishAttributeRedact, dependant_variation != null ? VariantIdentifier.ADAPTER.redact(dependant_variation) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VariantVariationStaticInfo variantVariationStaticInfo = (VariantVariationStaticInfo) obj;
        reverseProtoWriter.writeBytes(variantVariationStaticInfo.unknownFields());
        if (variantVariationStaticInfo.getDependant_variation() != null) {
            VariantIdentifier.ADAPTER.encodeWithTag(reverseProtoWriter, 10, variantVariationStaticInfo.getDependant_variation());
        }
        if (variantVariationStaticInfo.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(reverseProtoWriter, 9, variantVariationStaticInfo.getItem_attribute());
        }
        if (variantVariationStaticInfo.getIs_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(variantVariationStaticInfo.getIs_selected()));
        }
        if (variantVariationStaticInfo.getIs_enabled() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(variantVariationStaticInfo.getIs_enabled()));
        }
        if (variantVariationStaticInfo.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(variantVariationStaticInfo.getIs_veg()));
        }
        if (variantVariationStaticInfo.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(variantVariationStaticInfo.getIn_stock()));
        }
        if (!Intrinsics.e(variantVariationStaticInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, variantVariationStaticInfo.getId());
        }
        if (variantVariationStaticInfo.getDefault() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(variantVariationStaticInfo.getDefault()));
        }
        if (!Float.valueOf(variantVariationStaticInfo.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(variantVariationStaticInfo.getPrice()));
        }
        if (Intrinsics.e(variantVariationStaticInfo.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, variantVariationStaticInfo.getName());
    }
}
