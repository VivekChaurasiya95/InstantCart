package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class kj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StylizedText stylizedTextDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        int iIntValue = 0;
        StylizedText stylizedTextDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RatingHalfCardInfo(stylizedTextDecode, stylizedTextDecode2, iIntValue, ctaDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                stylizedTextDecode2 = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 4) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RatingHalfCardInfo ratingHalfCardInfo = (RatingHalfCardInfo) obj;
        if (ratingHalfCardInfo.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 1, ratingHalfCardInfo.getTitle());
        }
        if (ratingHalfCardInfo.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 2, ratingHalfCardInfo.getSubtitle());
        }
        if (ratingHalfCardInfo.getMax_rating() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(ratingHalfCardInfo.getMax_rating()));
        }
        if (ratingHalfCardInfo.getSubmit_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, ratingHalfCardInfo.getSubmit_cta());
        }
        if (ratingHalfCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, ratingHalfCardInfo.getAnalytics());
        }
        protoWriter.writeBytes(ratingHalfCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RatingHalfCardInfo ratingHalfCardInfo = (RatingHalfCardInfo) obj;
        int iE = ratingHalfCardInfo.unknownFields().e();
        if (ratingHalfCardInfo.getTitle() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(1, ratingHalfCardInfo.getTitle());
        }
        if (ratingHalfCardInfo.getSubtitle() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(2, ratingHalfCardInfo.getSubtitle());
        }
        if (ratingHalfCardInfo.getMax_rating() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(ratingHalfCardInfo.getMax_rating()));
        }
        if (ratingHalfCardInfo.getSubmit_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, ratingHalfCardInfo.getSubmit_cta());
        }
        return ratingHalfCardInfo.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, ratingHalfCardInfo.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RatingHalfCardInfo ratingHalfCardInfo = (RatingHalfCardInfo) obj;
        StylizedText title = ratingHalfCardInfo.getTitle();
        StylizedText stylizedTextRedact = title != null ? StylizedText.ADAPTER.redact(title) : null;
        StylizedText subtitle = ratingHalfCardInfo.getSubtitle();
        StylizedText stylizedTextRedact2 = subtitle != null ? StylizedText.ADAPTER.redact(subtitle) : null;
        Cta submit_cta = ratingHalfCardInfo.getSubmit_cta();
        Cta ctaRedact = submit_cta != null ? Cta.ADAPTER.redact(submit_cta) : null;
        Analytics analytics = ratingHalfCardInfo.getAnalytics();
        return RatingHalfCardInfo.a(ratingHalfCardInfo, stylizedTextRedact, stylizedTextRedact2, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RatingHalfCardInfo ratingHalfCardInfo = (RatingHalfCardInfo) obj;
        reverseProtoWriter.writeBytes(ratingHalfCardInfo.unknownFields());
        if (ratingHalfCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, ratingHalfCardInfo.getAnalytics());
        }
        if (ratingHalfCardInfo.getSubmit_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, ratingHalfCardInfo.getSubmit_cta());
        }
        if (ratingHalfCardInfo.getMax_rating() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(ratingHalfCardInfo.getMax_rating()));
        }
        if (ratingHalfCardInfo.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, ratingHalfCardInfo.getSubtitle());
        }
        if (ratingHalfCardInfo.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ratingHalfCardInfo.getTitle());
        }
    }
}
