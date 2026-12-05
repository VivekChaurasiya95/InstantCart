package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class qn extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        CtaBehaviour ctaBehaviourDecode = CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE;
        ArrayList arrayList3 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        Cta ctaDecode = null;
        Plan planDecode = null;
        CtaBehaviourMeta ctaBehaviourMetaDecode = null;
        RichText richTextDecode = null;
        Padding paddingDecode = null;
        boolean zBooleanValue = false;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        while (true) {
            CtaBehaviour ctaBehaviour = ctaBehaviourDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SuperPlanWidget(strDecode9, strDecode10, strDecode, arrayList, ctaDecode, strDecode2, strDecode3, planDecode, strDecode4, strDecode5, arrayList2, strDecode6, strDecode7, ctaBehaviour, ctaBehaviourMetaDecode, zBooleanValue, strDecode8, richTextDecode, paddingDecode, arrayList3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 2:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 4:
                    arrayList.add(Plan.ADAPTER.decode(protoReader));
                    ctaBehaviourDecode = ctaBehaviour;
                    strDecode9 = strDecode9;
                    strDecode10 = strDecode10;
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 8:
                    planDecode = Plan.ADAPTER.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 10:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 11:
                    arrayList2.add(Plan.ADAPTER.decode(protoReader));
                    ctaBehaviourDecode = ctaBehaviour;
                    strDecode9 = strDecode9;
                    strDecode10 = strDecode10;
                    break;
                case 12:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 13:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 14:
                    try {
                        ctaBehaviourDecode = CtaBehaviour.ADAPTER.decode(protoReader);
                        arrayList3 = arrayList3;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        ctaBehaviourDecode = ctaBehaviour;
                        strDecode9 = strDecode9;
                        strDecode10 = strDecode10;
                    }
                    break;
                case 15:
                    ctaBehaviourMetaDecode = CtaBehaviourMeta.ADAPTER.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 16:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 17:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 18:
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    ctaBehaviourDecode = ctaBehaviour;
                    break;
                case 20:
                    arrayList3.add(Cta.ADAPTER.decode(protoReader));
                    ctaBehaviourDecode = ctaBehaviour;
                    strDecode9 = strDecode9;
                    strDecode10 = strDecode10;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    ctaBehaviourDecode = ctaBehaviour;
                    strDecode9 = strDecode9;
                    strDecode10 = strDecode10;
                    break;
            }
            arrayList3 = arrayList3;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SuperPlanWidget superPlanWidget = (SuperPlanWidget) obj;
        if (!Intrinsics.e(superPlanWidget.getCta_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, superPlanWidget.getCta_title());
        }
        if (!Intrinsics.e(superPlanWidget.getCta_subtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, superPlanWidget.getCta_subtitle());
        }
        if (!Intrinsics.e(superPlanWidget.getOffer_callout(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, superPlanWidget.getOffer_callout());
        }
        ProtoAdapter<Plan> protoAdapter = Plan.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, superPlanWidget.getPlans());
        if (superPlanWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, superPlanWidget.getCta());
        }
        if (!Intrinsics.e(superPlanWidget.getCity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, superPlanWidget.getCity_id());
        }
        if (!Intrinsics.e(superPlanWidget.getCta_title_half_card(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, superPlanWidget.getCta_title_half_card());
        }
        if (superPlanWidget.getTrial_plan() != null) {
            protoAdapter.encodeWithTag(protoWriter, 8, superPlanWidget.getTrial_plan());
        }
        if (!Intrinsics.e(superPlanWidget.getSecondary_offer_callout(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, superPlanWidget.getSecondary_offer_callout());
        }
        if (!Intrinsics.e(superPlanWidget.getPlans_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, superPlanWidget.getPlans_title());
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 11, superPlanWidget.getPlans_v2());
        if (!Intrinsics.e(superPlanWidget.getOffer_callout_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, superPlanWidget.getOffer_callout_text_color());
        }
        if (!Intrinsics.e(superPlanWidget.getSecondary_offer_callout_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, superPlanWidget.getSecondary_offer_callout_text_color());
        }
        if (!Intrinsics.e(superPlanWidget.getBehaviour(), CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE)) {
            CtaBehaviour.ADAPTER.encodeWithTag(protoWriter, 14, superPlanWidget.getBehaviour());
        }
        if (superPlanWidget.getCta_behaviour_meta() != null) {
            CtaBehaviourMeta.ADAPTER.encodeWithTag(protoWriter, 15, superPlanWidget.getCta_behaviour_meta());
        }
        if (superPlanWidget.getDisable_offer_callout_icon()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 16, Boolean.valueOf(superPlanWidget.getDisable_offer_callout_icon()));
        }
        if (!Intrinsics.e(superPlanWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, superPlanWidget.getBackground_color());
        }
        if (superPlanWidget.getFooter_offer_callout() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 18, superPlanWidget.getFooter_offer_callout());
        }
        if (superPlanWidget.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 19, superPlanWidget.getPadding());
        }
        Cta.ADAPTER.asRepeated().encodeWithTag(protoWriter, 20, superPlanWidget.getSecondary_plan_callouts());
        protoWriter.writeBytes(superPlanWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SuperPlanWidget superPlanWidget = (SuperPlanWidget) obj;
        int iE = superPlanWidget.unknownFields().e();
        if (!Intrinsics.e(superPlanWidget.getCta_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, superPlanWidget.getCta_title());
        }
        if (!Intrinsics.e(superPlanWidget.getCta_subtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, superPlanWidget.getCta_subtitle());
        }
        if (!Intrinsics.e(superPlanWidget.getOffer_callout(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, superPlanWidget.getOffer_callout());
        }
        ProtoAdapter<Plan> protoAdapter = Plan.ADAPTER;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(4, superPlanWidget.getPlans()) + iE;
        if (superPlanWidget.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(5, superPlanWidget.getCta());
        }
        if (!Intrinsics.e(superPlanWidget.getCity_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, superPlanWidget.getCity_id());
        }
        if (!Intrinsics.e(superPlanWidget.getCta_title_half_card(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, superPlanWidget.getCta_title_half_card());
        }
        if (superPlanWidget.getTrial_plan() != null) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(8, superPlanWidget.getTrial_plan());
        }
        if (!Intrinsics.e(superPlanWidget.getSecondary_offer_callout(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, superPlanWidget.getSecondary_offer_callout());
        }
        if (!Intrinsics.e(superPlanWidget.getPlans_title(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(10, superPlanWidget.getPlans_title());
        }
        int iEncodedSizeWithTag2 = protoAdapter.asRepeated().encodedSizeWithTag(11, superPlanWidget.getPlans_v2()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(superPlanWidget.getOffer_callout_text_color(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(12, superPlanWidget.getOffer_callout_text_color());
        }
        if (!Intrinsics.e(superPlanWidget.getSecondary_offer_callout_text_color(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(13, superPlanWidget.getSecondary_offer_callout_text_color());
        }
        if (!Intrinsics.e(superPlanWidget.getBehaviour(), CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += CtaBehaviour.ADAPTER.encodedSizeWithTag(14, superPlanWidget.getBehaviour());
        }
        if (superPlanWidget.getCta_behaviour_meta() != null) {
            iEncodedSizeWithTag2 += CtaBehaviourMeta.ADAPTER.encodedSizeWithTag(15, superPlanWidget.getCta_behaviour_meta());
        }
        if (superPlanWidget.getDisable_offer_callout_icon()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(16, Boolean.valueOf(superPlanWidget.getDisable_offer_callout_icon()));
        }
        if (!Intrinsics.e(superPlanWidget.getBackground_color(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(17, superPlanWidget.getBackground_color());
        }
        if (superPlanWidget.getFooter_offer_callout() != null) {
            iEncodedSizeWithTag2 += RichText.ADAPTER.encodedSizeWithTag(18, superPlanWidget.getFooter_offer_callout());
        }
        if (superPlanWidget.getPadding() != null) {
            iEncodedSizeWithTag2 += Padding.ADAPTER.encodedSizeWithTag(19, superPlanWidget.getPadding());
        }
        return Cta.ADAPTER.asRepeated().encodedSizeWithTag(20, superPlanWidget.getSecondary_plan_callouts()) + iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SuperPlanWidget superPlanWidget = (SuperPlanWidget) obj;
        List<Plan> plans = superPlanWidget.getPlans();
        ProtoAdapter<Plan> protoAdapter = Plan.ADAPTER;
        List listM256redactElements = Internal.m256redactElements(plans, protoAdapter);
        Cta cta = superPlanWidget.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Plan trial_plan = superPlanWidget.getTrial_plan();
        Plan planRedact = trial_plan != null ? protoAdapter.redact(trial_plan) : null;
        List listM256redactElements2 = Internal.m256redactElements(superPlanWidget.getPlans_v2(), protoAdapter);
        CtaBehaviourMeta cta_behaviour_meta = superPlanWidget.getCta_behaviour_meta();
        CtaBehaviourMeta ctaBehaviourMetaRedact = cta_behaviour_meta != null ? CtaBehaviourMeta.ADAPTER.redact(cta_behaviour_meta) : null;
        RichText footer_offer_callout = superPlanWidget.getFooter_offer_callout();
        RichText richTextRedact = footer_offer_callout != null ? RichText.ADAPTER.redact(footer_offer_callout) : null;
        Padding padding = superPlanWidget.getPadding();
        return SuperPlanWidget.a(superPlanWidget, listM256redactElements, ctaRedact, planRedact, listM256redactElements2, ctaBehaviourMetaRedact, richTextRedact, padding != null ? Padding.ADAPTER.redact(padding) : null, Internal.m256redactElements(superPlanWidget.getSecondary_plan_callouts(), Cta.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SuperPlanWidget superPlanWidget = (SuperPlanWidget) obj;
        reverseProtoWriter.writeBytes(superPlanWidget.unknownFields());
        ProtoAdapter<Cta> protoAdapter = Cta.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 20, superPlanWidget.getSecondary_plan_callouts());
        if (superPlanWidget.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 19, superPlanWidget.getPadding());
        }
        if (superPlanWidget.getFooter_offer_callout() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 18, superPlanWidget.getFooter_offer_callout());
        }
        if (!Intrinsics.e(superPlanWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, superPlanWidget.getBackground_color());
        }
        if (superPlanWidget.getDisable_offer_callout_icon()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 16, Boolean.valueOf(superPlanWidget.getDisable_offer_callout_icon()));
        }
        if (superPlanWidget.getCta_behaviour_meta() != null) {
            CtaBehaviourMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 15, superPlanWidget.getCta_behaviour_meta());
        }
        if (!Intrinsics.e(superPlanWidget.getBehaviour(), CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE)) {
            CtaBehaviour.ADAPTER.encodeWithTag(reverseProtoWriter, 14, superPlanWidget.getBehaviour());
        }
        if (!Intrinsics.e(superPlanWidget.getSecondary_offer_callout_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, superPlanWidget.getSecondary_offer_callout_text_color());
        }
        if (!Intrinsics.e(superPlanWidget.getOffer_callout_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, superPlanWidget.getOffer_callout_text_color());
        }
        ProtoAdapter<Plan> protoAdapter2 = Plan.ADAPTER;
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 11, superPlanWidget.getPlans_v2());
        if (!Intrinsics.e(superPlanWidget.getPlans_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, superPlanWidget.getPlans_title());
        }
        if (!Intrinsics.e(superPlanWidget.getSecondary_offer_callout(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, superPlanWidget.getSecondary_offer_callout());
        }
        if (superPlanWidget.getTrial_plan() != null) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 8, superPlanWidget.getTrial_plan());
        }
        if (!Intrinsics.e(superPlanWidget.getCta_title_half_card(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, superPlanWidget.getCta_title_half_card());
        }
        if (!Intrinsics.e(superPlanWidget.getCity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, superPlanWidget.getCity_id());
        }
        if (superPlanWidget.getCta() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, superPlanWidget.getCta());
        }
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 4, superPlanWidget.getPlans());
        if (!Intrinsics.e(superPlanWidget.getOffer_callout(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, superPlanWidget.getOffer_callout());
        }
        if (!Intrinsics.e(superPlanWidget.getCta_subtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, superPlanWidget.getCta_subtitle());
        }
        if (Intrinsics.e(superPlanWidget.getCta_title(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, superPlanWidget.getCta_title());
    }
}
