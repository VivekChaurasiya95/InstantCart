package in.swiggy.android.tejas.im.feature.model.cartdata;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J4\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010$\u0012\u0004\b)\u0010'\u001a\u0004\b(\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010$\u0012\u0004\b+\u0010'\u001a\u0004\b*\u0010\u0017¨\u0006."}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDataValues;", "", "", "contactlessDelivery", "ageConsent", "useGiftBagPackaging", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDataValues;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/Boolean;", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDataValues;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getContactlessDelivery", "getContactlessDelivery$annotations", "()V", "getAgeConsent", "getAgeConsent$annotations", "getUseGiftBagPackaging", "getUseGiftBagPackaging$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MetaDataValues {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("age_consent_provided")
    private final Boolean ageConsent;

    @SerializedName("contactless_delivery")
    private final Boolean contactlessDelivery;

    @SerializedName("use_gift_bag_packaging")
    private final Boolean useGiftBagPackaging;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDataValues$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDataValues;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MetaDataValues$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MetaDataValues(int i2, Boolean bool, Boolean bool2, Boolean bool3, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.contactlessDelivery = null;
        } else {
            this.contactlessDelivery = bool;
        }
        if ((i2 & 2) == 0) {
            this.ageConsent = null;
        } else {
            this.ageConsent = bool2;
        }
        if ((i2 & 4) == 0) {
            this.useGiftBagPackaging = null;
        } else {
            this.useGiftBagPackaging = bool3;
        }
    }

    public static /* synthetic */ MetaDataValues copy$default(MetaDataValues metaDataValues, Boolean bool, Boolean bool2, Boolean bool3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = metaDataValues.contactlessDelivery;
        }
        if ((i2 & 2) != 0) {
            bool2 = metaDataValues.ageConsent;
        }
        if ((i2 & 4) != 0) {
            bool3 = metaDataValues.useGiftBagPackaging;
        }
        return metaDataValues.copy(bool, bool2, bool3);
    }

    public static /* synthetic */ void getAgeConsent$annotations() {
    }

    public static /* synthetic */ void getContactlessDelivery$annotations() {
    }

    public static /* synthetic */ void getUseGiftBagPackaging$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(MetaDataValues self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.contactlessDelivery != null) {
            output.i(serialDesc, 0, h.f88527a, self.contactlessDelivery);
        }
        if (output.o(serialDesc) || self.ageConsent != null) {
            output.i(serialDesc, 1, h.f88527a, self.ageConsent);
        }
        if (!output.o(serialDesc) && self.useGiftBagPackaging == null) {
            return;
        }
        output.i(serialDesc, 2, h.f88527a, self.useGiftBagPackaging);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getContactlessDelivery() {
        return this.contactlessDelivery;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAgeConsent() {
        return this.ageConsent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getUseGiftBagPackaging() {
        return this.useGiftBagPackaging;
    }

    @NotNull
    public final MetaDataValues copy(Boolean contactlessDelivery, Boolean ageConsent, Boolean useGiftBagPackaging) {
        return new MetaDataValues(contactlessDelivery, ageConsent, useGiftBagPackaging);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaDataValues)) {
            return false;
        }
        MetaDataValues metaDataValues = (MetaDataValues) other;
        return Intrinsics.e(this.contactlessDelivery, metaDataValues.contactlessDelivery) && Intrinsics.e(this.ageConsent, metaDataValues.ageConsent) && Intrinsics.e(this.useGiftBagPackaging, metaDataValues.useGiftBagPackaging);
    }

    public final Boolean getAgeConsent() {
        return this.ageConsent;
    }

    public final Boolean getContactlessDelivery() {
        return this.contactlessDelivery;
    }

    public final Boolean getUseGiftBagPackaging() {
        return this.useGiftBagPackaging;
    }

    public int hashCode() {
        Boolean bool = this.contactlessDelivery;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.ageConsent;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.useGiftBagPackaging;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Boolean bool = this.contactlessDelivery;
        Boolean bool2 = this.ageConsent;
        Boolean bool3 = this.useGiftBagPackaging;
        StringBuilder sb = new StringBuilder("MetaDataValues(contactlessDelivery=");
        sb.append(bool);
        sb.append(", ageConsent=");
        sb.append(bool2);
        sb.append(", useGiftBagPackaging=");
        return k.j(sb, bool3, ")");
    }

    public MetaDataValues() {
        this((Boolean) null, (Boolean) null, (Boolean) null, 7, (DefaultConstructorMarker) null);
    }

    public MetaDataValues(Boolean bool, Boolean bool2, Boolean bool3) {
        this.contactlessDelivery = bool;
        this.ageConsent = bool2;
        this.useGiftBagPackaging = bool3;
    }

    public /* synthetic */ MetaDataValues(Boolean bool, Boolean bool2, Boolean bool3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bool, (i2 & 2) != 0 ? null : bool2, (i2 & 4) != 0 ? null : bool3);
    }
}
