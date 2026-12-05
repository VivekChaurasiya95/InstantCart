package org.bouncycastle.pqc.jcajce.provider.qtesla;

import in.swiggy.android.restaurantlistingpage.repeatitems.e;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.pqc.crypto.qtesla.b;

/* JADX INFO: loaded from: classes8.dex */
public class BCqTESLAPublicKey implements PublicKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient b f90004a;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f90004a = (b) org.bouncycastle.pqc.crypto.util.b.a(d.h((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCqTESLAPublicKey) {
            BCqTESLAPublicKey bCqTESLAPublicKey = (BCqTESLAPublicKey) obj;
            b bVar = this.f90004a;
            if (bVar.f89897a == bCqTESLAPublicKey.f90004a.f89897a && Arrays.equals(n.g(bVar.b), n.g(bCqTESLAPublicKey.f90004a.b))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return e.p(this.f90004a.f89897a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.l(this.f90004a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        b bVar = this.f90004a;
        return (n.x(n.g(bVar.b)) * 37) + bVar.f89897a;
    }
}
