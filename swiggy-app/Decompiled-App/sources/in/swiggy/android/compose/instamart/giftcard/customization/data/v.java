package in.swiggy.android.compose.instamart.giftcard.customization.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class v {

    @NotNull
    public static final u Companion = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33239a;

    public /* synthetic */ v(int i2, String str) {
        if ((i2 & 1) == 0) {
            this.f33239a = null;
        } else {
            this.f33239a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && Intrinsics.e(this.f33239a, ((v) obj).f33239a);
    }

    public final int hashCode() {
        String str = this.f33239a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("HeaderDto(text=", this.f33239a, ")");
    }
}
