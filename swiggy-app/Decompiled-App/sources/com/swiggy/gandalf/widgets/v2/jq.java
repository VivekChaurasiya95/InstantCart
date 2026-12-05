package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class jq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Usage(strDecode, strDecode3, zBooleanValue, zBooleanValue2, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 4) {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Usage usage = (Usage) obj;
        if (!Intrinsics.e(usage.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, usage.getText());
        }
        if (!Intrinsics.e(usage.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, usage.getSub_text());
        }
        if (usage.getText_icon_required()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(usage.getText_icon_required()));
        }
        if (usage.getIs_colored_subtext()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(usage.getIs_colored_subtext()));
        }
        if (!Intrinsics.e(usage.getTag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, usage.getTag());
        }
        protoWriter.writeBytes(usage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Usage usage = (Usage) obj;
        int iE = usage.unknownFields().e();
        if (!Intrinsics.e(usage.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, usage.getText());
        }
        if (!Intrinsics.e(usage.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, usage.getSub_text());
        }
        if (usage.getText_icon_required()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(usage.getText_icon_required()));
        }
        if (usage.getIs_colored_subtext()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(usage.getIs_colored_subtext()));
        }
        return !Intrinsics.e(usage.getTag(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, usage.getTag()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Usage.a((Usage) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Usage usage = (Usage) obj;
        reverseProtoWriter.writeBytes(usage.unknownFields());
        if (!Intrinsics.e(usage.getTag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, usage.getTag());
        }
        if (usage.getIs_colored_subtext()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(usage.getIs_colored_subtext()));
        }
        if (usage.getText_icon_required()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(usage.getText_icon_required()));
        }
        if (!Intrinsics.e(usage.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, usage.getSub_text());
        }
        if (Intrinsics.e(usage.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, usage.getText());
    }
}
