package org.bouncycastle.pqc.jcajce.provider.qtesla;

import in.swiggy.android.restaurantlistingpage.repeatitems.e;
import in.swiggy.android.utils.toolargetool.d;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.asn1.pkcs.c;
import org.bouncycastle.asn1.q;
import org.bouncycastle.pqc.crypto.qtesla.a;

/* JADX INFO: loaded from: classes8.dex */
public class BCqTESLAPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient a f90003a;
    public transient q b;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        c cVarH = c.h((byte[]) objectInputStream.readObject());
        this.b = cVarH.f89369d;
        this.f90003a = (a) in.swiggy.android.widget.list.label.di.a.q(cVarH);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCqTESLAPrivateKey) {
            BCqTESLAPrivateKey bCqTESLAPrivateKey = (BCqTESLAPrivateKey) obj;
            a aVar = this.f90003a;
            if (aVar.f89896a == bCqTESLAPrivateKey.f90003a.f89896a && Arrays.equals(n.g(aVar.b), n.g(bCqTESLAPrivateKey.f90003a.b))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return e.p(this.f90003a.f89896a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return d.n(this.f90003a, this.b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        a aVar = this.f90003a;
        return (n.x(n.g(aVar.b)) * 37) + aVar.f89896a;
    }
}
