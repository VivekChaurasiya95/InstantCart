package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Price.OfferApplied(strDecode, zBooleanValue, iIntValue, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(Variation.Price.OfferApplied.OfferHighlight.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.Price.OfferApplied offerApplied = (Variation.Price.OfferApplied) obj;
        if (!Intrinsics.e(offerApplied.getListing_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerApplied.getListing_description());
        }
        if (offerApplied.getSuper_offer()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(offerApplied.getSuper_offer()));
        }
        if (offerApplied.getMov_threshold() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(offerApplied.getMov_threshold()));
        }
        Variation.Price.OfferApplied.OfferHighlight.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, offerApplied.getOffer_highlights());
        protoWriter.writeBytes(offerApplied.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Price.OfferApplied offerApplied = (Variation.Price.OfferApplied) obj;
        int iE = offerApplied.unknownFields().e();
        if (!Intrinsics.e(offerApplied.getListing_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerApplied.getListing_description());
        }
        if (offerApplied.getSuper_offer()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(offerApplied.getSuper_offer()));
        }
        if (offerApplied.getMov_threshold() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(offerApplied.getMov_threshold()));
        }
        return Variation.Price.OfferApplied.OfferHighlight.ADAPTER.asRepeated().encodedSizeWithTag(4, offerApplied.getOffer_highlights()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.Price.OfferApplied offerApplied = (Variation.Price.OfferApplied) obj;
        return Variation.Price.OfferApplied.a(offerApplied, Internal.m256redactElements(offerApplied.getOffer_highlights(), Variation.Price.OfferApplied.OfferHighlight.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Price.OfferApplied offerApplied = (Variation.Price.OfferApplied) obj;
        reverseProtoWriter.writeBytes(offerApplied.unknownFields());
        Variation.Price.OfferApplied.OfferHighlight.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, offerApplied.getOffer_highlights());
        if (offerApplied.getMov_threshold() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(offerApplied.getMov_threshold()));
        }
        if (offerApplied.getSuper_offer()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(offerApplied.getSuper_offer()));
        }
        if (Intrinsics.e(offerApplied.getListing_description(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerApplied.getListing_description());
    }
}
