package in.swiggy.grouporder.analytics;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84383a;
    public final String b;

    public /* synthetic */ d(int i2, String str, String str2) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, b.f84382a.getDescriptor());
            throw null;
        }
        this.f84383a = str;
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
        return Intrinsics.e(this.f84383a, dVar.f84383a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        String str = this.f84383a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("GroupCartContextData(restaurantId=", this.f84383a, ", reasonToEnd=", this.b, ")");
    }

    public d(String str) {
        this.f84383a = str;
        this.b = null;
    }
}
