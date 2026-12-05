package in.swiggy.android.compose.screen.host;

import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34949a;
    public final in.swiggy.android.dagger.j9 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f34950c;

    public g2(Object obj, in.swiggy.android.dagger.j9 j9Var, Set set) {
        j9Var.getClass();
        set.getClass();
        this.f34949a = obj;
        this.b = j9Var;
        this.f34950c = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) obj;
        return Intrinsics.e(this.f34949a, g2Var.f34949a) && Intrinsics.e(this.b, g2Var.b) && Intrinsics.e(this.f34950c, g2Var.f34950c);
    }

    public final int hashCode() {
        return this.f34950c.hashCode() + ((this.b.hashCode() + (this.f34949a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ComposeHostEntryInstance(entry=" + this.f34949a + ", injectionOwner=" + this.b + ", childEntryInstallers=" + this.f34950c + ")";
    }

    public g2(Object obj, in.swiggy.android.dagger.j9 j9Var) {
        this(obj, j9Var, EmptySet.f87282a);
    }
}
