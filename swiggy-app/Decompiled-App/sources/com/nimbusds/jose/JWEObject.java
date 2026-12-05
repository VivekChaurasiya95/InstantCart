package com.nimbusds.jose;

import androidx.camera.core.imagecapture.k;
import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.gson.internal.c;
import com.moengage.pushbase.model.b;
import com.nimbusds.jose.util.Base64URL;
import defpackage.e;
import java.text.ParseException;
import java.util.Set;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes4.dex */
public class JWEObject extends JOSEObject {
    private static final long serialVersionUID = 1;
    public JWEHeader b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Base64URL f24970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Base64URL f24971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Base64URL f24972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Base64URL f24973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public State f24974g;

    public enum State {
        UNENCRYPTED,
        ENCRYPTED,
        DECRYPTED
    }

    public JWEObject(JWEHeader jWEHeader, Payload payload) {
        this.b = jWEHeader;
        this.f24957a = payload;
        this.f24970c = null;
        this.f24972e = null;
        this.f24974g = State.UNENCRYPTED;
    }

    public static JWEObject d(String str) throws ParseException {
        Base64URL[] base64URLArrA = JOSEObject.a(str);
        if (base64URLArrA.length != 5) {
            throw new ParseException("Unexpected number of Base64URL parts, must be five", 0);
        }
        Base64URL base64URL = base64URLArrA[0];
        Base64URL base64URL2 = base64URLArrA[1];
        Base64URL base64URL3 = base64URLArrA[2];
        Base64URL base64URL4 = base64URLArrA[3];
        Base64URL base64URL5 = base64URLArrA[4];
        JWEObject jWEObject = new JWEObject();
        if (base64URL == null) {
            c.t("The first part must not be null");
            return null;
        }
        try {
            jWEObject.b = JWEHeader.d(base64URL);
            if (base64URL2 == null || base64URL2.f25070a.isEmpty()) {
                jWEObject.f24970c = null;
            } else {
                jWEObject.f24970c = base64URL2;
            }
            if (base64URL3 == null || base64URL3.f25070a.isEmpty()) {
                jWEObject.f24971d = null;
            } else {
                jWEObject.f24971d = base64URL3;
            }
            if (base64URL4 == null) {
                c.t("The fourth part must not be null");
                return null;
            }
            jWEObject.f24972e = base64URL4;
            if (base64URL5 == null || base64URL5.f25070a.isEmpty()) {
                jWEObject.f24973f = null;
            } else {
                jWEObject.f24973f = base64URL5;
            }
            jWEObject.f24974g = State.ENCRYPTED;
            return jWEObject;
        } catch (ParseException e2) {
            d.j(e2.getMessage(), "Invalid JWE header: ");
            return null;
        }
    }

    public final synchronized void b(a aVar) {
        byte[] bytes;
        try {
            if (this.f24974g != State.UNENCRYPTED) {
                throw new IllegalStateException("The JWE object must be in an unencrypted state");
            }
            c(aVar);
            try {
                try {
                    JWEHeader jWEHeader = this.b;
                    Payload payload = this.f24957a;
                    Base64URL base64URL = payload.f24987c;
                    if (base64URL != null) {
                        bytes = base64URL.a();
                    } else {
                        String string = payload.toString();
                        bytes = string != null ? string.getBytes(com.nimbusds.jose.util.a.f25071a) : null;
                    }
                    k kVarA = aVar.a(jWEHeader, bytes);
                    JWEHeader jWEHeader2 = (JWEHeader) kVarA.f1365c;
                    if (jWEHeader2 != null) {
                        this.b = jWEHeader2;
                    }
                    this.f24970c = (Base64URL) kVarA.f1366d;
                    this.f24971d = (Base64URL) kVarA.f1367e;
                    this.f24972e = (Base64URL) kVarA.b;
                    this.f24973f = (Base64URL) kVarA.f1368f;
                    this.f24974g = State.ENCRYPTED;
                } catch (Exception e2) {
                    throw new JOSEException(e2.getMessage(), e2);
                }
            } catch (JOSEException e3) {
                throw e3;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(a aVar) throws JOSEException {
        b bVar = (b) aVar;
        Set set = (Set) bVar.f24753a;
        if (!set.contains((JWEAlgorithm) this.b.f24952a)) {
            throw new JOSEException("The \"" + ((JWEAlgorithm) this.b.f24952a) + "\" algorithm is not supported by the JWE encrypter: Supported algorithms: " + set);
        }
        Set set2 = (Set) bVar.b;
        if (set2.contains(this.b.o)) {
            return;
        }
        throw new JOSEException("The \"" + this.b.o + "\" encryption method or key size is not supported by the JWE encrypter: Supported methods: " + set2);
    }

    public final String e() {
        State state = this.f24974g;
        if (state != State.ENCRYPTED && state != State.DECRYPTED) {
            e.f("The JWE object must be in an encrypted or decrypted state");
            return null;
        }
        StringBuilder sb = new StringBuilder(this.b.b().f25070a);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        Base64URL base64URL = this.f24970c;
        if (base64URL != null) {
            sb.append(base64URL.f25070a);
        }
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        Base64URL base64URL2 = this.f24971d;
        if (base64URL2 != null) {
            sb.append(base64URL2.f25070a);
        }
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb.append(this.f24972e.f25070a);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        Base64URL base64URL3 = this.f24973f;
        if (base64URL3 != null) {
            sb.append(base64URL3.f25070a);
        }
        return sb.toString();
    }
}
