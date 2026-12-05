package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BottomBar.StrokeDetails(iIntValue, iIntValue2, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BottomBar.StrokeDetails strokeDetails = (BottomBar.StrokeDetails) obj;
        if (strokeDetails.getRadius() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(strokeDetails.getRadius()));
        }
        if (strokeDetails.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(strokeDetails.getWidth()));
        }
        if (!Intrinsics.e(strokeDetails.getHexcolor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, strokeDetails.getHexcolor());
        }
        protoWriter.writeBytes(strokeDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BottomBar.StrokeDetails strokeDetails = (BottomBar.StrokeDetails) obj;
        int iE = strokeDetails.unknownFields().e();
        if (strokeDetails.getRadius() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(strokeDetails.getRadius()));
        }
        if (strokeDetails.getWidth() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(strokeDetails.getWidth()));
        }
        return !Intrinsics.e(strokeDetails.getHexcolor(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, strokeDetails.getHexcolor()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return BottomBar.StrokeDetails.a((BottomBar.StrokeDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BottomBar.StrokeDetails strokeDetails = (BottomBar.StrokeDetails) obj;
        reverseProtoWriter.writeBytes(strokeDetails.unknownFields());
        if (!Intrinsics.e(strokeDetails.getHexcolor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, strokeDetails.getHexcolor());
        }
        if (strokeDetails.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(strokeDetails.getWidth()));
        }
        if (strokeDetails.getRadius() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(strokeDetails.getRadius()));
        }
    }
}
