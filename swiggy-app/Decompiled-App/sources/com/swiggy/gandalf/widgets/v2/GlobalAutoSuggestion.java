package com.swiggy.gandalf.widgets.v2;

import com.appsflyer.attribution.RequestError;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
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
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bT\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0097\u0001\u0098\u0001B\u0099\u0004\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0005\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0005\u0012\b\b\u0002\u0010#\u001a\u00020\u0005\u0012\b\b\u0002\u0010$\u001a\u00020 \u0012\b\b\u0002\u0010%\u001a\u00020\u0005\u0012\b\b\u0002\u0010'\u001a\u00020&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\b\b\u0002\u0010+\u001a\u00020*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u00000\u001a\u0012\b\b\u0002\u00101\u001a\u00020\u0005\u0012\b\b\u0002\u00102\u001a\u00020\u0005\u0012\b\b\u0002\u00103\u001a\u00020\u0005\u0012\b\b\u0002\u00104\u001a\u00020\u0005\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u00109\u001a\u00020\u0005\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\b\b\u0002\u0010<\u001a\u00020\u0014\u0012\b\b\u0002\u0010=\u001a\u00020\u0005\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\u000e\b\u0002\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u001a\u0012\b\b\u0002\u0010B\u001a\u00020\u0005\u0012\b\b\u0002\u0010C\u001a\u00020\u0005\u0012\b\b\u0002\u0010D\u001a\u00020\u0005\u0012\b\b\u0002\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010L\u001a\u0004\bM\u0010NR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010L\u001a\u0004\bO\u0010NR\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010L\u001a\u0004\bP\u0010NR\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010L\u001a\u0004\bQ\u0010NR\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010L\u001a\u0004\bR\u0010NR\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\bS\u0010NR\u001a\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010L\u001a\u0004\bT\u0010NR\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010L\u001a\u0004\bU\u0010NR\u001a\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010L\u001a\u0004\bV\u0010NR\u001a\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010L\u001a\u0004\bW\u0010NR\u001a\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010L\u001a\u0004\bX\u0010NR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010Y\u001a\u0004\bZ\u0010[R\u001a\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010L\u001a\u0004\b\\\u0010NR\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010]\u001a\u0004\b\u0015\u0010^R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010_\u001a\u0004\b`\u0010aR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010b\u001a\u0004\bc\u0010dR\u001a\u0010\u001d\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010L\u001a\u0004\be\u0010NR\u001a\u0010\u001e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010L\u001a\u0004\bf\u0010NR\u001a\u0010\u001f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010L\u001a\u0004\bg\u0010NR\u001a\u0010!\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010h\u001a\u0004\bi\u0010jR\u001a\u0010\"\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010L\u001a\u0004\bk\u0010NR\u001a\u0010#\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010L\u001a\u0004\bl\u0010NR\u001a\u0010$\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010h\u001a\u0004\bm\u0010jR\u001a\u0010%\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010L\u001a\u0004\bn\u0010NR\u001a\u0010'\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010o\u001a\u0004\bp\u0010qR\u001c\u0010)\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010r\u001a\u0004\bs\u0010tR\u001a\u0010+\u001a\u00020*8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010u\u001a\u0004\bv\u0010wR\u001c\u0010-\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010x\u001a\u0004\by\u0010zR\u001c\u0010/\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010{\u001a\u0004\b|\u0010}R\u001a\u00101\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010L\u001a\u0004\b~\u0010NR\u001a\u00102\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010L\u001a\u0004\b\u007f\u0010NR\u001b\u00103\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\r\n\u0004\b3\u0010L\u001a\u0005\b\u0080\u0001\u0010NR\u001b\u00104\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\r\n\u0004\b4\u0010L\u001a\u0005\b\u0081\u0001\u0010NR\u001d\u00105\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\r\n\u0004\b5\u0010Y\u001a\u0005\b\u0082\u0001\u0010[R\u001d\u00106\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\r\n\u0004\b6\u0010Y\u001a\u0005\b\u0083\u0001\u0010[R\u001f\u00108\u001a\u0004\u0018\u0001078\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b8\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001b\u00109\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\r\n\u0004\b9\u0010L\u001a\u0005\b\u0087\u0001\u0010NR\u001f\u0010;\u001a\u0004\u0018\u00010:8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b;\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010<\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010]\u001a\u0004\b<\u0010^R\u001b\u0010=\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\r\n\u0004\b=\u0010L\u001a\u0005\b\u008b\u0001\u0010NR\u001f\u0010?\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b?\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001b\u0010B\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\r\n\u0004\bB\u0010L\u001a\u0005\b\u008f\u0001\u0010NR\u001b\u0010C\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\r\n\u0004\bC\u0010L\u001a\u0005\b\u0090\u0001\u0010NR\u001b\u0010D\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\r\n\u0004\bD\u0010L\u001a\u0005\b\u0091\u0001\u0010NR#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001c\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R#\u00100\u001a\b\u0012\u0004\u0012\u00020\u00000\u001a8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b0\u0010\u0092\u0001\u001a\u0006\b\u0095\u0001\u0010\u0094\u0001R#\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u001a8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\bA\u0010\u0092\u0001\u001a\u0006\b\u0096\u0001\u0010\u0094\u0001¨\u0006\u0099\u0001"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "suggestion_type", "", "sub_category", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "highlighted_text", "highlight_pre_string", "highlight_post_string", "price", FirebaseAnalytics.Param.DISCOUNT, "cloudinary_id", FirebaseAnalytics.Param.LOCATION, "rating", "additional_info", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", FeeDetail.FEE_TYPE_LONG_DISTANCE, "", "is_disabled", "Lcom/swiggy/gandalf/widgets/v2/Orderability;", "orderability", "Lcom/swiggy/gandalf/widgets/v2/OrderabilityCommunication;", "orderxability_communication", "", "Lcom/swiggy/gandalf/widgets/v2/Offer;", "offers", "sub_category_color", "category", "category_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "category_font", CollectionLinkProcessor.QUERY_PARAM_REST_ID, "ratings_count", "sub_category_font", "leading_image_id", "Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon;", "sub_category_icon", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "gradient", "", "corner_radius", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "container_padding", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "nested_suggestions", "variant_type", "background_color", "intent_text", "plan_type", "secondary_cta", "tertiary_cta", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "subtext", "entity_id", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$InlineWidgets;", "inline_widgets", CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, "ad_tracking_id", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge;", "badges", "special_highlight_pre_string", "special_highlight_post_string", "special_highlight_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/SuggestionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Orderability;Lcom/swiggy/gandalf/widgets/v2/OrderabilityCommunication;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon;Lcom/swiggy/gandalf/widgets/v2/GradientStyle;ILcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$InlineWidgets;ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "getSuggestion_type", "()Lcom/swiggy/gandalf/widgets/v2/SuggestionType;", "Ljava/lang/String;", "getSub_category", "()Ljava/lang/String;", "getText", "getHighlighted_text", "getHighlight_pre_string", "getHighlight_post_string", "getPrice", "getDiscount", "getCloudinary_id", "getLocation", "getRating", "getAdditional_info", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getDistance", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Orderability;", "getOrderability", "()Lcom/swiggy/gandalf/widgets/v2/Orderability;", "Lcom/swiggy/gandalf/widgets/v2/OrderabilityCommunication;", "getOrderxability_communication", "()Lcom/swiggy/gandalf/widgets/v2/OrderabilityCommunication;", "getSub_category_color", "getCategory", "getCategory_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getCategory_font", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getRestaurant_id", "getRatings_count", "getSub_category_font", "getLeading_image_id", "Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon;", "getSub_category_icon", "()Lcom/swiggy/gandalf/widgets/v2/SubCategoryIcon;", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "I", "getCorner_radius", "()I", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getContainer_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getVariant_type", "getBackground_color", "getIntent_text", "getPlan_type", "getSecondary_cta", "getTertiary_cta", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtext", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getEntity_id", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$InlineWidgets;", "getInline_widgets", "()Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$InlineWidgets;", "getAd_tracking_id", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getSpecial_highlight_pre_string", "getSpecial_highlight_post_string", "getSpecial_highlight_color", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "getNested_suggestions", "getBadges", "InlineWidgets", "Badge", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GlobalAutoSuggestion extends Message {

    @NotNull
    public static final ProtoAdapter<GlobalAutoSuggestion> ADAPTER = new a9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GlobalAutoSuggestion.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GlobalAutoSuggestion", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/global_auto_suggestion.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adTrackingId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 42, tag = 43)
    @NotNull
    private final String ad_tracking_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "additionalInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String additional_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 30, tag = 31)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = 34)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion$Badge#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 44, tag = 45)
    @NotNull
    private final List<Badge> badges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    @NotNull
    private final String category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "categoryColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String category_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "categoryFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    @NotNull
    private final FontName category_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "cloudinaryId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String cloudinary_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "containerPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
    private final Padding container_padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 43, tag = 44)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 29)
    private final int corner_radius;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String distance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 39, tag = 40)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
    private final GradientStyle gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPostString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String highlight_post_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPreString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String highlight_pre_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightedText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String highlighted_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion$InlineWidgets#ADAPTER", jsonName = "inlineWidgets", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 40, tag = RequestError.NO_DEV_KEY)
    private final InlineWidgets inline_widgets;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "intentText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 34, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
    @NotNull
    private final String intent_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isDisabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final boolean is_disabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isPromoted", label = WireField.Label.OMIT_IDENTITY, schemaIndex = RequestError.NO_DEV_KEY, tag = 42)
    private final boolean is_promoted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leadingImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
    @NotNull
    private final String leading_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String location;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion#ADAPTER", jsonName = "nestedSuggestions", label = WireField.Label.REPEATED, schemaIndex = 31, tag = 32)
    @NotNull
    private final List<GlobalAutoSuggestion> nested_suggestions;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Offer#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 17, tag = 18)
    @NotNull
    private final List<Offer> offers;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Orderability#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final Orderability orderability;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OrderabilityCommunication#ADAPTER", jsonName = "orderxabilityCommunication", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final OrderabilityCommunication orderxability_communication;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "planType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 36)
    @NotNull
    private final String plan_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingsCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    @NotNull
    private final String ratings_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    @NotNull
    private final String restaurant_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "secondaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 36, tag = 37)
    private final Cta secondary_cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "specialHighlightColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 47, tag = SkeinParameters.PARAM_TYPE_MESSAGE)
    @NotNull
    private final String special_highlight_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "specialHighlightPostString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 46, tag = 47)
    @NotNull
    private final String special_highlight_post_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "specialHighlightPreString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 45, tag = 46)
    @NotNull
    private final String special_highlight_pre_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String sub_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subCategoryColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String sub_category_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "subCategoryFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    @NotNull
    private final FontName sub_category_font;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SubCategoryIcon#ADAPTER", jsonName = "subCategoryIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    @NotNull
    private final SubCategoryIcon sub_category_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 38, tag = 39)
    private final TextInfo subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuggestionType#ADAPTER", jsonName = "suggestionType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final SuggestionType suggestion_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "tertiaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 37, tag = 38)
    private final Cta tertiary_cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "variantType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 32, tag = 33)
    @NotNull
    private final String variant_type;

    /* JADX WARN: Illegal instructions before constructor call */
    public GlobalAutoSuggestion(SuggestionType suggestionType, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Cta cta, String str12, boolean z, Orderability orderability, OrderabilityCommunication orderabilityCommunication, List list, String str13, String str14, String str15, FontName fontName, String str16, String str17, FontName fontName2, String str18, SubCategoryIcon subCategoryIcon, GradientStyle gradientStyle, int i2, Padding padding, Analytics analytics, List list2, String str19, String str20, String str21, String str22, Cta cta2, Cta cta3, TextInfo textInfo, String str23, InlineWidgets inlineWidgets, boolean z2, String str24, ContainerStyle containerStyle, List list3, String str25, String str26, String str27, ByteString byteString, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        SuggestionType suggestionType2 = (i3 & 1) != 0 ? SuggestionType.SUGGESTION_TYPE_INVALID.INSTANCE : suggestionType;
        this(suggestionType2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? "" : str5, (i3 & 64) != 0 ? "" : str6, (i3 & 128) != 0 ? "" : str7, (i3 & 256) != 0 ? "" : str8, (i3 & 512) != 0 ? "" : str9, (i3 & 1024) != 0 ? "" : str10, (i3 & Barcode.FORMAT_PDF417) != 0 ? "" : str11, (i3 & 4096) != 0 ? null : cta, (i3 & 8192) != 0 ? "" : str12, (i3 & 16384) != 0 ? false : z, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : orderability, (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : orderabilityCommunication, (i3 & 131072) != 0 ? EmptyList.f87280a : list, (i3 & 262144) != 0 ? "" : str13, (i3 & 524288) != 0 ? "" : str14, (i3 & 1048576) != 0 ? "" : str15, (i3 & 2097152) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i3 & 4194304) != 0 ? "" : str16, (i3 & 8388608) != 0 ? "" : str17, (i3 & 16777216) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i3 & 33554432) != 0 ? "" : str18, (i3 & 67108864) != 0 ? SubCategoryIcon.SUB_CATEGORY_ICON_INVALID.INSTANCE : subCategoryIcon, (i3 & 134217728) != 0 ? null : gradientStyle, (i3 & 268435456) != 0 ? 0 : i2, (i3 & 536870912) != 0 ? null : padding, (i3 & 1073741824) != 0 ? null : analytics, (i3 & Integer.MIN_VALUE) != 0 ? EmptyList.f87280a : list2, (i4 & 1) != 0 ? "" : str19, (i4 & 2) != 0 ? "" : str20, (i4 & 4) != 0 ? "" : str21, (i4 & 8) != 0 ? "" : str22, (i4 & 16) != 0 ? null : cta2, (i4 & 32) != 0 ? null : cta3, (i4 & 64) != 0 ? null : textInfo, (i4 & 128) != 0 ? "" : str23, (i4 & 256) != 0 ? null : inlineWidgets, (i4 & 512) == 0 ? z2 : false, (i4 & 1024) != 0 ? "" : str24, (i4 & Barcode.FORMAT_PDF417) == 0 ? containerStyle : null, (i4 & 4096) != 0 ? EmptyList.f87280a : list3, (i4 & 8192) != 0 ? "" : str25, (i4 & 16384) != 0 ? "" : str26, (i4 & MessageValidator.MAX_MESSAGE_LEN) == 0 ? str27 : "", (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ByteString.f88811d : byteString);
    }

    public static GlobalAutoSuggestion a(GlobalAutoSuggestion globalAutoSuggestion, Cta cta, Orderability orderability, OrderabilityCommunication orderabilityCommunication, List list, GradientStyle gradientStyle, Padding padding, Analytics analytics, List list2, Cta cta2, Cta cta3, TextInfo textInfo, InlineWidgets inlineWidgets, ContainerStyle containerStyle, List list3, ByteString byteString) {
        SuggestionType suggestionType = globalAutoSuggestion.suggestion_type;
        String str = globalAutoSuggestion.sub_category;
        String str2 = globalAutoSuggestion.text;
        String str3 = globalAutoSuggestion.highlighted_text;
        String str4 = globalAutoSuggestion.highlight_pre_string;
        String str5 = globalAutoSuggestion.highlight_post_string;
        String str6 = globalAutoSuggestion.price;
        String str7 = globalAutoSuggestion.discount;
        String str8 = globalAutoSuggestion.cloudinary_id;
        String str9 = globalAutoSuggestion.location;
        String str10 = globalAutoSuggestion.rating;
        String str11 = globalAutoSuggestion.additional_info;
        String str12 = globalAutoSuggestion.distance;
        boolean z = globalAutoSuggestion.is_disabled;
        String str13 = globalAutoSuggestion.sub_category_color;
        String str14 = globalAutoSuggestion.category;
        String str15 = globalAutoSuggestion.category_color;
        FontName fontName = globalAutoSuggestion.category_font;
        String str16 = globalAutoSuggestion.restaurant_id;
        String str17 = globalAutoSuggestion.ratings_count;
        FontName fontName2 = globalAutoSuggestion.sub_category_font;
        String str18 = globalAutoSuggestion.leading_image_id;
        SubCategoryIcon subCategoryIcon = globalAutoSuggestion.sub_category_icon;
        int i2 = globalAutoSuggestion.corner_radius;
        String str19 = globalAutoSuggestion.variant_type;
        String str20 = globalAutoSuggestion.background_color;
        String str21 = globalAutoSuggestion.intent_text;
        String str22 = globalAutoSuggestion.plan_type;
        String str23 = globalAutoSuggestion.entity_id;
        boolean z2 = globalAutoSuggestion.is_promoted;
        String str24 = globalAutoSuggestion.ad_tracking_id;
        String str25 = globalAutoSuggestion.special_highlight_pre_string;
        String str26 = globalAutoSuggestion.special_highlight_post_string;
        String str27 = globalAutoSuggestion.special_highlight_color;
        globalAutoSuggestion.getClass();
        return new GlobalAutoSuggestion(suggestionType, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, cta, str12, z, orderability, orderabilityCommunication, list, str13, str14, str15, fontName, str16, str17, fontName2, str18, subCategoryIcon, gradientStyle, i2, padding, analytics, list2, str19, str20, str21, str22, cta2, cta3, textInfo, str23, inlineWidgets, z2, str24, containerStyle, list3, str25, str26, str27, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GlobalAutoSuggestion)) {
            return false;
        }
        GlobalAutoSuggestion globalAutoSuggestion = (GlobalAutoSuggestion) obj;
        return Intrinsics.e(unknownFields(), globalAutoSuggestion.unknownFields()) && Intrinsics.e(this.suggestion_type, globalAutoSuggestion.suggestion_type) && Intrinsics.e(this.sub_category, globalAutoSuggestion.sub_category) && Intrinsics.e(this.text, globalAutoSuggestion.text) && Intrinsics.e(this.highlighted_text, globalAutoSuggestion.highlighted_text) && Intrinsics.e(this.highlight_pre_string, globalAutoSuggestion.highlight_pre_string) && Intrinsics.e(this.highlight_post_string, globalAutoSuggestion.highlight_post_string) && Intrinsics.e(this.price, globalAutoSuggestion.price) && Intrinsics.e(this.discount, globalAutoSuggestion.discount) && Intrinsics.e(this.cloudinary_id, globalAutoSuggestion.cloudinary_id) && Intrinsics.e(this.location, globalAutoSuggestion.location) && Intrinsics.e(this.rating, globalAutoSuggestion.rating) && Intrinsics.e(this.additional_info, globalAutoSuggestion.additional_info) && Intrinsics.e(this.cta, globalAutoSuggestion.cta) && Intrinsics.e(this.distance, globalAutoSuggestion.distance) && this.is_disabled == globalAutoSuggestion.is_disabled && Intrinsics.e(this.orderability, globalAutoSuggestion.orderability) && Intrinsics.e(this.orderxability_communication, globalAutoSuggestion.orderxability_communication) && Intrinsics.e(this.offers, globalAutoSuggestion.offers) && Intrinsics.e(this.sub_category_color, globalAutoSuggestion.sub_category_color) && Intrinsics.e(this.category, globalAutoSuggestion.category) && Intrinsics.e(this.category_color, globalAutoSuggestion.category_color) && Intrinsics.e(this.category_font, globalAutoSuggestion.category_font) && Intrinsics.e(this.restaurant_id, globalAutoSuggestion.restaurant_id) && Intrinsics.e(this.ratings_count, globalAutoSuggestion.ratings_count) && Intrinsics.e(this.sub_category_font, globalAutoSuggestion.sub_category_font) && Intrinsics.e(this.leading_image_id, globalAutoSuggestion.leading_image_id) && Intrinsics.e(this.sub_category_icon, globalAutoSuggestion.sub_category_icon) && Intrinsics.e(this.gradient, globalAutoSuggestion.gradient) && this.corner_radius == globalAutoSuggestion.corner_radius && Intrinsics.e(this.container_padding, globalAutoSuggestion.container_padding) && Intrinsics.e(this.analytics, globalAutoSuggestion.analytics) && Intrinsics.e(this.nested_suggestions, globalAutoSuggestion.nested_suggestions) && Intrinsics.e(this.variant_type, globalAutoSuggestion.variant_type) && Intrinsics.e(this.background_color, globalAutoSuggestion.background_color) && Intrinsics.e(this.intent_text, globalAutoSuggestion.intent_text) && Intrinsics.e(this.plan_type, globalAutoSuggestion.plan_type) && Intrinsics.e(this.secondary_cta, globalAutoSuggestion.secondary_cta) && Intrinsics.e(this.tertiary_cta, globalAutoSuggestion.tertiary_cta) && Intrinsics.e(this.subtext, globalAutoSuggestion.subtext) && Intrinsics.e(this.entity_id, globalAutoSuggestion.entity_id) && Intrinsics.e(this.inline_widgets, globalAutoSuggestion.inline_widgets) && this.is_promoted == globalAutoSuggestion.is_promoted && Intrinsics.e(this.ad_tracking_id, globalAutoSuggestion.ad_tracking_id) && Intrinsics.e(this.container_style, globalAutoSuggestion.container_style) && Intrinsics.e(this.badges, globalAutoSuggestion.badges) && Intrinsics.e(this.special_highlight_pre_string, globalAutoSuggestion.special_highlight_pre_string) && Intrinsics.e(this.special_highlight_post_string, globalAutoSuggestion.special_highlight_post_string) && Intrinsics.e(this.special_highlight_color, globalAutoSuggestion.special_highlight_color);
    }

    @NotNull
    public final String getAd_tracking_id() {
        return this.ad_tracking_id;
    }

    @NotNull
    public final String getAdditional_info() {
        return this.additional_info;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final List<Badge> getBadges() {
        return this.badges;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final String getCategory_color() {
        return this.category_color;
    }

    @NotNull
    public final FontName getCategory_font() {
        return this.category_font;
    }

    @NotNull
    public final String getCloudinary_id() {
        return this.cloudinary_id;
    }

    public final Padding getContainer_padding() {
        return this.container_padding;
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final int getCorner_radius() {
        return this.corner_radius;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getDiscount() {
        return this.discount;
    }

    @NotNull
    public final String getDistance() {
        return this.distance;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
    }

    public final GradientStyle getGradient() {
        return this.gradient;
    }

    @NotNull
    public final String getHighlight_post_string() {
        return this.highlight_post_string;
    }

    @NotNull
    public final String getHighlight_pre_string() {
        return this.highlight_pre_string;
    }

    @NotNull
    public final String getHighlighted_text() {
        return this.highlighted_text;
    }

    public final InlineWidgets getInline_widgets() {
        return this.inline_widgets;
    }

    @NotNull
    public final String getIntent_text() {
        return this.intent_text;
    }

    @NotNull
    public final String getLeading_image_id() {
        return this.leading_image_id;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final List<GlobalAutoSuggestion> getNested_suggestions() {
        return this.nested_suggestions;
    }

    @NotNull
    public final List<Offer> getOffers() {
        return this.offers;
    }

    public final Orderability getOrderability() {
        return this.orderability;
    }

    public final OrderabilityCommunication getOrderxability_communication() {
        return this.orderxability_communication;
    }

    @NotNull
    public final String getPlan_type() {
        return this.plan_type;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public final String getRating() {
        return this.rating;
    }

    @NotNull
    public final String getRatings_count() {
        return this.ratings_count;
    }

    @NotNull
    public final String getRestaurant_id() {
        return this.restaurant_id;
    }

    public final Cta getSecondary_cta() {
        return this.secondary_cta;
    }

    @NotNull
    public final String getSpecial_highlight_color() {
        return this.special_highlight_color;
    }

    @NotNull
    public final String getSpecial_highlight_post_string() {
        return this.special_highlight_post_string;
    }

    @NotNull
    public final String getSpecial_highlight_pre_string() {
        return this.special_highlight_pre_string;
    }

    @NotNull
    public final String getSub_category() {
        return this.sub_category;
    }

    @NotNull
    public final String getSub_category_color() {
        return this.sub_category_color;
    }

    @NotNull
    public final FontName getSub_category_font() {
        return this.sub_category_font;
    }

    @NotNull
    public final SubCategoryIcon getSub_category_icon() {
        return this.sub_category_icon;
    }

    public final TextInfo getSubtext() {
        return this.subtext;
    }

    @NotNull
    public final SuggestionType getSuggestion_type() {
        return this.suggestion_type;
    }

    public final Cta getTertiary_cta() {
        return this.tertiary_cta;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getVariant_type() {
        return this.variant_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.suggestion_type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.sub_category), 37, this.text), 37, this.highlighted_text), 37, this.highlight_pre_string), 37, this.highlight_post_string), 37, this.price), 37, this.discount), 37, this.cloudinary_id), 37, this.location), 37, this.rating), 37, this.additional_info);
        Cta cta = this.cta;
        int iC = defpackage.w.c(defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.distance), 37, this.is_disabled);
        Orderability orderability = this.orderability;
        int iHashCode = (iC + (orderability != null ? orderability.hashCode() : 0)) * 37;
        OrderabilityCommunication orderabilityCommunication = this.orderxability_communication;
        int iHashCode2 = (this.sub_category_icon.hashCode() + defpackage.w.b(com.swiggy.assure.v1.x0.a(this.sub_category_font, defpackage.w.b(defpackage.w.b(com.swiggy.assure.v1.x0.a(this.category_font, defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d((iHashCode + (orderabilityCommunication != null ? orderabilityCommunication.hashCode() : 0)) * 37, 37, this.offers), 37, this.sub_category_color), 37, this.category), 37, this.category_color), 37), 37, this.restaurant_id), 37, this.ratings_count), 37), 37, this.leading_image_id)) * 37;
        GradientStyle gradientStyle = this.gradient;
        int iB2 = androidx.camera.camera2.internal.l.b(this.corner_radius, (iHashCode2 + (gradientStyle != null ? gradientStyle.hashCode() : 0)) * 37, 37);
        Padding padding = this.container_padding;
        int iHashCode3 = (iB2 + (padding != null ? padding.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iB3 = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d((iHashCode3 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.nested_suggestions), 37, this.variant_type), 37, this.background_color), 37, this.intent_text), 37, this.plan_type);
        Cta cta2 = this.secondary_cta;
        int iHashCode4 = (iB3 + (cta2 != null ? cta2.hashCode() : 0)) * 37;
        Cta cta3 = this.tertiary_cta;
        int iHashCode5 = (iHashCode4 + (cta3 != null ? cta3.hashCode() : 0)) * 37;
        TextInfo textInfo = this.subtext;
        int iB4 = defpackage.w.b((iHashCode5 + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.entity_id);
        InlineWidgets inlineWidgets = this.inline_widgets;
        int iB5 = defpackage.w.b(defpackage.w.c((iB4 + (inlineWidgets != null ? inlineWidgets.hashCode() : 0)) * 37, 37, this.is_promoted), 37, this.ad_tracking_id);
        ContainerStyle containerStyle = this.container_style;
        int iHashCode6 = this.special_highlight_color.hashCode() + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d((iB5 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37, 37, this.badges), 37, this.special_highlight_pre_string), 37, this.special_highlight_post_string);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    /* JADX INFO: renamed from: is_disabled, reason: from getter */
    public final boolean getIs_disabled() {
        return this.is_disabled;
    }

    /* JADX INFO: renamed from: is_promoted, reason: from getter */
    public final boolean getIs_promoted() {
        return this.is_promoted;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("suggestion_type=" + this.suggestion_type);
        com.google.android.gms.internal.ads.a.v("sub_category=", Internal.sanitize(this.sub_category), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("highlighted_text=", Internal.sanitize(this.highlighted_text), arrayList);
        com.google.android.gms.internal.ads.a.v("highlight_pre_string=", Internal.sanitize(this.highlight_pre_string), arrayList);
        com.google.android.gms.internal.ads.a.v("highlight_post_string=", Internal.sanitize(this.highlight_post_string), arrayList);
        com.google.android.gms.internal.ads.a.v("price=", Internal.sanitize(this.price), arrayList);
        com.google.android.gms.internal.ads.a.v("discount=", Internal.sanitize(this.discount), arrayList);
        com.google.android.gms.internal.ads.a.v("cloudinary_id=", Internal.sanitize(this.cloudinary_id), arrayList);
        com.google.android.gms.internal.ads.a.v("location=", Internal.sanitize(this.location), arrayList);
        com.google.android.gms.internal.ads.a.v("rating=", Internal.sanitize(this.rating), arrayList);
        com.google.android.gms.internal.ads.a.v("additional_info=", Internal.sanitize(this.additional_info), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("distance=", Internal.sanitize(this.distance), arrayList);
        com.appsflyer.internal.k.y("is_disabled=", arrayList, this.is_disabled);
        Orderability orderability = this.orderability;
        if (orderability != null) {
            arrayList.add("orderability=" + orderability);
        }
        OrderabilityCommunication orderabilityCommunication = this.orderxability_communication;
        if (orderabilityCommunication != null) {
            arrayList.add("orderxability_communication=" + orderabilityCommunication);
        }
        if (!this.offers.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offers=", arrayList, this.offers);
        }
        com.google.android.gms.internal.ads.a.v("sub_category_color=", Internal.sanitize(this.sub_category_color), arrayList);
        com.google.android.gms.internal.ads.a.v("category=", Internal.sanitize(this.category), arrayList);
        com.google.android.gms.internal.ads.a.v("category_color=", Internal.sanitize(this.category_color), arrayList);
        com.google.android.gms.internal.ads.a.s("category_font=", this.category_font, arrayList);
        com.google.android.gms.internal.ads.a.v("restaurant_id=", Internal.sanitize(this.restaurant_id), arrayList);
        com.google.android.gms.internal.ads.a.v("ratings_count=", Internal.sanitize(this.ratings_count), arrayList);
        com.google.android.gms.internal.ads.a.s("sub_category_font=", this.sub_category_font, arrayList);
        com.google.android.gms.internal.ads.a.v("leading_image_id=", Internal.sanitize(this.leading_image_id), arrayList);
        arrayList.add("sub_category_icon=" + this.sub_category_icon);
        GradientStyle gradientStyle = this.gradient;
        if (gradientStyle != null) {
            arrayList.add("gradient=" + gradientStyle);
        }
        com.appsflyer.internal.k.q(this.corner_radius, "corner_radius=", arrayList);
        Padding padding = this.container_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("container_padding=", padding, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        if (!this.nested_suggestions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("nested_suggestions=", arrayList, this.nested_suggestions);
        }
        com.google.android.gms.internal.ads.a.v("variant_type=", Internal.sanitize(this.variant_type), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("intent_text=", Internal.sanitize(this.intent_text), arrayList);
        com.google.android.gms.internal.ads.a.v("plan_type=", Internal.sanitize(this.plan_type), arrayList);
        Cta cta2 = this.secondary_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("secondary_cta=", cta2, arrayList);
        }
        Cta cta3 = this.tertiary_cta;
        if (cta3 != null) {
            com.appsflyer.internal.k.u("tertiary_cta=", cta3, arrayList);
        }
        TextInfo textInfo = this.subtext;
        if (textInfo != null) {
            h.z("subtext=", textInfo, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        InlineWidgets inlineWidgets = this.inline_widgets;
        if (inlineWidgets != null) {
            arrayList.add("inline_widgets=" + inlineWidgets);
        }
        com.appsflyer.internal.k.y("is_promoted=", arrayList, this.is_promoted);
        com.google.android.gms.internal.ads.a.v("ad_tracking_id=", Internal.sanitize(this.ad_tracking_id), arrayList);
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        if (!this.badges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("badges=", arrayList, this.badges);
        }
        com.google.android.gms.internal.ads.a.v("special_highlight_pre_string=", Internal.sanitize(this.special_highlight_pre_string), arrayList);
        com.google.android.gms.internal.ads.a.v("special_highlight_post_string=", Internal.sanitize(this.special_highlight_post_string), arrayList);
        com.google.android.gms.internal.ads.a.v("special_highlight_color=", Internal.sanitize(this.special_highlight_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "GlobalAutoSuggestion{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType;", "type", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "background_color", "text_color", "icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType;", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getBackground_color", "getText_color", "getIcon", "BadgeType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Badge extends Message {

        @NotNull
        public static final ProtoAdapter<Badge> ADAPTER = new z8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Badge.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GlobalAutoSuggestion.Badge", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/global_auto_suggestion.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String text_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion$Badge$BadgeType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final BadgeType type;

        public /* synthetic */ Badge(BadgeType badgeType, String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? BadgeType.BADGE_TYPE_INVALID.INSTANCE : badgeType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static Badge a(Badge badge, ByteString byteString) {
            BadgeType badgeType = badge.type;
            String str = badge.text;
            String str2 = badge.background_color;
            String str3 = badge.text_color;
            String str4 = badge.icon;
            badge.getClass();
            return new Badge(badgeType, str, str2, str3, str4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) obj;
            return Intrinsics.e(unknownFields(), badge.unknownFields()) && Intrinsics.e(this.type, badge.type) && Intrinsics.e(this.text, badge.text) && Intrinsics.e(this.background_color, badge.background_color) && Intrinsics.e(this.text_color, badge.text_color) && Intrinsics.e(this.icon, badge.icon);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        @NotNull
        public final BadgeType getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.icon.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b((this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.text), 37, this.background_color), 37, this.text_color);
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
            arrayList.add("type=" + this.type);
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Badge{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BADGE_TYPE_INVALID", "BADGE_TYPE_AD", "BADGE_TYPE_OVERLAY", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType$BADGE_TYPE_AD;", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType$BADGE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType$BADGE_TYPE_OVERLAY;", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class BadgeType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<BadgeType> ADAPTER = new y8(kotlin.jvm.internal.q.a(BadgeType.class), Syntax.PROTO_3, BADGE_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26733a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType$BADGE_TYPE_AD;", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BADGE_TYPE_AD extends BadgeType {

                @NotNull
                public static final BADGE_TYPE_AD INSTANCE = new BADGE_TYPE_AD();

                private BADGE_TYPE_AD() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BADGE_TYPE_AD);
                }

                public final int hashCode() {
                    return 1597990267;
                }

                public final String toString() {
                    return "BADGE_TYPE_AD";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType$BADGE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BADGE_TYPE_INVALID extends BadgeType {

                @NotNull
                public static final BADGE_TYPE_INVALID INSTANCE = new BADGE_TYPE_INVALID();

                private BADGE_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BADGE_TYPE_INVALID);
                }

                public final int hashCode() {
                    return 949532543;
                }

                public final String toString() {
                    return "BADGE_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType$BADGE_TYPE_OVERLAY;", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class BADGE_TYPE_OVERLAY extends BadgeType {

                @NotNull
                public static final BADGE_TYPE_OVERLAY INSTANCE = new BADGE_TYPE_OVERLAY();

                private BADGE_TYPE_OVERLAY() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof BADGE_TYPE_OVERLAY);
                }

                public final int hashCode() {
                    return -2101540392;
                }

                public final String toString() {
                    return "BADGE_TYPE_OVERLAY";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$Badge$BadgeType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends BadgeType {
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

                @Override // com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion.Badge.BadgeType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26733a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private BadgeType(int i2) {
                this.f26733a = i2;
            }

            @NotNull
            public static final BadgeType fromValue(int i2) {
                if (i2 == 0) {
                    return BADGE_TYPE_INVALID.INSTANCE;
                }
                if (i2 != 1) {
                    return i2 != 2 ? new Unrecognized(i2) : BADGE_TYPE_OVERLAY.INSTANCE;
                }
                return BADGE_TYPE_AD.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26733a() {
                return this.f26733a;
            }

            public /* synthetic */ BadgeType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public Badge() {
            this(null, null, null, null, null, null, 63, null);
        }

        public Badge(@NotNull BadgeType badgeType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.type = badgeType;
            this.text = str;
            this.background_color = str2;
            this.text_color = str3;
            this.icon = str4;
        }
    }

    public GlobalAutoSuggestion() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, -1, 131071, null);
    }

    public GlobalAutoSuggestion(@NotNull SuggestionType suggestionType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, Cta cta, @NotNull String str12, boolean z, Orderability orderability, OrderabilityCommunication orderabilityCommunication, @NotNull List<Offer> list, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull FontName fontName, @NotNull String str16, @NotNull String str17, @NotNull FontName fontName2, @NotNull String str18, @NotNull SubCategoryIcon subCategoryIcon, GradientStyle gradientStyle, int i2, Padding padding, Analytics analytics, @NotNull List<GlobalAutoSuggestion> list2, @NotNull String str19, @NotNull String str20, @NotNull String str21, @NotNull String str22, Cta cta2, Cta cta3, TextInfo textInfo, @NotNull String str23, InlineWidgets inlineWidgets, boolean z2, @NotNull String str24, ContainerStyle containerStyle, @NotNull List<Badge> list3, @NotNull String str25, @NotNull String str26, @NotNull String str27, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.suggestion_type = suggestionType;
        this.sub_category = str;
        this.text = str2;
        this.highlighted_text = str3;
        this.highlight_pre_string = str4;
        this.highlight_post_string = str5;
        this.price = str6;
        this.discount = str7;
        this.cloudinary_id = str8;
        this.location = str9;
        this.rating = str10;
        this.additional_info = str11;
        this.cta = cta;
        this.distance = str12;
        this.is_disabled = z;
        this.orderability = orderability;
        this.orderxability_communication = orderabilityCommunication;
        this.sub_category_color = str13;
        this.category = str14;
        this.category_color = str15;
        this.category_font = fontName;
        this.restaurant_id = str16;
        this.ratings_count = str17;
        this.sub_category_font = fontName2;
        this.leading_image_id = str18;
        this.sub_category_icon = subCategoryIcon;
        this.gradient = gradientStyle;
        this.corner_radius = i2;
        this.container_padding = padding;
        this.analytics = analytics;
        this.variant_type = str19;
        this.background_color = str20;
        this.intent_text = str21;
        this.plan_type = str22;
        this.secondary_cta = cta2;
        this.tertiary_cta = cta3;
        this.subtext = textInfo;
        this.entity_id = str23;
        this.inline_widgets = inlineWidgets;
        this.is_promoted = z2;
        this.ad_tracking_id = str24;
        this.container_style = containerStyle;
        this.special_highlight_pre_string = str25;
        this.special_highlight_post_string = str26;
        this.special_highlight_color = str27;
        this.offers = Internal.immutableCopyOf("offers", list);
        this.nested_suggestions = Internal.immutableCopyOf("nested_suggestions", list2);
        this.badges = Internal.immutableCopyOf("badges", list3);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b(\u0010\u001a¨\u0006)"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion$InlineWidgets;", "Lcom/squareup/wire/Message;", "", "", "show_inline_widgets", "", "inline_widgets_link", "Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer;", "inline_suggestions", "show_separator", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation", "Lcom/swiggy/gandalf/widgets/v2/Container$Background;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "size", "lottie_url", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer;ZLcom/swiggy/gandalf/widgets/v2/AnimationConfig;Lcom/swiggy/gandalf/widgets/v2/Container$Background;Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;Ljava/lang/String;Lokio/ByteString;)V", "Z", "getShow_inline_widgets", "()Z", "Ljava/lang/String;", "getInline_widgets_link", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer;", "getInline_suggestions", "()Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer;", "getShow_separator", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lcom/swiggy/gandalf/widgets/v2/Container$Background;", "getBackground", "()Lcom/swiggy/gandalf/widgets/v2/Container$Background;", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "getSize", "()Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "getLottie_url", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class InlineWidgets extends Message {

        @NotNull
        public static final ProtoAdapter<InlineWidgets> ADAPTER = new b9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InlineWidgets.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GlobalAutoSuggestion.InlineWidgets", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/global_auto_suggestion.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final AnimationConfig animation;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$Background#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Container.Background background;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InlineSuggestionContainer#ADAPTER", jsonName = "inlineSuggestions", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final InlineSuggestionContainer inline_suggestions;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "inlineWidgetsLink", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String inline_widgets_link;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        @NotNull
        private final String lottie_url;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showInlineWidgets", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean show_inline_widgets;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showSeparator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final boolean show_separator;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$ContainerSize#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final Container.ContainerSize size;

        public /* synthetic */ InlineWidgets(boolean z, String str, InlineSuggestionContainer inlineSuggestionContainer, boolean z2, AnimationConfig animationConfig, Container.Background background, Container.ContainerSize containerSize, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : inlineSuggestionContainer, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? null : animationConfig, (i2 & 32) != 0 ? null : background, (i2 & 64) != 0 ? null : containerSize, (i2 & 128) != 0 ? "" : str2, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
        }

        public static InlineWidgets a(InlineWidgets inlineWidgets, InlineSuggestionContainer inlineSuggestionContainer, AnimationConfig animationConfig, Container.Background background, Container.ContainerSize containerSize, ByteString byteString) {
            boolean z = inlineWidgets.show_inline_widgets;
            String str = inlineWidgets.inline_widgets_link;
            boolean z2 = inlineWidgets.show_separator;
            String str2 = inlineWidgets.lottie_url;
            inlineWidgets.getClass();
            return new InlineWidgets(z, str, inlineSuggestionContainer, z2, animationConfig, background, containerSize, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof InlineWidgets)) {
                return false;
            }
            InlineWidgets inlineWidgets = (InlineWidgets) obj;
            return Intrinsics.e(unknownFields(), inlineWidgets.unknownFields()) && this.show_inline_widgets == inlineWidgets.show_inline_widgets && Intrinsics.e(this.inline_widgets_link, inlineWidgets.inline_widgets_link) && Intrinsics.e(this.inline_suggestions, inlineWidgets.inline_suggestions) && this.show_separator == inlineWidgets.show_separator && Intrinsics.e(this.animation, inlineWidgets.animation) && Intrinsics.e(this.background, inlineWidgets.background) && Intrinsics.e(this.size, inlineWidgets.size) && Intrinsics.e(this.lottie_url, inlineWidgets.lottie_url);
        }

        public final AnimationConfig getAnimation() {
            return this.animation;
        }

        public final Container.Background getBackground() {
            return this.background;
        }

        public final InlineSuggestionContainer getInline_suggestions() {
            return this.inline_suggestions;
        }

        @NotNull
        public final String getInline_widgets_link() {
            return this.inline_widgets_link;
        }

        @NotNull
        public final String getLottie_url() {
            return this.lottie_url;
        }

        public final boolean getShow_inline_widgets() {
            return this.show_inline_widgets;
        }

        public final boolean getShow_separator() {
            return this.show_separator;
        }

        public final Container.ContainerSize getSize() {
            return this.size;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.show_inline_widgets), 37, this.inline_widgets_link);
            InlineSuggestionContainer inlineSuggestionContainer = this.inline_suggestions;
            int iC = defpackage.w.c((iB + (inlineSuggestionContainer != null ? inlineSuggestionContainer.hashCode() : 0)) * 37, 37, this.show_separator);
            AnimationConfig animationConfig = this.animation;
            int iHashCode = (iC + (animationConfig != null ? animationConfig.hashCode() : 0)) * 37;
            Container.Background background = this.background;
            int iHashCode2 = (iHashCode + (background != null ? background.hashCode() : 0)) * 37;
            Container.ContainerSize containerSize = this.size;
            int iHashCode3 = this.lottie_url.hashCode() + ((iHashCode2 + (containerSize != null ? containerSize.hashCode() : 0)) * 37);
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
            com.appsflyer.internal.k.y("show_inline_widgets=", arrayList, this.show_inline_widgets);
            com.google.android.gms.internal.ads.a.v("inline_widgets_link=", Internal.sanitize(this.inline_widgets_link), arrayList);
            InlineSuggestionContainer inlineSuggestionContainer = this.inline_suggestions;
            if (inlineSuggestionContainer != null) {
                arrayList.add("inline_suggestions=" + inlineSuggestionContainer);
            }
            com.appsflyer.internal.k.y("show_separator=", arrayList, this.show_separator);
            AnimationConfig animationConfig = this.animation;
            if (animationConfig != null) {
                arrayList.add("animation=" + animationConfig);
            }
            Container.Background background = this.background;
            if (background != null) {
                arrayList.add("background=" + background);
            }
            Container.ContainerSize containerSize = this.size;
            if (containerSize != null) {
                arrayList.add("size=" + containerSize);
            }
            com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "InlineWidgets{", "}", null, 56);
        }

        public InlineWidgets() {
            this(false, null, null, false, null, null, null, null, null, 511, null);
        }

        public InlineWidgets(boolean z, @NotNull String str, InlineSuggestionContainer inlineSuggestionContainer, boolean z2, AnimationConfig animationConfig, Container.Background background, Container.ContainerSize containerSize, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.show_inline_widgets = z;
            this.inline_widgets_link = str;
            this.inline_suggestions = inlineSuggestionContainer;
            this.show_separator = z2;
            this.animation = animationConfig;
            this.background = background;
            this.size = containerSize;
            this.lottie_url = str2;
        }
    }
}
