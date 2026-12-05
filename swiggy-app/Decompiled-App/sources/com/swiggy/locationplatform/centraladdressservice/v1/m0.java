package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InstamartOrdersCountMonths(jLongValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        InstamartOrdersCountMonths instamartOrdersCountMonths = (InstamartOrdersCountMonths) obj;
        if (instamartOrdersCountMonths.getCount_2_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(instamartOrdersCountMonths.getCount_2_month()));
        }
        protoWriter.writeBytes(instamartOrdersCountMonths.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InstamartOrdersCountMonths instamartOrdersCountMonths = (InstamartOrdersCountMonths) obj;
        int iE = instamartOrdersCountMonths.unknownFields().e();
        return instamartOrdersCountMonths.getCount_2_month() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(instamartOrdersCountMonths.getCount_2_month())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return InstamartOrdersCountMonths.a((InstamartOrdersCountMonths) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InstamartOrdersCountMonths instamartOrdersCountMonths = (InstamartOrdersCountMonths) obj;
        reverseProtoWriter.writeBytes(instamartOrdersCountMonths.unknownFields());
        if (instamartOrdersCountMonths.getCount_2_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(instamartOrdersCountMonths.getCount_2_month()));
        }
    }
}
