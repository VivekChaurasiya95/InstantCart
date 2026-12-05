package com.google.android.gms.internal.ads;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class zzhbp {
    static final long zza;
    static final boolean zzb;
    private static final Unsafe zzc;
    private static final Class zzd;
    private static final boolean zze;
    private static final zzhbo zzf;
    private static final boolean zzg;
    private static final boolean zzh;
    private static final long zzi;

    /* JADX WARN: Code duplicated, block: B:11:0x003d  */
    static {
        boolean z;
        boolean z2;
        zzhbo zzhboVar;
        Unsafe unsafeZzi = zzi();
        zzc = unsafeZzi;
        int i2 = zzgwx.zza;
        zzd = Memory.class;
        Class cls = Long.TYPE;
        boolean zZzy = zzy(cls);
        zze = zZzy;
        Class cls2 = Integer.TYPE;
        boolean zZzy2 = zzy(cls2);
        zzhbo zzhbmVar = null;
        if (unsafeZzi != null) {
            if (zZzy) {
                zzhbmVar = new zzhbn(unsafeZzi);
            } else if (zZzy2) {
                zzhbmVar = new zzhbm(unsafeZzi);
            }
        }
        zzf = zzhbmVar;
        if (zzhbmVar == null) {
            z = false;
        } else {
            try {
                Class<?> cls3 = zzhbmVar.zza.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (zzE() == null) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                zzj(th);
            }
        }
        zzg = z;
        zzhbo zzhboVar2 = zzf;
        if (zzhboVar2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls4 = zzhboVar2.zza.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                zzj(th2);
                z2 = false;
            }
        }
        zzh = z2;
        zza = zzC(byte[].class);
        zzC(boolean[].class);
        zzD(boolean[].class);
        zzC(int[].class);
        zzD(int[].class);
        zzC(long[].class);
        zzD(long[].class);
        zzC(float[].class);
        zzD(float[].class);
        zzC(double[].class);
        zzD(double[].class);
        zzC(Object[].class);
        zzD(Object[].class);
        Field fieldZzE = zzE();
        long jObjectFieldOffset = -1;
        if (fieldZzE != null && (zzhboVar = zzf) != null) {
            jObjectFieldOffset = zzhboVar.zza.objectFieldOffset(fieldZzE);
        }
        zzi = jObjectFieldOffset;
        zzb = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzhbp() {
    }

    public static boolean zzA() {
        return zzh;
    }

    public static boolean zzB() {
        return zzg;
    }

    private static int zzC(Class cls) {
        if (zzh) {
            return zzf.zza.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int zzD(Class cls) {
        if (zzh) {
            return zzf.zza.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field zzE() {
        int i2 = zzgwx.zza;
        Field fieldZzF = zzF(Buffer.class, "effectiveDirectAddress");
        if (fieldZzF != null) {
            return fieldZzF;
        }
        Field fieldZzF2 = zzF(Buffer.class, "address");
        if (fieldZzF2 == null || fieldZzF2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzF2;
    }

    private static Field zzF(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzG(Object obj, long j2, byte b) {
        Unsafe unsafe = zzf.zza;
        long j3 = (-4) & j2;
        int i2 = unsafe.getInt(obj, j3);
        int i3 = ((~((int) j2)) & 3) << 3;
        unsafe.putInt(obj, j3, ((255 & b) << i3) | (i2 & (~(255 << i3))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzH(Object obj, long j2, byte b) {
        Unsafe unsafe = zzf.zza;
        long j3 = (-4) & j2;
        int i2 = (((int) j2) & 3) << 3;
        unsafe.putInt(obj, j3, ((255 & b) << i2) | (unsafe.getInt(obj, j3) & (~(255 << i2))));
    }

    public static byte zza(long j2) {
        return zzf.zza(j2);
    }

    public static double zzb(Object obj, long j2) {
        return zzf.zzb(obj, j2);
    }

    public static float zzc(Object obj, long j2) {
        return zzf.zzc(obj, j2);
    }

    public static int zzd(Object obj, long j2) {
        return zzf.zza.getInt(obj, j2);
    }

    public static long zze(ByteBuffer byteBuffer) {
        zzhbo zzhboVar = zzf;
        return zzhboVar.zza.getLong(byteBuffer, zzi);
    }

    public static long zzf(Object obj, long j2) {
        return zzf.zza.getLong(obj, j2);
    }

    public static Object zzg(Class cls) {
        try {
            return zzc.allocateInstance(cls);
        } catch (InstantiationException e2) {
            kotlinx.io.a.v(e2);
            return null;
        }
    }

    public static Object zzh(Object obj, long j2) {
        return zzf.zza.getObject(obj, j2);
    }

    public static Unsafe zzi() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzhbl());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ void zzj(Throwable th) {
        Logger.getLogger(zzhbp.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    public static void zzo(long j2, byte[] bArr, long j3, long j4) {
        zzf.zzd(j2, bArr, j3, j4);
    }

    public static void zzp(Object obj, long j2, boolean z) {
        zzf.zze(obj, j2, z);
    }

    public static void zzq(byte[] bArr, long j2, byte b) {
        zzf.zzf(bArr, zza + j2, b);
    }

    public static void zzr(Object obj, long j2, double d2) {
        zzf.zzg(obj, j2, d2);
    }

    public static void zzs(Object obj, long j2, float f2) {
        zzf.zzh(obj, j2, f2);
    }

    public static void zzt(Object obj, long j2, int i2) {
        zzf.zza.putInt(obj, j2, i2);
    }

    public static void zzu(Object obj, long j2, long j3) {
        zzf.zza.putLong(obj, j2, j3);
    }

    public static void zzv(Object obj, long j2, Object obj2) {
        zzf.zza.putObject(obj, j2, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean zzw(Object obj, long j2) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j2) >>> ((int) (((~j2) & 3) << 3))) & 255)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean zzx(Object obj, long j2) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3))) & 255)) != 0;
    }

    public static boolean zzy(Class cls) {
        int i2 = zzgwx.zza;
        try {
            Class cls2 = zzd;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean zzz(Object obj, long j2) {
        return zzf.zzi(obj, j2);
    }
}
