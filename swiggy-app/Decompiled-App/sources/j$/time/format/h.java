package j$.time.format;

import j$.time.temporal.ChronoField;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87078a;
    public final Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f87078a = i2;
        this.b = obj;
    }

    public static void a(StringBuilder sb, int i2) {
        sb.append((char) ((i2 / 10) + 48));
        sb.append((char) ((i2 % 10) + 48));
    }

    public static int b(CharSequence charSequence, int i2) {
        char cCharAt = charSequence.charAt(i2);
        if (cCharAt < '0' || cCharAt > '9') {
            return -1;
        }
        return cCharAt - '0';
    }

    @Override // j$.time.format.e
    public final boolean p(w wVar, StringBuilder sb) {
        int i2 = this.f87078a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Long lA = wVar.a(ChronoField.OFFSET_SECONDS);
                if (lA == null) {
                    return false;
                }
                sb.append("GMT");
                int intExact = Math.toIntExact(lA.longValue());
                if (intExact == 0) {
                    return true;
                }
                int iAbs = Math.abs((intExact / 3600) % 100);
                int iAbs2 = Math.abs((intExact / 60) % 60);
                int iAbs3 = Math.abs(intExact % 60);
                sb.append(intExact < 0 ? "-" : "+");
                if (((d0) obj) == d0.FULL) {
                    a(sb, iAbs);
                    sb.append(':');
                    a(sb, iAbs2);
                    if (iAbs3 == 0) {
                        return true;
                    }
                    sb.append(':');
                    a(sb, iAbs3);
                    return true;
                }
                if (iAbs >= 10) {
                    sb.append((char) ((iAbs / 10) + 48));
                }
                sb.append((char) ((iAbs % 10) + 48));
                if (iAbs2 == 0 && iAbs3 == 0) {
                    return true;
                }
                sb.append(':');
                a(sb, iAbs2);
                if (iAbs3 == 0) {
                    return true;
                }
                sb.append(':');
                a(sb, iAbs3);
                return true;
            default:
                sb.append((String) obj);
                return true;
        }
    }

    public final String toString() {
        int i2 = this.f87078a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return "LocalizedOffset(" + ((d0) obj) + ")";
            default:
                return "'" + ((String) obj).replace("'", "''") + "'";
        }
    }

    @Override // j$.time.format.e
    public final int y(u uVar, CharSequence charSequence, int i2) {
        int i3;
        int iB;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = this.f87078a;
        Object obj = this.b;
        switch (i8) {
            case 0:
                int length = charSequence.length();
                if (uVar.g(charSequence, i2, "GMT", 0, 3)) {
                    int i9 = i2 + 3;
                    if (i9 == length) {
                        return uVar.f(ChronoField.OFFSET_SECONDS, 0L, i2, i9);
                    }
                    char cCharAt = charSequence.charAt(i9);
                    if (cCharAt == '+') {
                        i3 = 1;
                    } else {
                        if (cCharAt != '-') {
                            return uVar.f(ChronoField.OFFSET_SECONDS, 0L, i2, i9);
                        }
                        i3 = -1;
                    }
                    int i10 = i2 + 4;
                    int i11 = 0;
                    if (((d0) obj) == d0.FULL) {
                        int i12 = i2 + 5;
                        int iB2 = b(charSequence, i10);
                        int i13 = i2 + 6;
                        int iB3 = b(charSequence, i12);
                        if (iB2 >= 0 && iB3 >= 0) {
                            int i14 = i2 + 7;
                            if (charSequence.charAt(i13) == ':') {
                                iB = (iB2 * 10) + iB3;
                                int iB4 = b(charSequence, i14);
                                i7 = i2 + 9;
                                int iB5 = b(charSequence, i2 + 8);
                                if (iB4 >= 0 && iB5 >= 0) {
                                    i6 = (iB4 * 10) + iB5;
                                    int i15 = i2 + 11;
                                    if (i15 < length && charSequence.charAt(i7) == ':') {
                                        int iB6 = b(charSequence, i2 + 10);
                                        int iB7 = b(charSequence, i15);
                                        if (iB6 >= 0 && iB7 >= 0) {
                                            i11 = (iB6 * 10) + iB7;
                                            i7 = i2 + 12;
                                        }
                                    }
                                    i4 = i11;
                                    i5 = i7;
                                }
                            }
                        }
                    } else {
                        int i16 = i2 + 5;
                        iB = b(charSequence, i10);
                        if (iB >= 0) {
                            if (i16 < length) {
                                int iB8 = b(charSequence, i16);
                                if (iB8 >= 0) {
                                    iB = (iB * 10) + iB8;
                                    i16 = i2 + 6;
                                }
                                int i17 = i16 + 2;
                                if (i17 < length && charSequence.charAt(i16) == ':' && i17 < length && charSequence.charAt(i16) == ':') {
                                    int iB9 = b(charSequence, i16 + 1);
                                    int iB10 = b(charSequence, i17);
                                    if (iB9 >= 0 && iB10 >= 0) {
                                        i6 = (iB9 * 10) + iB10;
                                        int i18 = i16 + 3;
                                        int i19 = i16 + 5;
                                        if (i19 < length && charSequence.charAt(i18) == ':') {
                                            int iB11 = b(charSequence, i16 + 4);
                                            int iB12 = b(charSequence, i19);
                                            if (iB11 >= 0 && iB12 >= 0) {
                                                i11 = (iB11 * 10) + iB12;
                                                i7 = i16 + 6;
                                                i4 = i11;
                                                i5 = i7;
                                            }
                                        }
                                        i5 = i18;
                                        i4 = 0;
                                    }
                                    return uVar.f(ChronoField.OFFSET_SECONDS, ((((long) i11) * 60) + (((long) iB) * 3600) + ((long) i4)) * ((long) i3), i2, i5);
                                }
                            }
                            i4 = 0;
                            i5 = i16;
                            return uVar.f(ChronoField.OFFSET_SECONDS, ((((long) i11) * 60) + (((long) iB) * 3600) + ((long) i4)) * ((long) i3), i2, i5);
                        }
                    }
                    i11 = i6;
                    return uVar.f(ChronoField.OFFSET_SECONDS, ((((long) i11) * 60) + (((long) iB) * 3600) + ((long) i4)) * ((long) i3), i2, i5);
                }
                return ~i2;
            default:
                String str = (String) obj;
                if (i2 > charSequence.length() || i2 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                return !uVar.g(charSequence, i2, str, 0, str.length()) ? ~i2 : str.length() + i2;
        }
    }
}
