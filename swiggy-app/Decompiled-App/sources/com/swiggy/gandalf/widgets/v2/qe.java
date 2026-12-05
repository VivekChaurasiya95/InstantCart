package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class qe extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        Media mediaDecode = null;
        Cta ctaDecode = null;
        ImageInfoLayoutCard.OverlayIcon overlayIconDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MediaCardDetails(textInfoDecode, textInfoDecode2, mediaDecode, ctaDecode, overlayIconDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    mediaDecode = Media.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    overlayIconDecode = ImageInfoLayoutCard.OverlayIcon.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MediaCardDetails mediaCardDetails = (MediaCardDetails) obj;
        if (mediaCardDetails.getPrimary_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, mediaCardDetails.getPrimary_info());
        }
        if (mediaCardDetails.getSecondary_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, mediaCardDetails.getSecondary_info());
        }
        if (mediaCardDetails.getMedia() != null) {
            Media.ADAPTER.encodeWithTag(protoWriter, 3, mediaCardDetails.getMedia());
        }
        if (mediaCardDetails.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, mediaCardDetails.getCta());
        }
        if (mediaCardDetails.getIcon() != null) {
            ImageInfoLayoutCard.OverlayIcon.ADAPTER.encodeWithTag(protoWriter, 5, mediaCardDetails.getIcon());
        }
        if (mediaCardDetails.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, mediaCardDetails.getAnalytics());
        }
        protoWriter.writeBytes(mediaCardDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MediaCardDetails mediaCardDetails = (MediaCardDetails) obj;
        int iE = mediaCardDetails.unknownFields().e();
        if (mediaCardDetails.getPrimary_info() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, mediaCardDetails.getPrimary_info());
        }
        if (mediaCardDetails.getSecondary_info() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, mediaCardDetails.getSecondary_info());
        }
        if (mediaCardDetails.getMedia() != null) {
            iE += Media.ADAPTER.encodedSizeWithTag(3, mediaCardDetails.getMedia());
        }
        if (mediaCardDetails.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, mediaCardDetails.getCta());
        }
        if (mediaCardDetails.getIcon() != null) {
            iE += ImageInfoLayoutCard.OverlayIcon.ADAPTER.encodedSizeWithTag(5, mediaCardDetails.getIcon());
        }
        return mediaCardDetails.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, mediaCardDetails.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MediaCardDetails mediaCardDetails = (MediaCardDetails) obj;
        TextInfo primary_info = mediaCardDetails.getPrimary_info();
        TextInfo textInfoRedact = primary_info != null ? TextInfo.ADAPTER.redact(primary_info) : null;
        TextInfo secondary_info = mediaCardDetails.getSecondary_info();
        TextInfo textInfoRedact2 = secondary_info != null ? TextInfo.ADAPTER.redact(secondary_info) : null;
        Media media = mediaCardDetails.getMedia();
        Media mediaRedact = media != null ? Media.ADAPTER.redact(media) : null;
        Cta cta = mediaCardDetails.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        ImageInfoLayoutCard.OverlayIcon icon = mediaCardDetails.getIcon();
        ImageInfoLayoutCard.OverlayIcon overlayIconRedact = icon != null ? ImageInfoLayoutCard.OverlayIcon.ADAPTER.redact(icon) : null;
        Analytics analytics = mediaCardDetails.getAnalytics();
        return new MediaCardDetails(textInfoRedact, textInfoRedact2, mediaRedact, ctaRedact, overlayIconRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MediaCardDetails mediaCardDetails = (MediaCardDetails) obj;
        reverseProtoWriter.writeBytes(mediaCardDetails.unknownFields());
        if (mediaCardDetails.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, mediaCardDetails.getAnalytics());
        }
        if (mediaCardDetails.getIcon() != null) {
            ImageInfoLayoutCard.OverlayIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 5, mediaCardDetails.getIcon());
        }
        if (mediaCardDetails.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, mediaCardDetails.getCta());
        }
        if (mediaCardDetails.getMedia() != null) {
            Media.ADAPTER.encodeWithTag(reverseProtoWriter, 3, mediaCardDetails.getMedia());
        }
        if (mediaCardDetails.getSecondary_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, mediaCardDetails.getSecondary_info());
        }
        if (mediaCardDetails.getPrimary_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mediaCardDetails.getPrimary_info());
        }
    }
}
