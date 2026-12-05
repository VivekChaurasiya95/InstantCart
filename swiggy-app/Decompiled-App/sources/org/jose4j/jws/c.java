package org.jose4j.jws;

import java.io.IOException;
import java.security.Signature;
import java.security.SignatureException;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public org.slf4j.b f90239h;

    @Override // org.jose4j.jws.a, org.jose4j.jwa.a
    public final boolean l() {
        if (super.l()) {
            try {
                byte[] bArr = {2, 6};
                Signature signature = (Signature) o(k.a.F(org.jose4j.json.b.a("{\"kty\":\"EC\",\"x\":\"gi0g9DzM2SvjVV7iD_upIU0urmZRjpoIc4Efu8563y8\",\"y\":\"Y5K6GofrdlWNLlfT8-AEyJyVZ3yJJcGgkGroHQCAhmk\",\"crv\":\"secp256k1\",\"d\":\"Vd99BKh6pxt3mXSDJzHuVrCq52xBXAKVahbuFb6dqBc\"}")).f90232g, new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(27)).f84681a;
                try {
                    signature.update(bArr);
                    try {
                        d.r(this.f90241g, signature.sign());
                        return true;
                    } catch (IOException e2) {
                        throw new JoseException("Unable to convert DER encoding to R and S as a concatenated byte array.", e2);
                    }
                } catch (SignatureException e3) {
                    throw new JoseException("Problem creating signature.", e3);
                }
            } catch (JoseException e4) {
                this.f90239h.debug(this.b + " is not available due to " + org.jose4j.lang.b.b(e4));
            }
        }
        return false;
    }
}
