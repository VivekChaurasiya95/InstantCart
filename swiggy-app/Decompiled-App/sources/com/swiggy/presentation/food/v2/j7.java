package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MileStoneEligibilityCriteria(jLongValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MileStoneEligibilityCriteria mileStoneEligibilityCriteria = (MileStoneEligibilityCriteria) obj;
        if (mileStoneEligibilityCriteria.getOrders_required() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(mileStoneEligibilityCriteria.getOrders_required()));
        }
        protoWriter.writeBytes(mileStoneEligibilityCriteria.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MileStoneEligibilityCriteria mileStoneEligibilityCriteria = (MileStoneEligibilityCriteria) obj;
        int iE = mileStoneEligibilityCriteria.unknownFields().e();
        return mileStoneEligibilityCriteria.getOrders_required() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(mileStoneEligibilityCriteria.getOrders_required())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MileStoneEligibilityCriteria.a((MileStoneEligibilityCriteria) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MileStoneEligibilityCriteria mileStoneEligibilityCriteria = (MileStoneEligibilityCriteria) obj;
        reverseProtoWriter.writeBytes(mileStoneEligibilityCriteria.unknownFields());
        if (mileStoneEligibilityCriteria.getOrders_required() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(mileStoneEligibilityCriteria.getOrders_required()));
        }
    }
}
