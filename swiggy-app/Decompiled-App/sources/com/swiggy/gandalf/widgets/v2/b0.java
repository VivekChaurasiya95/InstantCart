package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Asset.Cta(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Asset.Cta cta = (Asset.Cta) obj;
        if (!Intrinsics.e(cta.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, cta.getLink());
        }
        if (!Intrinsics.e(cta.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, cta.getText());
        }
        if (!Intrinsics.e(cta.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, cta.getType());
        }
        if (!Intrinsics.e(cta.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, cta.getSubtext());
        }
        protoWriter.writeBytes(cta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Asset.Cta cta = (Asset.Cta) obj;
        int iE = cta.unknownFields().e();
        if (!Intrinsics.e(cta.getLink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, cta.getLink());
        }
        if (!Intrinsics.e(cta.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, cta.getText());
        }
        if (!Intrinsics.e(cta.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, cta.getType());
        }
        return !Intrinsics.e(cta.getSubtext(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, cta.getSubtext()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Asset.Cta.a((Asset.Cta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Asset.Cta cta = (Asset.Cta) obj;
        reverseProtoWriter.writeBytes(cta.unknownFields());
        if (!Intrinsics.e(cta.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, cta.getSubtext());
        }
        if (!Intrinsics.e(cta.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, cta.getType());
        }
        if (!Intrinsics.e(cta.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, cta.getText());
        }
        if (Intrinsics.e(cta.getLink(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, cta.getLink());
    }
}
