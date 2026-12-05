package in.swiggy.android.tejas.im.feature.model.localinstamartitem;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuOfferApplied;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nB9\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0006\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ.\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001aJ\u0010\u0010 \u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u001a¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartOfferApplied;", "", "", "offerId", "listingDescription", "productDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;", "offerApplied", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartOfferApplied;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartOfferApplied;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOfferId", "getListingDescription", "getProductDescription", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class LocalInstamartOfferApplied {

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

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartOfferApplied$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartOfferApplied;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return LocalInstamartOfferApplied$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ LocalInstamartOfferApplied(int i2, String str, String str2, String str3, u1 u1Var) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, LocalInstamartOfferApplied$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.offerId = str;
        this.listingDescription = str2;
        this.productDescription = str3;
    }

    public static /* synthetic */ LocalInstamartOfferApplied copy$default(LocalInstamartOfferApplied localInstamartOfferApplied, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = localInstamartOfferApplied.offerId;
        }
        if ((i2 & 2) != 0) {
            str2 = localInstamartOfferApplied.listingDescription;
        }
        if ((i2 & 4) != 0) {
            str3 = localInstamartOfferApplied.productDescription;
        }
        return localInstamartOfferApplied.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$tejas(LocalInstamartOfferApplied self, b output, SerialDescriptor serialDesc) {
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
    public final LocalInstamartOfferApplied copy(@NotNull String offerId, @NotNull String listingDescription, @NotNull String productDescription) {
        offerId.getClass();
        listingDescription.getClass();
        productDescription.getClass();
        return new LocalInstamartOfferApplied(offerId, listingDescription, productDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalInstamartOfferApplied)) {
            return false;
        }
        LocalInstamartOfferApplied localInstamartOfferApplied = (LocalInstamartOfferApplied) other;
        return Intrinsics.e(this.offerId, localInstamartOfferApplied.offerId) && Intrinsics.e(this.listingDescription, localInstamartOfferApplied.listingDescription) && Intrinsics.e(this.productDescription, localInstamartOfferApplied.productDescription);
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
        return l.v(w.w("LocalInstamartOfferApplied(offerId=", str, ", listingDescription=", str2, ", productDescription="), this.productDescription, ")");
    }

    public LocalInstamartOfferApplied(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.offerId = str;
        this.listingDescription = str2;
        this.productDescription = str3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalInstamartOfferApplied(@NotNull MartMenuOfferApplied martMenuOfferApplied) {
        this(martMenuOfferApplied.getOfferId(), martMenuOfferApplied.getListingDescription(), martMenuOfferApplied.getProductDescription());
        martMenuOfferApplied.getClass();
    }
}
