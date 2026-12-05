package com.swiggy.presentation.food.v2;

import com.appsflyer.attribution.RequestError;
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
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.cms.catalogintelligence.entityattributes.v1.ItemCartCategoryType;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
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
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bH\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0087\u0001Bñ\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u001b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0012\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020!0\u0012\u0012\b\b\u0002\u0010+\u001a\u00020\u001b\u0012\b\b\u0002\u0010-\u001a\u00020,\u0012\b\b\u0002\u0010.\u001a\u00020\u001b\u0012\b\b\u0002\u0010/\u001a\u00020\u001b\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000100\u0012\b\b\u0002\u00102\u001a\u00020\t\u0012\b\b\u0002\u00104\u001a\u000203\u0012\b\b\u0002\u00105\u001a\u00020\u001b\u0012\b\b\u0002\u00106\u001a\u00020\u0003\u0012\b\b\u0002\u00107\u001a\u00020\u0003\u0012\b\b\u0002\u00108\u001a\u00020\u0003\u0012\b\b\u0002\u00109\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u0012\u0012\b\b\u0002\u0010<\u001a\u00020\u0003\u0012\b\b\u0002\u0010=\u001a\u00020\u001b\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\b\b\u0002\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010D\u001a\u0004\bG\u0010FR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010D\u001a\u0004\bH\u0010FR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010D\u001a\u0004\bI\u0010FR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010D\u001a\u0004\bJ\u0010FR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010K\u001a\u0004\b\u000b\u0010MR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010N\u001a\u0004\bO\u0010PR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010Q\u001a\u0004\bR\u0010SR\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010K\u001a\u0004\bT\u0010MR\u001a\u0010\u0011\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010K\u001a\u0004\bU\u0010MR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010V\u001a\u0004\bW\u0010XR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010Y\u001a\u0004\bZ\u0010[R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010D\u001a\u0004\b\\\u0010FR\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010D\u001a\u0004\b]\u0010FR\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010^\u001a\u0004\b_\u0010`R\u001a\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010D\u001a\u0004\ba\u0010FR\u001a\u0010\u001e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010D\u001a\u0004\bb\u0010FR\u001a\u0010\u001f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010D\u001a\u0004\bc\u0010FR\u001a\u0010 \u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010^\u001a\u0004\bd\u0010`R\u001c\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010e\u001a\u0004\bf\u0010gR\u001a\u0010#\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010D\u001a\u0004\bh\u0010FR\u001a\u0010$\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010D\u001a\u0004\bi\u0010FR\u001a\u0010%\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010D\u001a\u0004\bj\u0010FR\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010k\u001a\u0004\bl\u0010mR\u001a\u0010+\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010^\u001a\u0004\b+\u0010`R\u001a\u0010-\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010n\u001a\u0004\bo\u0010pR\u001a\u0010.\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010^\u001a\u0004\b.\u0010`R\u001a\u0010/\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010^\u001a\u0004\b/\u0010`R\u001c\u00101\u001a\u0004\u0018\u0001008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010q\u001a\u0004\br\u0010sR\u001a\u00102\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010K\u001a\u0004\bt\u0010MR\u001a\u00104\u001a\u0002038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010u\u001a\u0004\bv\u0010wR\u001a\u00105\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010^\u001a\u0004\b5\u0010`R\u001a\u00106\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010D\u001a\u0004\bx\u0010FR\u001a\u00107\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010D\u001a\u0004\by\u0010FR\u001a\u00108\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010D\u001a\u0004\bz\u0010FR\u001a\u00109\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010D\u001a\u0004\b{\u0010FR\u001a\u0010<\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010D\u001a\u0004\b|\u0010FR\u001a\u0010=\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010^\u001a\u0004\b}\u0010`R\u001d\u0010?\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b?\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u0014\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R#\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00128\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b)\u0010\u0081\u0001\u001a\u0006\b\u0084\u0001\u0010\u0083\u0001R#\u0010*\u001a\b\u0012\u0004\u0012\u00020!0\u00128\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b*\u0010\u0081\u0001\u001a\u0006\b\u0085\u0001\u0010\u0083\u0001R#\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u00128\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b;\u0010\u0081\u0001\u001a\u0006\b\u0086\u0001\u0010\u0083\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/swiggy/presentation/food/v2/StaticDishInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "name", "category", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "image_id", "", "in_stock", "is_veg", "Lcom/swiggy/presentation/food/v2/Variant;", "variants", "Lcom/swiggy/presentation/food/v2/VariantsV2;", "variants_v2", "max_addons", "max_free_addons", "", "Lcom/swiggy/presentation/food/v2/AddonGroup;", "addons", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "item_attribute", "Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "ribbon", "reward_type", "rest_id", "", "show_image", "type", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "sub_text", "show_ribbon", "Lcom/swiggy/presentation/food/v2/SpecialCategoryTag;", "item_badge", "quantity", "item_nudge_type", "alt_text", "Lcom/swiggy/presentation/food/v2/StaticDishInfo$Accessibility;", "accessibility", "Lcom/swiggy/presentation/food/v2/ItemInfoTag;", "item_info_tags", "special_category_tags", "is_healthy", "Lcom/swiggy/presentation/food/v2/ImageView;", "image_view", "is_bestseller", "is_guiltfree", "Lcom/swiggy/presentation/food/v2/Ratings;", "ratings", "pre_added_quantity", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;", "item_cart_category_type", "is_kidcategory", "out_of_stock_image_id", "cart_context", "image_overlay_text", "bolt_image_id", "Lcom/swiggy/presentation/food/v2/ImageBadges;", "image_badges", "parent_id", "hide_description", "Lcom/swiggy/presentation/food/v2/DishOfTheDayPresentation;", "dish_of_the_day_presentation", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/swiggy/presentation/food/v2/Variant;Lcom/swiggy/presentation/food/v2/VariantsV2;IILjava/util/List;Lcom/swiggy/presentation/food/v2/DishAttribute;Lcom/swiggy/gandalf/widgets/v2/Ribbon;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/presentation/food/v2/SpecialCategoryTag;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/StaticDishInfo$Accessibility;Ljava/util/List;Ljava/util/List;ZLcom/swiggy/presentation/food/v2/ImageView;ZZLcom/swiggy/presentation/food/v2/Ratings;ILcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLcom/swiggy/presentation/food/v2/DishOfTheDayPresentation;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "getCategory", "getDescription", "getImage_id", "I", "getIn_stock", "()I", "Lcom/swiggy/presentation/food/v2/Variant;", "getVariants", "()Lcom/swiggy/presentation/food/v2/Variant;", "Lcom/swiggy/presentation/food/v2/VariantsV2;", "getVariants_v2", "()Lcom/swiggy/presentation/food/v2/VariantsV2;", "getMax_addons", "getMax_free_addons", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "getItem_attribute", "()Lcom/swiggy/presentation/food/v2/DishAttribute;", "Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "getRibbon", "()Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "getReward_type", "getRest_id", "Z", "getShow_image", "()Z", "getType", "getText", "getSub_text", "getShow_ribbon", "Lcom/swiggy/presentation/food/v2/SpecialCategoryTag;", "getItem_badge", "()Lcom/swiggy/presentation/food/v2/SpecialCategoryTag;", "getQuantity", "getItem_nudge_type", "getAlt_text", "Lcom/swiggy/presentation/food/v2/StaticDishInfo$Accessibility;", "getAccessibility", "()Lcom/swiggy/presentation/food/v2/StaticDishInfo$Accessibility;", "Lcom/swiggy/presentation/food/v2/ImageView;", "getImage_view", "()Lcom/swiggy/presentation/food/v2/ImageView;", "Lcom/swiggy/presentation/food/v2/Ratings;", "getRatings", "()Lcom/swiggy/presentation/food/v2/Ratings;", "getPre_added_quantity", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;", "getItem_cart_category_type", "()Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;", "getOut_of_stock_image_id", "getCart_context", "getImage_overlay_text", "getBolt_image_id", "getParent_id", "getHide_description", "Lcom/swiggy/presentation/food/v2/DishOfTheDayPresentation;", "getDish_of_the_day_presentation", "()Lcom/swiggy/presentation/food/v2/DishOfTheDayPresentation;", "Ljava/util/List;", "getAddons", "()Ljava/util/List;", "getItem_info_tags", "getSpecial_category_tags", "getImage_badges", "Accessibility", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StaticDishInfo extends Message {

    @NotNull
    public static final ProtoAdapter<StaticDishInfo> ADAPTER = new qc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StaticDishInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.StaticDishInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StaticDishInfo$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
    private final Accessibility accessibility;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AddonGroup#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 11, tag = 12)
    @NotNull
    private final List<AddonGroup> addons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    @NotNull
    private final String alt_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "boltImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 39, tag = 40)
    @NotNull
    private final String bolt_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "cartContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 37, tag = 38)
    @NotNull
    private final String cart_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishOfTheDayPresentation#ADAPTER", jsonName = "dishOfTheDayPresentation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 43, tag = 44)
    private final DishOfTheDayPresentation dish_of_the_day_presentation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 42, tag = 43)
    private final boolean hide_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ImageBadges#ADAPTER", jsonName = "imageBadges", label = WireField.Label.REPEATED, schemaIndex = 40, tag = RequestError.NO_DEV_KEY)
    @NotNull
    private final List<ImageBadges> image_badges;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageOverlayText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 38, tag = 39)
    @NotNull
    private final String image_overlay_text;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ImageView#ADAPTER", jsonName = "imageView", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
    @NotNull
    private final ImageView image_view;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int in_stock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isBestseller", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 30, tag = 31)
    private final boolean is_bestseller;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isGuiltfree", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 32)
    private final boolean is_guiltfree;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isHealthy", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 29)
    private final boolean is_healthy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isKidcategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 36)
    private final boolean is_kidcategory;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isVeg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int is_veg;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishAttribute#ADAPTER", jsonName = "itemAttribute", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final DishAttribute item_attribute;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SpecialCategoryTag#ADAPTER", jsonName = "itemBadge", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    private final SpecialCategoryTag item_badge;

    @WireField(adapter = "com.swiggy.cms.catalogintelligence.entityattributes.v1.ItemCartCategoryType#ADAPTER", jsonName = "itemCartCategoryType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 34, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
    @NotNull
    private final ItemCartCategoryType item_cart_category_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemInfoTag#ADAPTER", jsonName = "itemInfoTags", label = WireField.Label.REPEATED, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    @NotNull
    private final List<ItemInfoTag> item_info_tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemNudgeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    @NotNull
    private final String item_nudge_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxAddons", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final int max_addons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxFreeAddons", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final int max_free_addons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "outOfStockImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 36, tag = 37)
    @NotNull
    private final String out_of_stock_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "parentId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = RequestError.NO_DEV_KEY, tag = 42)
    @NotNull
    private final String parent_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "preAddedQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = 34)
    private final int pre_added_quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    @NotNull
    private final String quantity;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Ratings#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 32, tag = 33)
    private final Ratings ratings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "restId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String rest_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rewardType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String reward_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Ribbon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Ribbon ribbon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final boolean show_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showRibbon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    private final boolean show_ribbon;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SpecialCategoryTag#ADAPTER", jsonName = "specialCategoryTags", label = WireField.Label.REPEATED, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
    @NotNull
    private final List<SpecialCategoryTag> special_category_tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Variant#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Variant variants;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VariantsV2#ADAPTER", jsonName = "variantsV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final VariantsV2 variants_v2;

    /* JADX WARN: Illegal instructions before constructor call */
    public StaticDishInfo(String str, String str2, String str3, String str4, String str5, int i2, int i3, Variant variant, VariantsV2 variantsV2, int i4, int i5, List list, DishAttribute dishAttribute, Ribbon ribbon, String str6, String str7, boolean z, String str8, String str9, String str10, boolean z2, SpecialCategoryTag specialCategoryTag, String str11, String str12, String str13, Accessibility accessibility, List list2, List list3, boolean z3, ImageView imageView, boolean z4, boolean z5, Ratings ratings, int i6, ItemCartCategoryType itemCartCategoryType, boolean z6, String str14, String str15, String str16, String str17, List list4, String str18, boolean z7, DishOfTheDayPresentation dishOfTheDayPresentation, ByteString byteString, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        String str19 = (i7 & 1) != 0 ? "" : str;
        this(str19, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "" : str3, (i7 & 8) != 0 ? "" : str4, (i7 & 16) != 0 ? "" : str5, (i7 & 32) != 0 ? 0 : i2, (i7 & 64) != 0 ? 0 : i3, (i7 & 128) != 0 ? null : variant, (i7 & 256) != 0 ? null : variantsV2, (i7 & 512) != 0 ? 0 : i4, (i7 & 1024) != 0 ? 0 : i5, (i7 & Barcode.FORMAT_PDF417) != 0 ? EmptyList.f87280a : list, (i7 & 4096) != 0 ? null : dishAttribute, (i7 & 8192) != 0 ? null : ribbon, (i7 & 16384) != 0 ? "" : str6, (i7 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str7, (i7 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? false : z, (i7 & 131072) != 0 ? "" : str8, (i7 & 262144) != 0 ? "" : str9, (i7 & 524288) != 0 ? "" : str10, (i7 & 1048576) != 0 ? false : z2, (i7 & 2097152) != 0 ? null : specialCategoryTag, (i7 & 4194304) != 0 ? "" : str11, (i7 & 8388608) != 0 ? "" : str12, (i7 & 16777216) != 0 ? "" : str13, (i7 & 33554432) != 0 ? null : accessibility, (i7 & 67108864) != 0 ? EmptyList.f87280a : list2, (i7 & 134217728) != 0 ? EmptyList.f87280a : list3, (i7 & 268435456) != 0 ? false : z3, (i7 & 536870912) != 0 ? ImageView.IMAGE_VIEW_INVALID.INSTANCE : imageView, (i7 & 1073741824) != 0 ? false : z4, (i7 & Integer.MIN_VALUE) != 0 ? false : z5, (i8 & 1) != 0 ? null : ratings, (i8 & 2) != 0 ? 0 : i6, (i8 & 4) != 0 ? ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE : itemCartCategoryType, (i8 & 8) != 0 ? false : z6, (i8 & 16) != 0 ? "" : str14, (i8 & 32) != 0 ? "" : str15, (i8 & 64) != 0 ? "" : str16, (i8 & 128) != 0 ? "" : str17, (i8 & 256) != 0 ? EmptyList.f87280a : list4, (i8 & 512) == 0 ? str18 : "", (i8 & 1024) != 0 ? false : z7, (i8 & Barcode.FORMAT_PDF417) != 0 ? null : dishOfTheDayPresentation, (i8 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static StaticDishInfo a(StaticDishInfo staticDishInfo, Variant variant, VariantsV2 variantsV2, List list, DishAttribute dishAttribute, Ribbon ribbon, SpecialCategoryTag specialCategoryTag, Accessibility accessibility, List list2, List list3, Ratings ratings, List list4, DishOfTheDayPresentation dishOfTheDayPresentation, ByteString byteString) {
        String str = staticDishInfo.id;
        String str2 = staticDishInfo.name;
        String str3 = staticDishInfo.category;
        String str4 = staticDishInfo.description;
        String str5 = staticDishInfo.image_id;
        int i2 = staticDishInfo.in_stock;
        int i3 = staticDishInfo.is_veg;
        int i4 = staticDishInfo.max_addons;
        int i5 = staticDishInfo.max_free_addons;
        String str6 = staticDishInfo.reward_type;
        String str7 = staticDishInfo.rest_id;
        boolean z = staticDishInfo.show_image;
        String str8 = staticDishInfo.type;
        String str9 = staticDishInfo.text;
        String str10 = staticDishInfo.sub_text;
        boolean z2 = staticDishInfo.show_ribbon;
        String str11 = staticDishInfo.quantity;
        String str12 = staticDishInfo.item_nudge_type;
        String str13 = staticDishInfo.alt_text;
        boolean z3 = staticDishInfo.is_healthy;
        ImageView imageView = staticDishInfo.image_view;
        boolean z4 = staticDishInfo.is_bestseller;
        boolean z5 = staticDishInfo.is_guiltfree;
        int i6 = staticDishInfo.pre_added_quantity;
        ItemCartCategoryType itemCartCategoryType = staticDishInfo.item_cart_category_type;
        boolean z6 = staticDishInfo.is_kidcategory;
        String str14 = staticDishInfo.out_of_stock_image_id;
        String str15 = staticDishInfo.cart_context;
        String str16 = staticDishInfo.image_overlay_text;
        String str17 = staticDishInfo.bolt_image_id;
        String str18 = staticDishInfo.parent_id;
        boolean z7 = staticDishInfo.hide_description;
        staticDishInfo.getClass();
        return new StaticDishInfo(str, str2, str3, str4, str5, i2, i3, variant, variantsV2, i4, i5, list, dishAttribute, ribbon, str6, str7, z, str8, str9, str10, z2, specialCategoryTag, str11, str12, str13, accessibility, list2, list3, z3, imageView, z4, z5, ratings, i6, itemCartCategoryType, z6, str14, str15, str16, str17, list4, str18, z7, dishOfTheDayPresentation, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticDishInfo)) {
            return false;
        }
        StaticDishInfo staticDishInfo = (StaticDishInfo) obj;
        return Intrinsics.e(unknownFields(), staticDishInfo.unknownFields()) && Intrinsics.e(this.id, staticDishInfo.id) && Intrinsics.e(this.name, staticDishInfo.name) && Intrinsics.e(this.category, staticDishInfo.category) && Intrinsics.e(this.description, staticDishInfo.description) && Intrinsics.e(this.image_id, staticDishInfo.image_id) && this.in_stock == staticDishInfo.in_stock && this.is_veg == staticDishInfo.is_veg && Intrinsics.e(this.variants, staticDishInfo.variants) && Intrinsics.e(this.variants_v2, staticDishInfo.variants_v2) && this.max_addons == staticDishInfo.max_addons && this.max_free_addons == staticDishInfo.max_free_addons && Intrinsics.e(this.addons, staticDishInfo.addons) && Intrinsics.e(this.item_attribute, staticDishInfo.item_attribute) && Intrinsics.e(this.ribbon, staticDishInfo.ribbon) && Intrinsics.e(this.reward_type, staticDishInfo.reward_type) && Intrinsics.e(this.rest_id, staticDishInfo.rest_id) && this.show_image == staticDishInfo.show_image && Intrinsics.e(this.type, staticDishInfo.type) && Intrinsics.e(this.text, staticDishInfo.text) && Intrinsics.e(this.sub_text, staticDishInfo.sub_text) && this.show_ribbon == staticDishInfo.show_ribbon && Intrinsics.e(this.item_badge, staticDishInfo.item_badge) && Intrinsics.e(this.quantity, staticDishInfo.quantity) && Intrinsics.e(this.item_nudge_type, staticDishInfo.item_nudge_type) && Intrinsics.e(this.alt_text, staticDishInfo.alt_text) && Intrinsics.e(this.accessibility, staticDishInfo.accessibility) && Intrinsics.e(this.item_info_tags, staticDishInfo.item_info_tags) && Intrinsics.e(this.special_category_tags, staticDishInfo.special_category_tags) && this.is_healthy == staticDishInfo.is_healthy && Intrinsics.e(this.image_view, staticDishInfo.image_view) && this.is_bestseller == staticDishInfo.is_bestseller && this.is_guiltfree == staticDishInfo.is_guiltfree && Intrinsics.e(this.ratings, staticDishInfo.ratings) && this.pre_added_quantity == staticDishInfo.pre_added_quantity && Intrinsics.e(this.item_cart_category_type, staticDishInfo.item_cart_category_type) && this.is_kidcategory == staticDishInfo.is_kidcategory && Intrinsics.e(this.out_of_stock_image_id, staticDishInfo.out_of_stock_image_id) && Intrinsics.e(this.cart_context, staticDishInfo.cart_context) && Intrinsics.e(this.image_overlay_text, staticDishInfo.image_overlay_text) && Intrinsics.e(this.bolt_image_id, staticDishInfo.bolt_image_id) && Intrinsics.e(this.image_badges, staticDishInfo.image_badges) && Intrinsics.e(this.parent_id, staticDishInfo.parent_id) && this.hide_description == staticDishInfo.hide_description && Intrinsics.e(this.dish_of_the_day_presentation, staticDishInfo.dish_of_the_day_presentation);
    }

    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final List<AddonGroup> getAddons() {
        return this.addons;
    }

    @NotNull
    public final String getAlt_text() {
        return this.alt_text;
    }

    @NotNull
    public final String getBolt_image_id() {
        return this.bolt_image_id;
    }

    @NotNull
    public final String getCart_context() {
        return this.cart_context;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final DishOfTheDayPresentation getDish_of_the_day_presentation() {
        return this.dish_of_the_day_presentation;
    }

    public final boolean getHide_description() {
        return this.hide_description;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<ImageBadges> getImage_badges() {
        return this.image_badges;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final String getImage_overlay_text() {
        return this.image_overlay_text;
    }

    @NotNull
    public final ImageView getImage_view() {
        return this.image_view;
    }

    public final int getIn_stock() {
        return this.in_stock;
    }

    public final DishAttribute getItem_attribute() {
        return this.item_attribute;
    }

    public final SpecialCategoryTag getItem_badge() {
        return this.item_badge;
    }

    @NotNull
    public final ItemCartCategoryType getItem_cart_category_type() {
        return this.item_cart_category_type;
    }

    @NotNull
    public final List<ItemInfoTag> getItem_info_tags() {
        return this.item_info_tags;
    }

    @NotNull
    public final String getItem_nudge_type() {
        return this.item_nudge_type;
    }

    public final int getMax_addons() {
        return this.max_addons;
    }

    public final int getMax_free_addons() {
        return this.max_free_addons;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getOut_of_stock_image_id() {
        return this.out_of_stock_image_id;
    }

    @NotNull
    public final String getParent_id() {
        return this.parent_id;
    }

    public final int getPre_added_quantity() {
        return this.pre_added_quantity;
    }

    @NotNull
    public final String getQuantity() {
        return this.quantity;
    }

    public final Ratings getRatings() {
        return this.ratings;
    }

    @NotNull
    public final String getRest_id() {
        return this.rest_id;
    }

    @NotNull
    public final String getReward_type() {
        return this.reward_type;
    }

    public final Ribbon getRibbon() {
        return this.ribbon;
    }

    public final boolean getShow_image() {
        return this.show_image;
    }

    public final boolean getShow_ribbon() {
        return this.show_ribbon;
    }

    @NotNull
    public final List<SpecialCategoryTag> getSpecial_category_tags() {
        return this.special_category_tags;
    }

    @NotNull
    public final String getSub_text() {
        return this.sub_text;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final Variant getVariants() {
        return this.variants;
    }

    public final VariantsV2 getVariants_v2() {
        return this.variants_v2;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.is_veg, androidx.camera.camera2.internal.l.b(this.in_stock, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name), 37, this.category), 37, this.description), 37, this.image_id), 37), 37);
        Variant variant = this.variants;
        int iHashCode = (iB + (variant != null ? variant.hashCode() : 0)) * 37;
        VariantsV2 variantsV2 = this.variants_v2;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.max_free_addons, androidx.camera.camera2.internal.l.b(this.max_addons, (iHashCode + (variantsV2 != null ? variantsV2.hashCode() : 0)) * 37, 37), 37), 37, this.addons);
        DishAttribute dishAttribute = this.item_attribute;
        int iHashCode2 = (iD + (dishAttribute != null ? dishAttribute.hashCode() : 0)) * 37;
        Ribbon ribbon = this.ribbon;
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b((iHashCode2 + (ribbon != null ? ribbon.hashCode() : 0)) * 37, 37, this.reward_type), 37, this.rest_id), 37, this.show_image), 37, this.type), 37, this.text), 37, this.sub_text), 37, this.show_ribbon);
        SpecialCategoryTag specialCategoryTag = this.item_badge;
        int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.b((iC + (specialCategoryTag != null ? specialCategoryTag.hashCode() : 0)) * 37, 37, this.quantity), 37, this.item_nudge_type), 37, this.alt_text);
        Accessibility accessibility = this.accessibility;
        int iC2 = defpackage.w.c(defpackage.w.c((this.image_view.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iB2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37, 37, this.item_info_tags), 37, this.special_category_tags), 37, this.is_healthy)) * 37, 37, this.is_bestseller), 37, this.is_guiltfree);
        Ratings ratings = this.ratings;
        int iC3 = defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c((this.item_cart_category_type.hashCode() + androidx.camera.camera2.internal.l.b(this.pre_added_quantity, (iC2 + (ratings != null ? ratings.hashCode() : 0)) * 37, 37)) * 37, 37, this.is_kidcategory), 37, this.out_of_stock_image_id), 37, this.cart_context), 37, this.image_overlay_text), 37, this.bolt_image_id), 37, this.image_badges), 37, this.parent_id), 37, this.hide_description);
        DishOfTheDayPresentation dishOfTheDayPresentation = this.dish_of_the_day_presentation;
        int iHashCode3 = iC3 + (dishOfTheDayPresentation != null ? dishOfTheDayPresentation.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: is_bestseller, reason: from getter */
    public final boolean getIs_bestseller() {
        return this.is_bestseller;
    }

    /* JADX INFO: renamed from: is_guiltfree, reason: from getter */
    public final boolean getIs_guiltfree() {
        return this.is_guiltfree;
    }

    /* JADX INFO: renamed from: is_healthy, reason: from getter */
    public final boolean getIs_healthy() {
        return this.is_healthy;
    }

    /* JADX INFO: renamed from: is_kidcategory, reason: from getter */
    public final boolean getIs_kidcategory() {
        return this.is_kidcategory;
    }

    /* JADX INFO: renamed from: is_veg, reason: from getter */
    public final int getIs_veg() {
        return this.is_veg;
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
        com.google.android.gms.internal.ads.a.v("category=", Internal.sanitize(this.category), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.appsflyer.internal.k.q(this.in_stock, "in_stock=", arrayList);
        com.appsflyer.internal.k.q(this.is_veg, "is_veg=", arrayList);
        Variant variant = this.variants;
        if (variant != null) {
            arrayList.add("variants=" + variant);
        }
        VariantsV2 variantsV2 = this.variants_v2;
        if (variantsV2 != null) {
            arrayList.add("variants_v2=" + variantsV2);
        }
        com.appsflyer.internal.k.q(this.max_addons, "max_addons=", arrayList);
        com.appsflyer.internal.k.q(this.max_free_addons, "max_free_addons=", arrayList);
        if (!this.addons.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("addons=", arrayList, this.addons);
        }
        DishAttribute dishAttribute = this.item_attribute;
        if (dishAttribute != null) {
            arrayList.add("item_attribute=" + dishAttribute);
        }
        Ribbon ribbon = this.ribbon;
        if (ribbon != null) {
            arrayList.add("ribbon=" + ribbon);
        }
        com.google.android.gms.internal.ads.a.v("reward_type=", Internal.sanitize(this.reward_type), arrayList);
        com.google.android.gms.internal.ads.a.v("rest_id=", Internal.sanitize(this.rest_id), arrayList);
        com.appsflyer.internal.k.y("show_image=", arrayList, this.show_image);
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        com.appsflyer.internal.k.y("show_ribbon=", arrayList, this.show_ribbon);
        SpecialCategoryTag specialCategoryTag = this.item_badge;
        if (specialCategoryTag != null) {
            arrayList.add("item_badge=" + specialCategoryTag);
        }
        com.google.android.gms.internal.ads.a.v("quantity=", Internal.sanitize(this.quantity), arrayList);
        com.google.android.gms.internal.ads.a.v("item_nudge_type=", Internal.sanitize(this.item_nudge_type), arrayList);
        com.google.android.gms.internal.ads.a.v("alt_text=", Internal.sanitize(this.alt_text), arrayList);
        Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            arrayList.add("accessibility=" + accessibility);
        }
        if (!this.item_info_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("item_info_tags=", arrayList, this.item_info_tags);
        }
        if (!this.special_category_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("special_category_tags=", arrayList, this.special_category_tags);
        }
        com.appsflyer.internal.k.y("is_healthy=", arrayList, this.is_healthy);
        arrayList.add("image_view=" + this.image_view);
        com.appsflyer.internal.k.y("is_bestseller=", arrayList, this.is_bestseller);
        com.appsflyer.internal.k.y("is_guiltfree=", arrayList, this.is_guiltfree);
        Ratings ratings = this.ratings;
        if (ratings != null) {
            arrayList.add("ratings=" + ratings);
        }
        com.appsflyer.internal.k.q(this.pre_added_quantity, "pre_added_quantity=", arrayList);
        arrayList.add("item_cart_category_type=" + this.item_cart_category_type);
        com.appsflyer.internal.k.y("is_kidcategory=", arrayList, this.is_kidcategory);
        com.google.android.gms.internal.ads.a.v("out_of_stock_image_id=", Internal.sanitize(this.out_of_stock_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("cart_context=", Internal.sanitize(this.cart_context), arrayList);
        com.google.android.gms.internal.ads.a.v("image_overlay_text=", Internal.sanitize(this.image_overlay_text), arrayList);
        com.google.android.gms.internal.ads.a.v("bolt_image_id=", Internal.sanitize(this.bolt_image_id), arrayList);
        if (!this.image_badges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("image_badges=", arrayList, this.image_badges);
        }
        com.google.android.gms.internal.ads.a.v("parent_id=", Internal.sanitize(this.parent_id), arrayList);
        com.appsflyer.internal.k.y("hide_description=", arrayList, this.hide_description);
        DishOfTheDayPresentation dishOfTheDayPresentation = this.dish_of_the_day_presentation;
        if (dishOfTheDayPresentation != null) {
            arrayList.add("dish_of_the_day_presentation=" + dishOfTheDayPresentation);
        }
        return CollectionsKt.b0(arrayList, ", ", "StaticDishInfo{", "}", null, 56);
    }

    public StaticDishInfo() {
        this(null, null, null, null, null, 0, 0, null, null, 0, 0, null, null, null, null, null, false, null, null, null, false, null, null, null, null, null, null, null, false, null, false, false, null, 0, null, false, null, null, null, null, null, null, false, null, null, -1, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public StaticDishInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i2, int i3, Variant variant, VariantsV2 variantsV2, int i4, int i5, @NotNull List<AddonGroup> list, DishAttribute dishAttribute, Ribbon ribbon, @NotNull String str6, @NotNull String str7, boolean z, @NotNull String str8, @NotNull String str9, @NotNull String str10, boolean z2, SpecialCategoryTag specialCategoryTag, @NotNull String str11, @NotNull String str12, @NotNull String str13, Accessibility accessibility, @NotNull List<ItemInfoTag> list2, @NotNull List<SpecialCategoryTag> list3, boolean z3, @NotNull ImageView imageView, boolean z4, boolean z5, Ratings ratings, int i6, @NotNull ItemCartCategoryType itemCartCategoryType, boolean z6, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17, @NotNull List<ImageBadges> list4, @NotNull String str18, boolean z7, DishOfTheDayPresentation dishOfTheDayPresentation, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.category = str3;
        this.description = str4;
        this.image_id = str5;
        this.in_stock = i2;
        this.is_veg = i3;
        this.variants = variant;
        this.variants_v2 = variantsV2;
        this.max_addons = i4;
        this.max_free_addons = i5;
        this.item_attribute = dishAttribute;
        this.ribbon = ribbon;
        this.reward_type = str6;
        this.rest_id = str7;
        this.show_image = z;
        this.type = str8;
        this.text = str9;
        this.sub_text = str10;
        this.show_ribbon = z2;
        this.item_badge = specialCategoryTag;
        this.quantity = str11;
        this.item_nudge_type = str12;
        this.alt_text = str13;
        this.accessibility = accessibility;
        this.is_healthy = z3;
        this.image_view = imageView;
        this.is_bestseller = z4;
        this.is_guiltfree = z5;
        this.ratings = ratings;
        this.pre_added_quantity = i6;
        this.item_cart_category_type = itemCartCategoryType;
        this.is_kidcategory = z6;
        this.out_of_stock_image_id = str14;
        this.cart_context = str15;
        this.image_overlay_text = str16;
        this.bolt_image_id = str17;
        this.parent_id = str18;
        this.hide_description = z7;
        this.dish_of_the_day_presentation = dishOfTheDayPresentation;
        this.addons = Internal.immutableCopyOf("addons", list);
        this.item_info_tags = Internal.immutableCopyOf("item_info_tags", list2);
        this.special_category_tags = Internal.immutableCopyOf("special_category_tags", list3);
        this.image_badges = Internal.immutableCopyOf("image_badges", list4);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/StaticDishInfo$Accessibility;", "Lcom/squareup/wire/Message;", "", "", "alt_text", "alt_text_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getAlt_text", "()Ljava/lang/String;", "getAlt_text_cta", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Accessibility extends Message {

        @NotNull
        public static final ProtoAdapter<Accessibility> ADAPTER = new pc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Accessibility.class), "type.googleapis.com/swiggy.presentation.food.v2.StaticDishInfo.Accessibility", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String alt_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "altTextCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String alt_text_cta;

        public /* synthetic */ Accessibility(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Accessibility a(Accessibility accessibility, ByteString byteString) {
            String str = accessibility.alt_text;
            String str2 = accessibility.alt_text_cta;
            accessibility.getClass();
            return new Accessibility(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) obj;
            return Intrinsics.e(unknownFields(), accessibility.unknownFields()) && Intrinsics.e(this.alt_text, accessibility.alt_text) && Intrinsics.e(this.alt_text_cta, accessibility.alt_text_cta);
        }

        @NotNull
        public final String getAlt_text() {
            return this.alt_text;
        }

        @NotNull
        public final String getAlt_text_cta() {
            return this.alt_text_cta;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.alt_text_cta.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.alt_text);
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
            com.google.android.gms.internal.ads.a.v("alt_text=", Internal.sanitize(this.alt_text), arrayList);
            com.google.android.gms.internal.ads.a.v("alt_text_cta=", Internal.sanitize(this.alt_text_cta), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Accessibility{", "}", null, 56);
        }

        public Accessibility() {
            this(null, null, null, 7, null);
        }

        public Accessibility(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.alt_text = str;
            this.alt_text_cta = str2;
        }
    }
}
