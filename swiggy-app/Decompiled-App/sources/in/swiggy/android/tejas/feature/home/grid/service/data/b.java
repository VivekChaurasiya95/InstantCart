package in.swiggy.android.tejas.feature.home.grid.service.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final Exception f66144e;

    public b(Exception exc) {
        super(0);
        this.f66144e = exc;
    }

    public final Exception a() {
        return this.f66144e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f66144e, ((b) obj).f66144e);
    }

    public final int hashCode() {
        return this.f66144e.hashCode();
    }

    public final String toString() {
        return "RiveCacheFailure(e=" + this.f66144e + ")";
    }
}
