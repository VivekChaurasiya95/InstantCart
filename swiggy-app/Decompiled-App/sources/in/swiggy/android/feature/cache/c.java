package in.swiggy.android.feature.cache;

import defpackage.w;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47807a;
    public final int b;

    public /* synthetic */ c(int i2, int i3, int i4) {
        this.f47807a = (i2 & 1) == 0 ? 0 : i3;
        if ((i2 & 2) == 0) {
            this.b = 100;
        } else {
            this.b = i4;
        }
    }

    public final int a() {
        return this.f47807a;
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f47807a == cVar.f47807a && this.b == cVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f47807a) * 31);
    }

    public final String toString() {
        return w.l("CacheConfig(newImplementationCutoff=", ", oldExperimentStart=", this.f47807a, this.b, ")");
    }
}
