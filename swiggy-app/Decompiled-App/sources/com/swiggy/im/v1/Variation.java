package com.swiggy.im.v1;

import com.appsflyer.attribution.RequestError;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.google.type.Money;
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
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import com.swiggy.gandalf.widgets.v2.VegClassifier;
import in.juspay.hypersdk.core.PaymentConstants;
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
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b[\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u001c\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001Bó\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u000b\u0012\b\b\u0002\u0010\"\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\t\u0012\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\t\u0012\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010-\u001a\u00020,\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u00101\u001a\u00020\u000b\u0012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u0002020\t\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u0002060\t\u0012\b\b\u0002\u00108\u001a\u00020\u0003\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;\u0012\b\b\u0002\u0010=\u001a\u00020\u000b\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>\u0012\b\b\u0002\u0010@\u001a\u00020\u000b\u0012\b\b\u0002\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010E\u001a\u0004\bH\u0010GR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010E\u001a\u0004\bI\u0010GR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010E\u001a\u0004\bJ\u0010GR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010E\u001a\u0004\bK\u0010GR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010L\u001a\u0004\bM\u0010NR\u001a\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010L\u001a\u0004\bO\u0010NR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010E\u001a\u0004\bS\u0010GR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010T\u001a\u0004\bU\u0010VR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010W\u001a\u0004\bX\u0010YR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010Z\u001a\u0004\b[\u0010\\R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010]\u001a\u0004\b^\u0010_R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010`\u001a\u0004\ba\u0010bR\u001a\u0010\u001b\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010`\u001a\u0004\bc\u0010bR\u001a\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010E\u001a\u0004\bd\u0010GR\u001a\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010E\u001a\u0004\be\u0010GR\u001a\u0010\u001e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010E\u001a\u0004\bf\u0010GR\u001a\u0010 \u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010E\u001a\u0004\bg\u0010GR\u001a\u0010!\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010L\u001a\u0004\bh\u0010NR\u001a\u0010\"\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010L\u001a\u0004\bi\u0010NR\u001c\u0010)\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010j\u001a\u0004\bk\u0010lR\u001c\u0010+\u001a\u0004\u0018\u00010*8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010-\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010p\u001a\u0004\bq\u0010rR\u001c\u0010/\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010s\u001a\u0004\bt\u0010uR\u001a\u00101\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010L\u001a\u0004\b1\u0010NR\u001c\u00105\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010v\u001a\u0004\bw\u0010xR\u001a\u00108\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010E\u001a\u0004\by\u0010GR\u001c\u0010:\u001a\u0004\u0018\u0001098\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010z\u001a\u0004\b{\u0010|R\u001c\u0010<\u001a\u0004\u0018\u00010;8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010}\u001a\u0004\b~\u0010\u007fR\u001a\u0010=\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010L\u001a\u0004\b=\u0010NR\u001f\u0010?\u001a\u0004\u0018\u00010>8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b?\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001b\u0010@\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b@\u0010L\u001a\u0005\b\u0083\u0001\u0010NR#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\n\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b\u001f\u0010\u0084\u0001\u001a\u0006\b\u0087\u0001\u0010\u0086\u0001R#\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b$\u0010\u0084\u0001\u001a\u0006\b\u0088\u0001\u0010\u0086\u0001R#\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b&\u0010\u0084\u0001\u001a\u0006\b\u0089\u0001\u0010\u0086\u0001R#\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b'\u0010\u0084\u0001\u001a\u0006\b\u008a\u0001\u0010\u0086\u0001R#\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b0\u0010\u0084\u0001\u001a\u0006\b\u008b\u0001\u0010\u0086\u0001R#\u00103\u001a\b\u0012\u0004\u0012\u0002020\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b3\u0010\u0084\u0001\u001a\u0006\b\u008c\u0001\u0010\u0086\u0001R#\u00107\u001a\b\u0012\u0004\u0012\u0002060\t8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b7\u0010\u0084\u0001\u001a\u0006\b\u008d\u0001\u0010\u0086\u0001¨\u0006\u009c\u0001"}, d2 = {"Lcom/swiggy/im/v1/Variation;", "Lcom/squareup/wire/Message;", "", "", "sku_id", "spin_id", "quantity_description", "display_name", "brand_name", "", "image_ids", "", "listing_variant", "super_saver", "Lcom/swiggy/im/v1/Variation$Price;", "price", "category", "Lcom/swiggy/im/v1/Variation$Dimensions;", "dimensions", "Lcom/swiggy/im/v1/Variation$SlotInfo;", "slot_info", "Lcom/swiggy/im/v1/Variation$CartAllowedQuantity;", "cart_allowed_quantity", "Lcom/swiggy/im/v1/Variation$Inventory;", "inventory", "", "weight_in_grams", "volumetric_weight", "sub_category_type", "secondary_quantity_description", "pod_id", "coupon_less_offers", "short_description", "external_pharmacy_item", "rx_required", "Lcom/swiggy/im/v1/Variation$VariationTag;", "variation_tags", "Lcom/swiggy/im/v1/Variation$Media;", "medias", "attribute_tags", "Lcom/swiggy/im/v1/Variation$Rating;", "rating", "Lcom/swiggy/im/v1/Sla;", "sla", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "veg_classifier", "Lcom/swiggy/im/v1/Variation$EMIInfo;", "emi_info", "ai_attribute_tags", "is_wishlisted", "Lcom/swiggy/im/v1/Variation$OfferCallout;", "offer_callouts", "Lcom/swiggy/im/v1/StealDealInfo;", "steal_deal_info", "Lcom/swiggy/im/v1/Variation$OfferPanel;", "offer_panels", "super_category", "Lcom/swiggy/im/v1/Variation$LoudCallout;", "loud_callout", "Lcom/swiggy/im/v1/Variation$PreBookInfo;", "prebook_info", "is_switch_item", "Lcom/swiggy/im/v1/Variation$StyleAttributes;", "style_attributes", "kyc_required", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZLcom/swiggy/im/v1/Variation$Price;Ljava/lang/String;Lcom/swiggy/im/v1/Variation$Dimensions;Lcom/swiggy/im/v1/Variation$SlotInfo;Lcom/swiggy/im/v1/Variation$CartAllowedQuantity;Lcom/swiggy/im/v1/Variation$Inventory;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZZLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/swiggy/im/v1/Variation$Rating;Lcom/swiggy/im/v1/Sla;Lcom/swiggy/gandalf/widgets/v2/VegClassifier;Lcom/swiggy/im/v1/Variation$EMIInfo;Ljava/util/List;ZLjava/util/List;Lcom/swiggy/im/v1/StealDealInfo;Ljava/util/List;Ljava/lang/String;Lcom/swiggy/im/v1/Variation$LoudCallout;Lcom/swiggy/im/v1/Variation$PreBookInfo;ZLcom/swiggy/im/v1/Variation$StyleAttributes;ZLokio/ByteString;)V", "Ljava/lang/String;", "getSku_id", "()Ljava/lang/String;", "getSpin_id", "getQuantity_description", "getDisplay_name", "getBrand_name", "Z", "getListing_variant", "()Z", "getSuper_saver", "Lcom/swiggy/im/v1/Variation$Price;", "getPrice", "()Lcom/swiggy/im/v1/Variation$Price;", "getCategory", "Lcom/swiggy/im/v1/Variation$Dimensions;", "getDimensions", "()Lcom/swiggy/im/v1/Variation$Dimensions;", "Lcom/swiggy/im/v1/Variation$SlotInfo;", "getSlot_info", "()Lcom/swiggy/im/v1/Variation$SlotInfo;", "Lcom/swiggy/im/v1/Variation$CartAllowedQuantity;", "getCart_allowed_quantity", "()Lcom/swiggy/im/v1/Variation$CartAllowedQuantity;", "Lcom/swiggy/im/v1/Variation$Inventory;", "getInventory", "()Lcom/swiggy/im/v1/Variation$Inventory;", "I", "getWeight_in_grams", "()I", "getVolumetric_weight", "getSub_category_type", "getSecondary_quantity_description", "getPod_id", "getShort_description", "getExternal_pharmacy_item", "getRx_required", "Lcom/swiggy/im/v1/Variation$Rating;", "getRating", "()Lcom/swiggy/im/v1/Variation$Rating;", "Lcom/swiggy/im/v1/Sla;", "getSla", "()Lcom/swiggy/im/v1/Sla;", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "getVeg_classifier", "()Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "Lcom/swiggy/im/v1/Variation$EMIInfo;", "getEmi_info", "()Lcom/swiggy/im/v1/Variation$EMIInfo;", "Lcom/swiggy/im/v1/StealDealInfo;", "getSteal_deal_info", "()Lcom/swiggy/im/v1/StealDealInfo;", "getSuper_category", "Lcom/swiggy/im/v1/Variation$LoudCallout;", "getLoud_callout", "()Lcom/swiggy/im/v1/Variation$LoudCallout;", "Lcom/swiggy/im/v1/Variation$PreBookInfo;", "getPrebook_info", "()Lcom/swiggy/im/v1/Variation$PreBookInfo;", "Lcom/swiggy/im/v1/Variation$StyleAttributes;", "getStyle_attributes", "()Lcom/swiggy/im/v1/Variation$StyleAttributes;", "getKyc_required", "Ljava/util/List;", "getImage_ids", "()Ljava/util/List;", "getCoupon_less_offers", "getVariation_tags", "getMedias", "getAttribute_tags", "getAi_attribute_tags", "getOffer_callouts", "getOffer_panels", "Price", "Dimensions", "SlotInfo", "CartAllowedQuantity", "Inventory", "VariationTag", "Media", "Rating", "EMIInfo", "OfferCallout", "OfferPanel", "LoudCallout", "PreBookInfo", "StyleAttributes", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Variation extends Message {

    @NotNull
    public static final ProtoAdapter<Variation> ADAPTER = new k6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Variation.class), "type.googleapis.com/swiggy.im.v1.Variation", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "aiAttributeTags", label = WireField.Label.REPEATED, schemaIndex = 30, tag = 31)
    @NotNull
    private final List<String> ai_attribute_tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "attributeTags", label = WireField.Label.REPEATED, schemaIndex = 25, tag = 26)
    @NotNull
    private final List<String> attribute_tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "brandName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String brand_name;

    @WireField(adapter = "com.swiggy.im.v1.Variation$CartAllowedQuantity#ADAPTER", jsonName = "cartAllowedQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final CartAllowedQuantity cart_allowed_quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "couponLessOffers", label = WireField.Label.REPEATED, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    @NotNull
    private final List<String> coupon_less_offers;

    @WireField(adapter = "com.swiggy.im.v1.Variation$Dimensions#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final Dimensions dimensions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String display_name;

    @WireField(adapter = "com.swiggy.im.v1.Variation$EMIInfo#ADAPTER", jsonName = "emiInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
    private final EMIInfo emi_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "externalPharmacyItem", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    private final boolean external_pharmacy_item;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageIds", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<String> image_ids;

    @WireField(adapter = "com.swiggy.im.v1.Variation$Inventory#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Inventory inventory;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSwitchItem", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 38, tag = 39)
    private final boolean is_switch_item;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isWishlisted", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 32)
    private final boolean is_wishlisted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "kycRequired", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 40, tag = RequestError.NO_DEV_KEY)
    private final boolean kyc_required;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "listingVariant", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final boolean listing_variant;

    @WireField(adapter = "com.swiggy.im.v1.Variation$LoudCallout#ADAPTER", jsonName = "loudCallout", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 36, tag = 37)
    private final LoudCallout loud_callout;

    @WireField(adapter = "com.swiggy.im.v1.Variation$Media#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 24, tag = 25)
    @NotNull
    private final List<Media> medias;

    @WireField(adapter = "com.swiggy.im.v1.Variation$OfferCallout#ADAPTER", jsonName = "offerCallouts", label = WireField.Label.REPEATED, schemaIndex = 32, tag = 33)
    @NotNull
    private final List<OfferCallout> offer_callouts;

    @WireField(adapter = "com.swiggy.im.v1.Variation$OfferPanel#ADAPTER", jsonName = "offerPanels", label = WireField.Label.REPEATED, schemaIndex = 34, tag = InputImage.IMAGE_FORMAT_YUV_420_888)
    @NotNull
    private final List<OfferPanel> offer_panels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "podId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String pod_id;

    @WireField(adapter = "com.swiggy.im.v1.Variation$PreBookInfo#ADAPTER", jsonName = "prebookInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 37, tag = 38)
    private final PreBookInfo prebook_info;

    @WireField(adapter = "com.swiggy.im.v1.Variation$Price#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Price price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "quantityDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String quantity_description;

    @WireField(adapter = "com.swiggy.im.v1.Variation$Rating#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    private final Rating rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "rxRequired", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    private final boolean rx_required;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryQuantityDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String secondary_quantity_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shortDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String short_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "skuId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String sku_id;

    @WireField(adapter = "com.swiggy.im.v1.Sla#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
    private final Sla sla;

    @WireField(adapter = "com.swiggy.im.v1.Variation$SlotInfo#ADAPTER", jsonName = "slotInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final SlotInfo slot_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "spinId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String spin_id;

    @WireField(adapter = "com.swiggy.im.v1.StealDealInfo#ADAPTER", jsonName = "stealDealInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 33, tag = 34)
    private final StealDealInfo steal_deal_info;

    @WireField(adapter = "com.swiggy.im.v1.Variation$StyleAttributes#ADAPTER", jsonName = "styleAttributes", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 39, tag = 40)
    private final StyleAttributes style_attributes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subCategoryType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String sub_category_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "superCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = InputImage.IMAGE_FORMAT_YUV_420_888, tag = 36)
    @NotNull
    private final String super_category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "superSaver", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean super_saver;

    @WireField(adapter = "com.swiggy.im.v1.Variation$VariationTag#ADAPTER", jsonName = "variationTags", label = WireField.Label.REPEATED, schemaIndex = 23, tag = 24)
    @NotNull
    private final List<VariationTag> variation_tags;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VegClassifier#ADAPTER", jsonName = "vegClassifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 29)
    @NotNull
    private final VegClassifier veg_classifier;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "volumetricWeight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final int volumetric_weight;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "weightInGrams", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final int weight_in_grams;

    /* JADX WARN: Illegal instructions before constructor call */
    public Variation(String str, String str2, String str3, String str4, String str5, List list, boolean z, boolean z2, Price price, String str6, Dimensions dimensions, SlotInfo slotInfo, CartAllowedQuantity cartAllowedQuantity, Inventory inventory, int i2, int i3, String str7, String str8, String str9, List list2, String str10, boolean z3, boolean z4, List list3, List list4, List list5, Rating rating, Sla sla, VegClassifier vegClassifier, EMIInfo eMIInfo, List list6, boolean z5, List list7, StealDealInfo stealDealInfo, List list8, String str11, LoudCallout loudCallout, PreBookInfo preBookInfo, boolean z6, StyleAttributes styleAttributes, boolean z7, ByteString byteString, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        String str12 = (i4 & 1) != 0 ? "" : str;
        this(str12, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? "" : str4, (i4 & 16) != 0 ? "" : str5, (i4 & 32) != 0 ? EmptyList.f87280a : list, (i4 & 64) != 0 ? false : z, (i4 & 128) != 0 ? false : z2, (i4 & 256) != 0 ? null : price, (i4 & 512) != 0 ? "" : str6, (i4 & 1024) != 0 ? null : dimensions, (i4 & Barcode.FORMAT_PDF417) != 0 ? null : slotInfo, (i4 & 4096) != 0 ? null : cartAllowedQuantity, (i4 & 8192) != 0 ? null : inventory, (i4 & 16384) != 0 ? 0 : i2, (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? 0 : i3, (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str7, (i4 & 131072) != 0 ? "" : str8, (i4 & 262144) != 0 ? "" : str9, (i4 & 524288) != 0 ? EmptyList.f87280a : list2, (i4 & 1048576) != 0 ? "" : str10, (i4 & 2097152) != 0 ? false : z3, (i4 & 4194304) != 0 ? false : z4, (i4 & 8388608) != 0 ? EmptyList.f87280a : list3, (i4 & 16777216) != 0 ? EmptyList.f87280a : list4, (i4 & 33554432) != 0 ? EmptyList.f87280a : list5, (i4 & 67108864) != 0 ? null : rating, (i4 & 134217728) != 0 ? null : sla, (i4 & 268435456) != 0 ? VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE : vegClassifier, (i4 & 536870912) != 0 ? null : eMIInfo, (i4 & 1073741824) != 0 ? EmptyList.f87280a : list6, (i4 & Integer.MIN_VALUE) != 0 ? false : z5, (i5 & 1) != 0 ? EmptyList.f87280a : list7, (i5 & 2) != 0 ? null : stealDealInfo, (i5 & 4) != 0 ? EmptyList.f87280a : list8, (i5 & 8) == 0 ? str11 : "", (i5 & 16) != 0 ? null : loudCallout, (i5 & 32) != 0 ? null : preBookInfo, (i5 & 64) != 0 ? false : z6, (i5 & 128) != 0 ? null : styleAttributes, (i5 & 256) != 0 ? false : z7, (i5 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static Variation a(Variation variation, Price price, Dimensions dimensions, SlotInfo slotInfo, CartAllowedQuantity cartAllowedQuantity, Inventory inventory, List list, List list2, Rating rating, Sla sla, EMIInfo eMIInfo, List list3, StealDealInfo stealDealInfo, List list4, LoudCallout loudCallout, PreBookInfo preBookInfo, StyleAttributes styleAttributes, ByteString byteString) {
        String str = variation.sku_id;
        String str2 = variation.spin_id;
        String str3 = variation.quantity_description;
        String str4 = variation.display_name;
        String str5 = variation.brand_name;
        List<String> list5 = variation.image_ids;
        boolean z = variation.listing_variant;
        boolean z2 = variation.super_saver;
        String str6 = variation.category;
        int i2 = variation.weight_in_grams;
        int i3 = variation.volumetric_weight;
        String str7 = variation.sub_category_type;
        String str8 = variation.secondary_quantity_description;
        String str9 = variation.pod_id;
        List<String> list6 = variation.coupon_less_offers;
        String str10 = variation.short_description;
        boolean z3 = variation.external_pharmacy_item;
        boolean z4 = variation.rx_required;
        List<String> list7 = variation.attribute_tags;
        VegClassifier vegClassifier = variation.veg_classifier;
        List<String> list8 = variation.ai_attribute_tags;
        boolean z5 = variation.is_wishlisted;
        String str11 = variation.super_category;
        boolean z6 = variation.is_switch_item;
        boolean z7 = variation.kyc_required;
        variation.getClass();
        return new Variation(str, str2, str3, str4, str5, list5, z, z2, price, str6, dimensions, slotInfo, cartAllowedQuantity, inventory, i2, i3, str7, str8, str9, list6, str10, z3, z4, list, list2, list7, rating, sla, vegClassifier, eMIInfo, list8, z5, list3, stealDealInfo, list4, str11, loudCallout, preBookInfo, z6, styleAttributes, z7, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Variation)) {
            return false;
        }
        Variation variation = (Variation) obj;
        return Intrinsics.e(unknownFields(), variation.unknownFields()) && Intrinsics.e(this.sku_id, variation.sku_id) && Intrinsics.e(this.spin_id, variation.spin_id) && Intrinsics.e(this.quantity_description, variation.quantity_description) && Intrinsics.e(this.display_name, variation.display_name) && Intrinsics.e(this.brand_name, variation.brand_name) && Intrinsics.e(this.image_ids, variation.image_ids) && this.listing_variant == variation.listing_variant && this.super_saver == variation.super_saver && Intrinsics.e(this.price, variation.price) && Intrinsics.e(this.category, variation.category) && Intrinsics.e(this.dimensions, variation.dimensions) && Intrinsics.e(this.slot_info, variation.slot_info) && Intrinsics.e(this.cart_allowed_quantity, variation.cart_allowed_quantity) && Intrinsics.e(this.inventory, variation.inventory) && this.weight_in_grams == variation.weight_in_grams && this.volumetric_weight == variation.volumetric_weight && Intrinsics.e(this.sub_category_type, variation.sub_category_type) && Intrinsics.e(this.secondary_quantity_description, variation.secondary_quantity_description) && Intrinsics.e(this.pod_id, variation.pod_id) && Intrinsics.e(this.coupon_less_offers, variation.coupon_less_offers) && Intrinsics.e(this.short_description, variation.short_description) && this.external_pharmacy_item == variation.external_pharmacy_item && this.rx_required == variation.rx_required && Intrinsics.e(this.variation_tags, variation.variation_tags) && Intrinsics.e(this.medias, variation.medias) && Intrinsics.e(this.attribute_tags, variation.attribute_tags) && Intrinsics.e(this.rating, variation.rating) && Intrinsics.e(this.sla, variation.sla) && Intrinsics.e(this.veg_classifier, variation.veg_classifier) && Intrinsics.e(this.emi_info, variation.emi_info) && Intrinsics.e(this.ai_attribute_tags, variation.ai_attribute_tags) && this.is_wishlisted == variation.is_wishlisted && Intrinsics.e(this.offer_callouts, variation.offer_callouts) && Intrinsics.e(this.steal_deal_info, variation.steal_deal_info) && Intrinsics.e(this.offer_panels, variation.offer_panels) && Intrinsics.e(this.super_category, variation.super_category) && Intrinsics.e(this.loud_callout, variation.loud_callout) && Intrinsics.e(this.prebook_info, variation.prebook_info) && this.is_switch_item == variation.is_switch_item && Intrinsics.e(this.style_attributes, variation.style_attributes) && this.kyc_required == variation.kyc_required;
    }

    @NotNull
    public final List<String> getAi_attribute_tags() {
        return this.ai_attribute_tags;
    }

    @NotNull
    public final List<String> getAttribute_tags() {
        return this.attribute_tags;
    }

    @NotNull
    public final String getBrand_name() {
        return this.brand_name;
    }

    public final CartAllowedQuantity getCart_allowed_quantity() {
        return this.cart_allowed_quantity;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final List<String> getCoupon_less_offers() {
        return this.coupon_less_offers;
    }

    public final Dimensions getDimensions() {
        return this.dimensions;
    }

    @NotNull
    public final String getDisplay_name() {
        return this.display_name;
    }

    public final EMIInfo getEmi_info() {
        return this.emi_info;
    }

    public final boolean getExternal_pharmacy_item() {
        return this.external_pharmacy_item;
    }

    @NotNull
    public final List<String> getImage_ids() {
        return this.image_ids;
    }

    public final Inventory getInventory() {
        return this.inventory;
    }

    public final boolean getKyc_required() {
        return this.kyc_required;
    }

    public final boolean getListing_variant() {
        return this.listing_variant;
    }

    public final LoudCallout getLoud_callout() {
        return this.loud_callout;
    }

    @NotNull
    public final List<Media> getMedias() {
        return this.medias;
    }

    @NotNull
    public final List<OfferCallout> getOffer_callouts() {
        return this.offer_callouts;
    }

    @NotNull
    public final List<OfferPanel> getOffer_panels() {
        return this.offer_panels;
    }

    @NotNull
    public final String getPod_id() {
        return this.pod_id;
    }

    public final PreBookInfo getPrebook_info() {
        return this.prebook_info;
    }

    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    public final String getQuantity_description() {
        return this.quantity_description;
    }

    public final Rating getRating() {
        return this.rating;
    }

    public final boolean getRx_required() {
        return this.rx_required;
    }

    @NotNull
    public final String getSecondary_quantity_description() {
        return this.secondary_quantity_description;
    }

    @NotNull
    public final String getShort_description() {
        return this.short_description;
    }

    @NotNull
    public final String getSku_id() {
        return this.sku_id;
    }

    public final Sla getSla() {
        return this.sla;
    }

    public final SlotInfo getSlot_info() {
        return this.slot_info;
    }

    @NotNull
    public final String getSpin_id() {
        return this.spin_id;
    }

    public final StealDealInfo getSteal_deal_info() {
        return this.steal_deal_info;
    }

    public final StyleAttributes getStyle_attributes() {
        return this.style_attributes;
    }

    @NotNull
    public final String getSub_category_type() {
        return this.sub_category_type;
    }

    @NotNull
    public final String getSuper_category() {
        return this.super_category;
    }

    public final boolean getSuper_saver() {
        return this.super_saver;
    }

    @NotNull
    public final List<VariationTag> getVariation_tags() {
        return this.variation_tags;
    }

    @NotNull
    public final VegClassifier getVeg_classifier() {
        return this.veg_classifier;
    }

    public final int getVolumetric_weight() {
        return this.volumetric_weight;
    }

    public final int getWeight_in_grams() {
        return this.weight_in_grams;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.sku_id), 37, this.spin_id), 37, this.quantity_description), 37, this.display_name), 37, this.brand_name), 37, this.image_ids), 37, this.listing_variant), 37, this.super_saver);
        Price price = this.price;
        int iB = defpackage.w.b((iC + (price != null ? price.hashCode() : 0)) * 37, 37, this.category);
        Dimensions dimensions = this.dimensions;
        int iHashCode = (iB + (dimensions != null ? dimensions.hashCode() : 0)) * 37;
        SlotInfo slotInfo = this.slot_info;
        int iHashCode2 = (iHashCode + (slotInfo != null ? slotInfo.hashCode() : 0)) * 37;
        CartAllowedQuantity cartAllowedQuantity = this.cart_allowed_quantity;
        int iHashCode3 = (iHashCode2 + (cartAllowedQuantity != null ? cartAllowedQuantity.hashCode() : 0)) * 37;
        Inventory inventory = this.inventory;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.volumetric_weight, androidx.camera.camera2.internal.l.b(this.weight_in_grams, (iHashCode3 + (inventory != null ? inventory.hashCode() : 0)) * 37, 37), 37), 37, this.sub_category_type), 37, this.secondary_quantity_description), 37, this.pod_id), 37, this.coupon_less_offers), 37, this.short_description), 37, this.external_pharmacy_item), 37, this.rx_required), 37, this.variation_tags), 37, this.medias), 37, this.attribute_tags);
        Rating rating = this.rating;
        int iHashCode4 = (iD + (rating != null ? rating.hashCode() : 0)) * 37;
        Sla sla = this.sla;
        int iHashCode5 = (this.veg_classifier.hashCode() + ((iHashCode4 + (sla != null ? sla.hashCode() : 0)) * 37)) * 37;
        EMIInfo eMIInfo = this.emi_info;
        int iD2 = androidx.camera.camera2.internal.l.d(defpackage.w.c(androidx.camera.camera2.internal.l.d((iHashCode5 + (eMIInfo != null ? eMIInfo.hashCode() : 0)) * 37, 37, this.ai_attribute_tags), 37, this.is_wishlisted), 37, this.offer_callouts);
        StealDealInfo stealDealInfo = this.steal_deal_info;
        int iB2 = defpackage.w.b(androidx.camera.camera2.internal.l.d((iD2 + (stealDealInfo != null ? stealDealInfo.hashCode() : 0)) * 37, 37, this.offer_panels), 37, this.super_category);
        LoudCallout loudCallout = this.loud_callout;
        int iHashCode6 = (iB2 + (loudCallout != null ? loudCallout.hashCode() : 0)) * 37;
        PreBookInfo preBookInfo = this.prebook_info;
        int iC2 = defpackage.w.c((iHashCode6 + (preBookInfo != null ? preBookInfo.hashCode() : 0)) * 37, 37, this.is_switch_item);
        StyleAttributes styleAttributes = this.style_attributes;
        int iHashCode7 = Boolean.hashCode(this.kyc_required) + ((iC2 + (styleAttributes != null ? styleAttributes.hashCode() : 0)) * 37);
        this.hashCode = iHashCode7;
        return iHashCode7;
    }

    /* JADX INFO: renamed from: is_switch_item, reason: from getter */
    public final boolean getIs_switch_item() {
        return this.is_switch_item;
    }

    /* JADX INFO: renamed from: is_wishlisted, reason: from getter */
    public final boolean getIs_wishlisted() {
        return this.is_wishlisted;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("sku_id=", Internal.sanitize(this.sku_id), arrayList);
        com.google.android.gms.internal.ads.a.v("spin_id=", Internal.sanitize(this.spin_id), arrayList);
        com.google.android.gms.internal.ads.a.v("quantity_description=", Internal.sanitize(this.quantity_description), arrayList);
        com.google.android.gms.internal.ads.a.v("display_name=", Internal.sanitize(this.display_name), arrayList);
        com.google.android.gms.internal.ads.a.v("brand_name=", Internal.sanitize(this.brand_name), arrayList);
        if (!this.image_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("image_ids=", Internal.sanitize(this.image_ids), arrayList);
        }
        com.appsflyer.internal.k.y("listing_variant=", arrayList, this.listing_variant);
        com.appsflyer.internal.k.y("super_saver=", arrayList, this.super_saver);
        Price price = this.price;
        if (price != null) {
            arrayList.add("price=" + price);
        }
        com.google.android.gms.internal.ads.a.v("category=", Internal.sanitize(this.category), arrayList);
        Dimensions dimensions = this.dimensions;
        if (dimensions != null) {
            arrayList.add("dimensions=" + dimensions);
        }
        SlotInfo slotInfo = this.slot_info;
        if (slotInfo != null) {
            arrayList.add("slot_info=" + slotInfo);
        }
        CartAllowedQuantity cartAllowedQuantity = this.cart_allowed_quantity;
        if (cartAllowedQuantity != null) {
            arrayList.add("cart_allowed_quantity=" + cartAllowedQuantity);
        }
        Inventory inventory = this.inventory;
        if (inventory != null) {
            arrayList.add("inventory=" + inventory);
        }
        com.appsflyer.internal.k.q(this.weight_in_grams, "weight_in_grams=", arrayList);
        com.appsflyer.internal.k.q(this.volumetric_weight, "volumetric_weight=", arrayList);
        com.google.android.gms.internal.ads.a.v("sub_category_type=", Internal.sanitize(this.sub_category_type), arrayList);
        com.google.android.gms.internal.ads.a.v("secondary_quantity_description=", Internal.sanitize(this.secondary_quantity_description), arrayList);
        com.google.android.gms.internal.ads.a.v("pod_id=", Internal.sanitize(this.pod_id), arrayList);
        if (!this.coupon_less_offers.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("coupon_less_offers=", Internal.sanitize(this.coupon_less_offers), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("short_description=", Internal.sanitize(this.short_description), arrayList);
        com.appsflyer.internal.k.y("external_pharmacy_item=", arrayList, this.external_pharmacy_item);
        com.appsflyer.internal.k.y("rx_required=", arrayList, this.rx_required);
        if (!this.variation_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("variation_tags=", arrayList, this.variation_tags);
        }
        if (!this.medias.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("medias=", arrayList, this.medias);
        }
        if (!this.attribute_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("attribute_tags=", Internal.sanitize(this.attribute_tags), arrayList);
        }
        Rating rating = this.rating;
        if (rating != null) {
            arrayList.add("rating=" + rating);
        }
        Sla sla = this.sla;
        if (sla != null) {
            arrayList.add("sla=" + sla);
        }
        arrayList.add("veg_classifier=" + this.veg_classifier);
        EMIInfo eMIInfo = this.emi_info;
        if (eMIInfo != null) {
            arrayList.add("emi_info=" + eMIInfo);
        }
        if (!this.ai_attribute_tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("ai_attribute_tags=", Internal.sanitize(this.ai_attribute_tags), arrayList);
        }
        com.appsflyer.internal.k.y("is_wishlisted=", arrayList, this.is_wishlisted);
        if (!this.offer_callouts.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offer_callouts=", arrayList, this.offer_callouts);
        }
        StealDealInfo stealDealInfo = this.steal_deal_info;
        if (stealDealInfo != null) {
            arrayList.add("steal_deal_info=" + stealDealInfo);
        }
        if (!this.offer_panels.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offer_panels=", arrayList, this.offer_panels);
        }
        com.google.android.gms.internal.ads.a.v("super_category=", Internal.sanitize(this.super_category), arrayList);
        LoudCallout loudCallout = this.loud_callout;
        if (loudCallout != null) {
            arrayList.add("loud_callout=" + loudCallout);
        }
        PreBookInfo preBookInfo = this.prebook_info;
        if (preBookInfo != null) {
            arrayList.add("prebook_info=" + preBookInfo);
        }
        com.appsflyer.internal.k.y("is_switch_item=", arrayList, this.is_switch_item);
        StyleAttributes styleAttributes = this.style_attributes;
        if (styleAttributes != null) {
            arrayList.add("style_attributes=" + styleAttributes);
        }
        com.appsflyer.internal.k.y("kyc_required=", arrayList, this.kyc_required);
        return CollectionsKt.b0(arrayList, ", ", "Variation{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0018\u0019B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/swiggy/im/v1/Variation$Media;", "Lcom/squareup/wire/Message;", "", "", "id", "thumbnail_id", "Lcom/swiggy/im/v1/Variation$Media$MediaType;", "type", "Lcom/swiggy/im/v1/Variation$Media$AspectRatio;", "aspect_ratio", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/Variation$Media$MediaType;Lcom/swiggy/im/v1/Variation$Media$AspectRatio;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getThumbnail_id", "Lcom/swiggy/im/v1/Variation$Media$MediaType;", "getType", "()Lcom/swiggy/im/v1/Variation$Media$MediaType;", "Lcom/swiggy/im/v1/Variation$Media$AspectRatio;", "getAspect_ratio", "()Lcom/swiggy/im/v1/Variation$Media$AspectRatio;", "MediaType", "AspectRatio", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Media extends Message {

        @NotNull
        public static final ProtoAdapter<Media> ADAPTER = new s6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Media.class), "type.googleapis.com/swiggy.im.v1.Variation.Media", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.im.v1.Variation$Media$AspectRatio#ADAPTER", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final AspectRatio aspect_ratio;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "thumbnailId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String thumbnail_id;

        @WireField(adapter = "com.swiggy.im.v1.Variation$Media$MediaType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final MediaType type;

        public /* synthetic */ Media(String str, String str2, MediaType mediaType, AspectRatio aspectRatio, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? MediaType.MEDIA_TYPE_INVALID.INSTANCE : mediaType, (i2 & 8) != 0 ? null : aspectRatio, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Media a(Media media, AspectRatio aspectRatio, ByteString byteString) {
            String str = media.id;
            String str2 = media.thumbnail_id;
            MediaType mediaType = media.type;
            media.getClass();
            return new Media(str, str2, mediaType, aspectRatio, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Media)) {
                return false;
            }
            Media media = (Media) obj;
            return Intrinsics.e(unknownFields(), media.unknownFields()) && Intrinsics.e(this.id, media.id) && Intrinsics.e(this.thumbnail_id, media.thumbnail_id) && Intrinsics.e(this.type, media.type) && Intrinsics.e(this.aspect_ratio, media.aspect_ratio);
        }

        public final AspectRatio getAspect_ratio() {
            return this.aspect_ratio;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getThumbnail_id() {
            return this.thumbnail_id;
        }

        @NotNull
        public final MediaType getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = (this.type.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.thumbnail_id)) * 37;
            AspectRatio aspectRatio = this.aspect_ratio;
            int iHashCode2 = iHashCode + (aspectRatio != null ? aspectRatio.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("thumbnail_id=", Internal.sanitize(this.thumbnail_id), arrayList);
            arrayList.add("type=" + this.type);
            AspectRatio aspectRatio = this.aspect_ratio;
            if (aspectRatio != null) {
                arrayList.add("aspect_ratio=" + aspectRatio);
            }
            return CollectionsKt.b0(arrayList, ", ", "Media{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/Variation$Media$MediaType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MEDIA_TYPE_INVALID", "MEDIA_TYPE_IMAGE", "MEDIA_TYPE_VIDEO", "Unrecognized", "Lcom/swiggy/im/v1/Variation$Media$MediaType$MEDIA_TYPE_IMAGE;", "Lcom/swiggy/im/v1/Variation$Media$MediaType$MEDIA_TYPE_INVALID;", "Lcom/swiggy/im/v1/Variation$Media$MediaType$MEDIA_TYPE_VIDEO;", "Lcom/swiggy/im/v1/Variation$Media$MediaType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class MediaType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<MediaType> ADAPTER = new t6(kotlin.jvm.internal.q.a(MediaType.class), Syntax.PROTO_3, MEDIA_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26880a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$Media$MediaType$MEDIA_TYPE_IMAGE;", "Lcom/swiggy/im/v1/Variation$Media$MediaType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class MEDIA_TYPE_IMAGE extends MediaType {

                @NotNull
                public static final MEDIA_TYPE_IMAGE INSTANCE = new MEDIA_TYPE_IMAGE();

                private MEDIA_TYPE_IMAGE() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof MEDIA_TYPE_IMAGE);
                }

                public final int hashCode() {
                    return 1946190716;
                }

                public final String toString() {
                    return "MEDIA_TYPE_IMAGE";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$Media$MediaType$MEDIA_TYPE_INVALID;", "Lcom/swiggy/im/v1/Variation$Media$MediaType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class MEDIA_TYPE_INVALID extends MediaType {

                @NotNull
                public static final MEDIA_TYPE_INVALID INSTANCE = new MEDIA_TYPE_INVALID();

                private MEDIA_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof MEDIA_TYPE_INVALID);
                }

                public final int hashCode() {
                    return 2026357720;
                }

                public final String toString() {
                    return "MEDIA_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$Media$MediaType$MEDIA_TYPE_VIDEO;", "Lcom/swiggy/im/v1/Variation$Media$MediaType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class MEDIA_TYPE_VIDEO extends MediaType {

                @NotNull
                public static final MEDIA_TYPE_VIDEO INSTANCE = new MEDIA_TYPE_VIDEO();

                private MEDIA_TYPE_VIDEO() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof MEDIA_TYPE_VIDEO);
                }

                public final int hashCode() {
                    return 1958080156;
                }

                public final String toString() {
                    return "MEDIA_TYPE_VIDEO";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/Variation$Media$MediaType$Unrecognized;", "Lcom/swiggy/im/v1/Variation$Media$MediaType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends MediaType {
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

                @Override // com.swiggy.im.v1.Variation.Media.MediaType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26912a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private MediaType(int i2) {
                this.f26880a = i2;
            }

            @NotNull
            public static final MediaType fromValue(int i2) {
                if (i2 == 0) {
                    return MEDIA_TYPE_INVALID.INSTANCE;
                }
                if (i2 != 1) {
                    return i2 != 2 ? new Unrecognized(i2) : MEDIA_TYPE_VIDEO.INSTANCE;
                }
                return MEDIA_TYPE_IMAGE.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26912a() {
                return this.f26880a;
            }

            public /* synthetic */ MediaType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/Variation$Media$AspectRatio;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(IILokio/ByteString;)V", "I", "getWidth", "()I", "getHeight", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class AspectRatio extends Message {

            @NotNull
            public static final ProtoAdapter<AspectRatio> ADAPTER = new r6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AspectRatio.class), "type.googleapis.com/swiggy.im.v1.Variation.Media.AspectRatio", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final int height;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final int width;

            public /* synthetic */ AspectRatio(int i2, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
                this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? ByteString.f88811d : byteString);
            }

            public static AspectRatio a(AspectRatio aspectRatio, ByteString byteString) {
                int i2 = aspectRatio.width;
                int i3 = aspectRatio.height;
                aspectRatio.getClass();
                return new AspectRatio(i2, i3, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof AspectRatio)) {
                    return false;
                }
                AspectRatio aspectRatio = (AspectRatio) obj;
                return Intrinsics.e(unknownFields(), aspectRatio.unknownFields()) && this.width == aspectRatio.width && this.height == aspectRatio.height;
            }

            public final int getHeight() {
                return this.height;
            }

            public final int getWidth() {
                return this.width;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = Integer.hashCode(this.height) + androidx.camera.camera2.internal.l.b(this.width, unknownFields().hashCode() * 37, 37);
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
                com.appsflyer.internal.k.q(this.width, "width=", arrayList);
                com.appsflyer.internal.k.q(this.height, "height=", arrayList);
                return CollectionsKt.b0(arrayList, ", ", "AspectRatio{", "}", null, 56);
            }

            public AspectRatio() {
                this(0, 0, null, 7, null);
            }

            public AspectRatio(int i2, int i3, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.width = i2;
                this.height = i3;
            }
        }

        public Media() {
            this(null, null, null, null, null, 31, null);
        }

        public Media(@NotNull String str, @NotNull String str2, @NotNull MediaType mediaType, AspectRatio aspectRatio, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.thumbnail_id = str2;
            this.type = mediaType;
            this.aspect_ratio = aspectRatio;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 Bc\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014¨\u0006!"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferCallout;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "sub_text", "text_color", "sub_text_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "background_image_id", "Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType;", "type", "offer_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getSub_text", "getText_color", "getSub_text_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getBackground_image_id", "Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType;", "getType", "()Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType;", "getOffer_id", "OfferCalloutType", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class OfferCallout extends Message {

        @NotNull
        public static final ProtoAdapter<OfferCallout> ADAPTER = new u6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferCallout.class), "type.googleapis.com/swiggy.im.v1.Variation.OfferCallout", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String background_image_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        @NotNull
        private final String offer_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String sub_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String sub_text_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String text_color;

        @WireField(adapter = "com.swiggy.im.v1.Variation$OfferCallout$OfferCalloutType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final OfferCalloutType type;

        public /* synthetic */ OfferCallout(String str, String str2, String str3, String str4, Cta cta, String str5, OfferCalloutType offerCalloutType, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? OfferCalloutType.OFFER_CALLOUT_TYPE_INVALID.INSTANCE : offerCalloutType, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
        }

        public static OfferCallout a(OfferCallout offerCallout, Cta cta, ByteString byteString) {
            String str = offerCallout.text;
            String str2 = offerCallout.sub_text;
            String str3 = offerCallout.text_color;
            String str4 = offerCallout.sub_text_color;
            String str5 = offerCallout.background_image_id;
            OfferCalloutType offerCalloutType = offerCallout.type;
            String str6 = offerCallout.offer_id;
            offerCallout.getClass();
            return new OfferCallout(str, str2, str3, str4, cta, str5, offerCalloutType, str6, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OfferCallout)) {
                return false;
            }
            OfferCallout offerCallout = (OfferCallout) obj;
            return Intrinsics.e(unknownFields(), offerCallout.unknownFields()) && Intrinsics.e(this.text, offerCallout.text) && Intrinsics.e(this.sub_text, offerCallout.sub_text) && Intrinsics.e(this.text_color, offerCallout.text_color) && Intrinsics.e(this.sub_text_color, offerCallout.sub_text_color) && Intrinsics.e(this.cta, offerCallout.cta) && Intrinsics.e(this.background_image_id, offerCallout.background_image_id) && Intrinsics.e(this.type, offerCallout.type) && Intrinsics.e(this.offer_id, offerCallout.offer_id);
        }

        @NotNull
        public final String getBackground_image_id() {
            return this.background_image_id;
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getOffer_id() {
            return this.offer_id;
        }

        @NotNull
        public final String getSub_text() {
            return this.sub_text;
        }

        @NotNull
        public final String getSub_text_color() {
            return this.sub_text_color;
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
        public final OfferCalloutType getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.sub_text), 37, this.text_color), 37, this.sub_text_color);
            Cta cta = this.cta;
            int iHashCode = this.offer_id.hashCode() + ((this.type.hashCode() + defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.background_image_id)) * 37);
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
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("sub_text_color=", Internal.sanitize(this.sub_text_color), arrayList);
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("background_image_id=", Internal.sanitize(this.background_image_id), arrayList);
            arrayList.add("type=" + this.type);
            com.google.android.gms.internal.ads.a.v("offer_id=", Internal.sanitize(this.offer_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "OfferCallout{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OFFER_CALLOUT_TYPE_INVALID", "OFFER_CALLOUT_TYPE_BXGY", "Unrecognized", "Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType$OFFER_CALLOUT_TYPE_BXGY;", "Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType$OFFER_CALLOUT_TYPE_INVALID;", "Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class OfferCalloutType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<OfferCalloutType> ADAPTER = new v6(kotlin.jvm.internal.q.a(OfferCalloutType.class), Syntax.PROTO_3, OFFER_CALLOUT_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26881a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType$OFFER_CALLOUT_TYPE_BXGY;", "Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class OFFER_CALLOUT_TYPE_BXGY extends OfferCalloutType {

                @NotNull
                public static final OFFER_CALLOUT_TYPE_BXGY INSTANCE = new OFFER_CALLOUT_TYPE_BXGY();

                private OFFER_CALLOUT_TYPE_BXGY() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof OFFER_CALLOUT_TYPE_BXGY);
                }

                public final int hashCode() {
                    return 1136513220;
                }

                public final String toString() {
                    return "OFFER_CALLOUT_TYPE_BXGY";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType$OFFER_CALLOUT_TYPE_INVALID;", "Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class OFFER_CALLOUT_TYPE_INVALID extends OfferCalloutType {

                @NotNull
                public static final OFFER_CALLOUT_TYPE_INVALID INSTANCE = new OFFER_CALLOUT_TYPE_INVALID();

                private OFFER_CALLOUT_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof OFFER_CALLOUT_TYPE_INVALID);
                }

                public final int hashCode() {
                    return -2012344485;
                }

                public final String toString() {
                    return "OFFER_CALLOUT_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType$Unrecognized;", "Lcom/swiggy/im/v1/Variation$OfferCallout$OfferCalloutType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends OfferCalloutType {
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

                @Override // com.swiggy.im.v1.Variation.OfferCallout.OfferCalloutType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26912a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private OfferCalloutType(int i2) {
                this.f26881a = i2;
            }

            @NotNull
            public static final OfferCalloutType fromValue(int i2) {
                if (i2 != 0) {
                    return i2 != 1 ? new Unrecognized(i2) : OFFER_CALLOUT_TYPE_BXGY.INSTANCE;
                }
                return OFFER_CALLOUT_TYPE_INVALID.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26912a() {
                return this.f26881a;
            }

            public /* synthetic */ OfferCalloutType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public OfferCallout() {
            this(null, null, null, null, null, null, null, null, null, 511, null);
        }

        public OfferCallout(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Cta cta, @NotNull String str5, @NotNull OfferCalloutType offerCalloutType, @NotNull String str6, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.sub_text = str2;
            this.text_color = str3;
            this.sub_text_color = str4;
            this.cta = cta;
            this.background_image_id = str5;
            this.type = offerCalloutType;
            this.offer_id = str6;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()Bu\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b#\u0010$R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferPanel;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "type", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "sub_text", "text_color", "sub_text_color", "offer_value", "", "icons", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/im/v1/Variation$OfferPanel$AdditionalInfo;", "additional_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/im/v1/Variation$OfferPanel$AdditionalInfo;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "getType", "()Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getSub_text", "getText_color", "getSub_text_color", "getOffer_value", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/im/v1/Variation$OfferPanel$AdditionalInfo;", "getAdditional_info", "()Lcom/swiggy/im/v1/Variation$OfferPanel$AdditionalInfo;", "Ljava/util/List;", "getIcons", "()Ljava/util/List;", "OfferType", "AdditionalInfo", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class OfferPanel extends Message {

        @NotNull
        public static final ProtoAdapter<OfferPanel> ADAPTER = new x6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferPanel.class), "type.googleapis.com/swiggy.im.v1.Variation.OfferPanel", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.im.v1.Variation$OfferPanel$AdditionalInfo#ADAPTER", jsonName = "additionalInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final AdditionalInfo additional_info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
        @NotNull
        private final List<String> icons;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String offer_value;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String sub_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String sub_text_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String text_color;

        @WireField(adapter = "com.swiggy.im.v1.Variation$OfferPanel$OfferType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final OfferType type;

        public OfferPanel(OfferType offerType, String str, String str2, String str3, String str4, String str5, List list, Cta cta, AdditionalInfo additionalInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? OfferType.OFFER_TYPE_INVALID.INSTANCE : offerType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? null : additionalInfo, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
        }

        public static OfferPanel a(OfferPanel offerPanel, Cta cta, AdditionalInfo additionalInfo, ByteString byteString) {
            OfferType offerType = offerPanel.type;
            String str = offerPanel.text;
            String str2 = offerPanel.sub_text;
            String str3 = offerPanel.text_color;
            String str4 = offerPanel.sub_text_color;
            String str5 = offerPanel.offer_value;
            List<String> list = offerPanel.icons;
            offerPanel.getClass();
            return new OfferPanel(offerType, str, str2, str3, str4, str5, list, cta, additionalInfo, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OfferPanel)) {
                return false;
            }
            OfferPanel offerPanel = (OfferPanel) obj;
            return Intrinsics.e(unknownFields(), offerPanel.unknownFields()) && Intrinsics.e(this.type, offerPanel.type) && Intrinsics.e(this.text, offerPanel.text) && Intrinsics.e(this.sub_text, offerPanel.sub_text) && Intrinsics.e(this.text_color, offerPanel.text_color) && Intrinsics.e(this.sub_text_color, offerPanel.sub_text_color) && Intrinsics.e(this.offer_value, offerPanel.offer_value) && Intrinsics.e(this.icons, offerPanel.icons) && Intrinsics.e(this.cta, offerPanel.cta) && Intrinsics.e(this.additional_info, offerPanel.additional_info);
        }

        public final AdditionalInfo getAdditional_info() {
            return this.additional_info;
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final List<String> getIcons() {
            return this.icons;
        }

        @NotNull
        public final String getOffer_value() {
            return this.offer_value;
        }

        @NotNull
        public final String getSub_text() {
            return this.sub_text;
        }

        @NotNull
        public final String getSub_text_color() {
            return this.sub_text_color;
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
        public final OfferType getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.text), 37, this.sub_text), 37, this.text_color), 37, this.sub_text_color), 37, this.offer_value), 37, this.icons);
            Cta cta = this.cta;
            int iHashCode = (iD + (cta != null ? cta.hashCode() : 0)) * 37;
            AdditionalInfo additionalInfo = this.additional_info;
            int iHashCode2 = iHashCode + (additionalInfo != null ? additionalInfo.hashCode() : 0);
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
            arrayList.add("type=" + this.type);
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("sub_text_color=", Internal.sanitize(this.sub_text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("offer_value=", Internal.sanitize(this.offer_value), arrayList);
            if (!this.icons.isEmpty()) {
                com.google.android.gms.internal.ads.a.v("icons=", Internal.sanitize(this.icons), arrayList);
            }
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            AdditionalInfo additionalInfo = this.additional_info;
            if (additionalInfo != null) {
                arrayList.add("additional_info=" + additionalInfo);
            }
            return CollectionsKt.b0(arrayList, ", ", "OfferPanel{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OFFER_TYPE_INVALID", "OFFER_TYPE_EMI", "OFFER_TYPE_PAYMENT_OFFER", "OFFER_TYPE_COUPON", "OFFER_TYPE_CARD_CASHBACK", "Unrecognized", "Companion", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$OFFER_TYPE_CARD_CASHBACK;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$OFFER_TYPE_COUPON;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$OFFER_TYPE_EMI;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$OFFER_TYPE_INVALID;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$OFFER_TYPE_PAYMENT_OFFER;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class OfferType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<OfferType> ADAPTER = new y6(kotlin.jvm.internal.q.a(OfferType.class), Syntax.PROTO_3, OFFER_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26882a;

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Companion {
                public static OfferType a(int i2) {
                    if (i2 == 0) {
                        return OFFER_TYPE_INVALID.INSTANCE;
                    }
                    if (i2 == 1) {
                        return OFFER_TYPE_EMI.INSTANCE;
                    }
                    if (i2 == 2) {
                        return OFFER_TYPE_PAYMENT_OFFER.INSTANCE;
                    }
                    if (i2 != 3) {
                        return i2 != 4 ? new Unrecognized(i2) : OFFER_TYPE_CARD_CASHBACK.INSTANCE;
                    }
                    return OFFER_TYPE_COUPON.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$OFFER_TYPE_CARD_CASHBACK;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class OFFER_TYPE_CARD_CASHBACK extends OfferType {

                @NotNull
                public static final OFFER_TYPE_CARD_CASHBACK INSTANCE = new OFFER_TYPE_CARD_CASHBACK();

                private OFFER_TYPE_CARD_CASHBACK() {
                    super(4, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof OFFER_TYPE_CARD_CASHBACK);
                }

                public final int hashCode() {
                    return 1993015828;
                }

                public final String toString() {
                    return "OFFER_TYPE_CARD_CASHBACK";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$OFFER_TYPE_COUPON;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class OFFER_TYPE_COUPON extends OfferType {

                @NotNull
                public static final OFFER_TYPE_COUPON INSTANCE = new OFFER_TYPE_COUPON();

                private OFFER_TYPE_COUPON() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof OFFER_TYPE_COUPON);
                }

                public final int hashCode() {
                    return -640220325;
                }

                public final String toString() {
                    return "OFFER_TYPE_COUPON";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$OFFER_TYPE_EMI;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class OFFER_TYPE_EMI extends OfferType {

                @NotNull
                public static final OFFER_TYPE_EMI INSTANCE = new OFFER_TYPE_EMI();

                private OFFER_TYPE_EMI() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof OFFER_TYPE_EMI);
                }

                public final int hashCode() {
                    return -677041780;
                }

                public final String toString() {
                    return "OFFER_TYPE_EMI";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$OFFER_TYPE_INVALID;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class OFFER_TYPE_INVALID extends OfferType {

                @NotNull
                public static final OFFER_TYPE_INVALID INSTANCE = new OFFER_TYPE_INVALID();

                private OFFER_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof OFFER_TYPE_INVALID);
                }

                public final int hashCode() {
                    return -1665061566;
                }

                public final String toString() {
                    return "OFFER_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$OFFER_TYPE_PAYMENT_OFFER;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class OFFER_TYPE_PAYMENT_OFFER extends OfferType {

                @NotNull
                public static final OFFER_TYPE_PAYMENT_OFFER INSTANCE = new OFFER_TYPE_PAYMENT_OFFER();

                private OFFER_TYPE_PAYMENT_OFFER() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof OFFER_TYPE_PAYMENT_OFFER);
                }

                public final int hashCode() {
                    return -1510542898;
                }

                public final String toString() {
                    return "OFFER_TYPE_PAYMENT_OFFER";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType$Unrecognized;", "Lcom/swiggy/im/v1/Variation$OfferPanel$OfferType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends OfferType {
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

                @Override // com.swiggy.im.v1.Variation.OfferPanel.OfferType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26912a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private OfferType(int i2) {
                this.f26882a = i2;
            }

            @NotNull
            public static final OfferType fromValue(int i2) {
                return Companion.a(i2);
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26912a() {
                return this.f26882a;
            }

            public /* synthetic */ OfferType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/im/v1/Variation$OfferPanel$AdditionalInfo;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "background_color", "offer_value", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_color", "getBackground_color", "getOffer_value", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class AdditionalInfo extends Message {

            @NotNull
            public static final ProtoAdapter<AdditionalInfo> ADAPTER = new w6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AdditionalInfo.class), "type.googleapis.com/swiggy.im.v1.Variation.OfferPanel.AdditionalInfo", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String background_color;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final String offer_value;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String text;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String text_color;

            public /* synthetic */ AdditionalInfo(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
            }

            public static AdditionalInfo a(AdditionalInfo additionalInfo, ByteString byteString) {
                String str = additionalInfo.text;
                String str2 = additionalInfo.text_color;
                String str3 = additionalInfo.background_color;
                String str4 = additionalInfo.offer_value;
                additionalInfo.getClass();
                return new AdditionalInfo(str, str2, str3, str4, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof AdditionalInfo)) {
                    return false;
                }
                AdditionalInfo additionalInfo = (AdditionalInfo) obj;
                return Intrinsics.e(unknownFields(), additionalInfo.unknownFields()) && Intrinsics.e(this.text, additionalInfo.text) && Intrinsics.e(this.text_color, additionalInfo.text_color) && Intrinsics.e(this.background_color, additionalInfo.background_color) && Intrinsics.e(this.offer_value, additionalInfo.offer_value);
            }

            @NotNull
            public final String getBackground_color() {
                return this.background_color;
            }

            @NotNull
            public final String getOffer_value() {
                return this.offer_value;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            @NotNull
            public final String getText_color() {
                return this.text_color;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.offer_value.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.text_color), 37, this.background_color);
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
                com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
                com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
                com.google.android.gms.internal.ads.a.v("offer_value=", Internal.sanitize(this.offer_value), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "AdditionalInfo{", "}", null, 56);
            }

            public AdditionalInfo() {
                this(null, null, null, null, null, 31, null);
            }

            public AdditionalInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.text = str;
                this.text_color = str2;
                this.background_color = str3;
                this.offer_value = str4;
            }
        }

        public OfferPanel() {
            this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        }

        public OfferPanel(@NotNull OfferType offerType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<String> list, Cta cta, AdditionalInfo additionalInfo, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.type = offerType;
            this.text = str;
            this.sub_text = str2;
            this.text_color = str3;
            this.sub_text_color = str4;
            this.offer_value = str5;
            this.cta = cta;
            this.additional_info = additionalInfo;
            this.icons = Internal.immutableCopyOf("icons", list);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0006)*+,-.Bo\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(¨\u0006/"}, d2 = {"Lcom/swiggy/im/v1/Variation$Price;", "Lcom/squareup/wire/Message;", "", "Lcom/google/type/Money;", "mrp", "offer_price", "", "unit_level_price", "discount_value", "Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", PaymentConstants.OFFER_APPLIED, "Lcom/swiggy/im/v1/Variation$Price$MaxSaverPrice;", "max_saver_price", "Lcom/swiggy/im/v1/Variation$Price$FlashSalePriceDetails;", "flash_sale_price_details", "Lcom/swiggy/im/v1/Variation$Price$SalePrice;", "sale_price", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/google/type/Money;Lcom/google/type/Money;Ljava/lang/String;Lcom/google/type/Money;Lcom/swiggy/im/v1/Variation$Price$OfferApplied;Lcom/swiggy/im/v1/Variation$Price$MaxSaverPrice;Lcom/swiggy/im/v1/Variation$Price$FlashSalePriceDetails;Lcom/swiggy/im/v1/Variation$Price$SalePrice;Lokio/ByteString;)V", "Lcom/google/type/Money;", "getMrp", "()Lcom/google/type/Money;", "getOffer_price", "Ljava/lang/String;", "getUnit_level_price", "()Ljava/lang/String;", "getDiscount_value", "Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", "getOffer_applied", "()Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", "Lcom/swiggy/im/v1/Variation$Price$MaxSaverPrice;", "getMax_saver_price", "()Lcom/swiggy/im/v1/Variation$Price$MaxSaverPrice;", "Lcom/swiggy/im/v1/Variation$Price$FlashSalePriceDetails;", "getFlash_sale_price_details", "()Lcom/swiggy/im/v1/Variation$Price$FlashSalePriceDetails;", "Lcom/swiggy/im/v1/Variation$Price$SalePrice;", "getSale_price", "()Lcom/swiggy/im/v1/Variation$Price$SalePrice;", "OfferApplied", "MaxSaverPrice", "FlashSalePriceDetails", "SalePrice", "PassPriceDetails", "SalePriceType", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Price extends Message {

        @NotNull
        public static final ProtoAdapter<Price> ADAPTER = new b7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Price.class), "type.googleapis.com/swiggy.im.v1.Variation.Price", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.google.type.Money#ADAPTER", jsonName = "discountValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Money discount_value;

        @WireField(adapter = "com.swiggy.im.v1.Variation$Price$FlashSalePriceDetails#ADAPTER", jsonName = "flashSalePriceDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final FlashSalePriceDetails flash_sale_price_details;

        @WireField(adapter = "com.swiggy.im.v1.Variation$Price$MaxSaverPrice#ADAPTER", jsonName = "maxSaverPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final MaxSaverPrice max_saver_price;

        @WireField(adapter = "com.google.type.Money#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Money mrp;

        @WireField(adapter = "com.swiggy.im.v1.Variation$Price$OfferApplied#ADAPTER", jsonName = "offerApplied", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final OfferApplied offer_applied;

        @WireField(adapter = "com.google.type.Money#ADAPTER", jsonName = "offerPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Money offer_price;

        @WireField(adapter = "com.swiggy.im.v1.Variation$Price$SalePrice#ADAPTER", jsonName = "salePrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final SalePrice sale_price;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unitLevelPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String unit_level_price;

        public /* synthetic */ Price(Money money, Money money2, String str, Money money3, OfferApplied offerApplied, MaxSaverPrice maxSaverPrice, FlashSalePriceDetails flashSalePriceDetails, SalePrice salePrice, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : money, (i2 & 2) != 0 ? null : money2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : money3, (i2 & 16) != 0 ? null : offerApplied, (i2 & 32) != 0 ? null : maxSaverPrice, (i2 & 64) != 0 ? null : flashSalePriceDetails, (i2 & 128) != 0 ? null : salePrice, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
        }

        public static Price a(Price price, Money money, Money money2, Money money3, OfferApplied offerApplied, MaxSaverPrice maxSaverPrice, FlashSalePriceDetails flashSalePriceDetails, SalePrice salePrice, ByteString byteString) {
            String str = price.unit_level_price;
            price.getClass();
            return new Price(money, money2, str, money3, offerApplied, maxSaverPrice, flashSalePriceDetails, salePrice, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Price)) {
                return false;
            }
            Price price = (Price) obj;
            return Intrinsics.e(unknownFields(), price.unknownFields()) && Intrinsics.e(this.mrp, price.mrp) && Intrinsics.e(this.offer_price, price.offer_price) && Intrinsics.e(this.unit_level_price, price.unit_level_price) && Intrinsics.e(this.discount_value, price.discount_value) && Intrinsics.e(this.offer_applied, price.offer_applied) && Intrinsics.e(this.max_saver_price, price.max_saver_price) && Intrinsics.e(this.flash_sale_price_details, price.flash_sale_price_details) && Intrinsics.e(this.sale_price, price.sale_price);
        }

        public final Money getDiscount_value() {
            return this.discount_value;
        }

        public final FlashSalePriceDetails getFlash_sale_price_details() {
            return this.flash_sale_price_details;
        }

        public final MaxSaverPrice getMax_saver_price() {
            return this.max_saver_price;
        }

        public final Money getMrp() {
            return this.mrp;
        }

        public final OfferApplied getOffer_applied() {
            return this.offer_applied;
        }

        public final Money getOffer_price() {
            return this.offer_price;
        }

        public final SalePrice getSale_price() {
            return this.sale_price;
        }

        @NotNull
        public final String getUnit_level_price() {
            return this.unit_level_price;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Money money = this.mrp;
            int iHashCode2 = (iHashCode + (money != null ? money.hashCode() : 0)) * 37;
            Money money2 = this.offer_price;
            int iB = defpackage.w.b((iHashCode2 + (money2 != null ? money2.hashCode() : 0)) * 37, 37, this.unit_level_price);
            Money money3 = this.discount_value;
            int iHashCode3 = (iB + (money3 != null ? money3.hashCode() : 0)) * 37;
            OfferApplied offerApplied = this.offer_applied;
            int iHashCode4 = (iHashCode3 + (offerApplied != null ? offerApplied.hashCode() : 0)) * 37;
            MaxSaverPrice maxSaverPrice = this.max_saver_price;
            int iHashCode5 = (iHashCode4 + (maxSaverPrice != null ? maxSaverPrice.hashCode() : 0)) * 37;
            FlashSalePriceDetails flashSalePriceDetails = this.flash_sale_price_details;
            int iHashCode6 = (iHashCode5 + (flashSalePriceDetails != null ? flashSalePriceDetails.hashCode() : 0)) * 37;
            SalePrice salePrice = this.sale_price;
            int iHashCode7 = iHashCode6 + (salePrice != null ? salePrice.hashCode() : 0);
            this.hashCode = iHashCode7;
            return iHashCode7;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            Money money = this.mrp;
            if (money != null) {
                com.google.android.gms.internal.ads.a.q("mrp=", money, arrayList);
            }
            Money money2 = this.offer_price;
            if (money2 != null) {
                com.google.android.gms.internal.ads.a.q("offer_price=", money2, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("unit_level_price=", Internal.sanitize(this.unit_level_price), arrayList);
            Money money3 = this.discount_value;
            if (money3 != null) {
                com.google.android.gms.internal.ads.a.q("discount_value=", money3, arrayList);
            }
            OfferApplied offerApplied = this.offer_applied;
            if (offerApplied != null) {
                arrayList.add("offer_applied=" + offerApplied);
            }
            MaxSaverPrice maxSaverPrice = this.max_saver_price;
            if (maxSaverPrice != null) {
                arrayList.add("max_saver_price=" + maxSaverPrice);
            }
            FlashSalePriceDetails flashSalePriceDetails = this.flash_sale_price_details;
            if (flashSalePriceDetails != null) {
                arrayList.add("flash_sale_price_details=" + flashSalePriceDetails);
            }
            SalePrice salePrice = this.sale_price;
            if (salePrice != null) {
                arrayList.add("sale_price=" + salePrice);
            }
            return CollectionsKt.b0(arrayList, ", ", "Price{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/im/v1/Variation$Price$SalePriceType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SALE_PRICE_TYPE_INVALID", "SALE_PRICE_TYPE_ITEM_PASS", "Unrecognized", "Lcom/swiggy/im/v1/Variation$Price$SalePriceType$SALE_PRICE_TYPE_INVALID;", "Lcom/swiggy/im/v1/Variation$Price$SalePriceType$SALE_PRICE_TYPE_ITEM_PASS;", "Lcom/swiggy/im/v1/Variation$Price$SalePriceType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class SalePriceType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<SalePriceType> ADAPTER = new i7(kotlin.jvm.internal.q.a(SalePriceType.class), Syntax.PROTO_3, SALE_PRICE_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26883a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$Price$SalePriceType$SALE_PRICE_TYPE_INVALID;", "Lcom/swiggy/im/v1/Variation$Price$SalePriceType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class SALE_PRICE_TYPE_INVALID extends SalePriceType {

                @NotNull
                public static final SALE_PRICE_TYPE_INVALID INSTANCE = new SALE_PRICE_TYPE_INVALID();

                private SALE_PRICE_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof SALE_PRICE_TYPE_INVALID);
                }

                public final int hashCode() {
                    return -1921722088;
                }

                public final String toString() {
                    return "SALE_PRICE_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$Price$SalePriceType$SALE_PRICE_TYPE_ITEM_PASS;", "Lcom/swiggy/im/v1/Variation$Price$SalePriceType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class SALE_PRICE_TYPE_ITEM_PASS extends SalePriceType {

                @NotNull
                public static final SALE_PRICE_TYPE_ITEM_PASS INSTANCE = new SALE_PRICE_TYPE_ITEM_PASS();

                private SALE_PRICE_TYPE_ITEM_PASS() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof SALE_PRICE_TYPE_ITEM_PASS);
                }

                public final int hashCode() {
                    return 86582462;
                }

                public final String toString() {
                    return "SALE_PRICE_TYPE_ITEM_PASS";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/Variation$Price$SalePriceType$Unrecognized;", "Lcom/swiggy/im/v1/Variation$Price$SalePriceType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends SalePriceType {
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

                @Override // com.swiggy.im.v1.Variation.Price.SalePriceType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26912a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private SalePriceType(int i2) {
                this.f26883a = i2;
            }

            @NotNull
            public static final SalePriceType fromValue(int i2) {
                if (i2 != 0) {
                    return i2 != 1 ? new Unrecognized(i2) : SALE_PRICE_TYPE_ITEM_PASS.INSTANCE;
                }
                return SALE_PRICE_TYPE_INVALID.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26912a() {
                return this.f26883a;
            }

            public /* synthetic */ SalePriceType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", "Lcom/squareup/wire/Message;", "", "", "listing_description", "", "super_offer", "", "mov_threshold", "", "Lcom/swiggy/im/v1/Variation$Price$OfferApplied$OfferHighlight;", "offer_highlights", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZILjava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getListing_description", "()Ljava/lang/String;", "Z", "getSuper_offer", "()Z", "I", "getMov_threshold", "()I", "Ljava/util/List;", "getOffer_highlights", "()Ljava/util/List;", "OfferHighlight", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class OfferApplied extends Message {

            @NotNull
            public static final ProtoAdapter<OfferApplied> ADAPTER = new e7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferApplied.class), "type.googleapis.com/swiggy.im.v1.Variation.Price.OfferApplied", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "listingDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String listing_description;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "movThreshold", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            private final int mov_threshold;

            @WireField(adapter = "com.swiggy.im.v1.Variation$Price$OfferApplied$OfferHighlight#ADAPTER", jsonName = "offerHighlights", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
            @NotNull
            private final List<OfferHighlight> offer_highlights;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "superOffer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final boolean super_offer;

            public OfferApplied(String str, boolean z, int i2, List list, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? EmptyList.f87280a : list, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
            }

            public static OfferApplied a(OfferApplied offerApplied, List list, ByteString byteString) {
                String str = offerApplied.listing_description;
                boolean z = offerApplied.super_offer;
                int i2 = offerApplied.mov_threshold;
                offerApplied.getClass();
                return new OfferApplied(str, z, i2, list, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof OfferApplied)) {
                    return false;
                }
                OfferApplied offerApplied = (OfferApplied) obj;
                return Intrinsics.e(unknownFields(), offerApplied.unknownFields()) && Intrinsics.e(this.listing_description, offerApplied.listing_description) && this.super_offer == offerApplied.super_offer && this.mov_threshold == offerApplied.mov_threshold && Intrinsics.e(this.offer_highlights, offerApplied.offer_highlights);
            }

            @NotNull
            public final String getListing_description() {
                return this.listing_description;
            }

            public final int getMov_threshold() {
                return this.mov_threshold;
            }

            @NotNull
            public final List<OfferHighlight> getOffer_highlights() {
                return this.offer_highlights;
            }

            public final boolean getSuper_offer() {
                return this.super_offer;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.offer_highlights.hashCode() + androidx.camera.camera2.internal.l.b(this.mov_threshold, defpackage.w.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.listing_description), 37, this.super_offer), 37);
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
                com.google.android.gms.internal.ads.a.v("listing_description=", Internal.sanitize(this.listing_description), arrayList);
                com.appsflyer.internal.k.y("super_offer=", arrayList, this.super_offer);
                com.appsflyer.internal.k.q(this.mov_threshold, "mov_threshold=", arrayList);
                if (!this.offer_highlights.isEmpty()) {
                    com.google.android.gms.internal.ads.a.w("offer_highlights=", arrayList, this.offer_highlights);
                }
                return CollectionsKt.b0(arrayList, ", ", "OfferApplied{", "}", null, 56);
            }

            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/Variation$Price$OfferApplied$OfferHighlight;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_color", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class OfferHighlight extends Message {

                @NotNull
                public static final ProtoAdapter<OfferHighlight> ADAPTER = new f7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferHighlight.class), "type.googleapis.com/swiggy.im.v1.Variation.Price.OfferApplied.OfferHighlight", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
                private static final long serialVersionUID = 0;

                @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
                @NotNull
                private final String text;

                @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
                @NotNull
                private final String text_color;

                public /* synthetic */ OfferHighlight(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
                }

                public static OfferHighlight a(OfferHighlight offerHighlight, ByteString byteString) {
                    String str = offerHighlight.text;
                    String str2 = offerHighlight.text_color;
                    offerHighlight.getClass();
                    return new OfferHighlight(str, str2, byteString);
                }

                public final boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (!(obj instanceof OfferHighlight)) {
                        return false;
                    }
                    OfferHighlight offerHighlight = (OfferHighlight) obj;
                    return Intrinsics.e(unknownFields(), offerHighlight.unknownFields()) && Intrinsics.e(this.text, offerHighlight.text) && Intrinsics.e(this.text_color, offerHighlight.text_color);
                }

                @NotNull
                public final String getText() {
                    return this.text;
                }

                @NotNull
                public final String getText_color() {
                    return this.text_color;
                }

                public final int hashCode() {
                    int i2 = this.hashCode;
                    if (i2 != 0) {
                        return i2;
                    }
                    int iHashCode = this.text_color.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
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
                    com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                    com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
                    return CollectionsKt.b0(arrayList, ", ", "OfferHighlight{", "}", null, 56);
                }

                public OfferHighlight() {
                    this(null, null, null, 7, null);
                }

                public OfferHighlight(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
                    super(ADAPTER, byteString);
                    this.text = str;
                    this.text_color = str2;
                }
            }

            public OfferApplied() {
                this(null, false, 0, null, null, 31, null);
            }

            public OfferApplied(@NotNull String str, boolean z, int i2, @NotNull List<OfferHighlight> list, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.listing_description = str;
                this.super_offer = z;
                this.mov_threshold = i2;
                this.offer_highlights = Internal.immutableCopyOf("offer_highlights", list);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/Variation$Price$PassPriceDetails;", "Lcom/squareup/wire/Message;", "", "", "max_allowed_quantity", "", "quantity_limit_breached_message", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Lokio/ByteString;)V", "I", "getMax_allowed_quantity", "()I", "Ljava/lang/String;", "getQuantity_limit_breached_message", "()Ljava/lang/String;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class PassPriceDetails extends Message {

            @NotNull
            public static final ProtoAdapter<PassPriceDetails> ADAPTER = new g7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PassPriceDetails.class), "type.googleapis.com/swiggy.im.v1.Variation.Price.PassPriceDetails", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxAllowedQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final int max_allowed_quantity;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "quantityLimitBreachedMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String quantity_limit_breached_message;

            public /* synthetic */ PassPriceDetails(int i2, String str, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
            }

            public static PassPriceDetails a(PassPriceDetails passPriceDetails, ByteString byteString) {
                int i2 = passPriceDetails.max_allowed_quantity;
                String str = passPriceDetails.quantity_limit_breached_message;
                passPriceDetails.getClass();
                return new PassPriceDetails(i2, str, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof PassPriceDetails)) {
                    return false;
                }
                PassPriceDetails passPriceDetails = (PassPriceDetails) obj;
                return Intrinsics.e(unknownFields(), passPriceDetails.unknownFields()) && this.max_allowed_quantity == passPriceDetails.max_allowed_quantity && Intrinsics.e(this.quantity_limit_breached_message, passPriceDetails.quantity_limit_breached_message);
            }

            public final int getMax_allowed_quantity() {
                return this.max_allowed_quantity;
            }

            @NotNull
            public final String getQuantity_limit_breached_message() {
                return this.quantity_limit_breached_message;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.quantity_limit_breached_message.hashCode() + androidx.camera.camera2.internal.l.b(this.max_allowed_quantity, unknownFields().hashCode() * 37, 37);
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
                com.appsflyer.internal.k.q(this.max_allowed_quantity, "max_allowed_quantity=", arrayList);
                com.google.android.gms.internal.ads.a.v("quantity_limit_breached_message=", Internal.sanitize(this.quantity_limit_breached_message), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "PassPriceDetails{", "}", null, 56);
            }

            public PassPriceDetails() {
                this(0, null, null, 7, null);
            }

            public PassPriceDetails(int i2, @NotNull String str, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.max_allowed_quantity = i2;
                this.quantity_limit_breached_message = str;
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/im/v1/Variation$Price$MaxSaverPrice;", "Lcom/squareup/wire/Message;", "", "Lcom/google/type/Money;", "offer_price", "Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", "offer_details", "", "unit_level_price", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/google/type/Money;Lcom/swiggy/im/v1/Variation$Price$OfferApplied;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/google/type/Money;", "getOffer_price", "()Lcom/google/type/Money;", "Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", "getOffer_details", "()Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", "Ljava/lang/String;", "getUnit_level_price", "()Ljava/lang/String;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class MaxSaverPrice extends Message {

            @NotNull
            public static final ProtoAdapter<MaxSaverPrice> ADAPTER = new d7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MaxSaverPrice.class), "type.googleapis.com/swiggy.im.v1.Variation.Price.MaxSaverPrice", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.im.v1.Variation$Price$OfferApplied#ADAPTER", jsonName = "offerDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final OfferApplied offer_details;

            @WireField(adapter = "com.google.type.Money#ADAPTER", jsonName = "offerPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final Money offer_price;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unitLevelPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String unit_level_price;

            public /* synthetic */ MaxSaverPrice(Money money, OfferApplied offerApplied, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : money, (i2 & 2) != 0 ? null : offerApplied, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
            }

            public static MaxSaverPrice a(MaxSaverPrice maxSaverPrice, Money money, OfferApplied offerApplied, ByteString byteString) {
                String str = maxSaverPrice.unit_level_price;
                maxSaverPrice.getClass();
                return new MaxSaverPrice(money, offerApplied, str, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof MaxSaverPrice)) {
                    return false;
                }
                MaxSaverPrice maxSaverPrice = (MaxSaverPrice) obj;
                return Intrinsics.e(unknownFields(), maxSaverPrice.unknownFields()) && Intrinsics.e(this.offer_price, maxSaverPrice.offer_price) && Intrinsics.e(this.offer_details, maxSaverPrice.offer_details) && Intrinsics.e(this.unit_level_price, maxSaverPrice.unit_level_price);
            }

            public final OfferApplied getOffer_details() {
                return this.offer_details;
            }

            public final Money getOffer_price() {
                return this.offer_price;
            }

            @NotNull
            public final String getUnit_level_price() {
                return this.unit_level_price;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = unknownFields().hashCode() * 37;
                Money money = this.offer_price;
                int iHashCode2 = (iHashCode + (money != null ? money.hashCode() : 0)) * 37;
                OfferApplied offerApplied = this.offer_details;
                int iHashCode3 = this.unit_level_price.hashCode() + ((iHashCode2 + (offerApplied != null ? offerApplied.hashCode() : 0)) * 37);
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
                Money money = this.offer_price;
                if (money != null) {
                    com.google.android.gms.internal.ads.a.q("offer_price=", money, arrayList);
                }
                OfferApplied offerApplied = this.offer_details;
                if (offerApplied != null) {
                    arrayList.add("offer_details=" + offerApplied);
                }
                com.google.android.gms.internal.ads.a.v("unit_level_price=", Internal.sanitize(this.unit_level_price), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "MaxSaverPrice{", "}", null, 56);
            }

            public MaxSaverPrice() {
                this(null, null, null, null, 15, null);
            }

            public MaxSaverPrice(Money money, OfferApplied offerApplied, @NotNull String str, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.offer_price = money;
                this.offer_details = offerApplied;
                this.unit_level_price = str;
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/im/v1/Variation$Price$SalePrice;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/Variation$Price$SalePriceType;", "price_type", "Lcom/google/type/Money;", "offer_price", "", "unit_level_price", "Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", "offer_details", "Lcom/swiggy/im/v1/Variation$Price$PassPriceDetails;", "pass_price_details", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/Variation$Price$SalePriceType;Lcom/google/type/Money;Ljava/lang/String;Lcom/swiggy/im/v1/Variation$Price$OfferApplied;Lcom/swiggy/im/v1/Variation$Price$PassPriceDetails;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/Variation$Price$SalePriceType;", "getPrice_type", "()Lcom/swiggy/im/v1/Variation$Price$SalePriceType;", "Lcom/google/type/Money;", "getOffer_price", "()Lcom/google/type/Money;", "Ljava/lang/String;", "getUnit_level_price", "()Ljava/lang/String;", "Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", "getOffer_details", "()Lcom/swiggy/im/v1/Variation$Price$OfferApplied;", "Lcom/swiggy/im/v1/Variation$Price$PassPriceDetails;", "getPass_price_details", "()Lcom/swiggy/im/v1/Variation$Price$PassPriceDetails;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class SalePrice extends Message {

            @NotNull
            public static final ProtoAdapter<SalePrice> ADAPTER = new h7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SalePrice.class), "type.googleapis.com/swiggy.im.v1.Variation.Price.SalePrice", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.im.v1.Variation$Price$OfferApplied#ADAPTER", jsonName = "offerDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            private final OfferApplied offer_details;

            @WireField(adapter = "com.google.type.Money#ADAPTER", jsonName = "offerPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final Money offer_price;

            @WireField(adapter = "com.swiggy.im.v1.Variation$Price$PassPriceDetails#ADAPTER", jsonName = "passPriceDetails", oneofName = "sale_price_details", schemaIndex = 4, tag = 5)
            private final PassPriceDetails pass_price_details;

            @WireField(adapter = "com.swiggy.im.v1.Variation$Price$SalePriceType#ADAPTER", jsonName = "priceType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final SalePriceType price_type;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unitLevelPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String unit_level_price;

            public /* synthetic */ SalePrice(SalePriceType salePriceType, Money money, String str, OfferApplied offerApplied, PassPriceDetails passPriceDetails, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? SalePriceType.SALE_PRICE_TYPE_INVALID.INSTANCE : salePriceType, (i2 & 2) != 0 ? null : money, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : offerApplied, (i2 & 16) != 0 ? null : passPriceDetails, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
            }

            public static SalePrice a(SalePrice salePrice, Money money, OfferApplied offerApplied, PassPriceDetails passPriceDetails, ByteString byteString) {
                SalePriceType salePriceType = salePrice.price_type;
                String str = salePrice.unit_level_price;
                salePrice.getClass();
                return new SalePrice(salePriceType, money, str, offerApplied, passPriceDetails, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof SalePrice)) {
                    return false;
                }
                SalePrice salePrice = (SalePrice) obj;
                return Intrinsics.e(unknownFields(), salePrice.unknownFields()) && Intrinsics.e(this.price_type, salePrice.price_type) && Intrinsics.e(this.offer_price, salePrice.offer_price) && Intrinsics.e(this.unit_level_price, salePrice.unit_level_price) && Intrinsics.e(this.offer_details, salePrice.offer_details) && Intrinsics.e(this.pass_price_details, salePrice.pass_price_details);
            }

            public final OfferApplied getOffer_details() {
                return this.offer_details;
            }

            public final Money getOffer_price() {
                return this.offer_price;
            }

            public final PassPriceDetails getPass_price_details() {
                return this.pass_price_details;
            }

            @NotNull
            public final SalePriceType getPrice_type() {
                return this.price_type;
            }

            @NotNull
            public final String getUnit_level_price() {
                return this.unit_level_price;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = (this.price_type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
                Money money = this.offer_price;
                int iB = defpackage.w.b((iHashCode + (money != null ? money.hashCode() : 0)) * 37, 37, this.unit_level_price);
                OfferApplied offerApplied = this.offer_details;
                int iHashCode2 = (iB + (offerApplied != null ? offerApplied.hashCode() : 0)) * 37;
                PassPriceDetails passPriceDetails = this.pass_price_details;
                int iHashCode3 = iHashCode2 + (passPriceDetails != null ? passPriceDetails.hashCode() : 0);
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
                arrayList.add("price_type=" + this.price_type);
                Money money = this.offer_price;
                if (money != null) {
                    com.google.android.gms.internal.ads.a.q("offer_price=", money, arrayList);
                }
                com.google.android.gms.internal.ads.a.v("unit_level_price=", Internal.sanitize(this.unit_level_price), arrayList);
                OfferApplied offerApplied = this.offer_details;
                if (offerApplied != null) {
                    arrayList.add("offer_details=" + offerApplied);
                }
                PassPriceDetails passPriceDetails = this.pass_price_details;
                if (passPriceDetails != null) {
                    arrayList.add("pass_price_details=" + passPriceDetails);
                }
                return CollectionsKt.b0(arrayList, ", ", "SalePrice{", "}", null, 56);
            }

            public SalePrice() {
                this(null, null, null, null, null, null, 63, null);
            }

            public SalePrice(@NotNull SalePriceType salePriceType, Money money, @NotNull String str, OfferApplied offerApplied, PassPriceDetails passPriceDetails, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.price_type = salePriceType;
                this.offer_price = money;
                this.unit_level_price = str;
                this.offer_details = offerApplied;
                this.pass_price_details = passPriceDetails;
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Be\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u001a\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018¨\u0006 "}, d2 = {"Lcom/swiggy/im/v1/Variation$Price$FlashSalePriceDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/google/type/Money;", "flash_sale_price", "non_flash_sale_price", "", "non_flash_sale_listing_description", "non_flash_sale_unit_level_price", "", "redemption_units", "redemption_limit_exceeded_message", "flash_sale_end_time", "redemption_limit_exceeded_title", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/google/type/Money;Lcom/google/type/Money;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/google/type/Money;", "getFlash_sale_price", "()Lcom/google/type/Money;", "getNon_flash_sale_price", "Ljava/lang/String;", "getNon_flash_sale_listing_description", "()Ljava/lang/String;", "getNon_flash_sale_unit_level_price", "I", "getRedemption_units", "()I", "getRedemption_limit_exceeded_message", "getFlash_sale_end_time", "getRedemption_limit_exceeded_title", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class FlashSalePriceDetails extends Message {

            @NotNull
            public static final ProtoAdapter<FlashSalePriceDetails> ADAPTER = new c7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FlashSalePriceDetails.class), "type.googleapis.com/swiggy.im.v1.Variation.Price.FlashSalePriceDetails", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "flashSaleEndTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
            @NotNull
            private final String flash_sale_end_time;

            @WireField(adapter = "com.google.type.Money#ADAPTER", jsonName = "flashSalePrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final Money flash_sale_price;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nonFlashSaleListingDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String non_flash_sale_listing_description;

            @WireField(adapter = "com.google.type.Money#ADAPTER", jsonName = "nonFlashSalePrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final Money non_flash_sale_price;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nonFlashSaleUnitLevelPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final String non_flash_sale_unit_level_price;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "redemptionLimitExceededMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
            @NotNull
            private final String redemption_limit_exceeded_message;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "redemptionLimitExceededTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
            @NotNull
            private final String redemption_limit_exceeded_title;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "redemptionUnits", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
            private final int redemption_units;

            public /* synthetic */ FlashSalePriceDetails(Money money, Money money2, String str, String str2, int i2, String str3, String str4, String str5, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this((i3 & 1) != 0 ? null : money, (i3 & 2) != 0 ? null : money2, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? "" : str3, (i3 & 64) != 0 ? "" : str4, (i3 & 128) != 0 ? "" : str5, (i3 & 256) != 0 ? ByteString.f88811d : byteString);
            }

            public static FlashSalePriceDetails a(FlashSalePriceDetails flashSalePriceDetails, Money money, Money money2, ByteString byteString) {
                String str = flashSalePriceDetails.non_flash_sale_listing_description;
                String str2 = flashSalePriceDetails.non_flash_sale_unit_level_price;
                int i2 = flashSalePriceDetails.redemption_units;
                String str3 = flashSalePriceDetails.redemption_limit_exceeded_message;
                String str4 = flashSalePriceDetails.flash_sale_end_time;
                String str5 = flashSalePriceDetails.redemption_limit_exceeded_title;
                flashSalePriceDetails.getClass();
                return new FlashSalePriceDetails(money, money2, str, str2, i2, str3, str4, str5, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof FlashSalePriceDetails)) {
                    return false;
                }
                FlashSalePriceDetails flashSalePriceDetails = (FlashSalePriceDetails) obj;
                return Intrinsics.e(unknownFields(), flashSalePriceDetails.unknownFields()) && Intrinsics.e(this.flash_sale_price, flashSalePriceDetails.flash_sale_price) && Intrinsics.e(this.non_flash_sale_price, flashSalePriceDetails.non_flash_sale_price) && Intrinsics.e(this.non_flash_sale_listing_description, flashSalePriceDetails.non_flash_sale_listing_description) && Intrinsics.e(this.non_flash_sale_unit_level_price, flashSalePriceDetails.non_flash_sale_unit_level_price) && this.redemption_units == flashSalePriceDetails.redemption_units && Intrinsics.e(this.redemption_limit_exceeded_message, flashSalePriceDetails.redemption_limit_exceeded_message) && Intrinsics.e(this.flash_sale_end_time, flashSalePriceDetails.flash_sale_end_time) && Intrinsics.e(this.redemption_limit_exceeded_title, flashSalePriceDetails.redemption_limit_exceeded_title);
            }

            @NotNull
            public final String getFlash_sale_end_time() {
                return this.flash_sale_end_time;
            }

            public final Money getFlash_sale_price() {
                return this.flash_sale_price;
            }

            @NotNull
            public final String getNon_flash_sale_listing_description() {
                return this.non_flash_sale_listing_description;
            }

            public final Money getNon_flash_sale_price() {
                return this.non_flash_sale_price;
            }

            @NotNull
            public final String getNon_flash_sale_unit_level_price() {
                return this.non_flash_sale_unit_level_price;
            }

            @NotNull
            public final String getRedemption_limit_exceeded_message() {
                return this.redemption_limit_exceeded_message;
            }

            @NotNull
            public final String getRedemption_limit_exceeded_title() {
                return this.redemption_limit_exceeded_title;
            }

            public final int getRedemption_units() {
                return this.redemption_units;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = unknownFields().hashCode() * 37;
                Money money = this.flash_sale_price;
                int iHashCode2 = (iHashCode + (money != null ? money.hashCode() : 0)) * 37;
                Money money2 = this.non_flash_sale_price;
                int iHashCode3 = this.redemption_limit_exceeded_title.hashCode() + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.redemption_units, defpackage.w.b(defpackage.w.b((iHashCode2 + (money2 != null ? money2.hashCode() : 0)) * 37, 37, this.non_flash_sale_listing_description), 37, this.non_flash_sale_unit_level_price), 37), 37, this.redemption_limit_exceeded_message), 37, this.flash_sale_end_time);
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
                Money money = this.flash_sale_price;
                if (money != null) {
                    com.google.android.gms.internal.ads.a.q("flash_sale_price=", money, arrayList);
                }
                Money money2 = this.non_flash_sale_price;
                if (money2 != null) {
                    com.google.android.gms.internal.ads.a.q("non_flash_sale_price=", money2, arrayList);
                }
                com.google.android.gms.internal.ads.a.v("non_flash_sale_listing_description=", Internal.sanitize(this.non_flash_sale_listing_description), arrayList);
                com.google.android.gms.internal.ads.a.v("non_flash_sale_unit_level_price=", Internal.sanitize(this.non_flash_sale_unit_level_price), arrayList);
                com.appsflyer.internal.k.q(this.redemption_units, "redemption_units=", arrayList);
                com.google.android.gms.internal.ads.a.v("redemption_limit_exceeded_message=", Internal.sanitize(this.redemption_limit_exceeded_message), arrayList);
                com.google.android.gms.internal.ads.a.v("flash_sale_end_time=", Internal.sanitize(this.flash_sale_end_time), arrayList);
                com.google.android.gms.internal.ads.a.v("redemption_limit_exceeded_title=", Internal.sanitize(this.redemption_limit_exceeded_title), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "FlashSalePriceDetails{", "}", null, 56);
            }

            public FlashSalePriceDetails() {
                this(null, null, null, null, 0, null, null, null, null, 511, null);
            }

            public FlashSalePriceDetails(Money money, Money money2, @NotNull String str, @NotNull String str2, int i2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.flash_sale_price = money;
                this.non_flash_sale_price = money2;
                this.non_flash_sale_listing_description = str;
                this.non_flash_sale_unit_level_price = str2;
                this.redemption_units = i2;
                this.redemption_limit_exceeded_message = str3;
                this.flash_sale_end_time = str4;
                this.redemption_limit_exceeded_title = str5;
            }
        }

        public Price() {
            this(null, null, null, null, null, null, null, null, null, 511, null);
        }

        public Price(Money money, Money money2, @NotNull String str, Money money3, OfferApplied offerApplied, MaxSaverPrice maxSaverPrice, FlashSalePriceDetails flashSalePriceDetails, SalePrice salePrice, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.mrp = money;
            this.offer_price = money2;
            this.unit_level_price = str;
            this.discount_value = money3;
            this.offer_applied = offerApplied;
            this.max_saver_price = maxSaverPrice;
            this.flash_sale_price_details = flashSalePriceDetails;
            this.sale_price = salePrice;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\"#$B_\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/swiggy/im/v1/Variation$VariationTag;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType;", "type", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/im/v1/Variation$VariationTag$Icon;", "icon", "text_color", "text_style", "background_color", "", "Lcom/swiggy/im/v1/Variation$VariationTag$Label;", "labels", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/Variation$VariationTag$TagType;Ljava/lang/String;Lcom/swiggy/im/v1/Variation$VariationTag$Icon;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType;", "getType", "()Lcom/swiggy/im/v1/Variation$VariationTag$TagType;", "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "Lcom/swiggy/im/v1/Variation$VariationTag$Icon;", "getIcon", "()Lcom/swiggy/im/v1/Variation$VariationTag$Icon;", "getText_color", "getText_style", "getBackground_color", "Ljava/util/List;", "getLabels", "()Ljava/util/List;", "TagType", "Icon", "Label", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class VariationTag extends Message {

        @NotNull
        public static final ProtoAdapter<VariationTag> ADAPTER = new m7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VariationTag.class), "type.googleapis.com/swiggy.im.v1.Variation.VariationTag", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String description;

        @WireField(adapter = "com.swiggy.im.v1.Variation$VariationTag$Icon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Icon icon;

        @WireField(adapter = "com.swiggy.im.v1.Variation$VariationTag$Label#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
        @NotNull
        private final List<Label> labels;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String text_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String text_style;

        @WireField(adapter = "com.swiggy.im.v1.Variation$VariationTag$TagType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final TagType type;

        public VariationTag(TagType tagType, String str, Icon icon, String str2, String str3, String str4, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? TagType.TAG_TYPE_INVALID.INSTANCE : tagType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : icon, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
        }

        public static VariationTag a(VariationTag variationTag, Icon icon, List list, ByteString byteString) {
            TagType tagType = variationTag.type;
            String str = variationTag.description;
            String str2 = variationTag.text_color;
            String str3 = variationTag.text_style;
            String str4 = variationTag.background_color;
            variationTag.getClass();
            return new VariationTag(tagType, str, icon, str2, str3, str4, list, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof VariationTag)) {
                return false;
            }
            VariationTag variationTag = (VariationTag) obj;
            return Intrinsics.e(unknownFields(), variationTag.unknownFields()) && Intrinsics.e(this.type, variationTag.type) && Intrinsics.e(this.description, variationTag.description) && Intrinsics.e(this.icon, variationTag.icon) && Intrinsics.e(this.text_color, variationTag.text_color) && Intrinsics.e(this.text_style, variationTag.text_style) && Intrinsics.e(this.background_color, variationTag.background_color) && Intrinsics.e(this.labels, variationTag.labels);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        public final List<Label> getLabels() {
            return this.labels;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        @NotNull
        public final String getText_style() {
            return this.text_style;
        }

        @NotNull
        public final TagType getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b((this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.description);
            Icon icon = this.icon;
            int iHashCode = this.labels.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b((iB + (icon != null ? icon.hashCode() : 0)) * 37, 37, this.text_color), 37, this.text_style), 37, this.background_color);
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
            com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
            Icon icon = this.icon;
            if (icon != null) {
                arrayList.add("icon=" + icon);
            }
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("text_style=", Internal.sanitize(this.text_style), arrayList);
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            if (!this.labels.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("labels=", arrayList, this.labels);
            }
            return CollectionsKt.b0(arrayList, ", ", "VariationTag{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/Variation$VariationTag$TagType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TAG_TYPE_INVALID", "TAG_TYPE_RX", "TAG_TYPE_HEALTH", "TAG_TYPE_DEFAULT", "Unrecognized", "Companion", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType$TAG_TYPE_DEFAULT;", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType$TAG_TYPE_HEALTH;", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType$TAG_TYPE_INVALID;", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType$TAG_TYPE_RX;", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class TagType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<TagType> ADAPTER = new p7(kotlin.jvm.internal.q.a(TagType.class), Syntax.PROTO_3, TAG_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26884a;

            @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/Variation$VariationTag$TagType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class Companion {
                public static TagType a(int i2) {
                    if (i2 == 0) {
                        return TAG_TYPE_INVALID.INSTANCE;
                    }
                    if (i2 == 1) {
                        return TAG_TYPE_RX.INSTANCE;
                    }
                    if (i2 != 2) {
                        return i2 != 3 ? new Unrecognized(i2) : TAG_TYPE_DEFAULT.INSTANCE;
                    }
                    return TAG_TYPE_HEALTH.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$VariationTag$TagType$TAG_TYPE_DEFAULT;", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TAG_TYPE_DEFAULT extends TagType {

                @NotNull
                public static final TAG_TYPE_DEFAULT INSTANCE = new TAG_TYPE_DEFAULT();

                private TAG_TYPE_DEFAULT() {
                    super(3, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TAG_TYPE_DEFAULT);
                }

                public final int hashCode() {
                    return -2009995087;
                }

                public final String toString() {
                    return "TAG_TYPE_DEFAULT";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$VariationTag$TagType$TAG_TYPE_HEALTH;", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TAG_TYPE_HEALTH extends TagType {

                @NotNull
                public static final TAG_TYPE_HEALTH INSTANCE = new TAG_TYPE_HEALTH();

                private TAG_TYPE_HEALTH() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TAG_TYPE_HEALTH);
                }

                public final int hashCode() {
                    return 1019370956;
                }

                public final String toString() {
                    return "TAG_TYPE_HEALTH";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$VariationTag$TagType$TAG_TYPE_INVALID;", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TAG_TYPE_INVALID extends TagType {

                @NotNull
                public static final TAG_TYPE_INVALID INSTANCE = new TAG_TYPE_INVALID();

                private TAG_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TAG_TYPE_INVALID);
                }

                public final int hashCode() {
                    return -1595014041;
                }

                public final String toString() {
                    return "TAG_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/Variation$VariationTag$TagType$TAG_TYPE_RX;", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class TAG_TYPE_RX extends TagType {

                @NotNull
                public static final TAG_TYPE_RX INSTANCE = new TAG_TYPE_RX();

                private TAG_TYPE_RX() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof TAG_TYPE_RX);
                }

                public final int hashCode() {
                    return 716679606;
                }

                public final String toString() {
                    return "TAG_TYPE_RX";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/Variation$VariationTag$TagType$Unrecognized;", "Lcom/swiggy/im/v1/Variation$VariationTag$TagType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends TagType {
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

                @Override // com.swiggy.im.v1.Variation.VariationTag.TagType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26912a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private TagType(int i2) {
                this.f26884a = i2;
            }

            @NotNull
            public static final TagType fromValue(int i2) {
                return Companion.a(i2);
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26912a() {
                return this.f26884a;
            }

            public /* synthetic */ TagType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/im/v1/Variation$VariationTag$Icon;", "Lcom/squareup/wire/Message;", "", "", "creative_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Icon extends Message {

            @NotNull
            public static final ProtoAdapter<Icon> ADAPTER = new n7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Icon.class), "type.googleapis.com/swiggy.im.v1.Variation.VariationTag.Icon", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String creative_id;

            public /* synthetic */ Icon(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
            }

            public static Icon a(Icon icon, ByteString byteString) {
                String str = icon.creative_id;
                icon.getClass();
                return new Icon(str, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Icon)) {
                    return false;
                }
                Icon icon = (Icon) obj;
                return Intrinsics.e(unknownFields(), icon.unknownFields()) && Intrinsics.e(this.creative_id, icon.creative_id);
            }

            @NotNull
            public final String getCreative_id() {
                return this.creative_id;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.creative_id.hashCode() + (unknownFields().hashCode() * 37);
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
                com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "Icon{", "}", null, 56);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Icon() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public Icon(@NotNull String str, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.creative_id = str;
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/im/v1/Variation$VariationTag$Label;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Label extends Message {

            @NotNull
            public static final ProtoAdapter<Label> ADAPTER = new o7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Label.class), "type.googleapis.com/swiggy.im.v1.Variation.VariationTag.Label", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String text;

            public /* synthetic */ Label(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
            }

            public static Label a(Label label, ByteString byteString) {
                String str = label.text;
                label.getClass();
                return new Label(str, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Label)) {
                    return false;
                }
                Label label = (Label) obj;
                return Intrinsics.e(unknownFields(), label.unknownFields()) && Intrinsics.e(this.text, label.text);
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.text.hashCode() + (unknownFields().hashCode() * 37);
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
                com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "Label{", "}", null, 56);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Label() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public Label(@NotNull String str, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.text = str;
            }
        }

        public VariationTag() {
            this(null, null, null, null, null, null, null, null, 255, null);
        }

        public VariationTag(@NotNull TagType tagType, @NotNull String str, Icon icon, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<Label> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.type = tagType;
            this.description = str;
            this.icon = icon;
            this.text_color = str2;
            this.text_style = str3;
            this.background_color = str4;
            this.labels = Internal.immutableCopyOf("labels", list);
        }
    }

    public Variation() {
        this(null, null, null, null, null, null, false, false, null, null, null, null, null, null, 0, 0, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, false, null, false, null, -1, 1023, null);
    }

    public Variation(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<String> list, boolean z, boolean z2, Price price, @NotNull String str6, Dimensions dimensions, SlotInfo slotInfo, CartAllowedQuantity cartAllowedQuantity, Inventory inventory, int i2, int i3, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull List<String> list2, @NotNull String str10, boolean z3, boolean z4, @NotNull List<VariationTag> list3, @NotNull List<Media> list4, @NotNull List<String> list5, Rating rating, Sla sla, @NotNull VegClassifier vegClassifier, EMIInfo eMIInfo, @NotNull List<String> list6, boolean z5, @NotNull List<OfferCallout> list7, StealDealInfo stealDealInfo, @NotNull List<OfferPanel> list8, @NotNull String str11, LoudCallout loudCallout, PreBookInfo preBookInfo, boolean z6, StyleAttributes styleAttributes, boolean z7, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.sku_id = str;
        this.spin_id = str2;
        this.quantity_description = str3;
        this.display_name = str4;
        this.brand_name = str5;
        this.listing_variant = z;
        this.super_saver = z2;
        this.price = price;
        this.category = str6;
        this.dimensions = dimensions;
        this.slot_info = slotInfo;
        this.cart_allowed_quantity = cartAllowedQuantity;
        this.inventory = inventory;
        this.weight_in_grams = i2;
        this.volumetric_weight = i3;
        this.sub_category_type = str7;
        this.secondary_quantity_description = str8;
        this.pod_id = str9;
        this.short_description = str10;
        this.external_pharmacy_item = z3;
        this.rx_required = z4;
        this.rating = rating;
        this.sla = sla;
        this.veg_classifier = vegClassifier;
        this.emi_info = eMIInfo;
        this.is_wishlisted = z5;
        this.steal_deal_info = stealDealInfo;
        this.super_category = str11;
        this.loud_callout = loudCallout;
        this.prebook_info = preBookInfo;
        this.is_switch_item = z6;
        this.style_attributes = styleAttributes;
        this.kyc_required = z7;
        this.image_ids = Internal.immutableCopyOf("image_ids", list);
        this.coupon_less_offers = Internal.immutableCopyOf("coupon_less_offers", list2);
        this.variation_tags = Internal.immutableCopyOf("variation_tags", list3);
        this.medias = Internal.immutableCopyOf("medias", list4);
        this.attribute_tags = Internal.immutableCopyOf("attribute_tags", list5);
        this.ai_attribute_tags = Internal.immutableCopyOf("ai_attribute_tags", list6);
        this.offer_callouts = Internal.immutableCopyOf("offer_callouts", list7);
        this.offer_panels = Internal.immutableCopyOf("offer_panels", list8);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/Variation$CartAllowedQuantity;", "Lcom/squareup/wire/Message;", "", "", "allowed_quantity", "", "quantity_limit_breached_message", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Lokio/ByteString;)V", "I", "getAllowed_quantity", "()I", "Ljava/lang/String;", "getQuantity_limit_breached_message", "()Ljava/lang/String;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CartAllowedQuantity extends Message {

        @NotNull
        public static final ProtoAdapter<CartAllowedQuantity> ADAPTER = new j6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CartAllowedQuantity.class), "type.googleapis.com/swiggy.im.v1.Variation.CartAllowedQuantity", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "allowedQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final int allowed_quantity;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "quantityLimitBreachedMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String quantity_limit_breached_message;

        public /* synthetic */ CartAllowedQuantity(int i2, String str, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static CartAllowedQuantity a(CartAllowedQuantity cartAllowedQuantity, ByteString byteString) {
            int i2 = cartAllowedQuantity.allowed_quantity;
            String str = cartAllowedQuantity.quantity_limit_breached_message;
            cartAllowedQuantity.getClass();
            return new CartAllowedQuantity(i2, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CartAllowedQuantity)) {
                return false;
            }
            CartAllowedQuantity cartAllowedQuantity = (CartAllowedQuantity) obj;
            return Intrinsics.e(unknownFields(), cartAllowedQuantity.unknownFields()) && this.allowed_quantity == cartAllowedQuantity.allowed_quantity && Intrinsics.e(this.quantity_limit_breached_message, cartAllowedQuantity.quantity_limit_breached_message);
        }

        public final int getAllowed_quantity() {
            return this.allowed_quantity;
        }

        @NotNull
        public final String getQuantity_limit_breached_message() {
            return this.quantity_limit_breached_message;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.quantity_limit_breached_message.hashCode() + androidx.camera.camera2.internal.l.b(this.allowed_quantity, unknownFields().hashCode() * 37, 37);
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
            com.appsflyer.internal.k.q(this.allowed_quantity, "allowed_quantity=", arrayList);
            com.google.android.gms.internal.ads.a.v("quantity_limit_breached_message=", Internal.sanitize(this.quantity_limit_breached_message), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "CartAllowedQuantity{", "}", null, 56);
        }

        public CartAllowedQuantity() {
            this(0, null, null, 7, null);
        }

        public CartAllowedQuantity(int i2, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.allowed_quantity = i2;
            this.quantity_limit_breached_message = str;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/Variation$Inventory;", "Lcom/squareup/wire/Message;", "", "", "in_stock", "", "low_stock_text", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Lokio/ByteString;)V", "Z", "getIn_stock", "()Z", "Ljava/lang/String;", "getLow_stock_text", "()Ljava/lang/String;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Inventory extends Message {

        @NotNull
        public static final ProtoAdapter<Inventory> ADAPTER = new p6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Inventory.class), "type.googleapis.com/swiggy.im.v1.Variation.Inventory", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean in_stock;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lowStockText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String low_stock_text;

        public /* synthetic */ Inventory(boolean z, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Inventory a(Inventory inventory, ByteString byteString) {
            boolean z = inventory.in_stock;
            String str = inventory.low_stock_text;
            inventory.getClass();
            return new Inventory(z, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Inventory)) {
                return false;
            }
            Inventory inventory = (Inventory) obj;
            return Intrinsics.e(unknownFields(), inventory.unknownFields()) && this.in_stock == inventory.in_stock && Intrinsics.e(this.low_stock_text, inventory.low_stock_text);
        }

        public final boolean getIn_stock() {
            return this.in_stock;
        }

        @NotNull
        public final String getLow_stock_text() {
            return this.low_stock_text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.low_stock_text.hashCode() + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.in_stock);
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
            com.appsflyer.internal.k.y("in_stock=", arrayList, this.in_stock);
            com.google.android.gms.internal.ads.a.v("low_stock_text=", Internal.sanitize(this.low_stock_text), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Inventory{", "}", null, 56);
        }

        public Inventory() {
            this(false, null, null, 7, null);
        }

        public Inventory(boolean z, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.in_stock = z;
            this.low_stock_text = str;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u0004\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/swiggy/im/v1/Variation$SlotInfo;", "Lcom/squareup/wire/Message;", "", "", "is_avail", "", "message", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Lokio/ByteString;)V", "Z", "()Z", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SlotInfo extends Message {

        @NotNull
        public static final ProtoAdapter<SlotInfo> ADAPTER = new k7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SlotInfo.class), "type.googleapis.com/swiggy.im.v1.Variation.SlotInfo", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isAvail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean is_avail;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String message;

        public /* synthetic */ SlotInfo(boolean z, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static SlotInfo a(SlotInfo slotInfo, ByteString byteString) {
            boolean z = slotInfo.is_avail;
            String str = slotInfo.message;
            slotInfo.getClass();
            return new SlotInfo(z, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SlotInfo)) {
                return false;
            }
            SlotInfo slotInfo = (SlotInfo) obj;
            return Intrinsics.e(unknownFields(), slotInfo.unknownFields()) && this.is_avail == slotInfo.is_avail && Intrinsics.e(this.message, slotInfo.message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.message.hashCode() + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_avail);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        /* JADX INFO: renamed from: is_avail, reason: from getter */
        public final boolean getIs_avail() {
            return this.is_avail;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.appsflyer.internal.k.y("is_avail=", arrayList, this.is_avail);
            com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "SlotInfo{", "}", null, 56);
        }

        public SlotInfo() {
            this(false, null, null, 7, null);
        }

        public SlotInfo(boolean z, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.is_avail = z;
            this.message = str;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/Variation$StyleAttributes;", "Lcom/squareup/wire/Message;", "", "", "border_color", "offer_price_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBorder_color", "()Ljava/lang/String;", "getOffer_price_color", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class StyleAttributes extends Message {

        @NotNull
        public static final ProtoAdapter<StyleAttributes> ADAPTER = new l7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StyleAttributes.class), "type.googleapis.com/swiggy.im.v1.Variation.StyleAttributes", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String border_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerPriceColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String offer_price_color;

        public /* synthetic */ StyleAttributes(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static StyleAttributes a(StyleAttributes styleAttributes, ByteString byteString) {
            String str = styleAttributes.border_color;
            String str2 = styleAttributes.offer_price_color;
            styleAttributes.getClass();
            return new StyleAttributes(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StyleAttributes)) {
                return false;
            }
            StyleAttributes styleAttributes = (StyleAttributes) obj;
            return Intrinsics.e(unknownFields(), styleAttributes.unknownFields()) && Intrinsics.e(this.border_color, styleAttributes.border_color) && Intrinsics.e(this.offer_price_color, styleAttributes.offer_price_color);
        }

        @NotNull
        public final String getBorder_color() {
            return this.border_color;
        }

        @NotNull
        public final String getOffer_price_color() {
            return this.offer_price_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.offer_price_color.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.border_color);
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
            com.google.android.gms.internal.ads.a.v("border_color=", Internal.sanitize(this.border_color), arrayList);
            com.google.android.gms.internal.ads.a.v("offer_price_color=", Internal.sanitize(this.offer_price_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "StyleAttributes{", "}", null, 56);
        }

        public StyleAttributes() {
            this(null, null, null, 7, null);
        }

        public StyleAttributes(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.border_color = str;
            this.offer_price_color = str2;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u0017B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/swiggy/im/v1/Variation$EMIInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/Variation$EMIInfo$Tag;", "tag", "Lcom/swiggy/im/v1/Variation$EMIInfo$Banner;", "banner", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/Variation$EMIInfo$Tag;Lcom/swiggy/im/v1/Variation$EMIInfo$Banner;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/Variation$EMIInfo$Tag;", "getTag", "()Lcom/swiggy/im/v1/Variation$EMIInfo$Tag;", "Lcom/swiggy/im/v1/Variation$EMIInfo$Banner;", "getBanner", "()Lcom/swiggy/im/v1/Variation$EMIInfo$Banner;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Tag", "Banner", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class EMIInfo extends Message {

        @NotNull
        public static final ProtoAdapter<EMIInfo> ADAPTER = new n6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EMIInfo.class), "type.googleapis.com/swiggy.im.v1.Variation.EMIInfo", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.im.v1.Variation$EMIInfo$Banner#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Banner banner;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Cta cta;

        @WireField(adapter = "com.swiggy.im.v1.Variation$EMIInfo$Tag#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Tag tag;

        public /* synthetic */ EMIInfo(Tag tag, Banner banner, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : tag, (i2 & 2) != 0 ? null : banner, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EMIInfo)) {
                return false;
            }
            EMIInfo eMIInfo = (EMIInfo) obj;
            return Intrinsics.e(unknownFields(), eMIInfo.unknownFields()) && Intrinsics.e(this.tag, eMIInfo.tag) && Intrinsics.e(this.banner, eMIInfo.banner) && Intrinsics.e(this.cta, eMIInfo.cta);
        }

        public final Banner getBanner() {
            return this.banner;
        }

        public final Cta getCta() {
            return this.cta;
        }

        public final Tag getTag() {
            return this.tag;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Tag tag = this.tag;
            int iHashCode2 = (iHashCode + (tag != null ? tag.hashCode() : 0)) * 37;
            Banner banner = this.banner;
            int iHashCode3 = (iHashCode2 + (banner != null ? banner.hashCode() : 0)) * 37;
            Cta cta = this.cta;
            int iHashCode4 = iHashCode3 + (cta != null ? cta.hashCode() : 0);
            this.hashCode = iHashCode4;
            return iHashCode4;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            Tag tag = this.tag;
            if (tag != null) {
                arrayList.add("tag=" + tag);
            }
            Banner banner = this.banner;
            if (banner != null) {
                arrayList.add("banner=" + banner);
            }
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "EMIInfo{", "}", null, 56);
        }

        public EMIInfo() {
            this(null, null, null, null, 15, null);
        }

        public EMIInfo(Tag tag, Banner banner, Cta cta, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.tag = tag;
            this.banner = banner;
            this.cta = cta;
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/im/v1/Variation$EMIInfo$Tag;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "sub_text", "text_color", "sub_text_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getSub_text", "getText_color", "getSub_text_color", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Tag extends Message {

            @NotNull
            public static final ProtoAdapter<Tag> ADAPTER = new o6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Tag.class), "type.googleapis.com/swiggy.im.v1.Variation.EMIInfo.Tag", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String sub_text;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final String sub_text_color;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String text;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String text_color;

            public /* synthetic */ Tag(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
            }

            public static Tag a(Tag tag, ByteString byteString) {
                String str = tag.text;
                String str2 = tag.sub_text;
                String str3 = tag.text_color;
                String str4 = tag.sub_text_color;
                tag.getClass();
                return new Tag(str, str2, str3, str4, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Tag)) {
                    return false;
                }
                Tag tag = (Tag) obj;
                return Intrinsics.e(unknownFields(), tag.unknownFields()) && Intrinsics.e(this.text, tag.text) && Intrinsics.e(this.sub_text, tag.sub_text) && Intrinsics.e(this.text_color, tag.text_color) && Intrinsics.e(this.sub_text_color, tag.sub_text_color);
            }

            @NotNull
            public final String getSub_text() {
                return this.sub_text;
            }

            @NotNull
            public final String getSub_text_color() {
                return this.sub_text_color;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            @NotNull
            public final String getText_color() {
                return this.text_color;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.sub_text_color.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.sub_text), 37, this.text_color);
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
                com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
                com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
                com.google.android.gms.internal.ads.a.v("sub_text_color=", Internal.sanitize(this.sub_text_color), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "Tag{", "}", null, 56);
            }

            public Tag() {
                this(null, null, null, null, null, 31, null);
            }

            public Tag(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.text = str;
                this.sub_text = str2;
                this.text_color = str3;
                this.sub_text_color = str4;
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/swiggy/im/v1/Variation$EMIInfo$Banner;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "sub_text", "text_color", "sub_text_color", "offer_icon", "bank_logo", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getSub_text", "getText_color", "getSub_text_color", "getOffer_icon", "getBank_logo", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Banner extends Message {

            @NotNull
            public static final ProtoAdapter<Banner> ADAPTER = new m6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Banner.class), "type.googleapis.com/swiggy.im.v1.Variation.EMIInfo.Banner", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bankLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
            @NotNull
            private final String bank_logo;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
            @NotNull
            private final String offer_icon;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String sub_text;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final String sub_text_color;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String text;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String text_color;

            public /* synthetic */ Banner(String str, String str2, String str3, String str4, String str5, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
            }

            public static Banner a(Banner banner, ByteString byteString) {
                String str = banner.text;
                String str2 = banner.sub_text;
                String str3 = banner.text_color;
                String str4 = banner.sub_text_color;
                String str5 = banner.offer_icon;
                String str6 = banner.bank_logo;
                banner.getClass();
                return new Banner(str, str2, str3, str4, str5, str6, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Banner)) {
                    return false;
                }
                Banner banner = (Banner) obj;
                return Intrinsics.e(unknownFields(), banner.unknownFields()) && Intrinsics.e(this.text, banner.text) && Intrinsics.e(this.sub_text, banner.sub_text) && Intrinsics.e(this.text_color, banner.text_color) && Intrinsics.e(this.sub_text_color, banner.sub_text_color) && Intrinsics.e(this.offer_icon, banner.offer_icon) && Intrinsics.e(this.bank_logo, banner.bank_logo);
            }

            @NotNull
            public final String getBank_logo() {
                return this.bank_logo;
            }

            @NotNull
            public final String getOffer_icon() {
                return this.offer_icon;
            }

            @NotNull
            public final String getSub_text() {
                return this.sub_text;
            }

            @NotNull
            public final String getSub_text_color() {
                return this.sub_text_color;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            @NotNull
            public final String getText_color() {
                return this.text_color;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.bank_logo.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.sub_text), 37, this.text_color), 37, this.sub_text_color), 37, this.offer_icon);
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
                com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
                com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
                com.google.android.gms.internal.ads.a.v("sub_text_color=", Internal.sanitize(this.sub_text_color), arrayList);
                com.google.android.gms.internal.ads.a.v("offer_icon=", Internal.sanitize(this.offer_icon), arrayList);
                com.google.android.gms.internal.ads.a.v("bank_logo=", Internal.sanitize(this.bank_logo), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "Banner{", "}", null, 56);
            }

            public Banner() {
                this(null, null, null, null, null, null, null, 127, null);
            }

            public Banner(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.text = str;
                this.sub_text = str2;
                this.text_color = str3;
                this.sub_text_color = str4;
                this.offer_icon = str5;
                this.bank_logo = str6;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/im/v1/Variation$Dimensions;", "Lcom/squareup/wire/Message;", "", "", "length_in_cm", "width_in_cm", "height_in_cm", "volume_in_cc", "Lokio/ByteString;", "unknownFields", "<init>", "(IIIILokio/ByteString;)V", "I", "getLength_in_cm", "()I", "getWidth_in_cm", "getHeight_in_cm", "getVolume_in_cc", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Dimensions extends Message {

        @NotNull
        public static final ProtoAdapter<Dimensions> ADAPTER = new l6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Dimensions.class), "type.googleapis.com/swiggy.im.v1.Variation.Dimensions", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "heightInCm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int height_in_cm;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "lengthInCm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final int length_in_cm;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "volumeInCc", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final int volume_in_cc;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "widthInCm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int width_in_cm;

        public /* synthetic */ Dimensions(int i2, int i3, int i4, int i5, ByteString byteString, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 0 : i3, (i6 & 4) != 0 ? 0 : i4, (i6 & 8) != 0 ? 0 : i5, (i6 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Dimensions a(Dimensions dimensions, ByteString byteString) {
            int i2 = dimensions.length_in_cm;
            int i3 = dimensions.width_in_cm;
            int i4 = dimensions.height_in_cm;
            int i5 = dimensions.volume_in_cc;
            dimensions.getClass();
            return new Dimensions(i2, i3, i4, i5, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Dimensions)) {
                return false;
            }
            Dimensions dimensions = (Dimensions) obj;
            return Intrinsics.e(unknownFields(), dimensions.unknownFields()) && this.length_in_cm == dimensions.length_in_cm && this.width_in_cm == dimensions.width_in_cm && this.height_in_cm == dimensions.height_in_cm && this.volume_in_cc == dimensions.volume_in_cc;
        }

        public final int getHeight_in_cm() {
            return this.height_in_cm;
        }

        public final int getLength_in_cm() {
            return this.length_in_cm;
        }

        public final int getVolume_in_cc() {
            return this.volume_in_cc;
        }

        public final int getWidth_in_cm() {
            return this.width_in_cm;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Integer.hashCode(this.volume_in_cc) + androidx.camera.camera2.internal.l.b(this.height_in_cm, androidx.camera.camera2.internal.l.b(this.width_in_cm, androidx.camera.camera2.internal.l.b(this.length_in_cm, unknownFields().hashCode() * 37, 37), 37), 37);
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
            com.appsflyer.internal.k.q(this.length_in_cm, "length_in_cm=", arrayList);
            com.appsflyer.internal.k.q(this.width_in_cm, "width_in_cm=", arrayList);
            com.appsflyer.internal.k.q(this.height_in_cm, "height_in_cm=", arrayList);
            com.appsflyer.internal.k.q(this.volume_in_cc, "volume_in_cc=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Dimensions{", "}", null, 56);
        }

        public Dimensions() {
            this(0, 0, 0, 0, null, 31, null);
        }

        public Dimensions(int i2, int i3, int i4, int i5, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.length_in_cm = i2;
            this.width_in_cm = i3;
            this.height_in_cm = i4;
            this.volume_in_cc = i5;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/im/v1/Variation$LoudCallout;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "end_image_id", "background_color", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/StylizedText;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "Ljava/lang/String;", "getEnd_image_id", "()Ljava/lang/String;", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LoudCallout extends Message {

        @NotNull
        public static final ProtoAdapter<LoudCallout> ADAPTER = new q6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LoudCallout.class), "type.googleapis.com/swiggy.im.v1.Variation.LoudCallout", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Analytics analytics;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "endImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String end_image_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final StylizedText text;

        public /* synthetic */ LoudCallout(StylizedText stylizedText, String str, String str2, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : stylizedText, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : analytics, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static LoudCallout a(LoudCallout loudCallout, StylizedText stylizedText, Analytics analytics, ByteString byteString) {
            String str = loudCallout.end_image_id;
            String str2 = loudCallout.background_color;
            loudCallout.getClass();
            return new LoudCallout(stylizedText, str, str2, analytics, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LoudCallout)) {
                return false;
            }
            LoudCallout loudCallout = (LoudCallout) obj;
            return Intrinsics.e(unknownFields(), loudCallout.unknownFields()) && Intrinsics.e(this.text, loudCallout.text) && Intrinsics.e(this.end_image_id, loudCallout.end_image_id) && Intrinsics.e(this.background_color, loudCallout.background_color) && Intrinsics.e(this.analytics, loudCallout.analytics);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final String getEnd_image_id() {
            return this.end_image_id;
        }

        public final StylizedText getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            StylizedText stylizedText = this.text;
            int iB = defpackage.w.b(defpackage.w.b((iHashCode + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37, 37, this.end_image_id), 37, this.background_color);
            Analytics analytics = this.analytics;
            int iHashCode2 = iB + (analytics != null ? analytics.hashCode() : 0);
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
            StylizedText stylizedText = this.text;
            if (stylizedText != null) {
                com.google.android.gms.internal.ads.a.u("text=", stylizedText, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("end_image_id=", Internal.sanitize(this.end_image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "LoudCallout{", "}", null, 56);
        }

        public LoudCallout() {
            this(null, null, null, null, null, 31, null);
        }

        public LoudCallout(StylizedText stylizedText, @NotNull String str, @NotNull String str2, Analytics analytics, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = stylizedText;
            this.end_image_id = str;
            this.background_color = str2;
            this.analytics = analytics;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016BK\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/swiggy/im/v1/Variation$PreBookInfo;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/im/v1/Variation$PreBookInfo$PriceDetails;", "price_details", "booking_price_details", "pending_price_details", "", "show_half_card", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLokio/ByteString;)V", "Z", "getShow_half_card", "()Z", "Ljava/util/List;", "getPrice_details", "()Ljava/util/List;", "getBooking_price_details", "getPending_price_details", "PriceDetails", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class PreBookInfo extends Message {

        @NotNull
        public static final ProtoAdapter<PreBookInfo> ADAPTER = new z6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PreBookInfo.class), "type.googleapis.com/swiggy.im.v1.Variation.PreBookInfo", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.im.v1.Variation$PreBookInfo$PriceDetails#ADAPTER", jsonName = "bookingPriceDetails", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
        @NotNull
        private final List<PriceDetails> booking_price_details;

        @WireField(adapter = "com.swiggy.im.v1.Variation$PreBookInfo$PriceDetails#ADAPTER", jsonName = "pendingPriceDetails", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
        @NotNull
        private final List<PriceDetails> pending_price_details;

        @WireField(adapter = "com.swiggy.im.v1.Variation$PreBookInfo$PriceDetails#ADAPTER", jsonName = "priceDetails", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
        @NotNull
        private final List<PriceDetails> price_details;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showHalfCard", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final boolean show_half_card;

        public PreBookInfo(List list, List list2, List list3, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? EmptyList.f87280a : list2, (i2 & 4) != 0 ? EmptyList.f87280a : list3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static PreBookInfo a(PreBookInfo preBookInfo, List list, List list2, List list3, ByteString byteString) {
            boolean z = preBookInfo.show_half_card;
            preBookInfo.getClass();
            return new PreBookInfo(list, list2, list3, z, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PreBookInfo)) {
                return false;
            }
            PreBookInfo preBookInfo = (PreBookInfo) obj;
            return Intrinsics.e(unknownFields(), preBookInfo.unknownFields()) && Intrinsics.e(this.price_details, preBookInfo.price_details) && Intrinsics.e(this.booking_price_details, preBookInfo.booking_price_details) && Intrinsics.e(this.pending_price_details, preBookInfo.pending_price_details) && this.show_half_card == preBookInfo.show_half_card;
        }

        @NotNull
        public final List<PriceDetails> getBooking_price_details() {
            return this.booking_price_details;
        }

        @NotNull
        public final List<PriceDetails> getPending_price_details() {
            return this.pending_price_details;
        }

        @NotNull
        public final List<PriceDetails> getPrice_details() {
            return this.price_details;
        }

        public final boolean getShow_half_card() {
            return this.show_half_card;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Boolean.hashCode(this.show_half_card) + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.price_details), 37, this.booking_price_details), 37, this.pending_price_details);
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
            if (!this.price_details.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("price_details=", arrayList, this.price_details);
            }
            if (!this.booking_price_details.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("booking_price_details=", arrayList, this.booking_price_details);
            }
            if (!this.pending_price_details.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("pending_price_details=", arrayList, this.pending_price_details);
            }
            com.appsflyer.internal.k.y("show_half_card=", arrayList, this.show_half_card);
            return CollectionsKt.b0(arrayList, ", ", "PreBookInfo{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/im/v1/Variation$PreBookInfo$PriceDetails;", "Lcom/squareup/wire/Message;", "", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "price", "font_color", "font", "", "strikethrough", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;ZLokio/ByteString;)V", "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "D", "getPrice", "()D", "getFont_color", "getFont", "Z", "getStrikethrough", "()Z", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class PriceDetails extends Message {

            @NotNull
            public static final ProtoAdapter<PriceDetails> ADAPTER = new a7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PriceDetails.class), "type.googleapis.com/swiggy.im.v1.Variation.PreBookInfo.PriceDetails", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String description;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final String font;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fontColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String font_color;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final double price;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
            private final boolean strikethrough;

            public /* synthetic */ PriceDetails(String str, double d2, String str2, String str3, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
            }

            public static PriceDetails a(PriceDetails priceDetails, ByteString byteString) {
                String str = priceDetails.description;
                double d2 = priceDetails.price;
                String str2 = priceDetails.font_color;
                String str3 = priceDetails.font;
                boolean z = priceDetails.strikethrough;
                priceDetails.getClass();
                return new PriceDetails(str, d2, str2, str3, z, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof PriceDetails)) {
                    return false;
                }
                PriceDetails priceDetails = (PriceDetails) obj;
                return Intrinsics.e(unknownFields(), priceDetails.unknownFields()) && Intrinsics.e(this.description, priceDetails.description) && this.price == priceDetails.price && Intrinsics.e(this.font_color, priceDetails.font_color) && Intrinsics.e(this.font, priceDetails.font) && this.strikethrough == priceDetails.strikethrough;
            }

            @NotNull
            public final String getDescription() {
                return this.description;
            }

            @NotNull
            public final String getFont() {
                return this.font;
            }

            @NotNull
            public final String getFont_color() {
                return this.font_color;
            }

            public final double getPrice() {
                return this.price;
            }

            public final boolean getStrikethrough() {
                return this.strikethrough;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = Boolean.hashCode(this.strikethrough) + defpackage.w.b(defpackage.w.b(androidx.appcompat.widget.a1.b(this.price, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.description), 37), 37, this.font_color), 37, this.font);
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
                com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
                com.appsflyer.internal.k.t("price=", this.price, arrayList);
                com.google.android.gms.internal.ads.a.v("font_color=", Internal.sanitize(this.font_color), arrayList);
                com.google.android.gms.internal.ads.a.v("font=", Internal.sanitize(this.font), arrayList);
                com.appsflyer.internal.k.y("strikethrough=", arrayList, this.strikethrough);
                return CollectionsKt.b0(arrayList, ", ", "PriceDetails{", "}", null, 56);
            }

            public PriceDetails() {
                this(null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, false, null, 63, null);
            }

            public PriceDetails(@NotNull String str, double d2, @NotNull String str2, @NotNull String str3, boolean z, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.description = str;
                this.price = d2;
                this.font_color = str2;
                this.font = str3;
                this.strikethrough = z;
            }
        }

        public PreBookInfo() {
            this(null, null, null, false, null, 31, null);
        }

        public PreBookInfo(@NotNull List<PriceDetails> list, @NotNull List<PriceDetails> list2, @NotNull List<PriceDetails> list3, boolean z, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.show_half_card = z;
            this.price_details = Internal.immutableCopyOf("price_details", list);
            this.booking_price_details = Internal.immutableCopyOf("booking_price_details", list2);
            this.pending_price_details = Internal.immutableCopyOf("pending_price_details", list3);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b!\u0010 ¨\u0006\""}, d2 = {"Lcom/swiggy/im/v1/Variation$Rating;", "Lcom/squareup/wire/Message;", "", "", "value_", "value_color", "count", "background_color", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "bg_gradient", "rating_icon_color", "rating_count_text_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "rating_font_name", "rating_count_font_name", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getValue_", "()Ljava/lang/String;", "getValue_color", "getCount", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBg_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getRating_icon_color", "getRating_count_text_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getRating_font_name", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getRating_count_font_name", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Rating extends Message {

        @NotNull
        public static final ProtoAdapter<Rating> ADAPTER = new j7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Rating.class), "type.googleapis.com/swiggy.im.v1.Variation.Rating", Syntax.PROTO_3, null, "swiggy/im/v1/item.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "bgGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final LinearGradient bg_gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String count;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "ratingCountFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final FontName rating_count_font_name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingCountTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String rating_count_text_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "ratingFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        @NotNull
        private final FontName rating_font_name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingIconColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String rating_icon_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String value_;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "valueColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String value_color;

        public /* synthetic */ Rating(String str, String str2, String str3, String str4, LinearGradient linearGradient, String str5, String str6, FontName fontName, FontName fontName2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : linearGradient, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 256) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
        }

        public static Rating a(Rating rating, LinearGradient linearGradient, ByteString byteString) {
            String str = rating.value_;
            String str2 = rating.value_color;
            String str3 = rating.count;
            String str4 = rating.background_color;
            String str5 = rating.rating_icon_color;
            String str6 = rating.rating_count_text_color;
            FontName fontName = rating.rating_font_name;
            FontName fontName2 = rating.rating_count_font_name;
            rating.getClass();
            return new Rating(str, str2, str3, str4, linearGradient, str5, str6, fontName, fontName2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Rating)) {
                return false;
            }
            Rating rating = (Rating) obj;
            return Intrinsics.e(unknownFields(), rating.unknownFields()) && Intrinsics.e(this.value_, rating.value_) && Intrinsics.e(this.value_color, rating.value_color) && Intrinsics.e(this.count, rating.count) && Intrinsics.e(this.background_color, rating.background_color) && Intrinsics.e(this.bg_gradient, rating.bg_gradient) && Intrinsics.e(this.rating_icon_color, rating.rating_icon_color) && Intrinsics.e(this.rating_count_text_color, rating.rating_count_text_color) && Intrinsics.e(this.rating_font_name, rating.rating_font_name) && Intrinsics.e(this.rating_count_font_name, rating.rating_count_font_name);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        public final LinearGradient getBg_gradient() {
            return this.bg_gradient;
        }

        @NotNull
        public final String getCount() {
            return this.count;
        }

        @NotNull
        public final FontName getRating_count_font_name() {
            return this.rating_count_font_name;
        }

        @NotNull
        public final String getRating_count_text_color() {
            return this.rating_count_text_color;
        }

        @NotNull
        public final FontName getRating_font_name() {
            return this.rating_font_name;
        }

        @NotNull
        public final String getRating_icon_color() {
            return this.rating_icon_color;
        }

        @NotNull
        public final String getValue_() {
            return this.value_;
        }

        @NotNull
        public final String getValue_color() {
            return this.value_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.value_), 37, this.value_color), 37, this.count), 37, this.background_color);
            LinearGradient linearGradient = this.bg_gradient;
            int iHashCode = this.rating_count_font_name.hashCode() + com.swiggy.assure.v1.x0.a(this.rating_font_name, defpackage.w.b(defpackage.w.b((iB + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37, 37, this.rating_icon_color), 37, this.rating_count_text_color), 37);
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
            com.google.android.gms.internal.ads.a.v("value_=", Internal.sanitize(this.value_), arrayList);
            com.google.android.gms.internal.ads.a.v("value_color=", Internal.sanitize(this.value_color), arrayList);
            com.google.android.gms.internal.ads.a.v("count=", Internal.sanitize(this.count), arrayList);
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            LinearGradient linearGradient = this.bg_gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("bg_gradient=", linearGradient, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("rating_icon_color=", Internal.sanitize(this.rating_icon_color), arrayList);
            com.google.android.gms.internal.ads.a.v("rating_count_text_color=", Internal.sanitize(this.rating_count_text_color), arrayList);
            com.google.android.gms.internal.ads.a.s("rating_font_name=", this.rating_font_name, arrayList);
            com.google.android.gms.internal.ads.a.s("rating_count_font_name=", this.rating_count_font_name, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Rating{", "}", null, 56);
        }

        public Rating() {
            this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        }

        public Rating(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, LinearGradient linearGradient, @NotNull String str5, @NotNull String str6, @NotNull FontName fontName, @NotNull FontName fontName2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.value_ = str;
            this.value_color = str2;
            this.count = str3;
            this.background_color = str4;
            this.bg_gradient = linearGradient;
            this.rating_icon_color = str5;
            this.rating_count_text_color = str6;
            this.rating_font_name = fontName;
            this.rating_count_font_name = fontName2;
        }
    }
}
