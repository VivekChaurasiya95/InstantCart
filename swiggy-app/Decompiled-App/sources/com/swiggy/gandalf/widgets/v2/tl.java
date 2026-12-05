package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class tl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SolidBackgroundConfig(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        SolidBackgroundConfig solidBackgroundConfig = (SolidBackgroundConfig) obj;
        if (!Intrinsics.e(solidBackgroundConfig.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, solidBackgroundConfig.getColor());
        }
        protoWriter.writeBytes(solidBackgroundConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SolidBackgroundConfig solidBackgroundConfig = (SolidBackgroundConfig) obj;
        int iE = solidBackgroundConfig.unknownFields().e();
        return !Intrinsics.e(solidBackgroundConfig.getColor(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, solidBackgroundConfig.getColor()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SolidBackgroundConfig.a((SolidBackgroundConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SolidBackgroundConfig solidBackgroundConfig = (SolidBackgroundConfig) obj;
        reverseProtoWriter.writeBytes(solidBackgroundConfig.unknownFields());
        if (Intrinsics.e(solidBackgroundConfig.getColor(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, solidBackgroundConfig.getColor());
    }
}
