package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        InputType inputTypeDecode = InputType.INPUT_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextInput(strDecode2, strDecode, inputTypeDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    inputTypeDecode = InputType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextInput textInput = (TextInput) obj;
        if (!Intrinsics.e(textInput.getLabel(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textInput.getLabel());
        }
        if (!Intrinsics.e(textInput.getPlaceholder(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, textInput.getPlaceholder());
        }
        if (!Intrinsics.e(textInput.getInput_type(), InputType.INPUT_TYPE_INVALID.INSTANCE)) {
            InputType.ADAPTER.encodeWithTag(protoWriter, 3, textInput.getInput_type());
        }
        if (textInput.getIs_optional()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(textInput.getIs_optional()));
        }
        protoWriter.writeBytes(textInput.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextInput textInput = (TextInput) obj;
        int iE = textInput.unknownFields().e();
        if (!Intrinsics.e(textInput.getLabel(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textInput.getLabel());
        }
        if (!Intrinsics.e(textInput.getPlaceholder(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, textInput.getPlaceholder());
        }
        if (!Intrinsics.e(textInput.getInput_type(), InputType.INPUT_TYPE_INVALID.INSTANCE)) {
            iE += InputType.ADAPTER.encodedSizeWithTag(3, textInput.getInput_type());
        }
        return textInput.getIs_optional() ? ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(textInput.getIs_optional())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TextInput.a((TextInput) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextInput textInput = (TextInput) obj;
        reverseProtoWriter.writeBytes(textInput.unknownFields());
        if (textInput.getIs_optional()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(textInput.getIs_optional()));
        }
        if (!Intrinsics.e(textInput.getInput_type(), InputType.INPUT_TYPE_INVALID.INSTANCE)) {
            InputType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, textInput.getInput_type());
        }
        if (!Intrinsics.e(textInput.getPlaceholder(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, textInput.getPlaceholder());
        }
        if (Intrinsics.e(textInput.getLabel(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textInput.getLabel());
    }
}
