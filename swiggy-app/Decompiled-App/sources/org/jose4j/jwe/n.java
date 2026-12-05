package org.jose4j.jwe;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.jose4j.jca.ProviderContext$KeyDecipherMode;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f90219g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, String str2, int i2) {
        super(str, str2);
        this.f90219g = i2;
        KeyPersuasion keyPersuasion = KeyPersuasion.NONE;
    }

    @Override // org.jose4j.jwe.l
    public final void a(Key key, f fVar) throws InvalidKeyException {
        _COROUTINE.a.l((PublicKey) _COROUTINE.a.i(key, PublicKey.class));
    }

    @Override // org.jose4j.jwe.l
    public final void b(Key key, f fVar) throws InvalidKeyException {
        _COROUTINE.a.l((PrivateKey) _COROUTINE.a.i(key, PrivateKey.class));
    }

    @Override // org.jose4j.jwe.o, org.jose4j.jwe.l
    public Key e(in.swiggy.klytics.transformer.c cVar, byte[] bArr, com.airbnb.lottie.parser.l lVar, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) {
        switch (this.f90219g) {
            case 0:
                lVar.getClass();
                int i2 = lVar.b;
                SecretKeySpec secretKeySpec = new SecretKeySpec(org.jose4j.lang.a.f(i2), CLConstants.AES_KEY_VAULT_KEY);
                try {
                    if (this.f90222f) {
                        Object obj = aVar.b;
                    } else {
                        Object obj2 = aVar.f73123c;
                    }
                    Cipher cipher = (Cipher) cVar.b;
                    Key secretKeySpec2 = ProviderContext$KeyDecipherMode.DECRYPT == null ? new SecretKeySpec(cipher.doFinal(bArr), CLConstants.AES_KEY_VAULT_KEY) : cipher.unwrap(bArr, CLConstants.AES_KEY_VAULT_KEY, 3);
                    return secretKeySpec2.getEncoded().length != i2 ? secretKeySpec : secretKeySpec2;
                } catch (Exception e2) {
                    Throwable cause = e2;
                    org.slf4j.b bVar2 = this.f90220d;
                    if (!bVar2.isDebugEnabled()) {
                        return secretKeySpec;
                    }
                    StringBuilder sb = new StringBuilder();
                    boolean z = true;
                    while (cause != null) {
                        if (!z) {
                            sb.append("; caused by: ");
                        }
                        sb.append(cause);
                        sb.append(" at ");
                        for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                            if (stackTraceElement.getClassName().equals(k.class.getName())) {
                                sb.append("...omitted...");
                            }
                            sb.append(stackTraceElement);
                            sb.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
                            break;
                        }
                        cause = cause.getCause();
                        z = false;
                    }
                    bVar2.f(sb.toString(), "Key unwrap/decrypt failed. Substituting a randomly generated CEK and proceeding. {}");
                    return secretKeySpec;
                }
            default:
                return super.e(cVar, bArr, lVar, bVar, aVar);
        }
    }

    @Override // org.jose4j.jwa.a
    public boolean l() {
        n nVar;
        switch (this.f90219g) {
            case 1:
                try {
                    nVar = this;
                    try {
                        nVar.j(org.jose4j.jwk.a.b().f90228f, new com.airbnb.lottie.parser.l(16, 9), null, null, new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(27));
                        return true;
                    } catch (JoseException e2) {
                        e = e2;
                        nVar.f90220d.debug(nVar.b + " is not available due to " + org.jose4j.lang.b.b(e));
                        return false;
                    }
                } catch (JoseException e3) {
                    e = e3;
                    nVar = this;
                }
                break;
            default:
                try {
                    if (in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.n(this.f90193c) != null) {
                        return true;
                    }
                } catch (JoseException unused) {
                }
                return false;
        }
    }
}
