package org.bouncycastle.pqc.jcajce.provider.mceliece;

import androidx.camera.camera2.internal.l;
import java.io.IOException;
import java.security.PublicKey;
import org.bouncycastle.asn1.x509.a;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.pqc.asn1.b;
import org.bouncycastle.pqc.asn1.e;
import org.bouncycastle.pqc.crypto.mceliece.c;

/* JADX INFO: loaded from: classes8.dex */
public class BCMcElieceCCA2PublicKey implements CipherParameters, PublicKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f89998a;

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof BCMcElieceCCA2PublicKey)) {
            c cVar = this.f89998a;
            int i2 = cVar.b;
            c cVar2 = ((BCMcElieceCCA2PublicKey) obj).f89998a;
            if (i2 == cVar2.b && cVar.f89884f == cVar2.f89884f && cVar.f89885i.equals(cVar2.f89885i)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        c cVar = this.f89998a;
        try {
            return new d(new a(e.f89808c), new b(cVar.b, cVar.f89884f, cVar.f89885i, in.swiggy.android.widget.griddishfirst.view.di.a.x(cVar.f89878a))).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        c cVar = this.f89998a;
        return cVar.f89885i.hashCode() + (((cVar.f89884f * 37) + cVar.b) * 37);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("McEliecePublicKey:\n length of the code         : ");
        c cVar = this.f89998a;
        StringBuilder sbZ = l.z(l.r(l.z(l.r(sb, cVar.b, "\n"), " error correction capability: "), cVar.f89884f, "\n"), " generator matrix           : ");
        sbZ.append(cVar.f89885i.toString());
        return sbZ.toString();
    }
}
