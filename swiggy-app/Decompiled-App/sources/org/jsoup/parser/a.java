package org.jsoup.parser;

import com.newrelic.agent.android.logging.MessageValidator;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;
import org.jsoup.UncheckedIOException;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f90291a;
    public StringReader b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f90292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f90293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f90294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f90295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f90296g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f90297h = new String[512];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f90298i;

    public a(StringReader stringReader, int i2) {
        coil3.network.g.F(stringReader.markSupported());
        this.b = stringReader;
        this.f90291a = new char[i2 > 32768 ? 32768 : i2];
        b();
    }

    public static String c(char[] cArr, String[] strArr, int i2, int i3) {
        if (i3 > 12) {
            return new String(cArr, i2, i3);
        }
        if (i3 < 1) {
            return "";
        }
        int i4 = i3 * 31;
        int i5 = 0;
        int i6 = i2;
        int i7 = 0;
        while (i7 < i3) {
            i4 = (i4 * 31) + cArr[i6];
            i7++;
            i6++;
        }
        int i8 = i4 & 511;
        String str = strArr[i8];
        if (str == null) {
            String str2 = new String(cArr, i2, i3);
            strArr[i8] = str2;
            return str2;
        }
        if (i3 == str.length()) {
            int i9 = i2;
            int i10 = i3;
            while (true) {
                int i11 = i10 - 1;
                if (i10 == 0) {
                    return str;
                }
                int i12 = i9 + 1;
                int i13 = i5 + 1;
                if (cArr[i9] == str.charAt(i5)) {
                    i9 = i12;
                    i10 = i11;
                    i5 = i13;
                }
            }
        }
        String str3 = new String(cArr, i2, i3);
        strArr[i8] = str3;
        return str3;
    }

    public final void a() {
        this.f90294e++;
    }

    public final void b() {
        int i2;
        int i3;
        boolean z;
        if (this.f90298i || (i2 = this.f90294e) < this.f90293d) {
            return;
        }
        int i4 = this.f90296g;
        if (i4 != -1) {
            i3 = i2 - i4;
            i2 = i4;
        } else {
            i3 = 0;
        }
        try {
            long j2 = i2;
            long jSkip = this.b.skip(j2);
            this.b.mark(MessageValidator.MAX_MESSAGE_LEN);
            int i5 = 0;
            while (true) {
                z = true;
                if (i5 > 1024) {
                    break;
                }
                StringReader stringReader = this.b;
                char[] cArr = this.f90291a;
                int i6 = stringReader.read(cArr, i5, cArr.length - i5);
                if (i6 == -1) {
                    this.f90298i = true;
                }
                if (i6 <= 0) {
                    break;
                } else {
                    i5 += i6;
                }
            }
            this.b.reset();
            if (i5 > 0) {
                if (jSkip != j2) {
                    z = false;
                }
                coil3.network.g.F(z);
                this.f90292c = i5;
                this.f90295f += i2;
                this.f90294e = i3;
                if (this.f90296g != -1) {
                    this.f90296g = 0;
                }
                if (i5 > 24576) {
                    i5 = 24576;
                }
                this.f90293d = i5;
            }
        } catch (IOException e2) {
            throw new UncheckedIOException(e2);
        }
    }

    public final char d() {
        b();
        int i2 = this.f90294e;
        char c2 = i2 >= this.f90292c ? (char) 65535 : this.f90291a[i2];
        this.f90294e = i2 + 1;
        return c2;
    }

    public final String e() {
        int i2 = this.f90294e;
        int i3 = this.f90292c;
        char[] cArr = this.f90291a;
        int i4 = i2;
        while (i4 < i3) {
            char c2 = cArr[i4];
            if (c2 == 0 || c2 == '&' || c2 == '<') {
                break;
            }
            i4++;
        }
        this.f90294e = i4;
        return i4 > i2 ? c(this.f90291a, this.f90297h, i2, i4 - i2) : "";
    }

    public final String f() {
        char c2;
        b();
        int i2 = this.f90294e;
        while (true) {
            int i3 = this.f90294e;
            if (i3 >= this.f90292c || (((c2 = this.f90291a[i3]) < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !Character.isLetter(c2)))) {
                break;
            }
            this.f90294e++;
        }
        return c(this.f90291a, this.f90297h, i2, this.f90294e - i2);
    }

    public final String g(char c2) {
        int i2;
        b();
        int i3 = this.f90294e;
        while (true) {
            if (i3 >= this.f90292c) {
                i2 = -1;
                break;
            }
            if (c2 == this.f90291a[i3]) {
                i2 = i3 - this.f90294e;
                break;
            }
            i3++;
        }
        if (i2 != -1) {
            String strC = c(this.f90291a, this.f90297h, this.f90294e, i2);
            this.f90294e += i2;
            return strC;
        }
        b();
        char[] cArr = this.f90291a;
        String[] strArr = this.f90297h;
        int i4 = this.f90294e;
        String strC2 = c(cArr, strArr, i4, this.f90292c - i4);
        this.f90294e = this.f90292c;
        return strC2;
    }

    public final String h(char... cArr) {
        b();
        int i2 = this.f90294e;
        int i3 = this.f90292c;
        char[] cArr2 = this.f90291a;
        int i4 = i2;
        loop0: while (i4 < i3) {
            for (char c2 : cArr) {
                if (cArr2[i4] == c2) {
                    break loop0;
                }
            }
            i4++;
        }
        this.f90294e = i4;
        return i4 > i2 ? c(this.f90291a, this.f90297h, i2, i4 - i2) : "";
    }

    public final String i(char... cArr) {
        b();
        int i2 = this.f90294e;
        int i3 = this.f90292c;
        char[] cArr2 = this.f90291a;
        int i4 = i2;
        while (i4 < i3 && Arrays.binarySearch(cArr, cArr2[i4]) < 0) {
            i4++;
        }
        this.f90294e = i4;
        return i4 > i2 ? c(this.f90291a, this.f90297h, i2, i4 - i2) : "";
    }

    public final char j() {
        b();
        int i2 = this.f90294e;
        if (i2 >= this.f90292c) {
            return (char) 65535;
        }
        return this.f90291a[i2];
    }

    public final boolean k() {
        b();
        return this.f90294e >= this.f90292c;
    }

    public final boolean l(String str) {
        b();
        b();
        int length = str.length();
        if (length <= this.f90292c - this.f90294e) {
            for (int i2 = 0; i2 < length; i2++) {
                if (str.charAt(i2) == this.f90291a[this.f90294e + i2]) {
                }
            }
            this.f90294e = str.length() + this.f90294e;
            return true;
        }
        return false;
    }

    public final boolean m(String str) {
        b();
        int length = str.length();
        if (length <= this.f90292c - this.f90294e) {
            for (int i2 = 0; i2 < length; i2++) {
                if (Character.toUpperCase(str.charAt(i2)) == Character.toUpperCase(this.f90291a[this.f90294e + i2])) {
                }
            }
            this.f90294e = str.length() + this.f90294e;
            return true;
        }
        return false;
    }

    public final boolean n(char c2) {
        return !k() && this.f90291a[this.f90294e] == c2;
    }

    public final boolean o(char... cArr) {
        if (!k()) {
            b();
            char c2 = this.f90291a[this.f90294e];
            for (char c3 : cArr) {
                if (c3 == c2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean p() {
        if (k()) {
            return false;
        }
        char c2 = this.f90291a[this.f90294e];
        if (c2 < 'A' || c2 > 'Z') {
            return (c2 >= 'a' && c2 <= 'z') || Character.isLetter(c2);
        }
        return true;
    }

    public final int q(String str) {
        b();
        char cCharAt = str.charAt(0);
        int i2 = this.f90294e;
        while (i2 < this.f90292c) {
            if (cCharAt != this.f90291a[i2]) {
                do {
                    i2++;
                    if (i2 >= this.f90292c) {
                        break;
                    }
                } while (cCharAt != this.f90291a[i2]);
            }
            int i3 = i2 + 1;
            int length = (str.length() + i3) - 1;
            int i4 = this.f90292c;
            if (i2 < i4 && length <= i4) {
                int i5 = i3;
                for (int i6 = 1; i5 < length && str.charAt(i6) == this.f90291a[i5]; i6++) {
                    i5++;
                }
                if (i5 == length) {
                    return i2 - this.f90294e;
                }
            }
            i2 = i3;
        }
        return -1;
    }

    public final int r() {
        return this.f90295f + this.f90294e;
    }

    public final void s() {
        int i2 = this.f90296g;
        if (i2 == -1) {
            throw new UncheckedIOException(new IOException("Mark invalid"));
        }
        this.f90294e = i2;
        this.f90296g = -1;
    }

    public final void t() {
        int i2 = this.f90294e;
        if (i2 < 1) {
            throw new UncheckedIOException(new IOException("No buffer left to unconsume"));
        }
        this.f90294e = i2 - 1;
    }

    public final String toString() {
        int i2 = this.f90292c;
        int i3 = this.f90294e;
        return i2 - i3 < 0 ? "" : new String(this.f90291a, i3, i2 - i3);
    }
}
