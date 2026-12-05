package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b*\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bõ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010&R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b,\u0010&R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b-\u0010&R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b1\u0010&R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b2\u0010&R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010$\u001a\u0004\b3\u0010&R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b4\u0010&R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00105\u001a\u0004\b6\u00107R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b>\u0010&R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010B\u001a\u0004\bC\u0010DR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010E\u001a\u0004\bF\u0010GR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010E\u001a\u0004\bH\u0010GR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010E\u001a\u0004\bI\u0010G¨\u0006J"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperPlanWidget;", "Lcom/squareup/wire/Message;", "", "", "cta_title", "cta_subtitle", "offer_callout", "", "Lcom/swiggy/gandalf/widgets/v2/Plan;", "plans", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "city_id", "cta_title_half_card", "trial_plan", "secondary_offer_callout", "plans_title", "plans_v2", "offer_callout_text_color", "secondary_offer_callout_text_color", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;", "behaviour", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviourMeta;", "cta_behaviour_meta", "", "disable_offer_callout_icon", "background_color", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "footer_offer_callout", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "secondary_plan_callouts", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Plan;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;Lcom/swiggy/gandalf/widgets/v2/CtaBehaviourMeta;ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/RichText;Lcom/swiggy/gandalf/widgets/v2/Padding;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getCta_title", "()Ljava/lang/String;", "getCta_subtitle", "getOffer_callout", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCity_id", "getCta_title_half_card", "Lcom/swiggy/gandalf/widgets/v2/Plan;", "getTrial_plan", "()Lcom/swiggy/gandalf/widgets/v2/Plan;", "getSecondary_offer_callout", "getPlans_title", "getOffer_callout_text_color", "getSecondary_offer_callout_text_color", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;", "getBehaviour", "()Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviourMeta;", "getCta_behaviour_meta", "()Lcom/swiggy/gandalf/widgets/v2/CtaBehaviourMeta;", "Z", "getDisable_offer_callout_icon", "()Z", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getFooter_offer_callout", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Ljava/util/List;", "getPlans", "()Ljava/util/List;", "getPlans_v2", "getSecondary_plan_callouts", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuperPlanWidget extends Message {

    @NotNull
    public static final ProtoAdapter<SuperPlanWidget> ADAPTER = new qn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SuperPlanWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SuperPlanWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CtaBehaviour#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final CtaBehaviour behaviour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "cityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String city_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CtaBehaviourMeta#ADAPTER", jsonName = "ctaBehaviourMeta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final CtaBehaviourMeta cta_behaviour_meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaSubtitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String cta_subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String cta_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaTitleHalfCard", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String cta_title_half_card;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "disableOfferCalloutIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final boolean disable_offer_callout_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "footerOfferCallout", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final RichText footer_offer_callout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerCallout", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String offer_callout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerCalloutTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String offer_callout_text_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final Padding padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Plan#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<Plan> plans;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "plansTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String plans_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Plan#ADAPTER", jsonName = "plansV2", label = WireField.Label.REPEATED, schemaIndex = 10, tag = 11)
    @NotNull
    private final List<Plan> plans_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryOfferCallout", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String secondary_offer_callout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryOfferCalloutTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String secondary_offer_callout_text_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "secondaryPlanCallouts", label = WireField.Label.REPEATED, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    @NotNull
    private final List<Cta> secondary_plan_callouts;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Plan#ADAPTER", jsonName = "trialPlan", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Plan trial_plan;

    public SuperPlanWidget(String str, String str2, String str3, List list, Cta cta, String str4, String str5, Plan plan, String str6, String str7, List list2, String str8, String str9, CtaBehaviour ctaBehaviour, CtaBehaviourMeta ctaBehaviourMeta, boolean z, String str10, RichText richText, Padding padding, List list3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? null : plan, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) != 0 ? EmptyList.f87280a : list2, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str8, (i2 & 4096) != 0 ? "" : str9, (i2 & 8192) != 0 ? CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE : ctaBehaviour, (i2 & 16384) != 0 ? null : ctaBehaviourMeta, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? false : z, (i2 & Streams.DEFAULT_BUFFER_SIZE) == 0 ? str10 : "", (i2 & 131072) != 0 ? null : richText, (i2 & 262144) != 0 ? null : padding, (i2 & 524288) != 0 ? EmptyList.f87280a : list3, (i2 & 1048576) != 0 ? ByteString.f88811d : byteString);
    }

    public static SuperPlanWidget a(SuperPlanWidget superPlanWidget, List list, Cta cta, Plan plan, List list2, CtaBehaviourMeta ctaBehaviourMeta, RichText richText, Padding padding, List list3, ByteString byteString) {
        String str = superPlanWidget.cta_title;
        String str2 = superPlanWidget.cta_subtitle;
        String str3 = superPlanWidget.offer_callout;
        String str4 = superPlanWidget.city_id;
        String str5 = superPlanWidget.cta_title_half_card;
        String str6 = superPlanWidget.secondary_offer_callout;
        String str7 = superPlanWidget.plans_title;
        String str8 = superPlanWidget.offer_callout_text_color;
        String str9 = superPlanWidget.secondary_offer_callout_text_color;
        CtaBehaviour ctaBehaviour = superPlanWidget.behaviour;
        boolean z = superPlanWidget.disable_offer_callout_icon;
        String str10 = superPlanWidget.background_color;
        superPlanWidget.getClass();
        return new SuperPlanWidget(str, str2, str3, list, cta, str4, str5, plan, str6, str7, list2, str8, str9, ctaBehaviour, ctaBehaviourMeta, z, str10, richText, padding, list3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuperPlanWidget)) {
            return false;
        }
        SuperPlanWidget superPlanWidget = (SuperPlanWidget) obj;
        return Intrinsics.e(unknownFields(), superPlanWidget.unknownFields()) && Intrinsics.e(this.cta_title, superPlanWidget.cta_title) && Intrinsics.e(this.cta_subtitle, superPlanWidget.cta_subtitle) && Intrinsics.e(this.offer_callout, superPlanWidget.offer_callout) && Intrinsics.e(this.plans, superPlanWidget.plans) && Intrinsics.e(this.cta, superPlanWidget.cta) && Intrinsics.e(this.city_id, superPlanWidget.city_id) && Intrinsics.e(this.cta_title_half_card, superPlanWidget.cta_title_half_card) && Intrinsics.e(this.trial_plan, superPlanWidget.trial_plan) && Intrinsics.e(this.secondary_offer_callout, superPlanWidget.secondary_offer_callout) && Intrinsics.e(this.plans_title, superPlanWidget.plans_title) && Intrinsics.e(this.plans_v2, superPlanWidget.plans_v2) && Intrinsics.e(this.offer_callout_text_color, superPlanWidget.offer_callout_text_color) && Intrinsics.e(this.secondary_offer_callout_text_color, superPlanWidget.secondary_offer_callout_text_color) && Intrinsics.e(this.behaviour, superPlanWidget.behaviour) && Intrinsics.e(this.cta_behaviour_meta, superPlanWidget.cta_behaviour_meta) && this.disable_offer_callout_icon == superPlanWidget.disable_offer_callout_icon && Intrinsics.e(this.background_color, superPlanWidget.background_color) && Intrinsics.e(this.footer_offer_callout, superPlanWidget.footer_offer_callout) && Intrinsics.e(this.padding, superPlanWidget.padding) && Intrinsics.e(this.secondary_plan_callouts, superPlanWidget.secondary_plan_callouts);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final CtaBehaviour getBehaviour() {
        return this.behaviour;
    }

    @NotNull
    public final String getCity_id() {
        return this.city_id;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final CtaBehaviourMeta getCta_behaviour_meta() {
        return this.cta_behaviour_meta;
    }

    @NotNull
    public final String getCta_subtitle() {
        return this.cta_subtitle;
    }

    @NotNull
    public final String getCta_title() {
        return this.cta_title;
    }

    @NotNull
    public final String getCta_title_half_card() {
        return this.cta_title_half_card;
    }

    public final boolean getDisable_offer_callout_icon() {
        return this.disable_offer_callout_icon;
    }

    public final RichText getFooter_offer_callout() {
        return this.footer_offer_callout;
    }

    @NotNull
    public final String getOffer_callout() {
        return this.offer_callout;
    }

    @NotNull
    public final String getOffer_callout_text_color() {
        return this.offer_callout_text_color;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    @NotNull
    public final List<Plan> getPlans() {
        return this.plans;
    }

    @NotNull
    public final String getPlans_title() {
        return this.plans_title;
    }

    @NotNull
    public final List<Plan> getPlans_v2() {
        return this.plans_v2;
    }

    @NotNull
    public final String getSecondary_offer_callout() {
        return this.secondary_offer_callout;
    }

    @NotNull
    public final String getSecondary_offer_callout_text_color() {
        return this.secondary_offer_callout_text_color;
    }

    @NotNull
    public final List<Cta> getSecondary_plan_callouts() {
        return this.secondary_plan_callouts;
    }

    public final Plan getTrial_plan() {
        return this.trial_plan;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.cta_title), 37, this.cta_subtitle), 37, this.offer_callout), 37, this.plans);
        Cta cta = this.cta;
        int iB = defpackage.w.b(defpackage.w.b((iD + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.city_id), 37, this.cta_title_half_card);
        Plan plan = this.trial_plan;
        int iHashCode = (this.behaviour.hashCode() + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b((iB + (plan != null ? plan.hashCode() : 0)) * 37, 37, this.secondary_offer_callout), 37, this.plans_title), 37, this.plans_v2), 37, this.offer_callout_text_color), 37, this.secondary_offer_callout_text_color)) * 37;
        CtaBehaviourMeta ctaBehaviourMeta = this.cta_behaviour_meta;
        int iB2 = defpackage.w.b(defpackage.w.c((iHashCode + (ctaBehaviourMeta != null ? ctaBehaviourMeta.hashCode() : 0)) * 37, 37, this.disable_offer_callout_icon), 37, this.background_color);
        RichText richText = this.footer_offer_callout;
        int iHashCode2 = (iB2 + (richText != null ? richText.hashCode() : 0)) * 37;
        Padding padding = this.padding;
        int iHashCode3 = this.secondary_plan_callouts.hashCode() + ((iHashCode2 + (padding != null ? padding.hashCode() : 0)) * 37);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("cta_title=", Internal.sanitize(this.cta_title), arrayList);
        com.google.android.gms.internal.ads.a.v("cta_subtitle=", Internal.sanitize(this.cta_subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_callout=", Internal.sanitize(this.offer_callout), arrayList);
        if (!this.plans.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("plans=", arrayList, this.plans);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("city_id=", Internal.sanitize(this.city_id), arrayList);
        com.google.android.gms.internal.ads.a.v("cta_title_half_card=", Internal.sanitize(this.cta_title_half_card), arrayList);
        Plan plan = this.trial_plan;
        if (plan != null) {
            arrayList.add("trial_plan=" + plan);
        }
        com.google.android.gms.internal.ads.a.v("secondary_offer_callout=", Internal.sanitize(this.secondary_offer_callout), arrayList);
        com.google.android.gms.internal.ads.a.v("plans_title=", Internal.sanitize(this.plans_title), arrayList);
        if (!this.plans_v2.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("plans_v2=", arrayList, this.plans_v2);
        }
        com.google.android.gms.internal.ads.a.v("offer_callout_text_color=", Internal.sanitize(this.offer_callout_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("secondary_offer_callout_text_color=", Internal.sanitize(this.secondary_offer_callout_text_color), arrayList);
        arrayList.add("behaviour=" + this.behaviour);
        CtaBehaviourMeta ctaBehaviourMeta = this.cta_behaviour_meta;
        if (ctaBehaviourMeta != null) {
            arrayList.add("cta_behaviour_meta=" + ctaBehaviourMeta);
        }
        com.appsflyer.internal.k.y("disable_offer_callout_icon=", arrayList, this.disable_offer_callout_icon);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        RichText richText = this.footer_offer_callout;
        if (richText != null) {
            arrayList.add("footer_offer_callout=" + richText);
        }
        Padding padding = this.padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
        }
        if (!this.secondary_plan_callouts.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("secondary_plan_callouts=", arrayList, this.secondary_plan_callouts);
        }
        return CollectionsKt.b0(arrayList, ", ", "SuperPlanWidget{", "}", null, 56);
    }

    public SuperPlanWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 2097151, null);
    }

    public SuperPlanWidget(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<Plan> list, Cta cta, @NotNull String str4, @NotNull String str5, Plan plan, @NotNull String str6, @NotNull String str7, @NotNull List<Plan> list2, @NotNull String str8, @NotNull String str9, @NotNull CtaBehaviour ctaBehaviour, CtaBehaviourMeta ctaBehaviourMeta, boolean z, @NotNull String str10, RichText richText, Padding padding, @NotNull List<Cta> list3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cta_title = str;
        this.cta_subtitle = str2;
        this.offer_callout = str3;
        this.cta = cta;
        this.city_id = str4;
        this.cta_title_half_card = str5;
        this.trial_plan = plan;
        this.secondary_offer_callout = str6;
        this.plans_title = str7;
        this.offer_callout_text_color = str8;
        this.secondary_offer_callout_text_color = str9;
        this.behaviour = ctaBehaviour;
        this.cta_behaviour_meta = ctaBehaviourMeta;
        this.disable_offer_callout_icon = z;
        this.background_color = str10;
        this.footer_offer_callout = richText;
        this.padding = padding;
        this.plans = Internal.immutableCopyOf("plans", list);
        this.plans_v2 = Internal.immutableCopyOf("plans_v2", list2);
        this.secondary_plan_callouts = Internal.immutableCopyOf("secondary_plan_callouts", list3);
    }
}
