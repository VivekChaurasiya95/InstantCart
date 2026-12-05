package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class cf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Meta(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Meta meta = (Meta) obj;
        if (!Intrinsics.e(meta.getShort_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, meta.getShort_description());
        }
        if (!Intrinsics.e(meta.getLong_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, meta.getLong_description());
        }
        if (!Intrinsics.e(meta.getDisclaimer(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, meta.getDisclaimer());
        }
        protoWriter.writeBytes(meta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Meta meta = (Meta) obj;
        int iE = meta.unknownFields().e();
        if (!Intrinsics.e(meta.getShort_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, meta.getShort_description());
        }
        if (!Intrinsics.e(meta.getLong_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, meta.getLong_description());
        }
        return !Intrinsics.e(meta.getDisclaimer(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, meta.getDisclaimer()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Meta.a((Meta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Meta meta = (Meta) obj;
        reverseProtoWriter.writeBytes(meta.unknownFields());
        if (!Intrinsics.e(meta.getDisclaimer(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, meta.getDisclaimer());
        }
        if (!Intrinsics.e(meta.getLong_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, meta.getLong_description());
        }
        if (Intrinsics.e(meta.getShort_description(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, meta.getShort_description());
    }
}
