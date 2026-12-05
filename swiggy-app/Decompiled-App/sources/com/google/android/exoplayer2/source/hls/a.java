package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.google.android.exoplayer2.upstream.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.j f18436a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f18437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CipherInputStream f18438d;

    public a(com.google.android.exoplayer2.upstream.j jVar, byte[] bArr, byte[] bArr2) {
        this.f18436a = jVar;
        this.b = bArr;
        this.f18437c = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void C(com.google.android.exoplayer2.upstream.q qVar) {
        qVar.getClass();
        this.f18436a.C(qVar);
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        if (this.f18438d != null) {
            this.f18438d = null;
            this.f18436a.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return this.f18436a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Map k() {
        return this.f18436a.k();
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        this.f18438d.getClass();
        int i4 = this.f18438d.read(bArr, i2, i3);
        if (i4 < 0) {
            return -1;
        }
        return i4;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(com.google.android.exoplayer2.upstream.m mVar) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, CLConstants.AES_KEY_VAULT_KEY), new IvParameterSpec(this.f18437c));
                com.google.android.exoplayer2.upstream.k kVar = new com.google.android.exoplayer2.upstream.k(this.f18436a, mVar);
                this.f18438d = new CipherInputStream(kVar, cipher);
                kVar.a();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e2) {
                kotlinx.io.a.n(e2);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e3) {
            kotlinx.io.a.n(e3);
            return 0L;
        }
    }
}
