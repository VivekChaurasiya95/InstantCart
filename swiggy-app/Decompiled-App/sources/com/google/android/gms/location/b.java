package com.google.android.gms.location;

import android.os.Looper;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    Task getCurrentLocation(int i2, com.google.android.gms.tasks.a aVar);

    Task getCurrentLocation(CurrentLocationRequest currentLocationRequest, com.google.android.gms.tasks.a aVar);

    Task getLastLocation();

    Task removeLocationUpdates(LocationCallback locationCallback);

    Task removeLocationUpdates(c cVar);

    Task requestLocationUpdates(LocationRequest locationRequest, LocationCallback locationCallback, Looper looper);

    Task requestLocationUpdates(LocationRequest locationRequest, c cVar, Looper looper);
}
