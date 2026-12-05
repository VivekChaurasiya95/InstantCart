package kotlin.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 5, mv = {2, 4, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class StringsKt__StringsKt extends x {
    public static final boolean A(CharSequence charSequence, int i2, CharSequence charSequence2, int i3, int i4, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i3 < 0 || i2 < 0 || i2 > charSequence.length() - i4 || i3 > charSequence2.length() - i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (!a.b(charSequence.charAt(i2 + i5), charSequence2.charAt(i3 + i5), z)) {
                return false;
            }
        }
        return true;
    }

    public static final void B(int i2) {
        if (i2 >= 0) {
            return;
        }
        kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "Limit must be non-negative, but was "));
    }

    public static final List C(int i2, CharSequence charSequence, String str, boolean z) {
        B(i2);
        int length = 0;
        int iP = StringsKt.P(0, charSequence, str, z);
        if (iP == -1 || i2 == 1) {
            return kotlin.collections.z.c(charSequence.toString());
        }
        boolean z2 = i2 > 0;
        int i3 = 10;
        if (z2 && i2 <= 10) {
            i3 = i2;
        }
        ArrayList arrayList = new ArrayList(i3);
        do {
            arrayList.add(charSequence.subSequence(length, iP).toString());
            length = str.length() + iP;
            if (z2 && arrayList.size() == i2 - 1) {
                break;
            }
            iP = StringsKt.P(length, charSequence, str, z);
        } while (iP != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List split$default(CharSequence charSequence, String[] strArr, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return StringsKt.c0(charSequence, strArr, z, i2);
    }

    public static final int y(CharSequence charSequence, CharSequence charSequence2, int i2, int i3, boolean z, boolean z2) {
        kotlin.ranges.i iVar;
        if (z2) {
            int iO = StringsKt.O(charSequence);
            if (i2 > iO) {
                i2 = iO;
            }
            if (i3 < 0) {
                i3 = 0;
            }
            kotlin.ranges.i.f87486d.getClass();
            iVar = new kotlin.ranges.i(i2, i3, -1);
        } else {
            if (i2 < 0) {
                i2 = 0;
            }
            int length = charSequence.length();
            if (i3 > length) {
                i3 = length;
            }
            iVar = new IntRange(i2, i3, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i4 = iVar.f87488c;
        int i5 = iVar.b;
        int i6 = iVar.f87487a;
        if (!z3 || !(charSequence2 instanceof String)) {
            boolean z4 = z;
            if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z5 = z4;
                    z4 = z5;
                    if (A(charSequence4, 0, charSequence3, i6, charSequence2.length(), z5)) {
                        return i6;
                    }
                    if (i6 != i5) {
                        i6 += i4;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    }
                }
            }
        } else if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
            int i7 = i6;
            while (true) {
                String str = (String) charSequence2;
                boolean z6 = z;
                if (x.r(0, i7, str.length(), str, (String) charSequence, z6)) {
                    return i7;
                }
                if (i7 != i5) {
                    i7 += i4;
                    z = z6;
                }
            }
        }
        return -1;
    }

    public static final int z(CharSequence charSequence, char[] cArr, int i2, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(kotlin.collections.x.N(cArr), i2);
        }
        if (i2 < 0) {
            i2 = 0;
        }
        int length = charSequence.length() - 1;
        if (i2 > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i2);
            for (char c2 : cArr) {
                if (a.b(c2, cCharAt, z)) {
                    return i2;
                }
            }
            if (i2 == length) {
                return -1;
            }
            i2++;
        }
    }
}
