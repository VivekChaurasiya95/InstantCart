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
public final class ea extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Alignment alignmentDecode = Alignment.ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        HeadingText headingTextDecode = null;
        HeadingText headingTextDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HeaderText(alignmentDecode, headingTextDecode, headingTextDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    alignmentDecode = Alignment.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                headingTextDecode = HeadingText.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                headingTextDecode2 = HeadingText.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HeaderText headerText = (HeaderText) obj;
        if (!Intrinsics.e(headerText.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Alignment.ADAPTER.encodeWithTag(protoWriter, 1, headerText.getAlignment());
        }
        if (headerText.getHeading() != null) {
            HeadingText.ADAPTER.encodeWithTag(protoWriter, 2, headerText.getHeading());
        }
        if (headerText.getSub_heading() != null) {
            HeadingText.ADAPTER.encodeWithTag(protoWriter, 3, headerText.getSub_heading());
        }
        protoWriter.writeBytes(headerText.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HeaderText headerText = (HeaderText) obj;
        int iE = headerText.unknownFields().e();
        if (!Intrinsics.e(headerText.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            iE += Alignment.ADAPTER.encodedSizeWithTag(1, headerText.getAlignment());
        }
        if (headerText.getHeading() != null) {
            iE += HeadingText.ADAPTER.encodedSizeWithTag(2, headerText.getHeading());
        }
        return headerText.getSub_heading() != null ? HeadingText.ADAPTER.encodedSizeWithTag(3, headerText.getSub_heading()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HeaderText headerText = (HeaderText) obj;
        HeadingText heading = headerText.getHeading();
        HeadingText headingTextRedact = heading != null ? HeadingText.ADAPTER.redact(heading) : null;
        HeadingText sub_heading = headerText.getSub_heading();
        return HeaderText.a(headerText, headingTextRedact, sub_heading != null ? HeadingText.ADAPTER.redact(sub_heading) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HeaderText headerText = (HeaderText) obj;
        reverseProtoWriter.writeBytes(headerText.unknownFields());
        if (headerText.getSub_heading() != null) {
            HeadingText.ADAPTER.encodeWithTag(reverseProtoWriter, 3, headerText.getSub_heading());
        }
        if (headerText.getHeading() != null) {
            HeadingText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, headerText.getHeading());
        }
        if (Intrinsics.e(headerText.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            return;
        }
        Alignment.ADAPTER.encodeWithTag(reverseProtoWriter, 1, headerText.getAlignment());
    }
}
