package com.google.android.gms.internal.ads;

import androidx.camera.camera2.internal.l;
import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.android.gms.internal.ads.zzgym;
import com.google.android.gms.internal.ads.zzgys;
import com.google.gson.internal.c;
import defpackage.e;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzgys<MessageType extends zzgys<MessageType, BuilderType>, BuilderType extends zzgym<MessageType, BuilderType>> extends zzgwt<MessageType, BuilderType> {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static Map<Class<?>, zzgys<?, ?>> zzc = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzd = -1;
    protected zzhbj zzt = zzhbj.zzc();

    public static zzgyu zzbA() {
        return zzgxa.zzd();
    }

    public static zzgyu zzbB(zzgyu zzgyuVar) {
        int size = zzgyuVar.size();
        return zzgyuVar.zzf(size + size);
    }

    public static zzgyv zzbC() {
        return zzgxz.zze();
    }

    public static zzgyv zzbD(zzgyv zzgyvVar) {
        int size = zzgyvVar.size();
        return zzgyvVar.zzf(size + size);
    }

    public static zzgyz zzbE() {
        return zzgyj.zze();
    }

    public static zzgyz zzbF(zzgyz zzgyzVar) {
        int size = zzgyzVar.size();
        return zzgyzVar.zzf(size + size);
    }

    public static zzgza zzbG() {
        return zzgyt.zzg();
    }

    public static zzgza zzbH(zzgza zzgzaVar) {
        int size = zzgzaVar.size();
        return zzgzaVar.zzf(size + size);
    }

    public static zzgzd zzbI() {
        return zzgzs.zzh();
    }

    public static zzgzd zzbJ(zzgzd zzgzdVar) {
        int size = zzgzdVar.size();
        return zzgzdVar.zzf(size + size);
    }

    public static <E> zzgze<E> zzbK() {
        return zzhao.zzd();
    }

    public static <E> zzgze<E> zzbL(zzgze<E> zzgzeVar) {
        int size = zzgzeVar.size();
        return zzgzeVar.zzf(size + size);
    }

    public static Object zzbP(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            b.c("Couldn't use Java reflection to implement protocol message reflection.", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            b.c("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static Object zzbQ(zzhad zzhadVar, String str, Object[] objArr) {
        return new zzhap(zzhadVar, str, objArr);
    }

    public static Method zzbR(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e2) {
            b.c(l.q("Generated message class \"", cls.getName(), "\" missing method \"", str, "\"."), e2);
            return null;
        }
    }

    public static <T extends zzgys> void zzbZ(Class<T> cls, T t) {
        t.zzbV();
        zzc.put(cls, t);
    }

    public static <ContainingType extends zzhad, Type> zzgyq<ContainingType, Type> zzbe(ContainingType containingtype, zzhad zzhadVar, zzgyx zzgyxVar, int i2, zzhbv zzhbvVar, boolean z, Class cls) {
        return new zzgyq<>(containingtype, zzhao.zzd(), zzhadVar, new zzgyp(zzgyxVar, i2, zzhbvVar, true, z), cls);
    }

    public static <ContainingType extends zzhad, Type> zzgyq<ContainingType, Type> zzbf(ContainingType containingtype, Type type, zzhad zzhadVar, zzgyx zzgyxVar, int i2, zzhbv zzhbvVar, Class cls) {
        return new zzgyq<>(containingtype, type, zzhadVar, new zzgyp(zzgyxVar, i2, zzhbvVar, false, false), cls);
    }

    public static <T extends zzgys> T zzbh(Class<T> cls) {
        zzgys<?, ?> zzgysVar = zzc.get(cls);
        if (zzgysVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzgysVar = zzc.get(cls);
            } catch (ClassNotFoundException e2) {
                kotlinx.io.a.l("Class initialization cannot fail.", e2);
                return null;
            }
        }
        if (zzgysVar != null) {
            return zzgysVar;
        }
        zzgys<?, ?> zzgysVarZzbt = ((zzgys) zzhbp.zzg(cls)).zzbt();
        if (zzgysVarZzbt != null) {
            zzc.put(cls, zzgysVarZzbt);
            return zzgysVarZzbt;
        }
        kotlinx.io.a.z();
        return null;
    }

    public static <T extends zzgys<T, ?>> T zzbk(T t, InputStream inputStream) throws zzgzh {
        int i2 = zzgyc.zzb;
        int i3 = zzhan.zza;
        T t2 = (T) zzg(t, inputStream, zzgyc.zza);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgys<T, ?>> T zzbl(T t, InputStream inputStream, zzgyc zzgycVar) throws zzgzh {
        T t2 = (T) zzg(t, inputStream, zzgycVar);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgys<T, ?>> T zzbm(T t, zzgxk zzgxkVar) throws zzgzh {
        int i2 = zzgyc.zzb;
        int i3 = zzhan.zza;
        T t2 = (T) zzbr(t, zzgxkVar, zzgyc.zza);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgys<T, ?>> T zzbn(T t, zzgxq zzgxqVar) throws zzgzh {
        int i2 = zzgyc.zzb;
        int i3 = zzhan.zza;
        return (T) zzbs(t, zzgxqVar, zzgyc.zza);
    }

    public static <T extends zzgys<T, ?>> T zzbo(T t, InputStream inputStream) throws zzgzh {
        zzgxq zzgxqVarZzG = zzgxq.zzG(inputStream, 4096);
        int i2 = zzgyc.zzb;
        int i3 = zzhan.zza;
        T t2 = (T) zzbz(t, zzgxqVarZzG, zzgyc.zza);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgys<T, ?>> T zzbp(T t, ByteBuffer byteBuffer) throws zzgzh {
        int i2 = zzgyc.zzb;
        int i3 = zzhan.zza;
        return (T) zzbv(t, byteBuffer, zzgyc.zza);
    }

    public static <T extends zzgys<T, ?>> T zzbq(T t, byte[] bArr) throws zzgzh {
        int length = bArr.length;
        int i2 = zzgyc.zzb;
        int i3 = zzhan.zza;
        T t2 = (T) zzi(t, bArr, 0, length, zzgyc.zza);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgys<T, ?>> T zzbr(T t, zzgxk zzgxkVar, zzgyc zzgycVar) throws zzgzh {
        T t2 = (T) zzh(t, zzgxkVar, zzgycVar);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgys<T, ?>> T zzbs(T t, zzgxq zzgxqVar, zzgyc zzgycVar) throws zzgzh {
        T t2 = (T) zzbz(t, zzgxqVar, zzgycVar);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgys<T, ?>> T zzbu(T t, InputStream inputStream, zzgyc zzgycVar) throws zzgzh {
        T t2 = (T) zzbz(t, zzgxq.zzG(inputStream, 4096), zzgycVar);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgys<T, ?>> T zzbv(T t, ByteBuffer byteBuffer, zzgyc zzgycVar) throws zzgzh {
        zzgxq zzgxqVarZzH;
        boolean z = false;
        if (byteBuffer.hasArray()) {
            zzgxqVarZzH = zzgxq.zzH(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else if (byteBuffer.isDirect() && zzhbp.zzB()) {
            zzgxqVarZzH = new zzgxo(byteBuffer, z, null);
        } else {
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            zzgxqVarZzH = zzgxq.zzH(bArr, 0, iRemaining, true);
        }
        T t2 = (T) zzbs(t, zzgxqVarZzH, zzgycVar);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgys<T, ?>> T zzbx(T t, byte[] bArr, zzgyc zzgycVar) throws zzgzh {
        T t2 = (T) zzi(t, bArr, 0, bArr.length, zzgycVar);
        zzf(t2);
        return t2;
    }

    public static <T extends zzgys<T, ?>> T zzby(T t, zzgxq zzgxqVar) throws zzgzh {
        int i2 = zzgyc.zzb;
        int i3 = zzhan.zza;
        return (T) zzbz(t, zzgxqVar, zzgyc.zza);
    }

    public static <T extends zzgys<T, ?>> T zzbz(T t, zzgxq zzgxqVar, zzgyc zzgycVar) throws zzgzh {
        T t2 = (T) t.zzbj();
        try {
            zzhaw zzhawVarZzb = zzhan.zza().zzb(t2.getClass());
            zzhawVarZzb.zzh(t2, zzgxr.zzq(zzgxqVar), zzgycVar);
            zzhawVarZzb.zzf(t2);
            return t2;
        } catch (zzgzh e2) {
            if (e2.zzb()) {
                throw new zzgzh(e2);
            }
            throw e2;
        } catch (zzhbh e3) {
            throw e3.zza();
        } catch (IOException e4) {
            if (e4.getCause() instanceof zzgzh) {
                throw ((zzgzh) e4.getCause());
            }
            throw new zzgzh(e4);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof zzgzh) {
                throw ((zzgzh) e5.getCause());
            }
            throw e5;
        }
    }

    private int zzc(zzhaw<?> zzhawVar) {
        if (zzhawVar != null) {
            return zzhawVar.zza(this);
        }
        return zzhan.zza().zzb(getClass()).zza(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends zzgyo<MessageType, BuilderType>, BuilderType, T> zzgyq<MessageType, T> zzd(zzgya<MessageType, T> zzgyaVar) {
        return (zzgyq) zzgyaVar;
    }

    private static <T extends zzgys<T, ?>> T zzf(T t) throws zzgzh {
        if (t == null || t.zzbw()) {
            return t;
        }
        throw t.zzaP().zza();
    }

    private static <T extends zzgys<T, ?>> T zzg(T t, InputStream inputStream, zzgyc zzgycVar) throws zzgzh {
        try {
            int i2 = inputStream.read();
            if (i2 == -1) {
                return null;
            }
            zzgxq zzgxqVarZzG = zzgxq.zzG(new zzgwr(inputStream, zzgxq.zzE(i2, inputStream)), 4096);
            T t2 = (T) zzbz(t, zzgxqVarZzG, zzgycVar);
            zzgxqVarZzG.zzy(0);
            return t2;
        } catch (zzgzh e2) {
            if (e2.zzb()) {
                throw new zzgzh(e2);
            }
            throw e2;
        } catch (IOException e3) {
            throw new zzgzh(e3);
        }
    }

    private static <T extends zzgys<T, ?>> T zzh(T t, zzgxk zzgxkVar, zzgyc zzgycVar) throws zzgzh {
        zzgxq zzgxqVarZzl = zzgxkVar.zzl();
        T t2 = (T) zzbz(t, zzgxqVarZzl, zzgycVar);
        zzgxqVarZzl.zzy(0);
        return t2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends zzgys<T, ?>> T zzi(T t, byte[] bArr, int i2, int i3, zzgyc zzgycVar) throws zzgzh {
        if (i3 == 0) {
            return t;
        }
        T t2 = (T) t.zzbj();
        try {
            zzhaw zzhawVarZzb = zzhan.zza().zzb(t2.getClass());
            zzhawVarZzb.zzi(t2, bArr, i2, i2 + i3, new zzgwy(zzgycVar));
            zzhawVarZzb.zzf(t2);
            return t2;
        } catch (zzgzh e2) {
            if (e2.zzb()) {
                throw new zzgzh(e2);
            }
            throw e2;
        } catch (zzhbh e3) {
            throw e3.zza();
        } catch (IOException e4) {
            if (e4.getCause() instanceof zzgzh) {
                throw ((zzgzh) e4.getCause());
            }
            throw new zzgzh(e4);
        } catch (IndexOutOfBoundsException unused) {
            d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    private void zzj() {
        if (this.zzt == zzhbj.zzc()) {
            this.zzt = zzhbj.zzf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends zzgys<T, ?>> boolean zzk(T t, boolean z) {
        byte bByteValue = ((Byte) t.zzdd(zzgyr.GET_MEMOIZED_IS_INITIALIZED, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zzhan.zza().zzb(t.getClass()).zzl(t);
        if (z) {
            t.zzdd(zzgyr.SET_MEMOIZED_IS_INITIALIZED, true != zZzl ? null : t, null);
        }
        return zZzl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzhan.zza().zzb(getClass()).zzk(this, (zzgys) obj);
    }

    public int hashCode() {
        if (zzcd()) {
            return zzaW();
        }
        if (zzcc()) {
            zzca(zzaW());
        }
        return zzaX();
    }

    public String toString() {
        return zzhaf.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public int zzaL() {
        return this.zzd & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public int zzaM(zzhaw zzhawVar) {
        if (zzcd()) {
            int iZzc = zzc(zzhawVar);
            if (iZzc >= 0) {
                return iZzc;
            }
            e.f(l.i(iZzc, "serialized size must be non-negative, was "));
            return 0;
        }
        if (zzaL() != Integer.MAX_VALUE) {
            return zzaL();
        }
        int iZzc2 = zzc(zzhawVar);
        zzaS(iZzc2);
        return iZzc2;
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public zzhai zzaO() {
        throw new UnsupportedOperationException("Lite does not support the mutable API.");
    }

    @Override // com.google.android.gms.internal.ads.zzgwt
    public void zzaS(int i2) {
        if (i2 >= 0) {
            this.zzd = i2 | (this.zzd & zza);
        } else {
            e.f(l.i(i2, "serialized size must be non-negative, was "));
        }
    }

    public int zzaW() {
        return zzhan.zza().zzb(getClass()).zzb(this);
    }

    public int zzaX() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzhad
    public int zzaY() {
        return zzaM(null);
    }

    public final <MessageType2 extends zzgys<MessageType2, BuilderType2>, BuilderType2 extends zzgym<MessageType2, BuilderType2>> BuilderType2 zzaZ() {
        return (BuilderType2) zzdd(zzgyr.NEW_BUILDER, null, null);
    }

    public final zzhal<MessageType> zzbN() {
        return (zzhal) zzdd(zzgyr.GET_PARSER, null, null);
    }

    public Object zzbO() throws Exception {
        return zzdd(zzgyr.BUILD_MESSAGE_INFO, null, null);
    }

    public void zzbS() {
        this.zzq = 0;
    }

    public void zzbT() {
        zzaS(Integer.MAX_VALUE);
    }

    public void zzbU() {
        zzhan.zza().zzb(getClass()).zzf(this);
        zzbV();
    }

    public void zzbV() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public void zzbW(int i2, zzgxk zzgxkVar) {
        zzj();
        zzhbj zzhbjVar = this.zzt;
        zzhbjVar.zzg();
        if (i2 != 0) {
            zzhbjVar.zzj((i2 << 3) | 2, zzgxkVar);
        } else {
            c.t("Zero is not a valid field number.");
        }
    }

    public final void zzbX(zzhbj zzhbjVar) {
        this.zzt = zzhbj.zze(this.zzt, zzhbjVar);
    }

    public void zzbY(int i2, int i3) {
        zzj();
        zzhbj zzhbjVar = this.zzt;
        zzhbjVar.zzg();
        if (i2 != 0) {
            zzhbjVar.zzj(i2 << 3, Long.valueOf(i3));
        } else {
            c.t("Zero is not a valid field number.");
        }
    }

    public final <MessageType2 extends zzgys<MessageType2, BuilderType2>, BuilderType2 extends zzgym<MessageType2, BuilderType2>> BuilderType2 zzba(MessageType2 messagetype2) {
        BuilderType2 buildertype2 = (BuilderType2) zzaZ();
        buildertype2.zzbj(messagetype2);
        return buildertype2;
    }

    @Override // com.google.android.gms.internal.ads.zzhad
    /* JADX INFO: renamed from: zzbb, reason: merged with bridge method [inline-methods] */
    public final BuilderType zzcY() {
        return (BuilderType) zzdd(zzgyr.NEW_BUILDER, null, null);
    }

    /* JADX INFO: renamed from: zzbc, reason: merged with bridge method [inline-methods] */
    public final BuilderType zzbM() {
        BuilderType buildertype = (BuilderType) zzdd(zzgyr.NEW_BUILDER, null, null);
        buildertype.zzbj(this);
        return buildertype;
    }

    @Override // com.google.android.gms.internal.ads.zzhae
    /* JADX INFO: renamed from: zzbi, reason: merged with bridge method [inline-methods] */
    public final MessageType zzbt() {
        return (MessageType) zzdd(zzgyr.GET_DEFAULT_INSTANCE, null, null);
    }

    public MessageType zzbj() {
        return (MessageType) zzdd(zzgyr.NEW_MUTABLE_INSTANCE, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzhae
    public final boolean zzbw() {
        return zzk(this, true);
    }

    @Override // com.google.android.gms.internal.ads.zzhad
    public void zzcZ(zzgxx zzgxxVar) throws IOException {
        zzhan.zza().zzb(getClass()).zzj(this, zzgxy.zza(zzgxxVar));
    }

    public void zzca(int i2) {
        this.zzq = i2;
    }

    public boolean zzcc() {
        return zzaX() == 0;
    }

    public boolean zzcd() {
        return (this.zzd & zza) != 0;
    }

    public boolean zzce(int i2, zzgxq zzgxqVar) throws IOException {
        if ((i2 & 7) == 4) {
            return false;
        }
        zzj();
        return this.zzt.zzm(i2, zzgxqVar);
    }

    public abstract Object zzdd(zzgyr zzgyrVar, Object obj, Object obj2);
}
