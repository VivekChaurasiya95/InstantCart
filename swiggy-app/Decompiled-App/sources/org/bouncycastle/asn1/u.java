package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements c, e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89430a;
    public final androidx.compose.foundation.lazy.staggeredgrid.j b;

    public u(int i2, androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        this.f89430a = i2;
        this.b = jVar;
    }

    @Override // org.bouncycastle.asn1.e1
    public final n b() throws IOException {
        d dVarG = this.b.G();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i2 = 0; i2 != dVarG.b; i2++) {
            try {
                byteArrayOutputStream.write(((i) dVarG.b(i2)).g("BER"));
            } catch (IOException e2) {
                throw new ASN1ParsingException("malformed object: " + e2, e2);
            }
        }
        return new t(byteArrayOutputStream.toByteArray(), this.f89430a, 0, true);
    }

    @Override // org.bouncycastle.asn1.c
    public final n c() {
        try {
            return b();
        } catch (IOException e2) {
            throw new ASN1ParsingException(e2.getMessage(), e2);
        }
    }
}
