package androidx.core.text;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f9843e = new byte[1792];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f9844a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f9846d;

    static {
        for (int i2 = 0; i2 < 1792; i2++) {
            f9843e[i2] = Character.getDirectionality(i2);
        }
    }

    public a(CharSequence charSequence) {
        this.f9844a = charSequence;
        this.b = charSequence.length();
    }

    public final byte a() {
        int i2 = this.f9845c - 1;
        CharSequence charSequence = this.f9844a;
        char cCharAt = charSequence.charAt(i2);
        this.f9846d = cCharAt;
        boolean zIsLowSurrogate = Character.isLowSurrogate(cCharAt);
        int i3 = this.f9845c;
        if (zIsLowSurrogate) {
            int iCodePointBefore = Character.codePointBefore(charSequence, i3);
            this.f9845c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f9845c = i3 - 1;
        char c2 = this.f9846d;
        return c2 < 1792 ? f9843e[c2] : Character.getDirectionality(c2);
    }
}
