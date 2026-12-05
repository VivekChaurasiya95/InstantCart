package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class k0 {

    @NotNull
    public static final j0 Companion = new j0(0);

    @NotNull
    private final String seconds;

    public /* synthetic */ k0(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.seconds = str;
        } else {
            a2.b(i2, 1, i0.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && Intrinsics.e(this.seconds, ((k0) obj).seconds);
    }

    public final int hashCode() {
        return this.seconds.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("TimeStamp(seconds=", this.seconds, ")");
    }

    public k0(String str) {
        str.getClass();
        this.seconds = str;
    }
}
