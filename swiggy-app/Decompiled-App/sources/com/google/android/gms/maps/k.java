package com.google.android.gms.maps;

import android.graphics.Bitmap;
import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.compose.runtime.w2;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzaa;
import com.google.android.gms.internal.maps.zzai;
import com.google.android.gms.internal.maps.zzaj;
import com.google.android.gms.internal.maps.zzan;
import com.google.android.gms.internal.maps.zzao;
import com.google.android.gms.internal.maps.zzaq;
import com.google.android.gms.internal.maps.zzar;
import com.google.android.gms.internal.maps.zzb;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.internal.maps.zzm;
import com.google.android.gms.internal.maps.zzn;
import com.google.android.gms.internal.maps.zzw;
import com.google.android.gms.internal.maps.zzx;
import com.google.android.gms.internal.maps.zzz;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PointOfInterest;
import com.google.maps.android.compose.DragState;
import com.google.maps.android.compose.m;
import com.google.maps.android.compose.o;
import com.google.maps.android.compose.r;
import com.google.maps.android.compose.s;
import com.google.maps.android.compose.u;
import com.google.maps.android.compose.v;
import com.google.maps.android.compose.w;
import com.google.maps.android.compose.x;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends zzb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21192a = 2;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(b bVar) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener");
        this.b = bVar;
    }

    @Override // com.google.android.gms.internal.maps.zzb
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) {
        Function1 function1;
        Function1 function2;
        Function1 function3;
        Object next;
        Function1 function4;
        Object next2;
        Function1 function5;
        Object next3;
        Function1 function6;
        int i4 = this.f21192a;
        com.google.android.gms.maps.internal.d dVar = null;
        Object obj = this.b;
        switch (i4) {
            case 0:
                if (i2 != 1) {
                    return false;
                }
                zzaj zzajVarZzb = zzai.zzb(parcel.readStrongBinder());
                zzc.zzd(parcel);
                boolean zF = ((f) obj).f(new com.google.android.gms.maps.model.e(zzajVarZzb));
                parcel2.writeNoException();
                parcel2.writeInt(zF ? 1 : 0);
                return true;
            case 1:
                if (i2 != 1) {
                    return false;
                }
                LatLng latLng = (LatLng) zzc.zza(parcel, LatLng.CREATOR);
                zzc.zzd(parcel);
                s sVar = ((r) obj).f23424a;
                latLng.getClass();
                ((Function1) ((w2) sVar.b.f23414c).getValue()).invoke(latLng);
                parcel2.writeNoException();
                return true;
            case 2:
                a aVar = (a) obj;
                if (i2 == 1) {
                    aVar.h();
                } else {
                    if (i2 != 2) {
                        return false;
                    }
                    aVar.onCancel();
                }
                parcel2.writeNoException();
                return true;
            case 3:
                if (i2 != 1) {
                    return false;
                }
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                    dVar = iInterfaceQueryLocalInterface instanceof com.google.android.gms.maps.internal.d ? (com.google.android.gms.maps.internal.d) iInterfaceQueryLocalInterface : new com.google.android.gms.maps.internal.d(strongBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate");
                }
                zzc.zzd(parcel);
                ((i) obj).a(new g(dVar));
                parcel2.writeNoException();
                return true;
            case 4:
                m mVar = (m) ((com.google.android.material.internal.l) obj).b;
                if (i2 == 1) {
                    zzaj zzajVarZzb2 = zzai.zzb(parcel.readStrongBinder());
                    zzc.zzd(parcel);
                    com.google.android.gms.maps.model.e eVar = new com.google.android.gms.maps.model.e(zzajVarZzb2);
                    u uVarC = com.google.maps.android.compose.d.c(mVar.f23412e, eVar);
                    v vVar = uVarC != null ? uVarC.f23439c : null;
                    if (vVar != null) {
                        LatLng latLngA = eVar.a();
                        latLngA.getClass();
                        ((w2) vVar.f23447a).setValue(latLngA);
                    }
                    v vVar2 = uVarC != null ? uVarC.f23439c : null;
                    if (vVar2 != null) {
                        DragState dragState = DragState.START;
                        dragState.getClass();
                        ((w2) vVar2.b).setValue(dragState);
                    }
                } else if (i2 == 2) {
                    zzaj zzajVarZzb3 = zzai.zzb(parcel.readStrongBinder());
                    zzc.zzd(parcel);
                    com.google.android.gms.maps.model.e eVar2 = new com.google.android.gms.maps.model.e(zzajVarZzb3);
                    u uVarC2 = com.google.maps.android.compose.d.c(mVar.f23412e, eVar2);
                    v vVar3 = uVarC2 != null ? uVarC2.f23439c : null;
                    if (vVar3 != null) {
                        LatLng latLngA2 = eVar2.a();
                        latLngA2.getClass();
                        ((w2) vVar3.f23447a).setValue(latLngA2);
                    }
                    v vVar4 = uVarC2 != null ? uVarC2.f23439c : null;
                    if (vVar4 != null) {
                        DragState dragState2 = DragState.DRAG;
                        dragState2.getClass();
                        ((w2) vVar4.b).setValue(dragState2);
                    }
                } else {
                    if (i2 != 3) {
                        return false;
                    }
                    zzaj zzajVarZzb4 = zzai.zzb(parcel.readStrongBinder());
                    zzc.zzd(parcel);
                    com.google.android.gms.maps.model.e eVar3 = new com.google.android.gms.maps.model.e(zzajVarZzb4);
                    u uVarC3 = com.google.maps.android.compose.d.c(mVar.f23412e, eVar3);
                    v vVar5 = uVarC3 != null ? uVarC3.f23439c : null;
                    if (vVar5 != null) {
                        LatLng latLngA3 = eVar3.a();
                        latLngA3.getClass();
                        ((w2) vVar5.f23447a).setValue(latLngA3);
                    }
                    v vVar6 = uVarC3 != null ? uVarC3.f23439c : null;
                    if (vVar6 != null) {
                        DragState dragState3 = DragState.END;
                        dragState3.getClass();
                        ((w2) vVar6.b).setValue(dragState3);
                    }
                }
                parcel2.writeNoException();
                return true;
            case 5:
                if (i2 != 1) {
                    return false;
                }
                zzaj zzajVarZzb5 = zzai.zzb(parcel.readStrongBinder());
                zzc.zzd(parcel);
                com.google.android.gms.maps.model.e eVar4 = new com.google.android.gms.maps.model.e(zzajVarZzb5);
                u uVarC4 = com.google.maps.android.compose.d.c(((com.google.maps.android.compose.l) obj).f23410a.f23412e, eVar4);
                if (uVarC4 != null && (function1 = uVarC4.f23441e) != null) {
                    function1.invoke(eVar4);
                }
                parcel2.writeNoException();
                return true;
            case 6:
                if (i2 != 1) {
                    return false;
                }
                zzaj zzajVarZzb6 = zzai.zzb(parcel.readStrongBinder());
                zzc.zzd(parcel);
                com.google.android.gms.maps.model.e eVar5 = new com.google.android.gms.maps.model.e(zzajVarZzb6);
                u uVarC5 = com.google.maps.android.compose.d.c(((com.google.maps.android.compose.l) obj).f23410a.f23412e, eVar5);
                if (uVarC5 != null && (function2 = uVarC5.f23443g) != null) {
                    function2.invoke(eVar5);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                if (i2 != 1) {
                    return false;
                }
                zzaj zzajVarZzb7 = zzai.zzb(parcel.readStrongBinder());
                zzc.zzd(parcel);
                com.google.android.gms.maps.model.e eVar6 = new com.google.android.gms.maps.model.e(zzajVarZzb7);
                u uVarC6 = com.google.maps.android.compose.d.c(((com.google.maps.android.compose.l) obj).f23410a.f23412e, eVar6);
                if (uVarC6 != null && (function3 = uVarC6.f23442f) != null) {
                    function3.invoke(eVar6);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                com.google.maps.android.compose.f fVar = (com.google.maps.android.compose.f) obj;
                if (i2 == 1) {
                    zzaj zzajVarZzb8 = zzai.zzb(parcel.readStrongBinder());
                    zzc.zzd(parcel);
                    com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(fVar.b(new com.google.android.gms.maps.model.e(zzajVarZzb8)));
                    parcel2.writeNoException();
                    zzc.zzg(parcel2, bVar);
                } else {
                    if (i2 != 2) {
                        return false;
                    }
                    zzaj zzajVarZzb9 = zzai.zzb(parcel.readStrongBinder());
                    zzc.zzd(parcel);
                    com.google.android.gms.dynamic.b bVar2 = new com.google.android.gms.dynamic.b(fVar.a(new com.google.android.gms.maps.model.e(zzajVarZzb9)));
                    parcel2.writeNoException();
                    zzc.zzg(parcel2, bVar2);
                }
                return true;
            case 9:
                if (i2 != 1) {
                    return false;
                }
                boolean zBooleanValue = ((Boolean) ((Function0) ((w2) ((r) obj).f23424a.b.f23416e).getValue()).invoke()).booleanValue();
                parcel2.writeNoException();
                int i5 = zzc.zza;
                parcel2.writeInt(zBooleanValue ? 1 : 0);
                return true;
            case 10:
                if (i2 != 1) {
                    return false;
                }
                Location location = (Location) zzc.zza(parcel, Location.CREATOR);
                zzc.zzd(parcel);
                s sVar2 = ((r) obj).f23424a;
                location.getClass();
                ((Function1) ((w2) sVar2.b.f23417f).getValue()).invoke(location);
                parcel2.writeNoException();
                return true;
            case 11:
                if (i2 != 1) {
                    return false;
                }
                ((Function0) ((w2) ((r) obj).f23424a.b.f23415d).getValue()).invoke();
                parcel2.writeNoException();
                return true;
            case 12:
                s sVar3 = (s) ((com.google.android.material.snackbar.e) obj).b;
                if (i2 == 1) {
                    ((com.google.maps.android.compose.g) ((w2) sVar3.b.f23413a).getValue()).getClass();
                } else {
                    if (i2 != 2) {
                        return false;
                    }
                    zzaa zzaaVarZzb = zzz.zzb(parcel.readStrongBinder());
                    zzc.zzd(parcel);
                    c0.j(zzaaVarZzb, "delegate");
                    ((com.google.maps.android.compose.g) ((w2) sVar3.b.f23413a).getValue()).getClass();
                }
                parcel2.writeNoException();
                return true;
            case 13:
                if (i2 != 1) {
                    return false;
                }
                zzx zzxVarZzb = zzw.zzb(parcel.readStrongBinder());
                zzc.zzd(parcel);
                c0.i(zzxVarZzb);
                for (o oVar : ((com.google.maps.android.compose.l) obj).f23410a.f23412e) {
                }
                parcel2.writeNoException();
                return true;
            case 14:
                if (i2 != 1) {
                    return false;
                }
                zzn zznVarZzb = zzm.zzb(parcel.readStrongBinder());
                zzc.zzd(parcel);
                com.google.android.gms.maps.model.c cVar = new com.google.android.gms.maps.model.c(zznVarZzb);
                Iterator it = ((com.google.maps.android.compose.l) obj).f23410a.f23412e.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        o oVar2 = (o) next;
                        if (!(oVar2 instanceof com.google.maps.android.compose.e) || !((com.google.maps.android.compose.e) oVar2).f23404a.equals(cVar)) {
                        }
                    } else {
                        next = null;
                    }
                }
                com.google.maps.android.compose.e eVar7 = next instanceof com.google.maps.android.compose.e ? (com.google.maps.android.compose.e) next : null;
                if (eVar7 != null && (function4 = eVar7.b) != null) {
                    function4.invoke(cVar);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                if (i2 != 1) {
                    return false;
                }
                zzao zzaoVarZzb = zzan.zzb(parcel.readStrongBinder());
                zzc.zzd(parcel);
                com.google.android.gms.maps.model.f fVar2 = new com.google.android.gms.maps.model.f(zzaoVarZzb);
                Iterator it2 = ((com.google.maps.android.compose.l) obj).f23410a.f23412e.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        o oVar3 = (o) next2;
                        if (!(oVar3 instanceof w) || !((w) oVar3).f23449a.equals(fVar2)) {
                        }
                    } else {
                        next2 = null;
                    }
                }
                w wVar = next2 instanceof w ? (w) next2 : null;
                if (wVar != null && (function5 = wVar.b) != null) {
                    function5.invoke(fVar2);
                }
                parcel2.writeNoException();
                return true;
            case 16:
                if (i2 != 1) {
                    return false;
                }
                zzar zzarVarZzb = zzaq.zzb(parcel.readStrongBinder());
                zzc.zzd(parcel);
                com.google.android.gms.maps.model.g gVar = new com.google.android.gms.maps.model.g(zzarVarZzb);
                Iterator it3 = ((com.google.maps.android.compose.l) obj).f23410a.f23412e.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next3 = it3.next();
                        o oVar4 = (o) next3;
                        if (!(oVar4 instanceof x) || !((x) oVar4).f23450a.equals(gVar)) {
                        }
                    } else {
                        next3 = null;
                    }
                }
                x xVar = next3 instanceof x ? (x) next3 : null;
                if (xVar != null && (function6 = xVar.b) != null) {
                    function6.invoke(gVar);
                }
                parcel2.writeNoException();
                return true;
            case 17:
                io.reactivex.k kVar = (io.reactivex.k) ((in.swiggy.android.dash.tracking.e) obj).b;
                if (i2 == 1) {
                    Bitmap bitmap = (Bitmap) zzc.zza(parcel, Bitmap.CREATOR);
                    zzc.zzd(parcel);
                    if (bitmap != null) {
                        kVar.onNext(bitmap);
                    }
                } else {
                    if (i2 != 2) {
                        return false;
                    }
                    com.google.android.gms.dynamic.a aVarD = com.google.android.gms.dynamic.b.d(parcel.readStrongBinder());
                    zzc.zzd(parcel);
                    Bitmap bitmap2 = (Bitmap) com.google.android.gms.dynamic.b.k(aVarD);
                    if (bitmap2 != null) {
                        kVar.onNext(bitmap2);
                    }
                }
                parcel2.writeNoException();
                return true;
            case 18:
                if (i2 != 1) {
                    return false;
                }
                PointOfInterest pointOfInterest = (PointOfInterest) zzc.zza(parcel, PointOfInterest.CREATOR);
                zzc.zzd(parcel);
                s sVar4 = ((r) obj).f23424a;
                pointOfInterest.getClass();
                ((Function1) ((w2) sVar4.b.f23418g).getValue()).invoke(pointOfInterest);
                parcel2.writeNoException();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i2 != 1) {
                    return false;
                }
                int i6 = parcel.readInt();
                zzc.zzd(parcel);
                ((d) obj).d(i6);
                parcel2.writeNoException();
                return true;
            case 20:
                if (i2 != 1) {
                    return false;
                }
                ((c) obj).a();
                parcel2.writeNoException();
                return true;
            case 21:
                if (i2 != 1) {
                    return false;
                }
                ((w2) ((r) obj).f23424a.f23428e.f23398a).setValue(Boolean.FALSE);
                parcel2.writeNoException();
                return true;
            case 22:
                if (i2 != 1) {
                    return false;
                }
                ((b) obj).c();
                parcel2.writeNoException();
                return true;
            default:
                if (i2 != 1) {
                    return false;
                }
                LatLng latLng2 = (LatLng) zzc.zza(parcel, LatLng.CREATOR);
                zzc.zzd(parcel);
                ((e) obj).b(latLng2);
                parcel2.writeNoException();
                return true;
        }
    }

    public k(a aVar) {
        super("com.google.android.gms.maps.internal.ICancelableCallback");
        this.b = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(c cVar) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener");
        this.b = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(d dVar) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener");
        this.b = dVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(e eVar) {
        super("com.google.android.gms.maps.internal.IOnMapClickListener");
        this.b = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(f fVar) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener");
        this.b = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(i iVar) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback");
        this.b = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.google.android.material.internal.l lVar) {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener");
        this.b = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.google.android.material.snackbar.e eVar) {
        super("com.google.android.gms.maps.internal.IOnIndoorStateChangeListener");
        this.b = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.google.maps.android.compose.f fVar) {
        super("com.google.android.gms.maps.internal.IInfoWindowAdapter");
        this.b = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.google.maps.android.compose.l lVar) {
        super("com.google.android.gms.maps.internal.IOnCircleClickListener");
        this.b = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.google.maps.android.compose.l lVar, byte b) {
        super("com.google.android.gms.maps.internal.IOnInfoWindowClickListener");
        this.b = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.google.maps.android.compose.l lVar, byte b, byte b2) {
        super("com.google.android.gms.maps.internal.IOnPolylineClickListener");
        this.b = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.google.maps.android.compose.l lVar, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnPolygonClickListener");
        this.b = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.google.maps.android.compose.l lVar, char c2) {
        super("com.google.android.gms.maps.internal.IOnInfoWindowLongClickListener");
        this.b = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.google.maps.android.compose.l lVar, int i2) {
        super("com.google.android.gms.maps.internal.IOnInfoWindowCloseListener");
        this.b = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.google.maps.android.compose.l lVar, short s) {
        super("com.google.android.gms.maps.internal.IOnGroundOverlayClickListener");
        this.b = lVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar) {
        super("com.google.android.gms.maps.internal.IOnMapLongClickListener");
        this.b = rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationButtonClickListener");
        this.b = rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveCanceledListener");
        this.b = rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, char c2) {
        super("com.google.android.gms.maps.internal.IOnMyLocationClickListener");
        this.b = rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, int i2) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback");
        this.b = rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, short s) {
        super("com.google.android.gms.maps.internal.IOnPoiClickListener");
        this.b = rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(in.swiggy.android.dash.tracking.e eVar) {
        super("com.google.android.gms.maps.internal.ISnapshotReadyCallback");
        this.b = eVar;
    }
}
