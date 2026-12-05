package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        UploaderInfo uploaderInfoDecode = null;
        ImageMeta imageMetaDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Image(strDecode, strDecode2, uploaderInfoDecode, imageMetaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                uploaderInfoDecode = UploaderInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                imageMetaDecode = ImageMeta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Image image = (Image) obj;
        if (!Intrinsics.e(image.getUri(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, image.getUri());
        }
        if (!Intrinsics.e(image.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, image.getId());
        }
        if (image.getUploader_info() != null) {
            UploaderInfo.ADAPTER.encodeWithTag(protoWriter, 3, image.getUploader_info());
        }
        if (image.getMeta() != null) {
            ImageMeta.ADAPTER.encodeWithTag(protoWriter, 4, image.getMeta());
        }
        protoWriter.writeBytes(image.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Image image = (Image) obj;
        int iE = image.unknownFields().e();
        if (!Intrinsics.e(image.getUri(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, image.getUri());
        }
        if (!Intrinsics.e(image.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, image.getId());
        }
        if (image.getUploader_info() != null) {
            iE += UploaderInfo.ADAPTER.encodedSizeWithTag(3, image.getUploader_info());
        }
        return image.getMeta() != null ? ImageMeta.ADAPTER.encodedSizeWithTag(4, image.getMeta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Image image = (Image) obj;
        UploaderInfo uploader_info = image.getUploader_info();
        UploaderInfo uploaderInfoRedact = uploader_info != null ? UploaderInfo.ADAPTER.redact(uploader_info) : null;
        ImageMeta meta = image.getMeta();
        return Image.a(image, uploaderInfoRedact, meta != null ? ImageMeta.ADAPTER.redact(meta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Image image = (Image) obj;
        reverseProtoWriter.writeBytes(image.unknownFields());
        if (image.getMeta() != null) {
            ImageMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, image.getMeta());
        }
        if (image.getUploader_info() != null) {
            UploaderInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, image.getUploader_info());
        }
        if (!Intrinsics.e(image.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, image.getId());
        }
        if (Intrinsics.e(image.getUri(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, image.getUri());
    }
}
