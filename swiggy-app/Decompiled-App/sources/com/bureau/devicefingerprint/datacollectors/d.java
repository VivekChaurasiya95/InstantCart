package com.bureau.devicefingerprint.datacollectors;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements LocationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f15726a;
    public final /* synthetic */ f b;

    public d(f fVar, boolean z) {
        this.f15726a = z;
        this.b = fVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        int i2;
        Deobfuscator$devicefingerprint$Release.getString(-15914704426371L);
        location.getClass();
        if (this.f15726a) {
            f fVar = this.b;
            AtomicInteger atomicInteger = fVar.f15730d;
            while (true) {
                int i3 = atomicInteger.get();
                if (i3 <= 0) {
                    i2 = 0;
                    break;
                }
                int i4 = i3 - 1;
                if (atomicInteger.compareAndSet(i3, i4)) {
                    i2 = i4;
                    break;
                }
            }
            if (i2 > 0) {
                return;
            }
            IOCoroutineDispatcher.launch$default(fVar.b, null, new LocationInfoProvider$key(fVar, null), 1, null);
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        Deobfuscator$devicefingerprint$Release.getString(-15953359132035L);
        str.getClass();
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        Deobfuscator$devicefingerprint$Release.getString(-15992013837699L);
        str.getClass();
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i2, Bundle bundle) {
        Deobfuscator$devicefingerprint$Release.getString(-16030668543363L);
        str.getClass();
    }
}
