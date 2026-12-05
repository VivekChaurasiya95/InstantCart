package org.jose4j.jwe;

import org.jose4j.keys.AesKey;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends org.jose4j.jwa.g implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.parser.l f90197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.view.recycler.c f90198e;

    public b(String str, int i2) {
        this.b = str;
        this.f90193c = "AES/GCM/NoPadding";
        KeyPersuasion keyPersuasion = KeyPersuasion.NONE;
        this.f90197d = new com.airbnb.lottie.parser.l(i2 / 8, 9);
        this.f90198e = new in.swiggy.dls.componentkit.view.recycler.c(15);
    }

    @Override // org.jose4j.jwe.f
    public final com.airbnb.lottie.parser.l d() {
        return this.f90197d;
    }

    @Override // org.jose4j.jwe.f
    public final in.swiggy.android.notificationkit.utils.j h(byte[] bArr, byte[] bArr2, byte[] bArr3, org.jose4j.jwx.b bVar, byte[] bArr4, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        aVar.getClass();
        if (bArr4 == null) {
            bArr4 = org.jose4j.lang.a.f(12);
        }
        if (bVar != null) {
            "dir".equals(bVar.b("alg"));
        }
        com.airbnb.lottie.network.f fVarE = this.f90198e.e(new AesKey(bArr3), bArr4, bArr, bArr2);
        return new in.swiggy.android.notificationkit.utils.j(9, bArr4, (byte[]) fVarE.b, (byte[]) fVarE.f14457c);
    }

    @Override // org.jose4j.jwe.f
    public final byte[] k(in.swiggy.android.notificationkit.utils.j jVar, byte[] bArr, byte[] bArr2, org.jose4j.jwx.b bVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) {
        byte[] bArr3 = (byte[]) jVar.b;
        AesKey aesKey = new AesKey(bArr2);
        byte[] bArr4 = (byte[]) jVar.f60455c;
        byte[] bArr5 = (byte[]) jVar.f60456d;
        if (bVar == null || !"dir".equals(bVar.b("alg"))) {
            Object obj = aVar.f73123c;
        } else {
            Object obj2 = aVar.b;
        }
        return in.swiggy.dls.componentkit.view.recycler.c.c(bArr4, bArr5, bArr, this.f90198e.h(aesKey, bArr3, 2));
    }

    @Override // org.jose4j.jwa.a
    public final boolean l() {
        int i2 = this.f90197d.b;
        return this.f90198e.k(this.f90192a, i2, this.b);
    }
}
