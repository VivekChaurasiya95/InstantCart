package in.swiggy.android.tejas.feature.chathead;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends f {

    @NotNull
    private final Object data;

    public k(in.swiggy.android.tejas.commons.api.models.a aVar) {
        super(0);
        this.data = aVar;
    }

    public final Object a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.data, ((k) obj).data);
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return l.m(this.data, "Success(data=", ")");
    }
}
