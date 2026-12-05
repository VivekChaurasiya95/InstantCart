package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ho extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Tab.LottieItem lottieItemDecode = null;
        Tab.ImageItem imageItemDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Tab.MediaDetails(lottieItemDecode, imageItemDecode, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                lottieItemDecode = Tab.LottieItem.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                imageItemDecode = Tab.ImageItem.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Tab.MediaDetails mediaDetails = (Tab.MediaDetails) obj;
        if (mediaDetails.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 3, mediaDetails.getItem_style());
        }
        Tab.LottieItem.ADAPTER.encodeWithTag(protoWriter, 1, mediaDetails.getLottie());
        Tab.ImageItem.ADAPTER.encodeWithTag(protoWriter, 2, mediaDetails.getImage());
        protoWriter.writeBytes(mediaDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Tab.MediaDetails mediaDetails = (Tab.MediaDetails) obj;
        int iEncodedSizeWithTag = Tab.ImageItem.ADAPTER.encodedSizeWithTag(2, mediaDetails.getImage()) + Tab.LottieItem.ADAPTER.encodedSizeWithTag(1, mediaDetails.getLottie()) + mediaDetails.unknownFields().e();
        return mediaDetails.getItem_style() != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(3, mediaDetails.getItem_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Tab.MediaDetails mediaDetails = (Tab.MediaDetails) obj;
        Tab.LottieItem lottie = mediaDetails.getLottie();
        Tab.LottieItem lottieItemRedact = lottie != null ? Tab.LottieItem.ADAPTER.redact(lottie) : null;
        Tab.ImageItem image = mediaDetails.getImage();
        Tab.ImageItem imageItemRedact = image != null ? Tab.ImageItem.ADAPTER.redact(image) : null;
        ImageInfoLayoutCard.ItemStyle item_style = mediaDetails.getItem_style();
        return new Tab.MediaDetails(lottieItemRedact, imageItemRedact, item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Tab.MediaDetails mediaDetails = (Tab.MediaDetails) obj;
        reverseProtoWriter.writeBytes(mediaDetails.unknownFields());
        Tab.ImageItem.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mediaDetails.getImage());
        Tab.LottieItem.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mediaDetails.getLottie());
        if (mediaDetails.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, mediaDetails.getItem_style());
        }
    }
}
