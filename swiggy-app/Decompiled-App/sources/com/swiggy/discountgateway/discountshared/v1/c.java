package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        Cta.Type typeDecode = Cta.Type.TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Cta(typeDecode, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    typeDecode = Cta.Type.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Cta cta = (Cta) obj;
        protoWriter.getClass();
        cta.getClass();
        if (!Intrinsics.e(cta.getCta_type(), Cta.Type.TYPE_INVALID.INSTANCE)) {
            Cta.Type.ADAPTER.encodeWithTag(protoWriter, 1, cta.getCta_type());
        }
        if (!Intrinsics.e(cta.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, cta.getLink());
        }
        if (!Intrinsics.e(cta.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, cta.getText());
        }
        protoWriter.writeBytes(cta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Cta cta = (Cta) obj;
        cta.getClass();
        int iE = cta.unknownFields().e();
        if (!Intrinsics.e(cta.getCta_type(), Cta.Type.TYPE_INVALID.INSTANCE)) {
            iE += Cta.Type.ADAPTER.encodedSizeWithTag(1, cta.getCta_type());
        }
        if (!Intrinsics.e(cta.getLink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, cta.getLink());
        }
        return !Intrinsics.e(cta.getText(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, cta.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Cta cta = (Cta) obj;
        cta.getClass();
        return Cta.a(cta, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Cta cta = (Cta) obj;
        reverseProtoWriter.getClass();
        cta.getClass();
        reverseProtoWriter.writeBytes(cta.unknownFields());
        if (!Intrinsics.e(cta.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, cta.getText());
        }
        if (!Intrinsics.e(cta.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, cta.getLink());
        }
        if (Intrinsics.e(cta.getCta_type(), Cta.Type.TYPE_INVALID.INSTANCE)) {
            return;
        }
        Cta.Type.ADAPTER.encodeWithTag(reverseProtoWriter, 1, cta.getCta_type());
    }
}
