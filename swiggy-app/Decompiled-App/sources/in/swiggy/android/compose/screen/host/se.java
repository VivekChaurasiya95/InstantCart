package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class se implements we {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35586a;
    public final List b;

    public se(String str, List list) {
        list.getClass();
        this.f35586a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof se)) {
            return false;
        }
        se seVar = (se) obj;
        return this.f35586a.equals(seVar.f35586a) && Intrinsics.e(this.b, seVar.b);
    }

    @Override // in.swiggy.android.compose.screen.host.we
    public final String getKey() {
        return this.f35586a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f35586a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("B(key=", this.f35586a, ", items=", this.b, ")");
    }
}
