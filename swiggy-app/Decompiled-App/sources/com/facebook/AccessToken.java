package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/AccessToken;", "Landroid/os/Parcelable;", "com/facebook/appevents/f", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AccessToken implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Date f15881a;
    public final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f15882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f15883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AccessTokenSource f15885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Date f15886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f15887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f15888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Date f15889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f15890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Date f15879l = new Date(Long.MAX_VALUE);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Date f15880m = new Date();
    public static final AccessTokenSource n = AccessTokenSource.FACEBOOK_APPLICATION_WEB;

    @NotNull
    public static final Parcelable.Creator<AccessToken> CREATOR = new androidx.databinding.o(8);

    public AccessToken(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, AccessTokenSource accessTokenSource, Date date, Date date2, Date date3, String str4) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        com.facebook.appevents.cloudbridge.c.N(str, "accessToken");
        com.facebook.appevents.cloudbridge.c.N(str2, "applicationId");
        com.facebook.appevents.cloudbridge.c.N(str3, AnalyticsAttribute.USER_ID_ATTRIBUTE);
        Date date4 = f15879l;
        this.f15881a = date == null ? date4 : date;
        Set setUnmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        setUnmodifiableSet.getClass();
        this.b = setUnmodifiableSet;
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        setUnmodifiableSet2.getClass();
        this.f15882c = setUnmodifiableSet2;
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        setUnmodifiableSet3.getClass();
        this.f15883d = setUnmodifiableSet3;
        this.f15884e = str;
        accessTokenSource = accessTokenSource == null ? n : accessTokenSource;
        if (str4 != null && str4.equals("instagram")) {
            int i2 = a.f15926a[accessTokenSource.ordinal()];
            if (i2 == 1) {
                accessTokenSource = AccessTokenSource.INSTAGRAM_APPLICATION_WEB;
            } else if (i2 == 2) {
                accessTokenSource = AccessTokenSource.INSTAGRAM_CUSTOM_CHROME_TAB;
            } else if (i2 == 3) {
                accessTokenSource = AccessTokenSource.INSTAGRAM_WEB_VIEW;
            }
        }
        this.f15885f = accessTokenSource;
        this.f15886g = date2 == null ? f15880m : date2;
        this.f15887h = str2;
        this.f15888i = str3;
        this.f15889j = (date3 == null || date3.getTime() == 0) ? date4 : date3;
        this.f15890k = str4 == null ? "facebook" : str4;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(LoggingConstants.VERSION_KEY, 1);
        jSONObject.put(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, this.f15884e);
        jSONObject.put("expires_at", this.f15881a.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.b));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.f15882c));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.f15883d));
        jSONObject.put("last_refresh", this.f15886g.getTime());
        jSONObject.put("source", this.f15885f.name());
        jSONObject.put("application_id", this.f15887h);
        jSONObject.put("user_id", this.f15888i);
        jSONObject.put("data_access_expiration_time", this.f15889j.getTime());
        String str = this.f15890k;
        if (str != null) {
            jSONObject.put("graph_domain", str);
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        boolean zE;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessToken)) {
            return false;
        }
        AccessToken accessToken = (AccessToken) obj;
        if (Intrinsics.e(this.f15881a, accessToken.f15881a) && Intrinsics.e(this.b, accessToken.b) && Intrinsics.e(this.f15882c, accessToken.f15882c) && Intrinsics.e(this.f15883d, accessToken.f15883d) && Intrinsics.e(this.f15884e, accessToken.f15884e) && this.f15885f == accessToken.f15885f && Intrinsics.e(this.f15886g, accessToken.f15886g) && Intrinsics.e(this.f15887h, accessToken.f15887h) && Intrinsics.e(this.f15888i, accessToken.f15888i) && Intrinsics.e(this.f15889j, accessToken.f15889j)) {
            String str = accessToken.f15890k;
            String str2 = this.f15890k;
            if (str2 == null) {
                zE = str == null;
            } else {
                zE = Intrinsics.e(str2, str);
            }
            if (zE) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f15889j.hashCode() + defpackage.w.b(defpackage.w.b((this.f15886g.hashCode() + ((this.f15885f.hashCode() + defpackage.w.b(androidx.compose.ui.unit.a.c(this.f15883d, androidx.compose.ui.unit.a.c(this.f15882c, androidx.compose.ui.unit.a.c(this.b, (this.f15881a.hashCode() + 527) * 31, 31), 31), 31), 31, this.f15884e)) * 31)) * 31, 31, this.f15887h), 31, this.f15888i)) * 31;
        String str = this.f15890k;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{AccessToken token:ACCESS_TOKEN_REMOVED permissions:[");
        k.g(LoggingBehavior.INCLUDE_ACCESS_TOKENS);
        sb.append(TextUtils.join(", ", this.b));
        sb.append("]}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeLong(this.f15881a.getTime());
        parcel.writeStringList(new ArrayList(this.b));
        parcel.writeStringList(new ArrayList(this.f15882c));
        parcel.writeStringList(new ArrayList(this.f15883d));
        parcel.writeString(this.f15884e);
        parcel.writeString(this.f15885f.name());
        parcel.writeLong(this.f15886g.getTime());
        parcel.writeString(this.f15887h);
        parcel.writeString(this.f15888i);
        parcel.writeLong(this.f15889j.getTime());
        parcel.writeString(this.f15890k);
    }

    public AccessToken(Parcel parcel) {
        AccessTokenSource accessTokenSourceValueOf;
        this.f15881a = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        setUnmodifiableSet.getClass();
        this.b = setUnmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        setUnmodifiableSet2.getClass();
        this.f15882c = setUnmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        setUnmodifiableSet3.getClass();
        this.f15883d = setUnmodifiableSet3;
        String string = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string, CLConstants.SHARED_PREFERENCE_ITEM_TOKEN);
        this.f15884e = string;
        String string2 = parcel.readString();
        if (string2 != null) {
            accessTokenSourceValueOf = AccessTokenSource.valueOf(string2);
        } else {
            accessTokenSourceValueOf = n;
        }
        this.f15885f = accessTokenSourceValueOf;
        this.f15886g = new Date(parcel.readLong());
        String string3 = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string3, "applicationId");
        this.f15887h = string3;
        String string4 = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string4, AnalyticsAttribute.USER_ID_ATTRIBUTE);
        this.f15888i = string4;
        this.f15889j = new Date(parcel.readLong());
        this.f15890k = parcel.readString();
    }
}
