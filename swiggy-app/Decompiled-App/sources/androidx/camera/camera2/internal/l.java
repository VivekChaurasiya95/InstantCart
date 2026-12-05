package androidx.camera.camera2.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class l implements androidx.concurrent.futures.k {
    public static KotlinNothingValueException A(String str) {
        androidx.compose.ui.internal.a.d(str);
        return new KotlinNothingValueException();
    }

    public static void B(int i2, int i3, String str, String str2, StringBuilder sb) {
        sb.append(i2);
        sb.append(str);
        sb.append(i3);
        sb.append(str2);
    }

    public static void C(long j2, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(j2);
        sb.append(str2);
    }

    public static float a(float f2, float f3, float f4, float f5) {
        return ((f2 - f3) / f4) + f5;
    }

    public static int b(int i2, int i3, int i4) {
        return (Integer.hashCode(i2) + i3) * i4;
    }

    public static int c(int i2, int i3, long j2) {
        return (Long.hashCode(j2) + i2) * i3;
    }

    public static int d(int i2, int i3, List list) {
        return (list.hashCode() + i2) * i3;
    }

    public static androidx.compose.foundation.interaction.l e(androidx.compose.runtime.i0 i0Var) {
        androidx.compose.foundation.interaction.l lVar = new androidx.compose.foundation.interaction.l();
        i0Var.t0(lVar);
        return lVar;
    }

    public static ClassCastException f(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static Object g(int i2, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i2);
    }

    public static Object h(int i2, List list) {
        return list.get(list.size() - i2);
    }

    public static String i(int i2, String str) {
        return str + i2;
    }

    public static String j(int i2, String str, String str2) {
        return str + i2 + str2;
    }

    public static String k(long j2, String str) {
        return str + j2;
    }

    public static String l(Class cls, String str, String str2) {
        return str + cls + str2;
    }

    public static String m(Object obj, String str, String str2) {
        return str + obj + str2;
    }

    public static String n(String str, float f2, String str2, float f3, String str3) {
        return str + f2 + str2 + f3 + str3;
    }

    public static String o(String str, String str2) {
        return str + str2;
    }

    public static String p(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String q(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String r(StringBuilder sb, int i2, String str) {
        sb.append(i2);
        sb.append(str);
        return sb.toString();
    }

    public static String s(StringBuilder sb, Object obj, char c2) {
        sb.append(obj);
        sb.append(c2);
        return sb.toString();
    }

    public static String t(StringBuilder sb, String str, char c2) {
        sb.append(str);
        sb.append(c2);
        return sb.toString();
    }

    public static String u(StringBuilder sb, String str, int i2) {
        sb.append(str);
        sb.append(i2);
        return sb.toString();
    }

    public static String v(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String w(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static String x(StringBuilder sb, boolean z, char c2) {
        sb.append(z);
        sb.append(c2);
        return sb.toString();
    }

    public static StringBuilder y(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static StringBuilder z(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }
}
