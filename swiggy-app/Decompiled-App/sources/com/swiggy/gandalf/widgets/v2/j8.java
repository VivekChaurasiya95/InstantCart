package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LinearGradient linearGradientDecode = null;
        TextInfo textInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FooterInfo(linearGradientDecode, textInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FooterInfo footerInfo = (FooterInfo) obj;
        if (footerInfo.getLinear_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 1, footerInfo.getLinear_gradient());
        }
        if (footerInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, footerInfo.getText());
        }
        protoWriter.writeBytes(footerInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FooterInfo footerInfo = (FooterInfo) obj;
        int iE = footerInfo.unknownFields().e();
        if (footerInfo.getLinear_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(1, footerInfo.getLinear_gradient());
        }
        return footerInfo.getText() != null ? TextInfo.ADAPTER.encodedSizeWithTag(2, footerInfo.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FooterInfo footerInfo = (FooterInfo) obj;
        LinearGradient linear_gradient = footerInfo.getLinear_gradient();
        LinearGradient linearGradientRedact = linear_gradient != null ? LinearGradient.ADAPTER.redact(linear_gradient) : null;
        TextInfo text = footerInfo.getText();
        return new FooterInfo(linearGradientRedact, text != null ? TextInfo.ADAPTER.redact(text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FooterInfo footerInfo = (FooterInfo) obj;
        reverseProtoWriter.writeBytes(footerInfo.unknownFields());
        if (footerInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, footerInfo.getText());
        }
        if (footerInfo.getLinear_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 1, footerInfo.getLinear_gradient());
        }
    }
}
