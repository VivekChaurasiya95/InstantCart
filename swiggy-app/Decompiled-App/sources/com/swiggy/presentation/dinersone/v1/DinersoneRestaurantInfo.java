package com.swiggy.presentation.dinersone.v1;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.dinersone.deals.v1.DineoutAggregatedOfferInfo;
import com.swiggy.dinersone.deals.v1.DineoutOfferPresentationInfoV2;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.MediaStyle;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.gandalf.widgets.v2.TextContainer;
import com.swiggy.gandalf.widgets.v2.VegClassifier;
import com.swiggy.presentation.food.v2.CreatorContent;
import com.swiggy.presentation.food.v2.RestaurantBadges;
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
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bS\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B¡\u0004\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\t\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\u001f\u0012\b\b\u0002\u0010\"\u001a\u00020\u001f\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\t\u0012\b\b\u0002\u0010&\u001a\u00020\u001f\u0012\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\b\b\u0002\u0010+\u001a\u00020*\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020/0\t\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\u000e\b\u0002\u00104\u001a\b\u0012\u0004\u0012\u0002030\t\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u00108\u001a\u000207\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\b\b\u0002\u0010;\u001a\u00020\u001f\u0012\u0014\b\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020=0<\u0012\b\b\u0002\u0010?\u001a\u00020\u0003\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@\u0012\b\b\u0002\u0010B\u001a\u00020\u0003\u0012\b\b\u0002\u0010C\u001a\u00020\u0003\u0012\b\b\u0002\u0010E\u001a\u00020D\u0012\b\b\u0002\u0010F\u001a\u00020\u001f\u0012\u000e\b\u0002\u0010G\u001a\b\u0012\u0004\u0012\u00020/0\t\u0012\b\b\u0002\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010L\u001a\u0004\bM\u0010NR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010L\u001a\u0004\bO\u0010NR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010L\u001a\u0004\bS\u0010NR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\bT\u0010NR\"\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010U\u0012\u0004\bX\u0010Y\u001a\u0004\bV\u0010WR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010Z\u001a\u0004\b[\u0010\\R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010]\u001a\u0004\b^\u0010_R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010`\u001a\u0004\ba\u0010bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010c\u001a\u0004\bd\u0010eR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010c\u001a\u0004\bf\u0010eR\u001a\u0010\u001e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010L\u001a\u0004\bg\u0010NR\u001a\u0010 \u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010h\u001a\u0004\b \u0010iR\u001a\u0010!\u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010h\u001a\u0004\b!\u0010iR\u001a\u0010\"\u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010h\u001a\u0004\bj\u0010iR\u001a\u0010#\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010L\u001a\u0004\bk\u0010NR\u001a\u0010&\u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010h\u001a\u0004\b&\u0010iR\u001c\u0010)\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010l\u001a\u0004\bm\u0010nR\u001a\u0010+\u001a\u00020*8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010o\u001a\u0004\bp\u0010qR\u001a\u0010,\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010L\u001a\u0004\br\u0010NR\u001c\u0010.\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010s\u001a\u0004\bt\u0010uR\u001c\u00102\u001a\u0004\u0018\u0001018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010v\u001a\u0004\bw\u0010xR\u001c\u00106\u001a\u0004\u0018\u0001058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010y\u001a\u0004\bz\u0010{R\u001a\u00108\u001a\u0002078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010|\u001a\u0004\b}\u0010~R\u001e\u0010:\u001a\u0004\u0018\u0001098\u0006X\u0087\u0004¢\u0006\u000e\n\u0004\b:\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010;\u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010h\u001a\u0004\b;\u0010iR\u001b\u0010?\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\r\n\u0004\b?\u0010L\u001a\u0005\b\u0082\u0001\u0010NR\u001f\u0010A\u001a\u0004\u0018\u00010@8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bA\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010B\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\r\n\u0004\bB\u0010L\u001a\u0005\b\u0086\u0001\u0010NR\u001b\u0010C\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\r\n\u0004\bC\u0010L\u001a\u0005\b\u0087\u0001\u0010NR\u001d\u0010E\u001a\u00020D8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bE\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010F\u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bF\u0010h\u001a\u0004\bF\u0010iR#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\n\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0011\u0010\u008b\u0001\u001a\u0006\b\u008e\u0001\u0010\u008d\u0001R#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0012\u0010\u008b\u0001\u001a\u0006\b\u008f\u0001\u0010\u008d\u0001R#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0016\u0010\u008b\u0001\u001a\u0006\b\u0090\u0001\u0010\u008d\u0001R*\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\t8\u0006X\u0087\u0004¢\u0006\u0016\n\u0005\b\u0018\u0010\u008b\u0001\u0012\u0005\b\u0092\u0001\u0010Y\u001a\u0006\b\u0091\u0001\u0010\u008d\u0001R#\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b%\u0010\u008b\u0001\u001a\u0006\b\u0093\u0001\u0010\u008d\u0001R#\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b'\u0010\u008b\u0001\u001a\u0006\b\u0094\u0001\u0010\u008d\u0001R#\u00100\u001a\b\u0012\u0004\u0012\u00020/0\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b0\u0010\u008b\u0001\u001a\u0006\b\u0095\u0001\u0010\u008d\u0001R#\u00104\u001a\b\u0012\u0004\u0012\u0002030\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b4\u0010\u008b\u0001\u001a\u0006\b\u0096\u0001\u0010\u008d\u0001R)\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020=0<8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b>\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R#\u0010G\u001a\b\u0012\u0004\u0012\u00020/0\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bG\u0010\u008b\u0001\u001a\u0006\b\u009a\u0001\u0010\u008d\u0001¨\u0006\u009b\u0001"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "name", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "rating", "cost_for_two", "", "cuisines", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY, "Lcom/swiggy/presentation/dinersone/v1/OfferInfo;", "offer_info", "Lcom/swiggy/presentation/dinersone/v1/Serviceability;", "serviceability", "Lcom/swiggy/gandalf/widgets/v2/Media;", "media_files", "highlights", "Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "location_info", "Lcom/swiggy/presentation/dinersone/v1/SlotDetail;", "slot_detail", "Lcom/swiggy/dinersone/deals/v1/DineoutAggregatedOfferInfo;", "aggregated_offer_infos", "Lcom/swiggy/presentation/dinersone/v1/OfferInfoV2;", "offer_info_v2", "Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfoV2;", "vendor_offer", "customer_offer", "phone_number", "", "is_reservation_accepted", "is_payment_accepted", "promoted", "ad_tracking_id", "Lcom/swiggy/presentation/food/v2/CreatorContent;", "creator_contents", "is_favourite", "restaurant_tags", "Lcom/swiggy/presentation/dinersone/v1/TicketListingInfo;", "ticket_listing_info", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;", "display_type", "display_area_name", "Lcom/swiggy/gandalf/widgets/v2/MediaStyle;", "media_style", "Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "ribbon", "Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "badges", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlightsV2;", "vendor_highlights", "Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;", "offer_info_v3", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "veg_classifier", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "is_non_participating_restaurant", "", "Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "text_container_map", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/presentation/dinersone/v1/DigitalMenu;", "digital_menu", "social_comms", "marker_comms", "", "parent_id", "is_scan_to_pay_accepted", "ribbon_v2", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Rating;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/OfferInfo;Lcom/swiggy/presentation/dinersone/v1/Serviceability;Ljava/util/List;Ljava/util/List;Lcom/swiggy/presentation/dinersone/v1/LocationInfo;Ljava/util/List;Ljava/util/List;Lcom/swiggy/presentation/dinersone/v1/OfferInfoV2;Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfoV2;Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfoV2;Ljava/lang/String;ZZZLjava/lang/String;Ljava/util/List;ZLjava/util/List;Lcom/swiggy/presentation/dinersone/v1/TicketListingInfo;Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/MediaStyle;Ljava/util/List;Lcom/swiggy/presentation/food/v2/RestaurantBadges;Ljava/util/List;Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;Lcom/swiggy/gandalf/widgets/v2/VegClassifier;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;ZLjava/util/Map;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/DigitalMenu;Ljava/lang/String;Ljava/lang/String;JZLjava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "getRating", "()Lcom/swiggy/gandalf/widgets/v2/Rating;", "getCost_for_two", "getLocality", "Lcom/swiggy/presentation/dinersone/v1/OfferInfo;", "getOffer_info", "()Lcom/swiggy/presentation/dinersone/v1/OfferInfo;", "getOffer_info$annotations", "()V", "Lcom/swiggy/presentation/dinersone/v1/Serviceability;", "getServiceability", "()Lcom/swiggy/presentation/dinersone/v1/Serviceability;", "Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "getLocation_info", "()Lcom/swiggy/presentation/dinersone/v1/LocationInfo;", "Lcom/swiggy/presentation/dinersone/v1/OfferInfoV2;", "getOffer_info_v2", "()Lcom/swiggy/presentation/dinersone/v1/OfferInfoV2;", "Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfoV2;", "getVendor_offer", "()Lcom/swiggy/dinersone/deals/v1/DineoutOfferPresentationInfoV2;", "getCustomer_offer", "getPhone_number", "Z", "()Z", "getPromoted", "getAd_tracking_id", "Lcom/swiggy/presentation/dinersone/v1/TicketListingInfo;", "getTicket_listing_info", "()Lcom/swiggy/presentation/dinersone/v1/TicketListingInfo;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;", "getDisplay_type", "()Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;", "getDisplay_area_name", "Lcom/swiggy/gandalf/widgets/v2/MediaStyle;", "getMedia_style", "()Lcom/swiggy/gandalf/widgets/v2/MediaStyle;", "Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "getBadges", "()Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;", "getOffer_info_v3", "()Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "getVeg_classifier", "()Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getDescription", "Lcom/swiggy/presentation/dinersone/v1/DigitalMenu;", "getDigital_menu", "()Lcom/swiggy/presentation/dinersone/v1/DigitalMenu;", "getSocial_comms", "getMarker_comms", "J", "getParent_id", "()J", "Ljava/util/List;", "getCuisines", "()Ljava/util/List;", "getMedia_files", "getHighlights", "getSlot_detail", "getAggregated_offer_infos", "getAggregated_offer_infos$annotations", "getCreator_contents", "getRestaurant_tags", "getRibbon", "getVendor_highlights", "Ljava/util/Map;", "getText_container_map", "()Ljava/util/Map;", "getRibbon_v2", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DinersoneRestaurantInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DinersoneRestaurantInfo> ADAPTER = new n0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DinersoneRestaurantInfo.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = 34)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adTrackingId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String ad_tracking_id;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.DineoutAggregatedOfferInfo#ADAPTER", jsonName = "aggregatedOfferInfos", label = WireField.Label.REPEATED, schemaIndex = 12, tag = 13)
    @NotNull
    private final List<DineoutAggregatedOfferInfo> aggregated_offer_infos;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantBadges#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
    private final RestaurantBadges badges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "costForTwo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String cost_for_two;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CreatorContent#ADAPTER", jsonName = "creatorContents", label = WireField.Label.REPEATED, schemaIndex = 21, tag = 22)
    @NotNull
    private final List<CreatorContent> creator_contents;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<String> cuisines;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.DineoutOfferPresentationInfoV2#ADAPTER", jsonName = "customerOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final DineoutOfferPresentationInfoV2 customer_offer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 36, tag = 37)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DigitalMenu#ADAPTER", jsonName = "digitalMenu", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 37, tag = 38)
    private final DigitalMenu digital_menu;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayAreaName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    @NotNull
    private final String display_area_name;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.RestaurantDisplayType#ADAPTER", jsonName = "displayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
    @NotNull
    private final RestaurantDisplayType display_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 9, tag = 10)
    @NotNull
    private final List<String> highlights;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFavourite", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    private final boolean is_favourite;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isNonParticipatingRestaurant", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 34, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
    private final boolean is_non_participating_restaurant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isPaymentAccepted", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final boolean is_payment_accepted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isReservationAccepted", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final boolean is_reservation_accepted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isScanToPayAccepted", label = WireField.Label.OMIT_IDENTITY, schemaIndex = RequestError.NO_DEV_KEY, tag = 42)
    private final boolean is_scan_to_pay_accepted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String locality;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LocationInfo#ADAPTER", jsonName = "locationInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final LocationInfo location_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "markerComms", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 39, tag = 40)
    @NotNull
    private final String marker_comms;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", jsonName = "mediaFiles", label = WireField.Label.REPEATED, schemaIndex = 8, tag = 9)
    @NotNull
    private final List<Media> media_files;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaStyle#ADAPTER", jsonName = "mediaStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
    private final MediaStyle media_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OfferInfo#ADAPTER", jsonName = "offerInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final OfferInfo offer_info;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OfferInfoV2#ADAPTER", jsonName = "offerInfoV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final OfferInfoV2 offer_info_v2;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OfferInfoV3#ADAPTER", jsonName = "offerInfoV3", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 32)
    private final OfferInfoV3 offer_info_v3;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "parentId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 40, tag = RequestError.NO_DEV_KEY)
    private final long parent_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "phoneNumber", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String phone_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final boolean promoted;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Rating#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Rating rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "restaurantTags", label = WireField.Label.REPEATED, schemaIndex = 23, tag = 24)
    @NotNull
    private final List<String> restaurant_tags;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Ribbon#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 28, tag = 29)
    @NotNull
    private final List<Ribbon> ribbon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Ribbon#ADAPTER", jsonName = "ribbonV2", label = WireField.Label.REPEATED, schemaIndex = 42, tag = 43)
    @NotNull
    private final List<Ribbon> ribbon_v2;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Serviceability#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Serviceability serviceability;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.SlotDetail#ADAPTER", jsonName = "slotDetail", label = WireField.Label.REPEATED, schemaIndex = 11, tag = 12)
    @NotNull
    private final List<SlotDetail> slot_detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "socialComms", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 38, tag = 39)
    @NotNull
    private final String social_comms;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextContainer#ADAPTER", jsonName = "textContainerMap", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 36)
    @NotNull
    private final Map<String, TextContainer> text_container_map;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TicketListingInfo#ADAPTER", jsonName = "ticketListingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    private final TicketListingInfo ticket_listing_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VegClassifier#ADAPTER", jsonName = "vegClassifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 32, tag = 33)
    @NotNull
    private final VegClassifier veg_classifier;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.RestaurantHighlightsV2#ADAPTER", jsonName = "vendorHighlights", label = WireField.Label.REPEATED, schemaIndex = 30, tag = 31)
    @NotNull
    private final List<RestaurantHighlightsV2> vendor_highlights;

    @WireField(adapter = "com.swiggy.dinersone.deals.v1.DineoutOfferPresentationInfoV2#ADAPTER", jsonName = "vendorOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final DineoutOfferPresentationInfoV2 vendor_offer;

    /* JADX WARN: Illegal instructions before constructor call */
    public DinersoneRestaurantInfo(String str, String str2, Rating rating, String str3, List list, String str4, OfferInfo offerInfo, Serviceability serviceability, List list2, List list3, LocationInfo locationInfo, List list4, List list5, OfferInfoV2 offerInfoV2, DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2, DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV3, String str5, boolean z, boolean z2, boolean z3, String str6, List list6, boolean z4, List list7, TicketListingInfo ticketListingInfo, RestaurantDisplayType restaurantDisplayType, String str7, MediaStyle mediaStyle, List list8, RestaurantBadges restaurantBadges, List list9, OfferInfoV3 offerInfoV3, VegClassifier vegClassifier, ImageInfoLayoutCard.Accessibility accessibility, boolean z5, Map map, String str8, DigitalMenu digitalMenu, String str9, String str10, long j2, boolean z6, List list10, ByteString byteString, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        String str11 = (i2 & 1) != 0 ? "" : str;
        this(str11, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : rating, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? null : offerInfo, (i2 & 128) != 0 ? null : serviceability, (i2 & 256) != 0 ? EmptyList.f87280a : list2, (i2 & 512) != 0 ? EmptyList.f87280a : list3, (i2 & 1024) != 0 ? null : locationInfo, (i2 & Barcode.FORMAT_PDF417) != 0 ? EmptyList.f87280a : list4, (i2 & 4096) != 0 ? EmptyList.f87280a : list5, (i2 & 8192) != 0 ? null : offerInfoV2, (i2 & 16384) != 0 ? null : dineoutOfferPresentationInfoV2, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : dineoutOfferPresentationInfoV3, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str5, (i2 & 131072) != 0 ? false : z, (i2 & 262144) != 0 ? false : z2, (i2 & 524288) != 0 ? false : z3, (i2 & 1048576) != 0 ? "" : str6, (i2 & 2097152) != 0 ? EmptyList.f87280a : list6, (i2 & 4194304) != 0 ? false : z4, (i2 & 8388608) != 0 ? EmptyList.f87280a : list7, (i2 & 16777216) != 0 ? null : ticketListingInfo, (i2 & 33554432) != 0 ? RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE : restaurantDisplayType, (i2 & 67108864) != 0 ? "" : str7, (i2 & 134217728) != 0 ? null : mediaStyle, (i2 & 268435456) != 0 ? EmptyList.f87280a : list8, (i2 & 536870912) != 0 ? null : restaurantBadges, (i2 & 1073741824) != 0 ? EmptyList.f87280a : list9, (i2 & Integer.MIN_VALUE) != 0 ? null : offerInfoV3, (i3 & 1) != 0 ? VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE : vegClassifier, (i3 & 2) != 0 ? null : accessibility, (i3 & 4) != 0 ? false : z5, (i3 & 8) != 0 ? kotlin.collections.p0.c() : map, (i3 & 16) != 0 ? "" : str8, (i3 & 32) != 0 ? null : digitalMenu, (i3 & 64) != 0 ? "" : str9, (i3 & 128) == 0 ? str10 : "", (i3 & 256) != 0 ? 0L : j2, (i3 & 512) == 0 ? z6 : false, (i3 & 1024) != 0 ? EmptyList.f87280a : list10, (i3 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static DinersoneRestaurantInfo a(DinersoneRestaurantInfo dinersoneRestaurantInfo, Rating rating, OfferInfo offerInfo, Serviceability serviceability, List list, LocationInfo locationInfo, List list2, List list3, OfferInfoV2 offerInfoV2, DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2, DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV3, List list4, TicketListingInfo ticketListingInfo, MediaStyle mediaStyle, List list5, RestaurantBadges restaurantBadges, List list6, OfferInfoV3 offerInfoV3, ImageInfoLayoutCard.Accessibility accessibility, Map map, DigitalMenu digitalMenu, List list7, ByteString byteString) {
        String str = dinersoneRestaurantInfo.id;
        String str2 = dinersoneRestaurantInfo.name;
        String str3 = dinersoneRestaurantInfo.cost_for_two;
        List<String> list8 = dinersoneRestaurantInfo.cuisines;
        String str4 = dinersoneRestaurantInfo.locality;
        List<String> list9 = dinersoneRestaurantInfo.highlights;
        String str5 = dinersoneRestaurantInfo.phone_number;
        boolean z = dinersoneRestaurantInfo.is_reservation_accepted;
        boolean z2 = dinersoneRestaurantInfo.is_payment_accepted;
        boolean z3 = dinersoneRestaurantInfo.promoted;
        String str6 = dinersoneRestaurantInfo.ad_tracking_id;
        boolean z4 = dinersoneRestaurantInfo.is_favourite;
        List<String> list10 = dinersoneRestaurantInfo.restaurant_tags;
        RestaurantDisplayType restaurantDisplayType = dinersoneRestaurantInfo.display_type;
        String str7 = dinersoneRestaurantInfo.display_area_name;
        VegClassifier vegClassifier = dinersoneRestaurantInfo.veg_classifier;
        boolean z5 = dinersoneRestaurantInfo.is_non_participating_restaurant;
        String str8 = dinersoneRestaurantInfo.description;
        String str9 = dinersoneRestaurantInfo.social_comms;
        String str10 = dinersoneRestaurantInfo.marker_comms;
        long j2 = dinersoneRestaurantInfo.parent_id;
        boolean z6 = dinersoneRestaurantInfo.is_scan_to_pay_accepted;
        dinersoneRestaurantInfo.getClass();
        return new DinersoneRestaurantInfo(str, str2, rating, str3, list8, str4, offerInfo, serviceability, list, list9, locationInfo, list2, list3, offerInfoV2, dineoutOfferPresentationInfoV2, dineoutOfferPresentationInfoV3, str5, z, z2, z3, str6, list4, z4, list10, ticketListingInfo, restaurantDisplayType, str7, mediaStyle, list5, restaurantBadges, list6, offerInfoV3, vegClassifier, accessibility, z5, map, str8, digitalMenu, str9, str10, j2, z6, list7, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getAggregated_offer_infos$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getOffer_info$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DinersoneRestaurantInfo)) {
            return false;
        }
        DinersoneRestaurantInfo dinersoneRestaurantInfo = (DinersoneRestaurantInfo) obj;
        return Intrinsics.e(unknownFields(), dinersoneRestaurantInfo.unknownFields()) && Intrinsics.e(this.id, dinersoneRestaurantInfo.id) && Intrinsics.e(this.name, dinersoneRestaurantInfo.name) && Intrinsics.e(this.rating, dinersoneRestaurantInfo.rating) && Intrinsics.e(this.cost_for_two, dinersoneRestaurantInfo.cost_for_two) && Intrinsics.e(this.cuisines, dinersoneRestaurantInfo.cuisines) && Intrinsics.e(this.locality, dinersoneRestaurantInfo.locality) && Intrinsics.e(this.offer_info, dinersoneRestaurantInfo.offer_info) && Intrinsics.e(this.serviceability, dinersoneRestaurantInfo.serviceability) && Intrinsics.e(this.media_files, dinersoneRestaurantInfo.media_files) && Intrinsics.e(this.highlights, dinersoneRestaurantInfo.highlights) && Intrinsics.e(this.location_info, dinersoneRestaurantInfo.location_info) && Intrinsics.e(this.slot_detail, dinersoneRestaurantInfo.slot_detail) && Intrinsics.e(this.aggregated_offer_infos, dinersoneRestaurantInfo.aggregated_offer_infos) && Intrinsics.e(this.offer_info_v2, dinersoneRestaurantInfo.offer_info_v2) && Intrinsics.e(this.vendor_offer, dinersoneRestaurantInfo.vendor_offer) && Intrinsics.e(this.customer_offer, dinersoneRestaurantInfo.customer_offer) && Intrinsics.e(this.phone_number, dinersoneRestaurantInfo.phone_number) && this.is_reservation_accepted == dinersoneRestaurantInfo.is_reservation_accepted && this.is_payment_accepted == dinersoneRestaurantInfo.is_payment_accepted && this.promoted == dinersoneRestaurantInfo.promoted && Intrinsics.e(this.ad_tracking_id, dinersoneRestaurantInfo.ad_tracking_id) && Intrinsics.e(this.creator_contents, dinersoneRestaurantInfo.creator_contents) && this.is_favourite == dinersoneRestaurantInfo.is_favourite && Intrinsics.e(this.restaurant_tags, dinersoneRestaurantInfo.restaurant_tags) && Intrinsics.e(this.ticket_listing_info, dinersoneRestaurantInfo.ticket_listing_info) && Intrinsics.e(this.display_type, dinersoneRestaurantInfo.display_type) && Intrinsics.e(this.display_area_name, dinersoneRestaurantInfo.display_area_name) && Intrinsics.e(this.media_style, dinersoneRestaurantInfo.media_style) && Intrinsics.e(this.ribbon, dinersoneRestaurantInfo.ribbon) && Intrinsics.e(this.badges, dinersoneRestaurantInfo.badges) && Intrinsics.e(this.vendor_highlights, dinersoneRestaurantInfo.vendor_highlights) && Intrinsics.e(this.offer_info_v3, dinersoneRestaurantInfo.offer_info_v3) && Intrinsics.e(this.veg_classifier, dinersoneRestaurantInfo.veg_classifier) && Intrinsics.e(this.accessibility, dinersoneRestaurantInfo.accessibility) && this.is_non_participating_restaurant == dinersoneRestaurantInfo.is_non_participating_restaurant && Intrinsics.e(this.text_container_map, dinersoneRestaurantInfo.text_container_map) && Intrinsics.e(this.description, dinersoneRestaurantInfo.description) && Intrinsics.e(this.digital_menu, dinersoneRestaurantInfo.digital_menu) && Intrinsics.e(this.social_comms, dinersoneRestaurantInfo.social_comms) && Intrinsics.e(this.marker_comms, dinersoneRestaurantInfo.marker_comms) && this.parent_id == dinersoneRestaurantInfo.parent_id && this.is_scan_to_pay_accepted == dinersoneRestaurantInfo.is_scan_to_pay_accepted && Intrinsics.e(this.ribbon_v2, dinersoneRestaurantInfo.ribbon_v2);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getAd_tracking_id() {
        return this.ad_tracking_id;
    }

    @NotNull
    public final List<DineoutAggregatedOfferInfo> getAggregated_offer_infos() {
        return this.aggregated_offer_infos;
    }

    public final RestaurantBadges getBadges() {
        return this.badges;
    }

    @NotNull
    public final String getCost_for_two() {
        return this.cost_for_two;
    }

    @NotNull
    public final List<CreatorContent> getCreator_contents() {
        return this.creator_contents;
    }

    @NotNull
    public final List<String> getCuisines() {
        return this.cuisines;
    }

    public final DineoutOfferPresentationInfoV2 getCustomer_offer() {
        return this.customer_offer;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final DigitalMenu getDigital_menu() {
        return this.digital_menu;
    }

    @NotNull
    public final String getDisplay_area_name() {
        return this.display_area_name;
    }

    @NotNull
    public final RestaurantDisplayType getDisplay_type() {
        return this.display_type;
    }

    @NotNull
    public final List<String> getHighlights() {
        return this.highlights;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getLocality() {
        return this.locality;
    }

    public final LocationInfo getLocation_info() {
        return this.location_info;
    }

    @NotNull
    public final String getMarker_comms() {
        return this.marker_comms;
    }

    @NotNull
    public final List<Media> getMedia_files() {
        return this.media_files;
    }

    public final MediaStyle getMedia_style() {
        return this.media_style;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final OfferInfo getOffer_info() {
        return this.offer_info;
    }

    public final OfferInfoV2 getOffer_info_v2() {
        return this.offer_info_v2;
    }

    public final OfferInfoV3 getOffer_info_v3() {
        return this.offer_info_v3;
    }

    public final long getParent_id() {
        return this.parent_id;
    }

    @NotNull
    public final String getPhone_number() {
        return this.phone_number;
    }

    public final boolean getPromoted() {
        return this.promoted;
    }

    public final Rating getRating() {
        return this.rating;
    }

    @NotNull
    public final List<String> getRestaurant_tags() {
        return this.restaurant_tags;
    }

    @NotNull
    public final List<Ribbon> getRibbon() {
        return this.ribbon;
    }

    @NotNull
    public final List<Ribbon> getRibbon_v2() {
        return this.ribbon_v2;
    }

    public final Serviceability getServiceability() {
        return this.serviceability;
    }

    @NotNull
    public final List<SlotDetail> getSlot_detail() {
        return this.slot_detail;
    }

    @NotNull
    public final String getSocial_comms() {
        return this.social_comms;
    }

    @NotNull
    public final Map<String, TextContainer> getText_container_map() {
        return this.text_container_map;
    }

    public final TicketListingInfo getTicket_listing_info() {
        return this.ticket_listing_info;
    }

    @NotNull
    public final VegClassifier getVeg_classifier() {
        return this.veg_classifier;
    }

    @NotNull
    public final List<RestaurantHighlightsV2> getVendor_highlights() {
        return this.vendor_highlights;
    }

    public final DineoutOfferPresentationInfoV2 getVendor_offer() {
        return this.vendor_offer;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name);
        Rating rating = this.rating;
        int iB2 = defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b((iB + (rating != null ? rating.hashCode() : 0)) * 37, 37, this.cost_for_two), 37, this.cuisines), 37, this.locality);
        OfferInfo offerInfo = this.offer_info;
        int iHashCode = (iB2 + (offerInfo != null ? offerInfo.hashCode() : 0)) * 37;
        Serviceability serviceability = this.serviceability;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode + (serviceability != null ? serviceability.hashCode() : 0)) * 37, 37, this.media_files), 37, this.highlights);
        LocationInfo locationInfo = this.location_info;
        int iD2 = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iD + (locationInfo != null ? locationInfo.hashCode() : 0)) * 37, 37, this.slot_detail), 37, this.aggregated_offer_infos);
        OfferInfoV2 offerInfoV2 = this.offer_info_v2;
        int iHashCode2 = (iD2 + (offerInfoV2 != null ? offerInfoV2.hashCode() : 0)) * 37;
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2 = this.vendor_offer;
        int iHashCode3 = (iHashCode2 + (dineoutOfferPresentationInfoV2 != null ? dineoutOfferPresentationInfoV2.hashCode() : 0)) * 37;
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV3 = this.customer_offer;
        int iD3 = androidx.camera.camera2.internal.l.d(defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.b((iHashCode3 + (dineoutOfferPresentationInfoV3 != null ? dineoutOfferPresentationInfoV3.hashCode() : 0)) * 37, 37, this.phone_number), 37, this.is_reservation_accepted), 37, this.is_payment_accepted), 37, this.promoted), 37, this.ad_tracking_id), 37, this.creator_contents), 37, this.is_favourite), 37, this.restaurant_tags);
        TicketListingInfo ticketListingInfo = this.ticket_listing_info;
        int iB3 = defpackage.w.b((this.display_type.hashCode() + ((iD3 + (ticketListingInfo != null ? ticketListingInfo.hashCode() : 0)) * 37)) * 37, 37, this.display_area_name);
        MediaStyle mediaStyle = this.media_style;
        int iD4 = androidx.camera.camera2.internal.l.d((iB3 + (mediaStyle != null ? mediaStyle.hashCode() : 0)) * 37, 37, this.ribbon);
        RestaurantBadges restaurantBadges = this.badges;
        int iD5 = androidx.camera.camera2.internal.l.d((iD4 + (restaurantBadges != null ? restaurantBadges.hashCode() : 0)) * 37, 37, this.vendor_highlights);
        OfferInfoV3 offerInfoV3 = this.offer_info_v3;
        int iHashCode4 = (this.veg_classifier.hashCode() + ((iD5 + (offerInfoV3 != null ? offerInfoV3.hashCode() : 0)) * 37)) * 37;
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iB4 = defpackage.w.b(androidx.activity.a.d(this.text_container_map, defpackage.w.c((iHashCode4 + (accessibility != null ? accessibility.hashCode() : 0)) * 37, 37, this.is_non_participating_restaurant), 37), 37, this.description);
        DigitalMenu digitalMenu = this.digital_menu;
        int iHashCode5 = this.ribbon_v2.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b((iB4 + (digitalMenu != null ? digitalMenu.hashCode() : 0)) * 37, 37, this.social_comms), 37, this.marker_comms), 37, this.parent_id), 37, this.is_scan_to_pay_accepted);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    /* JADX INFO: renamed from: is_favourite, reason: from getter */
    public final boolean getIs_favourite() {
        return this.is_favourite;
    }

    /* JADX INFO: renamed from: is_non_participating_restaurant, reason: from getter */
    public final boolean getIs_non_participating_restaurant() {
        return this.is_non_participating_restaurant;
    }

    /* JADX INFO: renamed from: is_payment_accepted, reason: from getter */
    public final boolean getIs_payment_accepted() {
        return this.is_payment_accepted;
    }

    /* JADX INFO: renamed from: is_reservation_accepted, reason: from getter */
    public final boolean getIs_reservation_accepted() {
        return this.is_reservation_accepted;
    }

    /* JADX INFO: renamed from: is_scan_to_pay_accepted, reason: from getter */
    public final boolean getIs_scan_to_pay_accepted() {
        return this.is_scan_to_pay_accepted;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        Rating rating = this.rating;
        if (rating != null) {
            arrayList.add("rating=" + rating);
        }
        com.google.android.gms.internal.ads.a.v("cost_for_two=", Internal.sanitize(this.cost_for_two), arrayList);
        if (!this.cuisines.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("cuisines=", Internal.sanitize(this.cuisines), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("locality=", Internal.sanitize(this.locality), arrayList);
        OfferInfo offerInfo = this.offer_info;
        if (offerInfo != null) {
            arrayList.add("offer_info=" + offerInfo);
        }
        Serviceability serviceability = this.serviceability;
        if (serviceability != null) {
            arrayList.add("serviceability=" + serviceability);
        }
        if (!this.media_files.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("media_files=", arrayList, this.media_files);
        }
        if (!this.highlights.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("highlights=", Internal.sanitize(this.highlights), arrayList);
        }
        LocationInfo locationInfo = this.location_info;
        if (locationInfo != null) {
            arrayList.add("location_info=" + locationInfo);
        }
        if (!this.slot_detail.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("slot_detail=", arrayList, this.slot_detail);
        }
        if (!this.aggregated_offer_infos.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("aggregated_offer_infos=", arrayList, this.aggregated_offer_infos);
        }
        OfferInfoV2 offerInfoV2 = this.offer_info_v2;
        if (offerInfoV2 != null) {
            arrayList.add("offer_info_v2=" + offerInfoV2);
        }
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2 = this.vendor_offer;
        if (dineoutOfferPresentationInfoV2 != null) {
            arrayList.add("vendor_offer=" + dineoutOfferPresentationInfoV2);
        }
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV3 = this.customer_offer;
        if (dineoutOfferPresentationInfoV3 != null) {
            arrayList.add("customer_offer=" + dineoutOfferPresentationInfoV3);
        }
        com.google.android.gms.internal.ads.a.v("phone_number=", Internal.sanitize(this.phone_number), arrayList);
        com.appsflyer.internal.k.y("is_reservation_accepted=", arrayList, this.is_reservation_accepted);
        com.appsflyer.internal.k.y("is_payment_accepted=", arrayList, this.is_payment_accepted);
        com.appsflyer.internal.k.y("promoted=", arrayList, this.promoted);
        com.google.android.gms.internal.ads.a.v("ad_tracking_id=", Internal.sanitize(this.ad_tracking_id), arrayList);
        if (!this.creator_contents.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("creator_contents=", arrayList, this.creator_contents);
        }
        com.appsflyer.internal.k.y("is_favourite=", arrayList, this.is_favourite);
        if (!this.restaurant_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("restaurant_tags=", Internal.sanitize(this.restaurant_tags), arrayList);
        }
        TicketListingInfo ticketListingInfo = this.ticket_listing_info;
        if (ticketListingInfo != null) {
            arrayList.add("ticket_listing_info=" + ticketListingInfo);
        }
        arrayList.add("display_type=" + this.display_type);
        com.google.android.gms.internal.ads.a.v("display_area_name=", Internal.sanitize(this.display_area_name), arrayList);
        MediaStyle mediaStyle = this.media_style;
        if (mediaStyle != null) {
            arrayList.add("media_style=" + mediaStyle);
        }
        if (!this.ribbon.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("ribbon=", arrayList, this.ribbon);
        }
        RestaurantBadges restaurantBadges = this.badges;
        if (restaurantBadges != null) {
            arrayList.add("badges=" + restaurantBadges);
        }
        if (!this.vendor_highlights.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("vendor_highlights=", arrayList, this.vendor_highlights);
        }
        OfferInfoV3 offerInfoV3 = this.offer_info_v3;
        if (offerInfoV3 != null) {
            arrayList.add("offer_info_v3=" + offerInfoV3);
        }
        arrayList.add("veg_classifier=" + this.veg_classifier);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            com.swiggy.gandalf.widgets.v2.h.y("accessibility=", accessibility, arrayList);
        }
        com.appsflyer.internal.k.y("is_non_participating_restaurant=", arrayList, this.is_non_participating_restaurant);
        if (!this.text_container_map.isEmpty()) {
            com.swiggy.assure.v1.x0.A("text_container_map=", this.text_container_map, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        DigitalMenu digitalMenu = this.digital_menu;
        if (digitalMenu != null) {
            arrayList.add("digital_menu=" + digitalMenu);
        }
        com.google.android.gms.internal.ads.a.v("social_comms=", Internal.sanitize(this.social_comms), arrayList);
        com.google.android.gms.internal.ads.a.v("marker_comms=", Internal.sanitize(this.marker_comms), arrayList);
        com.google.android.gms.internal.ads.a.o(this.parent_id, "parent_id=", arrayList);
        com.appsflyer.internal.k.y("is_scan_to_pay_accepted=", arrayList, this.is_scan_to_pay_accepted);
        if (!this.ribbon_v2.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("ribbon_v2=", arrayList, this.ribbon_v2);
        }
        return CollectionsKt.b0(arrayList, ", ", "DinersoneRestaurantInfo{", "}", null, 56);
    }

    public DinersoneRestaurantInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, null, null, -1, 4095, null);
    }

    public DinersoneRestaurantInfo(@NotNull String str, @NotNull String str2, Rating rating, @NotNull String str3, @NotNull List<String> list, @NotNull String str4, OfferInfo offerInfo, Serviceability serviceability, @NotNull List<Media> list2, @NotNull List<String> list3, LocationInfo locationInfo, @NotNull List<SlotDetail> list4, @NotNull List<DineoutAggregatedOfferInfo> list5, OfferInfoV2 offerInfoV2, DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2, DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV3, @NotNull String str5, boolean z, boolean z2, boolean z3, @NotNull String str6, @NotNull List<CreatorContent> list6, boolean z4, @NotNull List<String> list7, TicketListingInfo ticketListingInfo, @NotNull RestaurantDisplayType restaurantDisplayType, @NotNull String str7, MediaStyle mediaStyle, @NotNull List<Ribbon> list8, RestaurantBadges restaurantBadges, @NotNull List<RestaurantHighlightsV2> list9, OfferInfoV3 offerInfoV3, @NotNull VegClassifier vegClassifier, ImageInfoLayoutCard.Accessibility accessibility, boolean z5, @NotNull Map<String, TextContainer> map, @NotNull String str8, DigitalMenu digitalMenu, @NotNull String str9, @NotNull String str10, long j2, boolean z6, @NotNull List<Ribbon> list10, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.rating = rating;
        this.cost_for_two = str3;
        this.locality = str4;
        this.offer_info = offerInfo;
        this.serviceability = serviceability;
        this.location_info = locationInfo;
        this.offer_info_v2 = offerInfoV2;
        this.vendor_offer = dineoutOfferPresentationInfoV2;
        this.customer_offer = dineoutOfferPresentationInfoV3;
        this.phone_number = str5;
        this.is_reservation_accepted = z;
        this.is_payment_accepted = z2;
        this.promoted = z3;
        this.ad_tracking_id = str6;
        this.is_favourite = z4;
        this.ticket_listing_info = ticketListingInfo;
        this.display_type = restaurantDisplayType;
        this.display_area_name = str7;
        this.media_style = mediaStyle;
        this.badges = restaurantBadges;
        this.offer_info_v3 = offerInfoV3;
        this.veg_classifier = vegClassifier;
        this.accessibility = accessibility;
        this.is_non_participating_restaurant = z5;
        this.description = str8;
        this.digital_menu = digitalMenu;
        this.social_comms = str9;
        this.marker_comms = str10;
        this.parent_id = j2;
        this.is_scan_to_pay_accepted = z6;
        this.cuisines = Internal.immutableCopyOf("cuisines", list);
        this.media_files = Internal.immutableCopyOf("media_files", list2);
        this.highlights = Internal.immutableCopyOf("highlights", list3);
        this.slot_detail = Internal.immutableCopyOf("slot_detail", list4);
        this.aggregated_offer_infos = Internal.immutableCopyOf("aggregated_offer_infos", list5);
        this.creator_contents = Internal.immutableCopyOf("creator_contents", list6);
        this.restaurant_tags = Internal.immutableCopyOf("restaurant_tags", list7);
        this.ribbon = Internal.immutableCopyOf("ribbon", list8);
        this.vendor_highlights = Internal.immutableCopyOf("vendor_highlights", list9);
        this.text_container_map = Internal.immutableCopyOf("text_container_map", map);
        this.ribbon_v2 = Internal.immutableCopyOf("ribbon_v2", list10);
    }
}
