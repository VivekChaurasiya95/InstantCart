package org.bouncycastle.pqc.jcajce.provider.newhope;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.pqc.crypto.newhope.b;

/* JADX INFO: loaded from: classes8.dex */
public class BCNHPublicKey implements Key, PublicKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient b f90002a;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f90002a = (b) org.bouncycastle.pqc.crypto.util.b.a(d.h((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCNHPublicKey)) {
            return false;
        }
        return Arrays.equals(n.g(this.f90002a.f89895a), n.g(((BCNHPublicKey) obj).f90002a.f89895a));
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.l(this.f90002a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return n.x(n.g(this.f90002a.f89895a));
    }
}
