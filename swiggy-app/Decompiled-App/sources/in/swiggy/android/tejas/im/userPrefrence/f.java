package in.swiggy.android.tejas.im.userPrefrence;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements h {

    @NotNull
    private final String listId;

    public f(String str) {
        this.listId = str;
    }

    public final String a() {
        return this.listId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.listId, ((f) obj).listId);
    }

    public final int hashCode() {
        return this.listId.hashCode();
    }

    public final String toString() {
        return w.D("Success(listId=", this.listId, ")");
    }
}
