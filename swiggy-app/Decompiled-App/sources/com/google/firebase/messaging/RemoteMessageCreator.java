package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;

/* JADX INFO: loaded from: classes.dex */
public class RemoteMessageCreator implements Parcelable.Creator<RemoteMessage> {
    public static final int CONTENT_DESCRIPTION = 0;

    public static void writeToParcel(RemoteMessage remoteMessage, Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.O0(parcel, 2, remoteMessage.bundle, false);
        x.f1(iE1, parcel);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public RemoteMessage createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        Bundle bundleR = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            if (((char) i2) != 2) {
                in.swiggy.android.feature.logout.a.i0(i2, parcel);
            } else {
                bundleR = in.swiggy.android.feature.logout.a.r(i2, parcel);
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new RemoteMessage(bundleR);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public RemoteMessage[] newArray(int i2) {
        return new RemoteMessage[i2];
    }
}
