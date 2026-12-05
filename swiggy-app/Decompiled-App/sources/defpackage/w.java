package defpackage;

import androidx.compose.foundation.internal.a;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.ui.focus.r;
import androidx.work.impl.model.z;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class w {
    public static void A(int i2, i0 i0Var, int i3, Function2 function2) {
        i0Var.t0(Integer.valueOf(i2));
        i0Var.b(Integer.valueOf(i3), function2);
    }

    public static void B(int i2, f fVar, i0 i0Var, boolean z) {
        fVar.invoke(i0Var, Integer.valueOf(i2));
        i0Var.s(z);
    }

    public static void C(z zVar, long j2) {
        zVar.k().a();
        zVar.T(j2);
    }

    public static String D(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static int a(int i2, int i3, int i4, int i5) {
        return ((i2 - i3) / i4) + i5;
    }

    public static int b(int i2, int i3, String str) {
        return (str.hashCode() + i2) * i3;
    }

    public static int c(int i2, int i3, boolean z) {
        return (Boolean.hashCode(z) + i2) * i3;
    }

    public static r d(i0 i0Var) {
        r rVar = new r();
        i0Var.t0(rVar);
        return rVar;
    }

    public static String e(char c2, String str, String str2) {
        return str + str2 + c2;
    }

    public static String f(int i2, int i3, String str) {
        return str.substring(i3, str.length() - i2);
    }

    public static String g(int i2, int i3, String str, String str2) {
        return str + i2 + str2 + i3;
    }

    public static String h(long j2, String str, String str2) {
        return str + j2 + str2;
    }

    public static String i(long j2, String str, StringBuilder sb) {
        sb.append(j2);
        sb.append(str);
        return sb.toString();
    }

    public static String j(Object obj, String str) {
        return str + obj;
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static String l(String str, String str2, int i2, int i3, String str3) {
        return str + i2 + str2 + i3 + str3;
    }

    public static String m(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String n(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String o(StringBuilder sb, int i2, char c2) {
        sb.append(i2);
        sb.append(c2);
        return sb.toString();
    }

    public static String p(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String q(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder r(int i2, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i2);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder s(long j2, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j2);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder t(String str, float f2, String str2, float f3, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f2);
        sb.append(str2);
        sb.append(f3);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder u(String str, String str2, int i2, int i3, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(i3);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder v(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder w(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static KotlinNothingValueException x(String str) {
        a.b(str);
        return new KotlinNothingValueException();
    }

    public static NoWhenBranchMatchedException y(int i2, i0 i0Var, boolean z) {
        i0Var.j0(i2);
        i0Var.s(z);
        return new NoWhenBranchMatchedException();
    }

    public static Ref$ObjectRef z(Object obj) {
        l.b(obj);
        return new Ref$ObjectRef();
    }
}
