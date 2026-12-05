package com.google.android.gms.internal.ads;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.ads.zzgws;
import com.google.android.gms.internal.ads.zzgwt;
import com.google.gson.internal.c;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzgwt<MessageType extends zzgwt<MessageType, BuilderType>, BuilderType extends zzgws<MessageType, BuilderType>> implements zzhad {
    protected int zzq = 0;

    public static <T> void zzaQ(Iterable<T> iterable, List<? super T> list) {
        zzgws.zzbd(iterable, list);
    }

    public static void zzaR(zzgxk zzgxkVar) throws IllegalArgumentException {
        if (zzgxkVar.zzp()) {
            return;
        }
        c.t("Byte string is not UTF-8.");
    }

    private String zzdI(String str) {
        return l.q("Serializing ", getClass().getName(), " to a ", str, " threw an IOException (should never happen).");
    }

    public int zzaL() {
        throw new UnsupportedOperationException();
    }

    public int zzaM(zzhaw zzhawVar) {
        return zzaL();
    }

    @Override // com.google.android.gms.internal.ads.zzhad
    public zzgxk zzaN() {
        try {
            int iZzaY = zzaY();
            zzgxk zzgxkVar = zzgxk.zzb;
            byte[] bArr = new byte[iZzaY];
            int i2 = zzgxx.zzf;
            zzgxt zzgxtVar = new zzgxt(bArr, 0, iZzaY);
            zzcZ(zzgxtVar);
            zzgxtVar.zzF();
            return new zzgxh(bArr);
        } catch (IOException e2) {
            b.c(zzdI("ByteString"), e2);
            return null;
        }
    }

    public zzhai zzaO() {
        throw new UnsupportedOperationException("mutableCopy() is not implemented.");
    }

    public zzhbh zzaP() {
        return new zzhbh(this);
    }

    public void zzaS(int i2) {
        throw new UnsupportedOperationException();
    }

    public void zzaT(OutputStream outputStream) throws IOException {
        int iZzaY = zzaY();
        zzgxv zzgxvVar = new zzgxv(outputStream, zzgxx.zzB(zzgxx.zzD(iZzaY) + iZzaY));
        zzgxvVar.zzu(iZzaY);
        zzcZ(zzgxvVar);
        zzgxvVar.zzK();
    }

    public void zzaU(OutputStream outputStream) throws IOException {
        zzgxv zzgxvVar = new zzgxv(outputStream, zzgxx.zzB(zzaY()));
        zzcZ(zzgxvVar);
        zzgxvVar.zzK();
    }

    public byte[] zzaV() {
        try {
            int iZzaY = zzaY();
            byte[] bArr = new byte[iZzaY];
            int i2 = zzgxx.zzf;
            zzgxt zzgxtVar = new zzgxt(bArr, 0, iZzaY);
            zzcZ(zzgxtVar);
            zzgxtVar.zzF();
            return bArr;
        } catch (IOException e2) {
            b.c(zzdI("byte array"), e2);
            return null;
        }
    }
}
