package kotlinx.datetime.internal;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f88357a;
    public final int b;

    public a(int i2, int i3) {
        this.f88357a = i2;
        this.b = i3;
        if (i3 >= 0) {
            return;
        }
        kotlinx.io.a.q(l.i(i3, "Digits must be non-negative, but was "));
        throw null;
    }

    public final int a(int i2) {
        int i3 = this.f88357a;
        int i4 = this.b;
        if (i2 == i4) {
            return i3;
        }
        int[] iArr = b.f88358a;
        return i2 > i4 ? i3 * iArr[i2 - i4] : i3 / iArr[i4 - i2];
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a aVar = (a) obj;
        aVar.getClass();
        int iMax = Math.max(this.b, aVar.b);
        return Intrinsics.f(a(iMax), aVar.a(iMax));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        int iMax = Math.max(this.b, aVar.b);
        return Intrinsics.f(a(iMax), aVar.a(iMax)) == 0;
    }

    public final int hashCode() {
        throw new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i2 = b.f88358a[this.b];
        int i3 = this.f88357a;
        sb.append(i3 / i2);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb.append(StringsKt.X(String.valueOf((i3 % i2) + i2), "1"));
        return sb.toString();
    }
}
