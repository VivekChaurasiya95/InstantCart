package in.swiggy.android.dash.tracking;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.MapView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements io.reactivex.functions.b, io.reactivex.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41270a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f41270a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f41270a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((ExpandedMapViewModel$getTrackData$3) ((Function1) obj2)).invoke(obj);
                break;
            case 1:
                ((androidx.compose.foundation.i) obj2).invoke(obj);
                break;
            case 2:
                ((in.swiggy.android.dagger.generated.c) obj2).invoke(obj);
                break;
            case 3:
            case 4:
            default:
                ((in.swiggy.android.dagger.generated.c) obj2).invoke(obj);
                break;
            case 5:
                ((d) obj2).invoke(obj);
                break;
            case 6:
                ((in.swiggy.android.dagger.generated.c) obj2).invoke(obj);
                break;
            case 7:
                ((in.swiggy.android.dagger.generated.c) obj2).invoke(obj);
                break;
            case 8:
                ((h) obj2).invoke(obj);
                break;
            case 9:
                ((j) obj2).invoke(obj);
                break;
            case 10:
                ((j) obj2).invoke(obj);
                break;
            case 11:
                ((j) obj2).invoke(obj);
                break;
            case 12:
                ((in.swiggy.android.dagger.generated.c) obj2).invoke(obj);
                break;
            case 13:
                ((j) obj2).invoke(obj);
                break;
            case 14:
                ((d) obj2).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.l
    public void d(final io.reactivex.k kVar) {
        try {
            ((MapView) this.b).a(new com.google.android.gms.maps.i() { // from class: in.swiggy.android.dash.tracking.a
                @Override // com.google.android.gms.maps.i
                public final void a(com.google.android.gms.maps.g gVar) {
                    e eVar = new e(kVar, 4);
                    try {
                        com.google.android.gms.maps.internal.d dVar = gVar.f21190a;
                        com.google.android.gms.maps.k kVar2 = new com.google.android.gms.maps.k(eVar);
                        Parcel parcelZza = dVar.zza();
                        zzc.zzg(parcelZza, kVar2);
                        zzc.zzg(parcelZza, null);
                        dVar.zzc(38, parcelZza);
                    } catch (RemoteException e2) {
                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                    }
                }
            });
        } catch (Throwable th) {
            kVar.onError(th);
        }
    }
}
