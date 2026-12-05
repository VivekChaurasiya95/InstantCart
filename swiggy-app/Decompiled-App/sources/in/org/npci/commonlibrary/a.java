package in.org.npci.commonlibrary;

import com.google.firebase.sessions.settings.RemoteSettings;
import defpackage.w;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f27757a = true;

    /* JADX INFO: renamed from: in.org.npci.commonlibrary.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0056a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f27758a;
        public int b;
    }

    public static class b extends AbstractC0056a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int[] f27759c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int[] f27760d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f27761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f27762f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int[] f27763g;

        public b(int i2, byte[] bArr) {
            this.f27758a = bArr;
            this.f27763g = (i2 & 8) == 0 ? f27759c : f27760d;
            this.f27761e = 0;
            this.f27762f = 0;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
        public boolean a(byte[] bArr, int i2, int i3, boolean z) {
            int i4 = this.f27761e;
            if (i4 == 6) {
                return false;
            }
            int i5 = i3 + i2;
            int i6 = this.f27762f;
            byte[] bArr2 = this.f27758a;
            int[] iArr = this.f27763g;
            int i7 = 0;
            int i8 = i6;
            int i9 = i4;
            int i10 = i2;
            while (i10 < i5) {
                if (i9 == 0) {
                    while (true) {
                        int i11 = i10 + 4;
                        if (i11 > i5 || (i8 = (iArr[bArr[i10] & 255] << 18) | (iArr[bArr[i10 + 1] & 255] << 12) | (iArr[bArr[i10 + 2] & 255] << 6) | iArr[bArr[i10 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i7 + 2] = (byte) i8;
                        bArr2[i7 + 1] = (byte) (i8 >> 8);
                        bArr2[i7] = (byte) (i8 >> 16);
                        i7 += 3;
                        i10 = i11;
                    }
                    if (i10 >= i5) {
                        break;
                    }
                }
                int i12 = i10 + 1;
                int i13 = iArr[bArr[i10] & 255];
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 != 4) {
                                    if (i9 == 5 && i13 != -1) {
                                        this.f27761e = 6;
                                        return false;
                                    }
                                } else if (i13 == -2) {
                                    i9++;
                                } else if (i13 != -1) {
                                    this.f27761e = 6;
                                    return false;
                                }
                            } else if (i13 >= 0) {
                                int i14 = i13 | (i8 << 6);
                                bArr2[i7 + 2] = (byte) i14;
                                bArr2[i7 + 1] = (byte) (i14 >> 8);
                                bArr2[i7] = (byte) (i14 >> 16);
                                i7 += 3;
                                i8 = i14;
                                i9 = 0;
                            } else if (i13 == -2) {
                                bArr2[i7 + 1] = (byte) (i8 >> 2);
                                bArr2[i7] = (byte) (i8 >> 10);
                                i7 += 2;
                                i9 = 5;
                            } else if (i13 != -1) {
                                this.f27761e = 6;
                                return false;
                            }
                        } else if (i13 >= 0) {
                            i13 |= i8 << 6;
                            i9++;
                            i8 = i13;
                        } else if (i13 == -2) {
                            bArr2[i7] = (byte) (i8 >> 4);
                            i7++;
                            i9 = 4;
                        } else if (i13 != -1) {
                            this.f27761e = 6;
                            return false;
                        }
                    } else if (i13 >= 0) {
                        i13 |= i8 << 6;
                        i9++;
                        i8 = i13;
                    } else if (i13 != -1) {
                        this.f27761e = 6;
                        return false;
                    }
                } else if (i13 >= 0) {
                    i9++;
                    i8 = i13;
                } else if (i13 != -1) {
                    this.f27761e = 6;
                    return false;
                }
                i10 = i12;
            }
            if (!z) {
                this.f27761e = i9;
                this.f27762f = i8;
            } else {
                if (i9 == 1) {
                    this.f27761e = 6;
                    return false;
                }
                if (i9 == 2) {
                    bArr2[i7] = (byte) (i8 >> 4);
                    i7++;
                } else if (i9 == 3) {
                    int i15 = i7 + 1;
                    bArr2[i7] = (byte) (i8 >> 10);
                    i7 += 2;
                    bArr2[i15] = (byte) (i8 >> 2);
                } else if (i9 == 4) {
                    this.f27761e = 6;
                    return false;
                }
                this.f27761e = i9;
            }
            this.b = i7;
            return true;
        }
    }

    public static class c extends AbstractC0056a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final /* synthetic */ boolean f27764g = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final byte[] f27765h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final byte[] f27766i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f27767c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f27768d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f27769e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f27770f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final byte[] f27771j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f27772k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final byte[] f27773l;

        public c(int i2, byte[] bArr) {
            this.f27758a = bArr;
            this.f27768d = (i2 & 1) == 0;
            boolean z = (i2 & 2) == 0;
            this.f27769e = z;
            this.f27770f = (i2 & 4) != 0;
            this.f27773l = (i2 & 8) == 0 ? f27765h : f27766i;
            this.f27771j = new byte[2];
            this.f27767c = 0;
            this.f27772k = z ? 19 : -1;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0050  */
        public boolean a(byte[] bArr, int i2, int i3, boolean z) {
            int i4;
            int i5;
            int i6;
            int i7;
            byte b;
            int i8;
            int i9;
            byte b2;
            byte b3;
            int i10;
            int i11;
            int i12;
            byte[] bArr2 = this.f27773l;
            byte[] bArr3 = this.f27758a;
            int i13 = this.f27772k;
            int i14 = i3 + i2;
            int i15 = this.f27767c;
            char c2 = 2;
            if (i15 != 1) {
                if (i15 == 2 && (i12 = i2 + 1) <= i14) {
                    byte[] bArr4 = this.f27771j;
                    i5 = ((bArr4[1] & 255) << 8) | ((bArr4[0] & 255) << 16) | (bArr[i2] & 255);
                    this.f27767c = 0;
                    i4 = i12;
                } else {
                    i4 = i2;
                    i5 = -1;
                }
            } else if (i2 + 2 <= i14) {
                i4 = i2 + 2;
                i5 = (bArr[i2 + 1] & 255) | ((this.f27771j[0] & 255) << 16) | ((bArr[i2] & 255) << 8);
                this.f27767c = 0;
            } else {
                i4 = i2;
                i5 = -1;
            }
            if (i5 != -1) {
                bArr3[0] = bArr2[(i5 >> 18) & 63];
                bArr3[1] = bArr2[(i5 >> 12) & 63];
                bArr3[2] = bArr2[(i5 >> 6) & 63];
                bArr3[3] = bArr2[i5 & 63];
                i13--;
                if (i13 == 0) {
                    if (this.f27770f) {
                        bArr3[4] = 13;
                        i11 = 5;
                    } else {
                        i11 = 4;
                    }
                    i6 = i11 + 1;
                    bArr3[i11] = 10;
                    i13 = 19;
                } else {
                    i6 = 4;
                }
            } else {
                i6 = 0;
            }
            while (true) {
                i4 += 3;
                if (i4 > i14) {
                    break;
                }
                c2 = c2;
                int i16 = ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4] & 255) << 16) | (bArr[i4 + 2] & 255);
                bArr3[i6] = bArr2[(i16 >> 18) & 63];
                bArr3[i6 + 1] = bArr2[(i16 >> 12) & 63];
                bArr3[i6 + 2] = bArr2[(i16 >> 6) & 63];
                bArr3[i6 + 3] = bArr2[i16 & 63];
                int i17 = i6 + 4;
                i13--;
                if (i13 == 0) {
                    if (this.f27770f) {
                        bArr3[i17] = 13;
                        i17 = i6 + 5;
                    }
                    i6 = i17 + 1;
                    bArr3[i17] = 10;
                    i13 = 19;
                } else {
                    i6 = i17;
                }
            }
            if (z) {
                int i18 = this.f27767c;
                if (i4 - i18 == i14 - 1) {
                    if (i18 > 0) {
                        b3 = this.f27771j[0];
                        i10 = 1;
                    } else {
                        byte b4 = bArr[i4];
                        i4++;
                        b3 = b4;
                        i10 = 0;
                    }
                    int i19 = (b3 & 255) << 4;
                    this.f27767c = i18 - i10;
                    bArr3[i6] = bArr2[(i19 >> 6) & 63];
                    int i20 = i6 + 2;
                    bArr3[i6 + 1] = bArr2[i19 & 63];
                    if (this.f27768d) {
                        bArr3[i20] = 61;
                        i20 = i6 + 4;
                        bArr3[i6 + 3] = 61;
                    }
                    if (this.f27769e) {
                        if (this.f27770f) {
                            bArr3[i20] = 13;
                            i20++;
                        }
                        i7 = i20 + 1;
                        bArr3[i20] = 10;
                        i6 = i7;
                    } else {
                        i6 = i20;
                    }
                } else if (i4 - i18 == i14 - 2) {
                    if (i18 > 1) {
                        b = this.f27771j[0];
                        i8 = 1;
                    } else {
                        byte b5 = bArr[i4];
                        i4++;
                        b = b5;
                        i8 = 0;
                    }
                    int i21 = (b & 255) << 10;
                    if (i18 > 0) {
                        i9 = i8 + 1;
                        b2 = this.f27771j[i8];
                    } else {
                        i9 = i8;
                        b2 = bArr[i4];
                        i4++;
                    }
                    int i22 = i21 | ((b2 & 255) << 2);
                    this.f27767c = i18 - i9;
                    bArr3[i6] = bArr2[(i22 >> 12) & 63];
                    bArr3[i6 + 1] = bArr2[(i22 >> 6) & 63];
                    int i23 = i6 + 3;
                    bArr3[i6 + 2] = bArr2[i22 & 63];
                    if (this.f27768d) {
                        bArr3[i23] = 61;
                        i23 = i6 + 4;
                    }
                    if (this.f27769e) {
                        if (this.f27770f) {
                            bArr3[i23] = 13;
                            i23++;
                        }
                        i7 = i23 + 1;
                        bArr3[i23] = 10;
                        i6 = i7;
                    } else {
                        i6 = i23;
                    }
                } else if (this.f27769e && i6 > 0 && i13 != 19) {
                    if (this.f27770f) {
                        bArr3[i6] = 13;
                        i6++;
                    }
                    i7 = i6 + 1;
                    bArr3[i6] = 10;
                    i6 = i7;
                }
                boolean z2 = f27764g;
                if (!z2 && this.f27767c != 0) {
                    kotlinx.io.a.a();
                    return false;
                }
                if (!z2 && i4 != i14) {
                    kotlinx.io.a.a();
                    return false;
                }
            } else if (i4 == i14 - 1) {
                byte[] bArr5 = this.f27771j;
                int i24 = this.f27767c;
                this.f27767c = i24 + 1;
                bArr5[i24] = bArr[i4];
            } else if (i4 == i14 - 2) {
                byte[] bArr6 = this.f27771j;
                int i25 = this.f27767c;
                int i26 = i25 + 1;
                this.f27767c = i26;
                bArr6[i25] = bArr[i4];
                this.f27767c = i25 + 2;
                bArr6[i26] = bArr[i4 + 1];
            }
            this.b = i6;
            this.f27772k = i13;
            return true;
        }
    }

    private a() {
    }

    public static byte[] a(byte[] bArr, int i2, int i3, int i4) {
        b bVar = new b(i4, new byte[(i3 * 3) / 4]);
        if (!bVar.a(bArr, i2, i3, true)) {
            com.google.gson.internal.c.t("bad base-64");
            return null;
        }
        int i5 = bVar.b;
        byte[] bArr2 = bVar.f27758a;
        if (i5 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i5];
        System.arraycopy(bArr2, 0, bArr3, 0, i5);
        return bArr3;
    }

    public static byte[] b(byte[] bArr, int i2, int i3, int i4) {
        c cVar = new c(i4, null);
        int iA = (i3 / 3) * 4;
        if (!cVar.f27768d) {
            int i5 = i3 % 3;
            if (i5 == 1) {
                iA += 2;
            } else if (i5 == 2) {
                iA += 3;
            }
        } else if (i3 % 3 > 0) {
            iA += 4;
        }
        if (cVar.f27769e && i3 > 0) {
            iA += w.a(i3, 1, 57, 1) * (cVar.f27770f ? 2 : 1);
        }
        cVar.f27758a = new byte[iA];
        cVar.a(bArr, i2, i3, true);
        if (f27757a || cVar.b == iA) {
            return cVar.f27758a;
        }
        kotlinx.io.a.a();
        return null;
    }

    public static byte[] c(byte[] bArr, int i2) {
        return b(bArr, 0, bArr.length, i2);
    }

    public static byte[] a(String str, int i2) {
        return a(str.getBytes(), i2);
    }

    public static String b(byte[] bArr, int i2) {
        try {
            return new String(c(bArr, i2), "US-ASCII");
        } catch (UnsupportedEncodingException e2) {
            kotlinx.io.a.d(e2);
            return null;
        }
    }

    public static byte[] a(byte[] bArr, int i2) {
        return a(bArr, 0, bArr.length, i2);
    }

    public static String a(String str) {
        return str.replace("+", "-").replace(RemoteSettings.FORWARD_SLASH_STRING, "_");
    }
}
