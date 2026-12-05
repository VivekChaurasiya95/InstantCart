package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        OfferIcon offerIconDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferPresentationInfo(offerIconDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                offerIconDecode = OfferIcon.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) obj;
        if (offerPresentationInfo.getIcon() != null) {
            OfferIcon.ADAPTER.encodeWithTag(protoWriter, 1, offerPresentationInfo.getIcon());
        }
        if (!Intrinsics.e(offerPresentationInfo.getShort_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerPresentationInfo.getShort_description());
        }
        protoWriter.writeBytes(offerPresentationInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) obj;
        int iE = offerPresentationInfo.unknownFields().e();
        if (offerPresentationInfo.getIcon() != null) {
            iE += OfferIcon.ADAPTER.encodedSizeWithTag(1, offerPresentationInfo.getIcon());
        }
        return !Intrinsics.e(offerPresentationInfo.getShort_description(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, offerPresentationInfo.getShort_description()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) obj;
        OfferIcon icon = offerPresentationInfo.getIcon();
        return OfferPresentationInfo.a(offerPresentationInfo, icon != null ? OfferIcon.ADAPTER.redact(icon) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) obj;
        reverseProtoWriter.writeBytes(offerPresentationInfo.unknownFields());
        if (!Intrinsics.e(offerPresentationInfo.getShort_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerPresentationInfo.getShort_description());
        }
        if (offerPresentationInfo.getIcon() != null) {
            OfferIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offerPresentationInfo.getIcon());
        }
    }
}
