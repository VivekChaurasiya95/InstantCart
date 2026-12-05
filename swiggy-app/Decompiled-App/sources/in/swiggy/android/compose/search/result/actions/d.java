package in.swiggy.android.compose.search.result.actions;

import com.appsflyer.internal.k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36555a;
    public final String b;

    public d(boolean z, String str) {
        this.f36555a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f36555a == dVar.f36555a && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f36555a) * 31);
    }

    public final String toString() {
        return k.h("SearchCartErrorState(visible=", ", message=", this.b, this.f36555a, ")");
    }
}
