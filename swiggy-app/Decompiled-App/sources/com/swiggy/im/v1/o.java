package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        CartConstraints.BulkCartConstraints bulkCartConstraintsDecode = null;
        int iIntValue = 0;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CartConstraints(iIntValue, fFloatValue, fFloatValue2, bulkCartConstraintsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag == 3) {
                fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                bulkCartConstraintsDecode = CartConstraints.BulkCartConstraints.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CartConstraints cartConstraints = (CartConstraints) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (cartConstraints.getMax_allowed_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(cartConstraints.getMax_allowed_item_count()));
        }
        if (!Float.valueOf(cartConstraints.getMax_allowed_weight_in_grams()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(cartConstraints.getMax_allowed_weight_in_grams()));
        }
        if (!Float.valueOf(cartConstraints.getMax_allowed_volume_in_cc()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(cartConstraints.getMax_allowed_volume_in_cc()));
        }
        if (cartConstraints.getBulk_cart_constraints() != null) {
            CartConstraints.BulkCartConstraints.ADAPTER.encodeWithTag(protoWriter, 4, cartConstraints.getBulk_cart_constraints());
        }
        protoWriter.writeBytes(cartConstraints.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CartConstraints cartConstraints = (CartConstraints) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = cartConstraints.unknownFields().e();
        if (cartConstraints.getMax_allowed_item_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(cartConstraints.getMax_allowed_item_count()));
        }
        if (!Float.valueOf(cartConstraints.getMax_allowed_weight_in_grams()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(cartConstraints.getMax_allowed_weight_in_grams()));
        }
        if (!Float.valueOf(cartConstraints.getMax_allowed_volume_in_cc()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(cartConstraints.getMax_allowed_volume_in_cc()));
        }
        return cartConstraints.getBulk_cart_constraints() != null ? CartConstraints.BulkCartConstraints.ADAPTER.encodedSizeWithTag(4, cartConstraints.getBulk_cart_constraints()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CartConstraints cartConstraints = (CartConstraints) obj;
        CartConstraints.BulkCartConstraints bulk_cart_constraints = cartConstraints.getBulk_cart_constraints();
        return CartConstraints.a(cartConstraints, bulk_cart_constraints != null ? CartConstraints.BulkCartConstraints.ADAPTER.redact(bulk_cart_constraints) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CartConstraints cartConstraints = (CartConstraints) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(cartConstraints.unknownFields());
        if (cartConstraints.getBulk_cart_constraints() != null) {
            CartConstraints.BulkCartConstraints.ADAPTER.encodeWithTag(reverseProtoWriter, 4, cartConstraints.getBulk_cart_constraints());
        }
        if (!Float.valueOf(cartConstraints.getMax_allowed_volume_in_cc()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(cartConstraints.getMax_allowed_volume_in_cc()));
        }
        if (!Float.valueOf(cartConstraints.getMax_allowed_weight_in_grams()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(cartConstraints.getMax_allowed_weight_in_grams()));
        }
        if (cartConstraints.getMax_allowed_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(cartConstraints.getMax_allowed_item_count()));
        }
    }
}
