package j$.time.format;

import j$.time.DateTimeException;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f87089a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char f87090c;

    public k(e eVar, int i2, char c2) {
        this.f87089a = eVar;
        this.b = i2;
        this.f87090c = c2;
    }

    @Override // j$.time.format.e
    public final boolean p(w wVar, StringBuilder sb) {
        int length = sb.length();
        if (!this.f87089a.p(wVar, sb)) {
            return false;
        }
        int length2 = sb.length() - length;
        int i2 = this.b;
        if (length2 <= i2) {
            for (int i3 = 0; i3 < i2 - length2; i3++) {
                sb.insert(length, this.f87090c);
            }
            return true;
        }
        throw new DateTimeException("Cannot print as output of " + length2 + " characters exceeds pad width of " + i2);
    }

    public final String toString() {
        String str;
        char c2 = this.f87090c;
        if (c2 == ' ') {
            str = ")";
        } else {
            str = ",'" + c2 + "')";
        }
        return "Pad(" + this.f87089a + "," + this.b + str;
    }

    @Override // j$.time.format.e
    public final int y(u uVar, CharSequence charSequence, int i2) {
        boolean z = uVar.f87116c;
        if (i2 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == charSequence.length()) {
            return ~i2;
        }
        int length = this.b + i2;
        if (length > charSequence.length()) {
            if (z) {
                return ~i2;
            }
            length = charSequence.length();
        }
        int i3 = i2;
        while (i3 < length && uVar.a(charSequence.charAt(i3), this.f87090c)) {
            i3++;
        }
        int iY = this.f87089a.y(uVar, charSequence.subSequence(0, length), i3);
        return (iY == length || !z) ? iY : ~(i2 + i3);
    }
}
