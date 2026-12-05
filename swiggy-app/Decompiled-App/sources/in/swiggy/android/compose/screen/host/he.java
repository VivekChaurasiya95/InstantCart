package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class he {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35017a;
    public final List b;

    public he(String str, List list) {
        str.getClass();
        list.getClass();
        this.f35017a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof he)) {
            return false;
        }
        he heVar = (he) obj;
        return Intrinsics.e(this.f35017a, heVar.f35017a) && Intrinsics.e(this.b, heVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f35017a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("MenuNudgeText(text=", this.f35017a, ", emphasizedRanges=", this.b, ")");
    }
}
