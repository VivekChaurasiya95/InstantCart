package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Deal.Button.ButtonType buttonTypeDecode = Deal.Button.ButtonType.BUTTON_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Deal.Button(buttonTypeDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    buttonTypeDecode = Deal.Button.ButtonType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Deal.Button button = (Deal.Button) obj;
        if (!Intrinsics.e(button.getType(), Deal.Button.ButtonType.BUTTON_TYPE_INVALID.INSTANCE)) {
            Deal.Button.ButtonType.ADAPTER.encodeWithTag(protoWriter, 1, button.getType());
        }
        if (button.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, button.getCta());
        }
        protoWriter.writeBytes(button.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Deal.Button button = (Deal.Button) obj;
        int iE = button.unknownFields().e();
        if (!Intrinsics.e(button.getType(), Deal.Button.ButtonType.BUTTON_TYPE_INVALID.INSTANCE)) {
            iE += Deal.Button.ButtonType.ADAPTER.encodedSizeWithTag(1, button.getType());
        }
        return button.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(2, button.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Deal.Button button = (Deal.Button) obj;
        Cta cta = button.getCta();
        return Deal.Button.a(button, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Deal.Button button = (Deal.Button) obj;
        reverseProtoWriter.writeBytes(button.unknownFields());
        if (button.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, button.getCta());
        }
        if (Intrinsics.e(button.getType(), Deal.Button.ButtonType.BUTTON_TYPE_INVALID.INSTANCE)) {
            return;
        }
        Deal.Button.ButtonType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, button.getType());
    }
}
