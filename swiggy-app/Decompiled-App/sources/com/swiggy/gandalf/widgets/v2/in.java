package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class in extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        CreativeInfo creativeInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Suggestion(strDecode, creativeInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                creativeInfoDecode = CreativeInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Suggestion suggestion = (Suggestion) obj;
        if (!Intrinsics.e(suggestion.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, suggestion.getText());
        }
        if (suggestion.getPrefix_icon() != null) {
            CreativeInfo.ADAPTER.encodeWithTag(protoWriter, 2, suggestion.getPrefix_icon());
        }
        protoWriter.writeBytes(suggestion.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Suggestion suggestion = (Suggestion) obj;
        int iE = suggestion.unknownFields().e();
        if (!Intrinsics.e(suggestion.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, suggestion.getText());
        }
        return suggestion.getPrefix_icon() != null ? CreativeInfo.ADAPTER.encodedSizeWithTag(2, suggestion.getPrefix_icon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Suggestion suggestion = (Suggestion) obj;
        CreativeInfo prefix_icon = suggestion.getPrefix_icon();
        return Suggestion.a(suggestion, prefix_icon != null ? CreativeInfo.ADAPTER.redact(prefix_icon) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Suggestion suggestion = (Suggestion) obj;
        reverseProtoWriter.writeBytes(suggestion.unknownFields());
        if (suggestion.getPrefix_icon() != null) {
            CreativeInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, suggestion.getPrefix_icon());
        }
        if (Intrinsics.e(suggestion.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, suggestion.getText());
    }
}
