package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends ProtoAdapter {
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
                return new FoodOrdersCountWeekly(jLongValue, jLongValue2, jLongValue3, jLongValue4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        FoodOrdersCountWeekly foodOrdersCountWeekly = (FoodOrdersCountWeekly) obj;
        if (foodOrdersCountWeekly.getCount_week_day_30_45_days() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(foodOrdersCountWeekly.getCount_week_day_30_45_days()));
        }
        if (foodOrdersCountWeekly.getCount_week_end_30_45_days() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(foodOrdersCountWeekly.getCount_week_end_30_45_days()));
        }
        if (foodOrdersCountWeekly.getCount_week_day_2_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(foodOrdersCountWeekly.getCount_week_day_2_month()));
        }
        if (foodOrdersCountWeekly.getCount_week_end_2_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(foodOrdersCountWeekly.getCount_week_end_2_month()));
        }
        protoWriter.writeBytes(foodOrdersCountWeekly.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FoodOrdersCountWeekly foodOrdersCountWeekly = (FoodOrdersCountWeekly) obj;
        int iE = foodOrdersCountWeekly.unknownFields().e();
        if (foodOrdersCountWeekly.getCount_week_day_30_45_days() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(foodOrdersCountWeekly.getCount_week_day_30_45_days()));
        }
        if (foodOrdersCountWeekly.getCount_week_end_30_45_days() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(foodOrdersCountWeekly.getCount_week_end_30_45_days()));
        }
        if (foodOrdersCountWeekly.getCount_week_day_2_month() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(foodOrdersCountWeekly.getCount_week_day_2_month()));
        }
        return foodOrdersCountWeekly.getCount_week_end_2_month() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(foodOrdersCountWeekly.getCount_week_end_2_month())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FoodOrdersCountWeekly.a((FoodOrdersCountWeekly) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FoodOrdersCountWeekly foodOrdersCountWeekly = (FoodOrdersCountWeekly) obj;
        reverseProtoWriter.writeBytes(foodOrdersCountWeekly.unknownFields());
        if (foodOrdersCountWeekly.getCount_week_end_2_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 4, Long.valueOf(foodOrdersCountWeekly.getCount_week_end_2_month()));
        }
        if (foodOrdersCountWeekly.getCount_week_day_2_month() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 3, Long.valueOf(foodOrdersCountWeekly.getCount_week_day_2_month()));
        }
        if (foodOrdersCountWeekly.getCount_week_end_30_45_days() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(foodOrdersCountWeekly.getCount_week_end_30_45_days()));
        }
        if (foodOrdersCountWeekly.getCount_week_day_30_45_days() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(foodOrdersCountWeekly.getCount_week_day_30_45_days()));
        }
    }
}
