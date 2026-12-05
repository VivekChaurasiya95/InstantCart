package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Macro.Info(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Macro.Info info = (Macro.Info) obj;
        if (!Intrinsics.e(info.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, info.getName());
        }
        if (!Intrinsics.e(info.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, info.getValue_());
        }
        if (!Intrinsics.e(info.getUnit(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, info.getUnit());
        }
        protoWriter.writeBytes(info.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Macro.Info info = (Macro.Info) obj;
        int iE = info.unknownFields().e();
        if (!Intrinsics.e(info.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, info.getName());
        }
        if (!Intrinsics.e(info.getValue_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, info.getValue_());
        }
        return !Intrinsics.e(info.getUnit(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, info.getUnit()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Macro.Info.a((Macro.Info) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Macro.Info info = (Macro.Info) obj;
        reverseProtoWriter.writeBytes(info.unknownFields());
        if (!Intrinsics.e(info.getUnit(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, info.getUnit());
        }
        if (!Intrinsics.e(info.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, info.getValue_());
        }
        if (Intrinsics.e(info.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, info.getName());
    }
}
