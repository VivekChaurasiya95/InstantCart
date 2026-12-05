package com.swiggy.gandalf.widgets.v2;

import android.app.Activity;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class h {
    public static void A(String str, String str2) {
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g(str, str2));
    }

    public static void B(StringBuilder sb, int i2, String str, boolean z, String str2) {
        sb.append(i2);
        sb.append(str);
        sb.append(z);
        sb.append(str2);
    }

    public static void C(StringBuilder sb, boolean z, String str, int i2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void D(androidx.compose.ui.n nVar, float f2, androidx.compose.runtime.i0 i0Var, boolean z) {
        androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.g(nVar, f2));
        i0Var.s(z);
    }

    public static int a(Parcelable.Creator creator, Parcel parcel, ArrayList arrayList, int i2, int i3) {
        arrayList.add(creator.createFromParcel(parcel));
        return i2 + i3;
    }

    public static int b(TextStyleV2 textStyleV2, int i2, int i3) {
        return (textStyleV2.hashCode() + i2) * i3;
    }

    public static int c(in.swiggy.android.widget.griddishfirst.view.di.a aVar, int i2, int i3) {
        return (aVar.hashCode() + i2) * i3;
    }

    public static int d(Integer num, int i2, int i3) {
        return (num.hashCode() + i2) * i3;
    }

    public static int e(kotlinx.coroutines.flow.e0 e0Var, int i2, int i3) {
        return (e0Var.hashCode() + i2) * i3;
    }

    public static long f(androidx.compose.runtime.i0 i0Var, boolean z, in.swiggy.android.dls.compose.theme.w wVar, float f2, int i2) {
        i0Var.s(z);
        return androidx.compose.ui.graphics.a0.c(f2, wVar.B(), i2);
    }

    public static ViewPropertyAnimator g(ViewPropertyAnimator viewPropertyAnimator) {
        return viewPropertyAnimator.setInterpolator(new DecelerateInterpolator());
    }

    public static androidx.compose.foundation.layout.r1 h(androidx.compose.runtime.i0 i0Var, androidx.compose.ui.q qVar, Function2 function2, float f2, boolean z) {
        androidx.compose.runtime.j.r(i0Var, qVar, function2);
        return new androidx.compose.foundation.layout.r1(f2, z);
    }

    public static androidx.compose.ui.q i(float f2, androidx.compose.ui.q qVar, androidx.compose.runtime.i0 i0Var, int i2) {
        androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVar, androidx.compose.foundation.shape.g.b(f2));
        i0Var.j0(i2);
        return qVarA;
    }

    public static androidx.compose.ui.q j(androidx.compose.runtime.i0 i0Var, androidx.compose.ui.q qVar, float f2, float f3, int i2) {
        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
        return androidx.compose.foundation.layout.k.m(f2, f3, i2, qVar);
    }

    public static androidx.compose.ui.q k(androidx.compose.runtime.i0 i0Var, boolean z, in.swiggy.android.dls.compose.theme.d0 d0Var, androidx.compose.ui.n nVar, float f2) {
        i0Var.s(z);
        d0Var.getClass();
        return androidx.compose.foundation.layout.n2.g(nVar, f2);
    }

    public static androidx.compose.ui.q l(androidx.compose.ui.n nVar, float f2, androidx.compose.runtime.i0 i0Var, androidx.compose.ui.n nVar2, float f3) {
        androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.g(nVar, f2));
        return androidx.compose.foundation.layout.n2.e(nVar2, f3);
    }

    public static androidx.compose.ui.graphics.a0 m(long j2, androidx.compose.runtime.i0 i0Var, int i2) {
        androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(j2);
        i0Var.j0(i2);
        return a0Var;
    }

    public static Comparable n(float f2, androidx.compose.ui.unit.g gVar) {
        androidx.compose.ui.unit.g gVar2 = new androidx.compose.ui.unit.g(f2);
        return gVar.compareTo(gVar2) < 0 ? gVar2 : gVar;
    }

    public static Object o(String str, LinkedHashMap linkedHashMap, String str2) {
        kotlinx.serialization.json.d0 d0VarC = kotlinx.serialization.json.m.c(str);
        d0VarC.getClass();
        return linkedHashMap.put(str2, d0VarC);
    }

    public static String p(Activity activity, String str, int i2, StringBuilder sb) {
        sb.append(Settings.System.getInt(activity.getContentResolver(), str, i2));
        return sb.toString();
    }

    public static String q(StringBuilder sb, String str, String str2, List list, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(list);
        sb.append(str3);
        return sb.toString();
    }

    public static String r(LinkedHashMap linkedHashMap) {
        return new kotlinx.serialization.json.z(linkedHashMap).toString();
    }

    public static StringBuilder s(String str, String str2, String str3, TextColor textColor, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(textColor);
        sb.append(str4);
        return sb;
    }

    public static void t(androidx.compose.runtime.i0 i0Var, androidx.compose.runtime.i0 i0Var2, androidx.compose.runtime.i0 i0Var3) {
        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
        com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
        com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
    }

    public static void u(androidx.compose.runtime.i0 i0Var, boolean z, in.swiggy.android.dls.compose.theme.d0 d0Var, boolean z2) {
        i0Var.s(z);
        d0Var.getClass();
        i0Var.s(z2);
    }

    public static void v(androidx.compose.ui.n nVar, float f2, androidx.compose.runtime.i0 i0Var, boolean z) {
        androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.s(nVar, f2));
        i0Var.s(z);
    }

    public static void w(in.swiggy.android.widget.compose.kit.c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar) {
        c2Var.getClass();
        k0Var.getClass();
        yVar.getClass();
    }

    public static void x(String str, Header header, ArrayList arrayList) {
        arrayList.add(str + header);
    }

    public static void y(String str, ImageInfoLayoutCard.Accessibility accessibility, ArrayList arrayList) {
        arrayList.add(str + accessibility);
    }

    public static void z(String str, TextInfo textInfo, ArrayList arrayList) {
        arrayList.add(str + textInfo);
    }
}
