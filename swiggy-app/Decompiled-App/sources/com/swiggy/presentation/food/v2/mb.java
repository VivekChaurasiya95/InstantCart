package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.FontName;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class mb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SpecialCategoryTag(strDecode, strDecode2, strDecode3, fontNameDecode, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                try {
                    fontNameDecode = FontName.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SpecialCategoryTag specialCategoryTag = (SpecialCategoryTag) obj;
        if (!Intrinsics.e(specialCategoryTag.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, specialCategoryTag.getText());
        }
        if (!Intrinsics.e(specialCategoryTag.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, specialCategoryTag.getBackground_color());
        }
        if (!Intrinsics.e(specialCategoryTag.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, specialCategoryTag.getText_color());
        }
        if (!Intrinsics.e(specialCategoryTag.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 4, specialCategoryTag.getFont());
        }
        if (!Intrinsics.e(specialCategoryTag.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, specialCategoryTag.getImage_id());
        }
        protoWriter.writeBytes(specialCategoryTag.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SpecialCategoryTag specialCategoryTag = (SpecialCategoryTag) obj;
        int iE = specialCategoryTag.unknownFields().e();
        if (!Intrinsics.e(specialCategoryTag.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, specialCategoryTag.getText());
        }
        if (!Intrinsics.e(specialCategoryTag.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, specialCategoryTag.getBackground_color());
        }
        if (!Intrinsics.e(specialCategoryTag.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, specialCategoryTag.getText_color());
        }
        if (!Intrinsics.e(specialCategoryTag.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(4, specialCategoryTag.getFont());
        }
        return !Intrinsics.e(specialCategoryTag.getImage_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, specialCategoryTag.getImage_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SpecialCategoryTag.a((SpecialCategoryTag) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SpecialCategoryTag specialCategoryTag = (SpecialCategoryTag) obj;
        reverseProtoWriter.writeBytes(specialCategoryTag.unknownFields());
        if (!Intrinsics.e(specialCategoryTag.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, specialCategoryTag.getImage_id());
        }
        if (!Intrinsics.e(specialCategoryTag.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 4, specialCategoryTag.getFont());
        }
        if (!Intrinsics.e(specialCategoryTag.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, specialCategoryTag.getText_color());
        }
        if (!Intrinsics.e(specialCategoryTag.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, specialCategoryTag.getBackground_color());
        }
        if (Intrinsics.e(specialCategoryTag.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, specialCategoryTag.getText());
    }
}
