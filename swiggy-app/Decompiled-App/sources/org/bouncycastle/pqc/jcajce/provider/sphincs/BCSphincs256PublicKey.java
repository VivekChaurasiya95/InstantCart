package org.bouncycastle.pqc.jcajce.provider.sphincs;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.x509.a;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.pqc.asn1.e;
import org.bouncycastle.pqc.asn1.h;
import org.bouncycastle.pqc.crypto.sphincs.b;

/* JADX INFO: loaded from: classes8.dex */
public class BCSphincs256PublicKey implements PublicKey, Key {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient k f90015a;
    public transient b b;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        d dVarH = d.h((byte[]) objectInputStream.readObject());
        this.f90015a = h.h(dVarH.f89457a.b).b.f89453a;
        this.b = (b) org.bouncycastle.pqc.crypto.util.b.a(dVarH);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCSphincs256PublicKey) {
            BCSphincs256PublicKey bCSphincs256PublicKey = (BCSphincs256PublicKey) obj;
            if (this.f90015a.k(bCSphincs256PublicKey.f90015a) && Arrays.equals(n.g(this.b.b), n.g(bCSphincs256PublicKey.b.b))) {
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
            b bVar = this.b;
            return (bVar.f89878a != null ? in.swiggy.android.widget.list.unserviceable.restaurant.di.b.l(bVar) : new d(new a(e.f89809d, new h(new a(this.f90015a))), n.g(this.b.b))).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return (n.x(n.g(this.b.b)) * 37) + this.f90015a.f89322a.hashCode();
    }
}
