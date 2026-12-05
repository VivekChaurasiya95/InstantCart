package org.bouncycastle.pqc.jcajce.provider.newhope;

import in.swiggy.android.utils.toolargetool.d;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.Key;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.asn1.pkcs.c;
import org.bouncycastle.asn1.q;
import org.bouncycastle.pqc.crypto.newhope.a;

/* JADX INFO: loaded from: classes8.dex */
public class BCNHPrivateKey implements Key, PrivateKey {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient a f90001a;
    public transient q b;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        c cVarH = c.h((byte[]) objectInputStream.readObject());
        this.b = cVarH.f89369d;
        this.f90001a = (a) in.swiggy.android.widget.list.label.di.a.q(cVarH);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof BCNHPrivateKey) {
            return Arrays.equals(n.j(this.f90001a.f89894a), n.j(((BCNHPrivateKey) obj).f90001a.f89894a));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return d.n(this.f90001a, this.b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return n.A(n.j(this.f90001a.f89894a));
    }
}
