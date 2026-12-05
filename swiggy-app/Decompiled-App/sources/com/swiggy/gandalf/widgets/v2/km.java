package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class km extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LinearGradient linearGradientDecode = null;
        TextInfo textInfoDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.CollapsedStateHeaderSection(linearGradientDecode, strDecode, textInfoDecode2, textInfoDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.CollapsedStateHeaderSection collapsedStateHeaderSection = (StatusCard.CollapsedStateHeaderSection) obj;
        if (collapsedStateHeaderSection.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 1, collapsedStateHeaderSection.getGradient());
        }
        if (!Intrinsics.e(collapsedStateHeaderSection.getLeading_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, collapsedStateHeaderSection.getLeading_icon());
        }
        if (collapsedStateHeaderSection.getLeading_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, collapsedStateHeaderSection.getLeading_text());
        }
        if (collapsedStateHeaderSection.getTrailing_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 4, collapsedStateHeaderSection.getTrailing_text());
        }
        if (!Intrinsics.e(collapsedStateHeaderSection.getHeader_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, collapsedStateHeaderSection.getHeader_text_color());
        }
        protoWriter.writeBytes(collapsedStateHeaderSection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.CollapsedStateHeaderSection collapsedStateHeaderSection = (StatusCard.CollapsedStateHeaderSection) obj;
        int iE = collapsedStateHeaderSection.unknownFields().e();
        if (collapsedStateHeaderSection.getGradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(1, collapsedStateHeaderSection.getGradient());
        }
        if (!Intrinsics.e(collapsedStateHeaderSection.getLeading_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, collapsedStateHeaderSection.getLeading_icon());
        }
        if (collapsedStateHeaderSection.getLeading_text() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, collapsedStateHeaderSection.getLeading_text());
        }
        if (collapsedStateHeaderSection.getTrailing_text() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(4, collapsedStateHeaderSection.getTrailing_text());
        }
        return !Intrinsics.e(collapsedStateHeaderSection.getHeader_text_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, collapsedStateHeaderSection.getHeader_text_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.CollapsedStateHeaderSection collapsedStateHeaderSection = (StatusCard.CollapsedStateHeaderSection) obj;
        LinearGradient gradient = collapsedStateHeaderSection.getGradient();
        LinearGradient linearGradientRedact = gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null;
        TextInfo leading_text = collapsedStateHeaderSection.getLeading_text();
        TextInfo textInfoRedact = leading_text != null ? TextInfo.ADAPTER.redact(leading_text) : null;
        TextInfo trailing_text = collapsedStateHeaderSection.getTrailing_text();
        return StatusCard.CollapsedStateHeaderSection.a(collapsedStateHeaderSection, linearGradientRedact, textInfoRedact, trailing_text != null ? TextInfo.ADAPTER.redact(trailing_text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.CollapsedStateHeaderSection collapsedStateHeaderSection = (StatusCard.CollapsedStateHeaderSection) obj;
        reverseProtoWriter.writeBytes(collapsedStateHeaderSection.unknownFields());
        if (!Intrinsics.e(collapsedStateHeaderSection.getHeader_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, collapsedStateHeaderSection.getHeader_text_color());
        }
        if (collapsedStateHeaderSection.getTrailing_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, collapsedStateHeaderSection.getTrailing_text());
        }
        if (collapsedStateHeaderSection.getLeading_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, collapsedStateHeaderSection.getLeading_text());
        }
        if (!Intrinsics.e(collapsedStateHeaderSection.getLeading_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, collapsedStateHeaderSection.getLeading_icon());
        }
        if (collapsedStateHeaderSection.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 1, collapsedStateHeaderSection.getGradient());
        }
    }
}
