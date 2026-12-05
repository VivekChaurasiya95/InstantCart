package com.google.android.gms.dynamic;

import android.os.RemoteException;
import com.google.android.gms.maps.l;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20923a;
    public final /* synthetic */ l b;

    public /* synthetic */ f(l lVar, int i2) {
        this.f20923a = i2;
        this.b = lVar;
    }

    @Override // com.google.android.gms.dynamic.g
    public final int a() {
        switch (this.f20923a) {
            case 0:
                return 4;
            default:
                return 5;
        }
    }

    @Override // com.google.android.gms.dynamic.g
    public final void b() {
        int i2 = this.f20923a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) lVar.f21193a;
                cVar.getClass();
                try {
                    com.google.android.gms.maps.internal.e eVar = (com.google.android.gms.maps.internal.e) cVar.f85983c;
                    eVar.zzc(12, eVar.zza());
                } catch (RemoteException e2) {
                    com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                    return;
                }
                break;
            default:
                io.ktor.client.plugins.api.c cVar2 = (io.ktor.client.plugins.api.c) lVar.f21193a;
                cVar2.getClass();
                try {
                    com.google.android.gms.maps.internal.e eVar2 = (com.google.android.gms.maps.internal.e) cVar2.f85983c;
                    eVar2.zzc(3, eVar2.zza());
                } catch (RemoteException e3) {
                    com.google.android.exoplayer2.extractor.mp3.d.i(e3);
                }
                break;
        }
    }
}
