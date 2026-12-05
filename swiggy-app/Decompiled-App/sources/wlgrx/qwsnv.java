package wlgrx;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class qwsnv {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final String f91172irjuc;

    public qwsnv(String str) {
        this.f91172irjuc = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qwsnv) && Intrinsics.e(this.f91172irjuc, ((qwsnv) obj).f91172irjuc);
    }

    public final int hashCode() {
        String str = this.f91172irjuc;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public final String toString() {
        return "B2BPGScreenData(targetAppPackageName=" + ((Object) this.f91172irjuc) + ')';
    }

    public /* synthetic */ qwsnv(int i2) {
        this((String) null);
    }

    public qwsnv() {
        this(0);
    }
}
