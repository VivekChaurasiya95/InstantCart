package org.bouncycastle.pqc.jcajce.provider.lms;

import defpackage.e;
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
import org.bouncycastle.pqc.crypto.lms.f;

/* JADX INFO: loaded from: classes8.dex */
public class BCLMSPrivateKey implements PrivateKey, Key {
    private static final long serialVersionUID = 8568701712864512338L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient f f89994a;
    public transient q b;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        c cVarH = c.h((byte[]) objectInputStream.readObject());
        this.b = cVarH.f89369d;
        this.f89994a = (f) in.swiggy.android.widget.list.label.di.a.q(cVarH);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCLMSPrivateKey) {
            try {
                return Arrays.equals(this.f89994a.getEncoded(), ((BCLMSPrivateKey) obj).f89994a.getEncoded());
            } catch (IOException unused) {
                e.f("unable to perform equals");
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return d.n(this.f89994a, this.b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        try {
            return n.x(this.f89994a.getEncoded());
        } catch (IOException unused) {
            e.f("unable to calculate hashCode");
            return 0;
        }
    }
}
