package com.facebook;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/Profile;", "Landroid/os/Parcelable;", "k/a", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Profile implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Profile> CREATOR = new com.google.android.gms.maps.model.j(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15920a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f15924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uri f15925g;

    public Profile(JSONObject jSONObject) {
        this.f15920a = jSONObject.optString("id", null);
        this.b = jSONObject.optString("first_name", null);
        this.f15921c = jSONObject.optString("middle_name", null);
        this.f15922d = jSONObject.optString("last_name", null);
        this.f15923e = jSONObject.optString("name", null);
        String strOptString = jSONObject.optString("link_uri", null);
        this.f15924f = strOptString == null ? null : Uri.parse(strOptString);
        String strOptString2 = jSONObject.optString("picture_uri", null);
        this.f15925g = strOptString2 != null ? Uri.parse(strOptString2) : null;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f15920a);
            jSONObject.put("first_name", this.b);
            jSONObject.put("middle_name", this.f15921c);
            jSONObject.put("last_name", this.f15922d);
            jSONObject.put("name", this.f15923e);
            Uri uri = this.f15924f;
            if (uri != null) {
                jSONObject.put("link_uri", uri.toString());
            }
            Uri uri2 = this.f15925g;
            if (uri2 != null) {
                jSONObject.put("picture_uri", uri2.toString());
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        Uri uri;
        Uri uri2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Profile)) {
            return false;
        }
        String str5 = this.f15920a;
        return ((str5 == null && ((Profile) obj).f15920a == null) || Intrinsics.e(str5, ((Profile) obj).f15920a)) && (((str = this.b) == null && ((Profile) obj).b == null) || Intrinsics.e(str, ((Profile) obj).b)) && ((((str2 = this.f15921c) == null && ((Profile) obj).f15921c == null) || Intrinsics.e(str2, ((Profile) obj).f15921c)) && ((((str3 = this.f15922d) == null && ((Profile) obj).f15922d == null) || Intrinsics.e(str3, ((Profile) obj).f15922d)) && ((((str4 = this.f15923e) == null && ((Profile) obj).f15923e == null) || Intrinsics.e(str4, ((Profile) obj).f15923e)) && ((((uri = this.f15924f) == null && ((Profile) obj).f15924f == null) || Intrinsics.e(uri, ((Profile) obj).f15924f)) && (((uri2 = this.f15925g) == null && ((Profile) obj).f15925g == null) || Intrinsics.e(uri2, ((Profile) obj).f15925g))))));
    }

    public final int hashCode() {
        String str = this.f15920a;
        int iHashCode = 527 + (str != null ? str.hashCode() : 0);
        String str2 = this.b;
        if (str2 != null) {
            iHashCode = (iHashCode * 31) + str2.hashCode();
        }
        String str3 = this.f15921c;
        if (str3 != null) {
            iHashCode = (iHashCode * 31) + str3.hashCode();
        }
        String str4 = this.f15922d;
        if (str4 != null) {
            iHashCode = (iHashCode * 31) + str4.hashCode();
        }
        String str5 = this.f15923e;
        if (str5 != null) {
            iHashCode = (iHashCode * 31) + str5.hashCode();
        }
        Uri uri = this.f15924f;
        if (uri != null) {
            iHashCode = (iHashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f15925g;
        if (uri2 != null) {
            return uri2.hashCode() + (iHashCode * 31);
        }
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f15920a);
        parcel.writeString(this.b);
        parcel.writeString(this.f15921c);
        parcel.writeString(this.f15922d);
        parcel.writeString(this.f15923e);
        Uri uri = this.f15924f;
        parcel.writeString(uri != null ? uri.toString() : null);
        Uri uri2 = this.f15925g;
        parcel.writeString(uri2 != null ? uri2.toString() : null);
    }

    public Profile(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2) {
        com.facebook.appevents.cloudbridge.c.P(str, "id");
        this.f15920a = str;
        this.b = str2;
        this.f15921c = str3;
        this.f15922d = str4;
        this.f15923e = str5;
        this.f15924f = uri;
        this.f15925g = uri2;
    }

    public Profile(Parcel parcel) {
        this.f15920a = parcel.readString();
        this.b = parcel.readString();
        this.f15921c = parcel.readString();
        this.f15922d = parcel.readString();
        this.f15923e = parcel.readString();
        String string = parcel.readString();
        this.f15924f = string == null ? null : Uri.parse(string);
        String string2 = parcel.readString();
        this.f15925g = string2 != null ? Uri.parse(string2) : null;
    }
}
