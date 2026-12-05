package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        EntityCharges entityChargesDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode2 = "";
        float fFloatValue = 0.0f;
        EntityTaxDefinition entityTaxDefinitionDecode = null;
        EntityGSTDetails entityGSTDetailsDecode = null;
        Attributes attributesDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CartItemVariant(iIntValue, iIntValue2, strDecode, fFloatValue, strDecode2, strDecode3, entityChargesDecode, entityTaxDefinitionDecode, entityGSTDetailsDecode, attributesDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 2:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    entityChargesDecode = EntityCharges.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    entityTaxDefinitionDecode = EntityTaxDefinition.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    entityGSTDetailsDecode = EntityGSTDetails.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    attributesDecode = Attributes.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CartItemVariant cartItemVariant = (CartItemVariant) obj;
        if (cartItemVariant.getVariation_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(cartItemVariant.getVariation_id()));
        }
        if (cartItemVariant.getGroup_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(cartItemVariant.getGroup_id()));
        }
        if (!Intrinsics.e(cartItemVariant.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, cartItemVariant.getName());
        }
        if (!Float.valueOf(cartItemVariant.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, Float.valueOf(cartItemVariant.getPrice()));
        }
        if (!Intrinsics.e(cartItemVariant.getExternal_choice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, cartItemVariant.getExternal_choice_id());
        }
        if (!Intrinsics.e(cartItemVariant.getExternal_group_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, cartItemVariant.getExternal_group_id());
        }
        if (cartItemVariant.getVariant_tax_charges() != null) {
            EntityCharges.ADAPTER.encodeWithTag(protoWriter, 7, cartItemVariant.getVariant_tax_charges());
        }
        if (cartItemVariant.getVariant_tax_expressions() != null) {
            EntityTaxDefinition.ADAPTER.encodeWithTag(protoWriter, 8, cartItemVariant.getVariant_tax_expressions());
        }
        if (cartItemVariant.getGst_details() != null) {
            EntityGSTDetails.ADAPTER.encodeWithTag(protoWriter, 9, cartItemVariant.getGst_details());
        }
        if (cartItemVariant.getAttributes() != null) {
            Attributes.ADAPTER.encodeWithTag(protoWriter, 10, cartItemVariant.getAttributes());
        }
        protoWriter.writeBytes(cartItemVariant.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CartItemVariant cartItemVariant = (CartItemVariant) obj;
        int iE = cartItemVariant.unknownFields().e();
        if (cartItemVariant.getVariation_id() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(cartItemVariant.getVariation_id()));
        }
        if (cartItemVariant.getGroup_id() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(cartItemVariant.getGroup_id()));
        }
        if (!Intrinsics.e(cartItemVariant.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, cartItemVariant.getName());
        }
        if (!Float.valueOf(cartItemVariant.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(4, Float.valueOf(cartItemVariant.getPrice()));
        }
        if (!Intrinsics.e(cartItemVariant.getExternal_choice_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, cartItemVariant.getExternal_choice_id());
        }
        if (!Intrinsics.e(cartItemVariant.getExternal_group_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, cartItemVariant.getExternal_group_id());
        }
        if (cartItemVariant.getVariant_tax_charges() != null) {
            iE += EntityCharges.ADAPTER.encodedSizeWithTag(7, cartItemVariant.getVariant_tax_charges());
        }
        if (cartItemVariant.getVariant_tax_expressions() != null) {
            iE += EntityTaxDefinition.ADAPTER.encodedSizeWithTag(8, cartItemVariant.getVariant_tax_expressions());
        }
        if (cartItemVariant.getGst_details() != null) {
            iE += EntityGSTDetails.ADAPTER.encodedSizeWithTag(9, cartItemVariant.getGst_details());
        }
        return cartItemVariant.getAttributes() != null ? Attributes.ADAPTER.encodedSizeWithTag(10, cartItemVariant.getAttributes()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CartItemVariant cartItemVariant = (CartItemVariant) obj;
        EntityCharges variant_tax_charges = cartItemVariant.getVariant_tax_charges();
        EntityCharges entityChargesRedact = variant_tax_charges != null ? EntityCharges.ADAPTER.redact(variant_tax_charges) : null;
        EntityTaxDefinition variant_tax_expressions = cartItemVariant.getVariant_tax_expressions();
        EntityTaxDefinition entityTaxDefinitionRedact = variant_tax_expressions != null ? EntityTaxDefinition.ADAPTER.redact(variant_tax_expressions) : null;
        EntityGSTDetails gst_details = cartItemVariant.getGst_details();
        EntityGSTDetails entityGSTDetailsRedact = gst_details != null ? EntityGSTDetails.ADAPTER.redact(gst_details) : null;
        Attributes attributes = cartItemVariant.getAttributes();
        return CartItemVariant.a(cartItemVariant, entityChargesRedact, entityTaxDefinitionRedact, entityGSTDetailsRedact, attributes != null ? Attributes.ADAPTER.redact(attributes) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CartItemVariant cartItemVariant = (CartItemVariant) obj;
        reverseProtoWriter.writeBytes(cartItemVariant.unknownFields());
        if (cartItemVariant.getAttributes() != null) {
            Attributes.ADAPTER.encodeWithTag(reverseProtoWriter, 10, cartItemVariant.getAttributes());
        }
        if (cartItemVariant.getGst_details() != null) {
            EntityGSTDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 9, cartItemVariant.getGst_details());
        }
        if (cartItemVariant.getVariant_tax_expressions() != null) {
            EntityTaxDefinition.ADAPTER.encodeWithTag(reverseProtoWriter, 8, cartItemVariant.getVariant_tax_expressions());
        }
        if (cartItemVariant.getVariant_tax_charges() != null) {
            EntityCharges.ADAPTER.encodeWithTag(reverseProtoWriter, 7, cartItemVariant.getVariant_tax_charges());
        }
        if (!Intrinsics.e(cartItemVariant.getExternal_group_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, cartItemVariant.getExternal_group_id());
        }
        if (!Intrinsics.e(cartItemVariant.getExternal_choice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, cartItemVariant.getExternal_choice_id());
        }
        if (!Float.valueOf(cartItemVariant.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 4, Float.valueOf(cartItemVariant.getPrice()));
        }
        if (!Intrinsics.e(cartItemVariant.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, cartItemVariant.getName());
        }
        if (cartItemVariant.getGroup_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(cartItemVariant.getGroup_id()));
        }
        if (cartItemVariant.getVariation_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(cartItemVariant.getVariation_id()));
        }
    }
}
