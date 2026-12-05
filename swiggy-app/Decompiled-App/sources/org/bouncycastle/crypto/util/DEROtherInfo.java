package org.bouncycastle.crypto.util;

import java.io.IOException;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.x509.a;

/* JADX INFO: loaded from: classes8.dex */
public class DEROtherInfo {
    private final s0 sequence;

    public static final class Builder {
        private final a algorithmID;
        private final l partyUVInfo;
        private final l partyVInfo;
        private r suppPrivInfo;
        private r suppPubInfo;

        public Builder(a aVar, byte[] bArr, byte[] bArr2) {
            this.algorithmID = aVar;
            this.partyUVInfo = DerUtil.getOctetString(bArr);
            this.partyVInfo = DerUtil.getOctetString(bArr2);
        }

        public DEROtherInfo build() {
            d dVar = new d();
            dVar.a(this.algorithmID);
            dVar.a(this.partyUVInfo);
            dVar.a(this.partyVInfo);
            r rVar = this.suppPubInfo;
            if (rVar != null) {
                dVar.a(rVar);
            }
            r rVar2 = this.suppPrivInfo;
            if (rVar2 != null) {
                dVar.a(rVar2);
            }
            s0 s0Var = new s0(dVar);
            s0Var.b = -1;
            return new DEROtherInfo(s0Var);
        }

        public Builder withSuppPrivInfo(byte[] bArr) {
            this.suppPrivInfo = new v0(false, 1, DerUtil.getOctetString(bArr), 0);
            return this;
        }

        public Builder withSuppPubInfo(byte[] bArr) {
            this.suppPubInfo = new v0(false, 0, DerUtil.getOctetString(bArr), 0);
            return this;
        }
    }

    private DEROtherInfo(s0 s0Var) {
        this.sequence = s0Var;
    }

    public byte[] getEncoded() throws IOException {
        return this.sequence.getEncoded();
    }
}
