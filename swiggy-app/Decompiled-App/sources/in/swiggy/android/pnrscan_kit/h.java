package in.swiggy.android.pnrscan_kit;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f62234a;
    public final float b;

    public /* synthetic */ h(int i2, float f2, boolean z) {
        this.f62234a = (i2 & 1) == 0 ? true : z;
        if ((i2 & 2) == 0) {
            this.b = 0.6f;
        } else {
            this.b = f2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f62234a == hVar.f62234a && Float.compare(this.b, hVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Boolean.hashCode(this.f62234a) * 31);
    }

    public final String toString() {
        return "OcrConfig(enabled=" + this.f62234a + ", threshold=" + this.b + ")";
    }

    public h() {
        this.f62234a = true;
        this.b = 0.6f;
    }
}
