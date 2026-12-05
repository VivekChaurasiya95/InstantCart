package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.SharedPreferences;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.z2;
import androidx.databinding.ObservableField;
import com.google.firebase.encoders.FieldDescriptor;
import com.newrelic.agent.android.logging.AgentLog;
import dagger.internal.e;
import in.swiggy.android.commoninterfaces.d;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.dagger.l3;
import in.swiggy.android.dagger.m3;
import in.swiggy.android.dagger.v1;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.mvvm.services.k;
import java.util.HashMap;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.r;
import kotlinx.coroutines.b0;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static e a(w1 w1Var, int i2) {
        return dagger.internal.b.b(new v1(w1Var, i2));
    }

    public static e b(w1 w1Var, m3 m3Var, int i2) {
        return dagger.internal.b.b(new l3(w1Var, m3Var, i2, 0));
    }

    public static Integer c(int i2, Integer num, String str, String str2, HashMap map) {
        map.put(num, str);
        Integer numValueOf = Integer.valueOf(i2);
        map.put(numValueOf, str2);
        return numValueOf;
    }

    public static Integer d(Number number, SharedPreferences sharedPreferences, String str) {
        return Integer.valueOf(sharedPreferences.getInt(str, number.intValue()));
    }

    public static Object e(i0 i0Var, boolean z, d0 d0Var, int i2, z2 z2Var) {
        i0Var.s(z);
        d0Var.getClass();
        i0Var.j0(i2);
        return i0Var.k(z2Var);
    }

    public static Object f(Retrofit retrofit, Class cls) {
        retrofit.getClass();
        Object objCreate = retrofit.create(cls);
        objCreate.getClass();
        return objCreate;
    }

    public static String g(StringBuilder sb, String str) {
        return str + ((Object) sb);
    }

    public static StringBuilder h(String str, String str2, String str3, boolean z, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static CoroutineContext i(b0 b0Var) {
        return b0Var.plus(f.b().R0());
    }

    public static MutablePropertyReference1Impl j(r rVar, Class cls, String str, String str2, int i2) {
        rVar.getClass();
        return new MutablePropertyReference1Impl(cls, str, str2, i2);
    }

    public static Retrofit k(d dVar, Retrofit.Builder builder, String str) {
        dVar.getClass();
        builder.baseUrl(str);
        Retrofit retrofitBuild = builder.build();
        retrofitBuild.getClass();
        return retrofitBuild;
    }

    public static void l(int i2, FieldDescriptor.Builder builder) {
        zzno zznoVar = new zzno();
        zznoVar.zza(i2);
        builder.withProperty(zznoVar.zzb()).build();
    }

    public static void m(i0 i0Var, i0 i0Var2) {
        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
        com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
    }

    public static void n(k kVar, int i2, ObservableField observableField) {
        observableField.f(Integer.valueOf(kVar.n(i2)));
    }

    public static void o(String str, String str2, String str3, AgentLog agentLog) {
        agentLog.error(str + str2 + str3);
    }

    public static void p(StringBuilder sb, String str, double d2, String str2) {
        sb.append(str);
        sb.append(d2);
        sb.append(str2);
    }

    public static CoroutineContext q(b0 b0Var) {
        return b0Var.plus(f.b().w2());
    }
}
