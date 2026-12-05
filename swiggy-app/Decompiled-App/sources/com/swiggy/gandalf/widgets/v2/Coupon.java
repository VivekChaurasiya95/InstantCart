package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b/\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0091\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0005\u0012\b\b\u0002\u0010#\u001a\u00020\u0005\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b/\u0010+R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b0\u0010+R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b1\u0010+R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b2\u0010+R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b3\u0010+R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b4\u0010+R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b6\u00107R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b;\u0010+R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b<\u0010+R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010=\u001a\u0004\b>\u0010?R \u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010,\u0012\u0004\b@\u0010A\u001a\u0004\b\u0015\u0010.R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010)\u001a\u0004\bE\u0010+R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010F\u001a\u0004\bG\u0010HR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010\u001f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010)\u001a\u0004\bL\u0010+R\u001a\u0010!\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010M\u001a\u0004\bN\u0010OR\u001a\u0010\"\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010,\u001a\u0004\b\"\u0010.R\u001a\u0010#\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010,\u001a\u0004\b#\u0010.R\u001a\u0010$\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010)\u001a\u0004\bP\u0010+R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010Q\u001a\u0004\bR\u0010S¨\u0006T"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Coupon;", "Lcom/squareup/wire/Message;", "", "", "id", "", "applicable", EntityTileTextContainer.TITLE, "subtitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "logo", "ribbon_text", "validity_text", "Lcom/swiggy/gandalf/widgets/v2/OfferTagInfo;", "offer_tag", "Lcom/swiggy/gandalf/widgets/v2/TermsAndConditions;", "tnc", "cta_text", "emphasised_subtitle", "Lcom/swiggy/gandalf/widgets/v2/BenefitsInfo;", "benefits_info", "is_double_offer", "Lcom/swiggy/gandalf/widgets/v2/CouponType;", "coupon_type", "cta_type", "", "tag_identifiers", "Lcom/swiggy/gandalf/widgets/v2/CouponTimer;", "title_timer", "Lcom/swiggy/gandalf/widgets/v2/RibbonUiMeta;", "ribbon_ui_meta", "payment_method", "", "absolute_savings", "is_selected", "is_best_coupon", "business_line", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/OfferTagInfo;Lcom/swiggy/gandalf/widgets/v2/TermsAndConditions;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/BenefitsInfo;ZLcom/swiggy/gandalf/widgets/v2/CouponType;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/CouponTimer;Lcom/swiggy/gandalf/widgets/v2/RibbonUiMeta;Ljava/lang/String;FZZLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Z", "getApplicable", "()Z", "getTitle", "getSubtitle", "getDescription", "getLogo", "getRibbon_text", "getValidity_text", "Lcom/swiggy/gandalf/widgets/v2/OfferTagInfo;", "getOffer_tag", "()Lcom/swiggy/gandalf/widgets/v2/OfferTagInfo;", "Lcom/swiggy/gandalf/widgets/v2/TermsAndConditions;", "getTnc", "()Lcom/swiggy/gandalf/widgets/v2/TermsAndConditions;", "getCta_text", "getEmphasised_subtitle", "Lcom/swiggy/gandalf/widgets/v2/BenefitsInfo;", "getBenefits_info", "()Lcom/swiggy/gandalf/widgets/v2/BenefitsInfo;", "is_double_offer$annotations", "()V", "Lcom/swiggy/gandalf/widgets/v2/CouponType;", "getCoupon_type", "()Lcom/swiggy/gandalf/widgets/v2/CouponType;", "getCta_type", "Lcom/swiggy/gandalf/widgets/v2/CouponTimer;", "getTitle_timer", "()Lcom/swiggy/gandalf/widgets/v2/CouponTimer;", "Lcom/swiggy/gandalf/widgets/v2/RibbonUiMeta;", "getRibbon_ui_meta", "()Lcom/swiggy/gandalf/widgets/v2/RibbonUiMeta;", "getPayment_method", "F", "getAbsolute_savings", "()F", "getBusiness_line", "Ljava/util/List;", "getTag_identifiers", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Coupon extends Message {

    @NotNull
    public static final ProtoAdapter<Coupon> ADAPTER = new p4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Coupon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Coupon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/coupons.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "absoluteSavings", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    private final float absolute_savings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean applicable;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BenefitsInfo#ADAPTER", jsonName = "benefitsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final BenefitsInfo benefits_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "businessLine", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    @NotNull
    private final String business_line;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CouponType#ADAPTER", jsonName = "couponType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final CouponType coupon_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String cta_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String cta_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "emphasisedSubtitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String emphasised_subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isBestCoupon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    private final boolean is_best_coupon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isDoubleOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean is_double_offer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    private final boolean is_selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String logo;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OfferTagInfo#ADAPTER", jsonName = "offerTag", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final OfferTagInfo offer_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "paymentMethod", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    @NotNull
    private final String payment_method;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ribbonText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String ribbon_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RibbonUiMeta#ADAPTER", jsonName = "ribbonUiMeta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final RibbonUiMeta ribbon_ui_meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tagIdentifiers", label = WireField.Label.REPEATED, schemaIndex = 16, tag = 17)
    @NotNull
    private final List<String> tag_identifiers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CouponTimer#ADAPTER", jsonName = "titleTimer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final CouponTimer title_timer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TermsAndConditions#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final TermsAndConditions tnc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "validityText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String validity_text;

    public Coupon(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, OfferTagInfo offerTagInfo, TermsAndConditions termsAndConditions, String str8, String str9, BenefitsInfo benefitsInfo, boolean z2, CouponType couponType, String str10, List list, CouponTimer couponTimer, RibbonUiMeta ribbonUiMeta, String str11, float f2, boolean z3, boolean z4, String str12, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? "" : str7, (i2 & 256) != 0 ? null : offerTagInfo, (i2 & 512) != 0 ? null : termsAndConditions, (i2 & 1024) != 0 ? "" : str8, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str9, (i2 & 4096) != 0 ? null : benefitsInfo, (i2 & 8192) != 0 ? false : z2, (i2 & 16384) != 0 ? CouponType.COUPON_TYPE_INVALID.INSTANCE : couponType, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str10, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? EmptyList.f87280a : list, (i2 & 131072) != 0 ? null : couponTimer, (i2 & 262144) != 0 ? null : ribbonUiMeta, (i2 & 524288) != 0 ? "" : str11, (i2 & 1048576) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 2097152) != 0 ? false : z3, (i2 & 4194304) != 0 ? false : z4, (i2 & 8388608) == 0 ? str12 : "", (i2 & 16777216) != 0 ? ByteString.f88811d : byteString);
    }

    public static Coupon a(Coupon coupon, OfferTagInfo offerTagInfo, TermsAndConditions termsAndConditions, BenefitsInfo benefitsInfo, CouponTimer couponTimer, RibbonUiMeta ribbonUiMeta, ByteString byteString) {
        String str = coupon.id;
        boolean z = coupon.applicable;
        String str2 = coupon.title;
        String str3 = coupon.subtitle;
        String str4 = coupon.description;
        String str5 = coupon.logo;
        String str6 = coupon.ribbon_text;
        String str7 = coupon.validity_text;
        String str8 = coupon.cta_text;
        String str9 = coupon.emphasised_subtitle;
        boolean z2 = coupon.is_double_offer;
        CouponType couponType = coupon.coupon_type;
        String str10 = coupon.cta_type;
        List<String> list = coupon.tag_identifiers;
        String str11 = coupon.payment_method;
        float f2 = coupon.absolute_savings;
        boolean z3 = coupon.is_selected;
        boolean z4 = coupon.is_best_coupon;
        String str12 = coupon.business_line;
        coupon.getClass();
        return new Coupon(str, z, str2, str3, str4, str5, str6, str7, offerTagInfo, termsAndConditions, str8, str9, benefitsInfo, z2, couponType, str10, list, couponTimer, ribbonUiMeta, str11, f2, z3, z4, str12, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void is_double_offer$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Coupon)) {
            return false;
        }
        Coupon coupon = (Coupon) obj;
        return Intrinsics.e(unknownFields(), coupon.unknownFields()) && Intrinsics.e(this.id, coupon.id) && this.applicable == coupon.applicable && Intrinsics.e(this.title, coupon.title) && Intrinsics.e(this.subtitle, coupon.subtitle) && Intrinsics.e(this.description, coupon.description) && Intrinsics.e(this.logo, coupon.logo) && Intrinsics.e(this.ribbon_text, coupon.ribbon_text) && Intrinsics.e(this.validity_text, coupon.validity_text) && Intrinsics.e(this.offer_tag, coupon.offer_tag) && Intrinsics.e(this.tnc, coupon.tnc) && Intrinsics.e(this.cta_text, coupon.cta_text) && Intrinsics.e(this.emphasised_subtitle, coupon.emphasised_subtitle) && Intrinsics.e(this.benefits_info, coupon.benefits_info) && this.is_double_offer == coupon.is_double_offer && Intrinsics.e(this.coupon_type, coupon.coupon_type) && Intrinsics.e(this.cta_type, coupon.cta_type) && Intrinsics.e(this.tag_identifiers, coupon.tag_identifiers) && Intrinsics.e(this.title_timer, coupon.title_timer) && Intrinsics.e(this.ribbon_ui_meta, coupon.ribbon_ui_meta) && Intrinsics.e(this.payment_method, coupon.payment_method) && this.absolute_savings == coupon.absolute_savings && this.is_selected == coupon.is_selected && this.is_best_coupon == coupon.is_best_coupon && Intrinsics.e(this.business_line, coupon.business_line);
    }

    public final float getAbsolute_savings() {
        return this.absolute_savings;
    }

    public final boolean getApplicable() {
        return this.applicable;
    }

    public final BenefitsInfo getBenefits_info() {
        return this.benefits_info;
    }

    @NotNull
    public final String getBusiness_line() {
        return this.business_line;
    }

    @NotNull
    public final CouponType getCoupon_type() {
        return this.coupon_type;
    }

    @NotNull
    public final String getCta_text() {
        return this.cta_text;
    }

    @NotNull
    public final String getCta_type() {
        return this.cta_type;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getEmphasised_subtitle() {
        return this.emphasised_subtitle;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getLogo() {
        return this.logo;
    }

    public final OfferTagInfo getOffer_tag() {
        return this.offer_tag;
    }

    @NotNull
    public final String getPayment_method() {
        return this.payment_method;
    }

    @NotNull
    public final String getRibbon_text() {
        return this.ribbon_text;
    }

    public final RibbonUiMeta getRibbon_ui_meta() {
        return this.ribbon_ui_meta;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final List<String> getTag_identifiers() {
        return this.tag_identifiers;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final CouponTimer getTitle_timer() {
        return this.title_timer;
    }

    public final TermsAndConditions getTnc() {
        return this.tnc;
    }

    @NotNull
    public final String getValidity_text() {
        return this.validity_text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.applicable), 37, this.title), 37, this.subtitle), 37, this.description), 37, this.logo), 37, this.ribbon_text), 37, this.validity_text);
        OfferTagInfo offerTagInfo = this.offer_tag;
        int iHashCode = (iB + (offerTagInfo != null ? offerTagInfo.hashCode() : 0)) * 37;
        TermsAndConditions termsAndConditions = this.tnc;
        int iB2 = defpackage.w.b(defpackage.w.b((iHashCode + (termsAndConditions != null ? termsAndConditions.hashCode() : 0)) * 37, 37, this.cta_text), 37, this.emphasised_subtitle);
        BenefitsInfo benefitsInfo = this.benefits_info;
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b((this.coupon_type.hashCode() + defpackage.w.c((iB2 + (benefitsInfo != null ? benefitsInfo.hashCode() : 0)) * 37, 37, this.is_double_offer)) * 37, 37, this.cta_type), 37, this.tag_identifiers);
        CouponTimer couponTimer = this.title_timer;
        int iHashCode2 = (iD + (couponTimer != null ? couponTimer.hashCode() : 0)) * 37;
        RibbonUiMeta ribbonUiMeta = this.ribbon_ui_meta;
        int iHashCode3 = this.business_line.hashCode() + defpackage.w.c(defpackage.w.c(androidx.appcompat.widget.a1.c(this.absolute_savings, defpackage.w.b((iHashCode2 + (ribbonUiMeta != null ? ribbonUiMeta.hashCode() : 0)) * 37, 37, this.payment_method), 37), 37, this.is_selected), 37, this.is_best_coupon);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: is_best_coupon, reason: from getter */
    public final boolean getIs_best_coupon() {
        return this.is_best_coupon;
    }

    /* JADX INFO: renamed from: is_double_offer, reason: from getter */
    public final boolean getIs_double_offer() {
        return this.is_double_offer;
    }

    /* JADX INFO: renamed from: is_selected, reason: from getter */
    public final boolean getIs_selected() {
        return this.is_selected;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.appsflyer.internal.k.y("applicable=", arrayList, this.applicable);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("logo=", Internal.sanitize(this.logo), arrayList);
        com.google.android.gms.internal.ads.a.v("ribbon_text=", Internal.sanitize(this.ribbon_text), arrayList);
        com.google.android.gms.internal.ads.a.v("validity_text=", Internal.sanitize(this.validity_text), arrayList);
        OfferTagInfo offerTagInfo = this.offer_tag;
        if (offerTagInfo != null) {
            arrayList.add("offer_tag=" + offerTagInfo);
        }
        TermsAndConditions termsAndConditions = this.tnc;
        if (termsAndConditions != null) {
            arrayList.add("tnc=" + termsAndConditions);
        }
        com.google.android.gms.internal.ads.a.v("cta_text=", Internal.sanitize(this.cta_text), arrayList);
        com.google.android.gms.internal.ads.a.v("emphasised_subtitle=", Internal.sanitize(this.emphasised_subtitle), arrayList);
        BenefitsInfo benefitsInfo = this.benefits_info;
        if (benefitsInfo != null) {
            arrayList.add("benefits_info=" + benefitsInfo);
        }
        com.appsflyer.internal.k.y("is_double_offer=", arrayList, this.is_double_offer);
        arrayList.add("coupon_type=" + this.coupon_type);
        com.google.android.gms.internal.ads.a.v("cta_type=", Internal.sanitize(this.cta_type), arrayList);
        if (!this.tag_identifiers.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("tag_identifiers=", Internal.sanitize(this.tag_identifiers), arrayList);
        }
        CouponTimer couponTimer = this.title_timer;
        if (couponTimer != null) {
            arrayList.add("title_timer=" + couponTimer);
        }
        RibbonUiMeta ribbonUiMeta = this.ribbon_ui_meta;
        if (ribbonUiMeta != null) {
            arrayList.add("ribbon_ui_meta=" + ribbonUiMeta);
        }
        com.google.android.gms.internal.ads.a.v("payment_method=", Internal.sanitize(this.payment_method), arrayList);
        com.google.android.gms.internal.ads.a.p("absolute_savings=", this.absolute_savings, arrayList);
        com.appsflyer.internal.k.y("is_selected=", arrayList, this.is_selected);
        com.appsflyer.internal.k.y("is_best_coupon=", arrayList, this.is_best_coupon);
        com.google.android.gms.internal.ads.a.v("business_line=", Internal.sanitize(this.business_line), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Coupon{", "}", null, 56);
    }

    public Coupon() {
        this(null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, null, 33554431, null);
    }

    public Coupon(@NotNull String str, boolean z, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, OfferTagInfo offerTagInfo, TermsAndConditions termsAndConditions, @NotNull String str8, @NotNull String str9, BenefitsInfo benefitsInfo, boolean z2, @NotNull CouponType couponType, @NotNull String str10, @NotNull List<String> list, CouponTimer couponTimer, RibbonUiMeta ribbonUiMeta, @NotNull String str11, float f2, boolean z3, boolean z4, @NotNull String str12, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.applicable = z;
        this.title = str2;
        this.subtitle = str3;
        this.description = str4;
        this.logo = str5;
        this.ribbon_text = str6;
        this.validity_text = str7;
        this.offer_tag = offerTagInfo;
        this.tnc = termsAndConditions;
        this.cta_text = str8;
        this.emphasised_subtitle = str9;
        this.benefits_info = benefitsInfo;
        this.is_double_offer = z2;
        this.coupon_type = couponType;
        this.cta_type = str10;
        this.title_timer = couponTimer;
        this.ribbon_ui_meta = ribbonUiMeta;
        this.payment_method = str11;
        this.absolute_savings = f2;
        this.is_selected = z3;
        this.is_best_coupon = z4;
        this.business_line = str12;
        this.tag_identifiers = Internal.immutableCopyOf("tag_identifiers", list);
    }
}
