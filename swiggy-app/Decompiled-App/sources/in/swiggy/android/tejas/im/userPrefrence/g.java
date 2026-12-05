package in.swiggy.android.tejas.im.userPrefrence;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements h {

    @NotNull
    private final String message;

    public g(String str) {
        str.getClass();
        this.message = str;
    }

    public final String a() {
        return this.message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.message, ((g) obj).message);
    }

    public final int hashCode() {
        return this.message.hashCode();
    }

    public final String toString() {
        return w.D("ValidationError(message=", this.message, ")");
    }
}
