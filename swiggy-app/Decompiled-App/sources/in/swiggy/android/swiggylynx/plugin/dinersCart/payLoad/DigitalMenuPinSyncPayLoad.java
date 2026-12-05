package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.swiggy.lynx.model.request.f;
import defpackage.w;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000298BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBW\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJX\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010*\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010\u001aR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010*\u0012\u0004\b/\u0010-\u001a\u0004\b.\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010*\u0012\u0004\b1\u0010-\u001a\u0004\b0\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010*\u0012\u0004\b3\u0010-\u001a\u0004\b2\u0010\u001aR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010*\u0012\u0004\b5\u0010-\u001a\u0004\b4\u0010\u001aR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010*\u0012\u0004\b7\u0010-\u001a\u0004\b6\u0010\u001a¨\u0006:"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DigitalMenuPinSyncPayLoad;", "Lcom/swiggy/lynx/model/request/f;", "", "status", "pin", "tableNo", "restaurantFlow", "parentOrderId", "hostName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DigitalMenuPinSyncPayLoad;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DigitalMenuPinSyncPayLoad;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "getStatus$annotations", "()V", "getPin", "getPin$annotations", "getTableNo", "getTableNo$annotations", "getRestaurantFlow", "getRestaurantFlow$annotations", "getParentOrderId", "getParentOrderId$annotations", "getHostName", "getHostName$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class DigitalMenuPinSyncPayLoad extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String hostName;
    private final String parentOrderId;
    private final String pin;
    private final String restaurantFlow;
    private final String status;
    private final String tableNo;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DigitalMenuPinSyncPayLoad$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DigitalMenuPinSyncPayLoad;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return DigitalMenuPinSyncPayLoad$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public DigitalMenuPinSyncPayLoad(int i2, String str, String str2, String str3, String str4, String str5, String str6, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.status = null;
        } else {
            this.status = str;
        }
        if ((i2 & 2) == 0) {
            this.pin = null;
        } else {
            this.pin = str2;
        }
        if ((i2 & 4) == 0) {
            this.tableNo = null;
        } else {
            this.tableNo = str3;
        }
        if ((i2 & 8) == 0) {
            this.restaurantFlow = null;
        } else {
            this.restaurantFlow = str4;
        }
        if ((i2 & 16) == 0) {
            this.parentOrderId = null;
        } else {
            this.parentOrderId = str5;
        }
        if ((i2 & 32) == 0) {
            this.hostName = null;
        } else {
            this.hostName = str6;
        }
    }

    public static /* synthetic */ DigitalMenuPinSyncPayLoad copy$default(DigitalMenuPinSyncPayLoad digitalMenuPinSyncPayLoad, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = digitalMenuPinSyncPayLoad.status;
        }
        if ((i2 & 2) != 0) {
            str2 = digitalMenuPinSyncPayLoad.pin;
        }
        if ((i2 & 4) != 0) {
            str3 = digitalMenuPinSyncPayLoad.tableNo;
        }
        if ((i2 & 8) != 0) {
            str4 = digitalMenuPinSyncPayLoad.restaurantFlow;
        }
        if ((i2 & 16) != 0) {
            str5 = digitalMenuPinSyncPayLoad.parentOrderId;
        }
        if ((i2 & 32) != 0) {
            str6 = digitalMenuPinSyncPayLoad.hostName;
        }
        String str7 = str5;
        String str8 = str6;
        return digitalMenuPinSyncPayLoad.copy(str, str2, str3, str4, str7, str8);
    }

    public static /* synthetic */ void getHostName$annotations() {
    }

    public static /* synthetic */ void getParentOrderId$annotations() {
    }

    public static /* synthetic */ void getPin$annotations() {
    }

    public static /* synthetic */ void getRestaurantFlow$annotations() {
    }

    public static /* synthetic */ void getStatus$annotations() {
    }

    public static /* synthetic */ void getTableNo$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(DigitalMenuPinSyncPayLoad self, b output, SerialDescriptor serialDesc) {
        f.write$Self(self, output, serialDesc);
        if (output.o(serialDesc) || self.status != null) {
            output.i(serialDesc, 0, z1.f88597a, self.status);
        }
        if (output.o(serialDesc) || self.pin != null) {
            output.i(serialDesc, 1, z1.f88597a, self.pin);
        }
        if (output.o(serialDesc) || self.tableNo != null) {
            output.i(serialDesc, 2, z1.f88597a, self.tableNo);
        }
        if (output.o(serialDesc) || self.restaurantFlow != null) {
            output.i(serialDesc, 3, z1.f88597a, self.restaurantFlow);
        }
        if (output.o(serialDesc) || self.parentOrderId != null) {
            output.i(serialDesc, 4, z1.f88597a, self.parentOrderId);
        }
        if (!output.o(serialDesc) && self.hostName == null) {
            return;
        }
        output.i(serialDesc, 5, z1.f88597a, self.hostName);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPin() {
        return this.pin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTableNo() {
        return this.tableNo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRestaurantFlow() {
        return this.restaurantFlow;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParentOrderId() {
        return this.parentOrderId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHostName() {
        return this.hostName;
    }

    @NotNull
    public final DigitalMenuPinSyncPayLoad copy(String status, String pin, String tableNo, String restaurantFlow, String parentOrderId, String hostName) {
        return new DigitalMenuPinSyncPayLoad(status, pin, tableNo, restaurantFlow, parentOrderId, hostName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalMenuPinSyncPayLoad)) {
            return false;
        }
        DigitalMenuPinSyncPayLoad digitalMenuPinSyncPayLoad = (DigitalMenuPinSyncPayLoad) other;
        return Intrinsics.e(this.status, digitalMenuPinSyncPayLoad.status) && Intrinsics.e(this.pin, digitalMenuPinSyncPayLoad.pin) && Intrinsics.e(this.tableNo, digitalMenuPinSyncPayLoad.tableNo) && Intrinsics.e(this.restaurantFlow, digitalMenuPinSyncPayLoad.restaurantFlow) && Intrinsics.e(this.parentOrderId, digitalMenuPinSyncPayLoad.parentOrderId) && Intrinsics.e(this.hostName, digitalMenuPinSyncPayLoad.hostName);
    }

    public final String getHostName() {
        return this.hostName;
    }

    public final String getParentOrderId() {
        return this.parentOrderId;
    }

    public final String getPin() {
        return this.pin;
    }

    public final String getRestaurantFlow() {
        return this.restaurantFlow;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTableNo() {
        return this.tableNo;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pin;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tableNo;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.restaurantFlow;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.parentOrderId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.hostName;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.status;
        String str2 = this.pin;
        String str3 = this.tableNo;
        String str4 = this.restaurantFlow;
        String str5 = this.parentOrderId;
        String str6 = this.hostName;
        StringBuilder sbW = w.w("DigitalMenuPinSyncPayLoad(status=", str, ", pin=", str2, ", tableNo=");
        a.z(sbW, str3, ", restaurantFlow=", str4, ", parentOrderId=");
        return l.w(sbW, str5, ", hostName=", str6, ")");
    }

    public DigitalMenuPinSyncPayLoad() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    public DigitalMenuPinSyncPayLoad(String str, String str2, String str3, String str4, String str5, String str6) {
        this.status = str;
        this.pin = str2;
        this.tableNo = str3;
        this.restaurantFlow = str4;
        this.parentOrderId = str5;
        this.hostName = str6;
    }

    public /* synthetic */ DigitalMenuPinSyncPayLoad(String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6);
    }
}
