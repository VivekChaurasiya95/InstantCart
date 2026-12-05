package org.bouncycastle.crypto.util;

import com.google.android.gms.internal.ads.a;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.p0;

/* JADX INFO: loaded from: classes8.dex */
class DerUtil {
    public static l getOctetString(byte[] bArr) {
        return bArr == null ? new p0(new byte[0]) : new p0(n.g(bArr));
    }

    public static byte[] toByteArray(org.bouncycastle.asn1.n nVar) {
        try {
            return nVar.getEncoded();
        } catch (IOException e2) {
            throw new IllegalStateException(a.e(e2, new StringBuilder("Cannot get encoding: "))) { // from class: org.bouncycastle.crypto.util.DerUtil.1
                @Override // java.lang.Throwable
                public Throwable getCause() {
                    return e2;
                }
            };
        }
    }
}
