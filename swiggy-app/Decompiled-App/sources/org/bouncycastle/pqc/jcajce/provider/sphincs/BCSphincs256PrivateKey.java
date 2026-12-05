package org.bouncycastle.pqc.jcajce.provider.sphincs;

import in.swiggy.android.utils.toolargetool.d;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.pkcs.c;
import org.bouncycastle.asn1.q;
import org.bouncycastle.pqc.asn1.e;
import org.bouncycastle.pqc.asn1.h;
import org.bouncycastle.pqc.crypto.sphincs.a;

/* JADX INFO: loaded from: classes8.dex */
public class BCSphincs256PrivateKey implements PrivateKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient k f90013a;
    public transient a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient q f90014c;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        c cVarH = c.h((byte[]) objectInputStream.readObject());
        this.f90014c = cVarH.f89369d;
        this.f90013a = h.h(cVarH.b.b).b.f89453a;
        this.b = (a) in.swiggy.android.widget.list.label.di.a.q(cVarH);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCSphincs256PrivateKey) {
            BCSphincs256PrivateKey bCSphincs256PrivateKey = (BCSphincs256PrivateKey) obj;
            if (this.f90013a.k(bCSphincs256PrivateKey.f90013a) && Arrays.equals(n.g(this.b.b), n.g(bCSphincs256PrivateKey.b.b))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            a aVar = this.b;
            return (aVar.f89878a != null ? d.n(aVar, this.f90014c) : new c(new org.bouncycastle.asn1.x509.a(e.f89809d, new h(new org.bouncycastle.asn1.x509.a(this.f90013a))), new p0(n.g(this.b.b)), this.f90014c, null)).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return (n.x(n.g(this.b.b)) * 37) + this.f90013a.f89322a.hashCode();
    }
}
