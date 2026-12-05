package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CTAType cTATypeDecode = CTAType.CTA_TYPE_INVALID.INSTANCE;
        ButtonType buttonTypeDecode = ButtonType.BUTTON_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            ButtonType buttonType = buttonTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new ButtonInfo(strDecode, cTATypeDecode, strDecode2, strDecode3, buttonType, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag == 2) {
                    try {
                        cTATypeDecode = CTAType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 3) {
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag == 4) {
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag != 5) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    try {
                        buttonTypeDecode = ButtonType.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ButtonInfo buttonInfo = (ButtonInfo) obj;
        if (!Intrinsics.e(buttonInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, buttonInfo.getText());
        }
        if (!Intrinsics.e(buttonInfo.getCta_type(), CTAType.CTA_TYPE_INVALID.INSTANCE)) {
            CTAType.ADAPTER.encodeWithTag(protoWriter, 2, buttonInfo.getCta_type());
        }
        if (!Intrinsics.e(buttonInfo.getButton_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, buttonInfo.getButton_text_color());
        }
        if (!Intrinsics.e(buttonInfo.getButton_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, buttonInfo.getButton_color());
        }
        if (!Intrinsics.e(buttonInfo.getButton_type(), ButtonType.BUTTON_TYPE_INVALID.INSTANCE)) {
            ButtonType.ADAPTER.encodeWithTag(protoWriter, 5, buttonInfo.getButton_type());
        }
        protoWriter.writeBytes(buttonInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ButtonInfo buttonInfo = (ButtonInfo) obj;
        int iE = buttonInfo.unknownFields().e();
        if (!Intrinsics.e(buttonInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, buttonInfo.getText());
        }
        if (!Intrinsics.e(buttonInfo.getCta_type(), CTAType.CTA_TYPE_INVALID.INSTANCE)) {
            iE += CTAType.ADAPTER.encodedSizeWithTag(2, buttonInfo.getCta_type());
        }
        if (!Intrinsics.e(buttonInfo.getButton_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, buttonInfo.getButton_text_color());
        }
        if (!Intrinsics.e(buttonInfo.getButton_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, buttonInfo.getButton_color());
        }
        return !Intrinsics.e(buttonInfo.getButton_type(), ButtonType.BUTTON_TYPE_INVALID.INSTANCE) ? ButtonType.ADAPTER.encodedSizeWithTag(5, buttonInfo.getButton_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ButtonInfo.a((ButtonInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ButtonInfo buttonInfo = (ButtonInfo) obj;
        reverseProtoWriter.writeBytes(buttonInfo.unknownFields());
        if (!Intrinsics.e(buttonInfo.getButton_type(), ButtonType.BUTTON_TYPE_INVALID.INSTANCE)) {
            ButtonType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, buttonInfo.getButton_type());
        }
        if (!Intrinsics.e(buttonInfo.getButton_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, buttonInfo.getButton_color());
        }
        if (!Intrinsics.e(buttonInfo.getButton_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, buttonInfo.getButton_text_color());
        }
        if (!Intrinsics.e(buttonInfo.getCta_type(), CTAType.CTA_TYPE_INVALID.INSTANCE)) {
            CTAType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, buttonInfo.getCta_type());
        }
        if (Intrinsics.e(buttonInfo.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, buttonInfo.getText());
    }
}
