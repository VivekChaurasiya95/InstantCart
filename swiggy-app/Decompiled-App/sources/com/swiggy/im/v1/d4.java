package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        RecipientType recipientTypeDecode = RecipientType.RECIPIENT_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        RadioInput radioInputDecode = null;
        MobileNumberInput mobileNumberInputDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RecipientOption(recipientTypeDecode, radioInputDecode, arrayList, mobileNumberInputDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    recipientTypeDecode = RecipientType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                radioInputDecode = RadioInput.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(TextInput.ADAPTER.decode(protoReader));
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                mobileNumberInputDecode = MobileNumberInput.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RecipientOption recipientOption = (RecipientOption) obj;
        if (!Intrinsics.e(recipientOption.getRecipient_type(), RecipientType.RECIPIENT_TYPE_INVALID.INSTANCE)) {
            RecipientType.ADAPTER.encodeWithTag(protoWriter, 1, recipientOption.getRecipient_type());
        }
        if (recipientOption.getRadio_button_input() != null) {
            RadioInput.ADAPTER.encodeWithTag(protoWriter, 2, recipientOption.getRadio_button_input());
        }
        TextInput.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, recipientOption.getText_inputs());
        if (recipientOption.getMobile_number() != null) {
            MobileNumberInput.ADAPTER.encodeWithTag(protoWriter, 4, recipientOption.getMobile_number());
        }
        protoWriter.writeBytes(recipientOption.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RecipientOption recipientOption = (RecipientOption) obj;
        int iE = recipientOption.unknownFields().e();
        if (!Intrinsics.e(recipientOption.getRecipient_type(), RecipientType.RECIPIENT_TYPE_INVALID.INSTANCE)) {
            iE += RecipientType.ADAPTER.encodedSizeWithTag(1, recipientOption.getRecipient_type());
        }
        if (recipientOption.getRadio_button_input() != null) {
            iE += RadioInput.ADAPTER.encodedSizeWithTag(2, recipientOption.getRadio_button_input());
        }
        int iEncodedSizeWithTag = TextInput.ADAPTER.asRepeated().encodedSizeWithTag(3, recipientOption.getText_inputs()) + iE;
        return recipientOption.getMobile_number() != null ? MobileNumberInput.ADAPTER.encodedSizeWithTag(4, recipientOption.getMobile_number()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RecipientOption recipientOption = (RecipientOption) obj;
        RadioInput radio_button_input = recipientOption.getRadio_button_input();
        RadioInput radioInputRedact = radio_button_input != null ? RadioInput.ADAPTER.redact(radio_button_input) : null;
        List listM256redactElements = Internal.m256redactElements(recipientOption.getText_inputs(), TextInput.ADAPTER);
        MobileNumberInput mobile_number = recipientOption.getMobile_number();
        return RecipientOption.a(recipientOption, radioInputRedact, listM256redactElements, mobile_number != null ? MobileNumberInput.ADAPTER.redact(mobile_number) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RecipientOption recipientOption = (RecipientOption) obj;
        reverseProtoWriter.writeBytes(recipientOption.unknownFields());
        if (recipientOption.getMobile_number() != null) {
            MobileNumberInput.ADAPTER.encodeWithTag(reverseProtoWriter, 4, recipientOption.getMobile_number());
        }
        TextInput.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, recipientOption.getText_inputs());
        if (recipientOption.getRadio_button_input() != null) {
            RadioInput.ADAPTER.encodeWithTag(reverseProtoWriter, 2, recipientOption.getRadio_button_input());
        }
        if (Intrinsics.e(recipientOption.getRecipient_type(), RecipientType.RECIPIENT_TYPE_INVALID.INSTANCE)) {
            return;
        }
        RecipientType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, recipientOption.getRecipient_type());
    }
}
