package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes4.dex */
final class zzft extends Number implements Comparable {
    private double zza;
    private long zzb;
    private final boolean zzc = true;

    private zzft(long j2) {
        this.zzb = j2;
    }

    public static zzft zzd(long j2) {
        return new zzft(j2);
    }

    @Override // java.lang.Number
    public final byte byteValue() {
        return (byte) zzb();
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return this.zzc ? this.zzb : this.zza;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzft) && compareTo((zzft) obj) == 0;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return (float) doubleValue();
    }

    public final int hashCode() {
        return new Long(zzb()).hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        return (int) zzb();
    }

    @Override // java.lang.Number
    public final long longValue() {
        return zzb();
    }

    @Override // java.lang.Number
    public final short shortValue() {
        return (short) zzb();
    }

    public final String toString() {
        return this.zzc ? Long.toString(this.zzb) : Double.toString(this.zza);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzft zzftVar) {
        return (this.zzc && zzftVar.zzc) ? new Long(this.zzb).compareTo(Long.valueOf(zzftVar.zzb)) : Double.compare(doubleValue(), zzftVar.doubleValue());
    }

    public final long zzb() {
        return this.zzc ? this.zzb : (long) this.zza;
    }

    public final boolean zzf() {
        return !this.zzc;
    }

    public final boolean zzg() {
        return this.zzc;
    }
}
