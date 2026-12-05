package in.swiggy.android.tejas.im.feature.listing.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.systemcheck.tools.c;
import java.io.Serializable;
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
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b \b\u0087\b\u0018\u0000 h2\u00020\u0001:\u0002ihB¥\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b¢\u0006\u0004\b\u001c\u0010\u001dBÑ\u0001\b\u0010\u0012\u0006\u0010\u001e\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001c\u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b(\u0010'J\u0010\u0010)\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b)\u0010'J\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010#J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010#J\u0010\u0010.\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b8\u00109J\u0018\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b:\u0010,J\u0018\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b;\u0010,JÐ\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00022\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b>\u0010#J\u0010\u0010?\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b?\u0010'J\u001a\u0010C\u001a\u00020B2\b\u0010A\u001a\u0004\u0018\u00010@HÖ\u0003¢\u0006\u0004\bC\u0010DJ'\u0010M\u001a\u00020J2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH\u0001¢\u0006\u0004\bK\u0010LR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010N\u001a\u0004\bO\u0010#R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010N\u001a\u0004\bP\u0010#R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010N\u001a\u0004\bQ\u0010#R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010R\u001a\u0004\bS\u0010'R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010R\u001a\u0004\bT\u0010'R\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010R\u001a\u0004\bU\u0010'R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010N\u001a\u0004\bV\u0010#R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010W\u001a\u0004\bX\u0010,R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010N\u001a\u0004\bY\u0010#R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010Z\u001a\u0004\b[\u0010/R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\\\u001a\u0004\b]\u00101R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010^\u001a\u0004\b_\u00103R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010`\u001a\u0004\ba\u00105R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010b\u001a\u0004\bc\u00107R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010d\u001a\u0004\be\u00109R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010W\u001a\u0004\bf\u0010,R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010W\u001a\u0004\bg\u0010,¨\u0006j"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;", "Ljava/io/Serializable;", "", "id", "spin", "displayName", "", "weightInGrams", "volumetricWeight", "maxAllowedQuantity", "quantity", "", "images", "subCategoryType", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;", "price", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuMeta;", "meta", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;", "dimensions", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuInventory;", "inventory", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuCartAllowedQuantity;", "cartAllowedQuantity", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuSkuSlotInfo;", "skuSlotInfo", "couponLessOffers", "attributeTags", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuMeta;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuInventory;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuCartAllowedQuantity;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuSkuSlotInfo;Ljava/util/List;Ljava/util/List;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuMeta;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuInventory;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuCartAllowedQuantity;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuSkuSlotInfo;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "component8", "()Ljava/util/List;", "component9", "component10", "()Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;", "component11", "()Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuMeta;", "component12", "()Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;", "component13", "()Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuInventory;", "component14", "()Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuCartAllowedQuantity;", "component15", "()Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuSkuSlotInfo;", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuMeta;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuInventory;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuCartAllowedQuantity;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuSkuSlotInfo;Ljava/util/List;Ljava/util/List;)Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getId", "getSpin", "getDisplayName", "I", "getWeightInGrams", "getVolumetricWeight", "getMaxAllowedQuantity", "getQuantity", "Ljava/util/List;", "getImages", "getSubCategoryType", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;", "getPrice", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuMeta;", "getMeta", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuDimensions;", "getDimensions", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuInventory;", "getInventory", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuCartAllowedQuantity;", "getCartAllowedQuantity", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuSkuSlotInfo;", "getSkuSlotInfo", "getCouponLessOffers", "getAttributeTags", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MartMenuVariation implements Serializable {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("attribute_tags")
    private final List<String> attributeTags;

    @SerializedName("cart_allowed_quantity")
    @NotNull
    private final MartMenuCartAllowedQuantity cartAllowedQuantity;

    @SerializedName("coupon_less_offers")
    private final List<String> couponLessOffers;

    @SerializedName("dimensions")
    @NotNull
    private final MartMenuDimensions dimensions;

    @SerializedName("display_name")
    @NotNull
    private final String displayName;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("images")
    @NotNull
    private final List<String> images;

    @SerializedName("inventory")
    @NotNull
    private final MartMenuInventory inventory;

    @SerializedName("max_allowed_quantity")
    private final int maxAllowedQuantity;

    @SerializedName("meta")
    @NotNull
    private final MartMenuMeta meta;

    @SerializedName("price")
    @NotNull
    private final MartMenuPrice price;

    @SerializedName("quantity")
    @NotNull
    private final String quantity;

    @SerializedName("sku_slot_info")
    @NotNull
    private final MartMenuSkuSlotInfo skuSlotInfo;

    @SerializedName("spin")
    @NotNull
    private final String spin;

    @SerializedName("sub_category_type")
    @NotNull
    private final String subCategoryType;

    @SerializedName("volumetric_weight")
    private final int volumetricWeight;

    @SerializedName("weight_in_grams")
    private final int weightInGrams;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MartMenuVariation$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(28)), null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(29)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(0))};
    }

    public MartMenuVariation(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, int i3, int i4, @NotNull String str4, @NotNull List<String> list, @NotNull String str5, @NotNull MartMenuPrice martMenuPrice, @NotNull MartMenuMeta martMenuMeta, @NotNull MartMenuDimensions martMenuDimensions, @NotNull MartMenuInventory martMenuInventory, @NotNull MartMenuCartAllowedQuantity martMenuCartAllowedQuantity, @NotNull MartMenuSkuSlotInfo martMenuSkuSlotInfo, List<String> list2, List<String> list3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        str5.getClass();
        martMenuPrice.getClass();
        martMenuMeta.getClass();
        martMenuDimensions.getClass();
        martMenuInventory.getClass();
        martMenuCartAllowedQuantity.getClass();
        martMenuSkuSlotInfo.getClass();
        this.id = str;
        this.spin = str2;
        this.displayName = str3;
        this.weightInGrams = i2;
        this.volumetricWeight = i3;
        this.maxAllowedQuantity = i4;
        this.quantity = str4;
        this.images = list;
        this.subCategoryType = str5;
        this.price = martMenuPrice;
        this.meta = martMenuMeta;
        this.dimensions = martMenuDimensions;
        this.inventory = martMenuInventory;
        this.cartAllowedQuantity = martMenuCartAllowedQuantity;
        this.skuSlotInfo = martMenuSkuSlotInfo;
        this.couponLessOffers = list2;
        this.attributeTags = list3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(z1.f88597a, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new e(z1.f88597a, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MartMenuVariation copy$default(MartMenuVariation martMenuVariation, String str, String str2, String str3, int i2, int i3, int i4, String str4, List list, String str5, MartMenuPrice martMenuPrice, MartMenuMeta martMenuMeta, MartMenuDimensions martMenuDimensions, MartMenuInventory martMenuInventory, MartMenuCartAllowedQuantity martMenuCartAllowedQuantity, MartMenuSkuSlotInfo martMenuSkuSlotInfo, List list2, List list3, int i5, Object obj) {
        List list4;
        List list5;
        String str6 = (i5 & 1) != 0 ? martMenuVariation.id : str;
        String str7 = (i5 & 2) != 0 ? martMenuVariation.spin : str2;
        String str8 = (i5 & 4) != 0 ? martMenuVariation.displayName : str3;
        int i6 = (i5 & 8) != 0 ? martMenuVariation.weightInGrams : i2;
        int i7 = (i5 & 16) != 0 ? martMenuVariation.volumetricWeight : i3;
        int i8 = (i5 & 32) != 0 ? martMenuVariation.maxAllowedQuantity : i4;
        String str9 = (i5 & 64) != 0 ? martMenuVariation.quantity : str4;
        List list6 = (i5 & 128) != 0 ? martMenuVariation.images : list;
        String str10 = (i5 & 256) != 0 ? martMenuVariation.subCategoryType : str5;
        MartMenuPrice martMenuPrice2 = (i5 & 512) != 0 ? martMenuVariation.price : martMenuPrice;
        MartMenuMeta martMenuMeta2 = (i5 & 1024) != 0 ? martMenuVariation.meta : martMenuMeta;
        MartMenuDimensions martMenuDimensions2 = (i5 & Barcode.FORMAT_PDF417) != 0 ? martMenuVariation.dimensions : martMenuDimensions;
        MartMenuInventory martMenuInventory2 = (i5 & 4096) != 0 ? martMenuVariation.inventory : martMenuInventory;
        MartMenuCartAllowedQuantity martMenuCartAllowedQuantity2 = (i5 & 8192) != 0 ? martMenuVariation.cartAllowedQuantity : martMenuCartAllowedQuantity;
        String str11 = str6;
        MartMenuSkuSlotInfo martMenuSkuSlotInfo2 = (i5 & 16384) != 0 ? martMenuVariation.skuSlotInfo : martMenuSkuSlotInfo;
        List list7 = (i5 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? martMenuVariation.couponLessOffers : list2;
        if ((i5 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            list5 = list7;
            list4 = martMenuVariation.attributeTags;
        } else {
            list4 = list3;
            list5 = list7;
        }
        return martMenuVariation.copy(str11, str7, str8, i6, i7, i8, str9, list6, str10, martMenuPrice2, martMenuMeta2, martMenuDimensions2, martMenuInventory2, martMenuCartAllowedQuantity2, martMenuSkuSlotInfo2, list5, list4);
    }

    public static final /* synthetic */ void write$Self$tejas(MartMenuVariation self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.id);
        output.z(serialDesc, 1, self.spin);
        output.z(serialDesc, 2, self.displayName);
        output.u(3, self.weightInGrams, serialDesc);
        output.u(4, self.volumetricWeight, serialDesc);
        output.u(5, self.maxAllowedQuantity, serialDesc);
        output.z(serialDesc, 6, self.quantity);
        output.C(serialDesc, 7, lazyArr[7].getF87262a(), self.images);
        output.z(serialDesc, 8, self.subCategoryType);
        output.C(serialDesc, 9, MartMenuPrice$$serializer.INSTANCE, self.price);
        output.C(serialDesc, 10, MartMenuMeta$$serializer.INSTANCE, self.meta);
        output.C(serialDesc, 11, MartMenuDimensions$$serializer.INSTANCE, self.dimensions);
        output.C(serialDesc, 12, MartMenuInventory$$serializer.INSTANCE, self.inventory);
        output.C(serialDesc, 13, MartMenuCartAllowedQuantity$$serializer.INSTANCE, self.cartAllowedQuantity);
        output.C(serialDesc, 14, MartMenuSkuSlotInfo$$serializer.INSTANCE, self.skuSlotInfo);
        output.i(serialDesc, 15, lazyArr[15].getF87262a(), self.couponLessOffers);
        output.i(serialDesc, 16, lazyArr[16].getF87262a(), self.attributeTags);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final MartMenuPrice getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final MartMenuMeta getMeta() {
        return this.meta;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final MartMenuDimensions getDimensions() {
        return this.dimensions;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final MartMenuInventory getInventory() {
        return this.inventory;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final MartMenuCartAllowedQuantity getCartAllowedQuantity() {
        return this.cartAllowedQuantity;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final MartMenuSkuSlotInfo getSkuSlotInfo() {
        return this.skuSlotInfo;
    }

    public final List<String> component16() {
        return this.couponLessOffers;
    }

    public final List<String> component17() {
        return this.attributeTags;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSpin() {
        return this.spin;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWeightInGrams() {
        return this.weightInGrams;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVolumetricWeight() {
        return this.volumetricWeight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final List<String> component8() {
        return this.images;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSubCategoryType() {
        return this.subCategoryType;
    }

    @NotNull
    public final MartMenuVariation copy(@NotNull String id, @NotNull String spin, @NotNull String displayName, int weightInGrams, int volumetricWeight, int maxAllowedQuantity, @NotNull String quantity, @NotNull List<String> images, @NotNull String subCategoryType, @NotNull MartMenuPrice price, @NotNull MartMenuMeta meta, @NotNull MartMenuDimensions dimensions, @NotNull MartMenuInventory inventory, @NotNull MartMenuCartAllowedQuantity cartAllowedQuantity, @NotNull MartMenuSkuSlotInfo skuSlotInfo, List<String> couponLessOffers, List<String> attributeTags) {
        id.getClass();
        spin.getClass();
        displayName.getClass();
        quantity.getClass();
        images.getClass();
        subCategoryType.getClass();
        price.getClass();
        meta.getClass();
        dimensions.getClass();
        inventory.getClass();
        cartAllowedQuantity.getClass();
        skuSlotInfo.getClass();
        return new MartMenuVariation(id, spin, displayName, weightInGrams, volumetricWeight, maxAllowedQuantity, quantity, images, subCategoryType, price, meta, dimensions, inventory, cartAllowedQuantity, skuSlotInfo, couponLessOffers, attributeTags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MartMenuVariation)) {
            return false;
        }
        MartMenuVariation martMenuVariation = (MartMenuVariation) other;
        return Intrinsics.e(this.id, martMenuVariation.id) && Intrinsics.e(this.spin, martMenuVariation.spin) && Intrinsics.e(this.displayName, martMenuVariation.displayName) && this.weightInGrams == martMenuVariation.weightInGrams && this.volumetricWeight == martMenuVariation.volumetricWeight && this.maxAllowedQuantity == martMenuVariation.maxAllowedQuantity && Intrinsics.e(this.quantity, martMenuVariation.quantity) && Intrinsics.e(this.images, martMenuVariation.images) && Intrinsics.e(this.subCategoryType, martMenuVariation.subCategoryType) && Intrinsics.e(this.price, martMenuVariation.price) && Intrinsics.e(this.meta, martMenuVariation.meta) && Intrinsics.e(this.dimensions, martMenuVariation.dimensions) && Intrinsics.e(this.inventory, martMenuVariation.inventory) && Intrinsics.e(this.cartAllowedQuantity, martMenuVariation.cartAllowedQuantity) && Intrinsics.e(this.skuSlotInfo, martMenuVariation.skuSlotInfo) && Intrinsics.e(this.couponLessOffers, martMenuVariation.couponLessOffers) && Intrinsics.e(this.attributeTags, martMenuVariation.attributeTags);
    }

    public final List<String> getAttributeTags() {
        return this.attributeTags;
    }

    @NotNull
    public final MartMenuCartAllowedQuantity getCartAllowedQuantity() {
        return this.cartAllowedQuantity;
    }

    public final List<String> getCouponLessOffers() {
        return this.couponLessOffers;
    }

    @NotNull
    public final MartMenuDimensions getDimensions() {
        return this.dimensions;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> getImages() {
        return this.images;
    }

    @NotNull
    public final MartMenuInventory getInventory() {
        return this.inventory;
    }

    public final int getMaxAllowedQuantity() {
        return this.maxAllowedQuantity;
    }

    @NotNull
    public final MartMenuMeta getMeta() {
        return this.meta;
    }

    @NotNull
    public final MartMenuPrice getPrice() {
        return this.price;
    }

    @NotNull
    public final String getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final MartMenuSkuSlotInfo getSkuSlotInfo() {
        return this.skuSlotInfo;
    }

    @NotNull
    public final String getSpin() {
        return this.spin;
    }

    @NotNull
    public final String getSubCategoryType() {
        return this.subCategoryType;
    }

    public final int getVolumetricWeight() {
        return this.volumetricWeight;
    }

    public final int getWeightInGrams() {
        return this.weightInGrams;
    }

    public int hashCode() {
        int iHashCode = (this.skuSlotInfo.hashCode() + ((this.cartAllowedQuantity.hashCode() + ((this.inventory.hashCode() + ((this.dimensions.hashCode() + ((this.meta.hashCode() + ((this.price.hashCode() + w.b(l.d(w.b(l.b(this.maxAllowedQuantity, l.b(this.volumetricWeight, l.b(this.weightInGrams, w.b(w.b(this.id.hashCode() * 31, 31, this.spin), 31, this.displayName), 31), 31), 31), 31, this.quantity), 31, this.images), 31, this.subCategoryType)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        List<String> list = this.couponLessOffers;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.attributeTags;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.spin;
        String str3 = this.displayName;
        int i2 = this.weightInGrams;
        int i3 = this.volumetricWeight;
        int i4 = this.maxAllowedQuantity;
        String str4 = this.quantity;
        List<String> list = this.images;
        String str5 = this.subCategoryType;
        MartMenuPrice martMenuPrice = this.price;
        MartMenuMeta martMenuMeta = this.meta;
        MartMenuDimensions martMenuDimensions = this.dimensions;
        MartMenuInventory martMenuInventory = this.inventory;
        MartMenuCartAllowedQuantity martMenuCartAllowedQuantity = this.cartAllowedQuantity;
        MartMenuSkuSlotInfo martMenuSkuSlotInfo = this.skuSlotInfo;
        List<String> list2 = this.couponLessOffers;
        List<String> list3 = this.attributeTags;
        StringBuilder sbW = w.w("MartMenuVariation(id=", str, ", spin=", str2, ", displayName=");
        androidx.compose.ui.unit.a.y(sbW, str3, ", weightInGrams=", i2, ", volumetricWeight=");
        l.B(i3, i4, ", maxAllowedQuantity=", ", quantity=", sbW);
        androidx.activity.a.A(sbW, str4, ", images=", list, ", subCategoryType=");
        sbW.append(str5);
        sbW.append(", price=");
        sbW.append(martMenuPrice);
        sbW.append(", meta=");
        sbW.append(martMenuMeta);
        sbW.append(", dimensions=");
        sbW.append(martMenuDimensions);
        sbW.append(", inventory=");
        sbW.append(martMenuInventory);
        sbW.append(", cartAllowedQuantity=");
        sbW.append(martMenuCartAllowedQuantity);
        sbW.append(", skuSlotInfo=");
        sbW.append(martMenuSkuSlotInfo);
        sbW.append(", couponLessOffers=");
        sbW.append(list2);
        sbW.append(", attributeTags=");
        return a1.m(sbW, list3, ")");
    }

    public /* synthetic */ MartMenuVariation(int i2, String str, String str2, String str3, int i3, int i4, int i5, String str4, List list, String str5, MartMenuPrice martMenuPrice, MartMenuMeta martMenuMeta, MartMenuDimensions martMenuDimensions, MartMenuInventory martMenuInventory, MartMenuCartAllowedQuantity martMenuCartAllowedQuantity, MartMenuSkuSlotInfo martMenuSkuSlotInfo, List list2, List list3, u1 u1Var) {
        if (131071 != (i2 & 131071)) {
            a2.b(i2, 131071, MartMenuVariation$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.spin = str2;
        this.displayName = str3;
        this.weightInGrams = i3;
        this.volumetricWeight = i4;
        this.maxAllowedQuantity = i5;
        this.quantity = str4;
        this.images = list;
        this.subCategoryType = str5;
        this.price = martMenuPrice;
        this.meta = martMenuMeta;
        this.dimensions = martMenuDimensions;
        this.inventory = martMenuInventory;
        this.cartAllowedQuantity = martMenuCartAllowedQuantity;
        this.skuSlotInfo = martMenuSkuSlotInfo;
        this.couponLessOffers = list2;
        this.attributeTags = list3;
    }
}
