package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h3 extends ProtoAdapter {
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
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CartItemAddon(iIntValue, iIntValue2, strDecode, fFloatValue, strDecode2, strDecode3, entityChargesDecode, entityTaxDefinitionDecode, entityGSTDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CartItemAddon cartItemAddon = (CartItemAddon) obj;
        if (cartItemAddon.getChoice_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(cartItemAddon.getChoice_id()));
        }
        if (cartItemAddon.getGroup_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(cartItemAddon.getGroup_id()));
        }
        if (!Intrinsics.e(cartItemAddon.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, cartItemAddon.getName());
        }
        if (!Float.valueOf(cartItemAddon.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, Float.valueOf(cartItemAddon.getPrice()));
        }
        if (!Intrinsics.e(cartItemAddon.getExternal_choice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, cartItemAddon.getExternal_choice_id());
        }
        if (!Intrinsics.e(cartItemAddon.getExternal_group_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, cartItemAddon.getExternal_group_id());
        }
        if (cartItemAddon.getAddon_tax_charges() != null) {
            EntityCharges.ADAPTER.encodeWithTag(protoWriter, 7, cartItemAddon.getAddon_tax_charges());
        }
        if (cartItemAddon.getAddon_tax_expressions() != null) {
            EntityTaxDefinition.ADAPTER.encodeWithTag(protoWriter, 8, cartItemAddon.getAddon_tax_expressions());
        }
        if (cartItemAddon.getGst_details() != null) {
            EntityGSTDetails.ADAPTER.encodeWithTag(protoWriter, 9, cartItemAddon.getGst_details());
        }
        protoWriter.writeBytes(cartItemAddon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CartItemAddon cartItemAddon = (CartItemAddon) obj;
        int iE = cartItemAddon.unknownFields().e();
        if (cartItemAddon.getChoice_id() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(cartItemAddon.getChoice_id()));
        }
        if (cartItemAddon.getGroup_id() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(cartItemAddon.getGroup_id()));
        }
        if (!Intrinsics.e(cartItemAddon.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, cartItemAddon.getName());
        }
        if (!Float.valueOf(cartItemAddon.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(4, Float.valueOf(cartItemAddon.getPrice()));
        }
        if (!Intrinsics.e(cartItemAddon.getExternal_choice_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, cartItemAddon.getExternal_choice_id());
        }
        if (!Intrinsics.e(cartItemAddon.getExternal_group_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, cartItemAddon.getExternal_group_id());
        }
        if (cartItemAddon.getAddon_tax_charges() != null) {
            iE += EntityCharges.ADAPTER.encodedSizeWithTag(7, cartItemAddon.getAddon_tax_charges());
        }
        if (cartItemAddon.getAddon_tax_expressions() != null) {
            iE += EntityTaxDefinition.ADAPTER.encodedSizeWithTag(8, cartItemAddon.getAddon_tax_expressions());
        }
        return cartItemAddon.getGst_details() != null ? EntityGSTDetails.ADAPTER.encodedSizeWithTag(9, cartItemAddon.getGst_details()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CartItemAddon cartItemAddon = (CartItemAddon) obj;
        EntityCharges addon_tax_charges = cartItemAddon.getAddon_tax_charges();
        EntityCharges entityChargesRedact = addon_tax_charges != null ? EntityCharges.ADAPTER.redact(addon_tax_charges) : null;
        EntityTaxDefinition addon_tax_expressions = cartItemAddon.getAddon_tax_expressions();
        EntityTaxDefinition entityTaxDefinitionRedact = addon_tax_expressions != null ? EntityTaxDefinition.ADAPTER.redact(addon_tax_expressions) : null;
        EntityGSTDetails gst_details = cartItemAddon.getGst_details();
        return CartItemAddon.a(cartItemAddon, entityChargesRedact, entityTaxDefinitionRedact, gst_details != null ? EntityGSTDetails.ADAPTER.redact(gst_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CartItemAddon cartItemAddon = (CartItemAddon) obj;
        reverseProtoWriter.writeBytes(cartItemAddon.unknownFields());
        if (cartItemAddon.getGst_details() != null) {
            EntityGSTDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 9, cartItemAddon.getGst_details());
        }
        if (cartItemAddon.getAddon_tax_expressions() != null) {
            EntityTaxDefinition.ADAPTER.encodeWithTag(reverseProtoWriter, 8, cartItemAddon.getAddon_tax_expressions());
        }
        if (cartItemAddon.getAddon_tax_charges() != null) {
            EntityCharges.ADAPTER.encodeWithTag(reverseProtoWriter, 7, cartItemAddon.getAddon_tax_charges());
        }
        if (!Intrinsics.e(cartItemAddon.getExternal_group_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, cartItemAddon.getExternal_group_id());
        }
        if (!Intrinsics.e(cartItemAddon.getExternal_choice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, cartItemAddon.getExternal_choice_id());
        }
        if (!Float.valueOf(cartItemAddon.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 4, Float.valueOf(cartItemAddon.getPrice()));
        }
        if (!Intrinsics.e(cartItemAddon.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, cartItemAddon.getName());
        }
        if (cartItemAddon.getGroup_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(cartItemAddon.getGroup_id()));
        }
        if (cartItemAddon.getChoice_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(cartItemAddon.getChoice_id()));
        }
    }
}
