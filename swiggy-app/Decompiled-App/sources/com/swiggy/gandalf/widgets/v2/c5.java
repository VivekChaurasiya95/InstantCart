package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextBoxV2 textBoxV2Decode = null;
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CriticalCommsWidget.FooterSection(textBoxV2Decode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textBoxV2Decode = TextBoxV2.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CriticalCommsWidget.FooterSection footerSection = (CriticalCommsWidget.FooterSection) obj;
        if (footerSection.getText_info() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(protoWriter, 1, footerSection.getText_info());
        }
        if (footerSection.getShow_loader()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(footerSection.getShow_loader()));
        }
        protoWriter.writeBytes(footerSection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CriticalCommsWidget.FooterSection footerSection = (CriticalCommsWidget.FooterSection) obj;
        int iE = footerSection.unknownFields().e();
        if (footerSection.getText_info() != null) {
            iE += TextBoxV2.ADAPTER.encodedSizeWithTag(1, footerSection.getText_info());
        }
        return footerSection.getShow_loader() ? ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(footerSection.getShow_loader())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CriticalCommsWidget.FooterSection footerSection = (CriticalCommsWidget.FooterSection) obj;
        TextBoxV2 text_info = footerSection.getText_info();
        return CriticalCommsWidget.FooterSection.a(footerSection, text_info != null ? TextBoxV2.ADAPTER.redact(text_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CriticalCommsWidget.FooterSection footerSection = (CriticalCommsWidget.FooterSection) obj;
        reverseProtoWriter.writeBytes(footerSection.unknownFields());
        if (footerSection.getShow_loader()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(footerSection.getShow_loader()));
        }
        if (footerSection.getText_info() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(reverseProtoWriter, 1, footerSection.getText_info());
        }
    }
}
