package in.swiggy.android.tejas.im.feature.listing.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002=<BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fBc\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001fJ\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001fJ\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b'\u0010(J\\\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u001fJ\u0010\u0010,\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010!R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b\u0006\u0010!R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b6\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b7\u0010\u001fR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b9\u0010&R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010:\u001a\u0004\b;\u0010(¨\u0006>"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItem;", "Ljava/io/Serializable;", "", "displayName", "", "inStock", "isAvailable", "productId", "categoryId", "", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;", "variations", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreInfo;", "storeInfo", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreInfo;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreInfo;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItem;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "()Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreInfo;", "copy", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreInfo;)Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItem;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisplayName", "Z", "getInStock", "getProductId", "getCategoryId", "Ljava/util/List;", "getVariations", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreInfo;", "getStoreInfo", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MartMenuItem implements Serializable {

    @SerializedName("category_id")
    @NotNull
    private final String categoryId;

    @SerializedName("display_name")
    @NotNull
    private final String displayName;

    @SerializedName("in_stock")
    private final boolean inStock;

    @SerializedName("is_avail")
    private final boolean isAvailable;

    @SerializedName("product_id")
    @NotNull
    private final String productId;

    @SerializedName("store_info")
    @NotNull
    private final MartMenuStoreInfo storeInfo;

    @SerializedName("variations")
    @NotNull
    private final List<MartMenuVariation> variations;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new c(27)), null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItem;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MartMenuItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MartMenuItem(int i2, String str, boolean z, boolean z2, String str2, String str3, List list, MartMenuStoreInfo martMenuStoreInfo, u1 u1Var) {
        if (127 != (i2 & 127)) {
            a2.b(i2, 127, MartMenuItem$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.displayName = str;
        this.inStock = z;
        this.isAvailable = z2;
        this.productId = str2;
        this.categoryId = str3;
        this.variations = list;
        this.storeInfo = martMenuStoreInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(MartMenuVariation$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MartMenuItem copy$default(MartMenuItem martMenuItem, String str, boolean z, boolean z2, String str2, String str3, List list, MartMenuStoreInfo martMenuStoreInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = martMenuItem.displayName;
        }
        if ((i2 & 2) != 0) {
            z = martMenuItem.inStock;
        }
        if ((i2 & 4) != 0) {
            z2 = martMenuItem.isAvailable;
        }
        if ((i2 & 8) != 0) {
            str2 = martMenuItem.productId;
        }
        if ((i2 & 16) != 0) {
            str3 = martMenuItem.categoryId;
        }
        if ((i2 & 32) != 0) {
            list = martMenuItem.variations;
        }
        if ((i2 & 64) != 0) {
            martMenuStoreInfo = martMenuItem.storeInfo;
        }
        List list2 = list;
        MartMenuStoreInfo martMenuStoreInfo2 = martMenuStoreInfo;
        String str4 = str3;
        boolean z3 = z2;
        return martMenuItem.copy(str, z, z3, str2, str4, list2, martMenuStoreInfo2);
    }

    public static final /* synthetic */ void write$Self$tejas(MartMenuItem self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.displayName);
        output.y(serialDesc, 1, self.inStock);
        output.y(serialDesc, 2, self.isAvailable);
        output.z(serialDesc, 3, self.productId);
        output.z(serialDesc, 4, self.categoryId);
        output.C(serialDesc, 5, lazyArr[5].getF87262a(), self.variations);
        output.C(serialDesc, 6, MartMenuStoreInfo$$serializer.INSTANCE, self.storeInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getInStock() {
        return this.inStock;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final List<MartMenuVariation> component6() {
        return this.variations;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MartMenuStoreInfo getStoreInfo() {
        return this.storeInfo;
    }

    @NotNull
    public final MartMenuItem copy(@NotNull String displayName, boolean inStock, boolean isAvailable, @NotNull String productId, @NotNull String categoryId, @NotNull List<MartMenuVariation> variations, @NotNull MartMenuStoreInfo storeInfo) {
        displayName.getClass();
        productId.getClass();
        categoryId.getClass();
        variations.getClass();
        storeInfo.getClass();
        return new MartMenuItem(displayName, inStock, isAvailable, productId, categoryId, variations, storeInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MartMenuItem)) {
            return false;
        }
        MartMenuItem martMenuItem = (MartMenuItem) other;
        return Intrinsics.e(this.displayName, martMenuItem.displayName) && this.inStock == martMenuItem.inStock && this.isAvailable == martMenuItem.isAvailable && Intrinsics.e(this.productId, martMenuItem.productId) && Intrinsics.e(this.categoryId, martMenuItem.categoryId) && Intrinsics.e(this.variations, martMenuItem.variations) && Intrinsics.e(this.storeInfo, martMenuItem.storeInfo);
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    public final boolean getInStock() {
        return this.inStock;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final MartMenuStoreInfo getStoreInfo() {
        return this.storeInfo;
    }

    @NotNull
    public final List<MartMenuVariation> getVariations() {
        return this.variations;
    }

    public int hashCode() {
        return this.storeInfo.hashCode() + l.d(w.b(w.b(w.c(w.c(this.displayName.hashCode() * 31, 31, this.inStock), 31, this.isAvailable), 31, this.productId), 31, this.categoryId), 31, this.variations);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public String toString() {
        String str = this.displayName;
        boolean z = this.inStock;
        boolean z2 = this.isAvailable;
        String str2 = this.productId;
        String str3 = this.categoryId;
        List<MartMenuVariation> list = this.variations;
        MartMenuStoreInfo martMenuStoreInfo = this.storeInfo;
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("MartMenuItem(displayName=", str, ", inStock=", z, ", isAvailable=");
        androidx.compose.ui.unit.a.B(sbR, z2, ", productId=", str2, ", categoryId=");
        androidx.activity.a.A(sbR, str3, ", variations=", list, ", storeInfo=");
        sbR.append(martMenuStoreInfo);
        sbR.append(")");
        return sbR.toString();
    }

    public MartMenuItem(@NotNull String str, boolean z, boolean z2, @NotNull String str2, @NotNull String str3, @NotNull List<MartMenuVariation> list, @NotNull MartMenuStoreInfo martMenuStoreInfo) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        martMenuStoreInfo.getClass();
        this.displayName = str;
        this.inStock = z;
        this.isAvailable = z2;
        this.productId = str2;
        this.categoryId = str3;
        this.variations = list;
        this.storeInfo = martMenuStoreInfo;
    }
}
