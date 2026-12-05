package androidx.compose.ui.node;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: loaded from: classes.dex */
public class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7903a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f7904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f7905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Serializable f7906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f7907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f7908g;

    public w1(androidx.recyclerview.widget.s0 s0Var) {
        this.f7903a = 1;
        this.f7904c = new androidx.constraintlayout.core.e(30);
        this.f7905d = new ArrayList();
        this.f7906e = new ArrayList();
        this.b = 0;
        this.f7907f = s0Var;
        this.f7908g = new androidx.appcompat.app.v(this, 10);
    }

    public static /* synthetic */ void q(w1 w1Var, String str, int i2, String str2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = w1Var.b;
        }
        if ((i3 & 4) != 0) {
            str2 = null;
        }
        w1Var.p(i2, str, str2);
        throw null;
    }

    public int A(int i2) {
        if (i2 < ((String) this.f7908g).length()) {
            return i2;
        }
        return -1;
    }

    public void B(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.recyclerview.widget.a aVar = (androidx.recyclerview.widget.a) arrayList.get(i2);
            aVar.f11373c = null;
            ((androidx.constraintlayout.core.e) this.f7904c).a(aVar);
        }
        arrayList.clear();
    }

    public int C() {
        char cCharAt;
        int i2 = this.b;
        if (i2 == -1) {
            return i2;
        }
        String str = (String) this.f7908g;
        while (i2 < str.length() && ((cCharAt = str.charAt(i2)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i2++;
        }
        this.b = i2;
        return i2;
    }

    public boolean D() {
        int iC = C();
        String str = (String) this.f7908g;
        if (iC >= str.length() || iC == -1 || str.charAt(iC) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public void E(char c2) {
        String str = (String) this.f7908g;
        int i2 = this.b;
        if (i2 > 0 && c2 == '\"') {
            try {
                this.b = i2 - 1;
                String strL = l();
                this.b = i2;
                if (Intrinsics.e(strL, "null")) {
                    p(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i2;
                throw th;
            }
        }
        String strM = kotlinx.serialization.json.internal.k.m(kotlinx.serialization.json.internal.k.c(c2));
        int i3 = this.b;
        int i4 = i3 > 0 ? i3 - 1 : i3;
        q(this, androidx.camera.camera2.internal.l.q("Expected ", strM, ", but had '", (i3 == str.length() || i4 < 0) ? "EOF" : String.valueOf(str.charAt(i4)), "' instead"), i4, null, 4);
        throw null;
    }

    public int F(int i2, int i3) {
        int i4;
        int i5;
        androidx.constraintlayout.core.e eVar = (androidx.constraintlayout.core.e) this.f7904c;
        ArrayList arrayList = (ArrayList) this.f7906e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            androidx.recyclerview.widget.a aVar = (androidx.recyclerview.widget.a) arrayList.get(size);
            int i6 = aVar.f11372a;
            int i7 = aVar.b;
            if (i6 == 8) {
                int i8 = aVar.f11374d;
                if (i7 < i8) {
                    i5 = i8;
                    i4 = i7;
                } else {
                    i4 = i8;
                    i5 = i7;
                }
                if (i2 < i4 || i2 > i5) {
                    if (i2 < i7) {
                        if (i3 == 1) {
                            aVar.b = i7 + 1;
                            aVar.f11374d = i8 + 1;
                        } else if (i3 == 2) {
                            aVar.b = i7 - 1;
                            aVar.f11374d = i8 - 1;
                        }
                    }
                } else if (i4 == i7) {
                    if (i3 == 1) {
                        aVar.f11374d = i8 + 1;
                    } else if (i3 == 2) {
                        aVar.f11374d = i8 - 1;
                    }
                    i2++;
                } else {
                    if (i3 == 1) {
                        aVar.b = i7 + 1;
                    } else if (i3 == 2) {
                        aVar.b = i7 - 1;
                    }
                    i2--;
                }
            } else if (i7 <= i2) {
                if (i6 == 1) {
                    i2 -= aVar.f11374d;
                } else if (i6 == 2) {
                    i2 += aVar.f11374d;
                }
            } else if (i3 == 1) {
                aVar.b = i7 + 1;
            } else if (i3 == 2) {
                aVar.b = i7 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            androidx.recyclerview.widget.a aVar2 = (androidx.recyclerview.widget.a) arrayList.get(size2);
            int i9 = aVar2.f11372a;
            int i10 = aVar2.f11374d;
            if (i9 == 8) {
                if (i10 == aVar2.b || i10 < 0) {
                    arrayList.remove(size2);
                    aVar2.f11373c = null;
                    eVar.a(aVar2);
                }
            } else if (i10 <= 0) {
                arrayList.remove(size2);
                aVar2.f11373c = null;
                eVar.a(aVar2);
            }
        }
        return i2;
    }

    public void G() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(com.facebook.k.a()).edit();
        Long l2 = (Long) this.f7904c;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l2 != null ? l2.longValue() : 0L);
        Long l3 = (Long) this.f7905d;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l3 != null ? l3.longValue() : 0L);
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.b);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", ((UUID) this.f7906e).toString());
        editorEdit.apply();
        androidx.room.v vVar = (androidx.room.v) this.f7908g;
        if (vVar != null) {
            vVar.a();
        }
    }

    public int a(int i2, CharSequence charSequence) {
        int i3 = i2 + 4;
        if (i3 < charSequence.length()) {
            ((StringBuilder) this.f7907f).append((char) (s(i2 + 3, charSequence) + (s(i2, charSequence) << 12) + (s(i2 + 1, charSequence) << 8) + (s(i2 + 2, charSequence) << 4)));
            return i3;
        }
        this.b = i2;
        if (i3 < charSequence.length()) {
            return a(this.b, charSequence);
        }
        q(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public boolean b() {
        int i2 = this.b;
        if (i2 == -1) {
            return false;
        }
        String str = (String) this.f7908g;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i2++;
        }
        this.b = i2;
        return false;
    }

    public boolean c(int i2) {
        ArrayList arrayList = (ArrayList) this.f7906e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            androidx.recyclerview.widget.a aVar = (androidx.recyclerview.widget.a) arrayList.get(i3);
            int i4 = aVar.f11372a;
            if (i4 != 8) {
                if (i4 == 1) {
                    int i5 = aVar.b;
                    int i6 = aVar.f11374d + i5;
                    while (i5 < i6) {
                        if (r(i5, i3 + 1) == i2) {
                            return true;
                        }
                        i5++;
                    }
                } else {
                    continue;
                }
            } else {
                if (r(aVar.f11374d, i3 + 1) == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public void d(int i2, String str) {
        String str2 = (String) this.f7908g;
        if (str2.length() - i2 < str.length()) {
            q(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (str.charAt(i3) != (str2.charAt(i2 + i3) | SafeJsonPrimitive.NULL_CHAR)) {
                q(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.b = str.length() + i2;
    }

    public String e() {
        String string;
        StringBuilder sb = (StringBuilder) this.f7907f;
        String str = (String) this.f7908g;
        h('\"');
        int i2 = this.b;
        int iQ = StringsKt.Q(str, '\"', i2, 4);
        if (iQ == -1) {
            l();
            int i3 = this.b;
            q(this, defpackage.w.D("Expected quotation mark '\"', but had '", (i3 == str.length() || i3 < 0) ? "EOF" : String.valueOf(str.charAt(i3)), "' instead"), i3, null, 4);
            throw null;
        }
        int i4 = i2;
        while (i4 < iQ) {
            if (str.charAt(i4) == '\\') {
                int iA = this.b;
                char cCharAt = str.charAt(i4);
                boolean z = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        sb.append((CharSequence) str, iA, i4);
                        int iA2 = A(i4 + 1);
                        if (iA2 == -1) {
                            q(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iA3 = iA2 + 1;
                        char cCharAt2 = str.charAt(iA2);
                        if (cCharAt2 == 'u') {
                            iA3 = a(iA3, str);
                        } else {
                            char c2 = cCharAt2 < 'u' ? kotlinx.serialization.json.internal.e.f88651a[cCharAt2] : (char) 0;
                            if (c2 == 0) {
                                q(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            sb.append(c2);
                        }
                        iA = A(iA3);
                        if (iA == -1) {
                            q(this, "Unexpected EOF", iA, null, 4);
                            throw null;
                        }
                    } else {
                        i4++;
                        if (i4 >= str.length()) {
                            sb.append((CharSequence) str, iA, i4);
                            iA = A(i4);
                            if (iA == -1) {
                                q(this, "Unexpected EOF", iA, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                        }
                        cCharAt = str.charAt(i4);
                    }
                    i4 = iA;
                    z = true;
                    cCharAt = str.charAt(i4);
                }
                if (z) {
                    sb.append((CharSequence) str, iA, i4);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    string = string2;
                } else {
                    string = str.subSequence(iA, i4).toString();
                }
                this.b = i4 + 1;
                return string;
            }
            i4++;
        }
        this.b = iQ + 1;
        return str.substring(i2, iQ);
    }

    public byte f() {
        String str = (String) this.f7908g;
        int i2 = this.b;
        while (i2 != -1 && i2 < str.length()) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i3;
                return kotlinx.serialization.json.internal.k.c(cCharAt);
            }
            i2 = i3;
        }
        this.b = str.length();
        return (byte) 10;
    }

    public byte g(byte b) {
        String str = (String) this.f7908g;
        byte bF = f();
        if (bF == b) {
            return bF;
        }
        String strM = kotlinx.serialization.json.internal.k.m(b);
        int i2 = this.b;
        int i3 = i2 > 0 ? i2 - 1 : i2;
        q(this, androidx.camera.camera2.internal.l.q("Expected ", strM, ", but had '", (i2 == str.length() || i3 < 0) ? "EOF" : String.valueOf(str.charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    public void h(char c2) {
        int i2 = this.b;
        if (i2 == -1) {
            E(c2);
            throw null;
        }
        String str = (String) this.f7908g;
        while (i2 < str.length()) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i3;
                if (cCharAt == c2) {
                    return;
                }
                E(c2);
                throw null;
            }
            i2 = i3;
        }
        this.b = -1;
        E(c2);
        throw null;
    }

    public long i() {
        boolean z;
        boolean z2;
        boolean z3;
        long j2;
        double dPow;
        int iA = A(C());
        String str = (String) this.f7908g;
        if (iA >= str.length() || iA == -1) {
            q(this, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iA) == '\"') {
            iA++;
            if (iA == str.length()) {
                q(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i2 = iA;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            if (i2 == str.length()) {
                z2 = z;
                z3 = z5;
                break;
            }
            char cCharAt = str.charAt(i2);
            if ((cCharAt != 'e' && cCharAt != 'E') || z5) {
                z2 = z;
                if (cCharAt == '-' && z5) {
                    if (i2 == iA) {
                        q(this, "Unexpected symbol '-' in numeric literal", i2, null, 4);
                        throw null;
                    }
                    i2++;
                    z = z2;
                    z4 = false;
                } else if (cCharAt != '+' || !z5) {
                    z3 = z5;
                    if (cCharAt != '-') {
                        if (kotlinx.serialization.json.internal.k.c(cCharAt) != 0) {
                            break;
                        }
                        int i3 = i2 + 1;
                        int i4 = cCharAt - '0';
                        if (i4 < 0 || i4 >= 10) {
                            q(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i2, null, 4);
                            throw null;
                        }
                        if (z3) {
                            j3 = (j3 * 10) + ((long) i4);
                        } else {
                            j4 = (j4 * 10) - ((long) i4);
                            if (j4 > 0) {
                                q(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        i2 = i3;
                        z = z2;
                        z5 = z3;
                    } else {
                        if (i2 != iA) {
                            q(this, "Unexpected symbol '-' in numeric literal", i2, null, 4);
                            throw null;
                        }
                        i2++;
                        z = z2;
                        z5 = z3;
                        z6 = true;
                    }
                } else {
                    if (i2 == iA) {
                        q(this, "Unexpected symbol '+' in numeric literal", i2, null, 4);
                        throw null;
                    }
                    i2++;
                    z = z2;
                    z4 = true;
                }
            } else {
                if (i2 == iA) {
                    q(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i2, null, 4);
                    throw null;
                }
                i2++;
                z4 = true;
                z5 = true;
            }
        }
        boolean z7 = i2 != iA;
        if (iA == i2 || (z6 && iA == i2 - 1)) {
            q(this, "Expected numeric literal", i2, null, 4);
            throw null;
        }
        if (z2) {
            if (!z7) {
                q(this, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(i2) != '\"') {
                q(this, "Expected closing quotation mark", i2, null, 4);
                throw null;
            }
            i2++;
        }
        this.b = i2;
        long j5 = j4;
        if (z3) {
            double d2 = j5;
            if (!z4) {
                dPow = Math.pow(10.0d, -j3);
            } else {
                if (!z4) {
                    androidx.work.impl.model.p.j();
                    return 0L;
                }
                dPow = Math.pow(10.0d, j3);
            }
            double d3 = d2 * dPow;
            if (d3 > 9.223372036854776E18d || d3 < -9.223372036854776E18d) {
                q(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d3) != d3) {
                q(this, "Can't convert " + d3 + " to Long", 0, null, 6);
                throw null;
            }
            j2 = (long) d3;
        } else {
            j2 = j5;
        }
        if (z6) {
            return j2;
        }
        if (j2 != Long.MIN_VALUE) {
            return -j2;
        }
        q(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public void j() {
        ArrayList arrayList = (ArrayList) this.f7906e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((androidx.recyclerview.widget.s0) this.f7907f).a((androidx.recyclerview.widget.a) arrayList.get(i2));
        }
        B(arrayList);
        this.b = 0;
    }

    public String k() {
        String str = (String) this.f7906e;
        if (str == null) {
            return e();
        }
        str.getClass();
        this.f7906e = null;
        return str;
    }

    public String l() {
        String string;
        StringBuilder sb = (StringBuilder) this.f7907f;
        String str = (String) this.f7908g;
        String str2 = (String) this.f7906e;
        if (str2 != null) {
            str2.getClass();
            this.f7906e = null;
            return str2;
        }
        int iC = C();
        if (iC >= str.length() || iC == -1) {
            q(this, "EOF", iC, null, 4);
            throw null;
        }
        byte bC = kotlinx.serialization.json.internal.k.c(str.charAt(iC));
        if (bC == 1) {
            return k();
        }
        if (bC != 0) {
            q(this, "Expected beginning of the string, but got " + str.charAt(iC), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (kotlinx.serialization.json.internal.k.c(str.charAt(iC)) == 0) {
            iC++;
            if (iC >= str.length()) {
                sb.append((CharSequence) str, this.b, iC);
                int iA = A(iC);
                if (iA == -1) {
                    this.b = iC;
                    sb.append((CharSequence) str, 0, 0);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    return string2;
                }
                iC = iA;
                z = true;
            }
        }
        int i2 = this.b;
        if (z) {
            sb.append((CharSequence) str, i2, iC);
            String string3 = sb.toString();
            sb.setLength(0);
            string = string3;
        } else {
            string = str.subSequence(i2, iC).toString();
        }
        this.b = iC;
        return string;
    }

    public void m() {
        androidx.recyclerview.widget.s0 s0Var = (androidx.recyclerview.widget.s0) this.f7907f;
        j();
        ArrayList arrayList = (ArrayList) this.f7905d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.recyclerview.widget.a aVar = (androidx.recyclerview.widget.a) arrayList.get(i2);
            int i3 = aVar.f11372a;
            if (i3 == 1) {
                s0Var.a(aVar);
                s0Var.c(aVar.b, aVar.f11374d);
            } else if (i3 == 2) {
                s0Var.a(aVar);
                int i4 = aVar.b;
                int i5 = aVar.f11374d;
                RecyclerView recyclerView = s0Var.f11549a;
                recyclerView.b0(i4, i5, true);
                recyclerView.A1 = true;
                recyclerView.p1.f11551c += i5;
            } else if (i3 == 4) {
                s0Var.a(aVar);
                s0Var.b(aVar.b, aVar.f11374d, aVar.f11373c);
            } else if (i3 == 8) {
                s0Var.a(aVar);
                s0Var.d(aVar.b, aVar.f11374d);
            }
        }
        B(arrayList);
        this.b = 0;
    }

    public void n(androidx.recyclerview.widget.a aVar) {
        int i2;
        androidx.constraintlayout.core.e eVar = (androidx.constraintlayout.core.e) this.f7904c;
        int i3 = aVar.f11372a;
        if (i3 == 1 || i3 == 8) {
            com.google.gson.internal.c.t("should not dispatch add or move for pre layout");
            return;
        }
        int iF = F(aVar.b, i3);
        int i4 = aVar.b;
        int i5 = aVar.f11372a;
        if (i5 == 2) {
            i2 = 0;
        } else {
            if (i5 != 4) {
                com.facebook.appevents.h.g(aVar, "op should be remove or update.");
                return;
            }
            i2 = 1;
        }
        int i6 = 1;
        for (int i7 = 1; i7 < aVar.f11374d; i7++) {
            int iF2 = F((i2 * i7) + aVar.b, aVar.f11372a);
            int i8 = aVar.f11372a;
            if (i8 == 2 ? iF2 != iF : !(i8 == 4 && iF2 == iF + 1)) {
                androidx.recyclerview.widget.a aVarU = u(aVar.f11373c, i8, iF, i6);
                o(aVarU, i4);
                aVarU.f11373c = null;
                eVar.a(aVarU);
                if (aVar.f11372a == 4) {
                    i4 += i6;
                }
                i6 = 1;
                iF = iF2;
            } else {
                i6++;
            }
        }
        Object obj = aVar.f11373c;
        aVar.f11373c = null;
        eVar.a(aVar);
        if (i6 > 0) {
            androidx.recyclerview.widget.a aVarU2 = u(obj, aVar.f11372a, iF, i6);
            o(aVarU2, i4);
            aVarU2.f11373c = null;
            eVar.a(aVarU2);
        }
    }

    public void o(androidx.recyclerview.widget.a aVar, int i2) {
        androidx.recyclerview.widget.s0 s0Var = (androidx.recyclerview.widget.s0) this.f7907f;
        s0Var.a(aVar);
        int i3 = aVar.f11372a;
        if (i3 != 2) {
            if (i3 == 4) {
                s0Var.b(i2, aVar.f11374d, aVar.f11373c);
                return;
            } else {
                com.google.gson.internal.c.t("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i4 = aVar.f11374d;
        RecyclerView recyclerView = s0Var.f11549a;
        recyclerView.b0(i2, i4, true);
        recyclerView.A1 = true;
        recyclerView.p1.f11551c += i4;
    }

    public void p(int i2, String str, String str2) {
        String strD = ((com.google.android.gms.cloudmessaging.l) this.f7905d).d();
        String str3 = (String) this.f7908g;
        str3.getClass();
        throw new JsonDecodingException(kotlin.jvm.internal.m.o(i2, str, strD, str2, ((kotlinx.serialization.json.i) this.f7904c).f88630i ? kotlin.jvm.internal.m.L(i2, str3).toString() : null));
    }

    public int r(int i2, int i3) {
        ArrayList arrayList = (ArrayList) this.f7906e;
        int size = arrayList.size();
        while (i3 < size) {
            androidx.recyclerview.widget.a aVar = (androidx.recyclerview.widget.a) arrayList.get(i3);
            int i4 = aVar.f11372a;
            int i5 = aVar.b;
            if (i4 == 8) {
                if (i5 == i2) {
                    i2 = aVar.f11374d;
                } else {
                    if (i5 < i2) {
                        i2--;
                    }
                    if (aVar.f11374d <= i2) {
                        i2++;
                    }
                }
            } else if (i5 > i2) {
                continue;
            } else if (i4 == 2) {
                int i6 = aVar.f11374d;
                if (i2 < i5 + i6) {
                    return -1;
                }
                i2 -= i6;
            } else if (i4 == 1) {
                i2 += aVar.f11374d;
            }
            i3++;
        }
        return i2;
    }

    public int s(int i2, CharSequence charSequence) {
        char cCharAt = charSequence.charAt(i2);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        q(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public boolean t() {
        return ((ArrayList) this.f7905d).size() > 0;
    }

    public String toString() {
        switch (this.f7903a) {
            case 3:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.f7908g);
                sb.append("', currentPosition=");
                return defpackage.w.o(sb, this.b, ')');
            default:
                return super.toString();
        }
    }

    public androidx.recyclerview.widget.a u(Object obj, int i2, int i3, int i4) {
        androidx.recyclerview.widget.a aVar = (androidx.recyclerview.widget.a) ((androidx.constraintlayout.core.e) this.f7904c).acquire();
        if (aVar == null) {
            return new androidx.recyclerview.widget.a(obj, i2, i3, i4);
        }
        aVar.f11372a = i2;
        aVar.b = i3;
        aVar.f11374d = i4;
        aVar.f11373c = obj;
        return aVar;
    }

    public String v(String str) {
        str.getClass();
        int i2 = this.b;
        try {
            if (f() == 6 && Intrinsics.e(x(), str)) {
                this.f7906e = null;
                if (f() == 5) {
                    return x();
                }
            }
            return null;
        } finally {
            this.b = i2;
            this.f7906e = null;
        }
    }

    public byte w() {
        String str = (String) this.f7908g;
        int i2 = this.b;
        while (true) {
            int iA = A(i2);
            if (iA == -1) {
                this.b = iA;
                return (byte) 10;
            }
            char cCharAt = str.charAt(iA);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.b = iA;
                return kotlinx.serialization.json.internal.k.c(cCharAt);
            }
            i2 = iA + 1;
        }
    }

    public String x() {
        if (w() != 1) {
            return null;
        }
        String strK = k();
        this.f7906e = strK;
        return strK;
    }

    public void y(androidx.recyclerview.widget.a aVar) {
        androidx.recyclerview.widget.s0 s0Var = (androidx.recyclerview.widget.s0) this.f7907f;
        ((ArrayList) this.f7906e).add(aVar);
        int i2 = aVar.f11372a;
        if (i2 == 1) {
            s0Var.c(aVar.b, aVar.f11374d);
            return;
        }
        if (i2 == 2) {
            int i3 = aVar.b;
            int i4 = aVar.f11374d;
            RecyclerView recyclerView = s0Var.f11549a;
            recyclerView.b0(i3, i4, false);
            recyclerView.A1 = true;
            return;
        }
        if (i2 == 4) {
            s0Var.b(aVar.b, aVar.f11374d, aVar.f11373c);
        } else if (i2 == 8) {
            s0Var.d(aVar.b, aVar.f11374d);
        } else {
            com.facebook.appevents.h.g(aVar, "Unknown update op type for ");
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018c  */
    /* JADX WARN: Code duplicated, block: B:103:0x019a  */
    /* JADX WARN: Code duplicated, block: B:104:0x019e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0219  */
    /* JADX WARN: Code duplicated, block: B:165:0x028a  */
    /* JADX WARN: Code duplicated, block: B:199:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:75:0x0134  */
    /* JADX WARN: Code duplicated, block: B:76:0x0136  */
    /* JADX WARN: Code duplicated, block: B:78:0x013c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0147  */
    /* JADX WARN: Code duplicated, block: B:84:0x0152  */
    /* JADX WARN: Code duplicated, block: B:87:0x015d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0163  */
    /* JADX WARN: Code duplicated, block: B:89:0x0165  */
    /* JADX WARN: Code duplicated, block: B:91:0x016b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0176  */
    /* JADX WARN: Code duplicated, block: B:97:0x0181  */
    public void z() {
        int i2;
        int i3;
        int i4;
        boolean z;
        byte b;
        androidx.recyclerview.widget.a aVarU;
        int i5;
        int i6;
        int i7;
        androidx.recyclerview.widget.a aVarU2;
        boolean z2;
        boolean z3;
        Object obj;
        androidx.recyclerview.widget.a aVar;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.constraintlayout.core.e eVar = (androidx.constraintlayout.core.e) this.f7904c;
        androidx.recyclerview.widget.s0 s0Var = (androidx.recyclerview.widget.s0) this.f7907f;
        androidx.appcompat.app.v vVar = (androidx.appcompat.app.v) this.f7908g;
        ArrayList arrayList = (ArrayList) this.f7905d;
        vVar.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                i2 = 8;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((androidx.recyclerview.widget.a) arrayList.get(size)).f11372a != 8) {
                    z4 = true;
                } else if (z4) {
                    break;
                }
                size--;
            }
            i3 = 2;
            if (size == -1) {
                break;
            }
            int i16 = size + 1;
            w1 w1Var = (w1) vVar.b;
            androidx.constraintlayout.core.e eVar2 = (androidx.constraintlayout.core.e) w1Var.f7904c;
            androidx.recyclerview.widget.a aVar2 = (androidx.recyclerview.widget.a) arrayList.get(size);
            androidx.recyclerview.widget.a aVar3 = (androidx.recyclerview.widget.a) arrayList.get(i16);
            int i17 = aVar3.f11372a;
            if (i17 == 1) {
                int i18 = aVar2.f11374d;
                int i19 = aVar3.b;
                int i20 = i18 < i19 ? -1 : 0;
                int i21 = aVar2.b;
                if (i21 < i19) {
                    i20++;
                }
                if (i19 <= i21) {
                    aVar2.b = i21 + aVar3.f11374d;
                }
                int i22 = aVar3.b;
                if (i22 <= i18) {
                    aVar2.f11374d = i18 + aVar3.f11374d;
                }
                aVar3.b = i22 + i20;
                arrayList.set(size, aVar3);
                arrayList.set(i16, aVar2);
            } else if (i17 == 2) {
                int i23 = aVar2.b;
                int i24 = aVar2.f11374d;
                int i25 = aVar3.b;
                if (i23 < i24) {
                    if (i25 == i23 && aVar3.f11374d == i24 - i23) {
                        z2 = false;
                        z3 = true;
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                } else if (i25 == i24 + 1 && aVar3.f11374d == i23 - i24) {
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                if (i24 < i25) {
                    aVar3.b = i25 - 1;
                } else {
                    int i26 = aVar3.f11374d;
                    if (i24 < i25 + i26) {
                        aVar3.f11374d = i26 - 1;
                        aVar2.f11372a = 2;
                        aVar2.f11374d = 1;
                        if (aVar3.f11374d == 0) {
                            arrayList.remove(i16);
                            aVar3.f11373c = null;
                            eVar2.a(aVar3);
                        }
                    }
                }
                int i27 = aVar2.b;
                int i28 = aVar3.b;
                if (i27 <= i28) {
                    aVar3.b = i28 + 1;
                } else {
                    int i29 = i28 + aVar3.f11374d;
                    if (i27 < i29) {
                        obj = null;
                        androidx.recyclerview.widget.a aVarU3 = w1Var.u(null, 2, i27 + 1, i29 - i27);
                        aVar3.f11374d = aVar2.b - aVar3.b;
                        aVar = aVarU3;
                    }
                    if (z3) {
                        arrayList.set(size, aVar3);
                        arrayList.remove(i16);
                        aVar2.f11373c = obj;
                        eVar2.a(aVar2);
                    } else {
                        if (z2) {
                            if (aVar != null) {
                                i14 = aVar2.b;
                                if (i14 > aVar.b) {
                                    aVar2.b = i14 - aVar.f11374d;
                                }
                                i15 = aVar2.f11374d;
                                if (i15 > aVar.b) {
                                    aVar2.f11374d = i15 - aVar.f11374d;
                                }
                            }
                            i12 = aVar2.b;
                            if (i12 > aVar3.b) {
                                aVar2.b = i12 - aVar3.f11374d;
                            }
                            i13 = aVar2.f11374d;
                            if (i13 > aVar3.b) {
                                aVar2.f11374d = i13 - aVar3.f11374d;
                            }
                        } else {
                            if (aVar != null) {
                                i10 = aVar2.b;
                                if (i10 >= aVar.b) {
                                    aVar2.b = i10 - aVar.f11374d;
                                }
                                i11 = aVar2.f11374d;
                                if (i11 >= aVar.b) {
                                    aVar2.f11374d = i11 - aVar.f11374d;
                                }
                            }
                            i8 = aVar2.b;
                            if (i8 >= aVar3.b) {
                                aVar2.b = i8 - aVar3.f11374d;
                            }
                            i9 = aVar2.f11374d;
                            if (i9 >= aVar3.b) {
                                aVar2.f11374d = i9 - aVar3.f11374d;
                            }
                        }
                        arrayList.set(size, aVar3);
                        if (aVar2.b != aVar2.f11374d) {
                            arrayList.set(i16, aVar2);
                        } else {
                            arrayList.remove(i16);
                        }
                        if (aVar != null) {
                            arrayList.add(size, aVar);
                        }
                    }
                }
                obj = null;
                aVar = null;
                if (z3) {
                    arrayList.set(size, aVar3);
                    arrayList.remove(i16);
                    aVar2.f11373c = obj;
                    eVar2.a(aVar2);
                } else {
                    if (z2) {
                        if (aVar != null) {
                            i14 = aVar2.b;
                            if (i14 > aVar.b) {
                                aVar2.b = i14 - aVar.f11374d;
                            }
                            i15 = aVar2.f11374d;
                            if (i15 > aVar.b) {
                                aVar2.f11374d = i15 - aVar.f11374d;
                            }
                        }
                        i12 = aVar2.b;
                        if (i12 > aVar3.b) {
                            aVar2.b = i12 - aVar3.f11374d;
                        }
                        i13 = aVar2.f11374d;
                        if (i13 > aVar3.b) {
                            aVar2.f11374d = i13 - aVar3.f11374d;
                        }
                    } else {
                        if (aVar != null) {
                            i10 = aVar2.b;
                            if (i10 >= aVar.b) {
                                aVar2.b = i10 - aVar.f11374d;
                            }
                            i11 = aVar2.f11374d;
                            if (i11 >= aVar.b) {
                                aVar2.f11374d = i11 - aVar.f11374d;
                            }
                        }
                        i8 = aVar2.b;
                        if (i8 >= aVar3.b) {
                            aVar2.b = i8 - aVar3.f11374d;
                        }
                        i9 = aVar2.f11374d;
                        if (i9 >= aVar3.b) {
                            aVar2.f11374d = i9 - aVar3.f11374d;
                        }
                    }
                    arrayList.set(size, aVar3);
                    if (aVar2.b != aVar2.f11374d) {
                        arrayList.set(i16, aVar2);
                    } else {
                        arrayList.remove(i16);
                    }
                    if (aVar != null) {
                        arrayList.add(size, aVar);
                    }
                }
            } else if (i17 == 4) {
                int i30 = aVar2.f11374d;
                int i31 = aVar3.b;
                if (i30 < i31) {
                    aVar3.b = i31 - 1;
                } else {
                    int i32 = aVar3.f11374d;
                    if (i30 < i31 + i32) {
                        aVar3.f11374d = i32 - 1;
                        aVarU = w1Var.u(aVar3.f11373c, 4, aVar2.b, 1);
                    }
                    i5 = aVar2.b;
                    i6 = aVar3.b;
                    if (i5 <= i6) {
                        aVar3.b = i6 + 1;
                    } else {
                        i7 = i6 + aVar3.f11374d;
                        if (i5 < i7) {
                            int i33 = i7 - i5;
                            aVarU2 = w1Var.u(aVar3.f11373c, 4, i5 + 1, i33);
                            aVar3.f11374d -= i33;
                        }
                        arrayList.set(i16, aVar2);
                        if (aVar3.f11374d > 0) {
                            arrayList.set(size, aVar3);
                        } else {
                            arrayList.remove(size);
                            aVar3.f11373c = null;
                            eVar2.a(aVar3);
                        }
                        if (aVarU != null) {
                            arrayList.add(size, aVarU);
                        }
                        if (aVarU2 != null) {
                            arrayList.add(size, aVarU2);
                        }
                    }
                    aVarU2 = null;
                    arrayList.set(i16, aVar2);
                    if (aVar3.f11374d > 0) {
                        arrayList.set(size, aVar3);
                    } else {
                        arrayList.remove(size);
                        aVar3.f11373c = null;
                        eVar2.a(aVar3);
                    }
                    if (aVarU != null) {
                        arrayList.add(size, aVarU);
                    }
                    if (aVarU2 != null) {
                        arrayList.add(size, aVarU2);
                    }
                }
                aVarU = null;
                i5 = aVar2.b;
                i6 = aVar3.b;
                if (i5 <= i6) {
                    aVar3.b = i6 + 1;
                } else {
                    i7 = i6 + aVar3.f11374d;
                    if (i5 < i7) {
                        int i34 = i7 - i5;
                        aVarU2 = w1Var.u(aVar3.f11373c, 4, i5 + 1, i34);
                        aVar3.f11374d -= i34;
                    }
                    arrayList.set(i16, aVar2);
                    if (aVar3.f11374d > 0) {
                        arrayList.set(size, aVar3);
                    } else {
                        arrayList.remove(size);
                        aVar3.f11373c = null;
                        eVar2.a(aVar3);
                    }
                    if (aVarU != null) {
                        arrayList.add(size, aVarU);
                    }
                    if (aVarU2 != null) {
                        arrayList.add(size, aVarU2);
                    }
                }
                aVarU2 = null;
                arrayList.set(i16, aVar2);
                if (aVar3.f11374d > 0) {
                    arrayList.set(size, aVar3);
                } else {
                    arrayList.remove(size);
                    aVar3.f11373c = null;
                    eVar2.a(aVar3);
                }
                if (aVarU != null) {
                    arrayList.add(size, aVarU);
                }
                if (aVarU2 != null) {
                    arrayList.add(size, aVarU2);
                }
            }
        }
        int size2 = arrayList.size();
        int i35 = 0;
        while (i35 < size2) {
            androidx.recyclerview.widget.a aVarU4 = (androidx.recyclerview.widget.a) arrayList.get(i35);
            int i36 = aVarU4.f11372a;
            if (i36 == 1) {
                i4 = i3;
                y(aVarU4);
            } else if (i36 == i3) {
                int i37 = aVarU4.b;
                int i38 = aVarU4.f11374d + i37;
                int i39 = i37;
                int i40 = 0;
                byte b2 = -1;
                while (i39 < i38) {
                    RecyclerView recyclerView = s0Var.f11549a;
                    androidx.recyclerview.widget.w1 w1VarM = recyclerView.M(i39, true);
                    if (w1VarM == null) {
                        w1VarM = null;
                    } else {
                        if (((ArrayList) recyclerView.f11351f.f12686d).contains(w1VarM.f11577a)) {
                            w1VarM = null;
                        }
                    }
                    if (w1VarM != null || c(i39)) {
                        if (b2 == 0) {
                            n(u(null, 2, i37, i40));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 1;
                    } else {
                        if (b2 == 1) {
                            y(u(null, 2, i37, i40));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 0;
                    }
                    if (z) {
                        i39 -= i40;
                        i38 -= i40;
                        i40 = 1;
                    } else {
                        i40++;
                    }
                    i39++;
                    b2 = b;
                }
                if (i40 != aVarU4.f11374d) {
                    aVarU4.f11373c = null;
                    eVar.a(aVarU4);
                    i4 = 2;
                    aVarU4 = u(null, 2, i37, i40);
                } else {
                    i4 = 2;
                }
                if (b2 == 0) {
                    n(aVarU4);
                } else {
                    y(aVarU4);
                }
            } else if (i36 != 4) {
                if (i36 == i2) {
                    y(aVarU4);
                }
                i4 = i3;
            } else {
                int i41 = aVarU4.b;
                int i42 = aVarU4.f11374d + i41;
                int i43 = i41;
                int i44 = 0;
                byte b3 = -1;
                while (i41 < i42) {
                    RecyclerView recyclerView2 = s0Var.f11549a;
                    androidx.recyclerview.widget.w1 w1VarM2 = recyclerView2.M(i41, true);
                    if (w1VarM2 == null) {
                        w1VarM2 = null;
                    } else {
                        if (((ArrayList) recyclerView2.f11351f.f12686d).contains(w1VarM2.f11577a)) {
                            w1VarM2 = null;
                        }
                    }
                    if (w1VarM2 != null || c(i41)) {
                        if (b3 == 0) {
                            n(u(aVarU4.f11373c, 4, i43, i44));
                            i43 = i41;
                            i44 = 0;
                        }
                        b3 = 1;
                    } else {
                        if (b3 == 1) {
                            y(u(aVarU4.f11373c, 4, i43, i44));
                            i43 = i41;
                            i44 = 0;
                        }
                        b3 = 0;
                    }
                    i44++;
                    i41++;
                }
                if (i44 != aVarU4.f11374d) {
                    Object obj2 = aVarU4.f11373c;
                    aVarU4.f11373c = null;
                    eVar.a(aVarU4);
                    aVarU4 = u(obj2, 4, i43, i44);
                }
                if (b3 == 0) {
                    n(aVarU4);
                } else {
                    y(aVarU4);
                }
                i4 = 2;
            }
            i35++;
            i3 = i4;
            i2 = 8;
        }
        arrayList.clear();
    }

    public w1(Long l2, Long l3) {
        this.f7903a = 2;
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.f7904c = l2;
        this.f7905d = l3;
        this.f7906e = uuidRandomUUID;
    }

    public w1(String str, kotlinx.serialization.json.i iVar) {
        this.f7903a = 3;
        str.getClass();
        this.f7904c = iVar;
        this.f7905d = new com.google.android.gms.cloudmessaging.l(iVar);
        this.f7907f = new StringBuilder();
        this.f7908g = str;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [byte[], java.io.Serializable] */
    public w1() {
        this.f7903a = 0;
        this.f7904c = new androidx.compose.ui.layout.t[32];
        this.f7905d = new float[32];
        this.f7906e = new byte[32];
        androidx.collection.q0 q0Var = androidx.collection.x0.f2207a;
        this.f7907f = new androidx.collection.q0();
        this.f7908g = new androidx.collection.q0();
    }
}
