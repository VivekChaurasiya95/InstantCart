package in.swiggy.android.tejas.im.feature.listing.model;

import androidx.camera.camera2.internal.l;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J.\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0017¨\u0006*"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;", "Ljava/io/Serializable;", "", "offerId", "listingDescription", "productDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOfferId", "getListingDescription", "getProductDescription", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MartMenuOfferApplied implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("listing_description")
    @NotNull
    private final String listingDescription;

    @SerializedName("offer_id")
    @NotNull
    private final String offerId;

    @SerializedName("product_description")
    @NotNull
    private final String productDescription;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MartMenuOfferApplied$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MartMenuOfferApplied(int i2, String str, String str2, String str3, u1 u1Var) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, MartMenuOfferApplied$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.offerId = str;
        this.listingDescription = str2;
        this.productDescription = str3;
    }

    public static /* synthetic */ MartMenuOfferApplied copy$default(MartMenuOfferApplied martMenuOfferApplied, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = martMenuOfferApplied.offerId;
        }
        if ((i2 & 2) != 0) {
            str2 = martMenuOfferApplied.listingDescription;
        }
        if ((i2 & 4) != 0) {
            str3 = martMenuOfferApplied.productDescription;
        }
        return martMenuOfferApplied.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$tejas(MartMenuOfferApplied self, b output, SerialDescriptor serialDesc) {
        output.z(serialDesc, 0, self.offerId);
        output.z(serialDesc, 1, self.listingDescription);
        output.z(serialDesc, 2, self.productDescription);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getListingDescription() {
        return this.listingDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductDescription() {
        return this.productDescription;
    }

    @NotNull
    public final MartMenuOfferApplied copy(@NotNull String offerId, @NotNull String listingDescription, @NotNull String productDescription) {
        offerId.getClass();
        listingDescription.getClass();
        productDescription.getClass();
        return new MartMenuOfferApplied(offerId, listingDescription, productDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MartMenuOfferApplied)) {
            return false;
        }
        MartMenuOfferApplied martMenuOfferApplied = (MartMenuOfferApplied) other;
        return Intrinsics.e(this.offerId, martMenuOfferApplied.offerId) && Intrinsics.e(this.listingDescription, martMenuOfferApplied.listingDescription) && Intrinsics.e(this.productDescription, martMenuOfferApplied.productDescription);
    }

    @NotNull
    public final String getListingDescription() {
        return this.listingDescription;
    }

    @NotNull
    public final String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public final String getProductDescription() {
        return this.productDescription;
    }

    public int hashCode() {
        return this.productDescription.hashCode() + w.b(this.offerId.hashCode() * 31, 31, this.listingDescription);
    }

    @NotNull
    public String toString() {
        String str = this.offerId;
        String str2 = this.listingDescription;
        return l.v(w.w("MartMenuOfferApplied(offerId=", str, ", listingDescription=", str2, ", productDescription="), this.productDescription, ")");
    }

    public MartMenuOfferApplied(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.offerId = str;
        this.listingDescription = str2;
        this.productDescription = str3;
    }
}
