package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class tp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new C0211Tooltip(strDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        C0211Tooltip c0211Tooltip = (C0211Tooltip) obj;
        if (!Intrinsics.e(c0211Tooltip.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, c0211Tooltip.getTitle());
        }
        if (c0211Tooltip.getFrequency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(c0211Tooltip.getFrequency()));
        }
        protoWriter.writeBytes(c0211Tooltip.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        C0211Tooltip c0211Tooltip = (C0211Tooltip) obj;
        int iE = c0211Tooltip.unknownFields().e();
        if (!Intrinsics.e(c0211Tooltip.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, c0211Tooltip.getTitle());
        }
        return c0211Tooltip.getFrequency() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(c0211Tooltip.getFrequency())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return C0211Tooltip.a((C0211Tooltip) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        C0211Tooltip c0211Tooltip = (C0211Tooltip) obj;
        reverseProtoWriter.writeBytes(c0211Tooltip.unknownFields());
        if (c0211Tooltip.getFrequency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(c0211Tooltip.getFrequency()));
        }
        if (Intrinsics.e(c0211Tooltip.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, c0211Tooltip.getTitle());
    }
}
