package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ca extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HeaderIcon(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HeaderIcon headerIcon = (HeaderIcon) obj;
        if (!Intrinsics.e(headerIcon.getHeading_prefix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, headerIcon.getHeading_prefix_icon());
        }
        if (!Intrinsics.e(headerIcon.getHeading_suffix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, headerIcon.getHeading_suffix_icon());
        }
        if (!Intrinsics.e(headerIcon.getSub_heading_prefix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, headerIcon.getSub_heading_prefix_icon());
        }
        if (!Intrinsics.e(headerIcon.getSub_heading_suffix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, headerIcon.getSub_heading_suffix_icon());
        }
        protoWriter.writeBytes(headerIcon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HeaderIcon headerIcon = (HeaderIcon) obj;
        int iE = headerIcon.unknownFields().e();
        if (!Intrinsics.e(headerIcon.getHeading_prefix_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, headerIcon.getHeading_prefix_icon());
        }
        if (!Intrinsics.e(headerIcon.getHeading_suffix_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, headerIcon.getHeading_suffix_icon());
        }
        if (!Intrinsics.e(headerIcon.getSub_heading_prefix_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, headerIcon.getSub_heading_prefix_icon());
        }
        return !Intrinsics.e(headerIcon.getSub_heading_suffix_icon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, headerIcon.getSub_heading_suffix_icon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return HeaderIcon.a((HeaderIcon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HeaderIcon headerIcon = (HeaderIcon) obj;
        reverseProtoWriter.writeBytes(headerIcon.unknownFields());
        if (!Intrinsics.e(headerIcon.getSub_heading_suffix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, headerIcon.getSub_heading_suffix_icon());
        }
        if (!Intrinsics.e(headerIcon.getSub_heading_prefix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, headerIcon.getSub_heading_prefix_icon());
        }
        if (!Intrinsics.e(headerIcon.getHeading_suffix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, headerIcon.getHeading_suffix_icon());
        }
        if (Intrinsics.e(headerIcon.getHeading_prefix_icon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, headerIcon.getHeading_prefix_icon());
    }
}
