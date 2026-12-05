package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class da extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        StylizedText stylizedTextDecode = null;
        StylizedText stylizedTextDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HeaderSection(stylizedTextDecode, stylizedTextDecode2, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                stylizedTextDecode2 = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HeaderSection headerSection = (HeaderSection) obj;
        if (headerSection.getLeft_title() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 1, headerSection.getLeft_title());
        }
        if (headerSection.getRight_title() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 2, headerSection.getRight_title());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 3, headerSection.getLeft_image_ids());
        protoWriter.writeBytes(headerSection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HeaderSection headerSection = (HeaderSection) obj;
        int iE = headerSection.unknownFields().e();
        if (headerSection.getLeft_title() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(1, headerSection.getLeft_title());
        }
        if (headerSection.getRight_title() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(2, headerSection.getRight_title());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(3, headerSection.getLeft_image_ids()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HeaderSection headerSection = (HeaderSection) obj;
        StylizedText left_title = headerSection.getLeft_title();
        StylizedText stylizedTextRedact = left_title != null ? StylizedText.ADAPTER.redact(left_title) : null;
        StylizedText right_title = headerSection.getRight_title();
        return HeaderSection.a(headerSection, stylizedTextRedact, right_title != null ? StylizedText.ADAPTER.redact(right_title) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HeaderSection headerSection = (HeaderSection) obj;
        reverseProtoWriter.writeBytes(headerSection.unknownFields());
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 3, headerSection.getLeft_image_ids());
        if (headerSection.getRight_title() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, headerSection.getRight_title());
        }
        if (headerSection.getLeft_title() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, headerSection.getLeft_title());
        }
    }
}
