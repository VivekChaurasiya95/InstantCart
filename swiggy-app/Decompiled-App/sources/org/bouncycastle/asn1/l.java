package org.bouncycastle.asn1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l extends n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89324a;

    public l(byte[] bArr) {
        if (bArr != null) {
            this.f89324a = bArr;
        } else {
            com.google.gson.internal.c.s("'string' cannot be null");
            throw null;
        }
    }

    public static l p(Object obj) {
        String strE;
        if (obj == null || (obj instanceof l)) {
            return (l) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return p(n.l((byte[]) obj));
            } catch (IOException e2) {
                strE = com.google.android.gms.internal.ads.a.e(e2, new StringBuilder("failed to construct OCTET STRING from byte[]: "));
            }
        } else {
            if (obj instanceof c) {
                n nVarC = ((c) obj).c();
                if (nVarC instanceof l) {
                    return (l) nVarC;
                }
            }
            strE = "illegal object in getInstance: ".concat(obj.getClass().getName());
        }
        com.google.gson.internal.c.t(strE);
        return null;
    }

    public static l q(r rVar) {
        if (rVar.b) {
            return p(rVar.f89385c.c());
        }
        com.google.gson.internal.c.t("object implicit - explicit expected.");
        return null;
    }

    @Override // org.bouncycastle.asn1.m
    public final InputStream a() {
        return new ByteArrayInputStream(this.f89324a);
    }

    @Override // org.bouncycastle.asn1.e1
    public final n b() {
        return this;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (nVar instanceof l) {
            return Arrays.equals(this.f89324a, ((l) nVar).f89324a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.x(this.f89324a);
    }

    @Override // org.bouncycastle.asn1.n
    public n n() {
        return new p0(this.f89324a);
    }

    @Override // org.bouncycastle.asn1.n
    public n o() {
        return new p0(this.f89324a);
    }

    public final String toString() {
        in.swiggy.android.web.intentChooser.b bVar = org.bouncycastle.util.encoders.a.f90047a;
        byte[] bArr = this.f89324a;
        return ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(org.bouncycastle.util.h.a(org.bouncycastle.util.encoders.a.d(bArr.length, bArr)));
    }
}
