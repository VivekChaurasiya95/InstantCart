package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LogoCtx(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        LogoCtx logoCtx = (LogoCtx) obj;
        if (!Intrinsics.e(logoCtx.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, logoCtx.getLogo());
        }
        if (!Intrinsics.e(logoCtx.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, logoCtx.getText());
        }
        protoWriter.writeBytes(logoCtx.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LogoCtx logoCtx = (LogoCtx) obj;
        int iE = logoCtx.unknownFields().e();
        if (!Intrinsics.e(logoCtx.getLogo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, logoCtx.getLogo());
        }
        return !Intrinsics.e(logoCtx.getText(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, logoCtx.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return LogoCtx.a((LogoCtx) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LogoCtx logoCtx = (LogoCtx) obj;
        reverseProtoWriter.writeBytes(logoCtx.unknownFields());
        if (!Intrinsics.e(logoCtx.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, logoCtx.getText());
        }
        if (Intrinsics.e(logoCtx.getLogo(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, logoCtx.getLogo());
    }
}
