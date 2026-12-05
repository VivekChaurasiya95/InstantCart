package in.swiggy.android.instamart.store;

import com.google.gson.annotations.SerializedName;
import com.google.mlkit.common.MlKitException;
import defpackage.w;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 \r2\u00020\u0001:\u0002\u000e\u000fR \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0003\u0010\u0005R \u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\u0007\u001a\u0004\b\n\u0010\u0005¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/instamart/store/m;", "", "", "a", "I", "()I", "getMaxTTL$annotations", "()V", "maxTTL", "b", "getMinTTL", "getMinTTL$annotations", "minTTL", "Companion", "in/swiggy/android/instamart/store/k", "in/swiggy/android/instamart/store/l", "instamart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class m {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("maxTTL")
    private final int maxTTL;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("minTTL")
    private final int minTTL;

    public /* synthetic */ m(int i2, int i3, int i4) {
        this.maxTTL = (i2 & 1) == 0 ? MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE : i3;
        if ((i2 & 2) == 0) {
            this.minTTL = 60;
        } else {
            this.minTTL = i4;
        }
    }

    public static final /* synthetic */ void b(m mVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || mVar.maxTTL != 300) {
            bVar.u(0, mVar.maxTTL, serialDescriptor);
        }
        if (!bVar.o(serialDescriptor) && mVar.minTTL == 60) {
            return;
        }
        bVar.u(1, mVar.minTTL, serialDescriptor);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getMaxTTL() {
        return this.maxTTL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.maxTTL == mVar.maxTTL && this.minTTL == mVar.minTTL;
    }

    public final int hashCode() {
        return Integer.hashCode(this.minTTL) + (Integer.hashCode(this.maxTTL) * 31);
    }

    public final String toString() {
        return w.l("TtlSeconds(maxTTL=", ", minTTL=", this.maxTTL, this.minTTL, ")");
    }

    public m(int i2) {
        this.maxTTL = MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;
        this.minTTL = 60;
    }

    public m() {
        this(0);
    }
}
