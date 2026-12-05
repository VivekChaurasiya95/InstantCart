package in.swiggy.android.track.v4.network;

import com.airbnb.lottie.compose.a;
import com.payu.threedsbase.constants.APIConstants;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b'\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002=<B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fBS\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJN\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010,\u0012\u0004\b.\u0010/\u001a\u0004\b-\u0010\u001cR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010,\u0012\u0004\b1\u0010/\u001a\u0004\b0\u0010\u001cR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00102\u0012\u0004\b4\u0010/\u001a\u0004\b3\u0010\u001fR \u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00102\u0012\u0004\b6\u0010/\u001a\u0004\b5\u0010\u001fR \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00107\u0012\u0004\b9\u0010/\u001a\u0004\b8\u0010\"R\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010,\u0012\u0004\b;\u0010/\u001a\u0004\b:\u0010\u001c¨\u0006>"}, d2 = {"Lin/swiggy/android/track/v4/network/PostableTrackWidgetsRequest;", "", "", "orderId", "orderType", "", "showRateApp", "fetchTrackWidgets", "Lin/swiggy/android/track/v4/network/PostableTrackMetadataRequest;", APIConstants.PAYMENT_API_META_DATA, "pageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLin/swiggy/android/track/v4/network/PostableTrackMetadataRequest;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;ZZLin/swiggy/android/track/v4/network/PostableTrackMetadataRequest;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$track", "(Lin/swiggy/android/track/v4/network/PostableTrackWidgetsRequest;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "()Lin/swiggy/android/track/v4/network/PostableTrackMetadataRequest;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZLin/swiggy/android/track/v4/network/PostableTrackMetadataRequest;Ljava/lang/String;)Lin/swiggy/android/track/v4/network/PostableTrackWidgetsRequest;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOrderId", "getOrderId$annotations", "()V", "getOrderType", "getOrderType$annotations", "Z", "getShowRateApp", "getShowRateApp$annotations", "getFetchTrackWidgets", "getFetchTrackWidgets$annotations", "Lin/swiggy/android/track/v4/network/PostableTrackMetadataRequest;", "getMetaData", "getMetaData$annotations", "getPageType", "getPageType$annotations", "Companion", "$serializer", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class PostableTrackWidgetsRequest {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean fetchTrackWidgets;

    @NotNull
    private final PostableTrackMetadataRequest metaData;

    @NotNull
    private final String orderId;

    @NotNull
    private final String orderType;
    private final String pageType;
    private final boolean showRateApp;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/track/v4/network/PostableTrackWidgetsRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/track/v4/network/PostableTrackWidgetsRequest;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return PostableTrackWidgetsRequest$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PostableTrackWidgetsRequest(int i2, String str, String str2, boolean z, boolean z2, PostableTrackMetadataRequest postableTrackMetadataRequest, String str3, u1 u1Var) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, PostableTrackWidgetsRequest$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.orderId = str;
        this.orderType = str2;
        this.showRateApp = z;
        this.fetchTrackWidgets = z2;
        this.metaData = postableTrackMetadataRequest;
        if ((i2 & 32) == 0) {
            this.pageType = null;
        } else {
            this.pageType = str3;
        }
    }

    public static /* synthetic */ PostableTrackWidgetsRequest copy$default(PostableTrackWidgetsRequest postableTrackWidgetsRequest, String str, String str2, boolean z, boolean z2, PostableTrackMetadataRequest postableTrackMetadataRequest, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = postableTrackWidgetsRequest.orderId;
        }
        if ((i2 & 2) != 0) {
            str2 = postableTrackWidgetsRequest.orderType;
        }
        if ((i2 & 4) != 0) {
            z = postableTrackWidgetsRequest.showRateApp;
        }
        if ((i2 & 8) != 0) {
            z2 = postableTrackWidgetsRequest.fetchTrackWidgets;
        }
        if ((i2 & 16) != 0) {
            postableTrackMetadataRequest = postableTrackWidgetsRequest.metaData;
        }
        if ((i2 & 32) != 0) {
            str3 = postableTrackWidgetsRequest.pageType;
        }
        PostableTrackMetadataRequest postableTrackMetadataRequest2 = postableTrackMetadataRequest;
        String str4 = str3;
        return postableTrackWidgetsRequest.copy(str, str2, z, z2, postableTrackMetadataRequest2, str4);
    }

    public static /* synthetic */ void getFetchTrackWidgets$annotations() {
    }

    public static /* synthetic */ void getMetaData$annotations() {
    }

    public static /* synthetic */ void getOrderId$annotations() {
    }

    public static /* synthetic */ void getOrderType$annotations() {
    }

    public static /* synthetic */ void getPageType$annotations() {
    }

    public static /* synthetic */ void getShowRateApp$annotations() {
    }

    public static final /* synthetic */ void write$Self$track(PostableTrackWidgetsRequest self, b output, SerialDescriptor serialDesc) {
        output.z(serialDesc, 0, self.orderId);
        output.z(serialDesc, 1, self.orderType);
        output.y(serialDesc, 2, self.showRateApp);
        output.y(serialDesc, 3, self.fetchTrackWidgets);
        output.C(serialDesc, 4, PostableTrackMetadataRequest$$serializer.INSTANCE, self.metaData);
        if (!output.o(serialDesc) && self.pageType == null) {
            return;
        }
        output.i(serialDesc, 5, z1.f88597a, self.pageType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowRateApp() {
        return this.showRateApp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getFetchTrackWidgets() {
        return this.fetchTrackWidgets;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PostableTrackMetadataRequest getMetaData() {
        return this.metaData;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPageType() {
        return this.pageType;
    }

    @NotNull
    public final PostableTrackWidgetsRequest copy(@NotNull String orderId, @NotNull String orderType, boolean showRateApp, boolean fetchTrackWidgets, @NotNull PostableTrackMetadataRequest metaData, String pageType) {
        orderId.getClass();
        orderType.getClass();
        metaData.getClass();
        return new PostableTrackWidgetsRequest(orderId, orderType, showRateApp, fetchTrackWidgets, metaData, pageType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostableTrackWidgetsRequest)) {
            return false;
        }
        PostableTrackWidgetsRequest postableTrackWidgetsRequest = (PostableTrackWidgetsRequest) other;
        return Intrinsics.e(this.orderId, postableTrackWidgetsRequest.orderId) && Intrinsics.e(this.orderType, postableTrackWidgetsRequest.orderType) && this.showRateApp == postableTrackWidgetsRequest.showRateApp && this.fetchTrackWidgets == postableTrackWidgetsRequest.fetchTrackWidgets && Intrinsics.e(this.metaData, postableTrackWidgetsRequest.metaData) && Intrinsics.e(this.pageType, postableTrackWidgetsRequest.pageType);
    }

    public final boolean getFetchTrackWidgets() {
        return this.fetchTrackWidgets;
    }

    @NotNull
    public final PostableTrackMetadataRequest getMetaData() {
        return this.metaData;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final String getOrderType() {
        return this.orderType;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final boolean getShowRateApp() {
        return this.showRateApp;
    }

    public int hashCode() {
        int iHashCode = (this.metaData.hashCode() + w.c(w.c(w.b(this.orderId.hashCode() * 31, 31, this.orderType), 31, this.showRateApp), 31, this.fetchTrackWidgets)) * 31;
        String str = this.pageType;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.orderId;
        String str2 = this.orderType;
        boolean z = this.showRateApp;
        boolean z2 = this.fetchTrackWidgets;
        PostableTrackMetadataRequest postableTrackMetadataRequest = this.metaData;
        String str3 = this.pageType;
        StringBuilder sbW = w.w("PostableTrackWidgetsRequest(orderId=", str, ", orderType=", str2, ", showRateApp=");
        a.A(sbW, z, ", fetchTrackWidgets=", z2, ", metaData=");
        sbW.append(postableTrackMetadataRequest);
        sbW.append(", pageType=");
        sbW.append(str3);
        sbW.append(")");
        return sbW.toString();
    }

    public PostableTrackWidgetsRequest(@NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull PostableTrackMetadataRequest postableTrackMetadataRequest, String str3) {
        str.getClass();
        str2.getClass();
        postableTrackMetadataRequest.getClass();
        this.orderId = str;
        this.orderType = str2;
        this.showRateApp = z;
        this.fetchTrackWidgets = z2;
        this.metaData = postableTrackMetadataRequest;
        this.pageType = str3;
    }

    public /* synthetic */ PostableTrackWidgetsRequest(String str, String str2, boolean z, boolean z2, PostableTrackMetadataRequest postableTrackMetadataRequest, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, z2, postableTrackMetadataRequest, (i2 & 32) != 0 ? null : str3);
    }
}
