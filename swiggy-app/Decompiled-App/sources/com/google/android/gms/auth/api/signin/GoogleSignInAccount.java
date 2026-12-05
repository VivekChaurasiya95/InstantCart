package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
@Deprecated
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new com.google.android.exoplayer2.offline.b(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20462a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f20465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f20466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f20467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f20468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f20469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f20470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f20471k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashSet f20472l = new HashSet();

    public GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j2, String str6, ArrayList arrayList, String str7, String str8) {
        this.f20462a = str;
        this.b = str2;
        this.f20463c = str3;
        this.f20464d = str4;
        this.f20465e = uri;
        this.f20466f = str5;
        this.f20467g = j2;
        this.f20468h = str6;
        this.f20469i = arrayList;
        this.f20470j = str7;
        this.f20471k = str8;
    }

    public static GoogleSignInAccount a(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j2 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            hashSet.add(new Scope(1, jSONArray.getString(i2)));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        c0.f(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j2, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f20466f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.f20468h.equals(this.f20468h)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.f20469i);
        hashSet.addAll(googleSignInAccount.f20472l);
        HashSet hashSet2 = new HashSet(this.f20469i);
        hashSet2.addAll(this.f20472l);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int iHashCode = this.f20468h.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f20469i);
        hashSet.addAll(this.f20472l);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 2, this.f20462a, false);
        x.Y0(parcel, 3, this.b, false);
        x.Y0(parcel, 4, this.f20463c, false);
        x.Y0(parcel, 5, this.f20464d, false);
        x.X0(parcel, 6, this.f20465e, i2, false);
        x.Y0(parcel, 7, this.f20466f, false);
        x.d1(parcel, 8, 8);
        parcel.writeLong(this.f20467g);
        x.Y0(parcel, 9, this.f20468h, false);
        x.c1(parcel, 10, this.f20469i, false);
        x.Y0(parcel, 11, this.f20470j, false);
        x.Y0(parcel, 12, this.f20471k, false);
        x.f1(iE1, parcel);
    }
}
