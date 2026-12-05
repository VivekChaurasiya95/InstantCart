package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AccessInfo(textInfoDecode, textInfoDecode2, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AccessInfo accessInfo = (AccessInfo) obj;
        if (accessInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, accessInfo.getText());
        }
        if (accessInfo.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, accessInfo.getSubtext());
        }
        if (accessInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, accessInfo.getCta());
        }
        protoWriter.writeBytes(accessInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AccessInfo accessInfo = (AccessInfo) obj;
        int iE = accessInfo.unknownFields().e();
        if (accessInfo.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, accessInfo.getText());
        }
        if (accessInfo.getSubtext() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, accessInfo.getSubtext());
        }
        return accessInfo.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(3, accessInfo.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AccessInfo accessInfo = (AccessInfo) obj;
        TextInfo text = accessInfo.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextInfo subtext = accessInfo.getSubtext();
        TextInfo textInfoRedact2 = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        Cta cta = accessInfo.getCta();
        return new AccessInfo(textInfoRedact, textInfoRedact2, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AccessInfo accessInfo = (AccessInfo) obj;
        reverseProtoWriter.writeBytes(accessInfo.unknownFields());
        if (accessInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, accessInfo.getCta());
        }
        if (accessInfo.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, accessInfo.getSubtext());
        }
        if (accessInfo.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, accessInfo.getText());
        }
    }
}
