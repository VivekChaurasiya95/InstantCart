package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LogoPosition logoPositionDecode = LogoPosition.LOGO_POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LogoCtx(strDecode, strDecode2, logoPositionDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    logoPositionDecode = LogoPosition.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LogoCtx logoCtx = (LogoCtx) obj;
        if (!Intrinsics.e(logoCtx.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, logoCtx.getText());
        }
        if (!Intrinsics.e(logoCtx.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, logoCtx.getLogo());
        }
        if (!Intrinsics.e(logoCtx.getPosition(), LogoPosition.LOGO_POSITION_INVALID.INSTANCE)) {
            LogoPosition.ADAPTER.encodeWithTag(protoWriter, 3, logoCtx.getPosition());
        }
        protoWriter.writeBytes(logoCtx.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LogoCtx logoCtx = (LogoCtx) obj;
        int iE = logoCtx.unknownFields().e();
        if (!Intrinsics.e(logoCtx.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, logoCtx.getText());
        }
        if (!Intrinsics.e(logoCtx.getLogo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, logoCtx.getLogo());
        }
        return !Intrinsics.e(logoCtx.getPosition(), LogoPosition.LOGO_POSITION_INVALID.INSTANCE) ? LogoPosition.ADAPTER.encodedSizeWithTag(3, logoCtx.getPosition()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return LogoCtx.a((LogoCtx) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LogoCtx logoCtx = (LogoCtx) obj;
        reverseProtoWriter.writeBytes(logoCtx.unknownFields());
        if (!Intrinsics.e(logoCtx.getPosition(), LogoPosition.LOGO_POSITION_INVALID.INSTANCE)) {
            LogoPosition.ADAPTER.encodeWithTag(reverseProtoWriter, 3, logoCtx.getPosition());
        }
        if (!Intrinsics.e(logoCtx.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, logoCtx.getLogo());
        }
        if (Intrinsics.e(logoCtx.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, logoCtx.getText());
    }
}
