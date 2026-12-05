package org.jose4j.jwe;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.InvalidKeyException;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f90201g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(int i2) {
        this("A128KW", 16);
        switch (i2) {
            case 1:
                this("A192KW", 24);
                break;
            case 2:
                this("A256KW", 32);
                break;
            default:
                break;
        }
    }

    @Override // org.jose4j.jwe.l
    public final void a(Key key, f fVar) throws InvalidKeyException {
        _COROUTINE.a.L(key, this.b, this.f90201g);
    }

    @Override // org.jose4j.jwe.l
    public final void b(Key key, f fVar) throws InvalidKeyException {
        _COROUTINE.a.L(key, this.b, this.f90201g);
    }

    @Override // org.jose4j.jwa.a
    public final boolean l() {
        int i2 = this.f90201g;
        String str = this.f90193c;
        try {
            Cipher.getInstance(str);
            return e.a(i2, str);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            this.f90220d.b("{} for {} is not available ({}).", str, this.b, org.jose4j.lang.b.b(e2));
            return false;
        }
    }

    public d(String str, int i2) {
        super("AESWrap", str);
        KeyPersuasion keyPersuasion = KeyPersuasion.NONE;
        this.f90201g = i2;
    }
}
