package com.airbnb.lottie.compose;

import android.net.NetworkRequest;
import android.os.Bundle;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.core.view.h2;
import androidx.work.NetworkType;
import com.google.android.gms.internal.mlkit_genai_prompt.zzno;
import com.google.firebase.encoders.FieldDescriptor;
import com.newrelic.agent.android.logging.AgentLog;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.compose.theme.w;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.flow.q0;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static void A(StringBuilder sb, boolean z, String str, boolean z2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
    }

    public static void B(boolean z, q0 q0Var, Object obj) {
        Boolean boolValueOf = Boolean.valueOf(z);
        q0Var.getClass();
        q0Var.l(obj, boolValueOf);
    }

    public static boolean C(IFeatureFlags iFeatureFlags, String str, boolean z) {
        iFeatureFlags.getClass();
        return com.facebook.appevents.j.O(iFeatureFlags.getValue(str), z);
    }

    public static long D(i0 i0Var, boolean z, w wVar, boolean z2) {
        i0Var.s(z);
        long jI = wVar.I();
        i0Var.s(z2);
        return jI;
    }

    public static long a(i0 i0Var, boolean z, w wVar, boolean z2) {
        i0Var.s(z);
        long jQ1 = wVar.Q1();
        i0Var.s(z2);
        return jQ1;
    }

    public static Bundle b(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    public static h1 c(boolean z, i0 i0Var) {
        h1 h1VarP = androidx.compose.runtime.t.p(Boolean.valueOf(z));
        i0Var.t0(h1VarP);
        return h1VarP;
    }

    public static androidx.core.graphics.c d(androidx.core.graphics.c cVar, h2 h2Var, int i2) {
        cVar.getClass();
        androidx.core.graphics.c cVarG = h2Var.g(i2);
        cVarG.getClass();
        return cVarG;
    }

    public static androidx.work.impl.utils.k e(NetworkType networkType, NetworkRequest networkRequest) {
        networkType.getClass();
        return new androidx.work.impl.utils.k(networkRequest);
    }

    public static FieldDescriptor.Builder f(int i2, FieldDescriptor.Builder builder, String str) {
        zzno zznoVar = new zzno();
        zznoVar.zza(i2);
        builder.withProperty(zznoVar.zzb()).build();
        return FieldDescriptor.builder(str);
    }

    public static FieldDescriptor g(int i2, FieldDescriptor.Builder builder) {
        zzno zznoVar = new zzno();
        zznoVar.zza(i2);
        return builder.withProperty(zznoVar.zzb()).build();
    }

    public static Boolean h(IFeatureFlags iFeatureFlags, String str, boolean z) {
        return Boolean.valueOf(com.facebook.appevents.j.O(iFeatureFlags.getValue(str), z));
    }

    public static Boolean i(String str, String str2, boolean z) {
        return Boolean.valueOf(com.facebook.appevents.j.O(str2, com.facebook.appevents.j.O(str, z)));
    }

    public static String j(float f2, String str) {
        return str + f2;
    }

    public static String k(int i2, String str, String str2, String str3, String str4) {
        return str + i2 + str2 + str3 + str4;
    }

    public static String l(String str, String str2) {
        return ((Object) str) + str2;
    }

    public static String m(String str, String str2, String str3) {
        return new Regex(str).replace(str2, str3);
    }

    public static String n(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String o(String str, String str2, boolean z) {
        return str + z + str2;
    }

    public static String p(StringBuilder sb, double d2, String str) {
        sb.append(d2);
        sb.append(str);
        return sb.toString();
    }

    public static String q(StringBuilder sb, String str, boolean z, String str2) {
        sb.append(str);
        sb.append(z);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder r(String str, String str2, String str3, boolean z, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(z);
        sb.append(str4);
        return sb;
    }

    public static HashMap s(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put(str, str2);
        map.put(str3, str4);
        return map;
    }

    public static LinkedHashMap t(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(str, str2);
        return linkedHashMap;
    }

    public static CoroutineContext u(kotlinx.coroutines.h1 h1Var, kotlinx.coroutines.h1 h1Var2) {
        b0 b0VarC = in.swiggy.android.commons.utils.f.c();
        h1Var.getClass();
        return kotlin.coroutines.g.c(h1Var2, b0VarC);
    }

    public static HttpUrl v(String str, HttpUrl.Companion companion) {
        return companion.parse(StringsKt.u0(str).toString());
    }

    public static void w(int i2, HashMap map, String str, int i3, String str2) {
        map.put(str, Integer.valueOf(i2));
        map.put(str2, Integer.valueOf(i3));
    }

    public static void x(Exception exc, String str, AgentLog agentLog) {
        agentLog.error(str.concat(String.valueOf(exc)));
    }

    public static void y(String str, String str2, String str3, AgentLog agentLog) {
        agentLog.debug(str + str2 + str3);
    }

    public static void z(StringBuilder sb, boolean z, String str, List list, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(list);
        sb.append(str2);
    }
}
