package kotlin.ranges;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class i implements Iterable, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final h f87486d = new h(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87487a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f87488c;

    public i(int i2, int i3, int i4) {
        if (i4 == 0) {
            com.google.gson.internal.c.t("Step must be non-zero.");
            throw null;
        }
        if (i4 == Integer.MIN_VALUE) {
            com.google.gson.internal.c.t("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.f87487a = i2;
        this.b = com.bumptech.glide.d.R(i2, i3, i4);
        this.f87488c = i4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        if (isEmpty() && ((i) obj).isEmpty()) {
            return true;
        }
        i iVar = (i) obj;
        return this.f87487a == iVar.f87487a && this.b == iVar.b && this.f87488c == iVar.f87488c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f87487a * 31) + this.b) * 31) + this.f87488c;
    }

    public boolean isEmpty() {
        int i2 = this.b;
        int i3 = this.f87488c;
        int i4 = this.f87487a;
        if (i3 > 0) {
            return i4 > i2;
        }
        return i4 < i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new j(this.f87487a, this.b, this.f87488c);
    }

    public String toString() {
        StringBuilder sb;
        int i2 = this.b;
        int i3 = this.f87488c;
        int i4 = this.f87487a;
        if (i3 > 0) {
            sb = new StringBuilder();
            sb.append(i4);
            sb.append("..");
            sb.append(i2);
            sb.append(" step ");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(i4);
            sb.append(" downTo ");
            sb.append(i2);
            sb.append(" step ");
            sb.append(-i3);
        }
        return sb.toString();
    }
}
