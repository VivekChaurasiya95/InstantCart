package in.swiggy.android.menupage.utils.cart;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56746a;
    public final String b;

    public /* synthetic */ c(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.f56746a = null;
        } else {
            this.f56746a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.f56746a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f56746a, cVar.f56746a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        String str = this.f56746a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("CartPrefetchCachePayload(cartUpdateResponse=", this.f56746a, ", cartUpdateLastTimestamp=", this.b, ")");
    }

    public c(String str, String str2) {
        this.f56746a = str;
        this.b = str2;
    }
}
