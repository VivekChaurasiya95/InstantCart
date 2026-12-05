package com.swiggy.presentation.food.v2;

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
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.TermsAndConditions;
import j$.time.Instant;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0089\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010(R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010(R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010(R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b,\u0010(R\"\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010/R \u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010&\u0012\u0004\b1\u00102\u001a\u0004\b0\u0010(R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b3\u0010(R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b4\u0010(R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b5\u0010(R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b6\u0010(R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010&\u001a\u0004\b7\u0010(R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b8\u0010(R\u001a\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b9\u0010(R\u001a\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010&\u001a\u0004\b:\u0010(R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010&\u001a\u0004\b;\u0010(R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u001e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\bE\u0010(R\u001a\u0010\u001f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010&\u001a\u0004\bF\u0010(R\u001a\u0010!\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010G\u001a\u0004\bH\u0010IR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010J\u001a\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferInfo;", "Lcom/squareup/wire/Message;", "", "", "header_", "offer_tag", "offer_tag_color", "logo_top", "logo_bottom", "", "offer_ids", "j$/time/Instant", "Lcom/squareup/wire/Instant;", "expiry_time", "coupon_code", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "offer_type", "rest_id", "image_id", "expiry_text", "expiry_color", "offer_logo", "secondary_discount_callout", "description_text_color", "", "show_expiry_timer", "Lcom/swiggy/gandalf/widgets/v2/TermsAndConditions;", "tnc", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "primary_description", "header_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "header_font", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lj$/time/Instant;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/TermsAndConditions;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getHeader_", "()Ljava/lang/String;", "getOffer_tag", "getOffer_tag_color", "getLogo_top", "getLogo_bottom", "Lj$/time/Instant;", "getExpiry_time", "()Lj$/time/Instant;", "getCoupon_code", "getCoupon_code$annotations", "()V", "getDescription", "getOffer_type", "getRest_id", "getImage_id", "getExpiry_text", "getExpiry_color", "getOffer_logo", "getSecondary_discount_callout", "getDescription_text_color", "Z", "getShow_expiry_timer", "()Z", "Lcom/swiggy/gandalf/widgets/v2/TermsAndConditions;", "getTnc", "()Lcom/swiggy/gandalf/widgets/v2/TermsAndConditions;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getPrimary_description", "getHeader_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getHeader_font", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "Ljava/util/List;", "getOffer_ids", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferInfo extends Message {

    @NotNull
    public static final ProtoAdapter<OfferInfo> ADAPTER = new z7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.OfferInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/offer.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "couponCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String coupon_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "descriptionTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String description_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "expiryColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String expiry_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "expiryText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String expiry_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "expiryTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Instant expiry_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    @NotNull
    private final String header_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "headerFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    @NotNull
    private final FontName header_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "logoBottom", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String logo_bottom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "logoTop", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String logo_top;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerIds", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<String> offer_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String offer_logo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerTag", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String offer_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerTagColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String offer_tag_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String offer_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "primaryDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String primary_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "restId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String rest_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryDiscountCallout", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String secondary_discount_callout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showExpiryTimer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final boolean show_expiry_timer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TermsAndConditions#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final TermsAndConditions tnc;

    public OfferInfo(String str, String str2, String str3, String str4, String str5, List list, Instant instant, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, boolean z, TermsAndConditions termsAndConditions, Analytics analytics, String str16, String str17, FontName fontName, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? null : instant, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? "" : str7, (i2 & 512) != 0 ? "" : str8, (i2 & 1024) != 0 ? "" : str9, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str10, (i2 & 4096) != 0 ? "" : str11, (i2 & 8192) != 0 ? "" : str12, (i2 & 16384) != 0 ? "" : str13, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str14, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str15, (i2 & 131072) != 0 ? false : z, (i2 & 262144) != 0 ? null : termsAndConditions, (i2 & 524288) != 0 ? null : analytics, (i2 & 1048576) != 0 ? "" : str16, (i2 & 2097152) == 0 ? str17 : "", (i2 & 4194304) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 8388608) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferInfo a(OfferInfo offerInfo, Instant instant, TermsAndConditions termsAndConditions, Analytics analytics, ByteString byteString) {
        String str = offerInfo.header_;
        String str2 = offerInfo.offer_tag;
        String str3 = offerInfo.offer_tag_color;
        String str4 = offerInfo.logo_top;
        String str5 = offerInfo.logo_bottom;
        List<String> list = offerInfo.offer_ids;
        String str6 = offerInfo.coupon_code;
        String str7 = offerInfo.description;
        String str8 = offerInfo.offer_type;
        String str9 = offerInfo.rest_id;
        String str10 = offerInfo.image_id;
        String str11 = offerInfo.expiry_text;
        String str12 = offerInfo.expiry_color;
        String str13 = offerInfo.offer_logo;
        String str14 = offerInfo.secondary_discount_callout;
        String str15 = offerInfo.description_text_color;
        boolean z = offerInfo.show_expiry_timer;
        String str16 = offerInfo.primary_description;
        String str17 = offerInfo.header_color;
        FontName fontName = offerInfo.header_font;
        offerInfo.getClass();
        return new OfferInfo(str, str2, str3, str4, str5, list, instant, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, z, termsAndConditions, analytics, str16, str17, fontName, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getCoupon_code$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferInfo)) {
            return false;
        }
        OfferInfo offerInfo = (OfferInfo) obj;
        return Intrinsics.e(unknownFields(), offerInfo.unknownFields()) && Intrinsics.e(this.header_, offerInfo.header_) && Intrinsics.e(this.offer_tag, offerInfo.offer_tag) && Intrinsics.e(this.offer_tag_color, offerInfo.offer_tag_color) && Intrinsics.e(this.logo_top, offerInfo.logo_top) && Intrinsics.e(this.logo_bottom, offerInfo.logo_bottom) && Intrinsics.e(this.offer_ids, offerInfo.offer_ids) && Intrinsics.e(this.expiry_time, offerInfo.expiry_time) && Intrinsics.e(this.coupon_code, offerInfo.coupon_code) && Intrinsics.e(this.description, offerInfo.description) && Intrinsics.e(this.offer_type, offerInfo.offer_type) && Intrinsics.e(this.rest_id, offerInfo.rest_id) && Intrinsics.e(this.image_id, offerInfo.image_id) && Intrinsics.e(this.expiry_text, offerInfo.expiry_text) && Intrinsics.e(this.expiry_color, offerInfo.expiry_color) && Intrinsics.e(this.offer_logo, offerInfo.offer_logo) && Intrinsics.e(this.secondary_discount_callout, offerInfo.secondary_discount_callout) && Intrinsics.e(this.description_text_color, offerInfo.description_text_color) && this.show_expiry_timer == offerInfo.show_expiry_timer && Intrinsics.e(this.tnc, offerInfo.tnc) && Intrinsics.e(this.analytics, offerInfo.analytics) && Intrinsics.e(this.primary_description, offerInfo.primary_description) && Intrinsics.e(this.header_color, offerInfo.header_color) && Intrinsics.e(this.header_font, offerInfo.header_font);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getCoupon_code() {
        return this.coupon_code;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getDescription_text_color() {
        return this.description_text_color;
    }

    @NotNull
    public final String getExpiry_color() {
        return this.expiry_color;
    }

    @NotNull
    public final String getExpiry_text() {
        return this.expiry_text;
    }

    public final Instant getExpiry_time() {
        return this.expiry_time;
    }

    @NotNull
    public final String getHeader_() {
        return this.header_;
    }

    @NotNull
    public final String getHeader_color() {
        return this.header_color;
    }

    @NotNull
    public final FontName getHeader_font() {
        return this.header_font;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final String getLogo_bottom() {
        return this.logo_bottom;
    }

    @NotNull
    public final String getLogo_top() {
        return this.logo_top;
    }

    @NotNull
    public final List<String> getOffer_ids() {
        return this.offer_ids;
    }

    @NotNull
    public final String getOffer_logo() {
        return this.offer_logo;
    }

    @NotNull
    public final String getOffer_tag() {
        return this.offer_tag;
    }

    @NotNull
    public final String getOffer_tag_color() {
        return this.offer_tag_color;
    }

    @NotNull
    public final String getOffer_type() {
        return this.offer_type;
    }

    @NotNull
    public final String getPrimary_description() {
        return this.primary_description;
    }

    @NotNull
    public final String getRest_id() {
        return this.rest_id;
    }

    @NotNull
    public final String getSecondary_discount_callout() {
        return this.secondary_discount_callout;
    }

    public final boolean getShow_expiry_timer() {
        return this.show_expiry_timer;
    }

    public final TermsAndConditions getTnc() {
        return this.tnc;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.header_), 37, this.offer_tag), 37, this.offer_tag_color), 37, this.logo_top), 37, this.logo_bottom), 37, this.offer_ids);
        Instant instant = this.expiry_time;
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iD + (instant != null ? instant.hashCode() : 0)) * 37, 37, this.coupon_code), 37, this.description), 37, this.offer_type), 37, this.rest_id), 37, this.image_id), 37, this.expiry_text), 37, this.expiry_color), 37, this.offer_logo), 37, this.secondary_discount_callout), 37, this.description_text_color), 37, this.show_expiry_timer);
        TermsAndConditions termsAndConditions = this.tnc;
        int iHashCode = (iC + (termsAndConditions != null ? termsAndConditions.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode2 = this.header_font.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.primary_description), 37, this.header_color);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("header_=", Internal.sanitize(this.header_), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_tag=", Internal.sanitize(this.offer_tag), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_tag_color=", Internal.sanitize(this.offer_tag_color), arrayList);
        com.google.android.gms.internal.ads.a.v("logo_top=", Internal.sanitize(this.logo_top), arrayList);
        com.google.android.gms.internal.ads.a.v("logo_bottom=", Internal.sanitize(this.logo_bottom), arrayList);
        if (!this.offer_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("offer_ids=", Internal.sanitize(this.offer_ids), arrayList);
        }
        Instant instant = this.expiry_time;
        if (instant != null) {
            arrayList.add("expiry_time=" + instant);
        }
        com.google.android.gms.internal.ads.a.v("coupon_code=", Internal.sanitize(this.coupon_code), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_type=", Internal.sanitize(this.offer_type), arrayList);
        com.google.android.gms.internal.ads.a.v("rest_id=", Internal.sanitize(this.rest_id), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("expiry_text=", Internal.sanitize(this.expiry_text), arrayList);
        com.google.android.gms.internal.ads.a.v("expiry_color=", Internal.sanitize(this.expiry_color), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_logo=", Internal.sanitize(this.offer_logo), arrayList);
        com.google.android.gms.internal.ads.a.v("secondary_discount_callout=", Internal.sanitize(this.secondary_discount_callout), arrayList);
        com.google.android.gms.internal.ads.a.v("description_text_color=", Internal.sanitize(this.description_text_color), arrayList);
        com.appsflyer.internal.k.y("show_expiry_timer=", arrayList, this.show_expiry_timer);
        TermsAndConditions termsAndConditions = this.tnc;
        if (termsAndConditions != null) {
            arrayList.add("tnc=" + termsAndConditions);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("primary_description=", Internal.sanitize(this.primary_description), arrayList);
        com.google.android.gms.internal.ads.a.v("header_color=", Internal.sanitize(this.header_color), arrayList);
        com.google.android.gms.internal.ads.a.s("header_font=", this.header_font, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OfferInfo{", "}", null, 56);
    }

    public OfferInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, 16777215, null);
    }

    public OfferInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<String> list, Instant instant, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, boolean z, TermsAndConditions termsAndConditions, Analytics analytics, @NotNull String str16, @NotNull String str17, @NotNull FontName fontName, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = str;
        this.offer_tag = str2;
        this.offer_tag_color = str3;
        this.logo_top = str4;
        this.logo_bottom = str5;
        this.expiry_time = instant;
        this.coupon_code = str6;
        this.description = str7;
        this.offer_type = str8;
        this.rest_id = str9;
        this.image_id = str10;
        this.expiry_text = str11;
        this.expiry_color = str12;
        this.offer_logo = str13;
        this.secondary_discount_callout = str14;
        this.description_text_color = str15;
        this.show_expiry_timer = z;
        this.tnc = termsAndConditions;
        this.analytics = analytics;
        this.primary_description = str16;
        this.header_color = str17;
        this.header_font = fontName;
        this.offer_ids = Internal.immutableCopyOf("offer_ids", list);
    }
}
