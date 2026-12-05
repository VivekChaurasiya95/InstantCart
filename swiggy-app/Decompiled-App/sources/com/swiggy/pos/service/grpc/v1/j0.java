package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        TimeRemainingType timeRemainingTypeDecode = TimeRemainingType.TIME_REMAINING_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TimeRemaining(jLongValue, timeRemainingTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    timeRemainingTypeDecode = TimeRemainingType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TimeRemaining timeRemaining = (TimeRemaining) obj;
        if (timeRemaining.getValue_() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(timeRemaining.getValue_()));
        }
        if (!Intrinsics.e(timeRemaining.getType(), TimeRemainingType.TIME_REMAINING_TYPE_INVALID.INSTANCE)) {
            TimeRemainingType.ADAPTER.encodeWithTag(protoWriter, 2, timeRemaining.getType());
        }
        protoWriter.writeBytes(timeRemaining.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TimeRemaining timeRemaining = (TimeRemaining) obj;
        int iE = timeRemaining.unknownFields().e();
        if (timeRemaining.getValue_() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(timeRemaining.getValue_()));
        }
        return !Intrinsics.e(timeRemaining.getType(), TimeRemainingType.TIME_REMAINING_TYPE_INVALID.INSTANCE) ? TimeRemainingType.ADAPTER.encodedSizeWithTag(2, timeRemaining.getType()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TimeRemaining.a((TimeRemaining) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TimeRemaining timeRemaining = (TimeRemaining) obj;
        reverseProtoWriter.writeBytes(timeRemaining.unknownFields());
        if (!Intrinsics.e(timeRemaining.getType(), TimeRemainingType.TIME_REMAINING_TYPE_INVALID.INSTANCE)) {
            TimeRemainingType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, timeRemaining.getType());
        }
        if (timeRemaining.getValue_() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(timeRemaining.getValue_()));
        }
    }
}
