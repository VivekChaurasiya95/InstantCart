package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nB9\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0006\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ4\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001aJ\u0010\u0010 \u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010\u001aR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010&\u0012\u0004\b+\u0010)\u001a\u0004\b*\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010&\u0012\u0004\b-\u0010)\u001a\u0004\b,\u0010\u001a¨\u00060"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;", "", "", "productLongDescription", "productShortDescription", "disclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuMeta;", "meta", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuMeta;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getProductLongDescription", "getProductLongDescription$annotations", "()V", "getProductShortDescription", "getProductShortDescription$annotations", "getDisclaimer", "getDisclaimer$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartItemMeta {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("disclaimer")
    private final String disclaimer;

    @SerializedName("product_long_description")
    private final String productLongDescription;

    @SerializedName("product_short_description")
    private final String productShortDescription;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemMeta;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartItemMeta$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartItemMeta(int i2, String str, String str2, String str3, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.productLongDescription = null;
        } else {
            this.productLongDescription = str;
        }
        if ((i2 & 2) == 0) {
            this.productShortDescription = null;
        } else {
            this.productShortDescription = str2;
        }
        if ((i2 & 4) == 0) {
            this.disclaimer = null;
        } else {
            this.disclaimer = str3;
        }
    }

    public static /* synthetic */ InstamartItemMeta copy$default(InstamartItemMeta instamartItemMeta, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = instamartItemMeta.productLongDescription;
        }
        if ((i2 & 2) != 0) {
            str2 = instamartItemMeta.productShortDescription;
        }
        if ((i2 & 4) != 0) {
            str3 = instamartItemMeta.disclaimer;
        }
        return instamartItemMeta.copy(str, str2, str3);
    }

    public static /* synthetic */ void getDisclaimer$annotations() {
    }

    public static /* synthetic */ void getProductLongDescription$annotations() {
    }

    public static /* synthetic */ void getProductShortDescription$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartItemMeta self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.productLongDescription != null) {
            output.i(serialDesc, 0, z1.f88597a, self.productLongDescription);
        }
        if (output.o(serialDesc) || self.productShortDescription != null) {
            output.i(serialDesc, 1, z1.f88597a, self.productShortDescription);
        }
        if (!output.o(serialDesc) && self.disclaimer == null) {
            return;
        }
        output.i(serialDesc, 2, z1.f88597a, self.disclaimer);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductLongDescription() {
        return this.productLongDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductShortDescription() {
        return this.productShortDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final InstamartItemMeta copy(String productLongDescription, String productShortDescription, String disclaimer) {
        return new InstamartItemMeta(productLongDescription, productShortDescription, disclaimer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartItemMeta)) {
            return false;
        }
        InstamartItemMeta instamartItemMeta = (InstamartItemMeta) other;
        return Intrinsics.e(this.productLongDescription, instamartItemMeta.productLongDescription) && Intrinsics.e(this.productShortDescription, instamartItemMeta.productShortDescription) && Intrinsics.e(this.disclaimer, instamartItemMeta.disclaimer);
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final String getProductLongDescription() {
        return this.productLongDescription;
    }

    public final String getProductShortDescription() {
        return this.productShortDescription;
    }

    public int hashCode() {
        String str = this.productLongDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productShortDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.disclaimer;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.productLongDescription;
        String str2 = this.productShortDescription;
        return l.v(w.w("InstamartItemMeta(productLongDescription=", str, ", productShortDescription=", str2, ", disclaimer="), this.disclaimer, ")");
    }

    public InstamartItemMeta() {
        this((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    public InstamartItemMeta(String str, String str2, String str3) {
        this.productLongDescription = str;
        this.productShortDescription = str2;
        this.disclaimer = str3;
    }

    public /* synthetic */ InstamartItemMeta(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstamartItemMeta(@NotNull MartMenuMeta martMenuMeta) {
        this(martMenuMeta.getShortDescription(), martMenuMeta.getLongDescription(), martMenuMeta.getDisclaimer());
        martMenuMeta.getClass();
    }
}
