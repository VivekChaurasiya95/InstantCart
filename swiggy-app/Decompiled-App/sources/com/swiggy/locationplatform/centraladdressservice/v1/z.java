package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        long jLongValue2 = 0;
        long jLongValue3 = 0;
        long jLongValue4 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FoodOrdersCountMonths(jLongValue, jLongValue2, jLongValue3, jLongValue4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 2) {
                jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 3) {
                jLongValue3 = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                jLongValue4 = ProtoAdapter.INT64.decode(protoReader).longValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FoodOrdersCountMonths foodOrdersCountMonths = (FoodOrdersCountMonths) obj;
        if (foodOrdersCountMonths.getCount_1_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(foodOrdersCountMonths.getCount_1_month()));
        }
        if (foodOrdersCountMonths.getCount_2_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(foodOrdersCountMonths.getCount_2_month()));
        }
        if (foodOrdersCountMonths.getCount_3_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(foodOrdersCountMonths.getCount_3_month()));
        }
        if (foodOrdersCountMonths.getCount_6_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(foodOrdersCountMonths.getCount_6_month()));
        }
        protoWriter.writeBytes(foodOrdersCountMonths.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FoodOrdersCountMonths foodOrdersCountMonths = (FoodOrdersCountMonths) obj;
        int iE = foodOrdersCountMonths.unknownFields().e();
        if (foodOrdersCountMonths.getCount_1_month() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(foodOrdersCountMonths.getCount_1_month()));
        }
        if (foodOrdersCountMonths.getCount_2_month() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(foodOrdersCountMonths.getCount_2_month()));
        }
        if (foodOrdersCountMonths.getCount_3_month() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(foodOrdersCountMonths.getCount_3_month()));
        }
        return foodOrdersCountMonths.getCount_6_month() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(foodOrdersCountMonths.getCount_6_month())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FoodOrdersCountMonths.a((FoodOrdersCountMonths) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FoodOrdersCountMonths foodOrdersCountMonths = (FoodOrdersCountMonths) obj;
        reverseProtoWriter.writeBytes(foodOrdersCountMonths.unknownFields());
        if (foodOrdersCountMonths.getCount_6_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 4, Long.valueOf(foodOrdersCountMonths.getCount_6_month()));
        }
        if (foodOrdersCountMonths.getCount_3_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 3, Long.valueOf(foodOrdersCountMonths.getCount_3_month()));
        }
        if (foodOrdersCountMonths.getCount_2_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(foodOrdersCountMonths.getCount_2_month()));
        }
        if (foodOrdersCountMonths.getCount_1_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(foodOrdersCountMonths.getCount_1_month()));
        }
    }
}
