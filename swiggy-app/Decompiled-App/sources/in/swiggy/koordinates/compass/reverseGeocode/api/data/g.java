package in.swiggy.koordinates.compass.reverseGeocode.api.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f85018a;
    public final s b;

    public /* synthetic */ g(int i2, s sVar, s sVar2) {
        if ((i2 & 1) == 0) {
            this.f85018a = null;
        } else {
            this.f85018a = sVar;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = sVar2;
        }
    }

    public final s a() {
        return this.f85018a;
    }

    public final s b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f85018a, gVar.f85018a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        s sVar = this.f85018a;
        int iHashCode = (sVar == null ? 0 : sVar.hashCode()) * 31;
        s sVar2 = this.b;
        return iHashCode + (sVar2 != null ? sVar2.hashCode() : 0);
    }

    public final String toString() {
        return "RecommendsViewport(northeast=" + this.f85018a + ", southwest=" + this.b + ')';
    }
}
