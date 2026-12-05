package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class eh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Label labelDecode = null;
        Cta ctaDecode = null;
        String strDecode = "";
        Label labelDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PageHeader(labelDecode, labelDecode2, strDecode, ctaDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                labelDecode = Label.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                labelDecode2 = Label.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PageHeader pageHeader = (PageHeader) obj;
        if (pageHeader.getTitle() != null) {
            Label.ADAPTER.encodeWithTag(protoWriter, 1, pageHeader.getTitle());
        }
        if (pageHeader.getSubtitle() != null) {
            Label.ADAPTER.encodeWithTag(protoWriter, 2, pageHeader.getSubtitle());
        }
        if (!Intrinsics.e(pageHeader.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, pageHeader.getImage_id());
        }
        if (pageHeader.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, pageHeader.getCta());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 5, pageHeader.getDescription());
        protoWriter.writeBytes(pageHeader.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PageHeader pageHeader = (PageHeader) obj;
        int iE = pageHeader.unknownFields().e();
        if (pageHeader.getTitle() != null) {
            iE += Label.ADAPTER.encodedSizeWithTag(1, pageHeader.getTitle());
        }
        if (pageHeader.getSubtitle() != null) {
            iE += Label.ADAPTER.encodedSizeWithTag(2, pageHeader.getSubtitle());
        }
        if (!Intrinsics.e(pageHeader.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, pageHeader.getImage_id());
        }
        if (pageHeader.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, pageHeader.getCta());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(5, pageHeader.getDescription()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PageHeader pageHeader = (PageHeader) obj;
        Label title = pageHeader.getTitle();
        Label labelRedact = title != null ? Label.ADAPTER.redact(title) : null;
        Label subtitle = pageHeader.getSubtitle();
        Label labelRedact2 = subtitle != null ? Label.ADAPTER.redact(subtitle) : null;
        Cta cta = pageHeader.getCta();
        return PageHeader.a(pageHeader, labelRedact, labelRedact2, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PageHeader pageHeader = (PageHeader) obj;
        reverseProtoWriter.writeBytes(pageHeader.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 5, pageHeader.getDescription());
        if (pageHeader.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, pageHeader.getCta());
        }
        if (!Intrinsics.e(pageHeader.getImage_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, pageHeader.getImage_id());
        }
        if (pageHeader.getSubtitle() != null) {
            Label.ADAPTER.encodeWithTag(reverseProtoWriter, 2, pageHeader.getSubtitle());
        }
        if (pageHeader.getTitle() != null) {
            Label.ADAPTER.encodeWithTag(reverseProtoWriter, 1, pageHeader.getTitle());
        }
    }
}
