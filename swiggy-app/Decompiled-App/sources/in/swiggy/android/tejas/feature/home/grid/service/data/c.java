package in.swiggy.android.tejas.feature.home.grid.service.data;

import defpackage.w;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends a {

    @NotNull
    private final byte[] byteArray;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(byte[] bArr) {
        super(0);
        bArr.getClass();
        this.byteArray = bArr;
    }

    public final byte[] a() {
        return this.byteArray;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.byteArray, ((c) obj).byteArray);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.byteArray);
    }

    public final String toString() {
        return w.D("RiveCacheSuccess(byteArray=", Arrays.toString(this.byteArray), ")");
    }
}
