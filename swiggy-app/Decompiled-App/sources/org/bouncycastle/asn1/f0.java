package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.j f89297a;
    public boolean b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f89298c;

    public f0(androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        this.f89297a = jVar;
    }

    public final m a() throws IOException {
        c cVarE = this.f89297a.E();
        if (cVarE == null) {
            return null;
        }
        if (cVarE instanceof m) {
            return (m) cVarE;
        }
        kotlinx.io.a.r(cVarE.getClass(), "unknown object encountered: ");
        return null;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        m mVarA;
        int i4 = 0;
        if (this.f89298c == null) {
            if (!this.b || (mVarA = a()) == null) {
                return -1;
            }
            this.b = false;
            this.f89298c = mVarA.a();
        }
        while (true) {
            int i5 = this.f89298c.read(bArr, i2 + i4, i3 - i4);
            if (i5 >= 0) {
                i4 += i5;
                if (i4 == i3) {
                    return i4;
                }
            } else {
                m mVarA2 = a();
                if (mVarA2 == null) {
                    this.f89298c = null;
                    if (i4 < 1) {
                        return -1;
                    }
                    return i4;
                }
                this.f89298c = mVarA2.a();
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        m mVarA;
        if (this.f89298c == null) {
            if (!this.b || (mVarA = a()) == null) {
                return -1;
            }
            this.b = false;
            this.f89298c = mVarA.a();
        }
        while (true) {
            int i2 = this.f89298c.read();
            if (i2 >= 0) {
                return i2;
            }
            m mVarA2 = a();
            if (mVarA2 == null) {
                this.f89298c = null;
                return -1;
            }
            this.f89298c = mVarA2.a();
        }
    }
}
