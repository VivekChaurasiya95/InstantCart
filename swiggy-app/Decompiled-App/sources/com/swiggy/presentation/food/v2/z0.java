package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.Tab;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TokenText tokenTextDecode = null;
        Cta ctaDecode = null;
        Tab.MediaDetails mediaDetailsDecode = null;
        LinearGradient linearGradientDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ChinHeader(tokenTextDecode, ctaDecode, mediaDetailsDecode, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                tokenTextDecode = TokenText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                mediaDetailsDecode = Tab.MediaDetails.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ChinHeader chinHeader = (ChinHeader) obj;
        if (chinHeader.getToken() != null) {
            TokenText.ADAPTER.encodeWithTag(protoWriter, 1, chinHeader.getToken());
        }
        if (chinHeader.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, chinHeader.getCta());
        }
        if (chinHeader.getBadge_media() != null) {
            Tab.MediaDetails.ADAPTER.encodeWithTag(protoWriter, 3, chinHeader.getBadge_media());
        }
        if (chinHeader.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 4, chinHeader.getGradient());
        }
        protoWriter.writeBytes(chinHeader.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ChinHeader chinHeader = (ChinHeader) obj;
        int iE = chinHeader.unknownFields().e();
        if (chinHeader.getToken() != null) {
            iE += TokenText.ADAPTER.encodedSizeWithTag(1, chinHeader.getToken());
        }
        if (chinHeader.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(2, chinHeader.getCta());
        }
        if (chinHeader.getBadge_media() != null) {
            iE += Tab.MediaDetails.ADAPTER.encodedSizeWithTag(3, chinHeader.getBadge_media());
        }
        return chinHeader.getGradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(4, chinHeader.getGradient()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ChinHeader chinHeader = (ChinHeader) obj;
        TokenText token = chinHeader.getToken();
        TokenText tokenTextRedact = token != null ? TokenText.ADAPTER.redact(token) : null;
        Cta cta = chinHeader.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Tab.MediaDetails badge_media = chinHeader.getBadge_media();
        Tab.MediaDetails mediaDetailsRedact = badge_media != null ? Tab.MediaDetails.ADAPTER.redact(badge_media) : null;
        LinearGradient gradient = chinHeader.getGradient();
        return new ChinHeader(tokenTextRedact, ctaRedact, mediaDetailsRedact, gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ChinHeader chinHeader = (ChinHeader) obj;
        reverseProtoWriter.writeBytes(chinHeader.unknownFields());
        if (chinHeader.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 4, chinHeader.getGradient());
        }
        if (chinHeader.getBadge_media() != null) {
            Tab.MediaDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 3, chinHeader.getBadge_media());
        }
        if (chinHeader.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, chinHeader.getCta());
        }
        if (chinHeader.getToken() != null) {
            TokenText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, chinHeader.getToken());
        }
    }
}
