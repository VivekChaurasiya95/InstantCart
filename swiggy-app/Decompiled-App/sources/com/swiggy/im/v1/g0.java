package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        int iIntValue = 0;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DocumentInfo(strDecode, strDecode4, strDecode2, strDecode3, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DocumentInfo documentInfo = (DocumentInfo) obj;
        if (!Intrinsics.e(documentInfo.getDoc_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, documentInfo.getDoc_id());
        }
        if (!Intrinsics.e(documentInfo.getDoc_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, documentInfo.getDoc_type());
        }
        if (!Intrinsics.e(documentInfo.getThumbnail_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, documentInfo.getThumbnail_url());
        }
        if (!Intrinsics.e(documentInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, documentInfo.getName());
        }
        if (documentInfo.getPage_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(documentInfo.getPage_count()));
        }
        protoWriter.writeBytes(documentInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DocumentInfo documentInfo = (DocumentInfo) obj;
        int iE = documentInfo.unknownFields().e();
        if (!Intrinsics.e(documentInfo.getDoc_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, documentInfo.getDoc_id());
        }
        if (!Intrinsics.e(documentInfo.getDoc_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, documentInfo.getDoc_type());
        }
        if (!Intrinsics.e(documentInfo.getThumbnail_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, documentInfo.getThumbnail_url());
        }
        if (!Intrinsics.e(documentInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, documentInfo.getName());
        }
        return documentInfo.getPage_count() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(documentInfo.getPage_count())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DocumentInfo.a((DocumentInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DocumentInfo documentInfo = (DocumentInfo) obj;
        reverseProtoWriter.writeBytes(documentInfo.unknownFields());
        if (documentInfo.getPage_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(documentInfo.getPage_count()));
        }
        if (!Intrinsics.e(documentInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, documentInfo.getName());
        }
        if (!Intrinsics.e(documentInfo.getThumbnail_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, documentInfo.getThumbnail_url());
        }
        if (!Intrinsics.e(documentInfo.getDoc_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, documentInfo.getDoc_type());
        }
        if (Intrinsics.e(documentInfo.getDoc_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, documentInfo.getDoc_id());
    }
}
