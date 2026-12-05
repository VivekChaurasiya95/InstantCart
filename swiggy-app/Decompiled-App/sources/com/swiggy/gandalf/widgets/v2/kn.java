package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class kn extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Suggestions(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Suggestions suggestions = (Suggestions) obj;
        if (!Intrinsics.e(suggestions.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, suggestions.getIcon());
        }
        if (!Intrinsics.e(suggestions.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, suggestions.getText());
        }
        protoWriter.writeBytes(suggestions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Suggestions suggestions = (Suggestions) obj;
        int iE = suggestions.unknownFields().e();
        if (!Intrinsics.e(suggestions.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, suggestions.getIcon());
        }
        return !Intrinsics.e(suggestions.getText(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, suggestions.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Suggestions.a((Suggestions) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Suggestions suggestions = (Suggestions) obj;
        reverseProtoWriter.writeBytes(suggestions.unknownFields());
        if (!Intrinsics.e(suggestions.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, suggestions.getText());
        }
        if (Intrinsics.e(suggestions.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, suggestions.getIcon());
    }
}
