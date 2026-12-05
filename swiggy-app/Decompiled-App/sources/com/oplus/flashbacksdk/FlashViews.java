package com.oplus.flashbacksdk;

import android.content.pm.ApplicationInfo;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/flashbacksdk/FlashViews;", "Landroid/os/Parcelable;", "FlashBackSdk_release"}, k = 1, mv = {1, 4, 2})
public final class FlashViews implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<FlashViews> CREATOR = new com.google.android.material.internal.f(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ApplicationInfo f25073a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25075d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        if (parcel != null) {
            parcel.writeInt(this.b);
            this.f25073a.writeToParcel(parcel, i2);
            parcel.writeInt(this.f25074c);
            parcel.writeString(this.f25075d);
        }
    }
}
