package kotlin.text;

/* JADX INFO: loaded from: classes3.dex */
public class a extends CharsKt__CharJVMKt {
    public static Integer a(char c2) {
        CharsKt__CharJVMKt.checkRadix(16);
        int iDigit = Character.digit((int) c2, 16);
        Integer numValueOf = Integer.valueOf(iDigit);
        if (iDigit >= 0) {
            return numValueOf;
        }
        return null;
    }

    public static final boolean b(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }
}
