package in.swiggy.android.searchutils.analytics;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64232a;
    public final String b;

    public /* synthetic */ c(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.f64232a = null;
        } else {
            this.f64232a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f64232a, cVar.f64232a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        String str = this.f64232a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("BaseAnalyticsContext(title=", this.f64232a, ", subtitle=", this.b, ")");
    }

    public c(String str, String str2) {
        this.f64232a = str;
        this.b = str2;
    }
}
