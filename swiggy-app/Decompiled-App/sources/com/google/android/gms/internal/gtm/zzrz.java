package com.google.android.gms.internal.gtm;

import androidx.compose.ui.unit.a;
import defpackage.w;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzrz {
    private final List zza;
    private final List zzb;
    private final List zzc;
    private final List zzd;
    private final List zze;
    private final List zzf;
    private final List zzg;
    private final List zzh;
    private final List zzi;
    private final List zzj;

    public /* synthetic */ zzrz(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, zzry zzryVar) {
        this.zza = Collections.unmodifiableList(list);
        this.zzb = Collections.unmodifiableList(list2);
        this.zzc = Collections.unmodifiableList(list3);
        this.zzd = Collections.unmodifiableList(list4);
        this.zze = Collections.unmodifiableList(list5);
        this.zzf = Collections.unmodifiableList(list6);
        this.zzg = Collections.unmodifiableList(list7);
        this.zzh = Collections.unmodifiableList(list8);
        this.zzi = Collections.unmodifiableList(list9);
        this.zzj = Collections.unmodifiableList(list10);
    }

    public final String toString() {
        List list = this.zzf;
        List list2 = this.zze;
        List list3 = this.zzd;
        List list4 = this.zzc;
        List list5 = this.zzb;
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(list5);
        String strValueOf3 = String.valueOf(list4);
        String strValueOf4 = String.valueOf(list3);
        String strValueOf5 = String.valueOf(list2);
        String strValueOf6 = String.valueOf(list);
        StringBuilder sbW = w.w("Positive predicates: ", strValueOf, "  Negative predicates: ", strValueOf2, "  Add tags: ");
        a.z(sbW, strValueOf3, "  Remove tags: ", strValueOf4, "  Add macros: ");
        return w.p(sbW, strValueOf5, "  Remove macros: ", strValueOf6);
    }

    public final List zza() {
        return this.zze;
    }

    public final List zzb() {
        return this.zzi;
    }

    public final List zzc() {
        return this.zzc;
    }

    public final List zzd() {
        return this.zzb;
    }

    public final List zze() {
        return this.zza;
    }

    public final List zzf() {
        return this.zzf;
    }

    public final List zzg() {
        return this.zzj;
    }

    public final List zzh() {
        return this.zzd;
    }
}
