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
import org.bouncycastle.pqc.asn1.i;
import org.bouncycastle.pqc.crypto.xmss.r;

/* JADX INFO: loaded from: classes8.dex */
public class BCXMSSPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 8568701712864512338L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient r f90019a;
    public transient k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient q f90020c;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        c cVarH = c.h((byte[]) objectInputStream.readObject());
        this.f90020c = cVarH.f89369d;
        this.b = i.h(cVarH.b.b).f89829c.f89453a;
        this.f90019a = (r) a.q(cVarH);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCXMSSPrivateKey) {
            BCXMSSPrivateKey bCXMSSPrivateKey = (BCXMSSPrivateKey) obj;
            if (this.b.k(bCXMSSPrivateKey.b) && Arrays.equals(this.f90019a.a(), bCXMSSPrivateKey.f90019a.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return d.n(this.f90019a, this.f90020c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return (n.x(this.f90019a.a()) * 37) + this.b.f89322a.hashCode();
    }
}
