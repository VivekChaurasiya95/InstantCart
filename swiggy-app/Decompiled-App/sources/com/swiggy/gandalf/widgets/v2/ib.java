package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ib extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ImageTooltipInfo(strDecode, strDecode3, strDecode2, iIntValue, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ImageTooltipInfo imageTooltipInfo = (ImageTooltipInfo) obj;
        if (!Intrinsics.e(imageTooltipInfo.getAnchor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, imageTooltipInfo.getAnchor());
        }
        if (!Intrinsics.e(imageTooltipInfo.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, imageTooltipInfo.getImage());
        }
        if (!Intrinsics.e(imageTooltipInfo.getColour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, imageTooltipInfo.getColour());
        }
        if (imageTooltipInfo.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(imageTooltipInfo.getWidth()));
        }
        if (imageTooltipInfo.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(imageTooltipInfo.getHeight()));
        }
        protoWriter.writeBytes(imageTooltipInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageTooltipInfo imageTooltipInfo = (ImageTooltipInfo) obj;
        int iE = imageTooltipInfo.unknownFields().e();
        if (!Intrinsics.e(imageTooltipInfo.getAnchor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, imageTooltipInfo.getAnchor());
        }
        if (!Intrinsics.e(imageTooltipInfo.getImage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, imageTooltipInfo.getImage());
        }
        if (!Intrinsics.e(imageTooltipInfo.getColour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, imageTooltipInfo.getColour());
        }
        if (imageTooltipInfo.getWidth() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(imageTooltipInfo.getWidth()));
        }
        return imageTooltipInfo.getHeight() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(imageTooltipInfo.getHeight())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ImageTooltipInfo.a((ImageTooltipInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageTooltipInfo imageTooltipInfo = (ImageTooltipInfo) obj;
        reverseProtoWriter.writeBytes(imageTooltipInfo.unknownFields());
        if (imageTooltipInfo.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(imageTooltipInfo.getHeight()));
        }
        if (imageTooltipInfo.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(imageTooltipInfo.getWidth()));
        }
        if (!Intrinsics.e(imageTooltipInfo.getColour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, imageTooltipInfo.getColour());
        }
        if (!Intrinsics.e(imageTooltipInfo.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, imageTooltipInfo.getImage());
        }
        if (Intrinsics.e(imageTooltipInfo.getAnchor(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, imageTooltipInfo.getAnchor());
    }
}
