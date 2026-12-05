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
public final class lb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        InlineSeparatorConfig.SeparatorType separatorTypeDecode = InlineSeparatorConfig.SeparatorType.SEPARATOR_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        InlineSeparatorConfig.InlineSeparatorConfigStyle inlineSeparatorConfigStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InlineSeparatorConfig(separatorTypeDecode, textInfoDecode, inlineSeparatorConfigStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    separatorTypeDecode = InlineSeparatorConfig.SeparatorType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                inlineSeparatorConfigStyleDecode = InlineSeparatorConfig.InlineSeparatorConfigStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InlineSeparatorConfig inlineSeparatorConfig = (InlineSeparatorConfig) obj;
        if (!Intrinsics.e(inlineSeparatorConfig.getType(), InlineSeparatorConfig.SeparatorType.SEPARATOR_TYPE_INVALID.INSTANCE)) {
            InlineSeparatorConfig.SeparatorType.ADAPTER.encodeWithTag(protoWriter, 1, inlineSeparatorConfig.getType());
        }
        if (inlineSeparatorConfig.getStyle() != null) {
            InlineSeparatorConfig.InlineSeparatorConfigStyle.ADAPTER.encodeWithTag(protoWriter, 5, inlineSeparatorConfig.getStyle());
        }
        TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, inlineSeparatorConfig.getText());
        protoWriter.writeBytes(inlineSeparatorConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InlineSeparatorConfig inlineSeparatorConfig = (InlineSeparatorConfig) obj;
        int iE = inlineSeparatorConfig.unknownFields().e();
        if (!Intrinsics.e(inlineSeparatorConfig.getType(), InlineSeparatorConfig.SeparatorType.SEPARATOR_TYPE_INVALID.INSTANCE)) {
            iE += InlineSeparatorConfig.SeparatorType.ADAPTER.encodedSizeWithTag(1, inlineSeparatorConfig.getType());
        }
        int iEncodedSizeWithTag = TextInfo.ADAPTER.encodedSizeWithTag(2, inlineSeparatorConfig.getText()) + iE;
        return inlineSeparatorConfig.getStyle() != null ? InlineSeparatorConfig.InlineSeparatorConfigStyle.ADAPTER.encodedSizeWithTag(5, inlineSeparatorConfig.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InlineSeparatorConfig inlineSeparatorConfig = (InlineSeparatorConfig) obj;
        TextInfo text = inlineSeparatorConfig.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        InlineSeparatorConfig.InlineSeparatorConfigStyle style = inlineSeparatorConfig.getStyle();
        return InlineSeparatorConfig.a(inlineSeparatorConfig, textInfoRedact, style != null ? InlineSeparatorConfig.InlineSeparatorConfigStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InlineSeparatorConfig inlineSeparatorConfig = (InlineSeparatorConfig) obj;
        reverseProtoWriter.writeBytes(inlineSeparatorConfig.unknownFields());
        TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, inlineSeparatorConfig.getText());
        if (inlineSeparatorConfig.getStyle() != null) {
            InlineSeparatorConfig.InlineSeparatorConfigStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, inlineSeparatorConfig.getStyle());
        }
        if (Intrinsics.e(inlineSeparatorConfig.getType(), InlineSeparatorConfig.SeparatorType.SEPARATOR_TYPE_INVALID.INSTANCE)) {
            return;
        }
        InlineSeparatorConfig.SeparatorType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, inlineSeparatorConfig.getType());
    }
}
