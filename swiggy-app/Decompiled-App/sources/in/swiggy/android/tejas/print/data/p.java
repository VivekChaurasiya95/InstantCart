package in.swiggy.android.tejas.print.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class p {

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    public p(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.id = str;
        this.name = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.id, pVar.id) && Intrinsics.e(this.name, pVar.name);
    }

    public final int hashCode() {
        return this.name.hashCode() + (this.id.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("PreSignedUrlModel(id=", this.id, ", name=", this.name, ")");
    }
}
