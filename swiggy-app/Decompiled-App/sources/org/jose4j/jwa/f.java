package org.jose4j.jwa;

import java.security.Security;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Arrays;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.jose4j.jwe.l;
import org.jose4j.jwe.m;
import org.jose4j.jwe.n;
import org.jose4j.jws.h;
import org.jose4j.jws.i;
import org.jose4j.jws.j;
import org.jose4j.keys.KeyPersuasion;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f90188e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f90189a;
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f90190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f90191d;

    static {
        org.slf4j.b bVarB = org.slf4j.d.b(f.class);
        f fVar = new f();
        bVarB.b("Initializing jose4j (running with Java {} from {} at {} with {} security providers installed)...", System.getProperty("java.version"), System.getProperty("java.vendor"), System.getProperty("java.home"), Arrays.toString(Security.getProviders()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        e eVar = new e("alg", h.class);
        fVar.f90189a = eVar;
        j jVar = new j();
        jVar.b = "none";
        KeyPersuasion keyPersuasion = KeyPersuasion.NONE;
        eVar.F(jVar);
        fVar.f90189a.F(new org.jose4j.jws.f("HS256", "HmacSHA256", 256));
        fVar.f90189a.F(new org.jose4j.jws.f("HS384", "HmacSHA384", 384));
        fVar.f90189a.F(new org.jose4j.jws.f("HS512", "HmacSHA512", 512));
        fVar.f90189a.F(new org.jose4j.jws.e("EdDSA", "EdDSA"));
        fVar.f90189a.F(new org.jose4j.jws.b("ES256", "SHA256withECDSA", "P-256", 64));
        fVar.f90189a.F(new org.jose4j.jws.b("ES384", "SHA384withECDSA", "P-384", 96));
        fVar.f90189a.F(new org.jose4j.jws.b("ES512", "SHA512withECDSA", "P-521", 132));
        e eVar2 = fVar.f90189a;
        org.jose4j.jws.c cVar = new org.jose4j.jws.c("ES256K", "SHA256withECDSA", "secp256k1", 64);
        cVar.f90239h = org.slf4j.d.b(org.jose4j.jws.c.class);
        eVar2.F(cVar);
        fVar.f90189a.F(new i("RS256", "SHA256withRSA"));
        fVar.f90189a.F(new i("RS384", "SHA384withRSA"));
        fVar.f90189a.F(new i("RS512", "SHA512withRSA"));
        e eVar3 = fVar.f90189a;
        i iVar = new i("PS256", i.q("SHA256withRSAandMGF1"));
        if (iVar.f90193c.equals("RSASSA-PSS")) {
            MGF1ParameterSpec mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
            iVar.f90238e = new PSSParameterSpec(mGF1ParameterSpec.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec, 32, 1);
        }
        eVar3.F(iVar);
        e eVar4 = fVar.f90189a;
        i iVar2 = new i("PS384", i.q("SHA384withRSAandMGF1"));
        if (iVar2.f90193c.equals("RSASSA-PSS")) {
            MGF1ParameterSpec mGF1ParameterSpec2 = MGF1ParameterSpec.SHA384;
            iVar2.f90238e = new PSSParameterSpec(mGF1ParameterSpec2.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec2, 48, 1);
        }
        eVar4.F(iVar2);
        e eVar5 = fVar.f90189a;
        i iVar3 = new i("PS512", i.q("SHA512withRSAandMGF1"));
        if (iVar3.f90193c.equals("RSASSA-PSS")) {
            MGF1ParameterSpec mGF1ParameterSpec3 = MGF1ParameterSpec.SHA512;
            iVar3.f90238e = new PSSParameterSpec(mGF1ParameterSpec3.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec3, 64, 1);
        }
        eVar5.F(iVar3);
        bVarB.f(fVar.f90189a.r(), "JWS signature algorithms: {}");
        e eVar6 = new e("alg", l.class);
        fVar.b = eVar6;
        eVar6.F(new n("RSA/ECB/PKCS1Padding", "RSA1_5", 0));
        fVar.b.F(new n("RSA/ECB/OAEPWithSHA-1AndMGF1Padding", "RSA-OAEP", 2));
        e eVar7 = fVar.b;
        n nVar = new n("RSA/ECB/OAEPWithSHA-256AndMGF1Padding", "RSA-OAEP-256", 1);
        nVar.f90221e = new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);
        eVar7.F(nVar);
        e eVar8 = fVar.b;
        org.jose4j.jwe.g gVar = new org.jose4j.jwe.g();
        gVar.b = "dir";
        eVar8.F(gVar);
        fVar.b.F(new org.jose4j.jwe.d(0));
        fVar.b.F(new org.jose4j.jwe.d(1));
        fVar.b.F(new org.jose4j.jwe.d(2));
        fVar.b.F(new org.jose4j.jwe.i());
        e eVar9 = fVar.b;
        org.jose4j.jwe.d dVar = new org.jose4j.jwe.d(0);
        dVar.f90222f = false;
        eVar9.F(new org.jose4j.jwe.j("ECDH-ES+A128KW", dVar));
        e eVar10 = fVar.b;
        org.jose4j.jwe.d dVar2 = new org.jose4j.jwe.d(1);
        dVar2.f90222f = false;
        eVar10.F(new org.jose4j.jwe.j("ECDH-ES+A192KW", dVar2));
        e eVar11 = fVar.b;
        org.jose4j.jwe.d dVar3 = new org.jose4j.jwe.d(2);
        dVar3.f90222f = false;
        eVar11.F(new org.jose4j.jwe.j("ECDH-ES+A256KW", dVar3));
        e eVar12 = fVar.b;
        org.jose4j.jwe.d dVar4 = new org.jose4j.jwe.d(0);
        dVar4.f90222f = false;
        eVar12.F(new m("PBES2-HS256+A128KW", "HmacSHA256", dVar4));
        e eVar13 = fVar.b;
        org.jose4j.jwe.d dVar5 = new org.jose4j.jwe.d(1);
        dVar5.f90222f = false;
        eVar13.F(new m("PBES2-HS384+A192KW", "HmacSHA384", dVar5));
        e eVar14 = fVar.b;
        org.jose4j.jwe.d dVar6 = new org.jose4j.jwe.d(2);
        dVar6.f90222f = false;
        eVar14.F(new m("PBES2-HS512+A256KW", "HmacSHA512", dVar6));
        fVar.b.F(new org.jose4j.jwe.c("A128GCMKW", 16));
        fVar.b.F(new org.jose4j.jwe.c("A192GCMKW", 24));
        fVar.b.F(new org.jose4j.jwe.c("A256GCMKW", 32));
        bVarB.f(fVar.b.r(), "JWE key management algorithms: {}");
        e eVar15 = new e("enc", org.jose4j.jwe.f.class);
        fVar.f90190c = eVar15;
        eVar15.F(new org.jose4j.jwe.a("A128CBC-HS256", 32, "HmacSHA256", 16));
        fVar.f90190c.F(new org.jose4j.jwe.a("A192CBC-HS384", 48, "HmacSHA384", 24));
        fVar.f90190c.F(new org.jose4j.jwe.a("A256CBC-HS512", 64, "HmacSHA512", 32));
        fVar.f90190c.F(new org.jose4j.jwe.b("A128GCM", 128));
        fVar.f90190c.F(new org.jose4j.jwe.b("A192GCM", 192));
        fVar.f90190c.F(new org.jose4j.jwe.b("A256GCM", 256));
        bVarB.f(fVar.f90190c.r(), "JWE content encryption algorithms: {}");
        e eVar16 = new e("zip", org.jose4j.zip.a.class);
        fVar.f90191d = eVar16;
        org.slf4j.b bVar = org.jose4j.zip.b.b;
        org.jose4j.zip.b bVar2 = new org.jose4j.zip.b();
        bVar2.f90261a = 204800;
        try {
            bVar2.f90261a = Integer.parseInt(System.getProperty("org.jose4j.zip.decompress-max-bytes", "204800"));
        } catch (NumberFormatException e2) {
            bVar.debug("Using the default value of " + bVar2.f90261a + " for the maximum allowed size of decompressed data because the system property org.jose4j.zip.decompress-max-bytes contains an invalid value: " + e2);
        }
        bVar.debug("");
        eVar16.F(bVar2);
        bVarB.f(fVar.f90191d.r(), "JWE compression algorithms: {}");
        bVarB.f(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "Initialized jose4j in {}ms");
        f90188e = fVar;
    }
}
