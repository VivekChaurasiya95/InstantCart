package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbgj;
import com.google.android.gms.internal.ads.zzbgk;
import com.google.android.gms.internal.ads.zzbgm;
import com.google.android.gms.internal.ads.zzbic;
import com.google.android.gms.internal.ads.zzbui;
import com.google.android.gms.internal.ads.zzbuk;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends t {
    public final /* synthetic */ NativeAdView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f20118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f20119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f20120e;

    public q(r rVar, NativeAdView nativeAdView, FrameLayout frameLayout, Context context) {
        this.b = nativeAdView;
        this.f20118c = frameLayout;
        this.f20119d = context;
        this.f20120e = rVar;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object a() {
        r.d(this.f20119d, "native_ad_view_delegate");
        return new k2();
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object b(s0 s0Var) throws RemoteException {
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(this.b);
        com.google.android.gms.dynamic.b bVar2 = new com.google.android.gms.dynamic.b(this.f20118c);
        Parcel parcelZza = s0Var.zza();
        zzaym.zzf(parcelZza, bVar);
        zzaym.zzf(parcelZza, bVar2);
        Parcel parcelZzda = s0Var.zzda(5, parcelZza);
        zzbgk zzbgkVarZzdC = zzbgj.zzdC(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return zzbgkVarZzdC;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object c() {
        Context context = this.f20119d;
        zzbcv.zza(context);
        boolean zBooleanValue = ((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzkW)).booleanValue();
        r rVar = this.f20120e;
        FrameLayout frameLayout = this.f20118c;
        NativeAdView nativeAdView = this.b;
        if (!zBooleanValue) {
            return ((zzbic) rVar.f20125e).zza(context, nativeAdView, frameLayout);
        }
        try {
            try {
                try {
                    return zzbgj.zzdC(zzbgm.zzb(com.google.android.gms.dynamite.e.c(context, com.google.android.gms.dynamite.e.b, "com.google.android.gms.ads.dynamite").b("com.google.android.gms.ads.ChimeraNativeAdViewDelegateCreatorImpl")).zze(new com.google.android.gms.dynamic.b(context), new com.google.android.gms.dynamic.b(nativeAdView), new com.google.android.gms.dynamic.b(frameLayout), 251815200));
                } catch (Exception e2) {
                    throw new com.google.android.gms.ads.internal.util.client.zzr(e2);
                }
            } catch (Exception e3) {
                throw new com.google.android.gms.ads.internal.util.client.zzr(e3);
            }
        } catch (RemoteException | com.google.android.gms.ads.internal.util.client.zzr | NullPointerException e4) {
            zzbuk zzbukVarZza = zzbui.zza(context);
            rVar.f20127g = zzbukVarZza;
            zzbukVarZza.zzh(e4, "ClientApiBroker.createNativeAdViewDelegate");
            return null;
        }
    }
}
