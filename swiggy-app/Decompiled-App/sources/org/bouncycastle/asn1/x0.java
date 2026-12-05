package org.bouncycastle.asn1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class x0 extends n {
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89452a;

    public x0(byte[] bArr) {
        this.f89452a = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (!(nVar instanceof x0)) {
            return false;
        }
        return Arrays.equals(this.f89452a, ((x0) nVar).f89452a);
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.x(this.f89452a);
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) {
        dVar.o(28, z, this.f89452a);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        byte[] bArr = this.f89452a;
        return j1.a(bArr.length) + 1 + bArr.length;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
        try {
            byte[] encoded = getEncoded();
            for (int i2 = 0; i2 != encoded.length; i2++) {
                int i3 = (encoded[i2] >>> 4) & 15;
                char[] cArr = b;
                stringBuffer.append(cArr[i3]);
                stringBuffer.append(cArr[encoded[i2] & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException unused) {
            throw new ASN1ParsingException("internal error encoding UniversalString");
        }
    }
}
