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
public final class m extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CounterType counterTypeDecode = CounterType.COUNTER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Buffer bufferDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Counter(counterTypeDecode, bufferDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    counterTypeDecode = CounterType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                bufferDecode = Buffer.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Counter counter = (Counter) obj;
        if (!Intrinsics.e(counter.getType(), CounterType.COUNTER_TYPE_INVALID.INSTANCE)) {
            CounterType.ADAPTER.encodeWithTag(protoWriter, 1, counter.getType());
        }
        if (counter.getBuffer() != null) {
            Buffer.ADAPTER.encodeWithTag(protoWriter, 2, counter.getBuffer());
        }
        protoWriter.writeBytes(counter.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Counter counter = (Counter) obj;
        int iE = counter.unknownFields().e();
        if (!Intrinsics.e(counter.getType(), CounterType.COUNTER_TYPE_INVALID.INSTANCE)) {
            iE += CounterType.ADAPTER.encodedSizeWithTag(1, counter.getType());
        }
        return counter.getBuffer() != null ? Buffer.ADAPTER.encodedSizeWithTag(2, counter.getBuffer()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Counter counter = (Counter) obj;
        Buffer buffer = counter.getBuffer();
        return Counter.a(counter, buffer != null ? Buffer.ADAPTER.redact(buffer) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Counter counter = (Counter) obj;
        reverseProtoWriter.writeBytes(counter.unknownFields());
        if (counter.getBuffer() != null) {
            Buffer.ADAPTER.encodeWithTag(reverseProtoWriter, 2, counter.getBuffer());
        }
        if (Intrinsics.e(counter.getType(), CounterType.COUNTER_TYPE_INVALID.INSTANCE)) {
            return;
        }
        CounterType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, counter.getType());
    }
}
