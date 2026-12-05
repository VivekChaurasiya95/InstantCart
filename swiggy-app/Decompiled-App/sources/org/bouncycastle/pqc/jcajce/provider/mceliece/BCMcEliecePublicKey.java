package org.bouncycastle.pqc.jcajce.provider.mceliece;

import androidx.camera.camera2.internal.l;
import java.io.IOException;
import java.security.PublicKey;
import org.bouncycastle.asn1.x509.a;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.pqc.asn1.e;
import org.bouncycastle.pqc.crypto.mceliece.f;

/* JADX INFO: loaded from: classes8.dex */
public class BCMcEliecePublicKey implements PublicKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f90000a;

    public final boolean equals(Object obj) {
        if (obj instanceof BCMcEliecePublicKey) {
            f fVar = this.f90000a;
            int i2 = fVar.f89892a;
            f fVar2 = ((BCMcEliecePublicKey) obj).f90000a;
            if (i2 == fVar2.f89892a && fVar.b == fVar2.b && fVar.f89893f.equals(fVar2.f89893f)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        f fVar = this.f90000a;
        try {
            return new d(new a(e.b), new org.bouncycastle.pqc.asn1.d(fVar.f89892a, fVar.b, fVar.f89893f)).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        f fVar = this.f90000a;
        return fVar.f89893f.hashCode() + (((fVar.b * 37) + fVar.f89892a) * 37);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("McEliecePublicKey:\n length of the code         : ");
        f fVar = this.f90000a;
        StringBuilder sbZ = l.z(l.r(l.z(l.r(sb, fVar.f89892a, "\n"), " error correction capability: "), fVar.b, "\n"), " generator matrix           : ");
        sbZ.append(fVar.f89893f);
        return sbZ.toString();
    }
}
