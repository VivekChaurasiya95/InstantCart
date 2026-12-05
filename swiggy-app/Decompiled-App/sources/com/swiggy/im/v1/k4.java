package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReelWidget.Header(strDecode, strDecode2, arrayList, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReelWidget.Header header = (ReelWidget.Header) obj;
        if (!Intrinsics.e(header.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, header.getTitle());
        }
        if (!Intrinsics.e(header.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, header.getTitle_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, header.getSubtexts());
        if (!Intrinsics.e(header.getSubtext_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 4, header.getSubtext_color());
        }
        if (!Intrinsics.e(header.getSubtext_icon(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 5, header.getSubtext_icon());
        }
        protoWriter.writeBytes(header.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReelWidget.Header header = (ReelWidget.Header) obj;
        int iE = header.unknownFields().e();
        if (!Intrinsics.e(header.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, header.getTitle());
        }
        if (!Intrinsics.e(header.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, header.getTitle_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(3, header.getSubtexts()) + iE;
        if (!Intrinsics.e(header.getSubtext_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(4, header.getSubtext_color());
        }
        return !Intrinsics.e(header.getSubtext_icon(), "") ? protoAdapter.encodedSizeWithTag(5, header.getSubtext_icon()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ReelWidget.Header.a((ReelWidget.Header) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReelWidget.Header header = (ReelWidget.Header) obj;
        reverseProtoWriter.writeBytes(header.unknownFields());
        if (!Intrinsics.e(header.getSubtext_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, header.getSubtext_icon());
        }
        if (!Intrinsics.e(header.getSubtext_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, header.getSubtext_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, header.getSubtexts());
        if (!Intrinsics.e(header.getTitle_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, header.getTitle_color());
        }
        if (Intrinsics.e(header.getTitle(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, header.getTitle());
    }
}
