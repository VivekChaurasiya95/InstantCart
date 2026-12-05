package com.swiggy.dinersone.deals.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b7\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bí\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\r\u0012\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\r\u0012\b\b\u0002\u0010&\u001a\u00020%\u0012\u0010\b\u0002\u0010)\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(\u0012\u0010\b\u0002\u0010*\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(\u0012\b\b\u0002\u0010+\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010,\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(\u0012\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\b\b\u0002\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u00104R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b6\u00104R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b7\u00104R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b8\u00104R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b\n\u0010:R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\bA\u00104R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010H\u001a\u0004\bI\u0010JR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010;\u001a\u0004\bK\u0010=R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00102\u001a\u0004\bL\u00104R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u00102\u001a\u0004\bM\u00104R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010 \u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010Q\u001a\u0004\bR\u0010SR\u001a\u0010&\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010T\u001a\u0004\bU\u0010VR\"\u0010)\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010W\u001a\u0004\bX\u0010YR\"\u0010*\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010W\u001a\u0004\bZ\u0010YR\u001a\u0010+\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\b[\u00104R\"\u0010,\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010W\u001a\u0004\b\\\u0010YR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010]\u001a\u0004\b^\u0010_R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010]\u001a\u0004\b`\u0010_R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010]\u001a\u0004\ba\u0010_R \u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010]\u001a\u0004\bb\u0010_R \u0010$\u001a\b\u0012\u0004\u0012\u00020#0\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010]\u001a\u0004\bc\u0010_R \u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010]\u001a\u0004\bd\u0010_¨\u0006e"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferPresentationInfo;", "Lcom/squareup/wire/Message;", "", "", "header_", "type", EntityTileTextContainer.TITLE, "subtitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "is_offer_applicable_now", "Lcom/swiggy/dinersone/deals/v1/LogoCtx;", "logo_context", "", "tnc", "Lcom/swiggy/dinersone/deals/v1/Coupon;", FirebaseAnalytics.Param.COUPON, "adjoining_subtext", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;", "offer_type", "Lcom/swiggy/dinersone/deals/v1/OfferSubType;", "offer_sub_type", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "availability", "other_logo_context", "deal_category", "availability_description", "offers_logo_v2", "Lcom/swiggy/dinersone/deals/v1/DiscountInfo;", "discount_info", "offer_ids", "", "available_inventory", "Lcom/swiggy/dinersone/deals/v1/TimeSlot;", "applicable_time_slots", "Lcom/swiggy/dinersone/deals/v1/OfferTag;", "tags", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "offer_type_v1", "j$/time/Instant", "Lcom/squareup/wire/Instant;", "valid_from_time", "valid_till_time", FirebaseAnalytics.Param.CAMPAIGN_ID, "created_at_time", "entities", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/dinersone/deals/v1/LogoCtx;Ljava/util/List;Lcom/swiggy/dinersone/deals/v1/Coupon;Ljava/lang/String;Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;Lcom/swiggy/dinersone/deals/v1/OfferSubType;Lcom/swiggy/dinersone/deals/v1/OfferAvailability;Lcom/swiggy/dinersone/deals/v1/LogoCtx;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/dinersone/deals/v1/DiscountInfo;Ljava/util/List;JLjava/util/List;Ljava/util/List;Lcom/swiggy/dinersone/deals/v1/OfferType;Lj$/time/Instant;Lj$/time/Instant;Ljava/lang/String;Lj$/time/Instant;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getHeader_", "()Ljava/lang/String;", "getType", "getTitle", "getSubtitle", "getDescription", "Z", "()Z", "Lcom/swiggy/dinersone/deals/v1/LogoCtx;", "getLogo_context", "()Lcom/swiggy/dinersone/deals/v1/LogoCtx;", "Lcom/swiggy/dinersone/deals/v1/Coupon;", "getCoupon", "()Lcom/swiggy/dinersone/deals/v1/Coupon;", "getAdjoining_subtext", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;", "getOffer_type", "()Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;", "Lcom/swiggy/dinersone/deals/v1/OfferSubType;", "getOffer_sub_type", "()Lcom/swiggy/dinersone/deals/v1/OfferSubType;", "Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "getAvailability", "()Lcom/swiggy/dinersone/deals/v1/OfferAvailability;", "getOther_logo_context", "getDeal_category", "getAvailability_description", "Lcom/swiggy/dinersone/deals/v1/DiscountInfo;", "getDiscount_info", "()Lcom/swiggy/dinersone/deals/v1/DiscountInfo;", "J", "getAvailable_inventory", "()J", "Lcom/swiggy/dinersone/deals/v1/OfferType;", "getOffer_type_v1", "()Lcom/swiggy/dinersone/deals/v1/OfferType;", "Lj$/time/Instant;", "getValid_from_time", "()Lj$/time/Instant;", "getValid_till_time", "getCampaign_id", "getCreated_at_time", "Ljava/util/List;", "getTnc", "()Ljava/util/List;", "getOffers_logo_v2", "getOffer_ids", "getApplicable_time_slots", "getTags", "getEntities", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferPresentationInfo extends Message {

    @NotNull
    public static final ProtoAdapter<OfferPresentationInfo> ADAPTER = new r(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferPresentationInfo.class), "type.googleapis.com/swiggy.dinersone.deals.v1.OfferPresentationInfo", Syntax.PROTO_3, null, "swiggy/dinersone/deals/v1/offer_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adjoiningSubtext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 11)
    @NotNull
    private final String adjoining_subtext;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.TimeSlot#ADAPTER", jsonName = "applicableTimeSlots", label = WireField.Label.REPEATED, schemaIndex = 20, tag = 22)
    @NotNull
    private final List<TimeSlot> applicable_time_slots;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.OfferAvailability#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 14)
    @NotNull
    private final OfferAvailability availability;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "availabilityDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 17)
    @NotNull
    private final String availability_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "availableInventory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 21)
    private final long available_inventory;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "campaignId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    @NotNull
    private final String campaign_id;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.Coupon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 10)
    private final Coupon coupon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "createdAtTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = 28)
    private final Instant created_at_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "dealCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 16)
    @NotNull
    private final String deal_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.DiscountInfo#ADAPTER", jsonName = "discountInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final DiscountInfo discount_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 29)
    @NotNull
    private final List<String> entities;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOfferApplicableNow", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean is_offer_applicable_now;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.LogoCtx#ADAPTER", jsonName = "logoContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final LogoCtx logo_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerIds", label = WireField.Label.REPEATED, schemaIndex = 18, tag = 20)
    @NotNull
    private final List<String> offer_ids;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.OfferSubType#ADAPTER", jsonName = "offerSubType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 13)
    @NotNull
    private final OfferSubType offer_sub_type;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.OfferTypeV2#ADAPTER", jsonName = "offerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 12)
    @NotNull
    private final OfferTypeV2 offer_type;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.OfferType#ADAPTER", jsonName = "offerTypeV1", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 24)
    @NotNull
    private final OfferType offer_type_v1;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.LogoCtx#ADAPTER", jsonName = "offersLogoV2", label = WireField.Label.REPEATED, schemaIndex = 16, tag = 18)
    @NotNull
    private final List<LogoCtx> offers_logo_v2;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.LogoCtx#ADAPTER", jsonName = "otherLogoContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 15)
    private final LogoCtx other_logo_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.OfferTag#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 21, tag = 23)
    @NotNull
    private final List<OfferTag> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 7, tag = 9)
    @NotNull
    private final List<String> tnc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "validFromTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 25)
    private final Instant valid_from_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "validTillTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 26)
    private final Instant valid_till_time;

    public OfferPresentationInfo(String str, String str2, String str3, String str4, String str5, boolean z, LogoCtx logoCtx, List list, Coupon coupon, String str6, OfferTypeV2 offerTypeV2, OfferSubType offerSubType, OfferAvailability offerAvailability, LogoCtx logoCtx2, String str7, String str8, List list2, DiscountInfo discountInfo, List list3, long j2, List list4, List list5, OfferType offerType, Instant instant, Instant instant2, String str9, Instant instant3, List list6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? null : logoCtx, (i2 & 128) != 0 ? EmptyList.f87280a : list, (i2 & 256) != 0 ? null : coupon, (i2 & 512) != 0 ? "" : str6, (i2 & 1024) != 0 ? OfferTypeV2.OFFER_TYPE_V2_INVALID.INSTANCE : offerTypeV2, (i2 & Barcode.FORMAT_PDF417) != 0 ? OfferSubType.OFFER_SUB_TYPE_INVALID.INSTANCE : offerSubType, (i2 & 4096) != 0 ? OfferAvailability.OFFER_AVAILABILITY_INVALID.INSTANCE : offerAvailability, (i2 & 8192) != 0 ? null : logoCtx2, (i2 & 16384) != 0 ? "" : str7, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str8, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? EmptyList.f87280a : list2, (i2 & 131072) != 0 ? null : discountInfo, (i2 & 262144) != 0 ? EmptyList.f87280a : list3, (i2 & 524288) != 0 ? 0L : j2, (i2 & 1048576) != 0 ? EmptyList.f87280a : list4, (i2 & 2097152) != 0 ? EmptyList.f87280a : list5, (i2 & 4194304) != 0 ? OfferType.OFFER_TYPE_INVALID.INSTANCE : offerType, (i2 & 8388608) != 0 ? null : instant, (i2 & 16777216) != 0 ? null : instant2, (i2 & 33554432) == 0 ? str9 : "", (i2 & 67108864) != 0 ? null : instant3, (i2 & 134217728) != 0 ? EmptyList.f87280a : list6, (i2 & 268435456) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferPresentationInfo a(OfferPresentationInfo offerPresentationInfo, LogoCtx logoCtx, Coupon coupon, LogoCtx logoCtx2, List list, DiscountInfo discountInfo, List list2, Instant instant, Instant instant2, Instant instant3, ByteString byteString) {
        String str = offerPresentationInfo.header_;
        String str2 = offerPresentationInfo.type;
        String str3 = offerPresentationInfo.title;
        String str4 = offerPresentationInfo.subtitle;
        String str5 = offerPresentationInfo.description;
        boolean z = offerPresentationInfo.is_offer_applicable_now;
        List<String> list3 = offerPresentationInfo.tnc;
        String str6 = offerPresentationInfo.adjoining_subtext;
        OfferTypeV2 offerTypeV2 = offerPresentationInfo.offer_type;
        OfferSubType offerSubType = offerPresentationInfo.offer_sub_type;
        OfferAvailability offerAvailability = offerPresentationInfo.availability;
        String str7 = offerPresentationInfo.deal_category;
        String str8 = offerPresentationInfo.availability_description;
        List<String> list4 = offerPresentationInfo.offer_ids;
        long j2 = offerPresentationInfo.available_inventory;
        List<OfferTag> list5 = offerPresentationInfo.tags;
        OfferType offerType = offerPresentationInfo.offer_type_v1;
        String str9 = offerPresentationInfo.campaign_id;
        List<String> list6 = offerPresentationInfo.entities;
        offerPresentationInfo.getClass();
        return new OfferPresentationInfo(str, str2, str3, str4, str5, z, logoCtx, list3, coupon, str6, offerTypeV2, offerSubType, offerAvailability, logoCtx2, str7, str8, list, discountInfo, list4, j2, list2, list5, offerType, instant, instant2, str9, instant3, list6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferPresentationInfo)) {
            return false;
        }
        OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) obj;
        return Intrinsics.e(unknownFields(), offerPresentationInfo.unknownFields()) && Intrinsics.e(this.header_, offerPresentationInfo.header_) && Intrinsics.e(this.type, offerPresentationInfo.type) && Intrinsics.e(this.title, offerPresentationInfo.title) && Intrinsics.e(this.subtitle, offerPresentationInfo.subtitle) && Intrinsics.e(this.description, offerPresentationInfo.description) && this.is_offer_applicable_now == offerPresentationInfo.is_offer_applicable_now && Intrinsics.e(this.logo_context, offerPresentationInfo.logo_context) && Intrinsics.e(this.tnc, offerPresentationInfo.tnc) && Intrinsics.e(this.coupon, offerPresentationInfo.coupon) && Intrinsics.e(this.adjoining_subtext, offerPresentationInfo.adjoining_subtext) && Intrinsics.e(this.offer_type, offerPresentationInfo.offer_type) && Intrinsics.e(this.offer_sub_type, offerPresentationInfo.offer_sub_type) && Intrinsics.e(this.availability, offerPresentationInfo.availability) && Intrinsics.e(this.other_logo_context, offerPresentationInfo.other_logo_context) && Intrinsics.e(this.deal_category, offerPresentationInfo.deal_category) && Intrinsics.e(this.availability_description, offerPresentationInfo.availability_description) && Intrinsics.e(this.offers_logo_v2, offerPresentationInfo.offers_logo_v2) && Intrinsics.e(this.discount_info, offerPresentationInfo.discount_info) && Intrinsics.e(this.offer_ids, offerPresentationInfo.offer_ids) && this.available_inventory == offerPresentationInfo.available_inventory && Intrinsics.e(this.applicable_time_slots, offerPresentationInfo.applicable_time_slots) && Intrinsics.e(this.tags, offerPresentationInfo.tags) && Intrinsics.e(this.offer_type_v1, offerPresentationInfo.offer_type_v1) && Intrinsics.e(this.valid_from_time, offerPresentationInfo.valid_from_time) && Intrinsics.e(this.valid_till_time, offerPresentationInfo.valid_till_time) && Intrinsics.e(this.campaign_id, offerPresentationInfo.campaign_id) && Intrinsics.e(this.created_at_time, offerPresentationInfo.created_at_time) && Intrinsics.e(this.entities, offerPresentationInfo.entities);
    }

    @NotNull
    public final String getAdjoining_subtext() {
        return this.adjoining_subtext;
    }

    @NotNull
    public final List<TimeSlot> getApplicable_time_slots() {
        return this.applicable_time_slots;
    }

    @NotNull
    public final OfferAvailability getAvailability() {
        return this.availability;
    }

    @NotNull
    public final String getAvailability_description() {
        return this.availability_description;
    }

    public final long getAvailable_inventory() {
        return this.available_inventory;
    }

    @NotNull
    public final String getCampaign_id() {
        return this.campaign_id;
    }

    public final Coupon getCoupon() {
        return this.coupon;
    }

    public final Instant getCreated_at_time() {
        return this.created_at_time;
    }

    @NotNull
    public final String getDeal_category() {
        return this.deal_category;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final DiscountInfo getDiscount_info() {
        return this.discount_info;
    }

    @NotNull
    public final List<String> getEntities() {
        return this.entities;
    }

    @NotNull
    public final String getHeader_() {
        return this.header_;
    }

    public final LogoCtx getLogo_context() {
        return this.logo_context;
    }

    @NotNull
    public final List<String> getOffer_ids() {
        return this.offer_ids;
    }

    @NotNull
    public final OfferSubType getOffer_sub_type() {
        return this.offer_sub_type;
    }

    @NotNull
    public final OfferTypeV2 getOffer_type() {
        return this.offer_type;
    }

    @NotNull
    public final OfferType getOffer_type_v1() {
        return this.offer_type_v1;
    }

    @NotNull
    public final List<LogoCtx> getOffers_logo_v2() {
        return this.offers_logo_v2;
    }

    public final LogoCtx getOther_logo_context() {
        return this.other_logo_context;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final List<OfferTag> getTags() {
        return this.tags;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<String> getTnc() {
        return this.tnc;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final Instant getValid_from_time() {
        return this.valid_from_time;
    }

    public final Instant getValid_till_time() {
        return this.valid_till_time;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.header_), 37, this.type), 37, this.title), 37, this.subtitle), 37, this.description), 37, this.is_offer_applicable_now);
        LogoCtx logoCtx = this.logo_context;
        int iD = androidx.camera.camera2.internal.l.d((iC + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37, 37, this.tnc);
        Coupon coupon = this.coupon;
        int iHashCode = (this.availability.hashCode() + ((this.offer_sub_type.hashCode() + ((this.offer_type.hashCode() + defpackage.w.b((iD + (coupon != null ? coupon.hashCode() : 0)) * 37, 37, this.adjoining_subtext)) * 37)) * 37)) * 37;
        LogoCtx logoCtx2 = this.other_logo_context;
        int iD2 = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b((iHashCode + (logoCtx2 != null ? logoCtx2.hashCode() : 0)) * 37, 37, this.deal_category), 37, this.availability_description), 37, this.offers_logo_v2);
        DiscountInfo discountInfo = this.discount_info;
        int iHashCode2 = (this.offer_type_v1.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.d((iD2 + (discountInfo != null ? discountInfo.hashCode() : 0)) * 37, 37, this.offer_ids), 37, this.available_inventory), 37, this.applicable_time_slots), 37, this.tags)) * 37;
        Instant instant = this.valid_from_time;
        int iHashCode3 = (iHashCode2 + (instant != null ? instant.hashCode() : 0)) * 37;
        Instant instant2 = this.valid_till_time;
        int iB = defpackage.w.b((iHashCode3 + (instant2 != null ? instant2.hashCode() : 0)) * 37, 37, this.campaign_id);
        Instant instant3 = this.created_at_time;
        int iHashCode4 = this.entities.hashCode() + ((iB + (instant3 != null ? instant3.hashCode() : 0)) * 37);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    /* JADX INFO: renamed from: is_offer_applicable_now, reason: from getter */
    public final boolean getIs_offer_applicable_now() {
        return this.is_offer_applicable_now;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("header_=", Internal.sanitize(this.header_), arrayList);
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.appsflyer.internal.k.y("is_offer_applicable_now=", arrayList, this.is_offer_applicable_now);
        LogoCtx logoCtx = this.logo_context;
        if (logoCtx != null) {
            arrayList.add("logo_context=" + logoCtx);
        }
        if (!this.tnc.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("tnc=", Internal.sanitize(this.tnc), arrayList);
        }
        Coupon coupon = this.coupon;
        if (coupon != null) {
            arrayList.add("coupon=" + coupon);
        }
        com.google.android.gms.internal.ads.a.v("adjoining_subtext=", Internal.sanitize(this.adjoining_subtext), arrayList);
        arrayList.add("offer_type=" + this.offer_type);
        arrayList.add("offer_sub_type=" + this.offer_sub_type);
        arrayList.add("availability=" + this.availability);
        LogoCtx logoCtx2 = this.other_logo_context;
        if (logoCtx2 != null) {
            arrayList.add("other_logo_context=" + logoCtx2);
        }
        com.google.android.gms.internal.ads.a.v("deal_category=", Internal.sanitize(this.deal_category), arrayList);
        com.google.android.gms.internal.ads.a.v("availability_description=", Internal.sanitize(this.availability_description), arrayList);
        if (!this.offers_logo_v2.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offers_logo_v2=", arrayList, this.offers_logo_v2);
        }
        DiscountInfo discountInfo = this.discount_info;
        if (discountInfo != null) {
            arrayList.add("discount_info=" + discountInfo);
        }
        if (!this.offer_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("offer_ids=", Internal.sanitize(this.offer_ids), arrayList);
        }
        com.google.android.gms.internal.ads.a.o(this.available_inventory, "available_inventory=", arrayList);
        if (!this.applicable_time_slots.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("applicable_time_slots=", arrayList, this.applicable_time_slots);
        }
        if (!this.tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("tags=", arrayList, this.tags);
        }
        arrayList.add("offer_type_v1=" + this.offer_type_v1);
        Instant instant = this.valid_from_time;
        if (instant != null) {
            arrayList.add("valid_from_time=" + instant);
        }
        Instant instant2 = this.valid_till_time;
        if (instant2 != null) {
            arrayList.add("valid_till_time=" + instant2);
        }
        com.google.android.gms.internal.ads.a.v("campaign_id=", Internal.sanitize(this.campaign_id), arrayList);
        Instant instant3 = this.created_at_time;
        if (instant3 != null) {
            arrayList.add("created_at_time=" + instant3);
        }
        if (!this.entities.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("entities=", Internal.sanitize(this.entities), arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "OfferPresentationInfo{", "}", null, 56);
    }

    public OfferPresentationInfo() {
        this(null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, 536870911, null);
    }

    public OfferPresentationInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, boolean z, LogoCtx logoCtx, @NotNull List<String> list, Coupon coupon, @NotNull String str6, @NotNull OfferTypeV2 offerTypeV2, @NotNull OfferSubType offerSubType, @NotNull OfferAvailability offerAvailability, LogoCtx logoCtx2, @NotNull String str7, @NotNull String str8, @NotNull List<LogoCtx> list2, DiscountInfo discountInfo, @NotNull List<String> list3, long j2, @NotNull List<TimeSlot> list4, @NotNull List<? extends OfferTag> list5, @NotNull OfferType offerType, Instant instant, Instant instant2, @NotNull String str9, Instant instant3, @NotNull List<String> list6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = str;
        this.type = str2;
        this.title = str3;
        this.subtitle = str4;
        this.description = str5;
        this.is_offer_applicable_now = z;
        this.logo_context = logoCtx;
        this.coupon = coupon;
        this.adjoining_subtext = str6;
        this.offer_type = offerTypeV2;
        this.offer_sub_type = offerSubType;
        this.availability = offerAvailability;
        this.other_logo_context = logoCtx2;
        this.deal_category = str7;
        this.availability_description = str8;
        this.discount_info = discountInfo;
        this.available_inventory = j2;
        this.offer_type_v1 = offerType;
        this.valid_from_time = instant;
        this.valid_till_time = instant2;
        this.campaign_id = str9;
        this.created_at_time = instant3;
        this.tnc = Internal.immutableCopyOf("tnc", list);
        this.offers_logo_v2 = Internal.immutableCopyOf("offers_logo_v2", list2);
        this.offer_ids = Internal.immutableCopyOf("offer_ids", list3);
        this.applicable_time_slots = Internal.immutableCopyOf("applicable_time_slots", list4);
        this.tags = Internal.immutableCopyOf("tags", list5);
        this.entities = Internal.immutableCopyOf("entities", list6);
    }
}
