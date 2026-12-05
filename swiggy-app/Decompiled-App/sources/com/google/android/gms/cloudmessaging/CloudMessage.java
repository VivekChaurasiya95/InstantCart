package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class CloudMessage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CloudMessage> CREATOR = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f20525a;

    public CloudMessage(Intent intent) {
        this.f20525a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.f20525a, i2, false);
        x.f1(iE1, parcel);
    }
}
