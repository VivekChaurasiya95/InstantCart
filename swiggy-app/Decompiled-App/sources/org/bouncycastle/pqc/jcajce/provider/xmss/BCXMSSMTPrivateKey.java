package org.bouncycastle.pqc.jcajce.provider.xmss;

import in.swiggy.android.utils.toolargetool.d;
import in.swiggy.android.widget.list.label.di.a;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.pkcs.c;
import org.bouncycastle.asn1.q;
import org.bouncycastle.pqc.asn1.j;
import org.bouncycastle.pqc.crypto.xmss.o;

/* JADX INFO: loaded from: classes8.dex */
public class BCXMSSMTPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 7682140473044521395L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient k f90016a;
    public transient o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient q f90017c;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        c cVarH = c.h((byte[]) objectInputStream.readObject());
        this.f90017c = cVarH.f89369d;
        this.f90016a = j.h(cVarH.b.b).f89832d.f89453a;
        this.b = (o) a.q(cVarH);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCXMSSMTPrivateKey) {
            BCXMSSMTPrivateKey bCXMSSMTPrivateKey = (BCXMSSMTPrivateKey) obj;
            if (this.f90016a.k(bCXMSSMTPrivateKey.f90016a) && Arrays.equals(this.b.a(), bCXMSSMTPrivateKey.b.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return d.n(this.b, this.f90017c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return (n.x(this.b.a()) * 37) + this.f90016a.f89322a.hashCode();
    }
}
