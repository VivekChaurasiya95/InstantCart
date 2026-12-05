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
import org.bouncycastle.pqc.crypto.xmss.s;

/* JADX INFO: loaded from: classes8.dex */
public class BCXMSSPublicKey implements PublicKey {
    private static final long serialVersionUID = -5617456225328969766L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient s f90021a;
    public transient k b;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        s sVar = (s) b.a(d.h((byte[]) objectInputStream.readObject()));
        this.f90021a = sVar;
        this.b = a.s(sVar.f89956a);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCXMSSPublicKey) {
            BCXMSSPublicKey bCXMSSPublicKey = (BCXMSSPublicKey) obj;
            try {
                if (this.b.k(bCXMSSPublicKey.b) && Arrays.equals(this.f90021a.getEncoded(), bCXMSSPublicKey.f90021a.getEncoded())) {
                    return true;
                }
            } catch (IOException unused) {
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
            return in.swiggy.android.widget.list.unserviceable.restaurant.di.b.l(this.f90021a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        try {
            return (n.x(this.f90021a.getEncoded()) * 37) + this.b.f89322a.hashCode();
        } catch (IOException unused) {
            return this.b.f89322a.hashCode();
        }
    }
}
