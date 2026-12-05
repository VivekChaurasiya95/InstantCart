package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class ve implements we {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35809a;
    public final List b;

    public ve(String str, List list) {
        list.getClass();
        this.f35809a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ve)) {
            return false;
        }
        ve veVar = (ve) obj;
        return this.f35809a.equals(veVar.f35809a) && Intrinsics.e(this.b, veVar.b);
    }

    @Override // in.swiggy.android.compose.screen.host.we
    public final String getKey() {
        return this.f35809a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f35809a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("E(key=", this.f35809a, ", items=", this.b, ")");
    }
}
