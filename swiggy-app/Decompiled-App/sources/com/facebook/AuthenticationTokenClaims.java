package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/AuthenticationTokenClaims;", "Landroid/os/Parcelable;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class AuthenticationTokenClaims implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AuthenticationTokenClaims> CREATOR = new androidx.databinding.r(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15895a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f15899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f15900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f15901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f15902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f15903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f15904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f15905l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f15906m;
    public final Set n;
    public final String o;
    public final Map p;
    public final Map q;
    public final Map r;
    public final String s;
    public final String t;

    public AuthenticationTokenClaims(Parcel parcel) {
        String string = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string, "jti");
        this.f15895a = string;
        String string2 = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string2, "iss");
        this.b = string2;
        String string3 = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string3, "aud");
        this.f15896c = string3;
        String string4 = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string4, "nonce");
        this.f15897d = string4;
        this.f15898e = parcel.readLong();
        this.f15899f = parcel.readLong();
        String string5 = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string5, "sub");
        this.f15900g = string5;
        this.f15901h = parcel.readString();
        this.f15902i = parcel.readString();
        this.f15903j = parcel.readString();
        this.f15904k = parcel.readString();
        this.f15905l = parcel.readString();
        this.f15906m = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        this.n = arrayListCreateStringArrayList != null ? Collections.unmodifiableSet(new HashSet(arrayListCreateStringArrayList)) : null;
        this.o = parcel.readString();
        HashMap hashMap = parcel.readHashMap(kotlin.jvm.internal.l.f87442a.getClass().getClassLoader());
        hashMap = hashMap == null ? null : hashMap;
        this.p = hashMap != null ? Collections.unmodifiableMap(hashMap) : null;
        HashMap hashMap2 = parcel.readHashMap(kotlin.jvm.internal.t.f87459a.getClass().getClassLoader());
        hashMap2 = hashMap2 == null ? null : hashMap2;
        this.q = hashMap2 != null ? Collections.unmodifiableMap(hashMap2) : null;
        HashMap hashMap3 = parcel.readHashMap(kotlin.jvm.internal.t.class.getClassLoader());
        hashMap3 = hashMap3 == null ? null : hashMap3;
        this.r = hashMap3 != null ? Collections.unmodifiableMap(hashMap3) : null;
        this.s = parcel.readString();
        this.t = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenClaims)) {
            return false;
        }
        AuthenticationTokenClaims authenticationTokenClaims = (AuthenticationTokenClaims) obj;
        return Intrinsics.e(this.f15895a, authenticationTokenClaims.f15895a) && Intrinsics.e(this.b, authenticationTokenClaims.b) && Intrinsics.e(this.f15896c, authenticationTokenClaims.f15896c) && Intrinsics.e(this.f15897d, authenticationTokenClaims.f15897d) && this.f15898e == authenticationTokenClaims.f15898e && this.f15899f == authenticationTokenClaims.f15899f && Intrinsics.e(this.f15900g, authenticationTokenClaims.f15900g) && Intrinsics.e(this.f15901h, authenticationTokenClaims.f15901h) && Intrinsics.e(this.f15902i, authenticationTokenClaims.f15902i) && Intrinsics.e(this.f15903j, authenticationTokenClaims.f15903j) && Intrinsics.e(this.f15904k, authenticationTokenClaims.f15904k) && Intrinsics.e(this.f15905l, authenticationTokenClaims.f15905l) && Intrinsics.e(this.f15906m, authenticationTokenClaims.f15906m) && Intrinsics.e(this.n, authenticationTokenClaims.n) && Intrinsics.e(this.o, authenticationTokenClaims.o) && Intrinsics.e(this.p, authenticationTokenClaims.p) && Intrinsics.e(this.q, authenticationTokenClaims.q) && Intrinsics.e(this.r, authenticationTokenClaims.r) && Intrinsics.e(this.s, authenticationTokenClaims.s) && Intrinsics.e(this.t, authenticationTokenClaims.t);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(527, 31, this.f15895a), 31, this.b), 31, this.f15896c), 31, this.f15897d), 31, this.f15898e), 31, this.f15899f), 31, this.f15900g);
        String str = this.f15901h;
        int iHashCode = (iB + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f15902i;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f15903j;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f15904k;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f15905l;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f15906m;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Set set = this.n;
        int iHashCode7 = (iHashCode6 + (set != null ? set.hashCode() : 0)) * 31;
        String str7 = this.o;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Map map = this.p;
        int iHashCode9 = (iHashCode8 + (map != null ? map.hashCode() : 0)) * 31;
        Map map2 = this.q;
        int iHashCode10 = (iHashCode9 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map map3 = this.r;
        int iHashCode11 = (iHashCode10 + (map3 != null ? map3.hashCode() : 0)) * 31;
        String str8 = this.s;
        int iHashCode12 = (iHashCode11 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.t;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.f15895a);
        jSONObject.put("iss", this.b);
        jSONObject.put("aud", this.f15896c);
        jSONObject.put("nonce", this.f15897d);
        jSONObject.put("exp", this.f15898e);
        jSONObject.put("iat", this.f15899f);
        String str = this.f15900g;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.f15901h;
        if (str2 != null) {
            jSONObject.put("name", str2);
        }
        String str3 = this.f15902i;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.f15903j;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.f15904k;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.f15905l;
        if (str6 != null) {
            jSONObject.put("email", str6);
        }
        String str7 = this.f15906m;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        Set set = this.n;
        if (set != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) set));
        }
        String str8 = this.o;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        Map map = this.p;
        if (map != null) {
            jSONObject.put("user_age_range", new JSONObject(map));
        }
        Map map2 = this.q;
        if (map2 != null) {
            jSONObject.put("user_hometown", new JSONObject(map2));
        }
        Map map3 = this.r;
        if (map3 != null) {
            jSONObject.put("user_location", new JSONObject(map3));
        }
        String str9 = this.s;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.t;
        if (str10 != null) {
            jSONObject.put("user_link", str10);
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f15895a);
        parcel.writeString(this.b);
        parcel.writeString(this.f15896c);
        parcel.writeString(this.f15897d);
        parcel.writeLong(this.f15898e);
        parcel.writeLong(this.f15899f);
        parcel.writeString(this.f15900g);
        parcel.writeString(this.f15901h);
        parcel.writeString(this.f15902i);
        parcel.writeString(this.f15903j);
        parcel.writeString(this.f15904k);
        parcel.writeString(this.f15905l);
        parcel.writeString(this.f15906m);
        Set set = this.n;
        if (set == null) {
            parcel.writeStringList(null);
        } else {
            parcel.writeStringList(new ArrayList(set));
        }
        parcel.writeString(this.o);
        parcel.writeMap(this.p);
        parcel.writeMap(this.q);
        parcel.writeMap(this.r);
        parcel.writeString(this.s);
        parcel.writeString(this.t);
    }
}
