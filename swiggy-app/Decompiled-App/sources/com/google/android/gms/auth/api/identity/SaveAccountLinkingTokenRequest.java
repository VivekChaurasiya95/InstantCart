package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SaveAccountLinkingTokenRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SaveAccountLinkingTokenRequest> CREATOR = new com.google.android.exoplayer2.offline.b(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f20419a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f20421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f20422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f20423f;

    public SaveAccountLinkingTokenRequest(PendingIntent pendingIntent, String str, String str2, List list, String str3, int i2) {
        this.f20419a = pendingIntent;
        this.b = str;
        this.f20420c = str2;
        this.f20421d = list;
        this.f20422e = str3;
        this.f20423f = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SaveAccountLinkingTokenRequest)) {
            return false;
        }
        SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest = (SaveAccountLinkingTokenRequest) obj;
        List list = saveAccountLinkingTokenRequest.f20421d;
        List list2 = this.f20421d;
        return list2.size() == list.size() && list2.containsAll(list) && com.facebook.appevents.j.t(this.f20419a, saveAccountLinkingTokenRequest.f20419a) && com.facebook.appevents.j.t(this.b, saveAccountLinkingTokenRequest.b) && com.facebook.appevents.j.t(this.f20420c, saveAccountLinkingTokenRequest.f20420c) && com.facebook.appevents.j.t(this.f20422e, saveAccountLinkingTokenRequest.f20422e) && this.f20423f == saveAccountLinkingTokenRequest.f20423f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20419a, this.b, this.f20420c, this.f20421d, this.f20422e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.f20419a, i2, false);
        x.Y0(parcel, 2, this.b, false);
        x.Y0(parcel, 3, this.f20420c, false);
        x.a1(parcel, 4, this.f20421d);
        x.Y0(parcel, 5, this.f20422e, false);
        x.d1(parcel, 6, 4);
        parcel.writeInt(this.f20423f);
        x.f1(iE1, parcel);
    }
}
