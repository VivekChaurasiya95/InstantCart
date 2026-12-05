package com.google.android.gms.internal.ads;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.ads.zzgws;
import com.google.android.gms.internal.ads.zzgwt;
import com.google.gson.internal.c;
import defpackage.a0;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzgws<MessageType extends zzgwt<MessageType, BuilderType>, BuilderType extends zzgws<MessageType, BuilderType>> implements zzhac {
    private String zza(String str) {
        return l.q("Reading ", getClass().getName(), " from a ", str, " threw an IOException (should never happen).");
    }

    private static <T> void zzb(Iterable<T> iterable, List<? super T> list) {
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof zzhao) {
                ((zzhao) list).zze(list.size() + size);
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    zzc(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i2 = 0; i2 < size3; i2++) {
            a0 a0Var = (Object) list2.get(i2);
            if (a0Var == null) {
                zzc(list, size2);
            }
            list.add(a0Var);
        }
    }

    public static zzhbh zzbb(zzhad zzhadVar) {
        return new zzhbh(zzhadVar);
    }

    @Deprecated
    public static <T> void zzbc(Iterable<T> iterable, Collection<? super T> collection) {
        zzbd(iterable, (List) collection);
    }

    public static <T> void zzbd(Iterable<T> iterable, List<? super T> list) {
        byte[] bArr = zzgzf.zzb;
        iterable.getClass();
        if (!(iterable instanceof zzgzp)) {
            if (iterable instanceof zzham) {
                list.addAll((Collection) iterable);
                return;
            } else {
                zzb(iterable, list);
                return;
            }
        }
        List listZza = ((zzgzp) iterable).zza();
        zzgzp zzgzpVar = (zzgzp) list;
        int size = list.size();
        for (Object obj : listZza) {
            if (obj == null) {
                String strJ = l.j(zzgzpVar.size() - size, "Element at index ", " is null.");
                int size2 = zzgzpVar.size();
                while (true) {
                    size2--;
                    if (size2 < size) {
                        c.s(strJ);
                        return;
                    }
                    zzgzpVar.remove(size2);
                }
            } else if (obj instanceof zzgxk) {
                zzgzpVar.zzb();
            } else if (obj instanceof byte[]) {
                byte[] bArr2 = (byte[]) obj;
                zzgxk.zzv(bArr2, 0, bArr2.length);
                zzgzpVar.zzb();
            } else {
                zzgzpVar.add((String) obj);
            }
        }
    }

    private static void zzc(List<?> list, int i2) {
        String strJ = l.j(list.size() - i2, "Element at index ", " is null.");
        int size = list.size();
        while (true) {
            size--;
            if (size < i2) {
                throw new NullPointerException(strJ);
            }
            list.remove(size);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzaC, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract BuilderType zzaP();

    public abstract BuilderType zzaD(MessageType messagetype);

    public BuilderType zzaE(zzgxk zzgxkVar) throws zzgzh {
        try {
            zzgxq zzgxqVarZzl = zzgxkVar.zzl();
            zzaR(zzgxqVarZzl);
            zzgxqVarZzl.zzy(0);
            return this;
        } catch (zzgzh e2) {
            throw e2;
        } catch (IOException e3) {
            b.c(zza("ByteString"), e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: zzaF, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaR(zzgxq zzgxqVar) throws IOException {
        int i2 = zzgyc.zzb;
        int i3 = zzhan.zza;
        return (BuilderType) zzaW(zzgxqVar, zzgyc.zza);
    }

    /* JADX INFO: renamed from: zzaG, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaS(zzhad zzhadVar) {
        if (zzbt().getClass().isInstance(zzhadVar)) {
            return (BuilderType) zzaD((zzgwt) zzhadVar);
        }
        c.t("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public BuilderType zzaH(InputStream inputStream) throws IOException {
        zzgxq zzgxqVarZzG = zzgxq.zzG(inputStream, 4096);
        zzaR(zzgxqVarZzG);
        zzgxqVarZzG.zzy(0);
        return this;
    }

    /* JADX INFO: renamed from: zzaI, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaU(byte[] bArr) throws zzgzh {
        return (BuilderType) zzaZ(bArr, 0, bArr.length);
    }

    public BuilderType zzaJ(zzgxk zzgxkVar, zzgyc zzgycVar) throws zzgzh {
        try {
            zzgxq zzgxqVarZzl = zzgxkVar.zzl();
            zzaW(zzgxqVarZzl, zzgycVar);
            zzgxqVarZzl.zzy(0);
            return this;
        } catch (zzgzh e2) {
            throw e2;
        } catch (IOException e3) {
            b.c(zza("ByteString"), e3);
            return null;
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzaK, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType zzaW(zzgxq zzgxqVar, zzgyc zzgycVar) throws IOException;

    public BuilderType zzaL(InputStream inputStream, zzgyc zzgycVar) throws IOException {
        zzgxq zzgxqVarZzG = zzgxq.zzG(inputStream, 4096);
        zzaW(zzgxqVarZzG, zzgycVar);
        zzgxqVarZzG.zzy(0);
        return this;
    }

    /* JADX INFO: renamed from: zzaM, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaY(byte[] bArr, zzgyc zzgycVar) throws zzgzh {
        return (BuilderType) zzba(bArr, 0, bArr.length, zzgycVar);
    }

    @Override // 
    /* JADX INFO: renamed from: zzaN, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaZ(byte[] bArr, int i2, int i3) throws zzgzh {
        try {
            zzgxq zzgxqVarZzH = zzgxq.zzH(bArr, i2, i3, false);
            zzaR(zzgxqVarZzH);
            zzgxqVarZzH.zzy(0);
            return this;
        } catch (zzgzh e2) {
            throw e2;
        } catch (IOException e3) {
            b.c(zza("byte array"), e3);
            return null;
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzaO, reason: merged with bridge method [inline-methods] */
    public BuilderType zzba(byte[] bArr, int i2, int i3, zzgyc zzgycVar) throws zzgzh {
        try {
            zzgxq zzgxqVarZzH = zzgxq.zzH(bArr, i2, i3, false);
            zzaW(zzgxqVarZzH, zzgycVar);
            zzgxqVarZzH.zzy(0);
            return this;
        } catch (zzgzh e2) {
            throw e2;
        } catch (IOException e3) {
            b.c(zza("byte array"), e3);
            return null;
        }
    }

    public /* bridge */ /* synthetic */ zzhac zzaQ(zzgxk zzgxkVar) throws zzgzh {
        zzaE(zzgxkVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhac zzaT(InputStream inputStream) throws IOException {
        zzaH(inputStream);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhac zzaV(zzgxk zzgxkVar, zzgyc zzgycVar) throws zzgzh {
        zzaJ(zzgxkVar, zzgycVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhac zzaX(InputStream inputStream, zzgyc zzgycVar) throws IOException {
        zzaL(inputStream, zzgycVar);
        return this;
    }

    public boolean zzbe(InputStream inputStream) throws IOException {
        int i2 = zzgyc.zzb;
        int i3 = zzhan.zza;
        return zzbf(inputStream, zzgyc.zza);
    }

    public boolean zzbf(InputStream inputStream, zzgyc zzgycVar) throws IOException {
        int i2 = inputStream.read();
        if (i2 == -1) {
            return false;
        }
        zzaL(new zzgwr(inputStream, zzgxq.zzE(i2, inputStream)), zzgycVar);
        return true;
    }
}
