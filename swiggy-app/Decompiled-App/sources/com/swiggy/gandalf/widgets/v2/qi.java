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
public final class qi extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FacetBehaviour facetBehaviourDecode = FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        Tab.MediaDetails mediaDetailsDecode = null;
        Cta ctaDecode = null;
        LinearGradient linearGradientDecode = null;
        LinearGradient linearGradientDecode2 = null;
        TextInfoWithBackground textInfoWithBackgroundDecode = null;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        while (true) {
            FacetBehaviour facetBehaviour = facetBehaviourDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrimaryFacetWidget.PrimaryFacet(strDecode8, strDecode9, strDecode, zBooleanValue, mediaDetailsDecode, ctaDecode, facetBehaviour, zBooleanValue2, strDecode2, strDecode3, strDecode4, strDecode5, linearGradientDecode, linearGradientDecode2, textInfoWithBackgroundDecode, strDecode6, strDecode7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 2:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 5:
                    mediaDetailsDecode = Tab.MediaDetails.ADAPTER.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 6:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 7:
                    try {
                        facetBehaviourDecode = FacetBehaviour.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        facetBehaviourDecode = facetBehaviour;
                        strDecode8 = strDecode8;
                        strDecode9 = strDecode9;
                        strDecode = strDecode;
                    }
                    break;
                case 8:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 10:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 11:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 12:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 13:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 14:
                    linearGradientDecode2 = LinearGradient.ADAPTER.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 15:
                    textInfoWithBackgroundDecode = TextInfoWithBackground.ADAPTER.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 16:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                case 17:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    facetBehaviourDecode = facetBehaviour;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    facetBehaviourDecode = facetBehaviour;
                    strDecode8 = strDecode8;
                    strDecode9 = strDecode9;
                    strDecode = strDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.PrimaryFacet primaryFacet = (PrimaryFacetWidget.PrimaryFacet) obj;
        if (!Intrinsics.e(primaryFacet.getLabel(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, primaryFacet.getLabel());
        }
        if (!Intrinsics.e(primaryFacet.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, primaryFacet.getId());
        }
        if (!Intrinsics.e(primaryFacet.getQuery(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, primaryFacet.getQuery());
        }
        if (primaryFacet.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(primaryFacet.getIs_selected()));
        }
        if (primaryFacet.getMedia_details() != null) {
            Tab.MediaDetails.ADAPTER.encodeWithTag(protoWriter, 5, primaryFacet.getMedia_details());
        }
        if (primaryFacet.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, primaryFacet.getCta());
        }
        if (!Intrinsics.e(primaryFacet.getBehaviour(), FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE)) {
            FacetBehaviour.ADAPTER.encodeWithTag(protoWriter, 7, primaryFacet.getBehaviour());
        }
        if (primaryFacet.getDefault_facet()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(primaryFacet.getDefault_facet()));
        }
        if (!Intrinsics.e(primaryFacet.getTab_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, primaryFacet.getTab_text_colour());
        }
        if (!Intrinsics.e(primaryFacet.getTab_background_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, primaryFacet.getTab_background_colour());
        }
        if (!Intrinsics.e(primaryFacet.getUnselected_tab_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, primaryFacet.getUnselected_tab_text_colour());
        }
        if (!Intrinsics.e(primaryFacet.getTab_stroke_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, primaryFacet.getTab_stroke_colour());
        }
        if (primaryFacet.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 13, primaryFacet.getGradient());
        }
        if (primaryFacet.getStroke_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 14, primaryFacet.getStroke_gradient());
        }
        if (primaryFacet.getText_info_tag() != null) {
            TextInfoWithBackground.ADAPTER.encodeWithTag(protoWriter, 15, primaryFacet.getText_info_tag());
        }
        if (!Intrinsics.e(primaryFacet.getOperator_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, primaryFacet.getOperator_());
        }
        if (!Intrinsics.e(primaryFacet.getPlaceholder_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, primaryFacet.getPlaceholder_text());
        }
        protoWriter.writeBytes(primaryFacet.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrimaryFacetWidget.PrimaryFacet primaryFacet = (PrimaryFacetWidget.PrimaryFacet) obj;
        int iE = primaryFacet.unknownFields().e();
        if (!Intrinsics.e(primaryFacet.getLabel(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, primaryFacet.getLabel());
        }
        if (!Intrinsics.e(primaryFacet.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, primaryFacet.getId());
        }
        if (!Intrinsics.e(primaryFacet.getQuery(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, primaryFacet.getQuery());
        }
        if (primaryFacet.getIs_selected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(primaryFacet.getIs_selected()));
        }
        if (primaryFacet.getMedia_details() != null) {
            iE += Tab.MediaDetails.ADAPTER.encodedSizeWithTag(5, primaryFacet.getMedia_details());
        }
        if (primaryFacet.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, primaryFacet.getCta());
        }
        if (!Intrinsics.e(primaryFacet.getBehaviour(), FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE)) {
            iE += FacetBehaviour.ADAPTER.encodedSizeWithTag(7, primaryFacet.getBehaviour());
        }
        if (primaryFacet.getDefault_facet()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(primaryFacet.getDefault_facet()));
        }
        if (!Intrinsics.e(primaryFacet.getTab_text_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, primaryFacet.getTab_text_colour());
        }
        if (!Intrinsics.e(primaryFacet.getTab_background_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, primaryFacet.getTab_background_colour());
        }
        if (!Intrinsics.e(primaryFacet.getUnselected_tab_text_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, primaryFacet.getUnselected_tab_text_colour());
        }
        if (!Intrinsics.e(primaryFacet.getTab_stroke_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, primaryFacet.getTab_stroke_colour());
        }
        if (primaryFacet.getGradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(13, primaryFacet.getGradient());
        }
        if (primaryFacet.getStroke_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(14, primaryFacet.getStroke_gradient());
        }
        if (primaryFacet.getText_info_tag() != null) {
            iE += TextInfoWithBackground.ADAPTER.encodedSizeWithTag(15, primaryFacet.getText_info_tag());
        }
        if (!Intrinsics.e(primaryFacet.getOperator_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(16, primaryFacet.getOperator_());
        }
        return !Intrinsics.e(primaryFacet.getPlaceholder_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(17, primaryFacet.getPlaceholder_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PrimaryFacetWidget.PrimaryFacet primaryFacet = (PrimaryFacetWidget.PrimaryFacet) obj;
        Tab.MediaDetails media_details = primaryFacet.getMedia_details();
        Tab.MediaDetails mediaDetailsRedact = media_details != null ? Tab.MediaDetails.ADAPTER.redact(media_details) : null;
        Cta cta = primaryFacet.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        LinearGradient gradient = primaryFacet.getGradient();
        LinearGradient linearGradientRedact = gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null;
        LinearGradient stroke_gradient = primaryFacet.getStroke_gradient();
        LinearGradient linearGradientRedact2 = stroke_gradient != null ? LinearGradient.ADAPTER.redact(stroke_gradient) : null;
        TextInfoWithBackground text_info_tag = primaryFacet.getText_info_tag();
        return PrimaryFacetWidget.PrimaryFacet.a(primaryFacet, mediaDetailsRedact, ctaRedact, linearGradientRedact, linearGradientRedact2, text_info_tag != null ? TextInfoWithBackground.ADAPTER.redact(text_info_tag) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.PrimaryFacet primaryFacet = (PrimaryFacetWidget.PrimaryFacet) obj;
        reverseProtoWriter.writeBytes(primaryFacet.unknownFields());
        if (!Intrinsics.e(primaryFacet.getPlaceholder_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, primaryFacet.getPlaceholder_text());
        }
        if (!Intrinsics.e(primaryFacet.getOperator_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, primaryFacet.getOperator_());
        }
        if (primaryFacet.getText_info_tag() != null) {
            TextInfoWithBackground.ADAPTER.encodeWithTag(reverseProtoWriter, 15, primaryFacet.getText_info_tag());
        }
        if (primaryFacet.getStroke_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 14, primaryFacet.getStroke_gradient());
        }
        if (primaryFacet.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 13, primaryFacet.getGradient());
        }
        if (!Intrinsics.e(primaryFacet.getTab_stroke_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, primaryFacet.getTab_stroke_colour());
        }
        if (!Intrinsics.e(primaryFacet.getUnselected_tab_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, primaryFacet.getUnselected_tab_text_colour());
        }
        if (!Intrinsics.e(primaryFacet.getTab_background_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, primaryFacet.getTab_background_colour());
        }
        if (!Intrinsics.e(primaryFacet.getTab_text_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, primaryFacet.getTab_text_colour());
        }
        if (primaryFacet.getDefault_facet()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(primaryFacet.getDefault_facet()));
        }
        if (!Intrinsics.e(primaryFacet.getBehaviour(), FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE)) {
            FacetBehaviour.ADAPTER.encodeWithTag(reverseProtoWriter, 7, primaryFacet.getBehaviour());
        }
        if (primaryFacet.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, primaryFacet.getCta());
        }
        if (primaryFacet.getMedia_details() != null) {
            Tab.MediaDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 5, primaryFacet.getMedia_details());
        }
        if (primaryFacet.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(primaryFacet.getIs_selected()));
        }
        if (!Intrinsics.e(primaryFacet.getQuery(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, primaryFacet.getQuery());
        }
        if (!Intrinsics.e(primaryFacet.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, primaryFacet.getId());
        }
        if (Intrinsics.e(primaryFacet.getLabel(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, primaryFacet.getLabel());
    }
}
