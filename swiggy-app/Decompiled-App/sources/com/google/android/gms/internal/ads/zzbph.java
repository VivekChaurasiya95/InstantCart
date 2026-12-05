package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.facebook.appevents.h;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.customevent.CustomEventAdapter;
import com.google.android.gms.ads.mediation.e;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbph extends zzbpk {
    @Override // com.google.android.gms.internal.ads.zzbpl
    public final zzbpo zzb(String str) throws RemoteException {
        try {
            try {
                Class<?> cls = Class.forName(str, false, zzbph.class.getClassLoader());
                if (e.class.isAssignableFrom(cls)) {
                    return new zzbqm((e) cls.getDeclaredConstructor(null).newInstance(null));
                }
                if (com.google.android.gms.ads.mediation.a.class.isAssignableFrom(cls)) {
                    return new zzbqm((com.google.android.gms.ads.mediation.a) cls.getDeclaredConstructor(null).newInstance(null));
                }
                com.google.android.gms.ads.internal.util.client.e.e("Could not instantiate mediation adapter: " + str + " (not a valid adapter).");
                throw new RemoteException();
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.util.client.e.f("Could not instantiate mediation adapter: " + str + ". ", th);
                h.c();
                return null;
            }
        } catch (Throwable unused) {
            com.google.android.gms.ads.internal.util.client.e.b("Reflection failed, retrying using direct instantiation");
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                return new zzbqm(new AdMobAdapter());
            }
            if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                return new zzbqm(new CustomEventAdapter());
            }
            h.c();
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpl
    public final zzbrk zzc(String str) throws RemoteException {
        try {
            return new zzbrx((RtbAdapter) Class.forName(str, false, zzbro.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
        } catch (Throwable unused) {
            h.c();
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpl
    public final boolean zzd(String str) throws RemoteException {
        try {
            return com.google.android.gms.ads.mediation.a.class.isAssignableFrom(Class.forName(str, false, zzbph.class.getClassLoader()));
        } catch (Throwable unused) {
            com.google.android.gms.ads.internal.util.client.e.e("Could not load custom event implementation class as Adapter: " + str + ", assuming old custom event implementation.");
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpl
    public final boolean zze(String str) throws RemoteException {
        try {
            return com.google.android.gms.ads.mediation.customevent.a.class.isAssignableFrom(Class.forName(str, false, zzbph.class.getClassLoader()));
        } catch (Throwable unused) {
            com.google.android.gms.ads.internal.util.client.e.e("Could not load custom event implementation class: " + str + ", trying Adapter implementation class.");
            return false;
        }
    }
}
