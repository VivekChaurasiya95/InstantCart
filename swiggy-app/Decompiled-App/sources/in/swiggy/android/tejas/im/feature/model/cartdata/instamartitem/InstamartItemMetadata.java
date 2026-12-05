package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import defpackage.w;
import in.swiggy.android.tejas.im.feature.listing.model.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b*\b\u0087\b\u0018\u0000 h2\u00020\u0001:\u0002ihBÍ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019BÁ\u0001\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0018\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b&\u0010%J\u0012\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b'\u0010%J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001fJ\u0018\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b+\u0010\"J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001fJ\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001fJ\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001fJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u001fJ\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u001fJ\u0012\u00101\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b1\u00102JÖ\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b5\u0010\u001fJ\u0010\u00106\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b6\u00107J\u001a\u00109\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b9\u0010:J'\u0010C\u001a\u00020@2\u0006\u0010;\u001a\u00020\u00002\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>H\u0001¢\u0006\u0004\bA\u0010BR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010D\u0012\u0004\bF\u0010G\u001a\u0004\bE\u0010\u001fR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010D\u0012\u0004\bI\u0010G\u001a\u0004\bH\u0010\u001fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010J\u0012\u0004\bK\u0010G\u001a\u0004\b\u0006\u0010\"R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010J\u0012\u0004\bM\u0010G\u001a\u0004\bL\u0010\"R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010N\u0012\u0004\bP\u0010G\u001a\u0004\bO\u0010%R\"\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010N\u0012\u0004\bR\u0010G\u001a\u0004\bQ\u0010%R\"\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010N\u0012\u0004\bT\u0010G\u001a\u0004\bS\u0010%R\"\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010D\u0012\u0004\bV\u0010G\u001a\u0004\bU\u0010\u001fR(\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010W\u0012\u0004\bY\u0010G\u001a\u0004\bX\u0010*R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010J\u0012\u0004\bZ\u0010G\u001a\u0004\b\u0010\u0010\"R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010D\u0012\u0004\b\\\u0010G\u001a\u0004\b[\u0010\u001fR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010D\u0012\u0004\b^\u0010G\u001a\u0004\b]\u0010\u001fR\"\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010D\u0012\u0004\b`\u0010G\u001a\u0004\b_\u0010\u001fR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010D\u0012\u0004\bb\u0010G\u001a\u0004\ba\u0010\u001fR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010D\u0012\u0004\bd\u0010G\u001a\u0004\bc\u0010\u001fR\"\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010e\u0012\u0004\bg\u0010G\u001a\u0004\bf\u00102¨\u0006j"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;", "", "", "productId", "displayName", "", "isAvail", "inStock", "", "maxAllowedQuantity", "weightInGrams", "subCategoryTypeMaxAllowedQuantity", "subCategoryType", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemVariation;", "variations", "isGiftBag", "parentProductId", "flashSaleSubText", "badgeBackgroundColor", "badgeText", "badgeTextColor", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/QuantityThresholdHalfCard;", "quantityThresholdHalfCard", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/QuantityThresholdHalfCard;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/QuantityThresholdHalfCard;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "()Ljava/lang/Integer;", "component6", "component7", "component8", "component9", "()Ljava/util/List;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/QuantityThresholdHalfCard;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/QuantityThresholdHalfCard;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getProductId", "getProductId$annotations", "()V", "getDisplayName", "getDisplayName$annotations", "Ljava/lang/Boolean;", "isAvail$annotations", "getInStock", "getInStock$annotations", "Ljava/lang/Integer;", "getMaxAllowedQuantity", "getMaxAllowedQuantity$annotations", "getWeightInGrams", "getWeightInGrams$annotations", "getSubCategoryTypeMaxAllowedQuantity", "getSubCategoryTypeMaxAllowedQuantity$annotations", "getSubCategoryType", "getSubCategoryType$annotations", "Ljava/util/List;", "getVariations", "getVariations$annotations", "isGiftBag$annotations", "getParentProductId", "getParentProductId$annotations", "getFlashSaleSubText", "getFlashSaleSubText$annotations", "getBadgeBackgroundColor", "getBadgeBackgroundColor$annotations", "getBadgeText", "getBadgeText$annotations", "getBadgeTextColor", "getBadgeTextColor$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/QuantityThresholdHalfCard;", "getQuantityThresholdHalfCard", "getQuantityThresholdHalfCard$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartItemMetadata {

    @SerializedName("badge_background_color")
    private final String badgeBackgroundColor;

    @SerializedName("badge_text")
    private final String badgeText;

    @SerializedName("badge_text_color")
    private final String badgeTextColor;

    @SerializedName("display_name")
    private final String displayName;

    @SerializedName("flash_sale_item_sub_text")
    private final String flashSaleSubText;

    @SerializedName("in_stock")
    private final Boolean inStock;

    @SerializedName("is_avail")
    private final Boolean isAvail;

    @SerializedName("gift_bag_item")
    private final Boolean isGiftBag;

    @SerializedName("max_allowed_quantity")
    private final Integer maxAllowedQuantity;

    @SerializedName("parent_product_id")
    private final String parentProductId;

    @SerializedName("product_id")
    private final String productId;

    @SerializedName("quantity_threshold_half_card")
    private final QuantityThresholdHalfCard quantityThresholdHalfCard;

    @SerializedName("sub_category_type")
    private final String subCategoryType;

    @SerializedName("sub_category_type_max_allowed_quantity")
    private final Integer subCategoryTypeMaxAllowedQuantity;

    @SerializedName("variations")
    private final List<InstamartItemVariation> variations;

    @SerializedName("weight_in_grams")
    private final Integer weightInGrams;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(20)), null, null, null, null, null, null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMetadata;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartItemMetadata$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartItemMetadata(String str, String str2, Boolean bool, Boolean bool2, Integer num, Integer num2, Integer num3, String str3, List list, Boolean bool3, String str4, String str5, String str6, String str7, String str8, QuantityThresholdHalfCard quantityThresholdHalfCard, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? null : bool2, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : num2, (i2 & 64) != 0 ? null : num3, (i2 & 128) != 0 ? null : str3, (i2 & 256) != 0 ? null : list, (i2 & 512) != 0 ? null : bool3, (i2 & 1024) != 0 ? null : str4, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str5, (i2 & 4096) != 0 ? null : str6, (i2 & 8192) != 0 ? null : str7, (i2 & 16384) != 0 ? null : str8, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : quantityThresholdHalfCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(InstamartItemVariation$$serializer.INSTANCE, 0);
    }

    public static /* synthetic */ void getBadgeBackgroundColor$annotations() {
    }

    public static /* synthetic */ void getBadgeText$annotations() {
    }

    public static /* synthetic */ void getBadgeTextColor$annotations() {
    }

    public static /* synthetic */ void getDisplayName$annotations() {
    }

    public static /* synthetic */ void getFlashSaleSubText$annotations() {
    }

    public static /* synthetic */ void getInStock$annotations() {
    }

    public static /* synthetic */ void getMaxAllowedQuantity$annotations() {
    }

    public static /* synthetic */ void getParentProductId$annotations() {
    }

    public static /* synthetic */ void getProductId$annotations() {
    }

    public static /* synthetic */ void getQuantityThresholdHalfCard$annotations() {
    }

    public static /* synthetic */ void getSubCategoryType$annotations() {
    }

    public static /* synthetic */ void getSubCategoryTypeMaxAllowedQuantity$annotations() {
    }

    public static /* synthetic */ void getVariations$annotations() {
    }

    public static /* synthetic */ void getWeightInGrams$annotations() {
    }

    public static /* synthetic */ void isAvail$annotations() {
    }

    public static /* synthetic */ void isGiftBag$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartItemMetadata self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.productId != null) {
            output.i(serialDesc, 0, z1.f88597a, self.productId);
        }
        if (output.o(serialDesc) || self.displayName != null) {
            output.i(serialDesc, 1, z1.f88597a, self.displayName);
        }
        if (output.o(serialDesc) || self.isAvail != null) {
            output.i(serialDesc, 2, h.f88527a, self.isAvail);
        }
        if (output.o(serialDesc) || self.inStock != null) {
            output.i(serialDesc, 3, h.f88527a, self.inStock);
        }
        if (output.o(serialDesc) || self.maxAllowedQuantity != null) {
            output.i(serialDesc, 4, o0.f88561a, self.maxAllowedQuantity);
        }
        if (output.o(serialDesc) || self.weightInGrams != null) {
            output.i(serialDesc, 5, o0.f88561a, self.weightInGrams);
        }
        if (output.o(serialDesc) || self.subCategoryTypeMaxAllowedQuantity != null) {
            output.i(serialDesc, 6, o0.f88561a, self.subCategoryTypeMaxAllowedQuantity);
        }
        if (output.o(serialDesc) || self.subCategoryType != null) {
            output.i(serialDesc, 7, z1.f88597a, self.subCategoryType);
        }
        if (output.o(serialDesc) || self.variations != null) {
            output.i(serialDesc, 8, lazyArr[8].getF87262a(), self.variations);
        }
        if (output.o(serialDesc) || self.isGiftBag != null) {
            output.i(serialDesc, 9, h.f88527a, self.isGiftBag);
        }
        if (output.o(serialDesc) || self.parentProductId != null) {
            output.i(serialDesc, 10, z1.f88597a, self.parentProductId);
        }
        if (output.o(serialDesc) || self.flashSaleSubText != null) {
            output.i(serialDesc, 11, z1.f88597a, self.flashSaleSubText);
        }
        if (output.o(serialDesc) || self.badgeBackgroundColor != null) {
            output.i(serialDesc, 12, z1.f88597a, self.badgeBackgroundColor);
        }
        if (output.o(serialDesc) || self.badgeText != null) {
            output.i(serialDesc, 13, z1.f88597a, self.badgeText);
        }
        if (output.o(serialDesc) || self.badgeTextColor != null) {
            output.i(serialDesc, 14, z1.f88597a, self.badgeTextColor);
        }
        if (!output.o(serialDesc) && self.quantityThresholdHalfCard == null) {
            return;
        }
        output.i(serialDesc, 15, QuantityThresholdHalfCard$$serializer.INSTANCE, self.quantityThresholdHalfCard);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getIsGiftBag() {
        return this.isGiftBag;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getParentProductId() {
        return this.parentProductId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFlashSaleSubText() {
        return this.flashSaleSubText;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getBadgeBackgroundColor() {
        return this.badgeBackgroundColor;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getBadgeText() {
        return this.badgeText;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getBadgeTextColor() {
        return this.badgeTextColor;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final QuantityThresholdHalfCard getQuantityThresholdHalfCard() {
        return this.quantityThresholdHalfCard;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsAvail() {
        return this.isAvail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getInStock() {
        return this.inStock;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getWeightInGrams() {
        return this.weightInGrams;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getSubCategoryTypeMaxAllowedQuantity() {
        return this.subCategoryTypeMaxAllowedQuantity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubCategoryType() {
        return this.subCategoryType;
    }

    public final List<InstamartItemVariation> component9() {
        return this.variations;
    }

    @NotNull
    public final InstamartItemMetadata copy(String productId, String displayName, Boolean isAvail, Boolean inStock, Integer maxAllowedQuantity, Integer weightInGrams, Integer subCategoryTypeMaxAllowedQuantity, String subCategoryType, List<InstamartItemVariation> variations, Boolean isGiftBag, String parentProductId, String flashSaleSubText, String badgeBackgroundColor, String badgeText, String badgeTextColor, QuantityThresholdHalfCard quantityThresholdHalfCard) {
        return new InstamartItemMetadata(productId, displayName, isAvail, inStock, maxAllowedQuantity, weightInGrams, subCategoryTypeMaxAllowedQuantity, subCategoryType, variations, isGiftBag, parentProductId, flashSaleSubText, badgeBackgroundColor, badgeText, badgeTextColor, quantityThresholdHalfCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartItemMetadata)) {
            return false;
        }
        InstamartItemMetadata instamartItemMetadata = (InstamartItemMetadata) other;
        return Intrinsics.e(this.productId, instamartItemMetadata.productId) && Intrinsics.e(this.displayName, instamartItemMetadata.displayName) && Intrinsics.e(this.isAvail, instamartItemMetadata.isAvail) && Intrinsics.e(this.inStock, instamartItemMetadata.inStock) && Intrinsics.e(this.maxAllowedQuantity, instamartItemMetadata.maxAllowedQuantity) && Intrinsics.e(this.weightInGrams, instamartItemMetadata.weightInGrams) && Intrinsics.e(this.subCategoryTypeMaxAllowedQuantity, instamartItemMetadata.subCategoryTypeMaxAllowedQuantity) && Intrinsics.e(this.subCategoryType, instamartItemMetadata.subCategoryType) && Intrinsics.e(this.variations, instamartItemMetadata.variations) && Intrinsics.e(this.isGiftBag, instamartItemMetadata.isGiftBag) && Intrinsics.e(this.parentProductId, instamartItemMetadata.parentProductId) && Intrinsics.e(this.flashSaleSubText, instamartItemMetadata.flashSaleSubText) && Intrinsics.e(this.badgeBackgroundColor, instamartItemMetadata.badgeBackgroundColor) && Intrinsics.e(this.badgeText, instamartItemMetadata.badgeText) && Intrinsics.e(this.badgeTextColor, instamartItemMetadata.badgeTextColor) && Intrinsics.e(this.quantityThresholdHalfCard, instamartItemMetadata.quantityThresholdHalfCard);
    }

    public final String getBadgeBackgroundColor() {
        return this.badgeBackgroundColor;
    }

    public final String getBadgeText() {
        return this.badgeText;
    }

    public final String getBadgeTextColor() {
        return this.badgeTextColor;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getFlashSaleSubText() {
        return this.flashSaleSubText;
    }

    public final Boolean getInStock() {
        return this.inStock;
    }

    public final Integer getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    public final String getParentProductId() {
        return this.parentProductId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final QuantityThresholdHalfCard getQuantityThresholdHalfCard() {
        return this.quantityThresholdHalfCard;
    }

    public final String getSubCategoryType() {
        return this.subCategoryType;
    }

    public final Integer getSubCategoryTypeMaxAllowedQuantity() {
        return this.subCategoryTypeMaxAllowedQuantity;
    }

    public final List<InstamartItemVariation> getVariations() {
        return this.variations;
    }

    public final Integer getWeightInGrams() {
        return this.weightInGrams;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isAvail;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.inStock;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.maxAllowedQuantity;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.weightInGrams;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.subCategoryTypeMaxAllowedQuantity;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.subCategoryType;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<InstamartItemVariation> list = this.variations;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool3 = this.isGiftBag;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str4 = this.parentProductId;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.flashSaleSubText;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.badgeBackgroundColor;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.badgeText;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.badgeTextColor;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        QuantityThresholdHalfCard quantityThresholdHalfCard = this.quantityThresholdHalfCard;
        return iHashCode15 + (quantityThresholdHalfCard != null ? quantityThresholdHalfCard.hashCode() : 0);
    }

    public final Boolean isAvail() {
        return this.isAvail;
    }

    public final Boolean isGiftBag() {
        return this.isGiftBag;
    }

    @NotNull
    public String toString() {
        String str = this.productId;
        String str2 = this.displayName;
        Boolean bool = this.isAvail;
        Boolean bool2 = this.inStock;
        Integer num = this.maxAllowedQuantity;
        Integer num2 = this.weightInGrams;
        Integer num3 = this.subCategoryTypeMaxAllowedQuantity;
        String str3 = this.subCategoryType;
        List<InstamartItemVariation> list = this.variations;
        Boolean bool3 = this.isGiftBag;
        String str4 = this.parentProductId;
        String str5 = this.flashSaleSubText;
        String str6 = this.badgeBackgroundColor;
        String str7 = this.badgeText;
        String str8 = this.badgeTextColor;
        QuantityThresholdHalfCard quantityThresholdHalfCard = this.quantityThresholdHalfCard;
        StringBuilder sbW = w.w("InstamartItemMetadata(productId=", str, ", displayName=", str2, ", isAvail=");
        a1.z(sbW, bool, ", inStock=", bool2, ", maxAllowedQuantity=");
        a1.A(sbW, num, ", weightInGrams=", num2, ", subCategoryTypeMaxAllowedQuantity=");
        a1.y(num3, ", subCategoryType=", str3, ", variations=", sbW);
        sbW.append(list);
        sbW.append(", isGiftBag=");
        sbW.append(bool3);
        sbW.append(", parentProductId=");
        androidx.compose.ui.unit.a.z(sbW, str4, ", flashSaleSubText=", str5, ", badgeBackgroundColor=");
        androidx.compose.ui.unit.a.z(sbW, str6, ", badgeText=", str7, ", badgeTextColor=");
        sbW.append(str8);
        sbW.append(", quantityThresholdHalfCard=");
        sbW.append(quantityThresholdHalfCard);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ InstamartItemMetadata(int i2, String str, String str2, Boolean bool, Boolean bool2, Integer num, Integer num2, Integer num3, String str3, List list, Boolean bool3, String str4, String str5, String str6, String str7, String str8, QuantityThresholdHalfCard quantityThresholdHalfCard, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.productId = null;
        } else {
            this.productId = str;
        }
        if ((i2 & 2) == 0) {
            this.displayName = null;
        } else {
            this.displayName = str2;
        }
        if ((i2 & 4) == 0) {
            this.isAvail = null;
        } else {
            this.isAvail = bool;
        }
        if ((i2 & 8) == 0) {
            this.inStock = null;
        } else {
            this.inStock = bool2;
        }
        if ((i2 & 16) == 0) {
            this.maxAllowedQuantity = null;
        } else {
            this.maxAllowedQuantity = num;
        }
        if ((i2 & 32) == 0) {
            this.weightInGrams = null;
        } else {
            this.weightInGrams = num2;
        }
        if ((i2 & 64) == 0) {
            this.subCategoryTypeMaxAllowedQuantity = null;
        } else {
            this.subCategoryTypeMaxAllowedQuantity = num3;
        }
        if ((i2 & 128) == 0) {
            this.subCategoryType = null;
        } else {
            this.subCategoryType = str3;
        }
        if ((i2 & 256) == 0) {
            this.variations = null;
        } else {
            this.variations = list;
        }
        if ((i2 & 512) == 0) {
            this.isGiftBag = null;
        } else {
            this.isGiftBag = bool3;
        }
        if ((i2 & 1024) == 0) {
            this.parentProductId = null;
        } else {
            this.parentProductId = str4;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.flashSaleSubText = null;
        } else {
            this.flashSaleSubText = str5;
        }
        if ((i2 & 4096) == 0) {
            this.badgeBackgroundColor = null;
        } else {
            this.badgeBackgroundColor = str6;
        }
        if ((i2 & 8192) == 0) {
            this.badgeText = null;
        } else {
            this.badgeText = str7;
        }
        if ((i2 & 16384) == 0) {
            this.badgeTextColor = null;
        } else {
            this.badgeTextColor = str8;
        }
        if ((i2 & MessageValidator.MAX_MESSAGE_LEN) == 0) {
            this.quantityThresholdHalfCard = null;
        } else {
            this.quantityThresholdHalfCard = quantityThresholdHalfCard;
        }
    }

    public InstamartItemMetadata(String str, String str2, Boolean bool, Boolean bool2, Integer num, Integer num2, Integer num3, String str3, List<InstamartItemVariation> list, Boolean bool3, String str4, String str5, String str6, String str7, String str8, QuantityThresholdHalfCard quantityThresholdHalfCard) {
        this.productId = str;
        this.displayName = str2;
        this.isAvail = bool;
        this.inStock = bool2;
        this.maxAllowedQuantity = num;
        this.weightInGrams = num2;
        this.subCategoryTypeMaxAllowedQuantity = num3;
        this.subCategoryType = str3;
        this.variations = list;
        this.isGiftBag = bool3;
        this.parentProductId = str4;
        this.flashSaleSubText = str5;
        this.badgeBackgroundColor = str6;
        this.badgeText = str7;
        this.badgeTextColor = str8;
        this.quantityThresholdHalfCard = quantityThresholdHalfCard;
    }

    public InstamartItemMetadata() {
        this((String) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (List) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (QuantityThresholdHalfCard) null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, (DefaultConstructorMarker) null);
    }
}
