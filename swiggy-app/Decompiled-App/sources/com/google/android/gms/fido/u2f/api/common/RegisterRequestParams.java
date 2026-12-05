package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class RegisterRequestParams extends RequestParams {

    @NonNull
    public static final Parcelable.Creator<RegisterRequestParams> CREATOR = new com.google.android.gms.common.moduleinstall.b(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f21044a;
    public final Double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f21045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f21046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f21047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ChannelIdValue f21048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f21049g;

    public RegisterRequestParams(Integer num, Double d2, Uri uri, ArrayList arrayList, ArrayList arrayList2, ChannelIdValue channelIdValue, String str) {
        this.f21044a = num;
        this.b = d2;
        this.f21045c = uri;
        c0.b((arrayList == null || arrayList.isEmpty()) ? false : true, "empty list of register requests is provided");
        this.f21046d = arrayList;
        this.f21047e = arrayList2;
        this.f21048f = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            RegisterRequest registerRequest = (RegisterRequest) it.next();
            c0.b((uri == null && registerRequest.f21043d == null) ? false : true, "register request has null appId and no request appId is provided");
            String str2 = registerRequest.f21043d;
            if (str2 != null) {
                hashSet.add(Uri.parse(str2));
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it2.next();
            c0.b((uri == null && registeredKey.b == null) ? false : true, "registered key has null appId and no request appId is provided");
            String str3 = registeredKey.b;
            if (str3 != null) {
                hashSet.add(Uri.parse(str3));
            }
        }
        c0.b(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.f21049g = str;
    }

    public final boolean equals(Object obj) {
        List list;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequestParams)) {
            return false;
        }
        RegisterRequestParams registerRequestParams = (RegisterRequestParams) obj;
        List list2 = registerRequestParams.f21047e;
        return j.t(this.f21044a, registerRequestParams.f21044a) && j.t(this.b, registerRequestParams.b) && j.t(this.f21045c, registerRequestParams.f21045c) && j.t(this.f21046d, registerRequestParams.f21046d) && (((list = this.f21047e) == null && list2 == null) || (list != null && list2 != null && list.containsAll(list2) && list2.containsAll(list))) && j.t(this.f21048f, registerRequestParams.f21048f) && j.t(this.f21049g, registerRequestParams.f21049g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21044a, this.f21045c, this.b, this.f21046d, this.f21047e, this.f21048f, this.f21049g});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.V0(parcel, 2, this.f21044a);
        x.R0(parcel, 3, this.b);
        x.X0(parcel, 4, this.f21045c, i2, false);
        x.c1(parcel, 5, this.f21046d, false);
        x.c1(parcel, 6, this.f21047e, false);
        x.X0(parcel, 7, this.f21048f, i2, false);
        x.Y0(parcel, 8, this.f21049g, false);
        x.f1(iE1, parcel);
    }
}
