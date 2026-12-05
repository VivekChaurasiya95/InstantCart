package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LottieItem lottieItemDecode = null;
        ImageItem imageItemDecode = null;
        VideoItem videoItemDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MediaDetails(lottieItemDecode, imageItemDecode, videoItemDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                lottieItemDecode = LottieItem.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                imageItemDecode = ImageItem.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                videoItemDecode = VideoItem.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MediaDetails mediaDetails = (MediaDetails) obj;
        LottieItem.ADAPTER.encodeWithTag(protoWriter, 1, mediaDetails.getLottie());
        ImageItem.ADAPTER.encodeWithTag(protoWriter, 2, mediaDetails.getImage());
        VideoItem.ADAPTER.encodeWithTag(protoWriter, 3, mediaDetails.getVideo());
        protoWriter.writeBytes(mediaDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MediaDetails mediaDetails = (MediaDetails) obj;
        return VideoItem.ADAPTER.encodedSizeWithTag(3, mediaDetails.getVideo()) + ImageItem.ADAPTER.encodedSizeWithTag(2, mediaDetails.getImage()) + LottieItem.ADAPTER.encodedSizeWithTag(1, mediaDetails.getLottie()) + mediaDetails.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MediaDetails mediaDetails = (MediaDetails) obj;
        LottieItem lottie = mediaDetails.getLottie();
        LottieItem lottieItemRedact = lottie != null ? LottieItem.ADAPTER.redact(lottie) : null;
        ImageItem image = mediaDetails.getImage();
        ImageItem imageItemRedact = image != null ? ImageItem.ADAPTER.redact(image) : null;
        VideoItem video = mediaDetails.getVideo();
        return new MediaDetails(lottieItemRedact, imageItemRedact, video != null ? VideoItem.ADAPTER.redact(video) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MediaDetails mediaDetails = (MediaDetails) obj;
        reverseProtoWriter.writeBytes(mediaDetails.unknownFields());
        VideoItem.ADAPTER.encodeWithTag(reverseProtoWriter, 3, mediaDetails.getVideo());
        ImageItem.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mediaDetails.getImage());
        LottieItem.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mediaDetails.getLottie());
    }
}
