package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class lk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReviewSummary.Icon(strDecode, iIntValue, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReviewSummary.Icon icon = (ReviewSummary.Icon) obj;
        if (!Intrinsics.e(icon.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, icon.getIcon_id());
        }
        if (icon.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(icon.getHeight()));
        }
        if (icon.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(icon.getWidth()));
        }
        protoWriter.writeBytes(icon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReviewSummary.Icon icon = (ReviewSummary.Icon) obj;
        int iE = icon.unknownFields().e();
        if (!Intrinsics.e(icon.getIcon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, icon.getIcon_id());
        }
        if (icon.getHeight() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(icon.getHeight()));
        }
        return icon.getWidth() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(icon.getWidth())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ReviewSummary.Icon.a((ReviewSummary.Icon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReviewSummary.Icon icon = (ReviewSummary.Icon) obj;
        reverseProtoWriter.writeBytes(icon.unknownFields());
        if (icon.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(icon.getWidth()));
        }
        if (icon.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(icon.getHeight()));
        }
        if (Intrinsics.e(icon.getIcon_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, icon.getIcon_id());
    }
}
