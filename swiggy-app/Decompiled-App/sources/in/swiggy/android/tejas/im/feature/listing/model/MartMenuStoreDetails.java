package in.swiggy.android.tejas.im.feature.listing.model;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bBQ\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJL\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b/\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b2\u0010\u001fR\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b3\u0010\u001f¨\u00066"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;", "Ljava/io/Serializable;", "", "id", "name", "imageId", "", "maxAllowedItemsInCart", "maxAllowedWeightInGrams", "maxAllowedCartVolumeInCc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()J", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getName", "getImageId", "J", "getMaxAllowedItemsInCart", "getMaxAllowedWeightInGrams", "getMaxAllowedCartVolumeInCc", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MartMenuStoreDetails implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("image_id")
    @NotNull
    private final String imageId;

    @SerializedName("max_allowed_cart_voulme_in_cc")
    private final long maxAllowedCartVolumeInCc;

    @SerializedName("max_allowed_items_in_cart")
    private final long maxAllowedItemsInCart;

    @SerializedName("max_allowed_weight_in_grams")
    private final long maxAllowedWeightInGrams;

    @SerializedName("name")
    @NotNull
    private final String name;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MartMenuStoreDetails$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MartMenuStoreDetails(int i2, String str, String str2, String str3, long j2, long j3, long j4, u1 u1Var) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, MartMenuStoreDetails$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.name = str2;
        this.imageId = str3;
        this.maxAllowedItemsInCart = j2;
        this.maxAllowedWeightInGrams = j3;
        this.maxAllowedCartVolumeInCc = j4;
    }

    public static /* synthetic */ MartMenuStoreDetails copy$default(MartMenuStoreDetails martMenuStoreDetails, String str, String str2, String str3, long j2, long j3, long j4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = martMenuStoreDetails.id;
        }
        if ((i2 & 2) != 0) {
            str2 = martMenuStoreDetails.name;
        }
        if ((i2 & 4) != 0) {
            str3 = martMenuStoreDetails.imageId;
        }
        if ((i2 & 8) != 0) {
            j2 = martMenuStoreDetails.maxAllowedItemsInCart;
        }
        if ((i2 & 16) != 0) {
            j3 = martMenuStoreDetails.maxAllowedWeightInGrams;
        }
        if ((i2 & 32) != 0) {
            j4 = martMenuStoreDetails.maxAllowedCartVolumeInCc;
        }
        long j5 = j4;
        long j6 = j3;
        String str4 = str3;
        return martMenuStoreDetails.copy(str, str2, str4, j2, j6, j5);
    }

    public static final /* synthetic */ void write$Self$tejas(MartMenuStoreDetails self, b output, SerialDescriptor serialDesc) {
        output.z(serialDesc, 0, self.id);
        output.z(serialDesc, 1, self.name);
        output.z(serialDesc, 2, self.imageId);
        output.F(serialDesc, 3, self.maxAllowedItemsInCart);
        output.F(serialDesc, 4, self.maxAllowedWeightInGrams);
        output.F(serialDesc, 5, self.maxAllowedCartVolumeInCc);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getMaxAllowedItemsInCart() {
        return this.maxAllowedItemsInCart;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getMaxAllowedWeightInGrams() {
        return this.maxAllowedWeightInGrams;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getMaxAllowedCartVolumeInCc() {
        return this.maxAllowedCartVolumeInCc;
    }

    @NotNull
    public final MartMenuStoreDetails copy(@NotNull String id, @NotNull String name, @NotNull String imageId, long maxAllowedItemsInCart, long maxAllowedWeightInGrams, long maxAllowedCartVolumeInCc) {
        id.getClass();
        name.getClass();
        imageId.getClass();
        return new MartMenuStoreDetails(id, name, imageId, maxAllowedItemsInCart, maxAllowedWeightInGrams, maxAllowedCartVolumeInCc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MartMenuStoreDetails)) {
            return false;
        }
        MartMenuStoreDetails martMenuStoreDetails = (MartMenuStoreDetails) other;
        return Intrinsics.e(this.id, martMenuStoreDetails.id) && Intrinsics.e(this.name, martMenuStoreDetails.name) && Intrinsics.e(this.imageId, martMenuStoreDetails.imageId) && this.maxAllowedItemsInCart == martMenuStoreDetails.maxAllowedItemsInCart && this.maxAllowedWeightInGrams == martMenuStoreDetails.maxAllowedWeightInGrams && this.maxAllowedCartVolumeInCc == martMenuStoreDetails.maxAllowedCartVolumeInCc;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImageId() {
        return this.imageId;
    }

    public final long getMaxAllowedCartVolumeInCc() {
        return this.maxAllowedCartVolumeInCc;
    }

    public final long getMaxAllowedItemsInCart() {
        return this.maxAllowedItemsInCart;
    }

    public final long getMaxAllowedWeightInGrams() {
        return this.maxAllowedWeightInGrams;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return Long.hashCode(this.maxAllowedCartVolumeInCc) + l.c(l.c(w.b(w.b(this.id.hashCode() * 31, 31, this.name), 31, this.imageId), 31, this.maxAllowedItemsInCart), 31, this.maxAllowedWeightInGrams);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.imageId;
        long j2 = this.maxAllowedItemsInCart;
        long j3 = this.maxAllowedWeightInGrams;
        long j4 = this.maxAllowedCartVolumeInCc;
        StringBuilder sbW = w.w("MartMenuStoreDetails(id=", str, ", name=", str2, ", imageId=");
        k.r(j2, str3, ", maxAllowedItemsInCart=", sbW);
        l.C(j3, ", maxAllowedWeightInGrams=", ", maxAllowedCartVolumeInCc=", sbW);
        return w.i(j4, ")", sbW);
    }

    public MartMenuStoreDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, long j2, long j3, long j4) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.id = str;
        this.name = str2;
        this.imageId = str3;
        this.maxAllowedItemsInCart = j2;
        this.maxAllowedWeightInGrams = j3;
        this.maxAllowedCartVolumeInCc = j4;
    }
}
