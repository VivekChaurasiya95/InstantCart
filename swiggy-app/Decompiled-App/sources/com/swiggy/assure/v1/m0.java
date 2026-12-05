package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class m0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Variation.Media.MediaType mediaTypeDecode = Variation.Media.MediaType.MEDIA_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Variation.Media.AspectRatio aspectRatioDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Media(strDecode2, strDecode, mediaTypeDecode, aspectRatioDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    mediaTypeDecode = Variation.Media.MediaType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                aspectRatioDecode = Variation.Media.AspectRatio.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.Media media = (Variation.Media) obj;
        if (!Intrinsics.e(media.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, media.getId());
        }
        if (!Intrinsics.e(media.getThumbnail_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, media.getThumbnail_id());
        }
        if (!Intrinsics.e(media.getType(), Variation.Media.MediaType.MEDIA_TYPE_INVALID.INSTANCE)) {
            Variation.Media.MediaType.ADAPTER.encodeWithTag(protoWriter, 3, media.getType());
        }
        if (media.getAspect_ratio() != null) {
            Variation.Media.AspectRatio.ADAPTER.encodeWithTag(protoWriter, 4, media.getAspect_ratio());
        }
        protoWriter.writeBytes(media.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Media media = (Variation.Media) obj;
        int iE = media.unknownFields().e();
        if (!Intrinsics.e(media.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, media.getId());
        }
        if (!Intrinsics.e(media.getThumbnail_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, media.getThumbnail_id());
        }
        if (!Intrinsics.e(media.getType(), Variation.Media.MediaType.MEDIA_TYPE_INVALID.INSTANCE)) {
            iE += Variation.Media.MediaType.ADAPTER.encodedSizeWithTag(3, media.getType());
        }
        return media.getAspect_ratio() != null ? Variation.Media.AspectRatio.ADAPTER.encodedSizeWithTag(4, media.getAspect_ratio()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.Media media = (Variation.Media) obj;
        Variation.Media.AspectRatio aspect_ratio = media.getAspect_ratio();
        return Variation.Media.a(media, aspect_ratio != null ? Variation.Media.AspectRatio.ADAPTER.redact(aspect_ratio) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Media media = (Variation.Media) obj;
        reverseProtoWriter.writeBytes(media.unknownFields());
        if (media.getAspect_ratio() != null) {
            Variation.Media.AspectRatio.ADAPTER.encodeWithTag(reverseProtoWriter, 4, media.getAspect_ratio());
        }
        if (!Intrinsics.e(media.getType(), Variation.Media.MediaType.MEDIA_TYPE_INVALID.INSTANCE)) {
            Variation.Media.MediaType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, media.getType());
        }
        if (!Intrinsics.e(media.getThumbnail_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, media.getThumbnail_id());
        }
        if (Intrinsics.e(media.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, media.getId());
    }
}
