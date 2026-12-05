package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class SaveAccountLinkingTokenResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SaveAccountLinkingTokenResult> CREATOR = new com.google.android.exoplayer2.scheduler.a(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f20424a;

    public SaveAccountLinkingTokenResult(PendingIntent pendingIntent) {
        this.f20424a = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SaveAccountLinkingTokenResult) {
            return com.facebook.appevents.j.t(this.f20424a, ((SaveAccountLinkingTokenResult) obj).f20424a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20424a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.f20424a, i2, false);
        x.f1(iE1, parcel);
    }
}
