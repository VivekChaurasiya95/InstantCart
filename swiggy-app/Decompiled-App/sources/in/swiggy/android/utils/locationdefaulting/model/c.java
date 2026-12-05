package in.swiggy.android.utils.locationdefaulting.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f68077a;
    public final Long b;

    public /* synthetic */ c(int i2, Long l2, Long l3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.f68076a.getDescriptor());
            throw null;
        }
        this.f68077a = l2;
        this.b = l3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f68077a, cVar.f68077a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        Long l2 = this.f68077a;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.b;
        return iHashCode + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        return "RedefaultingConfig(timeThreshold=" + this.f68077a + ", distanceThreshold=" + this.b + ")";
    }

    public c(Long l2, Long l3) {
        this.f68077a = l2;
        this.b = l3;
    }
}
