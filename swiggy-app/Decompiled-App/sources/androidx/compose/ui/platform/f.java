package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f f8036c;

    @Override // androidx.compose.ui.platform.b
    public final int[] a(int i2) {
        int length = c().length();
        if (length <= 0 || i2 >= length) {
            return null;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < length && c().charAt(i2) == '\n' && (c().charAt(i2) == '\n' || (i2 != 0 && c().charAt(i2 - 1) != '\n'))) {
            i2++;
        }
        if (i2 >= length) {
            return null;
        }
        int i3 = i2 + 1;
        while (i3 < length && !f(i3)) {
            i3++;
        }
        return b(i2, i3);
    }

    @Override // androidx.compose.ui.platform.b
    public final int[] e(int i2) {
        int length = c().length();
        if (length <= 0 || i2 <= 0) {
            return null;
        }
        if (i2 > length) {
            i2 = length;
        }
        while (i2 > 0 && c().charAt(i2 - 1) == '\n' && !f(i2)) {
            i2--;
        }
        if (i2 <= 0) {
            return null;
        }
        int i3 = i2 - 1;
        while (i3 > 0 && (c().charAt(i3) == '\n' || (i3 != 0 && c().charAt(i3 - 1) != '\n'))) {
            i3--;
        }
        return b(i3, i2);
    }

    public final boolean f(int i2) {
        if (i2 <= 0 || c().charAt(i2 - 1) == '\n') {
            return false;
        }
        return i2 == c().length() || c().charAt(i2) == '\n';
    }
}
