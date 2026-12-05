package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        String strDecode = "";
        ImageStyle imageStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferDetails(textInfoDecode, strDecode, imageStyleDecode, textInfoDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                imageStyleDecode = ImageStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferDetails offerDetails = (OfferDetails) obj;
        if (offerDetails.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, offerDetails.getTitle());
        }
        if (!Intrinsics.e(offerDetails.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerDetails.getImage_id());
        }
        if (offerDetails.getImage_style() != null) {
            ImageStyle.ADAPTER.encodeWithTag(protoWriter, 3, offerDetails.getImage_style());
        }
        if (offerDetails.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 4, offerDetails.getSubtitle());
        }
        protoWriter.writeBytes(offerDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferDetails offerDetails = (OfferDetails) obj;
        int iE = offerDetails.unknownFields().e();
        if (offerDetails.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, offerDetails.getTitle());
        }
        if (!Intrinsics.e(offerDetails.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerDetails.getImage_id());
        }
        if (offerDetails.getImage_style() != null) {
            iE += ImageStyle.ADAPTER.encodedSizeWithTag(3, offerDetails.getImage_style());
        }
        return offerDetails.getSubtitle() != null ? TextInfo.ADAPTER.encodedSizeWithTag(4, offerDetails.getSubtitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferDetails offerDetails = (OfferDetails) obj;
        TextInfo title = offerDetails.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        ImageStyle image_style = offerDetails.getImage_style();
        ImageStyle imageStyleRedact = image_style != null ? ImageStyle.ADAPTER.redact(image_style) : null;
        TextInfo subtitle = offerDetails.getSubtitle();
        return OfferDetails.a(offerDetails, textInfoRedact, imageStyleRedact, subtitle != null ? TextInfo.ADAPTER.redact(subtitle) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferDetails offerDetails = (OfferDetails) obj;
        reverseProtoWriter.writeBytes(offerDetails.unknownFields());
        if (offerDetails.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, offerDetails.getSubtitle());
        }
        if (offerDetails.getImage_style() != null) {
            ImageStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, offerDetails.getImage_style());
        }
        if (!Intrinsics.e(offerDetails.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerDetails.getImage_id());
        }
        if (offerDetails.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offerDetails.getTitle());
        }
    }
}
