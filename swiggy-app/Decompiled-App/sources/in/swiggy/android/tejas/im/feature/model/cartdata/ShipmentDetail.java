package in.swiggy.android.tejas.im.feature.model.cartdata;

import defpackage.w;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0012\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010!JF\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b/\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b0\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010!¨\u00065"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/ShipmentDetail;", "", "", "id", "storeId", "Lin/swiggy/android/tejas/im/feature/model/cartdata/ServiceabilityDetails;", "serviceabilityDetails", "icon", "Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDetails;", "meta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/ServiceabilityDetails;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDetails;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/ServiceabilityDetails;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDetails;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/ShipmentDetail;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/ServiceabilityDetails;", "component4", "component5", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDetails;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/ServiceabilityDetails;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDetails;)Lin/swiggy/android/tejas/im/feature/model/cartdata/ShipmentDetail;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getStoreId", "Lin/swiggy/android/tejas/im/feature/model/cartdata/ServiceabilityDetails;", "getServiceabilityDetails", "getIcon", "Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDetails;", "getMeta", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ShipmentDetail {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String icon;

    @NotNull
    private final String id;
    private final MetaDetails meta;

    @NotNull
    private final ServiceabilityDetails serviceabilityDetails;

    @NotNull
    private final String storeId;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/ShipmentDetail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/ShipmentDetail;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return ShipmentDetail$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ShipmentDetail(int i2, String str, String str2, ServiceabilityDetails serviceabilityDetails, String str3, MetaDetails metaDetails, u1 u1Var) {
        if (4 != (i2 & 4)) {
            a2.b(i2, 4, ShipmentDetail$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.id = "";
        } else {
            this.id = str;
        }
        if ((i2 & 2) == 0) {
            this.storeId = "";
        } else {
            this.storeId = str2;
        }
        this.serviceabilityDetails = serviceabilityDetails;
        if ((i2 & 8) == 0) {
            this.icon = null;
        } else {
            this.icon = str3;
        }
        if ((i2 & 16) == 0) {
            this.meta = null;
        } else {
            this.meta = metaDetails;
        }
    }

    public static /* synthetic */ ShipmentDetail copy$default(ShipmentDetail shipmentDetail, String str, String str2, ServiceabilityDetails serviceabilityDetails, String str3, MetaDetails metaDetails, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = shipmentDetail.id;
        }
        if ((i2 & 2) != 0) {
            str2 = shipmentDetail.storeId;
        }
        if ((i2 & 4) != 0) {
            serviceabilityDetails = shipmentDetail.serviceabilityDetails;
        }
        if ((i2 & 8) != 0) {
            str3 = shipmentDetail.icon;
        }
        if ((i2 & 16) != 0) {
            metaDetails = shipmentDetail.meta;
        }
        MetaDetails metaDetails2 = metaDetails;
        ServiceabilityDetails serviceabilityDetails2 = serviceabilityDetails;
        return shipmentDetail.copy(str, str2, serviceabilityDetails2, str3, metaDetails2);
    }

    public static final /* synthetic */ void write$Self$tejas(ShipmentDetail self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || !Intrinsics.e(self.id, "")) {
            output.z(serialDesc, 0, self.id);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.storeId, "")) {
            output.z(serialDesc, 1, self.storeId);
        }
        output.C(serialDesc, 2, ServiceabilityDetails$$serializer.INSTANCE, self.serviceabilityDetails);
        if (output.o(serialDesc) || self.icon != null) {
            output.i(serialDesc, 3, z1.f88597a, self.icon);
        }
        if (!output.o(serialDesc) && self.meta == null) {
            return;
        }
        output.i(serialDesc, 4, MetaDetails$$serializer.INSTANCE, self.meta);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ServiceabilityDetails getServiceabilityDetails() {
        return this.serviceabilityDetails;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MetaDetails getMeta() {
        return this.meta;
    }

    @NotNull
    public final ShipmentDetail copy(@NotNull String id, @NotNull String storeId, @NotNull ServiceabilityDetails serviceabilityDetails, String icon, MetaDetails meta) {
        id.getClass();
        storeId.getClass();
        serviceabilityDetails.getClass();
        return new ShipmentDetail(id, storeId, serviceabilityDetails, icon, meta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShipmentDetail)) {
            return false;
        }
        ShipmentDetail shipmentDetail = (ShipmentDetail) other;
        return Intrinsics.e(this.id, shipmentDetail.id) && Intrinsics.e(this.storeId, shipmentDetail.storeId) && Intrinsics.e(this.serviceabilityDetails, shipmentDetail.serviceabilityDetails) && Intrinsics.e(this.icon, shipmentDetail.icon) && Intrinsics.e(this.meta, shipmentDetail.meta);
    }

    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final MetaDetails getMeta() {
        return this.meta;
    }

    @NotNull
    public final ServiceabilityDetails getServiceabilityDetails() {
        return this.serviceabilityDetails;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    public int hashCode() {
        int iHashCode = (this.serviceabilityDetails.hashCode() + w.b(this.id.hashCode() * 31, 31, this.storeId)) * 31;
        String str = this.icon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MetaDetails metaDetails = this.meta;
        return iHashCode2 + (metaDetails != null ? metaDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.storeId;
        ServiceabilityDetails serviceabilityDetails = this.serviceabilityDetails;
        String str3 = this.icon;
        MetaDetails metaDetails = this.meta;
        StringBuilder sbW = w.w("ShipmentDetail(id=", str, ", storeId=", str2, ", serviceabilityDetails=");
        sbW.append(serviceabilityDetails);
        sbW.append(", icon=");
        sbW.append(str3);
        sbW.append(", meta=");
        sbW.append(metaDetails);
        sbW.append(")");
        return sbW.toString();
    }

    public ShipmentDetail(@NotNull String str, @NotNull String str2, @NotNull ServiceabilityDetails serviceabilityDetails, String str3, MetaDetails metaDetails) {
        str.getClass();
        str2.getClass();
        serviceabilityDetails.getClass();
        this.id = str;
        this.storeId = str2;
        this.serviceabilityDetails = serviceabilityDetails;
        this.icon = str3;
        this.meta = metaDetails;
    }

    public /* synthetic */ ShipmentDetail(String str, String str2, ServiceabilityDetails serviceabilityDetails, String str3, MetaDetails metaDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, serviceabilityDetails, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : metaDetails);
    }
}
