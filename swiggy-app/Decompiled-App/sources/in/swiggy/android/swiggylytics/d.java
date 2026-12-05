package in.swiggy.android.swiggylytics;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66121a;
    public final String b;

    public /* synthetic */ d(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.f66121a = null;
        } else {
            this.f66121a = str;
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
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f66121a, dVar.f66121a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        String str = this.f66121a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("SwiggylyticsEventConfigListItem(eventType=", this.f66121a, ", objectName=", this.b, ")");
    }
}
