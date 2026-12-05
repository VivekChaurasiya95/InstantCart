package in.swiggy.android.apputils.models;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\b\u0018\u0000 \u000b2\u00020\u0001:\u0002\f\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/apputils/models/g;", "", "", "a", "Ljava/lang/String;", "getTargetAddressId", "()Ljava/lang/String;", "targetAddressId", "b", "getTargetScreen", "targetScreen", "Companion", "in/swiggy/android/apputils/models/e", "in/swiggy/android/apputils/models/f", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("target_address_id")
    @NotNull
    private final String targetAddressId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("target_screen")
    @NotNull
    private final String targetScreen;

    public /* synthetic */ g(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, e.f30366a.getDescriptor());
            throw null;
        }
        this.targetAddressId = str;
        this.targetScreen = str2;
    }

    public static final /* synthetic */ void a(g gVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, gVar.targetAddressId);
        bVar.z(serialDescriptor, 1, gVar.targetScreen);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.targetAddressId, gVar.targetAddressId) && Intrinsics.e(this.targetScreen, gVar.targetScreen);
    }

    public final int hashCode() {
        return this.targetScreen.hashCode() + (this.targetAddressId.hashCode() * 31);
    }

    public final String toString() {
        return l.q("SmartAddressNudgeAnalyticsPayload(targetAddressId=", this.targetAddressId, ", targetScreen=", this.targetScreen, ")");
    }

    public g(String str, String str2) {
        str2.getClass();
        this.targetAddressId = str;
        this.targetScreen = str2;
    }
}
