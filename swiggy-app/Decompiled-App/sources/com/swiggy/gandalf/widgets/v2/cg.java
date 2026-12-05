package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class cg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Nudge(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Nudge nudge = (Nudge) obj;
        if (!Intrinsics.e(nudge.getPrompt(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nudge.getPrompt());
        }
        if (!Intrinsics.e(nudge.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nudge.getText());
        }
        protoWriter.writeBytes(nudge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Nudge nudge = (Nudge) obj;
        int iE = nudge.unknownFields().e();
        if (!Intrinsics.e(nudge.getPrompt(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nudge.getPrompt());
        }
        return !Intrinsics.e(nudge.getText(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, nudge.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Nudge.a((Nudge) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Nudge nudge = (Nudge) obj;
        reverseProtoWriter.writeBytes(nudge.unknownFields());
        if (!Intrinsics.e(nudge.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, nudge.getText());
        }
        if (Intrinsics.e(nudge.getPrompt(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, nudge.getPrompt());
    }
}
