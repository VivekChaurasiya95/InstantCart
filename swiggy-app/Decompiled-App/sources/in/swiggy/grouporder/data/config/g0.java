package in.swiggy.grouporder.data.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class g0 {

    @NotNull
    public static final f0 Companion = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84425a;

    public /* synthetic */ g0(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.f84425a = str;
        } else {
            a2.b(i2, 1, e0.f84417a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g0) && Intrinsics.e(this.f84425a, ((g0) obj).f84425a);
    }

    public final int hashCode() {
        return this.f84425a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Loaders(genericTitle=", this.f84425a, ")");
    }
}
