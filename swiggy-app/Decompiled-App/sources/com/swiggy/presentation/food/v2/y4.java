package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Callout calloutDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HabitMilestoneInfo(calloutDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                calloutDecode = Callout.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HabitMilestoneInfo habitMilestoneInfo = (HabitMilestoneInfo) obj;
        if (habitMilestoneInfo.getCallout() != null) {
            Callout.ADAPTER.encodeWithTag(protoWriter, 1, habitMilestoneInfo.getCallout());
        }
        protoWriter.writeBytes(habitMilestoneInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HabitMilestoneInfo habitMilestoneInfo = (HabitMilestoneInfo) obj;
        int iE = habitMilestoneInfo.unknownFields().e();
        return habitMilestoneInfo.getCallout() != null ? Callout.ADAPTER.encodedSizeWithTag(1, habitMilestoneInfo.getCallout()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Callout callout = ((HabitMilestoneInfo) obj).getCallout();
        return new HabitMilestoneInfo(callout != null ? Callout.ADAPTER.redact(callout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HabitMilestoneInfo habitMilestoneInfo = (HabitMilestoneInfo) obj;
        reverseProtoWriter.writeBytes(habitMilestoneInfo.unknownFields());
        if (habitMilestoneInfo.getCallout() != null) {
            Callout.ADAPTER.encodeWithTag(reverseProtoWriter, 1, habitMilestoneInfo.getCallout());
        }
    }
}
