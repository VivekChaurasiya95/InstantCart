package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InstamartOrdersCountDays(jLongValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        InstamartOrdersCountDays instamartOrdersCountDays = (InstamartOrdersCountDays) obj;
        if (instamartOrdersCountDays.getCount_30_45_days() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(instamartOrdersCountDays.getCount_30_45_days()));
        }
        protoWriter.writeBytes(instamartOrdersCountDays.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InstamartOrdersCountDays instamartOrdersCountDays = (InstamartOrdersCountDays) obj;
        int iE = instamartOrdersCountDays.unknownFields().e();
        return instamartOrdersCountDays.getCount_30_45_days() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(instamartOrdersCountDays.getCount_30_45_days())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return InstamartOrdersCountDays.a((InstamartOrdersCountDays) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InstamartOrdersCountDays instamartOrdersCountDays = (InstamartOrdersCountDays) obj;
        reverseProtoWriter.writeBytes(instamartOrdersCountDays.unknownFields());
        if (instamartOrdersCountDays.getCount_30_45_days() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(instamartOrdersCountDays.getCount_30_45_days()));
        }
    }
}
