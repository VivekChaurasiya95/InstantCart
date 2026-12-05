package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Bytes.LogoCtx(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Bytes.LogoCtx logoCtx = (Bytes.LogoCtx) obj;
        if (!Intrinsics.e(logoCtx.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, logoCtx.getImage_id());
        }
        protoWriter.writeBytes(logoCtx.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Bytes.LogoCtx logoCtx = (Bytes.LogoCtx) obj;
        int iE = logoCtx.unknownFields().e();
        return !Intrinsics.e(logoCtx.getImage_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, logoCtx.getImage_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Bytes.LogoCtx.a((Bytes.LogoCtx) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Bytes.LogoCtx logoCtx = (Bytes.LogoCtx) obj;
        reverseProtoWriter.writeBytes(logoCtx.unknownFields());
        if (Intrinsics.e(logoCtx.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, logoCtx.getImage_id());
    }
}
