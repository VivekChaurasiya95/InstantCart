package com.google.android.gms.location;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LocationCallback {
    public void onLocationAvailability(@NonNull LocationAvailability locationAvailability) {
    }

    public abstract void onLocationResult(LocationResult locationResult);
}
