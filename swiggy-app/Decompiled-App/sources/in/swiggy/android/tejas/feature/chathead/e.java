package in.swiggy.android.tejas.feature.chathead;

import in.swiggy.android.tejas.commons.error.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends f {

    @NotNull
    private final r data;

    public e(r rVar) {
        super(0);
        this.data = rVar;
    }

    public final r a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.data, ((e) obj).data);
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "CatchFailure(data=" + this.data + ")";
    }
}
