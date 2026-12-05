package com.google.android.gms.internal.ads;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.facebook.appevents.h;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.client.o;
import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.c;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.f;
import com.google.android.gms.ads.mediation.g;
import com.google.android.gms.ads.mediation.j;
import com.google.android.gms.ads.mediation.k;
import com.google.android.gms.ads.mediation.l;
import com.google.android.gms.ads.mediation.n;
import com.google.android.gms.ads.mediation.p;
import com.google.android.gms.ads.mediation.q;
import com.google.android.gms.ads.mediation.r;
import com.google.android.gms.ads.mediation.t;
import com.google.android.gms.dynamic.b;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbqm extends zzbpn {
    private final Object zza;
    private zzbqo zzb;
    private zzbwi zzc;
    private com.google.android.gms.dynamic.a zzd;
    private View zze;
    private k zzf;
    private t zzg;
    private r zzh;
    private p zzi;
    private j zzj;
    private f zzk;
    private final String zzl = "";

    public zzbqm(@NonNull com.google.android.gms.ads.mediation.a aVar) {
        this.zza = aVar;
    }

    private final Bundle zzV(zzm zzmVar) {
        Bundle bundle;
        Bundle bundle2 = zzmVar.f20184m;
        return (bundle2 == null || (bundle = bundle2.getBundle(this.zza.getClass().getName())) == null) ? new Bundle() : bundle;
    }

    private final Bundle zzW(String str, zzm zzmVar, String str2) throws RemoteException {
        e.b("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle2 = new Bundle();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle2.putString(next, jSONObject.getString(next));
                }
                bundle = bundle2;
            }
            if (this.zza instanceof AdMobAdapter) {
                bundle.putString("adJson", str2);
                if (zzmVar != null) {
                    bundle.putInt("tagForChildDirectedTreatment", zzmVar.f20178g);
                }
            }
            bundle.remove("max_ad_content_rating");
            return bundle;
        } catch (Throwable th) {
            e.d("", th);
            h.c();
            return null;
        }
    }

    private static final boolean zzX(zzm zzmVar) {
        if (zzmVar.f20177f) {
            return true;
        }
        c cVar = u.f20132e.f20133a;
        return c.j();
    }

    private static final String zzY(String str, zzm zzmVar) {
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return zzmVar.u;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzA(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, zzbpr zzbprVar) throws RemoteException {
        Object obj = this.zza;
        if (!(obj instanceof com.google.android.gms.ads.mediation.a)) {
            e.e(com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            h.c();
            return;
        }
        e.b("Requesting rewarded ad from adapter.");
        try {
            zzbqk zzbqkVar = new zzbqk(this, zzbprVar);
            zzW(str, zzmVar, null);
            zzV(zzmVar);
            zzX(zzmVar);
            Location location = zzmVar.f20182k;
            zzY(str, zzmVar);
            ((com.google.android.gms.ads.mediation.a) obj).loadRewardedAd(new q(), zzbqkVar);
        } catch (Exception e2) {
            e.d("", e2);
            zzbpi.zza(aVar, e2, "adapter.loadRewardedAd");
            h.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzB(zzm zzmVar, String str, String str2) throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof com.google.android.gms.ads.mediation.a) {
            zzA(this.zzd, zzmVar, str, new zzbqp((com.google.android.gms.ads.mediation.a) obj, this.zzc));
            return;
        }
        e.e(com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        h.c();
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzC(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, zzbpr zzbprVar) throws RemoteException {
        Object obj = this.zza;
        if (!(obj instanceof com.google.android.gms.ads.mediation.a)) {
            e.e(com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            h.c();
            return;
        }
        e.b("Requesting rewarded interstitial ad from adapter.");
        try {
            zzbqk zzbqkVar = new zzbqk(this, zzbprVar);
            zzW(str, zzmVar, null);
            zzV(zzmVar);
            zzX(zzmVar);
            Location location = zzmVar.f20182k;
            zzY(str, zzmVar);
            ((com.google.android.gms.ads.mediation.a) obj).loadRewardedInterstitialAd(new q(), zzbqkVar);
        } catch (Exception e2) {
            zzbpi.zza(aVar, e2, "adapter.loadRewardedInterstitialAd");
            h.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzD(com.google.android.gms.dynamic.a aVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzE() throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof com.google.android.gms.ads.mediation.e) {
            try {
                ((com.google.android.gms.ads.mediation.e) obj).onPause();
            } catch (Throwable th) {
                e.d("", th);
                h.c();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzF() throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof com.google.android.gms.ads.mediation.e) {
            try {
                ((com.google.android.gms.ads.mediation.e) obj).onResume();
            } catch (Throwable th) {
                e.d("", th);
                h.c();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzG(boolean z) throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                ((AbstractAdViewAdapter) obj).onImmersiveModeUpdated(z);
                return;
            } catch (Throwable th) {
                e.d("", th);
                return;
            }
        }
        e.b(AbstractAdViewAdapter.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzH(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof com.google.android.gms.ads.mediation.a) {
            e.b("Show app open ad from adapter.");
            e.c("Can not show null mediation app open ad.");
            throw new RemoteException();
        }
        e.e(com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzI() throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof MediationInterstitialAdapter) {
            e.b("Showing interstitial from adapter.");
            try {
                ((MediationInterstitialAdapter) obj).showInterstitial();
                return;
            } catch (Throwable th) {
                e.d("", th);
                h.c();
                return;
            }
        }
        e.e(MediationInterstitialAdapter.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        h.c();
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzJ(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Object obj = this.zza;
        if ((obj instanceof com.google.android.gms.ads.mediation.a) || (obj instanceof MediationInterstitialAdapter)) {
            if (obj instanceof MediationInterstitialAdapter) {
                zzI();
                return;
            }
            e.b("Show interstitial ad from adapter.");
            e.c("Can not show null mediation interstitial ad.");
            h.c();
            return;
        }
        e.e(MediationInterstitialAdapter.class.getCanonicalName() + " or " + com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        h.c();
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzK(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof com.google.android.gms.ads.mediation.a) {
            e.b("Show rewarded ad from adapter.");
            e.c("Can not show null mediation rewarded ad.");
            throw new RemoteException();
        }
        e.e(com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzL() throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof com.google.android.gms.ads.mediation.a) {
            e.c("Can not show null mediated rewarded ad.");
            throw new RemoteException();
        }
        e.e(com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final boolean zzM() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final boolean zzN() throws RemoteException {
        Object obj = this.zza;
        if ((obj instanceof com.google.android.gms.ads.mediation.a) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            return this.zzc != null;
        }
        e.e(com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        h.c();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbpw zzO() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbpx zzP() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final Bundle zze() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final Bundle zzf() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final Bundle zzg() {
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final v1 zzh() {
        Object obj = this.zza;
        if (obj instanceof AbstractAdViewAdapter) {
            try {
                return ((AbstractAdViewAdapter) obj).getVideoController();
            } catch (Throwable th) {
                e.d("", th);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbha zzi() {
        zzbhb zzbhbVarZzc;
        zzbqo zzbqoVar = this.zzb;
        if (zzbqoVar == null || (zzbhbVarZzc = zzbqoVar.zzc()) == null) {
            return null;
        }
        return zzbhbVarZzc.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbpu zzj() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbqa zzk() {
        t tVar;
        t tVarZza;
        Object obj = this.zza;
        if (!(obj instanceof MediationNativeAdapter)) {
            if (!(obj instanceof com.google.android.gms.ads.mediation.a) || (tVar = this.zzg) == null) {
                return null;
            }
            return new zzbqs(tVar);
        }
        zzbqo zzbqoVar = this.zzb;
        if (zzbqoVar == null || (tVarZza = zzbqoVar.zza()) == null) {
            return null;
        }
        return new zzbqs(tVarZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbrz zzl() {
        Object obj = this.zza;
        if (!(obj instanceof com.google.android.gms.ads.mediation.a)) {
            return null;
        }
        ((com.google.android.gms.ads.mediation.a) obj).getVersionInfo();
        return zzbrz.zza(null);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbrz zzm() {
        Object obj = this.zza;
        if (!(obj instanceof com.google.android.gms.ads.mediation.a)) {
            return null;
        }
        ((com.google.android.gms.ads.mediation.a) obj).getSDKVersionInfo();
        return zzbrz.zza(null);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final com.google.android.gms.dynamic.a zzn() throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof MediationBannerAdapter) {
            try {
                return new b(((MediationBannerAdapter) obj).getBannerView());
            } catch (Throwable th) {
                e.d("", th);
                h.c();
                return null;
            }
        }
        if (obj instanceof com.google.android.gms.ads.mediation.a) {
            return new b(this.zze);
        }
        e.e(MediationBannerAdapter.class.getCanonicalName() + " or " + com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        h.c();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzo() throws RemoteException {
        Object obj = this.zza;
        if (obj instanceof com.google.android.gms.ads.mediation.e) {
            try {
                ((com.google.android.gms.ads.mediation.e) obj).onDestroy();
            } catch (Throwable th) {
                e.d("", th);
                h.c();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzp(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, zzbwi zzbwiVar, String str2) throws RemoteException {
        Object obj = this.zza;
        if ((obj instanceof com.google.android.gms.ads.mediation.a) || Objects.equals(obj.getClass().getCanonicalName(), "com.google.ads.mediation.admob.AdMobAdapter")) {
            this.zzd = aVar;
            this.zzc = zzbwiVar;
            zzbwiVar.zzl(new b(obj));
            return;
        }
        e.e(com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
        h.c();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzq(com.google.android.gms.dynamic.a aVar, zzbly zzblyVar, List list) throws RemoteException {
        Object obj = this.zza;
        if (!(obj instanceof com.google.android.gms.ads.mediation.a)) {
            h.c();
            return;
        }
        zzbqf zzbqfVar = new zzbqf(this, zzblyVar);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((zzbme) it.next()).zza;
            AdFormat adFormat = null;
            switch (str.hashCode()) {
                case -1396342996:
                    if (str.equals("banner")) {
                        adFormat = AdFormat.BANNER;
                    }
                    break;
                case -1052618729:
                    if (str.equals("native")) {
                        adFormat = AdFormat.NATIVE;
                    }
                    break;
                case -239580146:
                    if (str.equals("rewarded")) {
                        adFormat = AdFormat.REWARDED;
                    }
                    break;
                case 604727084:
                    if (str.equals("interstitial")) {
                        adFormat = AdFormat.INTERSTITIAL;
                    }
                    break;
                case 1167692200:
                    if (str.equals(FirebaseAnalytics.Event.APP_OPEN)) {
                        adFormat = AdFormat.APP_OPEN_AD;
                    }
                    break;
                case 1778294298:
                    if (str.equals("app_open_ad")) {
                        if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzme)).booleanValue()) {
                            adFormat = AdFormat.APP_OPEN_AD;
                        }
                    }
                    break;
                case 1911491517:
                    if (str.equals("rewarded_interstitial")) {
                        adFormat = AdFormat.REWARDED_INTERSTITIAL;
                    }
                    break;
            }
            if (adFormat != null) {
                arrayList.add(new o(1));
            }
        }
        ((com.google.android.gms.ads.mediation.a) obj).initialize((Context) b.k(aVar), zzbqfVar, arrayList);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzr(com.google.android.gms.dynamic.a aVar, zzbwi zzbwiVar, List list) throws RemoteException {
        e.e("Could not initialize rewarded video adapter.");
        throw new RemoteException();
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzs(zzm zzmVar, String str) throws RemoteException {
        zzB(zzmVar, str, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzt(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, zzbpr zzbprVar) throws RemoteException {
        Object obj = this.zza;
        if (!(obj instanceof com.google.android.gms.ads.mediation.a)) {
            e.e(com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            h.c();
            return;
        }
        e.b("Requesting app open ad from adapter.");
        try {
            zzbql zzbqlVar = new zzbql(this, zzbprVar);
            zzW(str, zzmVar, null);
            zzV(zzmVar);
            zzX(zzmVar);
            Location location = zzmVar.f20182k;
            zzY(str, zzmVar);
            ((com.google.android.gms.ads.mediation.a) obj).loadAppOpenAd(new g(), zzbqlVar);
        } catch (Exception e2) {
            e.d("", e2);
            zzbpi.zza(aVar, e2, "adapter.loadAppOpenAd");
            h.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzu(com.google.android.gms.dynamic.a aVar, zzr zzrVar, zzm zzmVar, String str, zzbpr zzbprVar) throws RemoteException {
        zzv(aVar, zzrVar, zzmVar, str, null, zzbprVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzv(com.google.android.gms.dynamic.a aVar, zzr zzrVar, zzm zzmVar, String str, String str2, zzbpr zzbprVar) throws RemoteException {
        com.google.android.gms.ads.g gVar;
        Object obj = this.zza;
        boolean z = obj instanceof MediationBannerAdapter;
        if (!z && !(obj instanceof com.google.android.gms.ads.mediation.a)) {
            e.e(MediationBannerAdapter.class.getCanonicalName() + " or " + com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            h.c();
            return;
        }
        e.b("Requesting banner ad from adapter.");
        boolean z2 = zzrVar.n;
        int i2 = zzrVar.b;
        int i3 = zzrVar.f20188e;
        if (z2) {
            com.google.android.gms.ads.g gVar2 = new com.google.android.gms.ads.g(i3, i2);
            gVar2.f20038d = true;
            gVar2.f20039e = i2;
            gVar = gVar2;
        } else {
            gVar = new com.google.android.gms.ads.g(i3, i2, zzrVar.f20185a);
        }
        if (z) {
            try {
                MediationBannerAdapter mediationBannerAdapter = (MediationBannerAdapter) obj;
                List list = zzmVar.f20176e;
                HashSet hashSet = list != null ? new HashSet(list) : null;
                long j2 = zzmVar.b;
                zzbqd zzbqdVar = new zzbqd(j2 == -1 ? null : new Date(j2), zzmVar.f20175d, hashSet, zzmVar.f20182k, zzX(zzmVar), zzmVar.f20178g, zzmVar.r, zzmVar.t, zzY(str, zzmVar));
                Bundle bundle = zzmVar.f20184m;
                mediationBannerAdapter.requestBannerAd((Context) b.k(aVar), new zzbqo(zzbprVar), zzW(str, zzmVar, str2), gVar, zzbqdVar, bundle != null ? bundle.getBundle(mediationBannerAdapter.getClass().getName()) : null);
                return;
            } catch (Throwable th) {
                e.d("", th);
                zzbpi.zza(aVar, th, "adapter.requestBannerAd");
                h.c();
                return;
            }
        }
        Object obj2 = this.zza;
        if (obj2 instanceof com.google.android.gms.ads.mediation.a) {
            try {
                zzbqg zzbqgVar = new zzbqg(this, zzbprVar);
                zzW(str, zzmVar, str2);
                zzV(zzmVar);
                zzX(zzmVar);
                Location location = zzmVar.f20182k;
                zzY(str, zzmVar);
                ((com.google.android.gms.ads.mediation.a) obj2).loadBannerAd(new com.google.android.gms.ads.mediation.h(), zzbqgVar);
            } catch (Throwable th2) {
                e.d("", th2);
                zzbpi.zza(aVar, th2, "adapter.loadBannerAd");
                h.c();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzw(com.google.android.gms.dynamic.a aVar, zzr zzrVar, zzm zzmVar, String str, String str2, zzbpr zzbprVar) throws RemoteException {
        Object obj = this.zza;
        if (!(obj instanceof com.google.android.gms.ads.mediation.a)) {
            e.e(com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            h.c();
            return;
        }
        e.b("Requesting interscroller ad from adapter.");
        try {
            com.google.android.gms.ads.mediation.a aVar2 = (com.google.android.gms.ads.mediation.a) obj;
            zzbqe zzbqeVar = new zzbqe(this, zzbprVar, aVar2);
            zzW(str, zzmVar, str2);
            zzV(zzmVar);
            zzX(zzmVar);
            Location location = zzmVar.f20182k;
            zzY(str, zzmVar);
            int i2 = zzrVar.f20188e;
            int i3 = zzrVar.b;
            com.google.android.gms.ads.g gVar = new com.google.android.gms.ads.g(i2, i3);
            gVar.f20040f = true;
            gVar.f20041g = i3;
            zzbqeVar.onFailure(new com.google.android.gms.ads.a(7, aVar2.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads", null));
        } catch (Exception e2) {
            e.d("", e2);
            zzbpi.zza(aVar, e2, "adapter.loadInterscrollerAd");
            h.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzx(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, zzbpr zzbprVar) throws RemoteException {
        zzy(aVar, zzmVar, str, null, zzbprVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzy(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, String str2, zzbpr zzbprVar) throws RemoteException {
        Object obj = this.zza;
        boolean z = obj instanceof MediationInterstitialAdapter;
        if (!z && !(obj instanceof com.google.android.gms.ads.mediation.a)) {
            e.e(MediationInterstitialAdapter.class.getCanonicalName() + " or " + com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            h.c();
            return;
        }
        e.b("Requesting interstitial ad from adapter.");
        if (z) {
            try {
                MediationInterstitialAdapter mediationInterstitialAdapter = (MediationInterstitialAdapter) obj;
                List list = zzmVar.f20176e;
                HashSet hashSet = list != null ? new HashSet(list) : null;
                long j2 = zzmVar.b;
                zzbqd zzbqdVar = new zzbqd(j2 == -1 ? null : new Date(j2), zzmVar.f20175d, hashSet, zzmVar.f20182k, zzX(zzmVar), zzmVar.f20178g, zzmVar.r, zzmVar.t, zzY(str, zzmVar));
                Bundle bundle = zzmVar.f20184m;
                mediationInterstitialAdapter.requestInterstitialAd((Context) b.k(aVar), new zzbqo(zzbprVar), zzW(str, zzmVar, str2), zzbqdVar, bundle != null ? bundle.getBundle(mediationInterstitialAdapter.getClass().getName()) : null);
                return;
            } catch (Throwable th) {
                e.d("", th);
                zzbpi.zza(aVar, th, "adapter.requestInterstitialAd");
                h.c();
                return;
            }
        }
        Object obj2 = this.zza;
        if (obj2 instanceof com.google.android.gms.ads.mediation.a) {
            try {
                zzbqh zzbqhVar = new zzbqh(this, zzbprVar);
                zzW(str, zzmVar, str2);
                zzV(zzmVar);
                zzX(zzmVar);
                Location location = zzmVar.f20182k;
                zzY(str, zzmVar);
                ((com.google.android.gms.ads.mediation.a) obj2).loadInterstitialAd(new l(), zzbqhVar);
            } catch (Throwable th2) {
                e.d("", th2);
                zzbpi.zza(aVar, th2, "adapter.loadInterstitialAd");
                h.c();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzz(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, String str2, zzbpr zzbprVar, zzbfv zzbfvVar, List list) throws RemoteException {
        Object obj = this.zza;
        boolean z = obj instanceof MediationNativeAdapter;
        if (!z && !(obj instanceof com.google.android.gms.ads.mediation.a)) {
            e.e(MediationNativeAdapter.class.getCanonicalName() + " or " + com.google.android.gms.ads.mediation.a.class.getCanonicalName() + " #009 Class mismatch: " + obj.getClass().getCanonicalName());
            h.c();
            return;
        }
        e.b("Requesting native ad from adapter.");
        if (z) {
            try {
                MediationNativeAdapter mediationNativeAdapter = (MediationNativeAdapter) obj;
                List list2 = zzmVar.f20176e;
                HashSet hashSet = list2 != null ? new HashSet(list2) : null;
                long j2 = zzmVar.b;
                zzbqr zzbqrVar = new zzbqr(j2 == -1 ? null : new Date(j2), zzmVar.f20175d, hashSet, zzmVar.f20182k, zzX(zzmVar), zzmVar.f20178g, zzbfvVar, list, zzmVar.r, zzmVar.t, zzY(str, zzmVar));
                Bundle bundle = zzmVar.f20184m;
                Bundle bundle2 = bundle != null ? bundle.getBundle(mediationNativeAdapter.getClass().getName()) : null;
                this.zzb = new zzbqo(zzbprVar);
                mediationNativeAdapter.requestNativeAd((Context) b.k(aVar), this.zzb, zzW(str, zzmVar, str2), zzbqrVar, bundle2);
                return;
            } catch (Throwable th) {
                e.d("", th);
                zzbpi.zza(aVar, th, "adapter.requestNativeAd");
                h.c();
                return;
            }
        }
        Object obj2 = this.zza;
        if (obj2 instanceof com.google.android.gms.ads.mediation.a) {
            try {
                zzbqj zzbqjVar = new zzbqj(this, zzbprVar);
                zzW(str, zzmVar, str2);
                zzV(zzmVar);
                zzX(zzmVar);
                Location location = zzmVar.f20182k;
                zzY(str, zzmVar);
                ((com.google.android.gms.ads.mediation.a) obj2).loadNativeAdMapper(new n(), zzbqjVar);
            } catch (Throwable th2) {
                e.d("", th2);
                zzbpi.zza(aVar, th2, "adapter.loadNativeAdMapper");
                String message = th2.getMessage();
                if (TextUtils.isEmpty(message) || !message.equals("Method is not found")) {
                    h.c();
                    return;
                }
                try {
                    com.google.android.gms.ads.mediation.a aVar2 = (com.google.android.gms.ads.mediation.a) this.zza;
                    zzbqi zzbqiVar = new zzbqi(this, zzbprVar);
                    zzW(str, zzmVar, str2);
                    zzV(zzmVar);
                    zzX(zzmVar);
                    Location location2 = zzmVar.f20182k;
                    zzY(str, zzmVar);
                    aVar2.loadNativeAd(new n(), zzbqiVar);
                } catch (Throwable th3) {
                    e.d("", th3);
                    zzbpi.zza(aVar, th3, "adapter.loadNativeAd");
                    h.c();
                }
            }
        }
    }

    public zzbqm(@NonNull com.google.android.gms.ads.mediation.e eVar) {
        this.zza = eVar;
    }
}
