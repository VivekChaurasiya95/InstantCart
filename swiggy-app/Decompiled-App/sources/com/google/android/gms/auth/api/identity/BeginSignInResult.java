package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class BeginSignInResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<BeginSignInResult> CREATOR = new com.google.android.exoplayer2.offline.b(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f20412a;

    public BeginSignInResult(PendingIntent pendingIntent) {
        c0.i(pendingIntent);
        this.f20412a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.f20412a, i2, false);
        x.f1(iE1, parcel);
    }
}
