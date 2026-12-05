package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AccountChangeEventsResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountChangeEventsResponse> CREATOR = new com.google.android.exoplayer2.scheduler.a(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20337a;
    public final List b;

    public AccountChangeEventsResponse(int i2, ArrayList arrayList) {
        this.f20337a = i2;
        c0.i(arrayList);
        this.b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20337a);
        x.c1(parcel, 2, this.b, false);
        x.f1(iE1, parcel);
    }
}
