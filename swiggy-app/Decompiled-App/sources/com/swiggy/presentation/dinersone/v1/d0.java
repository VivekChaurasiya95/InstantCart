package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutCta(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode5 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutCta dineoutCta = (DineoutCta) obj;
        if (!Intrinsics.e(dineoutCta.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dineoutCta.getText());
        }
        if (!Intrinsics.e(dineoutCta.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dineoutCta.getLink());
        }
        if (!Intrinsics.e(dineoutCta.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dineoutCta.getType());
        }
        if (!Intrinsics.e(dineoutCta.getDls_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dineoutCta.getDls_type());
        }
        if (!Intrinsics.e(dineoutCta.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, dineoutCta.getMessage());
        }
        protoWriter.writeBytes(dineoutCta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutCta dineoutCta = (DineoutCta) obj;
        int iE = dineoutCta.unknownFields().e();
        if (!Intrinsics.e(dineoutCta.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dineoutCta.getText());
        }
        if (!Intrinsics.e(dineoutCta.getLink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dineoutCta.getLink());
        }
        if (!Intrinsics.e(dineoutCta.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dineoutCta.getType());
        }
        if (!Intrinsics.e(dineoutCta.getDls_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, dineoutCta.getDls_type());
        }
        return !Intrinsics.e(dineoutCta.getMessage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, dineoutCta.getMessage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DineoutCta.a((DineoutCta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutCta dineoutCta = (DineoutCta) obj;
        reverseProtoWriter.writeBytes(dineoutCta.unknownFields());
        if (!Intrinsics.e(dineoutCta.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, dineoutCta.getMessage());
        }
        if (!Intrinsics.e(dineoutCta.getDls_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, dineoutCta.getDls_type());
        }
        if (!Intrinsics.e(dineoutCta.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dineoutCta.getType());
        }
        if (!Intrinsics.e(dineoutCta.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dineoutCta.getLink());
        }
        if (Intrinsics.e(dineoutCta.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dineoutCta.getText());
    }
}
