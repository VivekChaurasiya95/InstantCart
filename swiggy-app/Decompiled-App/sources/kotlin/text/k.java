package kotlin.text;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f87558a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f87561e;

    public k(CharSequence charSequence) {
        charSequence.getClass();
        this.f87558a = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2;
        int i3;
        int i4 = this.b;
        if (i4 != 0) {
            return i4 == 1;
        }
        if (this.f87561e < 0) {
            this.b = 2;
            return false;
        }
        CharSequence charSequence = this.f87558a;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i5 = this.f87559c; i5 < length2; i5++) {
            char cCharAt = charSequence.charAt(i5);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i2 = (cCharAt == '\r' && (i3 = i5 + 1) < charSequence.length() && charSequence.charAt(i3) == '\n') ? 2 : 1;
                length = i5;
                this.b = 1;
                this.f87561e = i2;
                this.f87560d = length;
                return true;
            }
        }
        i2 = -1;
        this.b = 1;
        this.f87561e = i2;
        this.f87560d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        this.b = 0;
        int i2 = this.f87560d;
        int i3 = this.f87559c;
        this.f87559c = this.f87561e + i2;
        return this.f87558a.subSequence(i3, i2).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
