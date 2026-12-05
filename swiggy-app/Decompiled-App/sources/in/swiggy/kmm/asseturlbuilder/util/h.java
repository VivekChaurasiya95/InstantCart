package in.swiggy.kmm.asseturlbuilder.util;

import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f84708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile String f84709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile e f84710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile f f84711h;

    public h(String str) {
        str.getClass();
        this.f84707d = str;
        if (str.length() > 0) {
            this.f84708e = -2;
        } else {
            com.google.gson.internal.c.t("uriString cannot be empty");
            throw null;
        }
    }

    @Override // in.swiggy.kmm.asseturlbuilder.util.a
    public final String a() {
        return g().b;
    }

    @Override // in.swiggy.kmm.asseturlbuilder.util.a
    public final String b() {
        return this.f84707d;
    }

    @Override // in.swiggy.kmm.asseturlbuilder.util.a
    public final String c() {
        return g().f84693a;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x006c A[ADDED_TO_REGION, EDGE_INSN: B:50:0x006c->B:40:0x006c BREAK  A[LOOP:1: B:33:0x005d->B:39:0x0069], REMOVE, SYNTHETIC] */
    @Override // in.swiggy.kmm.asseturlbuilder.util.a
    public final List d() {
        int length;
        int i2;
        int i3;
        int i4;
        String strSubstring;
        char cCharAt;
        f fVarM = this.f84711h;
        if (fVarM == null) {
            f fVar = f.f84702d;
            String str = this.f84707d;
            int iF = f();
            if (iF > -1) {
                int i5 = iF + 1;
                strSubstring = null;
                if (i5 != str.length() && str.charAt(i5) == '/') {
                    str.getClass();
                    length = str.length();
                    i2 = iF + 2;
                    if (length <= i2 && str.charAt(iF + 1) == '/' && str.charAt(i2) == '/') {
                        i3 = iF + 3;
                        while (true) {
                            if (i3 < length) {
                                char cCharAt2 = str.charAt(i3);
                                if (cCharAt2 == '?' || cCharAt2 == '#') {
                                    strSubstring = "";
                                } else if (cCharAt2 != '/' && cCharAt2 != '\\') {
                                    i3++;
                                }
                            }
                        }
                    } else {
                        i3 = iF + 1;
                    }
                    i4 = i3;
                    while (i4 < length) {
                        cCharAt = str.charAt(i4);
                        if (cCharAt != '?' || cCharAt == '#') {
                            break;
                        }
                        i4++;
                    }
                    strSubstring = str.substring(i3, i4);
                }
            } else {
                str.getClass();
                length = str.length();
                i2 = iF + 2;
                if (length <= i2) {
                    i3 = iF + 1;
                    i4 = i3;
                    while (i4 < length) {
                        cCharAt = str.charAt(i4);
                        if (cCharAt != '?') {
                            break;
                        }
                        i4++;
                    }
                    strSubstring = str.substring(i3, i4);
                } else {
                    i3 = iF + 1;
                    i4 = i3;
                    while (i4 < length) {
                        cCharAt = str.charAt(i4);
                        if (cCharAt != '?') {
                            break;
                            break;
                        }
                        i4++;
                    }
                    strSubstring = str.substring(i3, i4);
                }
            }
            fVarM = in.swiggy.android.accounts.utils.b.m(strSubstring);
            this.f84711h = fVarM;
        }
        return fVarM.b();
    }

    @Override // in.swiggy.kmm.asseturlbuilder.util.a
    public final String e() {
        String str = this.f84709f;
        if (str != null) {
            return str;
        }
        int iF = f();
        this.f84709f = iF == -1 ? null : this.f84707d.substring(0, iF);
        return this.f84709f;
    }

    public final int f() {
        if (this.f84708e == -2) {
            this.f84708e = StringsKt.Q(this.f84707d, ':', 0, 6);
        }
        return this.f84708e;
    }

    public final e g() {
        String strSubstring;
        e eVar = this.f84710g;
        if (eVar != null) {
            return eVar;
        }
        String str = this.f84707d;
        int iF = f();
        str.getClass();
        int length = str.length();
        int i2 = iF + 2;
        if (length > i2 && str.charAt(iF + 1) == '/' && str.charAt(i2) == '/') {
            int i3 = iF + 3;
            int i4 = i3;
            while (i4 < length) {
                char cCharAt = str.charAt(i4);
                if (cCharAt == '/' || cCharAt == '\\' || cCharAt == '?' || cCharAt == '#') {
                    break;
                }
                i4++;
            }
            strSubstring = str.substring(i3, i4);
        } else {
            strSubstring = null;
        }
        d dVar = e.f84700c;
        e eVarF = com.payu.otpparser.d.F(strSubstring, "NOT CACHED");
        this.f84710g = eVarF;
        return eVarF;
    }

    public final String toString() {
        return this.f84707d;
    }
}
