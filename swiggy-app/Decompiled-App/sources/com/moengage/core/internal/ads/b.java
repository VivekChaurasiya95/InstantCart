package com.moengage.core.internal.ads;

import coil3.network.g;
import com.google.gson.internal.c;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.e;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23984a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23985c;

    public b(String str, int i2, Object[] objArr) {
        this.f23984a = 1;
        this.f23985c = String.format(str, objArr);
        this.b = i2;
    }

    public static String o(String str) {
        StringBuilder sbA = org.jsoup.internal.b.a();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i2 = 0;
        char c2 = 0;
        while (i2 < length) {
            char c3 = charArray[i2];
            if (c3 != '\\') {
                sbA.append(c3);
            } else if (c2 != 0 && c2 == '\\') {
                sbA.append(c3);
            }
            i2++;
            c2 = c3;
        }
        return org.jsoup.internal.b.g(sbA);
    }

    public String a(char c2, char c3) {
        char c4 = 0;
        int i2 = -1;
        int i3 = -1;
        boolean z = false;
        boolean z2 = false;
        int i4 = 0;
        while (!i()) {
            char c5 = c();
            if (c4 == 0 || c4 != '\\') {
                if (c5 == '\'' && c5 != c2 && !z) {
                    z2 = !z2;
                } else if (c5 == '\"' && c5 != c2 && !z2) {
                    z = !z;
                }
                if (!z2 && !z) {
                    if (c5 == c2) {
                        i4++;
                        if (i2 == -1) {
                            i2 = this.b;
                        }
                    } else if (c5 == c3) {
                        i4--;
                    }
                    if (i4 > 0 && c4 != 0) {
                        i3 = this.b;
                    }
                    c4 = c5;
                }
            } else {
                if (i4 > 0) {
                    i3 = this.b;
                }
                c4 = c5;
            }
            if (i4 <= 0) {
                break;
            }
        }
        String strSubstring = i3 >= 0 ? this.f23985c.substring(i2, i3) : "";
        if (i4 <= 0) {
            return strSubstring;
        }
        c.t(w.D("Did not find balanced marker at '", strSubstring, "'"));
        return null;
    }

    public String b() {
        String strN;
        int i2 = this.b;
        String str = this.f23985c;
        int iIndexOf = str.indexOf(")", i2);
        if (iIndexOf != -1) {
            strN = str.substring(this.b, iIndexOf);
            this.b = strN.length() + this.b;
        } else {
            strN = n();
        }
        j(")");
        return strN;
    }

    public char c() {
        int i2 = this.b;
        this.b = i2 + 1;
        return this.f23985c.charAt(i2);
    }

    public void d(String str) {
        if (!k(str)) {
            e.f("Queue did not match expected sequence");
            return;
        }
        int length = str.length();
        int length2 = this.f23985c.length();
        int i2 = this.b;
        if (length <= length2 - i2) {
            this.b = i2 + length;
        } else {
            e.f("Queue not long enough to consume sequence");
        }
    }

    public String e() {
        String str;
        int i2 = this.b;
        loop0: while (true) {
            boolean zI = i();
            str = this.f23985c;
            if (zI) {
                break;
            }
            if (!m()) {
                char[] cArr = {'-', '_'};
                if (!i()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= 2) {
                            break loop0;
                        }
                        if (str.charAt(this.b) == cArr[i3]) {
                            break;
                        }
                        i3++;
                    }
                } else {
                    break;
                }
            }
            this.b++;
        }
        return str.substring(i2, this.b);
    }

    public boolean f() {
        boolean z = false;
        while (!i() && org.jsoup.internal.b.e(this.f23985c.charAt(this.b))) {
            this.b++;
            z = true;
        }
        return z;
    }

    public String g() {
        return this.f23985c;
    }

    public int h() {
        return this.b;
    }

    public boolean i() {
        return this.f23985c.length() - this.b == 0;
    }

    public boolean j(String str) {
        if (!k(str)) {
            return false;
        }
        this.b = str.length() + this.b;
        return true;
    }

    public boolean k(String str) {
        return this.f23985c.regionMatches(true, this.b, str, 0, str.length());
    }

    public boolean l(String... strArr) {
        for (String str : strArr) {
            if (k(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean m() {
        return !i() && Character.isLetterOrDigit(this.f23985c.charAt(this.b));
    }

    public String n() {
        int i2 = this.b;
        String str = this.f23985c;
        String strSubstring = str.substring(i2, str.length());
        this.b = str.length();
        return strSubstring;
    }

    public String toString() {
        int i2 = this.f23984a;
        String str = this.f23985c;
        switch (i2) {
            case 1:
                return this.b + ComposeSessionReplayConstants.Formats.COLON_SPACE + str;
            case 2:
                return str.substring(this.b);
            default:
                return super.toString();
        }
    }

    public b(int i2, String str) {
        this.f23984a = 1;
        this.b = i2;
        this.f23985c = str;
    }

    public b(String str, int i2) {
        this.f23984a = 0;
        str.getClass();
        this.f23985c = str;
        this.b = i2;
    }

    public b(String str) {
        this.f23984a = 2;
        this.b = 0;
        g.M(str);
        this.f23985c = str;
    }
}
