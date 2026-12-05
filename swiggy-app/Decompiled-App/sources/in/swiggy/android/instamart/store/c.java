package in.swiggy.android.instamart.store;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 \f2\u00020\u0001:\u0002\r\u000eR \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0003\u0010\u0005R \u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\n\u0010\u0007\u001a\u0004\b\t\u0010\u0005¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/instamart/store/c;", "", "", "a", "Z", "()Z", "getImShell$annotations", "()V", "imShell", "b", "getSwiggy$annotations", "swiggy", "Companion", "in/swiggy/android/instamart/store/a", "in/swiggy/android/instamart/store/b", "instamart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("imShell")
    private final boolean imShell;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("swiggy")
    private final boolean swiggy;

    public /* synthetic */ c(int i2, boolean z, boolean z2) {
        if ((i2 & 1) == 0) {
            this.imShell = false;
        } else {
            this.imShell = z;
        }
        if ((i2 & 2) == 0) {
            this.swiggy = false;
        } else {
            this.swiggy = z2;
        }
    }

    public static final /* synthetic */ void c(c cVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || cVar.imShell) {
            bVar.y(serialDescriptor, 0, cVar.imShell);
        }
        if (bVar.o(serialDescriptor) || cVar.swiggy) {
            bVar.y(serialDescriptor, 1, cVar.swiggy);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getImShell() {
        return this.imShell;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getSwiggy() {
        return this.swiggy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.imShell == cVar.imShell && this.swiggy == cVar.swiggy;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.swiggy) + (Boolean.hashCode(this.imShell) * 31);
    }

    public final String toString() {
        return "Enabled(imShell=" + this.imShell + ", swiggy=" + this.swiggy + ")";
    }

    public c(int i2) {
        this.imShell = false;
        this.swiggy = false;
    }

    public c() {
        this(0);
    }
}
