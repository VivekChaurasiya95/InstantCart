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
public final class re extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        MediaType mediaTypeDecode = MediaType.MEDIA_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MediaConfig(strDecode, strDecode2, mediaTypeDecode, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    mediaTypeDecode = MediaType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MediaConfig mediaConfig = (MediaConfig) obj;
        if (!Intrinsics.e(mediaConfig.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, mediaConfig.getCreative_id());
        }
        if (!Intrinsics.e(mediaConfig.getThumbnail_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, mediaConfig.getThumbnail_id());
        }
        if (!Intrinsics.e(mediaConfig.getMedia_type(), MediaType.MEDIA_TYPE_INVALID.INSTANCE)) {
            MediaType.ADAPTER.encodeWithTag(protoWriter, 3, mediaConfig.getMedia_type());
        }
        if (!Intrinsics.e(mediaConfig.getDeeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, mediaConfig.getDeeplink());
        }
        protoWriter.writeBytes(mediaConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MediaConfig mediaConfig = (MediaConfig) obj;
        int iE = mediaConfig.unknownFields().e();
        if (!Intrinsics.e(mediaConfig.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, mediaConfig.getCreative_id());
        }
        if (!Intrinsics.e(mediaConfig.getThumbnail_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, mediaConfig.getThumbnail_id());
        }
        if (!Intrinsics.e(mediaConfig.getMedia_type(), MediaType.MEDIA_TYPE_INVALID.INSTANCE)) {
            iE += MediaType.ADAPTER.encodedSizeWithTag(3, mediaConfig.getMedia_type());
        }
        return !Intrinsics.e(mediaConfig.getDeeplink(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, mediaConfig.getDeeplink()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MediaConfig.a((MediaConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MediaConfig mediaConfig = (MediaConfig) obj;
        reverseProtoWriter.writeBytes(mediaConfig.unknownFields());
        if (!Intrinsics.e(mediaConfig.getDeeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, mediaConfig.getDeeplink());
        }
        if (!Intrinsics.e(mediaConfig.getMedia_type(), MediaType.MEDIA_TYPE_INVALID.INSTANCE)) {
            MediaType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, mediaConfig.getMedia_type());
        }
        if (!Intrinsics.e(mediaConfig.getThumbnail_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, mediaConfig.getThumbnail_id());
        }
        if (Intrinsics.e(mediaConfig.getCreative_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, mediaConfig.getCreative_id());
    }
}
