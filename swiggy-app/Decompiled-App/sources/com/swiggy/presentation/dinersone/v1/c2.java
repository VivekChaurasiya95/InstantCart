package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.InfoStyle;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        InfoStyle infoStyleDecode = null;
        InfoStyle infoStyleDecode2 = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferPresentationV2(strDecode, strDecode3, strDecode2, infoStyleDecode, arrayList, infoStyleDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    infoStyleDecode = InfoStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    arrayList.add(LogoCtx.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    infoStyleDecode2 = InfoStyle.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferPresentationV2 offerPresentationV2 = (OfferPresentationV2) obj;
        if (!Intrinsics.e(offerPresentationV2.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerPresentationV2.getTitle());
        }
        if (!Intrinsics.e(offerPresentationV2.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerPresentationV2.getSubtitle());
        }
        if (!Intrinsics.e(offerPresentationV2.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerPresentationV2.getSubtext());
        }
        if (offerPresentationV2.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(protoWriter, 4, offerPresentationV2.getStyle());
        }
        LogoCtx.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, offerPresentationV2.getOffer_logos());
        if (offerPresentationV2.getSubtext_style() != null) {
            InfoStyle.ADAPTER.encodeWithTag(protoWriter, 6, offerPresentationV2.getSubtext_style());
        }
        protoWriter.writeBytes(offerPresentationV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferPresentationV2 offerPresentationV2 = (OfferPresentationV2) obj;
        int iE = offerPresentationV2.unknownFields().e();
        if (!Intrinsics.e(offerPresentationV2.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerPresentationV2.getTitle());
        }
        if (!Intrinsics.e(offerPresentationV2.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerPresentationV2.getSubtitle());
        }
        if (!Intrinsics.e(offerPresentationV2.getSubtext(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerPresentationV2.getSubtext());
        }
        if (offerPresentationV2.getStyle() != null) {
            iE += InfoStyle.ADAPTER.encodedSizeWithTag(4, offerPresentationV2.getStyle());
        }
        int iEncodedSizeWithTag = LogoCtx.ADAPTER.asRepeated().encodedSizeWithTag(5, offerPresentationV2.getOffer_logos()) + iE;
        return offerPresentationV2.getSubtext_style() != null ? InfoStyle.ADAPTER.encodedSizeWithTag(6, offerPresentationV2.getSubtext_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferPresentationV2 offerPresentationV2 = (OfferPresentationV2) obj;
        InfoStyle style = offerPresentationV2.getStyle();
        InfoStyle infoStyleRedact = style != null ? InfoStyle.ADAPTER.redact(style) : null;
        List listM256redactElements = Internal.m256redactElements(offerPresentationV2.getOffer_logos(), LogoCtx.ADAPTER);
        InfoStyle subtext_style = offerPresentationV2.getSubtext_style();
        return OfferPresentationV2.a(offerPresentationV2, infoStyleRedact, listM256redactElements, subtext_style != null ? InfoStyle.ADAPTER.redact(subtext_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferPresentationV2 offerPresentationV2 = (OfferPresentationV2) obj;
        reverseProtoWriter.writeBytes(offerPresentationV2.unknownFields());
        if (offerPresentationV2.getSubtext_style() != null) {
            InfoStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, offerPresentationV2.getSubtext_style());
        }
        LogoCtx.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, offerPresentationV2.getOffer_logos());
        if (offerPresentationV2.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, offerPresentationV2.getStyle());
        }
        if (!Intrinsics.e(offerPresentationV2.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerPresentationV2.getSubtext());
        }
        if (!Intrinsics.e(offerPresentationV2.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerPresentationV2.getSubtitle());
        }
        if (Intrinsics.e(offerPresentationV2.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerPresentationV2.getTitle());
    }
}
