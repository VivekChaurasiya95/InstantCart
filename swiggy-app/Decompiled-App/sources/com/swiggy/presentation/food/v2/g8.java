package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        NudgeOfferDetails nudgeOfferDetailsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OffersMenuProgressBarNudgeResponse(nudgeOfferDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                nudgeOfferDetailsDecode = NudgeOfferDetails.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OffersMenuProgressBarNudgeResponse offersMenuProgressBarNudgeResponse = (OffersMenuProgressBarNudgeResponse) obj;
        if (offersMenuProgressBarNudgeResponse.getOffers_nudge() != null) {
            NudgeOfferDetails.ADAPTER.encodeWithTag(protoWriter, 1, offersMenuProgressBarNudgeResponse.getOffers_nudge());
        }
        protoWriter.writeBytes(offersMenuProgressBarNudgeResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OffersMenuProgressBarNudgeResponse offersMenuProgressBarNudgeResponse = (OffersMenuProgressBarNudgeResponse) obj;
        int iE = offersMenuProgressBarNudgeResponse.unknownFields().e();
        return offersMenuProgressBarNudgeResponse.getOffers_nudge() != null ? NudgeOfferDetails.ADAPTER.encodedSizeWithTag(1, offersMenuProgressBarNudgeResponse.getOffers_nudge()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NudgeOfferDetails offers_nudge = ((OffersMenuProgressBarNudgeResponse) obj).getOffers_nudge();
        return new OffersMenuProgressBarNudgeResponse(offers_nudge != null ? NudgeOfferDetails.ADAPTER.redact(offers_nudge) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OffersMenuProgressBarNudgeResponse offersMenuProgressBarNudgeResponse = (OffersMenuProgressBarNudgeResponse) obj;
        reverseProtoWriter.writeBytes(offersMenuProgressBarNudgeResponse.unknownFields());
        if (offersMenuProgressBarNudgeResponse.getOffers_nudge() != null) {
            NudgeOfferDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offersMenuProgressBarNudgeResponse.getOffers_nudge());
        }
    }
}
