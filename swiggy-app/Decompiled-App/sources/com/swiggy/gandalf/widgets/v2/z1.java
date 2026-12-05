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
public final class z1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Button.ButtonType buttonTypeDecode = Button.ButtonType.BUTTON_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Button(textInfoDecode, strDecode, buttonTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    buttonTypeDecode = Button.ButtonType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Button button = (Button) obj;
        if (button.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, button.getText());
        }
        if (!Intrinsics.e(button.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, button.getLink());
        }
        if (!Intrinsics.e(button.getCta_type(), Button.ButtonType.BUTTON_TYPE_INVALID.INSTANCE)) {
            Button.ButtonType.ADAPTER.encodeWithTag(protoWriter, 3, button.getCta_type());
        }
        protoWriter.writeBytes(button.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Button button = (Button) obj;
        int iE = button.unknownFields().e();
        if (button.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, button.getText());
        }
        if (!Intrinsics.e(button.getLink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, button.getLink());
        }
        return !Intrinsics.e(button.getCta_type(), Button.ButtonType.BUTTON_TYPE_INVALID.INSTANCE) ? Button.ButtonType.ADAPTER.encodedSizeWithTag(3, button.getCta_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Button button = (Button) obj;
        TextInfo text = button.getText();
        return Button.a(button, text != null ? TextInfo.ADAPTER.redact(text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Button button = (Button) obj;
        reverseProtoWriter.writeBytes(button.unknownFields());
        if (!Intrinsics.e(button.getCta_type(), Button.ButtonType.BUTTON_TYPE_INVALID.INSTANCE)) {
            Button.ButtonType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, button.getCta_type());
        }
        if (!Intrinsics.e(button.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, button.getLink());
        }
        if (button.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, button.getText());
        }
    }
}
