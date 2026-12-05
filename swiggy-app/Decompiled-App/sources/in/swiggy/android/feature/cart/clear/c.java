package in.swiggy.android.feature.cart.clear;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47836a;
    public String b;

    public /* synthetic */ c(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.f47836a = null;
        } else {
            this.f47836a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final void a(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f47836a, cVar.f47836a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        String str = this.f47836a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("ClearCartAnalyticsContext(popUpHeader=", this.f47836a, ", restaurantId=", this.b, ")");
    }

    public c(String str) {
        this.f47836a = str;
        this.b = null;
    }
}
