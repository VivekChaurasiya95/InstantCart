package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ri extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FacetBehaviour.FACET_BEHAVIOUR_INVALID facet_behaviour_invalid = FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        Tab.MediaDetails mediaDetailsDecode = null;
        PrimaryFacetWidget.SeeAllFacet.HalfCardDetails halfCardDetailsDecode = null;
        FacetBehaviour facetBehaviourDecode = facet_behaviour_invalid;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrimaryFacetWidget.SeeAllFacet(strDecode6, strDecode, mediaDetailsDecode, facetBehaviourDecode, strDecode2, strDecode3, halfCardDetailsDecode, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 3:
                    mediaDetailsDecode = Tab.MediaDetails.ADAPTER.decode(protoReader);
                    continue;
                case 4:
                    try {
                        facetBehaviourDecode = FacetBehaviour.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        strDecode6 = strDecode6;
                        facetBehaviourDecode = facetBehaviourDecode;
                    }
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 7:
                    halfCardDetailsDecode = PrimaryFacetWidget.SeeAllFacet.HalfCardDetails.ADAPTER.decode(protoReader);
                    continue;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 9:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode6 = strDecode6;
            facetBehaviourDecode = facetBehaviourDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.SeeAllFacet seeAllFacet = (PrimaryFacetWidget.SeeAllFacet) obj;
        if (!Intrinsics.e(seeAllFacet.getLabel(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, seeAllFacet.getLabel());
        }
        if (!Intrinsics.e(seeAllFacet.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, seeAllFacet.getId());
        }
        if (seeAllFacet.getMedia_details() != null) {
            Tab.MediaDetails.ADAPTER.encodeWithTag(protoWriter, 3, seeAllFacet.getMedia_details());
        }
        if (!Intrinsics.e(seeAllFacet.getBehaviour(), FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE)) {
            FacetBehaviour.ADAPTER.encodeWithTag(protoWriter, 4, seeAllFacet.getBehaviour());
        }
        if (!Intrinsics.e(seeAllFacet.getTab_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, seeAllFacet.getTab_text_colour());
        }
        if (!Intrinsics.e(seeAllFacet.getTab_background_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, seeAllFacet.getTab_background_colour());
        }
        if (seeAllFacet.getHalf_card_details() != null) {
            PrimaryFacetWidget.SeeAllFacet.HalfCardDetails.ADAPTER.encodeWithTag(protoWriter, 7, seeAllFacet.getHalf_card_details());
        }
        if (!Intrinsics.e(seeAllFacet.getUnselected_tab_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, seeAllFacet.getUnselected_tab_text_colour());
        }
        if (!Intrinsics.e(seeAllFacet.getTab_stroke_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, seeAllFacet.getTab_stroke_colour());
        }
        protoWriter.writeBytes(seeAllFacet.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrimaryFacetWidget.SeeAllFacet seeAllFacet = (PrimaryFacetWidget.SeeAllFacet) obj;
        int iE = seeAllFacet.unknownFields().e();
        if (!Intrinsics.e(seeAllFacet.getLabel(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, seeAllFacet.getLabel());
        }
        if (!Intrinsics.e(seeAllFacet.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, seeAllFacet.getId());
        }
        if (seeAllFacet.getMedia_details() != null) {
            iE += Tab.MediaDetails.ADAPTER.encodedSizeWithTag(3, seeAllFacet.getMedia_details());
        }
        if (!Intrinsics.e(seeAllFacet.getBehaviour(), FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE)) {
            iE += FacetBehaviour.ADAPTER.encodedSizeWithTag(4, seeAllFacet.getBehaviour());
        }
        if (!Intrinsics.e(seeAllFacet.getTab_text_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, seeAllFacet.getTab_text_colour());
        }
        if (!Intrinsics.e(seeAllFacet.getTab_background_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, seeAllFacet.getTab_background_colour());
        }
        if (seeAllFacet.getHalf_card_details() != null) {
            iE += PrimaryFacetWidget.SeeAllFacet.HalfCardDetails.ADAPTER.encodedSizeWithTag(7, seeAllFacet.getHalf_card_details());
        }
        if (!Intrinsics.e(seeAllFacet.getUnselected_tab_text_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, seeAllFacet.getUnselected_tab_text_colour());
        }
        return !Intrinsics.e(seeAllFacet.getTab_stroke_colour(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, seeAllFacet.getTab_stroke_colour()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PrimaryFacetWidget.SeeAllFacet seeAllFacet = (PrimaryFacetWidget.SeeAllFacet) obj;
        Tab.MediaDetails media_details = seeAllFacet.getMedia_details();
        Tab.MediaDetails mediaDetailsRedact = media_details != null ? Tab.MediaDetails.ADAPTER.redact(media_details) : null;
        PrimaryFacetWidget.SeeAllFacet.HalfCardDetails half_card_details = seeAllFacet.getHalf_card_details();
        return PrimaryFacetWidget.SeeAllFacet.a(seeAllFacet, mediaDetailsRedact, half_card_details != null ? PrimaryFacetWidget.SeeAllFacet.HalfCardDetails.ADAPTER.redact(half_card_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.SeeAllFacet seeAllFacet = (PrimaryFacetWidget.SeeAllFacet) obj;
        reverseProtoWriter.writeBytes(seeAllFacet.unknownFields());
        if (!Intrinsics.e(seeAllFacet.getTab_stroke_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, seeAllFacet.getTab_stroke_colour());
        }
        if (!Intrinsics.e(seeAllFacet.getUnselected_tab_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, seeAllFacet.getUnselected_tab_text_colour());
        }
        if (seeAllFacet.getHalf_card_details() != null) {
            PrimaryFacetWidget.SeeAllFacet.HalfCardDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 7, seeAllFacet.getHalf_card_details());
        }
        if (!Intrinsics.e(seeAllFacet.getTab_background_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, seeAllFacet.getTab_background_colour());
        }
        if (!Intrinsics.e(seeAllFacet.getTab_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, seeAllFacet.getTab_text_colour());
        }
        if (!Intrinsics.e(seeAllFacet.getBehaviour(), FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE)) {
            FacetBehaviour.ADAPTER.encodeWithTag(reverseProtoWriter, 4, seeAllFacet.getBehaviour());
        }
        if (seeAllFacet.getMedia_details() != null) {
            Tab.MediaDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 3, seeAllFacet.getMedia_details());
        }
        if (!Intrinsics.e(seeAllFacet.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, seeAllFacet.getId());
        }
        if (Intrinsics.e(seeAllFacet.getLabel(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, seeAllFacet.getLabel());
    }
}
