package in.swiggy.localsearch.searchable;

import androidx.appcompat.widget.a1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f85072a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f85073c;

    public /* synthetic */ f(float f2, float f3, float f4, int i2) {
        this.f85072a = (i2 & 1) == 0 ? 1.0f : f2;
        if ((i2 & 2) == 0) {
            this.b = 0.3f;
        } else {
            this.b = f3;
        }
        if ((i2 & 4) == 0) {
            this.f85073c = 0.2f;
        } else {
            this.f85073c = f4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f85072a, fVar.f85072a) == 0 && Float.compare(this.b, fVar.b) == 0 && Float.compare(this.f85073c, fVar.f85073c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f85073c) + a1.c(this.b, Float.hashCode(this.f85072a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Weights(exact=");
        sb.append(this.f85072a);
        sb.append(", prefix=");
        sb.append(this.b);
        sb.append(", fuzzy=");
        return a1.k(sb, this.f85073c, ')');
    }

    public /* synthetic */ f() {
        this(1.0f, 0.3f, 0.2f);
    }

    public f(float f2, float f3, float f4) {
        this.f85072a = f2;
        this.b = f3;
        this.f85073c = f4;
    }
}
