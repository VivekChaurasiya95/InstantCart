package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class va extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ImageInfo(strDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ImageInfo imageInfo = (ImageInfo) obj;
        if (!Intrinsics.e(imageInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, imageInfo.getImage_id());
        }
        if (imageInfo.getCorner_radius() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(imageInfo.getCorner_radius()));
        }
        protoWriter.writeBytes(imageInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageInfo imageInfo = (ImageInfo) obj;
        int iE = imageInfo.unknownFields().e();
        if (!Intrinsics.e(imageInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, imageInfo.getImage_id());
        }
        return imageInfo.getCorner_radius() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(imageInfo.getCorner_radius())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ImageInfo.a((ImageInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageInfo imageInfo = (ImageInfo) obj;
        reverseProtoWriter.writeBytes(imageInfo.unknownFields());
        if (imageInfo.getCorner_radius() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(imageInfo.getCorner_radius()));
        }
        if (Intrinsics.e(imageInfo.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, imageInfo.getImage_id());
    }
}
