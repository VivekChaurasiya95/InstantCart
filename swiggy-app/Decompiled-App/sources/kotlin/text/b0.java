package kotlin.text;

/* JADX INFO: loaded from: classes3.dex */
public class b0 extends a0 {
    public static String D(int i2, String str) {
        str.getClass();
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i2 > length) {
            i2 = length;
        }
        return str.substring(i2);
    }

    public static String E(int i2, String str) {
        str.getClass();
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length() - i2;
        if (length < 0) {
            length = 0;
        }
        return I(length, str);
    }

    public static Character F(int i2, CharSequence charSequence) {
        charSequence.getClass();
        if (i2 < 0 || i2 >= charSequence.length()) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i2));
    }

    public static char G(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        com.google.gson.internal.c.u("Char sequence is empty.");
        return (char) 0;
    }

    public static CharSequence H(int i2, String str) {
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i2 > length) {
            i2 = length;
        }
        return str.subSequence(0, i2);
    }

    public static String I(int i2, String str) {
        str.getClass();
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i2 > length) {
            i2 = length;
        }
        return str.substring(0, i2);
    }

    public static String J(int i2, String str) {
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i2 > length) {
            i2 = length;
        }
        return str.substring(length - i2);
    }
}
