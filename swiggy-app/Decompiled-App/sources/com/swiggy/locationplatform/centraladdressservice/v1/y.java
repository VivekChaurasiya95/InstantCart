package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        long jLongValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FoodOrdersCountDays(jLongValue, jLongValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FoodOrdersCountDays foodOrdersCountDays = (FoodOrdersCountDays) obj;
        if (foodOrdersCountDays.getCount_15_days() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(foodOrdersCountDays.getCount_15_days()));
        }
        if (foodOrdersCountDays.getCount_30_45_days() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(foodOrdersCountDays.getCount_30_45_days()));
        }
        protoWriter.writeBytes(foodOrdersCountDays.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FoodOrdersCountDays foodOrdersCountDays = (FoodOrdersCountDays) obj;
        int iE = foodOrdersCountDays.unknownFields().e();
        if (foodOrdersCountDays.getCount_15_days() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(foodOrdersCountDays.getCount_15_days()));
        }
        return foodOrdersCountDays.getCount_30_45_days() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(foodOrdersCountDays.getCount_30_45_days())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FoodOrdersCountDays.a((FoodOrdersCountDays) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FoodOrdersCountDays foodOrdersCountDays = (FoodOrdersCountDays) obj;
        reverseProtoWriter.writeBytes(foodOrdersCountDays.unknownFields());
        if (foodOrdersCountDays.getCount_30_45_days() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(foodOrdersCountDays.getCount_30_45_days()));
        }
        if (foodOrdersCountDays.getCount_15_days() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(foodOrdersCountDays.getCount_15_days()));
        }
    }
}
