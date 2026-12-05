package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.facebook.appevents.h;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.g;
import com.google.android.gms.ads.internal.client.o;
import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.c;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.mediation.f;
import com.google.android.gms.ads.mediation.k;
import com.google.android.gms.ads.mediation.l;
import com.google.android.gms.ads.mediation.n;
import com.google.android.gms.ads.mediation.p;
import com.google.android.gms.ads.mediation.q;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbrx extends zzbrj {
    private final RtbAdapter zza;
    private k zzb;
    private p zzc;
    private f zzd;
    private String zze = "";

    public zzbrx(RtbAdapter rtbAdapter) {
        this.zza = rtbAdapter;
    }

    private final Bundle zzv(zzm zzmVar) {
        Bundle bundle;
        Bundle bundle2 = zzmVar.f20184m;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.zza.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    private static final Bundle zzw(String str) throws RemoteException {
        e.e("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str == null) {
                return bundle;
            }
            JSONObject jSONObject = new JSONObject(str);
            Bundle bundle2 = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle2.putString(next, jSONObject.getString(next));
            }
            return bundle2;
        } catch (JSONException e2) {
            e.d("", e2);
            h.c();
            return null;
        }
    }

    private static final boolean zzx(zzm zzmVar) {
        if (zzmVar.f20177f) {
            return true;
        }
        c cVar = u.f20132e.f20133a;
        return c.j();
    }

    private static final String zzy(String str, zzm zzmVar) {
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return zzmVar.u;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final v1 zze() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final zzbrz zzf() throws RemoteException {
        this.zza.getVersionInfo();
        return zzbrz.zza(null);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final zzbrz zzg() throws RemoteException {
        this.zza.getSDKVersionInfo();
        return zzbrz.zza(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzh(com.google.android.gms.dynamic.a aVar, String str, Bundle bundle, Bundle bundle2, zzr zzrVar, zzbrn zzbrnVar) throws RemoteException {
        try {
            zzbrv zzbrvVar = new zzbrv(this, zzbrnVar);
            RtbAdapter rtbAdapter = this.zza;
            switch (str.hashCode()) {
                case -1396342996:
                    if (str.equals("banner")) {
                        AdFormat adFormat = AdFormat.BANNER;
                        new ArrayList().add(new o(1));
                        new g(zzrVar.f20188e, zzrVar.b, zzrVar.f20185a);
                        rtbAdapter.collectSignals(new com.google.android.gms.ads.mediation.rtb.a(), zzbrvVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case -1052618729:
                    if (str.equals("native")) {
                        AdFormat adFormat2 = AdFormat.BANNER;
                        new ArrayList().add(new o(1));
                        new g(zzrVar.f20188e, zzrVar.b, zzrVar.f20185a);
                        rtbAdapter.collectSignals(new com.google.android.gms.ads.mediation.rtb.a(), zzbrvVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case -239580146:
                    if (str.equals("rewarded")) {
                        AdFormat adFormat3 = AdFormat.BANNER;
                        new ArrayList().add(new o(1));
                        new g(zzrVar.f20188e, zzrVar.b, zzrVar.f20185a);
                        rtbAdapter.collectSignals(new com.google.android.gms.ads.mediation.rtb.a(), zzbrvVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 604727084:
                    if (str.equals("interstitial")) {
                        AdFormat adFormat4 = AdFormat.BANNER;
                        new ArrayList().add(new o(1));
                        new g(zzrVar.f20188e, zzrVar.b, zzrVar.f20185a);
                        rtbAdapter.collectSignals(new com.google.android.gms.ads.mediation.rtb.a(), zzbrvVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1167692200:
                    if (str.equals(FirebaseAnalytics.Event.APP_OPEN)) {
                        AdFormat adFormat5 = AdFormat.BANNER;
                        new ArrayList().add(new o(1));
                        new g(zzrVar.f20188e, zzrVar.b, zzrVar.f20185a);
                        rtbAdapter.collectSignals(new com.google.android.gms.ads.mediation.rtb.a(), zzbrvVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1778294298:
                    if (str.equals("app_open_ad")) {
                        if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzme)).booleanValue()) {
                            AdFormat adFormat6 = AdFormat.BANNER;
                            new ArrayList().add(new o(1));
                            new g(zzrVar.f20188e, zzrVar.b, zzrVar.f20185a);
                            rtbAdapter.collectSignals(new com.google.android.gms.ads.mediation.rtb.a(), zzbrvVar);
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Internal Error");
                case 1911491517:
                    if (str.equals("rewarded_interstitial")) {
                        AdFormat adFormat7 = AdFormat.BANNER;
                        new ArrayList().add(new o(1));
                        new g(zzrVar.f20188e, zzrVar.b, zzrVar.f20185a);
                        rtbAdapter.collectSignals(new com.google.android.gms.ads.mediation.rtb.a(), zzbrvVar);
                        return;
                    }
                    throw new IllegalArgumentException("Internal Error");
                default:
                    throw new IllegalArgumentException("Internal Error");
            }
        } catch (Throwable th) {
            e.d("Error generating signals for RTB", th);
            zzbpi.zza(aVar, th, "adapter.collectSignals");
            h.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzi(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbqv zzbqvVar, zzbpr zzbprVar) throws RemoteException {
        try {
            zzbru zzbruVar = new zzbru(this, zzbqvVar, zzbprVar);
            RtbAdapter rtbAdapter = this.zza;
            zzw(str2);
            zzv(zzmVar);
            zzx(zzmVar);
            Location location = zzmVar.f20182k;
            zzy(str2, zzmVar);
            rtbAdapter.loadRtbAppOpenAd(new com.google.android.gms.ads.mediation.g(), zzbruVar);
        } catch (Throwable th) {
            e.d("Adapter failed to render app open ad.", th);
            zzbpi.zza(aVar, th, "adapter.loadRtbAppOpenAd");
            h.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzj(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbqy zzbqyVar, zzbpr zzbprVar, zzr zzrVar) throws RemoteException {
        try {
            zzbrp zzbrpVar = new zzbrp(this, zzbqyVar, zzbprVar);
            RtbAdapter rtbAdapter = this.zza;
            zzw(str2);
            zzv(zzmVar);
            zzx(zzmVar);
            Location location = zzmVar.f20182k;
            zzy(str2, zzmVar);
            new g(zzrVar.f20188e, zzrVar.b, zzrVar.f20185a);
            rtbAdapter.loadRtbBannerAd(new com.google.android.gms.ads.mediation.h(), zzbrpVar);
        } catch (Throwable th) {
            e.d("Adapter failed to render banner ad.", th);
            zzbpi.zza(aVar, th, "adapter.loadRtbBannerAd");
            h.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzk(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbqy zzbqyVar, zzbpr zzbprVar, zzr zzrVar) throws RemoteException {
        try {
            zzbrq zzbrqVar = new zzbrq(this, zzbqyVar, zzbprVar);
            RtbAdapter rtbAdapter = this.zza;
            zzw(str2);
            zzv(zzmVar);
            zzx(zzmVar);
            Location location = zzmVar.f20182k;
            zzy(str2, zzmVar);
            new g(zzrVar.f20188e, zzrVar.b, zzrVar.f20185a);
            zzbrqVar.onFailure(new com.google.android.gms.ads.a(7, rtbAdapter.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads", null));
        } catch (Throwable th) {
            e.d("Adapter failed to render interscroller ad.", th);
            zzbpi.zza(aVar, th, "adapter.loadRtbInterscrollerAd");
            h.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzl(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbrb zzbrbVar, zzbpr zzbprVar) throws RemoteException {
        try {
            zzbrr zzbrrVar = new zzbrr(this, zzbrbVar, zzbprVar);
            RtbAdapter rtbAdapter = this.zza;
            zzw(str2);
            zzv(zzmVar);
            zzx(zzmVar);
            Location location = zzmVar.f20182k;
            zzy(str2, zzmVar);
            rtbAdapter.loadRtbInterstitialAd(new l(), zzbrrVar);
        } catch (Throwable th) {
            e.d("Adapter failed to render interstitial ad.", th);
            zzbpi.zza(aVar, th, "adapter.loadRtbInterstitialAd");
            h.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzm(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbre zzbreVar, zzbpr zzbprVar) throws RemoteException {
        zzn(str, str2, zzmVar, aVar, zzbreVar, zzbprVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzn(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbre zzbreVar, zzbpr zzbprVar, zzbfv zzbfvVar) throws RemoteException {
        try {
            zzbrs zzbrsVar = new zzbrs(this, zzbreVar, zzbprVar);
            RtbAdapter rtbAdapter = this.zza;
            zzw(str2);
            zzv(zzmVar);
            zzx(zzmVar);
            Location location = zzmVar.f20182k;
            zzy(str2, zzmVar);
            rtbAdapter.loadRtbNativeAdMapper(new n(), zzbrsVar);
        } catch (Throwable th) {
            e.d("Adapter failed to render native ad.", th);
            zzbpi.zza(aVar, th, "adapter.loadRtbNativeAdMapper");
            String message = th.getMessage();
            if (TextUtils.isEmpty(message) || !message.equals("Method is not found")) {
                h.c();
                return;
            }
            try {
                zzbrt zzbrtVar = new zzbrt(this, zzbreVar, zzbprVar);
                RtbAdapter rtbAdapter2 = this.zza;
                zzw(str2);
                zzv(zzmVar);
                zzx(zzmVar);
                Location location2 = zzmVar.f20182k;
                zzy(str2, zzmVar);
                rtbAdapter2.loadRtbNativeAd(new n(), zzbrtVar);
            } catch (Throwable th2) {
                e.d("Adapter failed to render native ad.", th2);
                zzbpi.zza(aVar, th2, "adapter.loadRtbNativeAd");
                h.c();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzo(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbrh zzbrhVar, zzbpr zzbprVar) throws RemoteException {
        try {
            zzbrw zzbrwVar = new zzbrw(this, zzbrhVar, zzbprVar);
            RtbAdapter rtbAdapter = this.zza;
            zzw(str2);
            zzv(zzmVar);
            zzx(zzmVar);
            Location location = zzmVar.f20182k;
            zzy(str2, zzmVar);
            rtbAdapter.loadRtbRewardedInterstitialAd(new q(), zzbrwVar);
        } catch (Throwable th) {
            e.d("Adapter failed to render rewarded interstitial ad.", th);
            zzbpi.zza(aVar, th, "adapter.loadRtbRewardedInterstitialAd");
            h.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzp(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbrh zzbrhVar, zzbpr zzbprVar) throws RemoteException {
        try {
            zzbrw zzbrwVar = new zzbrw(this, zzbrhVar, zzbprVar);
            RtbAdapter rtbAdapter = this.zza;
            zzw(str2);
            zzv(zzmVar);
            zzx(zzmVar);
            Location location = zzmVar.f20182k;
            zzy(str2, zzmVar);
            rtbAdapter.loadRtbRewardedAd(new q(), zzbrwVar);
        } catch (Throwable th) {
            e.d("Adapter failed to render rewarded ad.", th);
            zzbpi.zza(aVar, th, "adapter.loadRtbRewardedAd");
            h.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzq(String str) {
        this.zze = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final boolean zzr(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final boolean zzs(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final boolean zzt(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        return false;
    }
}
