package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ap extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Alignment.ALIGNMENT_INVALID alignment_invalid = Alignment.ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Spacing spacingDecode = null;
        Alignment alignmentDecode = alignment_invalid;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextDetails(strDecode4, spacingDecode, alignmentDecode, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    spacingDecode = Spacing.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    try {
                        alignmentDecode = Alignment.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextDetails textDetails = (TextDetails) obj;
        if (!Intrinsics.e(textDetails.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textDetails.getText());
        }
        if (textDetails.getMargin() != null) {
            Spacing.ADAPTER.encodeWithTag(protoWriter, 2, textDetails.getMargin());
        }
        if (!Intrinsics.e(textDetails.getAlign(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Alignment.ADAPTER.encodeWithTag(protoWriter, 3, textDetails.getAlign());
        }
        if (!Intrinsics.e(textDetails.getWidth(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, textDetails.getWidth());
        }
        if (!Intrinsics.e(textDetails.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, textDetails.getText_color());
        }
        if (!Intrinsics.e(textDetails.getText_variant(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, textDetails.getText_variant());
        }
        protoWriter.writeBytes(textDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextDetails textDetails = (TextDetails) obj;
        int iE = textDetails.unknownFields().e();
        if (!Intrinsics.e(textDetails.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textDetails.getText());
        }
        if (textDetails.getMargin() != null) {
            iE += Spacing.ADAPTER.encodedSizeWithTag(2, textDetails.getMargin());
        }
        if (!Intrinsics.e(textDetails.getAlign(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            iE += Alignment.ADAPTER.encodedSizeWithTag(3, textDetails.getAlign());
        }
        if (!Intrinsics.e(textDetails.getWidth(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, textDetails.getWidth());
        }
        if (!Intrinsics.e(textDetails.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, textDetails.getText_color());
        }
        return !Intrinsics.e(textDetails.getText_variant(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, textDetails.getText_variant()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextDetails textDetails = (TextDetails) obj;
        Spacing margin = textDetails.getMargin();
        return TextDetails.a(textDetails, margin != null ? Spacing.ADAPTER.redact(margin) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextDetails textDetails = (TextDetails) obj;
        reverseProtoWriter.writeBytes(textDetails.unknownFields());
        if (!Intrinsics.e(textDetails.getText_variant(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, textDetails.getText_variant());
        }
        if (!Intrinsics.e(textDetails.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, textDetails.getText_color());
        }
        if (!Intrinsics.e(textDetails.getWidth(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, textDetails.getWidth());
        }
        if (!Intrinsics.e(textDetails.getAlign(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Alignment.ADAPTER.encodeWithTag(reverseProtoWriter, 3, textDetails.getAlign());
        }
        if (textDetails.getMargin() != null) {
            Spacing.ADAPTER.encodeWithTag(reverseProtoWriter, 2, textDetails.getMargin());
        }
        if (Intrinsics.e(textDetails.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textDetails.getText());
    }
}
