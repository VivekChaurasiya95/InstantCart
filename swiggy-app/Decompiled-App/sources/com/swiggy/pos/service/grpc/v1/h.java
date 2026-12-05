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
public final class h extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        BufferType bufferTypeDecode = BufferType.BUFFER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TimeRemaining timeRemainingDecode = null;
        boolean zBooleanValue = false;
        TimeRemaining timeRemainingDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Buffer(timeRemainingDecode2, bufferTypeDecode, zBooleanValue, timeRemainingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                timeRemainingDecode2 = TimeRemaining.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    bufferTypeDecode = BufferType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                timeRemainingDecode = TimeRemaining.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Buffer buffer = (Buffer) obj;
        if (buffer.getTime_remaining() != null) {
            TimeRemaining.ADAPTER.encodeWithTag(protoWriter, 1, buffer.getTime_remaining());
        }
        if (!Intrinsics.e(buffer.getType(), BufferType.BUFFER_TYPE_INVALID.INSTANCE)) {
            BufferType.ADAPTER.encodeWithTag(protoWriter, 2, buffer.getType());
        }
        if (buffer.getShow_text()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(buffer.getShow_text()));
        }
        if (buffer.getInitial_counter_value() != null) {
            TimeRemaining.ADAPTER.encodeWithTag(protoWriter, 4, buffer.getInitial_counter_value());
        }
        protoWriter.writeBytes(buffer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Buffer buffer = (Buffer) obj;
        int iE = buffer.unknownFields().e();
        if (buffer.getTime_remaining() != null) {
            iE += TimeRemaining.ADAPTER.encodedSizeWithTag(1, buffer.getTime_remaining());
        }
        if (!Intrinsics.e(buffer.getType(), BufferType.BUFFER_TYPE_INVALID.INSTANCE)) {
            iE += BufferType.ADAPTER.encodedSizeWithTag(2, buffer.getType());
        }
        if (buffer.getShow_text()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(buffer.getShow_text()));
        }
        return buffer.getInitial_counter_value() != null ? TimeRemaining.ADAPTER.encodedSizeWithTag(4, buffer.getInitial_counter_value()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Buffer buffer = (Buffer) obj;
        TimeRemaining time_remaining = buffer.getTime_remaining();
        TimeRemaining timeRemainingRedact = time_remaining != null ? TimeRemaining.ADAPTER.redact(time_remaining) : null;
        TimeRemaining initial_counter_value = buffer.getInitial_counter_value();
        return Buffer.a(buffer, timeRemainingRedact, initial_counter_value != null ? TimeRemaining.ADAPTER.redact(initial_counter_value) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Buffer buffer = (Buffer) obj;
        reverseProtoWriter.writeBytes(buffer.unknownFields());
        if (buffer.getInitial_counter_value() != null) {
            TimeRemaining.ADAPTER.encodeWithTag(reverseProtoWriter, 4, buffer.getInitial_counter_value());
        }
        if (buffer.getShow_text()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(buffer.getShow_text()));
        }
        if (!Intrinsics.e(buffer.getType(), BufferType.BUFFER_TYPE_INVALID.INSTANCE)) {
            BufferType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, buffer.getType());
        }
        if (buffer.getTime_remaining() != null) {
            TimeRemaining.ADAPTER.encodeWithTag(reverseProtoWriter, 1, buffer.getTime_remaining());
        }
    }
}
