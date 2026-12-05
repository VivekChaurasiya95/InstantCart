package in.swiggy.android.track.v4.network;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.a;
import java.util.HashMap;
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
import kotlinx.serialization.internal.h0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210BM\u0012.\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004`\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J8\u0010\u0019\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004`\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJX\u0010\u001e\u001a\u00020\u000020\b\u0002\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004`\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b \u0010\u001cJ\u0010\u0010!\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&RH\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\u0002j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004`\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010\u001aR \u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010+\u0012\u0004\b-\u0010*\u001a\u0004\b,\u0010\u001cR\"\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010+\u0012\u0004\b/\u0010*\u001a\u0004\b.\u0010\u001c¨\u00062"}, d2 = {"Lin/swiggy/android/track/v4/network/OrderDetails;", "", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "ordersByBusinessLine", "requestType", "returnId", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$track", "(Lin/swiggy/android/track/v4/network/OrderDetails;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/util/HashMap;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/track/v4/network/OrderDetails;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/HashMap;", "getOrdersByBusinessLine", "getOrdersByBusinessLine$annotations", "()V", "Ljava/lang/String;", "getRequestType", "getRequestType$annotations", "getReturnId", "getReturnId$annotations", "Companion", "$serializer", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class OrderDetails {

    @NotNull
    private final HashMap<String, List<String>> ordersByBusinessLine;

    @NotNull
    private final String requestType;
    private final String returnId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(28)), null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/track/v4/network/OrderDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/track/v4/network/OrderDetails;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return OrderDetails$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ OrderDetails(int i2, HashMap map, String str, String str2, u1 u1Var) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, OrderDetails$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.ordersByBusinessLine = map;
        if ((i2 & 2) == 0) {
            this.requestType = "WIDGET_POLL";
        } else {
            this.requestType = str;
        }
        if ((i2 & 4) == 0) {
            this.returnId = null;
        } else {
            this.returnId = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        z1 z1Var = z1.f88597a;
        return new h0(z1Var, new e(z1Var, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderDetails copy$default(OrderDetails orderDetails, HashMap map, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = orderDetails.ordersByBusinessLine;
        }
        if ((i2 & 2) != 0) {
            str = orderDetails.requestType;
        }
        if ((i2 & 4) != 0) {
            str2 = orderDetails.returnId;
        }
        return orderDetails.copy(map, str, str2);
    }

    public static /* synthetic */ void getOrdersByBusinessLine$annotations() {
    }

    public static /* synthetic */ void getRequestType$annotations() {
    }

    public static /* synthetic */ void getReturnId$annotations() {
    }

    public static final /* synthetic */ void write$Self$track(OrderDetails self, b output, SerialDescriptor serialDesc) {
        output.C(serialDesc, 0, $childSerializers[0].getF87262a(), self.ordersByBusinessLine);
        if (output.o(serialDesc) || !Intrinsics.e(self.requestType, "WIDGET_POLL")) {
            output.z(serialDesc, 1, self.requestType);
        }
        if (!output.o(serialDesc) && self.returnId == null) {
            return;
        }
        output.i(serialDesc, 2, z1.f88597a, self.returnId);
    }

    @NotNull
    public final HashMap<String, List<String>> component1() {
        return this.ordersByBusinessLine;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestType() {
        return this.requestType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReturnId() {
        return this.returnId;
    }

    @NotNull
    public final OrderDetails copy(@NotNull HashMap<String, List<String>> ordersByBusinessLine, @NotNull String requestType, String returnId) {
        ordersByBusinessLine.getClass();
        requestType.getClass();
        return new OrderDetails(ordersByBusinessLine, requestType, returnId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderDetails)) {
            return false;
        }
        OrderDetails orderDetails = (OrderDetails) other;
        return Intrinsics.e(this.ordersByBusinessLine, orderDetails.ordersByBusinessLine) && Intrinsics.e(this.requestType, orderDetails.requestType) && Intrinsics.e(this.returnId, orderDetails.returnId);
    }

    @NotNull
    public final HashMap<String, List<String>> getOrdersByBusinessLine() {
        return this.ordersByBusinessLine;
    }

    @NotNull
    public final String getRequestType() {
        return this.requestType;
    }

    public final String getReturnId() {
        return this.returnId;
    }

    public int hashCode() {
        int iB = w.b(this.ordersByBusinessLine.hashCode() * 31, 31, this.requestType);
        String str = this.returnId;
        return iB + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        HashMap<String, List<String>> map = this.ordersByBusinessLine;
        String str = this.requestType;
        String str2 = this.returnId;
        StringBuilder sb = new StringBuilder("OrderDetails(ordersByBusinessLine=");
        sb.append(map);
        sb.append(", requestType=");
        sb.append(str);
        sb.append(", returnId=");
        return l.v(sb, str2, ")");
    }

    public OrderDetails(@NotNull HashMap<String, List<String>> map, @NotNull String str, String str2) {
        map.getClass();
        str.getClass();
        this.ordersByBusinessLine = map;
        this.requestType = str;
        this.returnId = str2;
    }

    public /* synthetic */ OrderDetails(HashMap map, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i2 & 2) != 0 ? "WIDGET_POLL" : str, (i2 & 4) != 0 ? null : str2);
    }
}
