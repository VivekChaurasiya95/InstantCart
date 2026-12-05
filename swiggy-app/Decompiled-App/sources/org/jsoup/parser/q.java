package org.jsoup.parser;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Arrays;
import org.jsoup.nodes.Entities$EscapeMode;

/* JADX INFO: loaded from: classes8.dex */
public final class q {
    public static final char[] r;
    public static final int[] s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f90345a;
    public final ParseErrorList b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f90347d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o f90352i;
    public String o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TokeniserState f90346c = TokeniserState.Data;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f90348e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f90349f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StringBuilder f90350g = new StringBuilder(1024);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final StringBuilder f90351h = new StringBuilder(1024);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f90353j = new n();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m f90354k = new m();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f90355l = new i();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f90356m = new k();
    public final j n = new j();
    public final int[] p = new int[1];
    public final int[] q = new int[2];

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', SafeJsonPrimitive.NULL_CHAR, '<', '&'};
        r = cArr;
        s = new int[]{8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
        Arrays.sort(cArr);
    }

    public q(a aVar, ParseErrorList parseErrorList) {
        this.f90345a = aVar;
        this.b = parseErrorList;
    }

    public final void a(TokeniserState tokeniserState) {
        this.f90345a.a();
        this.f90346c = tokeniserState;
    }

    public final void b(String str) {
        ParseErrorList parseErrorList = this.b;
        if (parseErrorList.a()) {
            parseErrorList.add(new com.moengage.core.internal.ads.b("Invalid character reference: %s", this.f90345a.r(), new Object[]{str}));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (java.util.Arrays.binarySearch(org.jsoup.parser.q.r, r1.f90291a[r1.f90294e]) >= 0) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] c(Character ch, boolean z) {
        int i2;
        char c2;
        char c3;
        char c4;
        char c5;
        int[] iArr;
        int i3;
        String strC;
        char c6;
        int iIntValue;
        int i4;
        a aVar = this.f90345a;
        if (!aVar.k() && (ch == null || ch.charValue() != aVar.j())) {
            aVar.b();
            if (!aVar.k()) {
            }
            if (aVar.f90292c - aVar.f90294e < 1024) {
                aVar.f90293d = 0;
            }
            aVar.b();
            aVar.f90296g = aVar.f90294e;
            boolean zL = aVar.l(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
            int[] iArr2 = this.p;
            if (zL) {
                boolean zM = aVar.m("X");
                if (zM) {
                    aVar.b();
                    int i5 = aVar.f90294e;
                    while (true) {
                        i4 = aVar.f90294e;
                        if (i4 >= aVar.f90292c) {
                            iArr = null;
                            break;
                        }
                        char c7 = aVar.f90291a[i4];
                        if (c7 < '0' || c7 > '9') {
                            iArr = null;
                            if ((c7 < 'A' || c7 > 'F') && (c7 < 'a' || c7 > 'f')) {
                                break;
                            }
                        }
                        aVar.f90294e = i4 + 1;
                    }
                    strC = a.c(aVar.f90291a, aVar.f90297h, i5, i4 - i5);
                } else {
                    iArr = null;
                    aVar.b();
                    int i6 = aVar.f90294e;
                    while (true) {
                        i3 = aVar.f90294e;
                        if (i3 >= aVar.f90292c || (c6 = aVar.f90291a[i3]) < '0' || c6 > '9') {
                            break;
                        }
                        aVar.f90294e = i3 + 1;
                    }
                    strC = a.c(aVar.f90291a, aVar.f90297h, i6, i3 - i6);
                }
                if (strC.length() == 0) {
                    b("numeric reference with no numerals");
                    aVar.s();
                    return iArr;
                }
                aVar.f90296g = -1;
                if (!aVar.l(";")) {
                    b("missing semicolon");
                }
                try {
                    iIntValue = Integer.valueOf(strC, zM ? 16 : 10).intValue();
                } catch (NumberFormatException unused) {
                    iIntValue = -1;
                }
                if (iIntValue == -1 || ((iIntValue >= 55296 && iIntValue <= 57343) || iIntValue > 1114111)) {
                    b("character outside of valid range");
                    iArr2[0] = 65533;
                    return iArr2;
                }
                if (iIntValue >= 128 && iIntValue < 160) {
                    b("character is not a valid unicode code point");
                    iIntValue = s[iIntValue - 128];
                }
                iArr2[0] = iIntValue;
                return iArr2;
            }
            aVar.b();
            int i7 = aVar.f90294e;
            while (true) {
                int i8 = aVar.f90294e;
                if (i8 >= aVar.f90292c || (((c5 = aVar.f90291a[i8]) < 'A' || c5 > 'Z') && ((c5 < 'a' || c5 > 'z') && !Character.isLetter(c5)))) {
                    break;
                }
                aVar.f90294e++;
            }
            while (true) {
                i2 = aVar.f90294e;
                if (i2 >= aVar.f90292c || (c4 = aVar.f90291a[i2]) < '0' || c4 > '9') {
                    break;
                }
                aVar.f90294e = i2 + 1;
            }
            String strC2 = a.c(aVar.f90291a, aVar.f90297h, i7, i2 - i7);
            boolean zN = aVar.n(';');
            char[] cArr = org.jsoup.nodes.k.f90286a;
            if (Entities$EscapeMode.base.codepointForName(strC2) == -1 && (Entities$EscapeMode.extended.codepointForName(strC2) == -1 || !zN)) {
                aVar.s();
                if (!zN) {
                    return null;
                }
                b("invalid named reference");
                return null;
            }
            if (z && (aVar.p() || ((!aVar.k() && (c3 = aVar.f90291a[aVar.f90294e]) >= '0' && c3 <= '9') || aVar.o('=', '-', '_')))) {
                aVar.s();
                return null;
            }
            aVar.f90296g = -1;
            if (!aVar.l(";")) {
                b("missing semicolon");
            }
            String str = (String) org.jsoup.nodes.k.b.get(strC2);
            int[] iArr3 = this.q;
            if (str != null) {
                iArr3[0] = str.codePointAt(0);
                iArr3[1] = str.codePointAt(1);
                c2 = 2;
            } else {
                int iCodepointForName = Entities$EscapeMode.extended.codepointForName(strC2);
                if (iCodepointForName != -1) {
                    iArr3[0] = iCodepointForName;
                    c2 = 1;
                } else {
                    c2 = 0;
                }
            }
            if (c2 == 1) {
                iArr2[0] = iArr3[0];
                return iArr2;
            }
            if (c2 == 2) {
                return iArr3;
            }
            com.google.gson.internal.c.t("Unexpected characters returned for ".concat(strC2));
            return null;
        }
        return null;
    }

    public final o d(boolean z) {
        o oVar;
        if (z) {
            oVar = this.f90353j;
            oVar.f();
        } else {
            oVar = this.f90354k;
            oVar.f();
        }
        this.f90352i = oVar;
        return oVar;
    }

    public final void e() {
        p.g(this.f90351h);
    }

    public final void f(char c2) {
        g(String.valueOf(c2));
    }

    public final void g(String str) {
        if (this.f90349f == null) {
            this.f90349f = str;
            return;
        }
        StringBuilder sb = this.f90350g;
        if (sb.length() == 0) {
            sb.append(this.f90349f);
        }
        sb.append(str);
    }

    public final void h(p pVar) {
        if (this.f90348e) {
            com.google.gson.internal.c.t("Must be false");
            return;
        }
        this.f90347d = pVar;
        this.f90348e = true;
        Token$TokenType token$TokenType = pVar.f90344a;
        if (token$TokenType == Token$TokenType.StartTag) {
            this.o = ((n) pVar).b;
            return;
        }
        if (token$TokenType != Token$TokenType.EndTag || ((m) pVar).f90343j == null) {
            return;
        }
        ParseErrorList parseErrorList = this.b;
        if (parseErrorList.a()) {
            parseErrorList.add(new com.moengage.core.internal.ads.b(this.f90345a.r(), "Attributes incorrectly present on end tag"));
        }
    }

    public final void i() {
        h(this.n);
    }

    public final void j() {
        h(this.f90356m);
    }

    public final void k() {
        o oVar = this.f90352i;
        if (oVar.f90337d != null) {
            oVar.o();
        }
        h(this.f90352i);
    }

    public final void l(TokeniserState tokeniserState) {
        ParseErrorList parseErrorList = this.b;
        if (parseErrorList.a()) {
            parseErrorList.add(new com.moengage.core.internal.ads.b("Unexpectedly reached end of file (EOF) in input state [%s]", this.f90345a.r(), new Object[]{tokeniserState}));
        }
    }

    public final void m(TokeniserState tokeniserState) {
        ParseErrorList parseErrorList = this.b;
        if (parseErrorList.a()) {
            a aVar = this.f90345a;
            parseErrorList.add(new com.moengage.core.internal.ads.b("Unexpected character '%s' in input state [%s]", aVar.r(), new Object[]{Character.valueOf(aVar.j()), tokeniserState}));
        }
    }

    public final boolean n() {
        return this.o != null && this.f90352i.m().equalsIgnoreCase(this.o);
    }
}
