package in.swiggy.android.swiggylynx.model.address.edit;

import in.swiggy.android.searchresults.aisearchloader.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/edit/AddressFormLynxConfig;", "", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class AddressFormLynxConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f64875e = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new b(12))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f64876a;
    public final Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f64877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AddressFormComponent f64878d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/address/edit/AddressFormLynxConfig$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/model/address/edit/AddressFormLynxConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return AddressFormLynxConfig$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AddressFormLynxConfig(int i2, Boolean bool, Boolean bool2, Boolean bool3, AddressFormComponent addressFormComponent) {
        if ((i2 & 1) == 0) {
            this.f64876a = null;
        } else {
            this.f64876a = bool;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool2;
        }
        if ((i2 & 4) == 0) {
            this.f64877c = null;
        } else {
            this.f64877c = bool3;
        }
        if ((i2 & 8) == 0) {
            this.f64878d = null;
        } else {
            this.f64878d = addressFormComponent;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddressFormLynxConfig)) {
            return false;
        }
        AddressFormLynxConfig addressFormLynxConfig = (AddressFormLynxConfig) obj;
        return Intrinsics.e(this.f64876a, addressFormLynxConfig.f64876a) && Intrinsics.e(this.b, addressFormLynxConfig.b) && Intrinsics.e(this.f64877c, addressFormLynxConfig.f64877c) && this.f64878d == addressFormLynxConfig.f64878d;
    }

    public final int hashCode() {
        Boolean bool = this.f64876a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f64877c;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        AddressFormComponent addressFormComponent = this.f64878d;
        return iHashCode3 + (addressFormComponent != null ? addressFormComponent.hashCode() : 0);
    }

    public final String toString() {
        return "AddressFormLynxConfig(addressLine1Editable=" + this.f64876a + ", addressLine2Editable=" + this.b + ", changePinVisible=" + this.f64877c + ", initialFocusComponent=" + this.f64878d + ")";
    }
}
