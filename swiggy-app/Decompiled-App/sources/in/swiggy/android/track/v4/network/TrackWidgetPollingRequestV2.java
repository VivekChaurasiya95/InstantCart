package in.swiggy.android.track.v4.network;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.a;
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
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002>=BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fB]\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJV\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010-\u0012\u0004\b/\u00100\u001a\u0004\b.\u0010\u001cR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00101\u0012\u0004\b3\u00100\u001a\u0004\b2\u0010\u001eR&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00104\u0012\u0004\b6\u00100\u001a\u0004\b5\u0010 R \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010-\u0012\u0004\b8\u00100\u001a\u0004\b7\u0010\u001cR\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010-\u0012\u0004\b:\u00100\u001a\u0004\b9\u0010\u001cR\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010-\u0012\u0004\b<\u00100\u001a\u0004\b;\u0010\u001c¨\u0006?"}, d2 = {"Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2;", "", "", "pageType", "Lin/swiggy/android/track/v4/network/OrderDetails;", PaymentConstants.ORDER_DETAILS_CAMEL, "", "widgetIds", "previousDisplayState", "previousDisplayStateSwitchReason", "previousTrackPageState", "<init>", "(Ljava/lang/String;Lin/swiggy/android/track/v4/network/OrderDetails;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Lin/swiggy/android/track/v4/network/OrderDetails;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$track", "(Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lin/swiggy/android/track/v4/network/OrderDetails;", "component3", "()Ljava/util/List;", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lin/swiggy/android/track/v4/network/OrderDetails;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPageType", "getPageType$annotations", "()V", "Lin/swiggy/android/track/v4/network/OrderDetails;", "getOrderDetails", "getOrderDetails$annotations", "Ljava/util/List;", "getWidgetIds", "getWidgetIds$annotations", "getPreviousDisplayState", "getPreviousDisplayState$annotations", "getPreviousDisplayStateSwitchReason", "getPreviousDisplayStateSwitchReason$annotations", "getPreviousTrackPageState", "getPreviousTrackPageState$annotations", "Companion", "$serializer", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class TrackWidgetPollingRequestV2 {

    @NotNull
    private final OrderDetails orderDetails;

    @NotNull
    private final String pageType;

    @NotNull
    private final String previousDisplayState;
    private final String previousDisplayStateSwitchReason;
    private final String previousTrackPageState;

    @NotNull
    private final List<String> widgetIds;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(29)), null, null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return TrackWidgetPollingRequestV2$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ TrackWidgetPollingRequestV2(int i2, String str, OrderDetails orderDetails, List list, String str2, String str3, String str4, u1 u1Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, TrackWidgetPollingRequestV2$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.pageType = str;
        this.orderDetails = orderDetails;
        this.widgetIds = list;
        this.previousDisplayState = str2;
        if ((i2 & 16) == 0) {
            this.previousDisplayStateSwitchReason = null;
        } else {
            this.previousDisplayStateSwitchReason = str3;
        }
        if ((i2 & 32) == 0) {
            this.previousTrackPageState = null;
        } else {
            this.previousTrackPageState = str4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(z1.f88597a, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrackWidgetPollingRequestV2 copy$default(TrackWidgetPollingRequestV2 trackWidgetPollingRequestV2, String str, OrderDetails orderDetails, List list, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = trackWidgetPollingRequestV2.pageType;
        }
        if ((i2 & 2) != 0) {
            orderDetails = trackWidgetPollingRequestV2.orderDetails;
        }
        if ((i2 & 4) != 0) {
            list = trackWidgetPollingRequestV2.widgetIds;
        }
        if ((i2 & 8) != 0) {
            str2 = trackWidgetPollingRequestV2.previousDisplayState;
        }
        if ((i2 & 16) != 0) {
            str3 = trackWidgetPollingRequestV2.previousDisplayStateSwitchReason;
        }
        if ((i2 & 32) != 0) {
            str4 = trackWidgetPollingRequestV2.previousTrackPageState;
        }
        String str5 = str3;
        String str6 = str4;
        return trackWidgetPollingRequestV2.copy(str, orderDetails, list, str2, str5, str6);
    }

    public static /* synthetic */ void getOrderDetails$annotations() {
    }

    public static /* synthetic */ void getPageType$annotations() {
    }

    public static /* synthetic */ void getPreviousDisplayState$annotations() {
    }

    public static /* synthetic */ void getPreviousDisplayStateSwitchReason$annotations() {
    }

    public static /* synthetic */ void getPreviousTrackPageState$annotations() {
    }

    public static /* synthetic */ void getWidgetIds$annotations() {
    }

    public static final /* synthetic */ void write$Self$track(TrackWidgetPollingRequestV2 self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.pageType);
        output.C(serialDesc, 1, OrderDetails$$serializer.INSTANCE, self.orderDetails);
        output.C(serialDesc, 2, lazyArr[2].getF87262a(), self.widgetIds);
        output.z(serialDesc, 3, self.previousDisplayState);
        if (output.o(serialDesc) || self.previousDisplayStateSwitchReason != null) {
            output.i(serialDesc, 4, z1.f88597a, self.previousDisplayStateSwitchReason);
        }
        if (!output.o(serialDesc) && self.previousTrackPageState == null) {
            return;
        }
        output.i(serialDesc, 5, z1.f88597a, self.previousTrackPageState);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageType() {
        return this.pageType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @NotNull
    public final List<String> component3() {
        return this.widgetIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPreviousDisplayState() {
        return this.previousDisplayState;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPreviousDisplayStateSwitchReason() {
        return this.previousDisplayStateSwitchReason;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPreviousTrackPageState() {
        return this.previousTrackPageState;
    }

    @NotNull
    public final TrackWidgetPollingRequestV2 copy(@NotNull String pageType, @NotNull OrderDetails orderDetails, @NotNull List<String> widgetIds, @NotNull String previousDisplayState, String previousDisplayStateSwitchReason, String previousTrackPageState) {
        pageType.getClass();
        orderDetails.getClass();
        widgetIds.getClass();
        previousDisplayState.getClass();
        return new TrackWidgetPollingRequestV2(pageType, orderDetails, widgetIds, previousDisplayState, previousDisplayStateSwitchReason, previousTrackPageState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackWidgetPollingRequestV2)) {
            return false;
        }
        TrackWidgetPollingRequestV2 trackWidgetPollingRequestV2 = (TrackWidgetPollingRequestV2) other;
        return Intrinsics.e(this.pageType, trackWidgetPollingRequestV2.pageType) && Intrinsics.e(this.orderDetails, trackWidgetPollingRequestV2.orderDetails) && Intrinsics.e(this.widgetIds, trackWidgetPollingRequestV2.widgetIds) && Intrinsics.e(this.previousDisplayState, trackWidgetPollingRequestV2.previousDisplayState) && Intrinsics.e(this.previousDisplayStateSwitchReason, trackWidgetPollingRequestV2.previousDisplayStateSwitchReason) && Intrinsics.e(this.previousTrackPageState, trackWidgetPollingRequestV2.previousTrackPageState);
    }

    @NotNull
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @NotNull
    public final String getPageType() {
        return this.pageType;
    }

    @NotNull
    public final String getPreviousDisplayState() {
        return this.previousDisplayState;
    }

    public final String getPreviousDisplayStateSwitchReason() {
        return this.previousDisplayStateSwitchReason;
    }

    public final String getPreviousTrackPageState() {
        return this.previousTrackPageState;
    }

    @NotNull
    public final List<String> getWidgetIds() {
        return this.widgetIds;
    }

    public int hashCode() {
        int iB = w.b(l.d((this.orderDetails.hashCode() + (this.pageType.hashCode() * 31)) * 31, 31, this.widgetIds), 31, this.previousDisplayState);
        String str = this.previousDisplayStateSwitchReason;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.previousTrackPageState;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.pageType;
        OrderDetails orderDetails = this.orderDetails;
        List<String> list = this.widgetIds;
        String str2 = this.previousDisplayState;
        String str3 = this.previousDisplayStateSwitchReason;
        String str4 = this.previousTrackPageState;
        StringBuilder sb = new StringBuilder("TrackWidgetPollingRequestV2(pageType=");
        sb.append(str);
        sb.append(", orderDetails=");
        sb.append(orderDetails);
        sb.append(", widgetIds=");
        androidx.activity.a.B(sb, list, ", previousDisplayState=", str2, ", previousDisplayStateSwitchReason=");
        return l.w(sb, str3, ", previousTrackPageState=", str4, ")");
    }

    public TrackWidgetPollingRequestV2(@NotNull String str, @NotNull OrderDetails orderDetails, @NotNull List<String> list, @NotNull String str2, String str3, String str4) {
        str.getClass();
        orderDetails.getClass();
        list.getClass();
        str2.getClass();
        this.pageType = str;
        this.orderDetails = orderDetails;
        this.widgetIds = list;
        this.previousDisplayState = str2;
        this.previousDisplayStateSwitchReason = str3;
        this.previousTrackPageState = str4;
    }

    public /* synthetic */ TrackWidgetPollingRequestV2(String str, OrderDetails orderDetails, List list, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, orderDetails, list, str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : str4);
    }
}
