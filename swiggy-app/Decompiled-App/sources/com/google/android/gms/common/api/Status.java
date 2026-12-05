package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements r, ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20591a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f20592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConnectionResult f20593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Status f20586e = new Status(0, null, null, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Status f20587f = new Status(14, null, null, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Status f20588g = new Status(8, null, null, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Status f20589h = new Status(15, null, null, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Status f20590i = new Status(16, null, null, null);

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = new androidx.databinding.o(13);

    public Status(int i2, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.f20591a = i2;
        this.b = str;
        this.f20592c = pendingIntent;
        this.f20593d = connectionResult;
    }

    public final boolean a() {
        return this.f20591a <= 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f20591a == status.f20591a && com.facebook.appevents.j.t(this.b, status.b) && com.facebook.appevents.j.t(this.f20592c, status.f20592c) && com.facebook.appevents.j.t(this.f20593d, status.f20593d);
    }

    @Override // com.google.android.gms.common.api.r
    public final Status getStatus() {
        return this;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f20591a), this.b, this.f20592c, this.f20593d});
    }

    public final String toString() {
        in.swiggy.android.mndutils.m mVar = new in.swiggy.android.mndutils.m(this);
        String strX = this.b;
        if (strX == null) {
            strX = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.x(this.f20591a);
        }
        mVar.l(strX, "statusCode");
        mVar.l(this.f20592c, "resolution");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20591a);
        com.facebook.internal.x.Y0(parcel, 2, this.b, false);
        com.facebook.internal.x.X0(parcel, 3, this.f20592c, i2, false);
        com.facebook.internal.x.X0(parcel, 4, this.f20593d, i2, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public final void x1(Activity activity) throws IntentSender.SendIntentException {
        PendingIntent pendingIntent = this.f20592c;
        if (pendingIntent != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 34 ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            c0.i(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), 294, null, 0, 0, 0, bundle);
        }
    }
}
