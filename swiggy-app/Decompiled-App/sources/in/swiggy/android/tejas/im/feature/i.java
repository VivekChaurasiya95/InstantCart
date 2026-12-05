package in.swiggy.android.tejas.im.feature;

import in.swiggy.android.tejas.commons.error.s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends h {

    @NotNull
    private final s error;

    public i(in.swiggy.android.tejas.commons.error.g gVar) {
        super(0);
        this.error = gVar;
    }

    public final s a() {
        return this.error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.error, ((i) obj).error);
    }

    public final int hashCode() {
        return this.error.hashCode();
    }

    public final String toString() {
        return "Failure(error=" + this.error + ")";
    }
}
