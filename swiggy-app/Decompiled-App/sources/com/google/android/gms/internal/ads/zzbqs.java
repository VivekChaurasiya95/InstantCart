package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.formats.e;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.ads.mediation.t;
import com.google.android.gms.ads.w;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbqs extends zzbpz {
    private final t zza;

    public zzbqs(t tVar) {
        this.zza = tVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final boolean zzA() {
        return this.zza.n;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final boolean zzB() {
        return this.zza.f20242m;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final double zze() {
        Double d2 = this.zza.f20236g;
        if (d2 != null) {
            return d2.doubleValue();
        }
        return -1.0d;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final float zzf() {
        this.zza.getClass();
        return b.DEFAULT_ASPECT_RATIO;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final float zzg() {
        this.zza.getClass();
        return b.DEFAULT_ASPECT_RATIO;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final float zzh() {
        this.zza.getClass();
        return b.DEFAULT_ASPECT_RATIO;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final Bundle zzi() {
        return this.zza.f20241l;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final v1 zzj() {
        v1 v1Var;
        w wVar = this.zza.f20239j;
        if (wVar == null) {
            return null;
        }
        synchronized (wVar.f20269a) {
            v1Var = wVar.b;
        }
        return v1Var;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final zzbfz zzk() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final zzbgg zzl() {
        com.google.android.gms.ads.formats.b bVar = this.zza.f20233d;
        if (bVar != null) {
            return new zzbft(bVar.getDrawable(), bVar.getUri(), bVar.getScale(), bVar.zzb(), bVar.zza());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final com.google.android.gms.dynamic.a zzm() {
        this.zza.getClass();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final com.google.android.gms.dynamic.a zzn() {
        this.zza.getClass();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final com.google.android.gms.dynamic.a zzo() {
        Object obj = this.zza.f20240k;
        if (obj == null) {
            return null;
        }
        return new com.google.android.gms.dynamic.b(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzp() {
        return this.zza.f20235f;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzq() {
        return this.zza.f20232c;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzr() {
        return this.zza.f20234e;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzs() {
        return this.zza.f20231a;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzt() {
        return this.zza.f20238i;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final String zzu() {
        return this.zza.f20237h;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final List zzv() {
        List<com.google.android.gms.ads.formats.b> list = this.zza.b;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (com.google.android.gms.ads.formats.b bVar : list) {
                arrayList.add(new zzbft(bVar.getDrawable(), bVar.getUri(), bVar.getScale(), bVar.zzb(), bVar.zza()));
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final void zzw(com.google.android.gms.dynamic.a aVar) {
        this.zza.getClass();
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final void zzx() {
        this.zza.getClass();
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final void zzy(com.google.android.gms.dynamic.a aVar, com.google.android.gms.dynamic.a aVar2, com.google.android.gms.dynamic.a aVar3) {
        View view = (View) com.google.android.gms.dynamic.b.k(aVar);
        ((com.google.ads.mediation.a) this.zza).getClass();
        if (e.f20033a.get(view) == null) {
            return;
        }
        defpackage.e.c();
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final void zzz(com.google.android.gms.dynamic.a aVar) {
        this.zza.getClass();
    }
}
