package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        List arrayList = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                if (arrayList == null) {
                    long jNextFieldMinLengthInBytes = protoReader.nextFieldMinLengthInBytes();
                    if (jNextFieldMinLengthInBytes > 2147483647L) {
                        jNextFieldMinLengthInBytes = 2147483647L;
                    }
                    arrayList = new ArrayList((int) jNextFieldMinLengthInBytes);
                }
                arrayList.add(ProtoAdapter.INT32.decode(protoReader));
            }
        }
        ByteString byteStringEndMessageAndGetUnknownFields = protoReader.endMessageAndGetUnknownFields(jBeginMessage);
        String str = strDecode;
        if (arrayList == null) {
            arrayList = EmptyList.f87280a;
        }
        return new Dispositions(iIntValue, str, arrayList, byteStringEndMessageAndGetUnknownFields);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Dispositions dispositions = (Dispositions) obj;
        if (dispositions.getId() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(dispositions.getId()));
        }
        if (!Intrinsics.e(dispositions.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dispositions.getValue_());
        }
        ProtoAdapter.INT32.asPacked().encodeWithTag(protoWriter, 3, dispositions.getPossible_ratings());
        protoWriter.writeBytes(dispositions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Dispositions dispositions = (Dispositions) obj;
        int iE = dispositions.unknownFields().e();
        if (dispositions.getId() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(dispositions.getId()));
        }
        if (!Intrinsics.e(dispositions.getValue_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dispositions.getValue_());
        }
        return ProtoAdapter.INT32.asPacked().encodedSizeWithTag(3, dispositions.getPossible_ratings()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Dispositions.a((Dispositions) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Dispositions dispositions = (Dispositions) obj;
        reverseProtoWriter.writeBytes(dispositions.unknownFields());
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.asPacked().encodeWithTag(reverseProtoWriter, 3, dispositions.getPossible_ratings());
        if (!Intrinsics.e(dispositions.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dispositions.getValue_());
        }
        if (dispositions.getId() != 0) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(dispositions.getId()));
        }
    }
}
