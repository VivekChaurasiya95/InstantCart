package com.swiggy.presentation.dinersone.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bA\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002mnB½\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\b\b\u0002\u0010)\u001a\u00020(\u0012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000e\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b8\u00104R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b:\u0010;R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\b@\u0010AR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\bB\u0010AR\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00102\u001a\u0004\bC\u00104R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010D\u001a\u0004\bE\u0010FR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010G\u001a\u0004\bH\u0010IR\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00102\u001a\u0004\bJ\u00104R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u00102\u001a\u0004\bN\u00104R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010\u001f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u00102\u001a\u0004\bR\u00104R\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010S\u001a\u0004\bT\u0010UR\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010V\u001a\u0004\bW\u0010XR\u001c\u0010%\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010Y\u001a\u0004\bZ\u0010[R\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010)\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010,\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\bb\u00104R\u001c\u0010-\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010c\u001a\u0004\bd\u0010eR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010f\u001a\u0004\bg\u0010hR&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010i\u001a\u0004\bj\u0010kR \u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010f\u001a\u0004\bl\u0010h¨\u0006o"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutDeal;", "Lcom/squareup/wire/Message;", "", "", "booking_status", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo;", "date_time_info", "slot_type", "", "guest_count", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;", "restaurant_info", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "offer_logo", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "one_exclusive_logo", "deal_category", "", "ticket_ctx", "Lcom/swiggy/presentation/dinersone/v1/TextStyle;", "booking_status_style", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "background_gradient", EntityTileTextContainer.TITLE, "Lcom/swiggy/presentation/dinersone/v1/DealValidityInfo;", "deal_validity_info", "customer_name", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$GuestInfo;", "guest_info", "order_id", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "callout_text", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "border_style", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "ticket_count_info", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType;", "booking_card_type", "Lcom/swiggy/presentation/dinersone/v1/Nudge;", "nudges", "background_image", "card_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/DealDateInfo;Ljava/lang/String;ILcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;Lcom/swiggy/presentation/dinersone/v1/LogoCtx;Ljava/util/List;Lcom/swiggy/presentation/dinersone/v1/LogoCtx;Ljava/lang/String;Ljava/util/Map;Lcom/swiggy/presentation/dinersone/v1/TextStyle;Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/DealValidityInfo;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$GuestInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/RichText;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType;Ljava/util/List;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getBooking_status", "()Ljava/lang/String;", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo;", "getDate_time_info", "()Lcom/swiggy/presentation/dinersone/v1/DealDateInfo;", "getSlot_type", "I", "getGuest_count", "()I", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;", "getRestaurant_info", "()Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "getOffer_logo", "()Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "getOne_exclusive_logo", "getDeal_category", "Lcom/swiggy/presentation/dinersone/v1/TextStyle;", "getBooking_status_style", "()Lcom/swiggy/presentation/dinersone/v1/TextStyle;", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "getBackground_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "getTitle", "Lcom/swiggy/presentation/dinersone/v1/DealValidityInfo;", "getDeal_validity_info", "()Lcom/swiggy/presentation/dinersone/v1/DealValidityInfo;", "getCustomer_name", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$GuestInfo;", "getGuest_info", "()Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$GuestInfo;", "getOrder_id", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getCallout_text", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTicket_count_info", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType;", "getBooking_card_type", "()Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType;", "getBackground_image", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCard_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/util/List;", "getCta", "()Ljava/util/List;", "Ljava/util/Map;", "getTicket_ctx", "()Ljava/util/Map;", "getNudges", "GuestInfo", "BookingCardType", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutDeal extends Message {

    @NotNull
    public static final ProtoAdapter<DineoutDeal> ADAPTER = new f0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DineoutDeal.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient#ADAPTER", jsonName = "backgroundGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final LeftToRightLinearGradient background_gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    @NotNull
    private final String background_image;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DineoutDeal$BookingCardType#ADAPTER", jsonName = "bookingCardType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    @NotNull
    private final BookingCardType booking_card_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bookingStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String booking_status;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TextStyle#ADAPTER", jsonName = "bookingStatusStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final TextStyle booking_status_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final BorderStyle border_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "calloutText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final RichText callout_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "cardCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    private final Cta card_cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<Cta> cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "customerName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String customer_name;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DealDateInfo#ADAPTER", jsonName = "dateTimeInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final DealDateInfo date_time_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "dealCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String deal_category;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DealValidityInfo#ADAPTER", jsonName = "dealValidityInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final DealValidityInfo deal_validity_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "guestCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int guest_count;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DineoutDeal$GuestInfo#ADAPTER", jsonName = "guestInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final GuestInfo guest_info;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Nudge#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 22, tag = 23)
    @NotNull
    private final List<Nudge> nudges;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LogoCtx#ADAPTER", jsonName = "offerLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final LogoCtx offer_logo;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LogoCtx#ADAPTER", jsonName = "oneExclusiveLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final LogoCtx one_exclusive_logo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DinersoneRestaurantInfo#ADAPTER", jsonName = "restaurantInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final DinersoneRestaurantInfo restaurant_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slotType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String slot_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "ticketCountInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    private final TextInfo ticket_count_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ticketCtx", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 9, tag = 10)
    @NotNull
    private final Map<String, String> ticket_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String title;

    public DineoutDeal(String str, DealDateInfo dealDateInfo, String str2, int i2, DinersoneRestaurantInfo dinersoneRestaurantInfo, LogoCtx logoCtx, List list, LogoCtx logoCtx2, String str3, Map map, TextStyle textStyle, LeftToRightLinearGradient leftToRightLinearGradient, String str4, DealValidityInfo dealValidityInfo, String str5, GuestInfo guestInfo, String str6, RichText richText, ImageInfoLayoutCard.Accessibility accessibility, BorderStyle borderStyle, TextInfo textInfo, BookingCardType bookingCardType, List list2, String str7, Cta cta, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? null : dealDateInfo, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? null : dinersoneRestaurantInfo, (i3 & 32) != 0 ? null : logoCtx, (i3 & 64) != 0 ? EmptyList.f87280a : list, (i3 & 128) != 0 ? null : logoCtx2, (i3 & 256) != 0 ? "" : str3, (i3 & 512) != 0 ? kotlin.collections.p0.c() : map, (i3 & 1024) != 0 ? null : textStyle, (i3 & Barcode.FORMAT_PDF417) != 0 ? null : leftToRightLinearGradient, (i3 & 4096) != 0 ? "" : str4, (i3 & 8192) != 0 ? null : dealValidityInfo, (i3 & 16384) != 0 ? "" : str5, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : guestInfo, (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str6, (i3 & 131072) != 0 ? null : richText, (i3 & 262144) != 0 ? null : accessibility, (i3 & 524288) != 0 ? null : borderStyle, (i3 & 1048576) != 0 ? null : textInfo, (i3 & 2097152) != 0 ? BookingCardType.BOOKING_CARD_TYPE_INVALID.INSTANCE : bookingCardType, (i3 & 4194304) != 0 ? EmptyList.f87280a : list2, (i3 & 8388608) == 0 ? str7 : "", (i3 & 16777216) != 0 ? null : cta, (i3 & 33554432) != 0 ? ByteString.f88811d : byteString);
    }

    public static DineoutDeal a(DineoutDeal dineoutDeal, DealDateInfo dealDateInfo, DinersoneRestaurantInfo dinersoneRestaurantInfo, LogoCtx logoCtx, List list, LogoCtx logoCtx2, TextStyle textStyle, LeftToRightLinearGradient leftToRightLinearGradient, DealValidityInfo dealValidityInfo, GuestInfo guestInfo, RichText richText, ImageInfoLayoutCard.Accessibility accessibility, BorderStyle borderStyle, TextInfo textInfo, List list2, Cta cta, ByteString byteString) {
        String str = dineoutDeal.booking_status;
        String str2 = dineoutDeal.slot_type;
        int i2 = dineoutDeal.guest_count;
        String str3 = dineoutDeal.deal_category;
        Map<String, String> map = dineoutDeal.ticket_ctx;
        String str4 = dineoutDeal.title;
        String str5 = dineoutDeal.customer_name;
        String str6 = dineoutDeal.order_id;
        BookingCardType bookingCardType = dineoutDeal.booking_card_type;
        String str7 = dineoutDeal.background_image;
        dineoutDeal.getClass();
        return new DineoutDeal(str, dealDateInfo, str2, i2, dinersoneRestaurantInfo, logoCtx, list, logoCtx2, str3, map, textStyle, leftToRightLinearGradient, str4, dealValidityInfo, str5, guestInfo, str6, richText, accessibility, borderStyle, textInfo, bookingCardType, list2, str7, cta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DineoutDeal)) {
            return false;
        }
        DineoutDeal dineoutDeal = (DineoutDeal) obj;
        return Intrinsics.e(unknownFields(), dineoutDeal.unknownFields()) && Intrinsics.e(this.booking_status, dineoutDeal.booking_status) && Intrinsics.e(this.date_time_info, dineoutDeal.date_time_info) && Intrinsics.e(this.slot_type, dineoutDeal.slot_type) && this.guest_count == dineoutDeal.guest_count && Intrinsics.e(this.restaurant_info, dineoutDeal.restaurant_info) && Intrinsics.e(this.offer_logo, dineoutDeal.offer_logo) && Intrinsics.e(this.cta, dineoutDeal.cta) && Intrinsics.e(this.one_exclusive_logo, dineoutDeal.one_exclusive_logo) && Intrinsics.e(this.deal_category, dineoutDeal.deal_category) && Intrinsics.e(this.ticket_ctx, dineoutDeal.ticket_ctx) && Intrinsics.e(this.booking_status_style, dineoutDeal.booking_status_style) && Intrinsics.e(this.background_gradient, dineoutDeal.background_gradient) && Intrinsics.e(this.title, dineoutDeal.title) && Intrinsics.e(this.deal_validity_info, dineoutDeal.deal_validity_info) && Intrinsics.e(this.customer_name, dineoutDeal.customer_name) && Intrinsics.e(this.guest_info, dineoutDeal.guest_info) && Intrinsics.e(this.order_id, dineoutDeal.order_id) && Intrinsics.e(this.callout_text, dineoutDeal.callout_text) && Intrinsics.e(this.accessibility, dineoutDeal.accessibility) && Intrinsics.e(this.border_style, dineoutDeal.border_style) && Intrinsics.e(this.ticket_count_info, dineoutDeal.ticket_count_info) && Intrinsics.e(this.booking_card_type, dineoutDeal.booking_card_type) && Intrinsics.e(this.nudges, dineoutDeal.nudges) && Intrinsics.e(this.background_image, dineoutDeal.background_image) && Intrinsics.e(this.card_cta, dineoutDeal.card_cta);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    public final LeftToRightLinearGradient getBackground_gradient() {
        return this.background_gradient;
    }

    @NotNull
    public final String getBackground_image() {
        return this.background_image;
    }

    @NotNull
    public final BookingCardType getBooking_card_type() {
        return this.booking_card_type;
    }

    @NotNull
    public final String getBooking_status() {
        return this.booking_status;
    }

    public final TextStyle getBooking_status_style() {
        return this.booking_status_style;
    }

    public final BorderStyle getBorder_style() {
        return this.border_style;
    }

    public final RichText getCallout_text() {
        return this.callout_text;
    }

    public final Cta getCard_cta() {
        return this.card_cta;
    }

    @NotNull
    public final List<Cta> getCta() {
        return this.cta;
    }

    @NotNull
    public final String getCustomer_name() {
        return this.customer_name;
    }

    public final DealDateInfo getDate_time_info() {
        return this.date_time_info;
    }

    @NotNull
    public final String getDeal_category() {
        return this.deal_category;
    }

    public final DealValidityInfo getDeal_validity_info() {
        return this.deal_validity_info;
    }

    public final int getGuest_count() {
        return this.guest_count;
    }

    public final GuestInfo getGuest_info() {
        return this.guest_info;
    }

    @NotNull
    public final List<Nudge> getNudges() {
        return this.nudges;
    }

    public final LogoCtx getOffer_logo() {
        return this.offer_logo;
    }

    public final LogoCtx getOne_exclusive_logo() {
        return this.one_exclusive_logo;
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    public final DinersoneRestaurantInfo getRestaurant_info() {
        return this.restaurant_info;
    }

    @NotNull
    public final String getSlot_type() {
        return this.slot_type;
    }

    public final TextInfo getTicket_count_info() {
        return this.ticket_count_info;
    }

    @NotNull
    public final Map<String, String> getTicket_ctx() {
        return this.ticket_ctx;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.booking_status);
        DealDateInfo dealDateInfo = this.date_time_info;
        int iB2 = androidx.camera.camera2.internal.l.b(this.guest_count, defpackage.w.b((iB + (dealDateInfo != null ? dealDateInfo.hashCode() : 0)) * 37, 37, this.slot_type), 37);
        DinersoneRestaurantInfo dinersoneRestaurantInfo = this.restaurant_info;
        int iHashCode = (iB2 + (dinersoneRestaurantInfo != null ? dinersoneRestaurantInfo.hashCode() : 0)) * 37;
        LogoCtx logoCtx = this.offer_logo;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37, 37, this.cta);
        LogoCtx logoCtx2 = this.one_exclusive_logo;
        int iD2 = androidx.activity.a.d(this.ticket_ctx, defpackage.w.b((iD + (logoCtx2 != null ? logoCtx2.hashCode() : 0)) * 37, 37, this.deal_category), 37);
        TextStyle textStyle = this.booking_status_style;
        int iHashCode2 = (iD2 + (textStyle != null ? textStyle.hashCode() : 0)) * 37;
        LeftToRightLinearGradient leftToRightLinearGradient = this.background_gradient;
        int iB3 = defpackage.w.b((iHashCode2 + (leftToRightLinearGradient != null ? leftToRightLinearGradient.hashCode() : 0)) * 37, 37, this.title);
        DealValidityInfo dealValidityInfo = this.deal_validity_info;
        int iB4 = defpackage.w.b((iB3 + (dealValidityInfo != null ? dealValidityInfo.hashCode() : 0)) * 37, 37, this.customer_name);
        GuestInfo guestInfo = this.guest_info;
        int iB5 = defpackage.w.b((iB4 + (guestInfo != null ? guestInfo.hashCode() : 0)) * 37, 37, this.order_id);
        RichText richText = this.callout_text;
        int iHashCode3 = (iB5 + (richText != null ? richText.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iHashCode4 = (iHashCode3 + (accessibility != null ? accessibility.hashCode() : 0)) * 37;
        BorderStyle borderStyle = this.border_style;
        int iHashCode5 = (iHashCode4 + (borderStyle != null ? borderStyle.hashCode() : 0)) * 37;
        TextInfo textInfo = this.ticket_count_info;
        int iB6 = defpackage.w.b(androidx.camera.camera2.internal.l.d((this.booking_card_type.hashCode() + ((iHashCode5 + (textInfo != null ? textInfo.hashCode() : 0)) * 37)) * 37, 37, this.nudges), 37, this.background_image);
        Cta cta = this.card_cta;
        int iHashCode6 = iB6 + (cta != null ? cta.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("booking_status=", Internal.sanitize(this.booking_status), arrayList);
        DealDateInfo dealDateInfo = this.date_time_info;
        if (dealDateInfo != null) {
            arrayList.add("date_time_info=" + dealDateInfo);
        }
        com.google.android.gms.internal.ads.a.v("slot_type=", Internal.sanitize(this.slot_type), arrayList);
        com.appsflyer.internal.k.q(this.guest_count, "guest_count=", arrayList);
        DinersoneRestaurantInfo dinersoneRestaurantInfo = this.restaurant_info;
        if (dinersoneRestaurantInfo != null) {
            arrayList.add("restaurant_info=" + dinersoneRestaurantInfo);
        }
        LogoCtx logoCtx = this.offer_logo;
        if (logoCtx != null) {
            arrayList.add("offer_logo=" + logoCtx);
        }
        if (!this.cta.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("cta=", arrayList, this.cta);
        }
        LogoCtx logoCtx2 = this.one_exclusive_logo;
        if (logoCtx2 != null) {
            arrayList.add("one_exclusive_logo=" + logoCtx2);
        }
        com.google.android.gms.internal.ads.a.v("deal_category=", Internal.sanitize(this.deal_category), arrayList);
        if (!this.ticket_ctx.isEmpty()) {
            com.swiggy.assure.v1.x0.A("ticket_ctx=", this.ticket_ctx, arrayList);
        }
        TextStyle textStyle = this.booking_status_style;
        if (textStyle != null) {
            arrayList.add("booking_status_style=" + textStyle);
        }
        LeftToRightLinearGradient leftToRightLinearGradient = this.background_gradient;
        if (leftToRightLinearGradient != null) {
            arrayList.add("background_gradient=" + leftToRightLinearGradient);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        DealValidityInfo dealValidityInfo = this.deal_validity_info;
        if (dealValidityInfo != null) {
            arrayList.add("deal_validity_info=" + dealValidityInfo);
        }
        com.google.android.gms.internal.ads.a.v("customer_name=", Internal.sanitize(this.customer_name), arrayList);
        GuestInfo guestInfo = this.guest_info;
        if (guestInfo != null) {
            arrayList.add("guest_info=" + guestInfo);
        }
        com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
        RichText richText = this.callout_text;
        if (richText != null) {
            arrayList.add("callout_text=" + richText);
        }
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            com.swiggy.gandalf.widgets.v2.h.y("accessibility=", accessibility, arrayList);
        }
        BorderStyle borderStyle = this.border_style;
        if (borderStyle != null) {
            arrayList.add("border_style=" + borderStyle);
        }
        TextInfo textInfo = this.ticket_count_info;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("ticket_count_info=", textInfo, arrayList);
        }
        arrayList.add("booking_card_type=" + this.booking_card_type);
        if (!this.nudges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("nudges=", arrayList, this.nudges);
        }
        com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
        Cta cta = this.card_cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("card_cta=", cta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "DineoutDeal{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BOOKING_CARD_TYPE_INVALID", "BOOKING_CARD_TYPE_V2", "BOOKING_CARD_TYPE_MINI", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType$BOOKING_CARD_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType$BOOKING_CARD_TYPE_MINI;", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType$BOOKING_CARD_TYPE_V2;", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class BookingCardType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<BookingCardType> ADAPTER = new e0(kotlin.jvm.internal.q.a(BookingCardType.class), Syntax.PROTO_3, BOOKING_CARD_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27050a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType$BOOKING_CARD_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BOOKING_CARD_TYPE_INVALID extends BookingCardType {

            @NotNull
            public static final BOOKING_CARD_TYPE_INVALID INSTANCE = new BOOKING_CARD_TYPE_INVALID();

            private BOOKING_CARD_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BOOKING_CARD_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1105913991;
            }

            public final String toString() {
                return "BOOKING_CARD_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType$BOOKING_CARD_TYPE_MINI;", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BOOKING_CARD_TYPE_MINI extends BookingCardType {

            @NotNull
            public static final BOOKING_CARD_TYPE_MINI INSTANCE = new BOOKING_CARD_TYPE_MINI();

            private BOOKING_CARD_TYPE_MINI() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BOOKING_CARD_TYPE_MINI);
            }

            public final int hashCode() {
                return 1906292213;
            }

            public final String toString() {
                return "BOOKING_CARD_TYPE_MINI";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType$BOOKING_CARD_TYPE_V2;", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BOOKING_CARD_TYPE_V2 extends BookingCardType {

            @NotNull
            public static final BOOKING_CARD_TYPE_V2 INSTANCE = new BOOKING_CARD_TYPE_V2();

            private BOOKING_CARD_TYPE_V2() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BOOKING_CARD_TYPE_V2);
            }

            public final int hashCode() {
                return -1204718662;
            }

            public final String toString() {
                return "BOOKING_CARD_TYPE_V2";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$BookingCardType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends BookingCardType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.presentation.dinersone.v1.DineoutDeal.BookingCardType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26856a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private BookingCardType(int i2) {
            this.f27050a = i2;
        }

        @NotNull
        public static final BookingCardType fromValue(int i2) {
            if (i2 == 0) {
                return BOOKING_CARD_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : BOOKING_CARD_TYPE_MINI.INSTANCE;
            }
            return BOOKING_CARD_TYPE_V2.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26856a() {
            return this.f27050a;
        }

        public /* synthetic */ BookingCardType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public DineoutDeal() {
        this(null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
    }

    public DineoutDeal(@NotNull String str, DealDateInfo dealDateInfo, @NotNull String str2, int i2, DinersoneRestaurantInfo dinersoneRestaurantInfo, LogoCtx logoCtx, @NotNull List<Cta> list, LogoCtx logoCtx2, @NotNull String str3, @NotNull Map<String, String> map, TextStyle textStyle, LeftToRightLinearGradient leftToRightLinearGradient, @NotNull String str4, DealValidityInfo dealValidityInfo, @NotNull String str5, GuestInfo guestInfo, @NotNull String str6, RichText richText, ImageInfoLayoutCard.Accessibility accessibility, BorderStyle borderStyle, TextInfo textInfo, @NotNull BookingCardType bookingCardType, @NotNull List<Nudge> list2, @NotNull String str7, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.booking_status = str;
        this.date_time_info = dealDateInfo;
        this.slot_type = str2;
        this.guest_count = i2;
        this.restaurant_info = dinersoneRestaurantInfo;
        this.offer_logo = logoCtx;
        this.one_exclusive_logo = logoCtx2;
        this.deal_category = str3;
        this.booking_status_style = textStyle;
        this.background_gradient = leftToRightLinearGradient;
        this.title = str4;
        this.deal_validity_info = dealValidityInfo;
        this.customer_name = str5;
        this.guest_info = guestInfo;
        this.order_id = str6;
        this.callout_text = richText;
        this.accessibility = accessibility;
        this.border_style = borderStyle;
        this.ticket_count_info = textInfo;
        this.booking_card_type = bookingCardType;
        this.background_image = str7;
        this.card_cta = cta;
        this.cta = Internal.immutableCopyOf("cta", list);
        this.ticket_ctx = Internal.immutableCopyOf("ticket_ctx", map);
        this.nudges = Internal.immutableCopyOf("nudges", list2);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DineoutDeal$GuestInfo;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class GuestInfo extends Message {

        @NotNull
        public static final ProtoAdapter<GuestInfo> ADAPTER = new g0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GuestInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DineoutDeal.GuestInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String subtitle;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        public /* synthetic */ GuestInfo(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static GuestInfo a(GuestInfo guestInfo, ByteString byteString) {
            String str = guestInfo.title;
            String str2 = guestInfo.subtitle;
            guestInfo.getClass();
            return new GuestInfo(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof GuestInfo)) {
                return false;
            }
            GuestInfo guestInfo = (GuestInfo) obj;
            return Intrinsics.e(unknownFields(), guestInfo.unknownFields()) && Intrinsics.e(this.title, guestInfo.title) && Intrinsics.e(this.subtitle, guestInfo.subtitle);
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.subtitle.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "GuestInfo{", "}", null, 56);
        }

        public GuestInfo() {
            this(null, null, null, 7, null);
        }

        public GuestInfo(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.subtitle = str2;
        }
    }
}
