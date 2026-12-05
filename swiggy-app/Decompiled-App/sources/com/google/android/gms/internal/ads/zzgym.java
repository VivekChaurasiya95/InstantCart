package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.android.gms.internal.ads.zzgym;
import com.google.android.gms.internal.ads.zzgys;
import com.google.gson.internal.c;
import java.io.IOException;
import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
public class zzgym<MessageType extends zzgys<MessageType, BuilderType>, BuilderType extends zzgym<MessageType, BuilderType>> extends zzgws<MessageType, BuilderType> {
    protected MessageType zza;
    private final MessageType zzb;

    public zzgym(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzcd()) {
            c.t("Default instance must be immutable.");
            throw null;
        }
        this.zza = (MessageType) zza();
    }

    private MessageType zza() {
        return (MessageType) this.zzb.zzbj();
    }

    private static <MessageType> void zzb(MessageType messagetype, MessageType messagetype2) {
        zzhan.zza().zzb(messagetype.getClass()).zzg(messagetype, messagetype2);
    }

    @Override // com.google.android.gms.internal.ads.zzgws
    public /* bridge */ /* synthetic */ zzgws zzaD(zzgwt zzgwtVar) {
        zzbi((zzgys) zzgwtVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgws
    /* JADX INFO: renamed from: zzaK */
    public /* bridge */ /* synthetic */ zzgws zzaW(zzgxq zzgxqVar, zzgyc zzgycVar) throws IOException {
        zzbk(zzgxqVar, zzgycVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgws
    /* JADX INFO: renamed from: zzaN */
    public /* bridge */ /* synthetic */ zzgws zzaZ(byte[] bArr, int i2, int i3) throws zzgzh {
        zzbl(bArr, i2, i3);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgws
    /* JADX INFO: renamed from: zzaO */
    public /* bridge */ /* synthetic */ zzgws zzba(byte[] bArr, int i2, int i3, zzgyc zzgycVar) throws zzgzh {
        zzbm(bArr, i2, i3, zzgycVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgws
    public /* bridge */ /* synthetic */ zzhac zzaW(zzgxq zzgxqVar, zzgyc zzgycVar) throws IOException {
        zzbk(zzgxqVar, zzgycVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgws
    public /* bridge */ /* synthetic */ zzhac zzaZ(byte[] bArr, int i2, int i3) throws zzgzh {
        zzbl(bArr, i2, i3);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgws
    public /* bridge */ /* synthetic */ zzhac zzba(byte[] bArr, int i2, int i3, zzgyc zzgycVar) throws zzgzh {
        zzbm(bArr, i2, i3, zzgycVar);
        return this;
    }

    public final BuilderType zzbg() {
        if (this.zzb.zzcd()) {
            c.t("Default instance must be immutable.");
            return null;
        }
        this.zza = (MessageType) zza();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgws
    /* JADX INFO: renamed from: zzbh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public BuilderType zzaP() {
        BuilderType buildertype = (BuilderType) zzbt().zzcY();
        buildertype.zza = (MessageType) zzbs();
        return buildertype;
    }

    public BuilderType zzbi(MessageType messagetype) {
        zzbj(messagetype);
        return this;
    }

    public BuilderType zzbj(MessageType messagetype) {
        if (zzbt().equals(messagetype)) {
            return this;
        }
        zzbu();
        zzb(this.zza, messagetype);
        return this;
    }

    public BuilderType zzbk(zzgxq zzgxqVar, zzgyc zzgycVar) throws IOException {
        zzbu();
        try {
            zzhan.zza().zzb(this.zza.getClass()).zzh(this.zza, zzgxr.zzq(zzgxqVar), zzgycVar);
            return this;
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof IOException) {
                throw ((IOException) e2.getCause());
            }
            throw e2;
        }
    }

    public BuilderType zzbl(byte[] bArr, int i2, int i3) throws zzgzh {
        int i4 = zzgyc.zzb;
        int i5 = zzhan.zza;
        zzbm(bArr, i2, i3, zzgyc.zza);
        return this;
    }

    public BuilderType zzbm(byte[] bArr, int i2, int i3, zzgyc zzgycVar) throws zzgzh {
        zzbu();
        try {
            zzhan.zza().zzb(this.zza.getClass()).zzi(this.zza, bArr, i2, i2 + i3, new zzgwy(zzgycVar));
            return this;
        } catch (zzgzh e2) {
            throw e2;
        } catch (IOException e3) {
            b.c("Reading from byte array should not throw IOException.", e3);
            return null;
        } catch (IndexOutOfBoundsException unused) {
            d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    /* JADX INFO: renamed from: zzbn, reason: merged with bridge method [inline-methods] */
    public final MessageType zzbr() {
        MessageType messagetype = (MessageType) zzbs();
        if (messagetype.zzbw()) {
            return messagetype;
        }
        throw zzgws.zzbb(messagetype);
    }

    @Override // com.google.android.gms.internal.ads.zzhac
    /* JADX INFO: renamed from: zzbo, reason: merged with bridge method [inline-methods] */
    public MessageType zzbs() {
        boolean zZzcd = this.zza.zzcd();
        MessageType messagetype = this.zza;
        if (!zZzcd) {
            return messagetype;
        }
        messagetype.zzbU();
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhae
    /* JADX INFO: renamed from: zzbp, reason: merged with bridge method [inline-methods] */
    public MessageType zzbt() {
        return this.zzb;
    }

    public /* bridge */ /* synthetic */ zzhac zzbq() {
        zzbg();
        return this;
    }

    public final void zzbu() {
        if (this.zza.zzcd()) {
            return;
        }
        zzbv();
    }

    public void zzbv() {
        MessageType messagetype = (MessageType) zza();
        zzb(messagetype, this.zza);
        this.zza = messagetype;
    }

    @Override // com.google.android.gms.internal.ads.zzhae
    public final boolean zzbw() {
        return zzgys.zzk(this.zza, false);
    }
}
