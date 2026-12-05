package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        List arrayList = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag == 1) {
                if (arrayList == null) {
                    long jNextFieldMinLengthInBytes = protoReader.nextFieldMinLengthInBytes();
                    if (jNextFieldMinLengthInBytes > 2147483647L) {
                        jNextFieldMinLengthInBytes = 2147483647L;
                    }
                    arrayList = new ArrayList((int) jNextFieldMinLengthInBytes);
                }
                arrayList.add(ProtoAdapter.INT64.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
        ByteString byteStringEndMessageAndGetUnknownFields = protoReader.endMessageAndGetUnknownFields(jBeginMessage);
        if (arrayList == null) {
            arrayList = EmptyList.f87280a;
        }
        return new TimestampList(arrayList, byteStringEndMessageAndGetUnknownFields);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TimestampList timestampList = (TimestampList) obj;
        ProtoAdapter.INT64.asPacked().encodeWithTag(protoWriter, 1, timestampList.getTimestamp());
        protoWriter.writeBytes(timestampList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TimestampList timestampList = (TimestampList) obj;
        return ProtoAdapter.INT64.asPacked().encodedSizeWithTag(1, timestampList.getTimestamp()) + timestampList.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TimestampList.a((TimestampList) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TimestampList timestampList = (TimestampList) obj;
        reverseProtoWriter.writeBytes(timestampList.unknownFields());
        ProtoAdapter.INT64.asPacked().encodeWithTag(reverseProtoWriter, 1, timestampList.getTimestamp());
    }
}
