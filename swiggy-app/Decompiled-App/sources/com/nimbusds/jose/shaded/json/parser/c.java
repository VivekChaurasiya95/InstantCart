package com.nimbusds.jose.shaded.json.parser;

import androidx.compose.foundation.gestures.k0;
import com.google.mlkit.genai.common.GenAiException;
import com.nimbusds.jose.shaded.json.JSONArray;
import com.nimbusds.jose.shaded.json.JSONObject;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.tejas.feature.listing.v;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final boolean[] t;
    public static final boolean[] u;
    public static final boolean[] v;
    public static final boolean[] w;
    public static final boolean[] x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char f25046a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f25047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k0 f25048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f25049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f25052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f25053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f25054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f25055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f25056l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f25057m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public int r;
    public String s;

    static {
        boolean[] zArr = new boolean[126];
        t = zArr;
        boolean[] zArr2 = new boolean[126];
        u = zArr2;
        boolean[] zArr3 = new boolean[126];
        v = zArr3;
        boolean[] zArr4 = new boolean[126];
        w = zArr4;
        boolean[] zArr5 = new boolean[126];
        x = zArr5;
        zArr3[26] = true;
        zArr3[58] = true;
        zArr4[26] = true;
        zArr4[125] = true;
        zArr4[44] = true;
        zArr2[26] = true;
        zArr2[93] = true;
        zArr2[44] = true;
        zArr5[26] = true;
        zArr[58] = true;
        zArr[44] = true;
        zArr[26] = true;
        zArr[125] = true;
        zArr[93] = true;
    }

    public c(int i2) {
        k0 k0Var = new k0(9, false);
        k0Var.f3388c = new char[15];
        k0Var.b = -1;
        this.f25048d = k0Var;
        this.f25053i = false;
        this.f25054j = false;
        this.f25055k = false;
        this.o = false;
        this.q = false;
        this.f25052h = false;
        this.f25056l = false;
        this.p = (i2 & 128) > 0;
        this.f25057m = (i2 & 768) == 0;
        this.n = (i2 & 512) == 0;
    }

    public final void a() throws ParseException {
        int length = this.f25050f.length();
        if (length == 1) {
            return;
        }
        String str = this.f25050f;
        if (length == 2) {
            if (str.equals("00")) {
                throw new ParseException(this.f25051g, 6, this.f25050f);
            }
            return;
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = this.f25050f.charAt(1);
        if (cCharAt != '-') {
            if (cCharAt == '0' && cCharAt2 >= '0' && cCharAt2 <= '9') {
                throw new ParseException(this.f25051g, 6, this.f25050f);
            }
            return;
        }
        char cCharAt3 = this.f25050f.charAt(2);
        if (cCharAt2 == '0' && cCharAt3 >= '0' && cCharAt3 <= '9') {
            throw new ParseException(this.f25051g, 6, this.f25050f);
        }
    }

    public final Number b() throws ParseException {
        if (!this.f25052h) {
            a();
        }
        String str = this.f25050f;
        if (this.p) {
            return str.length() > 18 ? new BigDecimal(this.f25050f) : Double.valueOf(Double.parseDouble(this.f25050f));
        }
        return Float.valueOf(Float.parseFloat(str));
    }

    public final void c(int i2, int i3) {
        String strSubstring = this.s.substring(i2, i3);
        this.f25050f = strSubstring;
        this.f25050f = strSubstring.trim();
    }

    public final void d() {
        int i2 = this.f25051g + 1;
        this.f25051g = i2;
        if (i2 >= this.r) {
            this.f25046a = (char) 26;
        } else {
            this.f25046a = this.s.charAt(i2);
        }
    }

    public final Object e(boolean[] zArr) throws ParseException {
        char c2;
        char c3;
        Object objB;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        BigInteger bigInteger;
        while (true) {
            char c4 = this.f25046a;
            if (c4 != '\t' && c4 != '\n') {
                char c5 = ']';
                boolean z = this.f25056l;
                boolean z2 = this.f25054j;
                switch (c4) {
                    case '\r':
                    case ' ':
                        break;
                    case '\"':
                    case '\'':
                        h();
                        this.f25047c.getClass();
                        return this.f25050f;
                    case '-':
                        break;
                    case 'N':
                        f(zArr);
                        if (!this.f25053i) {
                            throw new ParseException(this.f25051g, 1, this.f25050f);
                        }
                        if ("NaN".equals(this.f25050f)) {
                            this.f25047c.getClass();
                            return Float.valueOf(Float.NaN);
                        }
                        if (!z2) {
                            throw new ParseException(this.f25051g, 1, this.f25050f);
                        }
                        this.f25047c.getClass();
                        return this.f25050f;
                    case '[':
                        this.b.getClass();
                        JSONArray jSONArray = new JSONArray();
                        if (this.f25046a != '[') {
                            kotlinx.io.a.s("Internal Error");
                            return null;
                        }
                        d();
                        this.f25047c.getClass();
                        while (true) {
                            boolean z3 = false;
                            while (true) {
                                c2 = this.f25046a;
                                if (c2 != '\t' && c2 != '\n' && c2 != '\r') {
                                    if (c2 == 26) {
                                        throw new ParseException(this.f25051g - 1, 3, "EOF");
                                    }
                                    if (c2 != ' ') {
                                        if (c2 == ',') {
                                            if (z3 && !z) {
                                                throw new ParseException(this.f25051g, 0, Character.valueOf(this.f25046a));
                                            }
                                            d();
                                            z3 = true;
                                        }
                                    }
                                }
                                d();
                            }
                            if (c2 != ':') {
                                if (c2 == ']') {
                                    if (z3 && !z) {
                                        throw new ParseException(this.f25051g, 0, Character.valueOf(this.f25046a));
                                    }
                                    d();
                                    this.f25047c.getClass();
                                    return jSONArray;
                                }
                                if (c2 != '}') {
                                    jSONArray.add(e(u));
                                }
                            }
                            throw new ParseException(this.f25051g, 0, Character.valueOf(this.f25046a));
                        }
                    case ']':
                    case '}':
                        throw new ParseException(this.f25051g, 0, Character.valueOf(this.f25046a));
                    case 'f':
                        f(zArr);
                        if (v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT.equals(this.f25050f)) {
                            a aVar = this.f25047c;
                            Boolean bool = Boolean.FALSE;
                            aVar.getClass();
                            return bool;
                        }
                        if (!z2) {
                            throw new ParseException(this.f25051g, 1, this.f25050f);
                        }
                        this.f25047c.getClass();
                        return this.f25050f;
                    case 'n':
                        f(zArr);
                        if ("null".equals(this.f25050f)) {
                            this.f25047c.getClass();
                            return null;
                        }
                        if (!z2) {
                            throw new ParseException(this.f25051g, 1, this.f25050f);
                        }
                        this.f25047c.getClass();
                        return this.f25050f;
                    case 't':
                        f(zArr);
                        if ("true".equals(this.f25050f)) {
                            a aVar2 = this.f25047c;
                            Boolean bool2 = Boolean.TRUE;
                            aVar2.getClass();
                            return bool2;
                        }
                        if (!z2) {
                            throw new ParseException(this.f25051g, 1, this.f25050f);
                        }
                        this.f25047c.getClass();
                        return this.f25050f;
                    case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                        this.b.getClass();
                        JSONObject jSONObject = new JSONObject();
                        if (this.f25046a != '{') {
                            kotlinx.io.a.s("Internal Error");
                            return null;
                        }
                        this.f25047c.getClass();
                        boolean z4 = false;
                        while (true) {
                            boolean z5 = true;
                            while (true) {
                                d();
                                char c6 = this.f25046a;
                                if (c6 == '\t' || c6 == '\n' || c6 == '\r' || c6 == ' ') {
                                    c5 = ']';
                                } else {
                                    if (c6 == ',') {
                                        if (!z4 || z) {
                                            break;
                                        }
                                        throw new ParseException(this.f25051g, 0, Character.valueOf(this.f25046a));
                                    }
                                    if (c6 != ':' && c6 != '[' && c6 != c5 && c6 != '{') {
                                        if (c6 == '}') {
                                            if (z4 && !z) {
                                                throw new ParseException(this.f25051g, 0, Character.valueOf(this.f25046a));
                                            }
                                            d();
                                            this.f25047c.getClass();
                                            return jSONObject;
                                        }
                                        int i7 = this.f25051g;
                                        if (c6 == '\"' || c6 == '\'') {
                                            h();
                                        } else {
                                            f(v);
                                            if (!z2) {
                                                throw new ParseException(this.f25051g, 1, this.f25050f);
                                            }
                                        }
                                        String str = this.f25050f;
                                        if (!z5) {
                                            throw new ParseException(this.f25051g, 1, str);
                                        }
                                        this.f25047c.getClass();
                                        k();
                                        char c7 = this.f25046a;
                                        if (c7 != ':') {
                                            if (c7 == 26) {
                                                throw new ParseException(this.f25051g - 1, 3, null);
                                            }
                                            throw new ParseException(this.f25051g - 1, 0, Character.valueOf(this.f25046a));
                                        }
                                        int i8 = this.f25051g + 1;
                                        this.f25051g = i8;
                                        if (i8 >= this.r) {
                                            this.f25046a = (char) 26;
                                            throw new ParseException(this.f25051g - 1, 3, "EOF");
                                        }
                                        this.f25046a = this.s.charAt(i8);
                                        if (jSONObject.put(str, e(w)) != null) {
                                            throw new ParseException(i7, 5, str);
                                        }
                                        this.f25047c.getClass();
                                        char c8 = this.f25046a;
                                        if (c8 == '}') {
                                            d();
                                            this.f25047c.getClass();
                                            return jSONObject;
                                        }
                                        if (c8 == 26) {
                                            throw new ParseException(this.f25051g - 1, 3, null);
                                        }
                                        if (c8 == ',') {
                                        }
                                        z4 = false;
                                        c5 = ']';
                                        z5 = false;
                                        break;
                                    }
                                }
                            }
                            z4 = true;
                            c5 = ']';
                        }
                        throw new ParseException(this.f25051g, 0, Character.valueOf(this.f25046a));
                    default:
                        switch (c4) {
                            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                break;
                            case ':':
                                throw new ParseException(this.f25051g, 0, Character.valueOf(this.f25046a));
                            default:
                                f(zArr);
                                if (!z2) {
                                    throw new ParseException(this.f25051g, 1, this.f25050f);
                                }
                                this.f25047c.getClass();
                                return this.f25050f;
                        }
                        break;
                }
            }
            d();
        }
        int i9 = this.f25051g;
        d();
        while (true) {
            c3 = this.f25046a;
            if (c3 >= '0' && c3 <= '9') {
                g();
            }
        }
        boolean z6 = this.f25052h;
        boolean z7 = this.f25054j;
        if (c3 == '.' || c3 == 'E' || c3 == 'e') {
            if (c3 == '.') {
                d();
                while (true) {
                    char c9 = this.f25046a;
                    if (c9 >= '0' && c9 <= '9') {
                        g();
                    }
                }
            }
            char c10 = this.f25046a;
            if (c10 == 'E' || c10 == 'e') {
                k0 k0Var = this.f25048d;
                k0Var.e('E');
                d();
                char c11 = this.f25046a;
                if (c11 == '+' || c11 == '-' || (c11 >= '0' && c11 <= '9')) {
                    k0Var.e(c11);
                    d();
                    while (true) {
                        char c12 = this.f25046a;
                        if (c12 >= '0' && c12 <= '9') {
                            g();
                        }
                    }
                    k();
                    char c13 = this.f25046a;
                    if (c13 < 0 || c13 >= '~' || zArr[c13] || c13 == 26) {
                        c(i9, this.f25051g);
                        objB = b();
                    } else {
                        j(zArr);
                        c(i9, this.f25051g);
                        if (!z7) {
                            throw new ParseException(this.f25051g, 1, this.f25050f);
                        }
                        objB = this.f25050f;
                    }
                } else {
                    j(zArr);
                    c(i9, this.f25051g);
                    if (!z7) {
                        throw new ParseException(this.f25051g, 1, this.f25050f);
                    }
                    if (!z6) {
                        a();
                    }
                    objB = this.f25050f;
                }
            } else {
                k();
                char c14 = this.f25046a;
                if (c14 < 0 || c14 >= '~' || zArr[c14] || c14 == 26) {
                    c(i9, this.f25051g);
                    objB = b();
                } else {
                    j(zArr);
                    c(i9, this.f25051g);
                    if (!z7) {
                        throw new ParseException(this.f25051g, 1, this.f25050f);
                    }
                    objB = this.f25050f;
                }
            }
        } else {
            k();
            char c15 = this.f25046a;
            if (c15 < 0 || c15 >= '~' || zArr[c15] || c15 == 26) {
                c(i9, this.f25051g);
                String str2 = this.f25050f;
                int length = str2.length();
                if (str2.charAt(0) != '-') {
                    if (z6 || length < 2) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                        if (str2.charAt(0) == '0') {
                            throw new ParseException(this.f25051g, 6, str2);
                        }
                    }
                    i3 = 19;
                    i4 = i2;
                    i5 = i4;
                } else {
                    if (!z6 && length >= 3 && str2.charAt(1) == '0') {
                        throw new ParseException(this.f25051g, 6, str2);
                    }
                    i3 = 20;
                    i2 = 0;
                    i4 = 1;
                    i5 = 1;
                }
                if (length < i3) {
                    i6 = i2;
                } else {
                    if (length > i3) {
                        bigInteger = new BigInteger(str2, 10);
                    } else {
                        length--;
                        i6 = 1;
                    }
                    objB = bigInteger;
                }
                long jCharAt = 0;
                while (i4 < length) {
                    jCharAt = (jCharAt * 10) + ((long) ('0' - str2.charAt(i4)));
                    i4++;
                }
                if (i6 != 0) {
                    if (jCharAt <= -922337203685477580L) {
                        if (jCharAt >= -922337203685477580L) {
                            if (i5 != 0) {
                            }
                        }
                        bigInteger = new BigInteger(str2, 10);
                        objB = bigInteger;
                    }
                    jCharAt = (jCharAt * 10) + ((long) ('0' - str2.charAt(i4)));
                }
                boolean z8 = this.q;
                if (i5 != 0) {
                    objB = (!z8 || jCharAt < -2147483648L) ? Long.valueOf(jCharAt) : Integer.valueOf((int) jCharAt);
                } else {
                    long j2 = -jCharAt;
                    objB = (!z8 || j2 > 2147483647L) ? Long.valueOf(j2) : Integer.valueOf((int) j2);
                }
            } else {
                j(zArr);
                c(i9, this.f25051g);
                if (!z7) {
                    throw new ParseException(this.f25051g, 1, this.f25050f);
                }
                objB = this.f25050f;
            }
        }
        this.f25049e = objB;
        this.f25047c.getClass();
        return this.f25049e;
    }

    public final void f(boolean[] zArr) {
        int i2 = this.f25051g;
        j(zArr);
        c(i2, this.f25051g);
    }

    public final void g() {
        int i2 = this.f25051g + 1;
        this.f25051g = i2;
        if (i2 >= this.r) {
            this.f25046a = (char) 26;
        } else {
            this.f25046a = this.s.charAt(i2);
        }
    }

    public final void h() throws ParseException {
        if (!this.f25055k && this.f25046a == '\'') {
            if (!this.f25054j) {
                throw new ParseException(this.f25051g, 0, Character.valueOf(this.f25046a));
            }
            f(t);
            return;
        }
        int iIndexOf = this.s.indexOf(this.f25046a, this.f25051g + 1);
        if (iIndexOf == -1) {
            throw new ParseException(this.r, 3, null);
        }
        String strSubstring = this.s.substring(this.f25051g + 1, iIndexOf);
        this.f25050f = strSubstring;
        int iIndexOf2 = strSubstring.indexOf(92);
        boolean z = this.o;
        if (iIndexOf2 == -1) {
            if (!z) {
                int length = this.f25050f.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = this.f25050f.charAt(i2);
                    if (cCharAt >= 0) {
                        if (cCharAt <= 31) {
                            throw new ParseException(this.f25051g + i2, 0, Character.valueOf(cCharAt));
                        }
                        if (cCharAt == 127) {
                            throw new ParseException(this.f25051g + i2, 0, Character.valueOf(cCharAt));
                        }
                    }
                }
            }
            this.f25051g = iIndexOf;
            d();
            return;
        }
        k0 k0Var = this.f25048d;
        k0Var.b = -1;
        char c2 = this.f25046a;
        while (true) {
            d();
            char c3 = this.f25046a;
            if (c3 == '\"' || c3 == '\'') {
                if (c2 == c3) {
                    d();
                    this.f25050f = k0Var.toString();
                    return;
                }
                k0Var.e(c3);
            } else if (c3 != '\\') {
                if (c3 != 127) {
                    switch (c3) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case '\b':
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            break;
                        case 26:
                            throw new ParseException(this.f25051g - 1, 3, null);
                        default:
                            k0Var.e(c3);
                            continue;
                    }
                }
                if (!z) {
                    throw new ParseException(this.f25051g, 0, Character.valueOf(this.f25046a));
                }
            } else {
                d();
                char c4 = this.f25046a;
                if (c4 == '\"') {
                    k0Var.e('\"');
                } else if (c4 == '\'') {
                    k0Var.e('\'');
                } else if (c4 == '/') {
                    k0Var.e(IOUtils.DIR_SEPARATOR_UNIX);
                } else if (c4 == '\\') {
                    k0Var.e(IOUtils.DIR_SEPARATOR_WINDOWS);
                } else if (c4 == 'b') {
                    k0Var.e('\b');
                } else if (c4 == 'f') {
                    k0Var.e('\f');
                } else if (c4 == 'n') {
                    k0Var.e('\n');
                } else if (c4 == 'r') {
                    k0Var.e('\r');
                } else if (c4 == 'x') {
                    k0Var.e(i(2));
                } else if (c4 == 't') {
                    k0Var.e('\t');
                } else if (c4 == 'u') {
                    k0Var.e(i(4));
                }
            }
        }
    }

    public final char i(int i2) throws ParseException {
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i4 * 16;
            d();
            char c2 = this.f25046a;
            if (c2 <= '9' && c2 >= '0') {
                i3 = c2 - '0';
            } else if (c2 <= 'F' && c2 >= 'A') {
                i3 = c2 - '7';
            } else {
                if (c2 < 'a' || c2 > 'f') {
                    if (c2 == 26) {
                        throw new ParseException(this.f25051g, 3, "EOF");
                    }
                    throw new ParseException(this.f25051g, 4, Character.valueOf(this.f25046a));
                }
                i3 = c2 - 'W';
            }
            i4 = i3 + i6;
        }
        return (char) i4;
    }

    public final void j(boolean[] zArr) {
        while (true) {
            char c2 = this.f25046a;
            if (c2 == 26) {
                return;
            }
            if (c2 >= 0 && c2 < '~' && zArr[c2]) {
                return;
            } else {
                g();
            }
        }
    }

    public final void k() {
        while (true) {
            char c2 = this.f25046a;
            if (c2 > ' ' || c2 == 26) {
                return;
            } else {
                g();
            }
        }
    }
}
