package in.swiggy.android.track.v4.network;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J@\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u0018R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010%\u0012\u0004\b*\u0010(\u001a\u0004\b)\u0010\u0018R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010%\u0012\u0004\b,\u0010(\u001a\u0004\b+\u0010\u0018R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010%\u0012\u0004\b.\u0010(\u001a\u0004\b-\u0010\u0018¨\u00061"}, d2 = {"Lin/swiggy/android/track/v4/network/PostableTrackMetadataRequest;", "", "", "previousImmersiveAdsBannerPosition", "previousDisplayState", "previousImmersiveAdsBannerId", "returnId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$track", "(Lin/swiggy/android/track/v4/network/PostableTrackMetadataRequest;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/track/v4/network/PostableTrackMetadataRequest;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPreviousImmersiveAdsBannerPosition", "getPreviousImmersiveAdsBannerPosition$annotations", "()V", "getPreviousDisplayState", "getPreviousDisplayState$annotations", "getPreviousImmersiveAdsBannerId", "getPreviousImmersiveAdsBannerId$annotations", "getReturnId", "getReturnId$annotations", "Companion", "$serializer", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class PostableTrackMetadataRequest {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String previousDisplayState;
    private final String previousImmersiveAdsBannerId;
    private final String previousImmersiveAdsBannerPosition;

    @SerializedName("return_id")
    private final String returnId;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/track/v4/network/PostableTrackMetadataRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/track/v4/network/PostableTrackMetadataRequest;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return PostableTrackMetadataRequest$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PostableTrackMetadataRequest(int i2, String str, String str2, String str3, String str4, u1 u1Var) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, PostableTrackMetadataRequest$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.previousImmersiveAdsBannerPosition = str;
        this.previousDisplayState = str2;
        this.previousImmersiveAdsBannerId = str3;
        if ((i2 & 8) == 0) {
            this.returnId = null;
        } else {
            this.returnId = str4;
        }
    }

    public static /* synthetic */ PostableTrackMetadataRequest copy$default(PostableTrackMetadataRequest postableTrackMetadataRequest, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = postableTrackMetadataRequest.previousImmersiveAdsBannerPosition;
        }
        if ((i2 & 2) != 0) {
            str2 = postableTrackMetadataRequest.previousDisplayState;
        }
        if ((i2 & 4) != 0) {
            str3 = postableTrackMetadataRequest.previousImmersiveAdsBannerId;
        }
        if ((i2 & 8) != 0) {
            str4 = postableTrackMetadataRequest.returnId;
        }
        return postableTrackMetadataRequest.copy(str, str2, str3, str4);
    }

    public static /* synthetic */ void getPreviousDisplayState$annotations() {
    }

    public static /* synthetic */ void getPreviousImmersiveAdsBannerId$annotations() {
    }

    public static /* synthetic */ void getPreviousImmersiveAdsBannerPosition$annotations() {
    }

    public static /* synthetic */ void getReturnId$annotations() {
    }

    public static final /* synthetic */ void write$Self$track(PostableTrackMetadataRequest self, b output, SerialDescriptor serialDesc) {
        z1 z1Var = z1.f88597a;
        output.i(serialDesc, 0, z1Var, self.previousImmersiveAdsBannerPosition);
        output.i(serialDesc, 1, z1Var, self.previousDisplayState);
        output.i(serialDesc, 2, z1Var, self.previousImmersiveAdsBannerId);
        if (!output.o(serialDesc) && self.returnId == null) {
            return;
        }
        output.i(serialDesc, 3, z1Var, self.returnId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPreviousImmersiveAdsBannerPosition() {
        return this.previousImmersiveAdsBannerPosition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPreviousDisplayState() {
        return this.previousDisplayState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPreviousImmersiveAdsBannerId() {
        return this.previousImmersiveAdsBannerId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReturnId() {
        return this.returnId;
    }

    @NotNull
    public final PostableTrackMetadataRequest copy(String previousImmersiveAdsBannerPosition, String previousDisplayState, String previousImmersiveAdsBannerId, String returnId) {
        return new PostableTrackMetadataRequest(previousImmersiveAdsBannerPosition, previousDisplayState, previousImmersiveAdsBannerId, returnId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostableTrackMetadataRequest)) {
            return false;
        }
        PostableTrackMetadataRequest postableTrackMetadataRequest = (PostableTrackMetadataRequest) other;
        return Intrinsics.e(this.previousImmersiveAdsBannerPosition, postableTrackMetadataRequest.previousImmersiveAdsBannerPosition) && Intrinsics.e(this.previousDisplayState, postableTrackMetadataRequest.previousDisplayState) && Intrinsics.e(this.previousImmersiveAdsBannerId, postableTrackMetadataRequest.previousImmersiveAdsBannerId) && Intrinsics.e(this.returnId, postableTrackMetadataRequest.returnId);
    }

    public final String getPreviousDisplayState() {
        return this.previousDisplayState;
    }

    public final String getPreviousImmersiveAdsBannerId() {
        return this.previousImmersiveAdsBannerId;
    }

    public final String getPreviousImmersiveAdsBannerPosition() {
        return this.previousImmersiveAdsBannerPosition;
    }

    public final String getReturnId() {
        return this.returnId;
    }

    public int hashCode() {
        String str = this.previousImmersiveAdsBannerPosition;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.previousDisplayState;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.previousImmersiveAdsBannerId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.returnId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.previousImmersiveAdsBannerPosition;
        String str2 = this.previousDisplayState;
        return l.w(w.w("PostableTrackMetadataRequest(previousImmersiveAdsBannerPosition=", str, ", previousDisplayState=", str2, ", previousImmersiveAdsBannerId="), this.previousImmersiveAdsBannerId, ", returnId=", this.returnId, ")");
    }

    public PostableTrackMetadataRequest(String str, String str2, String str3, String str4) {
        this.previousImmersiveAdsBannerPosition = str;
        this.previousDisplayState = str2;
        this.previousImmersiveAdsBannerId = str3;
        this.returnId = str4;
    }

    public /* synthetic */ PostableTrackMetadataRequest(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? null : str4);
    }
}
