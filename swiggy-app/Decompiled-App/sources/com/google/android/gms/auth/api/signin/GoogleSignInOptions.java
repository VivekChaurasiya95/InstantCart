package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.compose.animation.graphics.vector.d;
import com.facebook.internal.x;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
@Deprecated
public class GoogleSignInOptions extends AbstractSafeParcelable implements e, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final GoogleSignInOptions f20473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Scope f20474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Scope f20475m;
    public static final Scope n;
    public static final d o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20476a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Account f20477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f20481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f20482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f20483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f20484j;

    static {
        Scope scope = new Scope(1, "profile");
        new Scope(1, "email");
        Scope scope2 = new Scope(1, "openid");
        f20474l = scope2;
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        f20475m = scope3;
        n = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(n)) {
            Scope scope4 = f20475m;
            if (hashSet.contains(scope4)) {
                hashSet.remove(scope4);
            }
        }
        f20473k = new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, map, null);
        HashSet hashSet2 = new HashSet();
        HashMap map2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(n)) {
            Scope scope5 = f20475m;
            if (hashSet2.contains(scope5)) {
                hashSet2.remove(scope5);
            }
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, map2, null);
        CREATOR = new com.google.android.exoplayer2.scheduler.a(20);
        o = new d(14);
    }

    public GoogleSignInOptions(int i2, ArrayList arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, HashMap map, String str3) {
        this.f20476a = i2;
        this.b = arrayList;
        this.f20477c = account;
        this.f20478d = z;
        this.f20479e = z2;
        this.f20480f = z3;
        this.f20481g = str;
        this.f20482h = str2;
        this.f20483i = new ArrayList(map.values());
        this.f20484j = str3;
    }

    public static GoogleSignInOptions a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            hashSet.add(new Scope(1, jSONArray.getString(i2)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), null);
    }

    public static HashMap x1(ArrayList arrayList) {
        HashMap map = new HashMap();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
                map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.b), googleSignInOptionsExtensionParcelable);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        String str = this.f20481g;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            ArrayList arrayList = googleSignInOptions.b;
            String str2 = googleSignInOptions.f20481g;
            if (this.f20483i.isEmpty() && googleSignInOptions.f20483i.isEmpty()) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() == new ArrayList(arrayList).size() && arrayList2.containsAll(new ArrayList(arrayList))) {
                    Account account = this.f20477c;
                    Account account2 = googleSignInOptions.f20477c;
                    if (account == null) {
                        if (account2 != null) {
                            return false;
                        }
                    } else if (!account.equals(account2)) {
                        return false;
                    }
                    if (TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            return false;
                        }
                    } else if (!str.equals(str2)) {
                        return false;
                    }
                    return this.f20480f == googleSignInOptions.f20480f && this.f20478d == googleSignInOptions.f20478d && this.f20479e == googleSignInOptions.f20479e && TextUtils.equals(this.f20484j, googleSignInOptions.f20484j);
                }
                return false;
            }
            return false;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((Scope) arrayList2.get(i2)).b);
        }
        Collections.sort(arrayList);
        int iHashCode = (arrayList.hashCode() + (1 * 31)) * 31;
        Account account = this.f20477c;
        int iHashCode2 = (iHashCode + (account == null ? 0 : account.hashCode())) * 31;
        String str = this.f20481g;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.f20480f ? 1 : 0)) * 31) + (this.f20478d ? 1 : 0)) * 31) + (this.f20479e ? 1 : 0)) * 31;
        String str2 = this.f20484j;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20476a);
        x.c1(parcel, 2, new ArrayList(this.b), false);
        x.X0(parcel, 3, this.f20477c, i2, false);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20478d ? 1 : 0);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20479e ? 1 : 0);
        x.d1(parcel, 6, 4);
        parcel.writeInt(this.f20480f ? 1 : 0);
        x.Y0(parcel, 7, this.f20481g, false);
        x.Y0(parcel, 8, this.f20482h, false);
        x.c1(parcel, 9, this.f20483i, false);
        x.Y0(parcel, 10, this.f20484j, false);
        x.f1(iE1, parcel);
    }
}
