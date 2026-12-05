package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Annotation(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Annotation annotation = (Annotation) obj;
        if (!Intrinsics.e(annotation.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, annotation.getName());
        }
        if (!Intrinsics.e(annotation.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, annotation.getUrl());
        }
        protoWriter.writeBytes(annotation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Annotation annotation = (Annotation) obj;
        int iE = annotation.unknownFields().e();
        if (!Intrinsics.e(annotation.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, annotation.getName());
        }
        return !Intrinsics.e(annotation.getUrl(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, annotation.getUrl()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Annotation.a((Annotation) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Annotation annotation = (Annotation) obj;
        reverseProtoWriter.writeBytes(annotation.unknownFields());
        if (!Intrinsics.e(annotation.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, annotation.getUrl());
        }
        if (Intrinsics.e(annotation.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, annotation.getName());
    }
}
