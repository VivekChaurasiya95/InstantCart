package in.swiggy.android.tejas.feature.chathead;

import in.swiggy.android.tejas.commons.error.s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends f {

    @NotNull
    private final s error;

    public g(in.swiggy.android.tejas.commons.error.g gVar) {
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
        return (obj instanceof g) && Intrinsics.e(this.error, ((g) obj).error);
    }

    public final int hashCode() {
        return this.error.hashCode();
    }

    public final String toString() {
        return "Failure(error=" + this.error + ")";
    }
}
