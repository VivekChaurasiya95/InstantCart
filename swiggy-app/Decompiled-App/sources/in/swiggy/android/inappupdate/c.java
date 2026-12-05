package in.swiggy.android.inappupdate;

import defpackage.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53399a;
    public final int b;

    public /* synthetic */ c(int i2, int i3, int i4) {
        if ((i2 & 1) == 0) {
            this.f53399a = 0;
        } else {
            this.f53399a = i3;
        }
        if ((i2 & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f53399a == cVar.f53399a && this.b == cVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f53399a) * 31);
    }

    public final String toString() {
        return w.l("FrequencyConfigJson(maxCount=", ", windowDays=", this.f53399a, this.b, ")");
    }
}
