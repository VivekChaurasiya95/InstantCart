package com.google.android.gms.maps;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.transition.o;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzc;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class MapView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f21180a;

    public MapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21180a = new l(this, context, GoogleMapOptions.a(context, attributeSet));
        setClickable(true);
    }

    public final void a(i iVar) {
        c0.e("getMapAsync() must be called on the main thread");
        l lVar = this.f21180a;
        io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) lVar.f21193a;
        if (cVar != null) {
            cVar.Q(iVar);
        } else {
            ((ArrayList) lVar.f21200i).add(iVar);
        }
    }

    public final void b(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            l lVar = this.f21180a;
            lVar.getClass();
            lVar.f(bundle, new com.google.android.gms.dynamic.e(lVar, bundle));
            if (((io.ktor.client.plugins.api.c) lVar.f21193a) == null) {
                l.b(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void c() {
        l lVar = this.f21180a;
        io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) lVar.f21193a;
        if (cVar == null) {
            lVar.d(1);
            return;
        }
        try {
            com.google.android.gms.maps.internal.e eVar = (com.google.android.gms.maps.internal.e) cVar.f85983c;
            eVar.zzc(5, eVar.zza());
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void d() {
        io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) this.f21180a.f21193a;
        if (cVar != null) {
            try {
                com.google.android.gms.maps.internal.e eVar = (com.google.android.gms.maps.internal.e) cVar.f85983c;
                eVar.zzc(6, eVar.zza());
            } catch (RemoteException e2) {
                com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            }
        }
    }

    public final void e() {
        l lVar = this.f21180a;
        io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) lVar.f21193a;
        if (cVar == null) {
            lVar.d(5);
            return;
        }
        try {
            com.google.android.gms.maps.internal.e eVar = (com.google.android.gms.maps.internal.e) cVar.f85983c;
            eVar.zzc(4, eVar.zza());
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void f() {
        l lVar = this.f21180a;
        lVar.getClass();
        lVar.f(null, new com.google.android.gms.dynamic.f(lVar, 1));
    }

    public final void g(Bundle bundle) {
        l lVar = this.f21180a;
        io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) lVar.f21193a;
        if (cVar == null) {
            Bundle bundle2 = (Bundle) lVar.b;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
                return;
            }
            return;
        }
        try {
            Bundle bundle3 = new Bundle();
            o.M(bundle, bundle3);
            com.google.android.gms.maps.internal.e eVar = (com.google.android.gms.maps.internal.e) cVar.f85983c;
            Parcel parcelZza = eVar.zza();
            zzc.zze(parcelZza, bundle3);
            Parcel parcelZzJ = eVar.zzJ(7, parcelZza);
            if (parcelZzJ.readInt() != 0) {
                bundle3.readFromParcel(parcelZzJ);
            }
            parcelZzJ.recycle();
            o.M(bundle3, bundle);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void h() {
        l lVar = this.f21180a;
        lVar.getClass();
        lVar.f(null, new com.google.android.gms.dynamic.f(lVar, 0));
    }

    public final void i() {
        l lVar = this.f21180a;
        io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) lVar.f21193a;
        if (cVar == null) {
            lVar.d(4);
            return;
        }
        try {
            com.google.android.gms.maps.internal.e eVar = (com.google.android.gms.maps.internal.e) cVar.f85983c;
            eVar.zzc(13, eVar.zza());
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public MapView(Context context) {
        super(context);
        this.f21180a = new l(this, context, null);
        setClickable(true);
    }

    public MapView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f21180a = new l(this, context, GoogleMapOptions.a(context, attributeSet));
        setClickable(true);
    }

    public MapView(Context context, GoogleMapOptions googleMapOptions) {
        super(context);
        this.f21180a = new l(this, context, googleMapOptions);
        setClickable(true);
    }
}
