package org.bouncycastle.pqc.jcajce.provider.xmss;

import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import java.util.Arrays;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.x509.d;
import org.bouncycastle.pqc.crypto.util.b;
import org.bouncycastle.pqc.crypto.xmss.p;

/* JADX INFO: loaded from: classes8.dex */
public class BCXMSSMTPublicKey implements PublicKey {
    private static final long serialVersionUID = 3230324130542413475L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient k f90018a;
    public transient p b;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        p pVar = (p) b.a(d.h((byte[]) objectInputStream.readObject()));
        this.b = pVar;
        this.f90018a = a.s(pVar.f89878a);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCXMSSMTPublicKey) {
            BCXMSSMTPublicKey bCXMSSMTPublicKey = (BCXMSSMTPublicKey) obj;
            if (this.f90018a.k(bCXMSSMTPublicKey.f90018a) && Arrays.equals(this.b.a(), bCXMSSMTPublicKey.b.a())) {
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
            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.l(this.b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return (n.x(this.b.a()) * 37) + this.f90018a.f89322a.hashCode();
    }
}
