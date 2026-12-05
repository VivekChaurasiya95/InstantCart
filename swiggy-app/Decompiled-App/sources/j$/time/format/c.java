package j$.time.format;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f87067a;

    public c(char c2) {
        this.f87067a = c2;
    }

    @Override // j$.time.format.e
    public final boolean p(w wVar, StringBuilder sb) {
        sb.append(this.f87067a);
        return true;
    }

    public final String toString() {
        char c2 = this.f87067a;
        if (c2 == '\'') {
            return "''";
        }
        return "'" + c2 + "'";
    }

    @Override // j$.time.format.e
    public final int y(u uVar, CharSequence charSequence, int i2) {
        if (i2 == charSequence.length()) {
            return ~i2;
        }
        char cCharAt = charSequence.charAt(i2);
        char c2 = this.f87067a;
        return (cCharAt == c2 || (!uVar.b && (Character.toUpperCase(cCharAt) == Character.toUpperCase(c2) || Character.toLowerCase(cCharAt) == Character.toLowerCase(c2)))) ? i2 + 1 : ~i2;
    }
}
