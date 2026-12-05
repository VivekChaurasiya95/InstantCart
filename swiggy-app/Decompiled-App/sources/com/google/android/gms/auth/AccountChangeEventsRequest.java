package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.exoplayer2.offline.b;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class AccountChangeEventsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountChangeEventsRequest> CREATOR = new b(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20334a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Account f20336d;

    public AccountChangeEventsRequest(int i2, int i3, String str, Account account) {
        this.f20334a = i2;
        this.b = i3;
        this.f20335c = str;
        if (account != null || TextUtils.isEmpty(str)) {
            this.f20336d = account;
        } else {
            this.f20336d = new Account(str, "com.google");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20334a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.Y0(parcel, 3, this.f20335c, false);
        x.X0(parcel, 4, this.f20336d, i2, false);
        x.f1(iE1, parcel);
    }
}
