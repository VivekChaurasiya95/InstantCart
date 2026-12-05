package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RecordInfo(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RecordInfo recordInfo = (RecordInfo) obj;
        if (!Intrinsics.e(recordInfo.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, recordInfo.getValue_());
        }
        if (!Intrinsics.e(recordInfo.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, recordInfo.getFont_color());
        }
        protoWriter.writeBytes(recordInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RecordInfo recordInfo = (RecordInfo) obj;
        int iE = recordInfo.unknownFields().e();
        if (!Intrinsics.e(recordInfo.getValue_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, recordInfo.getValue_());
        }
        return !Intrinsics.e(recordInfo.getFont_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, recordInfo.getFont_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RecordInfo.a((RecordInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RecordInfo recordInfo = (RecordInfo) obj;
        reverseProtoWriter.writeBytes(recordInfo.unknownFields());
        if (!Intrinsics.e(recordInfo.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, recordInfo.getFont_color());
        }
        if (Intrinsics.e(recordInfo.getValue_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, recordInfo.getValue_());
    }
}
