package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.res.Resources;
import androidx.compose.runtime.i0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.unit.o;
import com.google.android.gms.dynamite.f;
import com.google.android.gms.internal.gtm.zzuq;
import com.google.android.gms.internal.mlkit_common.zzay;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfa;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.type.Money;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.x;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static FieldDescriptor A(int i2, FieldDescriptor.Builder builder) {
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(i2);
        return builder.withProperty(zzfaVar.zzb()).build();
    }

    public static void B(int i2, FieldDescriptor.Builder builder) {
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(i2);
        builder.withProperty(zzfaVar.zzb()).build();
    }

    public static FieldDescriptor C(int i2, FieldDescriptor.Builder builder) {
        com.google.android.gms.internal.mlkit_vision_text_common.zzct zzctVar = new com.google.android.gms.internal.mlkit_vision_text_common.zzct();
        zzctVar.zza(i2);
        return builder.withProperty(zzctVar.zzb()).build();
    }

    public static void D(int i2, FieldDescriptor.Builder builder) {
        com.google.android.gms.internal.mlkit_vision_text_common.zzct zzctVar = new com.google.android.gms.internal.mlkit_vision_text_common.zzct();
        zzctVar.zza(i2);
        builder.withProperty(zzctVar.zzb()).build();
    }

    public static int a(int i2, int i3, int i4) {
        return zzgxx.zzD(i2) + i3 + i4;
    }

    public static long b(float f2, long j2, long j3) {
        return f.F0(j3, o.c(j2) / f2);
    }

    public static a0 c(long j2, i0 i0Var) {
        a0 a0Var = new a0(j2);
        i0Var.t0(a0Var);
        return a0Var;
    }

    public static FieldDescriptor d(int i2, FieldDescriptor.Builder builder) {
        zzay zzayVar = new zzay();
        zzayVar.zza(i2);
        return builder.withProperty(zzayVar.zzb()).build();
    }

    public static String e(IOException iOException, StringBuilder sb) {
        sb.append(iOException.getMessage());
        return sb.toString();
    }

    public static /* synthetic */ String f(String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        while (length > iCharCount) {
            int iCodePointBefore = Character.codePointBefore(str, length);
            if (!Character.isWhitespace(iCodePointBefore)) {
                break;
            }
            length -= Character.charCount(iCodePointBefore);
        }
        return str.substring(iCharCount, length);
    }

    public static String g(String str, String str2, String str3, boolean z, String str4) {
        return str + str2 + str3 + z + str4;
    }

    public static String h(StringBuilder sb, int i2, String str, String str2, String str3) {
        sb.append(i2);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static StringBuilder i(String str, String str2, int i2, String str3, boolean z) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder j(String str, String str2, String str3, float f2, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(f2);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder k(String str, String str2, String str3, List list, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(list);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static List l(int i2, Resources resources) {
        String[] stringArray = resources.getStringArray(i2);
        stringArray.getClass();
        return x.S(stringArray);
    }

    public static void m(int i2, FieldDescriptor.Builder builder) {
        zzay zzayVar = new zzay();
        zzayVar.zza(i2);
        builder.withProperty(zzayVar.zzb()).build();
    }

    public static void n(long j2, Activity activity, String str, String str2) throws JSONException {
        in.swiggy.android.dodineoutwidgets.di.a.e(System.currentTimeMillis() - j2, activity, str, str2);
    }

    public static void o(long j2, String str, ArrayList arrayList) {
        arrayList.add(str + j2);
    }

    public static void p(String str, float f2, ArrayList arrayList) {
        arrayList.add(str + f2);
    }

    public static void q(String str, Money money, ArrayList arrayList) {
        arrayList.add(str + money);
    }

    public static void r(String str, Analytics analytics, ArrayList arrayList) {
        arrayList.add(str + analytics);
    }

    public static void s(String str, FontName fontName, ArrayList arrayList) {
        arrayList.add(str + fontName);
    }

    public static void t(String str, ImageInfoLayoutCard.ItemStyle itemStyle, ArrayList arrayList) {
        arrayList.add(str + itemStyle);
    }

    public static void u(String str, StylizedText stylizedText, ArrayList arrayList) {
        arrayList.add(str + stylizedText);
    }

    public static void v(String str, String str2, ArrayList arrayList) {
        arrayList.add(str + str2);
    }

    public static void w(String str, ArrayList arrayList, List list) {
        arrayList.add(str + list);
    }

    public static void x(StringBuilder sb, float f2, String str, float f3, String str2) {
        sb.append(f2);
        sb.append(str);
        sb.append(f3);
        sb.append(str2);
    }

    public static void y(StringBuilder sb, List list, String str, List list2, String str2) {
        sb.append(list);
        sb.append(str);
        sb.append(list2);
        sb.append(str2);
    }

    public static int z(int i2, int i3, int i4) {
        return zzuq.zzD(i2) + i3 + i4;
    }
}
