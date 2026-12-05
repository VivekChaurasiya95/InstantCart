package com.google.maps.android.compose;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.MapView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends androidx.compose.runtime.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.maps.g f23411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f23412e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(com.google.android.gms.maps.g gVar, MapView mapView) {
        super(p.f23419a);
        gVar.getClass();
        mapView.getClass();
        this.f23411d = gVar;
        this.f23412e = new ArrayList();
        l lVar = new l(this);
        com.google.android.gms.maps.internal.d dVar = gVar.f21190a;
        try {
            com.google.android.gms.maps.k kVar = new com.google.android.gms.maps.k(lVar);
            Parcel parcelZza = dVar.zza();
            zzc.zzg(parcelZza, kVar);
            dVar.zzc(89, parcelZza);
            try {
                com.google.android.gms.maps.k kVar2 = new com.google.android.gms.maps.k(new l(this), (short) 0);
                Parcel parcelZza2 = dVar.zza();
                zzc.zzg(parcelZza2, kVar2);
                dVar.zzc(83, parcelZza2);
                try {
                    com.google.android.gms.maps.k kVar3 = new com.google.android.gms.maps.k(new l(this), (byte) 0, false);
                    Parcel parcelZza3 = dVar.zza();
                    zzc.zzg(parcelZza3, kVar3);
                    dVar.zzc(85, parcelZza3);
                    try {
                        com.google.android.gms.maps.k kVar4 = new com.google.android.gms.maps.k(new l(this), (byte) 0, (byte) 0);
                        Parcel parcelZza4 = dVar.zza();
                        zzc.zzg(parcelZza4, kVar4);
                        dVar.zzc(87, parcelZza4);
                        gVar.p(new l(this));
                        try {
                            com.google.android.gms.maps.k kVar5 = new com.google.android.gms.maps.k(new l(this), (byte) 0);
                            Parcel parcelZza5 = dVar.zza();
                            zzc.zzg(parcelZza5, kVar5);
                            dVar.zzc(32, parcelZza5);
                            try {
                                com.google.android.gms.maps.k kVar6 = new com.google.android.gms.maps.k(new l(this), 0);
                                Parcel parcelZza6 = dVar.zza();
                                zzc.zzg(parcelZza6, kVar6);
                                dVar.zzc(86, parcelZza6);
                                try {
                                    com.google.android.gms.maps.k kVar7 = new com.google.android.gms.maps.k(new l(this), (char) 0);
                                    Parcel parcelZza7 = dVar.zza();
                                    zzc.zzg(parcelZza7, kVar7);
                                    dVar.zzc(84, parcelZza7);
                                    try {
                                        com.google.android.gms.maps.k kVar8 = new com.google.android.gms.maps.k(new com.google.android.material.internal.l(this, 6));
                                        Parcel parcelZza8 = dVar.zza();
                                        zzc.zzg(parcelZza8, kVar8);
                                        dVar.zzc(31, parcelZza8);
                                        try {
                                            com.google.android.gms.maps.k kVar9 = new com.google.android.gms.maps.k(new f(mapView, new MapApplier$attachClickListeners$10(this)));
                                            Parcel parcelZza9 = dVar.zza();
                                            zzc.zzg(parcelZza9, kVar9);
                                            dVar.zzc(33, parcelZza9);
                                        } catch (RemoteException e2) {
                                            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                                            throw null;
                                        }
                                    } catch (RemoteException e3) {
                                        com.google.android.exoplayer2.extractor.mp3.d.i(e3);
                                        throw null;
                                    }
                                } catch (RemoteException e4) {
                                    com.google.android.exoplayer2.extractor.mp3.d.i(e4);
                                    throw null;
                                }
                            } catch (RemoteException e5) {
                                com.google.android.exoplayer2.extractor.mp3.d.i(e5);
                                throw null;
                            }
                        } catch (RemoteException e6) {
                            com.google.android.exoplayer2.extractor.mp3.d.i(e6);
                            throw null;
                        }
                    } catch (RemoteException e7) {
                        com.google.android.exoplayer2.extractor.mp3.d.i(e7);
                        throw null;
                    }
                } catch (RemoteException e8) {
                    com.google.android.exoplayer2.extractor.mp3.d.i(e8);
                    throw null;
                }
            } catch (RemoteException e9) {
                com.google.android.exoplayer2.extractor.mp3.d.i(e9);
                throw null;
            }
        } catch (RemoteException e10) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e10);
            throw null;
        }
    }

    @Override // androidx.compose.runtime.b
    public final void a(int i2, int i3, int i4) {
        int i5 = i2 > i3 ? i3 : i3 - i4;
        ArrayList arrayList = this.f23412e;
        if (i4 != 1) {
            List listSubList = arrayList.subList(i2, i4 + i2);
            ArrayList arrayListG0 = CollectionsKt.G0(listSubList);
            listSubList.clear();
            arrayList.addAll(i5, arrayListG0);
            return;
        }
        if (i2 == i3 + 1 || i2 == i3 - 1) {
            arrayList.set(i2, arrayList.set(i3, arrayList.get(i2)));
        } else {
            arrayList.add(i5, arrayList.remove(i2));
        }
    }

    @Override // androidx.compose.runtime.b
    public final void b(int i2, int i3) {
        ArrayList arrayList;
        int i4 = 0;
        while (true) {
            arrayList = this.f23412e;
            if (i4 >= i3) {
                break;
            }
            ((o) arrayList.get(i2 + i4)).c();
            i4++;
        }
        if (i3 == 1) {
            arrayList.remove(i2);
        } else {
            arrayList.subList(i2, i3 + i2).clear();
        }
    }

    @Override // androidx.compose.runtime.b
    public final void d(int i2, Object obj) {
        ((o) obj).getClass();
    }

    @Override // androidx.compose.runtime.b
    public final void h(int i2, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        this.f23412e.add(i2, oVar);
        oVar.a();
    }

    @Override // androidx.compose.runtime.a
    public final void o() {
        this.f23411d.f();
        ArrayList arrayList = this.f23412e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((o) it.next()).b();
        }
        arrayList.clear();
    }
}
