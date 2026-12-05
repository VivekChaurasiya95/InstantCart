package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g;
import in.swiggy.android.tejas.im.feature.listing.model.a;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartLocation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartLocation$$serializer;
import java.util.HashMap;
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
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.h0;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b(\b\u0087\b\u0018\u0000 d2\u00020\u0001:\u0002edB¿\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012(\b\u0002\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018B\u00ad\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0017\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001eJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b*\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b+\u0010)J\u0012\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b,\u0010)J0\u0010-\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0013HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b/\u00100JÌ\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062(\b\u0002\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u0010\u001eJ\u0010\u00104\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b4\u0010\"J\u001a\u00107\u001a\u0002062\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b7\u00108J'\u0010A\u001a\u00020>2\u0006\u00109\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0001¢\u0006\u0004\b?\u0010@R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010B\u0012\u0004\bD\u0010E\u001a\u0004\bC\u0010\u001eR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010B\u0012\u0004\bG\u0010E\u001a\u0004\bF\u0010\u001eR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010B\u0012\u0004\bI\u0010E\u001a\u0004\bH\u0010\u001eR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010J\u0012\u0004\bL\u0010E\u001a\u0004\bK\u0010\"R\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010M\u0012\u0004\bO\u0010E\u001a\u0004\bN\u0010$R(\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010P\u0012\u0004\bR\u0010E\u001a\u0004\bQ\u0010&R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010B\u0012\u0004\bT\u0010E\u001a\u0004\bS\u0010\u001eR\"\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010U\u0012\u0004\bW\u0010E\u001a\u0004\bV\u0010)R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010U\u0012\u0004\bY\u0010E\u001a\u0004\bX\u0010)R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010U\u0012\u0004\b[\u0010E\u001a\u0004\bZ\u0010)R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010U\u0012\u0004\b]\u0010E\u001a\u0004\b\\\u0010)R@\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010^\u0012\u0004\b`\u0010E\u001a\u0004\b_\u0010.R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010a\u0012\u0004\bc\u0010E\u001a\u0004\bb\u00100¨\u0006f"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartStoresInfo;", "", "", "name", "address", "imageId", "", "id", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;", FirebaseAnalytics.Param.LOCATION, "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartCategories;", g.CATEGORIES_XP_KEY, "storeType", "maxAllowedCartWeightInGrams", "maxAllowedCartVolumeInCc", "maxAllowedItemsInCart", "minimumOrderValueInRs", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "subCategoryTypeMaxAllowedWeights", "Lin/swiggy/android/tejas/im/feature/model/cartdata/BulkCartConstraints;", "bulkConstraints", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/HashMap;Lin/swiggy/android/tejas/im/feature/model/cartdata/BulkCartConstraints;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/HashMap;Lin/swiggy/android/tejas/im/feature/model/cartdata/BulkCartConstraints;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;", "component6", "()Ljava/util/List;", "component7", "component8", "()Ljava/lang/Integer;", "component9", "component10", "component11", "component12", "()Ljava/util/HashMap;", "component13", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/BulkCartConstraints;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/HashMap;Lin/swiggy/android/tejas/im/feature/model/cartdata/BulkCartConstraints;)Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartStoresInfo;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartStoresInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getName", "getName$annotations", "()V", "getAddress", "getAddress$annotations", "getImageId", "getImageId$annotations", "I", "getId", "getId$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartLocation;", "getLocation", "getLocation$annotations", "Ljava/util/List;", "getCategories", "getCategories$annotations", "getStoreType", "getStoreType$annotations", "Ljava/lang/Integer;", "getMaxAllowedCartWeightInGrams", "getMaxAllowedCartWeightInGrams$annotations", "getMaxAllowedCartVolumeInCc", "getMaxAllowedCartVolumeInCc$annotations", "getMaxAllowedItemsInCart", "getMaxAllowedItemsInCart$annotations", "getMinimumOrderValueInRs", "getMinimumOrderValueInRs$annotations", "Ljava/util/HashMap;", "getSubCategoryTypeMaxAllowedWeights", "getSubCategoryTypeMaxAllowedWeights$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/BulkCartConstraints;", "getBulkConstraints", "getBulkConstraints$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class InstamartStoresInfo {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("address")
    private final String address;

    @SerializedName("bulkCartConstraints")
    private final BulkCartConstraints bulkConstraints;

    @SerializedName(g.CATEGORIES_XP_KEY)
    private final List<InstamartCategories> categories;

    @SerializedName("id")
    private final int id;

    @SerializedName("imageId")
    private final String imageId;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private final InstamartLocation location;

    @SerializedName("maxAllowedCartVolumeInCc")
    private final Integer maxAllowedCartVolumeInCc;

    @SerializedName("maxAllowedCartWeightInGrams")
    private final Integer maxAllowedCartWeightInGrams;

    @SerializedName("maxAllowedItemsInCart")
    private final Integer maxAllowedItemsInCart;

    @SerializedName("minimumOrderValueInRs")
    private final Integer minimumOrderValueInRs;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("storeType")
    private final String storeType;

    @SerializedName("subCategoryTypeMaxAllowedWeights")
    private final HashMap<String, Integer> subCategoryTypeMaxAllowedWeights;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartStoresInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartStoresInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartStoresInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(9)), null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(10)), null};
    }

    public /* synthetic */ InstamartStoresInfo(int i2, String str, String str2, String str3, int i3, InstamartLocation instamartLocation, List list, String str4, Integer num, Integer num2, Integer num3, Integer num4, HashMap map, BulkCartConstraints bulkCartConstraints, u1 u1Var) {
        if (9 != (i2 & 9)) {
            a2.b(i2, 9, InstamartStoresInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.name = str;
        if ((i2 & 2) == 0) {
            this.address = null;
        } else {
            this.address = str2;
        }
        if ((i2 & 4) == 0) {
            this.imageId = null;
        } else {
            this.imageId = str3;
        }
        this.id = i3;
        if ((i2 & 16) == 0) {
            this.location = null;
        } else {
            this.location = instamartLocation;
        }
        if ((i2 & 32) == 0) {
            this.categories = null;
        } else {
            this.categories = list;
        }
        if ((i2 & 64) == 0) {
            this.storeType = null;
        } else {
            this.storeType = str4;
        }
        if ((i2 & 128) == 0) {
            this.maxAllowedCartWeightInGrams = null;
        } else {
            this.maxAllowedCartWeightInGrams = num;
        }
        if ((i2 & 256) == 0) {
            this.maxAllowedCartVolumeInCc = null;
        } else {
            this.maxAllowedCartVolumeInCc = num2;
        }
        if ((i2 & 512) == 0) {
            this.maxAllowedItemsInCart = null;
        } else {
            this.maxAllowedItemsInCart = num3;
        }
        if ((i2 & 1024) == 0) {
            this.minimumOrderValueInRs = null;
        } else {
            this.minimumOrderValueInRs = num4;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.subCategoryTypeMaxAllowedWeights = null;
        } else {
            this.subCategoryTypeMaxAllowedWeights = map;
        }
        if ((i2 & 4096) == 0) {
            this.bulkConstraints = null;
        } else {
            this.bulkConstraints = bulkCartConstraints;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(InstamartCategories$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new h0(z1.f88597a, o0.f88561a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InstamartStoresInfo copy$default(InstamartStoresInfo instamartStoresInfo, String str, String str2, String str3, int i2, InstamartLocation instamartLocation, List list, String str4, Integer num, Integer num2, Integer num3, Integer num4, HashMap map, BulkCartConstraints bulkCartConstraints, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = instamartStoresInfo.name;
        }
        return instamartStoresInfo.copy(str, (i3 & 2) != 0 ? instamartStoresInfo.address : str2, (i3 & 4) != 0 ? instamartStoresInfo.imageId : str3, (i3 & 8) != 0 ? instamartStoresInfo.id : i2, (i3 & 16) != 0 ? instamartStoresInfo.location : instamartLocation, (i3 & 32) != 0 ? instamartStoresInfo.categories : list, (i3 & 64) != 0 ? instamartStoresInfo.storeType : str4, (i3 & 128) != 0 ? instamartStoresInfo.maxAllowedCartWeightInGrams : num, (i3 & 256) != 0 ? instamartStoresInfo.maxAllowedCartVolumeInCc : num2, (i3 & 512) != 0 ? instamartStoresInfo.maxAllowedItemsInCart : num3, (i3 & 1024) != 0 ? instamartStoresInfo.minimumOrderValueInRs : num4, (i3 & Barcode.FORMAT_PDF417) != 0 ? instamartStoresInfo.subCategoryTypeMaxAllowedWeights : map, (i3 & 4096) != 0 ? instamartStoresInfo.bulkConstraints : bulkCartConstraints);
    }

    public static /* synthetic */ void getAddress$annotations() {
    }

    public static /* synthetic */ void getBulkConstraints$annotations() {
    }

    public static /* synthetic */ void getCategories$annotations() {
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getImageId$annotations() {
    }

    public static /* synthetic */ void getLocation$annotations() {
    }

    public static /* synthetic */ void getMaxAllowedCartVolumeInCc$annotations() {
    }

    public static /* synthetic */ void getMaxAllowedCartWeightInGrams$annotations() {
    }

    public static /* synthetic */ void getMaxAllowedItemsInCart$annotations() {
    }

    public static /* synthetic */ void getMinimumOrderValueInRs$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getStoreType$annotations() {
    }

    public static /* synthetic */ void getSubCategoryTypeMaxAllowedWeights$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartStoresInfo self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.name);
        if (output.o(serialDesc) || self.address != null) {
            output.i(serialDesc, 1, z1.f88597a, self.address);
        }
        if (output.o(serialDesc) || self.imageId != null) {
            output.i(serialDesc, 2, z1.f88597a, self.imageId);
        }
        output.u(3, self.id, serialDesc);
        if (output.o(serialDesc) || self.location != null) {
            output.i(serialDesc, 4, InstamartLocation$$serializer.INSTANCE, self.location);
        }
        if (output.o(serialDesc) || self.categories != null) {
            output.i(serialDesc, 5, lazyArr[5].getF87262a(), self.categories);
        }
        if (output.o(serialDesc) || self.storeType != null) {
            output.i(serialDesc, 6, z1.f88597a, self.storeType);
        }
        if (output.o(serialDesc) || self.maxAllowedCartWeightInGrams != null) {
            output.i(serialDesc, 7, o0.f88561a, self.maxAllowedCartWeightInGrams);
        }
        if (output.o(serialDesc) || self.maxAllowedCartVolumeInCc != null) {
            output.i(serialDesc, 8, o0.f88561a, self.maxAllowedCartVolumeInCc);
        }
        if (output.o(serialDesc) || self.maxAllowedItemsInCart != null) {
            output.i(serialDesc, 9, o0.f88561a, self.maxAllowedItemsInCart);
        }
        if (output.o(serialDesc) || self.minimumOrderValueInRs != null) {
            output.i(serialDesc, 10, o0.f88561a, self.minimumOrderValueInRs);
        }
        if (output.o(serialDesc) || self.subCategoryTypeMaxAllowedWeights != null) {
            output.i(serialDesc, 11, lazyArr[11].getF87262a(), self.subCategoryTypeMaxAllowedWeights);
        }
        if (!output.o(serialDesc) && self.bulkConstraints == null) {
            return;
        }
        output.i(serialDesc, 12, BulkCartConstraints$$serializer.INSTANCE, self.bulkConstraints);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getMaxAllowedItemsInCart() {
        return this.maxAllowedItemsInCart;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getMinimumOrderValueInRs() {
        return this.minimumOrderValueInRs;
    }

    public final HashMap<String, Integer> component12() {
        return this.subCategoryTypeMaxAllowedWeights;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final BulkCartConstraints getBulkConstraints() {
        return this.bulkConstraints;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final InstamartLocation getLocation() {
        return this.location;
    }

    public final List<InstamartCategories> component6() {
        return this.categories;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStoreType() {
        return this.storeType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getMaxAllowedCartWeightInGrams() {
        return this.maxAllowedCartWeightInGrams;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getMaxAllowedCartVolumeInCc() {
        return this.maxAllowedCartVolumeInCc;
    }

    @NotNull
    public final InstamartStoresInfo copy(@NotNull String name, String address, String imageId, int id, InstamartLocation location, List<InstamartCategories> categories, String storeType, Integer maxAllowedCartWeightInGrams, Integer maxAllowedCartVolumeInCc, Integer maxAllowedItemsInCart, Integer minimumOrderValueInRs, HashMap<String, Integer> subCategoryTypeMaxAllowedWeights, BulkCartConstraints bulkConstraints) {
        name.getClass();
        return new InstamartStoresInfo(name, address, imageId, id, location, categories, storeType, maxAllowedCartWeightInGrams, maxAllowedCartVolumeInCc, maxAllowedItemsInCart, minimumOrderValueInRs, subCategoryTypeMaxAllowedWeights, bulkConstraints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartStoresInfo)) {
            return false;
        }
        InstamartStoresInfo instamartStoresInfo = (InstamartStoresInfo) other;
        return Intrinsics.e(this.name, instamartStoresInfo.name) && Intrinsics.e(this.address, instamartStoresInfo.address) && Intrinsics.e(this.imageId, instamartStoresInfo.imageId) && this.id == instamartStoresInfo.id && Intrinsics.e(this.location, instamartStoresInfo.location) && Intrinsics.e(this.categories, instamartStoresInfo.categories) && Intrinsics.e(this.storeType, instamartStoresInfo.storeType) && Intrinsics.e(this.maxAllowedCartWeightInGrams, instamartStoresInfo.maxAllowedCartWeightInGrams) && Intrinsics.e(this.maxAllowedCartVolumeInCc, instamartStoresInfo.maxAllowedCartVolumeInCc) && Intrinsics.e(this.maxAllowedItemsInCart, instamartStoresInfo.maxAllowedItemsInCart) && Intrinsics.e(this.minimumOrderValueInRs, instamartStoresInfo.minimumOrderValueInRs) && Intrinsics.e(this.subCategoryTypeMaxAllowedWeights, instamartStoresInfo.subCategoryTypeMaxAllowedWeights) && Intrinsics.e(this.bulkConstraints, instamartStoresInfo.bulkConstraints);
    }

    public final String getAddress() {
        return this.address;
    }

    public final BulkCartConstraints getBulkConstraints() {
        return this.bulkConstraints;
    }

    public final List<InstamartCategories> getCategories() {
        return this.categories;
    }

    public final int getId() {
        return this.id;
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final InstamartLocation getLocation() {
        return this.location;
    }

    public final Integer getMaxAllowedCartVolumeInCc() {
        return this.maxAllowedCartVolumeInCc;
    }

    public final Integer getMaxAllowedCartWeightInGrams() {
        return this.maxAllowedCartWeightInGrams;
    }

    public final Integer getMaxAllowedItemsInCart() {
        return this.maxAllowedItemsInCart;
    }

    public final Integer getMinimumOrderValueInRs() {
        return this.minimumOrderValueInRs;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final String getStoreType() {
        return this.storeType;
    }

    public final HashMap<String, Integer> getSubCategoryTypeMaxAllowedWeights() {
        return this.subCategoryTypeMaxAllowedWeights;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.address;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageId;
        int iB = l.b(this.id, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        InstamartLocation instamartLocation = this.location;
        int iHashCode3 = (iB + (instamartLocation == null ? 0 : instamartLocation.hashCode())) * 31;
        List<InstamartCategories> list = this.categories;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.storeType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.maxAllowedCartWeightInGrams;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxAllowedCartVolumeInCc;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.maxAllowedItemsInCart;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.minimumOrderValueInRs;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        HashMap<String, Integer> map = this.subCategoryTypeMaxAllowedWeights;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        BulkCartConstraints bulkCartConstraints = this.bulkConstraints;
        return iHashCode10 + (bulkCartConstraints != null ? bulkCartConstraints.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.name;
        String str2 = this.address;
        String str3 = this.imageId;
        int i2 = this.id;
        InstamartLocation instamartLocation = this.location;
        List<InstamartCategories> list = this.categories;
        String str4 = this.storeType;
        Integer num = this.maxAllowedCartWeightInGrams;
        Integer num2 = this.maxAllowedCartVolumeInCc;
        Integer num3 = this.maxAllowedItemsInCart;
        Integer num4 = this.minimumOrderValueInRs;
        HashMap<String, Integer> map = this.subCategoryTypeMaxAllowedWeights;
        BulkCartConstraints bulkCartConstraints = this.bulkConstraints;
        StringBuilder sbW = w.w("InstamartStoresInfo(name=", str, ", address=", str2, ", imageId=");
        androidx.compose.ui.unit.a.y(sbW, str3, ", id=", i2, ", location=");
        sbW.append(instamartLocation);
        sbW.append(", categories=");
        sbW.append(list);
        sbW.append(", storeType=");
        androidx.activity.a.y(num, str4, ", maxAllowedCartWeightInGrams=", ", maxAllowedCartVolumeInCc=", sbW);
        a1.A(sbW, num2, ", maxAllowedItemsInCart=", num3, ", minimumOrderValueInRs=");
        sbW.append(num4);
        sbW.append(", subCategoryTypeMaxAllowedWeights=");
        sbW.append(map);
        sbW.append(", bulkConstraints=");
        sbW.append(bulkCartConstraints);
        sbW.append(")");
        return sbW.toString();
    }

    public InstamartStoresInfo(@NotNull String str, String str2, String str3, int i2, InstamartLocation instamartLocation, List<InstamartCategories> list, String str4, Integer num, Integer num2, Integer num3, Integer num4, HashMap<String, Integer> map, BulkCartConstraints bulkCartConstraints) {
        str.getClass();
        this.name = str;
        this.address = str2;
        this.imageId = str3;
        this.id = i2;
        this.location = instamartLocation;
        this.categories = list;
        this.storeType = str4;
        this.maxAllowedCartWeightInGrams = num;
        this.maxAllowedCartVolumeInCc = num2;
        this.maxAllowedItemsInCart = num3;
        this.minimumOrderValueInRs = num4;
        this.subCategoryTypeMaxAllowedWeights = map;
        this.bulkConstraints = bulkCartConstraints;
    }

    public /* synthetic */ InstamartStoresInfo(String str, String str2, String str3, int i2, InstamartLocation instamartLocation, List list, String str4, Integer num, Integer num2, Integer num3, Integer num4, HashMap map, BulkCartConstraints bulkCartConstraints, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, i2, (i3 & 16) != 0 ? null : instamartLocation, (i3 & 32) != 0 ? null : list, (i3 & 64) != 0 ? null : str4, (i3 & 128) != 0 ? null : num, (i3 & 256) != 0 ? null : num2, (i3 & 512) != 0 ? null : num3, (i3 & 1024) != 0 ? null : num4, (i3 & Barcode.FORMAT_PDF417) != 0 ? null : map, (i3 & 4096) != 0 ? null : bulkCartConstraints);
    }
}
