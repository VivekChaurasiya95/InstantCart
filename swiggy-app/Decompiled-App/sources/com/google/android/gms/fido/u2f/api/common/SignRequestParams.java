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
public class SignRequestParams extends RequestParams {

    @NonNull
    public static final Parcelable.Creator<SignRequestParams> CREATOR = new com.google.android.gms.common.moduleinstall.a(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f21054a;
    public final Double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f21055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f21056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f21057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ChannelIdValue f21058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f21059g;

    public SignRequestParams(Integer num, Double d2, Uri uri, byte[] bArr, ArrayList arrayList, ChannelIdValue channelIdValue, String str) {
        this.f21054a = num;
        this.b = d2;
        this.f21055c = uri;
        this.f21056d = bArr;
        c0.b((arrayList == null || arrayList.isEmpty()) ? false : true, "registeredKeys must not be null or empty");
        this.f21057e = arrayList;
        this.f21058f = channelIdValue;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            RegisteredKey registeredKey = (RegisteredKey) it.next();
            c0.b((registeredKey.b == null && uri == null) ? false : true, "registered key has null appId and no request appId is provided");
            String str2 = registeredKey.b;
            if (str2 != null) {
                hashSet.add(Uri.parse(str2));
            }
        }
        c0.b(str == null || str.length() <= 80, "Display Hint cannot be longer than 80 characters");
        this.f21059g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignRequestParams)) {
            return false;
        }
        SignRequestParams signRequestParams = (SignRequestParams) obj;
        List list = signRequestParams.f21057e;
        if (j.t(this.f21054a, signRequestParams.f21054a) && j.t(this.b, signRequestParams.b) && j.t(this.f21055c, signRequestParams.f21055c) && Arrays.equals(this.f21056d, signRequestParams.f21056d)) {
            List list2 = this.f21057e;
            if (list2.containsAll(list) && list.containsAll(list2) && j.t(this.f21058f, signRequestParams.f21058f) && j.t(this.f21059g, signRequestParams.f21059g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21054a, this.f21055c, this.b, this.f21057e, this.f21058f, this.f21059g, Integer.valueOf(Arrays.hashCode(this.f21056d))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.V0(parcel, 2, this.f21054a);
        x.R0(parcel, 3, this.b);
        x.X0(parcel, 4, this.f21055c, i2, false);
        x.P0(parcel, 5, this.f21056d, false);
        x.c1(parcel, 6, this.f21057e, false);
        x.X0(parcel, 7, this.f21058f, i2, false);
        x.Y0(parcel, 8, this.f21059g, false);
        x.f1(iE1, parcel);
    }
}
