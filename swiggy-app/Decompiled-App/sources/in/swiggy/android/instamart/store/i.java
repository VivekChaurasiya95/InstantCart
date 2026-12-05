package in.swiggy.android.instamart.store;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u0000 \u000f2\u00020\u0001:\u0002\u0010\u0011R \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0003\u0010\u0005R \u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\r\u0010\u0007\u001a\u0004\b\n\u0010\f¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/instamart/store/i;", "", "Lin/swiggy/android/instamart/store/c;", "a", "Lin/swiggy/android/instamart/store/c;", "()Lin/swiggy/android/instamart/store/c;", "getEnabled$annotations", "()V", "enabled", "Lin/swiggy/android/instamart/store/m;", "b", "Lin/swiggy/android/instamart/store/m;", "()Lin/swiggy/android/instamart/store/m;", "getTtlSeconds$annotations", "ttlSeconds", "Companion", "in/swiggy/android/instamart/store/g", "in/swiggy/android/instamart/store/h", "instamart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("enabled")
    @NotNull
    private final c enabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("ttlSeconds")
    @NotNull
    private final m ttlSeconds;

    public /* synthetic */ i(int i2, c cVar, m mVar) {
        this.enabled = (i2 & 1) == 0 ? new c(0) : cVar;
        if ((i2 & 2) == 0) {
            this.ttlSeconds = new m(0);
        } else {
            this.ttlSeconds = mVar;
        }
    }

    public static final /* synthetic */ void c(i iVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || !Intrinsics.e(iVar.enabled, new c(0))) {
            bVar.C(serialDescriptor, 0, a.f54129a, iVar.enabled);
        }
        if (!bVar.o(serialDescriptor) && Intrinsics.e(iVar.ttlSeconds, new m(0))) {
            return;
        }
        bVar.C(serialDescriptor, 1, k.f54145a, iVar.ttlSeconds);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final m getTtlSeconds() {
        return this.ttlSeconds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.enabled, iVar.enabled) && Intrinsics.e(this.ttlSeconds, iVar.ttlSeconds);
    }

    public final int hashCode() {
        return this.ttlSeconds.hashCode() + (this.enabled.hashCode() * 31);
    }

    public final String toString() {
        return "InstamartPreloadConfig(enabled=" + this.enabled + ", ttlSeconds=" + this.ttlSeconds + ")";
    }

    public i() {
        this(0);
    }

    public i(int i2) {
        c cVar = new c(0);
        m mVar = new m(0);
        this.enabled = cVar;
        this.ttlSeconds = mVar;
    }
}
