package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        long jBeginMessage = protoReader.beginMessage();
        Image imageDecode = null;
        Callout calloutDecode = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ScratchCard(imageDecode, calloutDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                imageDecode = Image.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                calloutDecode = Callout.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ScratchCard scratchCard = (ScratchCard) obj;
        protoWriter.getClass();
        scratchCard.getClass();
        if (scratchCard.getOverlay_image() != null) {
            Image.ADAPTER.encodeWithTag(protoWriter, 1, scratchCard.getOverlay_image());
        }
        if (scratchCard.getCallout() != null) {
            Callout.ADAPTER.encodeWithTag(protoWriter, 2, scratchCard.getCallout());
        }
        if (scratchCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, scratchCard.getCta());
        }
        protoWriter.writeBytes(scratchCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ScratchCard scratchCard = (ScratchCard) obj;
        scratchCard.getClass();
        int iE = scratchCard.unknownFields().e();
        if (scratchCard.getOverlay_image() != null) {
            iE += Image.ADAPTER.encodedSizeWithTag(1, scratchCard.getOverlay_image());
        }
        if (scratchCard.getCallout() != null) {
            iE += Callout.ADAPTER.encodedSizeWithTag(2, scratchCard.getCallout());
        }
        return scratchCard.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(3, scratchCard.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ScratchCard scratchCard = (ScratchCard) obj;
        scratchCard.getClass();
        Image overlay_image = scratchCard.getOverlay_image();
        Image imageRedact = overlay_image != null ? Image.ADAPTER.redact(overlay_image) : null;
        Callout callout = scratchCard.getCallout();
        Callout calloutRedact = callout != null ? Callout.ADAPTER.redact(callout) : null;
        Cta cta = scratchCard.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        ByteString byteString = ByteString.f88811d;
        byteString.getClass();
        return new ScratchCard(imageRedact, calloutRedact, ctaRedact, byteString);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ScratchCard scratchCard = (ScratchCard) obj;
        reverseProtoWriter.getClass();
        scratchCard.getClass();
        reverseProtoWriter.writeBytes(scratchCard.unknownFields());
        if (scratchCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, scratchCard.getCta());
        }
        if (scratchCard.getCallout() != null) {
            Callout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, scratchCard.getCallout());
        }
        if (scratchCard.getOverlay_image() != null) {
            Image.ADAPTER.encodeWithTag(reverseProtoWriter, 1, scratchCard.getOverlay_image());
        }
    }
}
