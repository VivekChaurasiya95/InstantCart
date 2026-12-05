package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ke extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MealGroup(jLongValue, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(OrderItem.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MealGroup mealGroup = (MealGroup) obj;
        if (mealGroup.getGroup_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(mealGroup.getGroup_id()));
        }
        OrderItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, mealGroup.getItems());
        protoWriter.writeBytes(mealGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MealGroup mealGroup = (MealGroup) obj;
        int iE = mealGroup.unknownFields().e();
        if (mealGroup.getGroup_id() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(mealGroup.getGroup_id()));
        }
        return OrderItem.ADAPTER.asRepeated().encodedSizeWithTag(2, mealGroup.getItems()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MealGroup mealGroup = (MealGroup) obj;
        return MealGroup.a(mealGroup, Internal.m256redactElements(mealGroup.getItems(), OrderItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MealGroup mealGroup = (MealGroup) obj;
        reverseProtoWriter.writeBytes(mealGroup.unknownFields());
        OrderItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, mealGroup.getItems());
        if (mealGroup.getGroup_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(mealGroup.getGroup_id()));
        }
    }
}
