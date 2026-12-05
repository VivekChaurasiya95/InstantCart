package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CartConstraints.BulkCartConstraints(iIntValue, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CartConstraints.BulkCartConstraints bulkCartConstraints = (CartConstraints.BulkCartConstraints) obj;
        if (bulkCartConstraints.getMin_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(bulkCartConstraints.getMin_item_count()));
        }
        if (!Float.valueOf(bulkCartConstraints.getMin_weight_in_grams()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(bulkCartConstraints.getMin_weight_in_grams()));
        }
        protoWriter.writeBytes(bulkCartConstraints.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CartConstraints.BulkCartConstraints bulkCartConstraints = (CartConstraints.BulkCartConstraints) obj;
        int iE = bulkCartConstraints.unknownFields().e();
        if (bulkCartConstraints.getMin_item_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(bulkCartConstraints.getMin_item_count()));
        }
        return !Float.valueOf(bulkCartConstraints.getMin_weight_in_grams()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(bulkCartConstraints.getMin_weight_in_grams())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CartConstraints.BulkCartConstraints.a((CartConstraints.BulkCartConstraints) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CartConstraints.BulkCartConstraints bulkCartConstraints = (CartConstraints.BulkCartConstraints) obj;
        reverseProtoWriter.writeBytes(bulkCartConstraints.unknownFields());
        if (!Float.valueOf(bulkCartConstraints.getMin_weight_in_grams()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(bulkCartConstraints.getMin_weight_in_grams()));
        }
        if (bulkCartConstraints.getMin_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(bulkCartConstraints.getMin_item_count()));
        }
    }
}
