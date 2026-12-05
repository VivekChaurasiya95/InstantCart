package com.appsflyer.internal;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import com.google.android.gms.internal.mlkit_common.zzav;
import com.google.android.gms.internal.mlkit_common.zzay;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfa;
import com.google.android.gms.internal.mlkit_vision_common.zzae;
import com.google.android.gms.internal.mlkit_vision_text_common.zzct;
import com.google.firebase.encoders.FieldDescriptor;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.collections.x;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class k {
    public static void A(StringBuilder sb, Boolean bool, String str, String str2, String str3) {
        sb.append(bool);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void B(StringBuilder sb, String str, String str2, Boolean bool, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(bool);
        sb.append(str3);
    }

    public static FieldDescriptor.Builder C(int i2, FieldDescriptor.Builder builder, String str) {
        zzfa zzfaVar = new zzfa();
        zzfaVar.zza(i2);
        builder.withProperty(zzfaVar.zzb()).build();
        return FieldDescriptor.builder(str);
    }

    public static FieldDescriptor.Builder D(int i2, FieldDescriptor.Builder builder, String str) {
        zzct zzctVar = new zzct();
        zzctVar.zza(i2);
        builder.withProperty(zzctVar.zzb()).build();
        return FieldDescriptor.builder(str);
    }

    public static int a(int i2, int i3, int i4) {
        int i5 = i2 / i3;
        return i5 + i5 + i4;
    }

    public static int b(int i2, String str) {
        return String.valueOf(str).length() + i2;
    }

    public static int c(e5 e5Var, int i2, int i3) {
        return (e5Var.hashCode() + i2) * i3;
    }

    public static FieldDescriptor.Builder d(int i2, FieldDescriptor.Builder builder, String str) {
        zzay zzayVar = new zzay();
        zzayVar.zza(i2);
        builder.withProperty(zzayVar.zzb()).build();
        return FieldDescriptor.builder(str);
    }

    public static FieldDescriptor e(int i2, FieldDescriptor.Builder builder) {
        zzae zzaeVar = new zzae();
        zzaeVar.zza(i2);
        return builder.withProperty(zzaeVar.zzb()).build();
    }

    public static Object f(ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        return animatedValue;
    }

    public static String g(int i2, Resources resources) {
        String string = resources.getString(i2);
        string.getClass();
        return StringsKt.u0(string).toString();
    }

    public static String h(String str, String str2, String str3, boolean z, String str4) {
        return str + z + str2 + str3 + str4;
    }

    public static String i(String str, String str2, ArrayList arrayList) {
        return str + arrayList + str2;
    }

    public static String j(StringBuilder sb, Boolean bool, String str) {
        sb.append(bool);
        sb.append(str);
        return sb.toString();
    }

    public static String k(StringBuilder sb, boolean z, String str, boolean z2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder l(String str, String str2, double d2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(d2);
        return sb;
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, Integer num) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(num);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder n(List list, List list2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(list);
        sb.append(str2);
        sb.append(list2);
        sb.append(str3);
        return sb;
    }

    public static Set o(int i2, Resources resources) {
        String[] stringArray = resources.getStringArray(i2);
        stringArray.getClass();
        return x.U(stringArray);
    }

    public static JSONObject p(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, str2);
        return jSONObject;
    }

    public static void q(int i2, String str, ArrayList arrayList) {
        arrayList.add(str + i2);
    }

    public static void r(long j2, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(j2);
    }

    public static /* synthetic */ void s(zzav zzavVar) {
        boolean zIsTerminated;
        if (zzavVar == ForkJoinPool.commonPool() || (zIsTerminated = zzavVar.isTerminated())) {
            return;
        }
        zzavVar.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = zzavVar.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    zzavVar.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void t(String str, double d2, ArrayList arrayList) {
        arrayList.add(str + d2);
    }

    public static void u(String str, Cta cta, ArrayList arrayList) {
        arrayList.add(str + cta);
    }

    public static void v(String str, FrequencyCapping frequencyCapping, ArrayList arrayList) {
        arrayList.add(str + frequencyCapping);
    }

    public static void w(String str, LinearGradient linearGradient, ArrayList arrayList) {
        arrayList.add(str + linearGradient);
    }

    public static void x(String str, String str2, String str3, ArrayList arrayList) {
        arrayList.add(str + str2 + str3);
    }

    public static void y(String str, ArrayList arrayList, boolean z) {
        arrayList.add(str + z);
    }

    public static void z(StringBuilder sb, float f2, String str, boolean z, String str2) {
        sb.append(f2);
        sb.append(str);
        sb.append(z);
        sb.append(str2);
    }
}
