package org.jose4j.jwe;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends org.jose4j.jwa.g implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.view.recycler.c f90199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f90200e;

    public c(String str, int i2) {
        this.b = str;
        this.f90193c = "AES/GCM/NoPadding";
        KeyPersuasion keyPersuasion = KeyPersuasion.NONE;
        this.f90199d = new in.swiggy.dls.componentkit.view.recycler.c(15);
        this.f90200e = i2;
    }

    @Override // org.jose4j.jwe.l
    public final void a(Key key, f fVar) throws InvalidKeyException {
        _COROUTINE.a.L(key, this.b, this.f90200e);
    }

    @Override // org.jose4j.jwe.l
    public final void b(Key key, f fVar) throws InvalidKeyException {
        _COROUTINE.a.L(key, this.b, this.f90200e);
    }

    @Override // org.jose4j.jwe.l
    public final Key e(in.swiggy.klytics.transformer.c cVar, byte[] bArr, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        byte[] bArrB = new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).b(bVar.b("tag"));
        Cipher cipher = (Cipher) cVar.b;
        this.f90199d.getClass();
        byte[] bArrC = in.swiggy.dls.componentkit.view.recycler.c.c(bArr, bArrB, null, cipher);
        lVar.getClass();
        return new SecretKeySpec(bArrC, CLConstants.AES_KEY_VAULT_KEY);
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.klytics.transformer.c g(Key key, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) {
        byte[] bArrB = new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null).b(bVar.b("iv"));
        Object obj = aVar.b;
        return new in.swiggy.klytics.transformer.c(null, this.f90199d.h(key, bArrB, 2), null, null);
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a j(Key key, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, byte[] bArr, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        byte[] bArrB;
        aVar.getClass();
        if (bArr == null) {
            bArr = org.jose4j.lang.a.f(lVar.b);
        }
        org.jose4j.base64url.internal.apache.commons.codec.binary.a aVar2 = new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null);
        String strB = bVar.b("iv");
        if (strB == null) {
            bArrB = org.jose4j.lang.a.f(12);
            bVar.c("iv", aVar2.d(bArrB));
        } else {
            bArrB = aVar2.b(strB);
        }
        com.airbnb.lottie.network.f fVarE = this.f90199d.e(key, bArrB, bArr, null);
        byte[] bArr2 = (byte[]) fVarE.b;
        bVar.c("tag", aVar2.d((byte[]) fVarE.f14457c));
        return new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(bArr, bArr2);
    }

    @Override // org.jose4j.jwa.a
    public final boolean l() {
        return this.f90199d.k(this.f90192a, this.f90200e, this.b);
    }
}
