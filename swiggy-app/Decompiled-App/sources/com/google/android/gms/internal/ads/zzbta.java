package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.e2;
import com.google.android.gms.ads.m;
import com.google.android.gms.ads.nativead.c;
import com.google.android.gms.ads.nativead.d;
import com.google.android.gms.dynamic.b;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.l;
import org.jose4j.jwa.e;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbta extends zzbht {
    private final d zza;

    public zzbta(d dVar) {
        this.zza = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[Catch: RemoteException -> 0x005e, TRY_LEAVE, TryCatch #1 {RemoteException -> 0x005e, blocks: (B:19:0x004f, B:21:0x0057), top: B:46:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x007d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzbhu
    public final void zze(zzbia zzbiaVar) {
        Drawable drawable;
        List<c> list;
        Iterator<T> it;
        com.google.android.gms.dynamic.a aVarZzi;
        boolean zZzl;
        zzbsu zzbsuVar = new zzbsu(zzbiaVar);
        e eVar = (e) this.zza;
        String str = (String) eVar.f90186c;
        in.swiggy.android.mxn.ads.c cVar = (in.swiggy.android.mxn.ads.c) eVar.f90187d;
        l lVar = (l) ((Ref$ObjectRef) eVar.b).f87429a;
        if (lVar == null) {
            zzbsuVar.destroy();
            return;
        }
        com.google.android.play.core.appupdate.internal.l lVarF = lVar.f(zzbsuVar);
        if (lVarF != null) {
            cVar.f58269f.put(str, new WeakReference(zzbsuVar));
            m mediaContent = zzbsuVar.getMediaContent();
            if (mediaContent == null) {
                if (mediaContent != null) {
                    aVarZzi = ((e2) mediaContent).f20083a.zzi();
                    if (aVarZzi != null) {
                        drawable = (Drawable) b.k(aVarZzi);
                    } else {
                        drawable = null;
                    }
                } else {
                    drawable = null;
                }
                if (drawable == null) {
                    List<c> images = zzbsuVar.getImages();
                    images.getClass();
                    list = images;
                    if (!(list instanceof Collection)) {
                        it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                cVar.f58266c.a("gms_invalid_media_content", p0.e(new Pair("adUnitId", str)));
                                break;
                            }
                        } while (((c) it.next()).getDrawable() == null);
                    } else {
                        it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                cVar.f58266c.a("gms_invalid_media_content", p0.e(new Pair("adUnitId", str)));
                                break;
                            }
                        } while (((c) it.next()).getDrawable() == null);
                    }
                }
            } else {
                try {
                    zZzl = ((e2) mediaContent).f20083a.zzl();
                } catch (RemoteException e2) {
                    com.google.android.gms.ads.internal.util.client.e.d("", e2);
                    zZzl = false;
                }
                if (!zZzl) {
                    if (mediaContent != null) {
                        try {
                            aVarZzi = ((e2) mediaContent).f20083a.zzi();
                            if (aVarZzi != null) {
                                drawable = (Drawable) b.k(aVarZzi);
                            } else {
                                drawable = null;
                            }
                        } catch (RemoteException e3) {
                            com.google.android.gms.ads.internal.util.client.e.d("", e3);
                        }
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        List<c> images2 = zzbsuVar.getImages();
                        images2.getClass();
                        list = images2;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            it = list.iterator();
                            do {
                                if (!it.hasNext()) {
                                    cVar.f58266c.a("gms_invalid_media_content", p0.e(new Pair("adUnitId", str)));
                                    break;
                                }
                            } while (((c) it.next()).getDrawable() == null);
                        } else {
                            cVar.f58266c.a("gms_invalid_media_content", p0.e(new Pair("adUnitId", str)));
                            break;
                        }
                    }
                }
            }
            lVar.o(lVarF);
        } else {
            zzbsuVar.destroy();
        }
        in.swiggy.android.mxn.ads.c.b(cVar, true, null, str);
    }
}
