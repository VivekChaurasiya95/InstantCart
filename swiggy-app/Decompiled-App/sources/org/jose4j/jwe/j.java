package org.jose4j.jwe;

import java.security.Key;
import javax.crypto.spec.SecretKeySpec;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends org.jose4j.jwa.g implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f90204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.parser.l f90205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f90206f;

    public j(String str, d dVar) {
        this.b = str;
        this.f90193c = "N/A";
        KeyPersuasion keyPersuasion = KeyPersuasion.NONE;
        this.f90204d = dVar;
        i iVar = new i();
        iVar.f90203d = "alg";
        this.f90206f = iVar;
        this.f90205e = new com.airbnb.lottie.parser.l(dVar.f90201g, 9);
    }

    @Override // org.jose4j.jwe.l
    public final void a(Key key, f fVar) throws InvalidKeyException {
        this.f90206f.a(key, fVar);
    }

    @Override // org.jose4j.jwe.l
    public final void b(Key key, f fVar) throws InvalidKeyException {
        this.f90206f.b(key, fVar);
    }

    @Override // org.jose4j.jwe.l
    public final Key e(in.swiggy.klytics.transformer.c cVar, byte[] bArr, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        return this.f90204d.e(this.f90204d.g(this.f90206f.e(cVar, org.jose4j.lang.a.f90260a, this.f90205e, bVar, aVar), bVar, aVar), bArr, lVar, bVar, aVar);
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.klytics.transformer.c g(Key key, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) {
        return this.f90206f.g(key, bVar, aVar);
    }

    @Override // org.jose4j.jwe.l
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a j(Key key, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, byte[] bArr, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVarJ = this.f90206f.j(key, this.f90205e, bVar, null, aVar);
        this.f90205e.getClass();
        return this.f90204d.j(new SecretKeySpec((byte[]) aVarJ.f73254a, CLConstants.AES_KEY_VAULT_KEY), lVar, bVar, bArr, aVar);
    }

    @Override // org.jose4j.jwa.a
    public final boolean l() {
        return this.f90206f.l() && this.f90204d.l();
    }
}
