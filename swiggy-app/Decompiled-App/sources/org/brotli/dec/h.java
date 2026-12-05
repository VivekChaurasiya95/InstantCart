package org.brotli.dec;

import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h[] f90092d = {new h("", 0, ""), new h("", 0, " "), new h(" ", 0, " "), new h("", 12, ""), new h("", 10, " "), new h("", 0, " the "), new h(" ", 0, ""), new h("s ", 0, " "), new h("", 0, " of "), new h("", 10, ""), new h("", 0, " and "), new h("", 13, ""), new h("", 1, ""), new h(", ", 0, " "), new h("", 0, ", "), new h(" ", 10, " "), new h("", 0, " in "), new h("", 0, " to "), new h("e ", 0, " "), new h("", 0, "\""), new h("", 0, CLConstants.DOT_SALT_DELIMETER), new h("", 0, "\">"), new h("", 0, "\n"), new h("", 3, ""), new h("", 0, "]"), new h("", 0, " for "), new h("", 14, ""), new h("", 2, ""), new h("", 0, " a "), new h("", 0, " that "), new h(" ", 10, ""), new h("", 0, ". "), new h(CLConstants.DOT_SALT_DELIMETER, 0, ""), new h(" ", 0, ", "), new h("", 15, ""), new h("", 0, " with "), new h("", 0, "'"), new h("", 0, " from "), new h("", 0, " by "), new h("", 16, ""), new h("", 17, ""), new h(" the ", 0, ""), new h("", 4, ""), new h("", 0, ". The "), new h("", 11, ""), new h("", 0, " on "), new h("", 0, " as "), new h("", 0, " is "), new h("", 7, ""), new h("", 1, "ing "), new h("", 0, "\n\t"), new h("", 0, ":"), new h(" ", 0, ". "), new h("", 0, "ed "), new h("", 20, ""), new h("", 18, ""), new h("", 6, ""), new h("", 0, "("), new h("", 10, ", "), new h("", 8, ""), new h("", 0, " at "), new h("", 0, "ly "), new h(" the ", 0, " of "), new h("", 5, ""), new h("", 9, ""), new h(" ", 10, ", "), new h("", 10, "\""), new h(CLConstants.DOT_SALT_DELIMETER, 0, "("), new h("", 11, " "), new h("", 10, "\">"), new h("", 0, "=\""), new h(" ", 0, CLConstants.DOT_SALT_DELIMETER), new h(".com/", 0, ""), new h(" the ", 0, " of the "), new h("", 10, "'"), new h("", 0, ". This "), new h("", 0, ","), new h(CLConstants.DOT_SALT_DELIMETER, 0, " "), new h("", 10, "("), new h("", 10, CLConstants.DOT_SALT_DELIMETER), new h("", 0, " not "), new h(" ", 0, "=\""), new h("", 0, "er "), new h(" ", 11, " "), new h("", 0, "al "), new h(" ", 11, ""), new h("", 0, "='"), new h("", 11, "\""), new h("", 10, ". "), new h(" ", 0, "("), new h("", 0, "ful "), new h(" ", 10, ". "), new h("", 0, "ive "), new h("", 0, "less "), new h("", 11, "'"), new h("", 0, "est "), new h(" ", 10, CLConstants.DOT_SALT_DELIMETER), new h("", 11, "\">"), new h(" ", 0, "='"), new h("", 10, ","), new h("", 0, "ize "), new h("", 11, CLConstants.DOT_SALT_DELIMETER), new h("Â ", 0, ""), new h(" ", 0, ","), new h("", 10, "=\""), new h("", 11, "=\""), new h("", 0, "ous "), new h("", 11, ", "), new h("", 10, "='"), new h(" ", 10, ","), new h(" ", 11, "=\""), new h(" ", 11, ", "), new h("", 11, ","), new h("", 11, "("), new h("", 11, ". "), new h(" ", 11, CLConstants.DOT_SALT_DELIMETER), new h("", 11, "='"), new h(" ", 11, ". "), new h(" ", 10, "=\""), new h(" ", 11, "='"), new h(" ", 10, "='")};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f90093a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f90094c;

    public h(String str, int i2, String str2) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            bArr[i3] = (byte) str.charAt(i3);
        }
        this.f90093a = bArr;
        this.b = i2;
        int length2 = str2.length();
        byte[] bArr2 = new byte[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            bArr2[i4] = (byte) str2.charAt(i4);
        }
        this.f90094c = bArr2;
    }
}
