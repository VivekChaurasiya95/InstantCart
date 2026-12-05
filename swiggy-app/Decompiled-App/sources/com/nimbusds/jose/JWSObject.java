package com.nimbusds.jose;

import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.gson.internal.c;
import com.nimbusds.jose.util.Base64URL;
import java.text.ParseException;

/* JADX INFO: loaded from: classes4.dex */
public class JWSObject extends JOSEObject {
    private static final long serialVersionUID = 1;
    public final JWSHeader b;

    public enum State {
        UNSIGNED,
        SIGNED,
        VERIFIED
    }

    public JWSObject(Base64URL base64URL, Base64URL base64URL2, Base64URL base64URL3) throws ParseException {
        byte[] bytes;
        Payload payload = new Payload(base64URL2);
        byte[] bytes2 = null;
        if (base64URL == null) {
            c.t("The first part must not be null");
            throw null;
        }
        try {
            JWSHeader jWSHeaderE = JWSHeader.e(base64URL);
            boolean z = jWSHeaderE.o;
            this.b = jWSHeaderE;
            this.f24957a = payload;
            if (z) {
                jWSHeaderE.b();
                Payload payload2 = this.f24957a;
                Base64URL base64URL4 = payload2.f24987c;
                if (base64URL4 == null) {
                    if (base64URL4 != null) {
                        bytes = base64URL4.a();
                    } else {
                        String string = payload2.toString();
                        bytes = string != null ? string.getBytes(com.nimbusds.jose.util.a.f25071a) : null;
                    }
                    Base64URL.c(bytes);
                }
            } else {
                jWSHeaderE.b();
                this.f24957a.toString();
            }
            if (base64URL3 == null) {
                c.t("The third part must not be null");
                throw null;
            }
            State state = State.UNSIGNED;
            if (!z) {
                new Base64URL("");
                return;
            }
            if (base64URL2 != null) {
                return;
            }
            if (base64URL2 != null) {
                bytes2 = base64URL2.a();
            } else {
                String string2 = payload.toString();
                if (string2 != null) {
                    bytes2 = string2.getBytes(com.nimbusds.jose.util.a.f25071a);
                }
            }
            Base64URL.c(bytes2);
        } catch (ParseException e2) {
            d.j(e2.getMessage(), "Invalid JWS header: ");
            throw null;
        }
    }

    public static JWSObject b(String str) {
        Base64URL[] base64URLArrA = JOSEObject.a(str);
        if (base64URLArrA.length == 3) {
            return new JWSObject(base64URLArrA[0], base64URLArrA[1], base64URLArrA[2]);
        }
        throw new ParseException("Unexpected number of Base64URL parts, must be three", 0);
    }
}
