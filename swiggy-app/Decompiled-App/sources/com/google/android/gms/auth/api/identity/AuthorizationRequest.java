package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AuthorizationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = new com.google.android.exoplayer2.offline.b(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f20382a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Account f20385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f20386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f20387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f20388h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bundle f20389i;

    public enum ResourceParameter {
        ACCOUNT_SELECTION_TOKEN("account_selection_token"),
        ACCOUNT_SELECTION_STATE("account_selection_state");

        final String zba;

        ResourceParameter(String str) {
            this.zba = str;
        }
    }

    public AuthorizationRequest(List list, String str, boolean z, boolean z2, Account account, String str2, String str3, boolean z3, Bundle bundle) {
        boolean z4 = false;
        if (list != null && !list.isEmpty()) {
            z4 = true;
        }
        c0.b(z4, "requestedScopes cannot be null or empty");
        this.f20382a = list;
        this.b = str;
        this.f20383c = z;
        this.f20384d = z2;
        this.f20385e = account;
        this.f20386f = str2;
        this.f20387g = str3;
        this.f20388h = z3;
        this.f20389i = bundle;
    }

    public static a a(AuthorizationRequest authorizationRequest) {
        ResourceParameter resourceParameter;
        a aVar = new a();
        List list = authorizationRequest.f20382a;
        c0.b((list == null || list.isEmpty()) ? false : true, "requestedScopes cannot be null or empty");
        aVar.f20437a = list;
        Bundle bundle = authorizationRequest.f20389i;
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                ResourceParameter[] resourceParameterArrValues = ResourceParameter.values();
                int length = resourceParameterArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        resourceParameter = null;
                        break;
                    }
                    resourceParameter = resourceParameterArrValues[i2];
                    if (resourceParameter.zba.equals(str)) {
                        break;
                    }
                    i2++;
                }
                if (string != null && resourceParameter != null) {
                    if (aVar.f20443h == null) {
                        aVar.f20443h = new Bundle();
                    }
                    aVar.f20443h.putString(resourceParameter.zba, string);
                }
            }
        }
        boolean z = authorizationRequest.f20388h;
        String str2 = authorizationRequest.f20386f;
        Account account = authorizationRequest.f20385e;
        String str3 = authorizationRequest.b;
        if (str2 != null) {
            c0.f(str2);
            aVar.f20441f = str2;
        }
        if (account != null) {
            aVar.f20440e = account;
        }
        if (authorizationRequest.f20384d && str3 != null) {
            String str4 = aVar.b;
            c0.b(str4 == null || str4.equals(str3), "two different server client ids provided");
            aVar.b = str3;
            aVar.f20439d = true;
        }
        if (authorizationRequest.f20383c && str3 != null) {
            String str5 = aVar.b;
            c0.b(str5 == null || str5.equals(str3), "two different server client ids provided");
            aVar.b = str3;
            aVar.f20438c = true;
            aVar.f20442g = z;
        }
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationRequest)) {
            return false;
        }
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) obj;
        List list = authorizationRequest.f20382a;
        List list2 = this.f20382a;
        if (list2.size() == list.size() && list2.containsAll(list)) {
            Bundle bundle = authorizationRequest.f20389i;
            Bundle bundle2 = this.f20389i;
            if (bundle2 == null) {
                if (bundle == null) {
                    bundle = null;
                }
                return false;
            }
            if (bundle2 == null || bundle != null) {
                if (bundle2 != null) {
                    if (bundle2.size() != bundle.size()) {
                        return false;
                    }
                    for (String str : bundle2.keySet()) {
                        if (!com.facebook.appevents.j.t(bundle2.getString(str), bundle.getString(str))) {
                            return false;
                        }
                    }
                }
                if (this.f20383c == authorizationRequest.f20383c && this.f20388h == authorizationRequest.f20388h && this.f20384d == authorizationRequest.f20384d && com.facebook.appevents.j.t(this.b, authorizationRequest.b) && com.facebook.appevents.j.t(this.f20385e, authorizationRequest.f20385e) && com.facebook.appevents.j.t(this.f20386f, authorizationRequest.f20386f) && com.facebook.appevents.j.t(this.f20387g, authorizationRequest.f20387g)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20382a, this.b, Boolean.valueOf(this.f20383c), Boolean.valueOf(this.f20388h), Boolean.valueOf(this.f20384d), this.f20385e, this.f20386f, this.f20387g, this.f20389i});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, this.f20382a, false);
        x.Y0(parcel, 2, this.b, false);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20383c ? 1 : 0);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20384d ? 1 : 0);
        x.X0(parcel, 5, this.f20385e, i2, false);
        x.Y0(parcel, 6, this.f20386f, false);
        x.Y0(parcel, 7, this.f20387g, false);
        x.d1(parcel, 8, 4);
        parcel.writeInt(this.f20388h ? 1 : 0);
        x.O0(parcel, 9, this.f20389i, false);
        x.f1(iE1, parcel);
    }
}
