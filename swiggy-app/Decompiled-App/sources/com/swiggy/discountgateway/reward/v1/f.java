package com.swiggy.discountgateway.reward.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.discountgateway.discountshared.v1.Callout;
import com.swiggy.discountgateway.discountshared.v1.Cta;
import com.swiggy.discountgateway.discountshared.v1.Faq;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Callout calloutDecode = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RewardOfferComm(calloutDecode, arrayList, arrayList2, arrayList3, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                calloutDecode = Callout.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 3) {
                arrayList2.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 4) {
                arrayList3.add(Faq.ADAPTER.decode(protoReader));
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RewardOfferComm rewardOfferComm = (RewardOfferComm) obj;
        protoWriter.getClass();
        rewardOfferComm.getClass();
        if (rewardOfferComm.getCallout() != null) {
            Callout.ADAPTER.encodeWithTag(protoWriter, 1, rewardOfferComm.getCallout());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, rewardOfferComm.getTnc());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, rewardOfferComm.getClaim_details());
        Faq.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, rewardOfferComm.getFaqs());
        if (rewardOfferComm.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, rewardOfferComm.getCta());
        }
        protoWriter.writeBytes(rewardOfferComm.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RewardOfferComm rewardOfferComm = (RewardOfferComm) obj;
        rewardOfferComm.getClass();
        int iE = rewardOfferComm.unknownFields().e();
        if (rewardOfferComm.getCallout() != null) {
            iE += Callout.ADAPTER.encodedSizeWithTag(1, rewardOfferComm.getCallout());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = Faq.ADAPTER.asRepeated().encodedSizeWithTag(4, rewardOfferComm.getFaqs()) + protoAdapter.asRepeated().encodedSizeWithTag(3, rewardOfferComm.getClaim_details()) + protoAdapter.asRepeated().encodedSizeWithTag(2, rewardOfferComm.getTnc()) + iE;
        return rewardOfferComm.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(5, rewardOfferComm.getCta()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RewardOfferComm rewardOfferComm = (RewardOfferComm) obj;
        rewardOfferComm.getClass();
        Callout callout = rewardOfferComm.getCallout();
        Callout calloutRedact = callout != null ? Callout.ADAPTER.redact(callout) : null;
        List listM256redactElements = Internal.m256redactElements(rewardOfferComm.getFaqs(), Faq.ADAPTER);
        Cta cta = rewardOfferComm.getCta();
        return RewardOfferComm.a(rewardOfferComm, calloutRedact, listM256redactElements, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RewardOfferComm rewardOfferComm = (RewardOfferComm) obj;
        reverseProtoWriter.getClass();
        rewardOfferComm.getClass();
        reverseProtoWriter.writeBytes(rewardOfferComm.unknownFields());
        if (rewardOfferComm.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, rewardOfferComm.getCta());
        }
        Faq.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, rewardOfferComm.getFaqs());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, rewardOfferComm.getClaim_details());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, rewardOfferComm.getTnc());
        if (rewardOfferComm.getCallout() != null) {
            Callout.ADAPTER.encodeWithTag(reverseProtoWriter, 1, rewardOfferComm.getCallout());
        }
    }
}
