package in.swiggy.android.tejas.im.feature.model.cartdata;

import com.airbnb.lottie.compose.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0016J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0018¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/ServiceabilityDetails;", "", "", "serviceabilityStatus", "", "sla", "<init>", "(ILjava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IILjava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/ServiceabilityDetails;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/ServiceabilityDetails;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getServiceabilityStatus", "Ljava/lang/String;", "getSla", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ServiceabilityDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int serviceabilityStatus;
    private final String sla;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/ServiceabilityDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/ServiceabilityDetails;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return ServiceabilityDetails$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ServiceabilityDetails(int i2, int i3, String str, u1 u1Var) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, ServiceabilityDetails$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.serviceabilityStatus = i3;
        if ((i2 & 2) == 0) {
            this.sla = "";
        } else {
            this.sla = str;
        }
    }

    public static /* synthetic */ ServiceabilityDetails copy$default(ServiceabilityDetails serviceabilityDetails, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = serviceabilityDetails.serviceabilityStatus;
        }
        if ((i3 & 2) != 0) {
            str = serviceabilityDetails.sla;
        }
        return serviceabilityDetails.copy(i2, str);
    }

    public static final /* synthetic */ void write$Self$tejas(ServiceabilityDetails self, b output, SerialDescriptor serialDesc) {
        output.u(0, self.serviceabilityStatus, serialDesc);
        if (!output.o(serialDesc) && Intrinsics.e(self.sla, "")) {
            return;
        }
        output.i(serialDesc, 1, z1.f88597a, self.sla);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getServiceabilityStatus() {
        return this.serviceabilityStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSla() {
        return this.sla;
    }

    @NotNull
    public final ServiceabilityDetails copy(int serviceabilityStatus, String sla) {
        return new ServiceabilityDetails(serviceabilityStatus, sla);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceabilityDetails)) {
            return false;
        }
        ServiceabilityDetails serviceabilityDetails = (ServiceabilityDetails) other;
        return this.serviceabilityStatus == serviceabilityDetails.serviceabilityStatus && Intrinsics.e(this.sla, serviceabilityDetails.sla);
    }

    public final int getServiceabilityStatus() {
        return this.serviceabilityStatus;
    }

    public final String getSla() {
        return this.sla;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.serviceabilityStatus) * 31;
        String str = this.sla;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return a.k(this.serviceabilityStatus, "ServiceabilityDetails(serviceabilityStatus=", ", sla=", this.sla, ")");
    }

    public ServiceabilityDetails(int i2, String str) {
        this.serviceabilityStatus = i2;
        this.sla = str;
    }

    public /* synthetic */ ServiceabilityDetails(int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? "" : str);
    }
}
