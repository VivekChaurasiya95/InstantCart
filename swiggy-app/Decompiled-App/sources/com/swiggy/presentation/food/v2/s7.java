package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Label;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Label.FontName fontNameDecode = Label.FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NudgeTagInfo(strDecode, strDecode2, strDecode3, strDecode4, fontNameDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    fontNameDecode = Label.FontName.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NudgeTagInfo nudgeTagInfo = (NudgeTagInfo) obj;
        if (!Intrinsics.e(nudgeTagInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nudgeTagInfo.getTitle());
        }
        if (!Intrinsics.e(nudgeTagInfo.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nudgeTagInfo.getText_color());
        }
        if (!Intrinsics.e(nudgeTagInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, nudgeTagInfo.getBackground_color());
        }
        if (!Intrinsics.e(nudgeTagInfo.getSeparator_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, nudgeTagInfo.getSeparator_color());
        }
        if (!Intrinsics.e(nudgeTagInfo.getFont_name(), Label.FontName.FONT_NAME_INVALID.INSTANCE)) {
            Label.FontName.ADAPTER.encodeWithTag(protoWriter, 5, nudgeTagInfo.getFont_name());
        }
        protoWriter.writeBytes(nudgeTagInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NudgeTagInfo nudgeTagInfo = (NudgeTagInfo) obj;
        int iE = nudgeTagInfo.unknownFields().e();
        if (!Intrinsics.e(nudgeTagInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nudgeTagInfo.getTitle());
        }
        if (!Intrinsics.e(nudgeTagInfo.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, nudgeTagInfo.getText_color());
        }
        if (!Intrinsics.e(nudgeTagInfo.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, nudgeTagInfo.getBackground_color());
        }
        if (!Intrinsics.e(nudgeTagInfo.getSeparator_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, nudgeTagInfo.getSeparator_color());
        }
        return !Intrinsics.e(nudgeTagInfo.getFont_name(), Label.FontName.FONT_NAME_INVALID.INSTANCE) ? Label.FontName.ADAPTER.encodedSizeWithTag(5, nudgeTagInfo.getFont_name()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return NudgeTagInfo.a((NudgeTagInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NudgeTagInfo nudgeTagInfo = (NudgeTagInfo) obj;
        reverseProtoWriter.writeBytes(nudgeTagInfo.unknownFields());
        if (!Intrinsics.e(nudgeTagInfo.getFont_name(), Label.FontName.FONT_NAME_INVALID.INSTANCE)) {
            Label.FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 5, nudgeTagInfo.getFont_name());
        }
        if (!Intrinsics.e(nudgeTagInfo.getSeparator_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, nudgeTagInfo.getSeparator_color());
        }
        if (!Intrinsics.e(nudgeTagInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, nudgeTagInfo.getBackground_color());
        }
        if (!Intrinsics.e(nudgeTagInfo.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, nudgeTagInfo.getText_color());
        }
        if (Intrinsics.e(nudgeTagInfo.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, nudgeTagInfo.getTitle());
    }
}
