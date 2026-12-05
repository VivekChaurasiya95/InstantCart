package in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final String iconId;

    @NotNull
    private final String id;

    public c(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.id = str;
        this.iconId = str2;
    }

    public final String a() {
        return this.iconId;
    }

    public final String b() {
        return this.id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.id, cVar.id) && Intrinsics.e(this.iconId, cVar.iconId);
    }

    public final int hashCode() {
        return this.iconId.hashCode() + (this.id.hashCode() * 31);
    }

    public final String toString() {
        return l.q("BusinessLineInfo(id=", this.id, ", iconId=", this.iconId, ")");
    }
}
