package in.swiggy.android.tejas.feature.chathead;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends f {

    @NotNull
    private final Object data;

    public i(in.swiggy.android.tejas.commons.api.models.a aVar) {
        super(0);
        this.data = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.data, ((i) obj).data);
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return l.m(this.data, "OtherErrors(data=", ")");
    }
}
