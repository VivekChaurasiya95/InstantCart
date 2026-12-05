package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.o;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.l;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f20922a;
    public final /* synthetic */ l b;

    public e(l lVar, Bundle bundle) {
        this.f20922a = bundle;
        this.b = lVar;
    }

    @Override // com.google.android.gms.dynamic.g
    public final int a() {
        return 1;
    }

    @Override // com.google.android.gms.dynamic.g
    public final void b() {
        io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) this.b.f21193a;
        Bundle bundle = this.f20922a;
        cVar.getClass();
        try {
            Bundle bundle2 = new Bundle();
            o.M(bundle, bundle2);
            com.google.android.gms.maps.internal.e eVar = (com.google.android.gms.maps.internal.e) cVar.f85983c;
            Parcel parcelZza = eVar.zza();
            zzc.zze(parcelZza, bundle2);
            eVar.zzc(2, parcelZza);
            o.M(bundle2, bundle);
            Parcel parcelZzJ = eVar.zzJ(8, eVar.zza());
            a aVarD = b.d(parcelZzJ.readStrongBinder());
            parcelZzJ.recycle();
            cVar.f85984d = (View) b.k(aVarD);
            ViewGroup viewGroup = (ViewGroup) cVar.b;
            viewGroup.removeAllViews();
            viewGroup.addView((View) cVar.f85984d);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }
}
