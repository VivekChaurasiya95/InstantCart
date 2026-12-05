package com.wibmo.threeds2.sdk.util.crypto;

import android.app.Activity;
import android.content.Context;
import androidx.camera.core.impl.utils.p;
import androidx.transition.h;
import coil3.network.g;
import com.google.android.play.core.splitinstall.l;
import com.google.android.play.core.splitinstall.o;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.net.cronet.okhttptransport.b;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.JWEObject;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.jwk.Curve;
import com.nimbusds.jose.jwk.ECKey;
import com.nimbusds.jose.shaded.json.JSONObject;
import com.nimbusds.jose.shaded.json.f;
import com.nimbusds.jose.util.Base64;
import com.nimbusds.jose.util.Base64URL;
import com.nimbusds.jwt.EncryptedJWT;
import com.nimbusds.jwt.JWTClaimsSet;
import com.wibmo.threeds2.sdk.cfg.ConfigParameters;
import com.wibmo.threeds2.sdk.pojo.CReq;
import com.wibmo.threeds2.sdk.util.c;
import com.wibmo.threeds2.sdk.util.e;
import in.juspay.hypersdk.core.Constants;
import j$.util.DesugarTimeZone;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.jose4j.jwa.AlgorithmConstraints$ConstraintType;
import org.jose4j.jwa.d;
import org.jose4j.jwe.k;
import org.jose4j.keys.AesKey;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MessageDigest f27284a;
    public static PublicKey b;

    static {
        try {
            f27284a = MessageDigest.getInstance("sha256");
        } catch (Exception e2) {
            LogInstrumentation.e("wibmo.3dssdk.CryptoUtil", "Error: " + e2, e2);
        }
        "0123456789ABCDEF".toCharArray();
    }

    public static String a(Context context, ConfigParameters configParameters, String str, PublicKey publicKey, String str2) {
        publicKey.getAlgorithm();
        Activity activity = (Activity) context;
        b.e(activity, configParameters.f27187c, "getAuthenticationRequestParameters", "ECDH_check_publicKey_getAlgorithm : " + publicKey.getAlgorithm(), "info", "medium");
        boolean zEquals = "EC".equals(publicKey.getAlgorithm());
        String str3 = configParameters.f27187c;
        if (!zEquals) {
            b.e(activity, str3, "getAuthenticationRequestParameters", "ECDH_check_publicKey_getAlgorithm_Under_RSA_Condition : " + publicKey.getAlgorithm(), "info", "medium");
            try {
                JWTClaimsSet jWTClaimsSetB = JWTClaimsSet.b(str);
                JWEAlgorithm jWEAlgorithm = JWEAlgorithm.f24961e;
                EncryptionMethod encryptionMethod = EncryptionMethod.f24947i;
                if (jWEAlgorithm.f24934a.equals(Algorithm.b.f24934a)) {
                    throw new IllegalArgumentException("The JWE algorithm \"alg\" cannot be \"none\"");
                }
                if (encryptionMethod == null) {
                    throw new IllegalArgumentException("The encryption method \"enc\" parameter must not be null");
                }
                EncryptedJWT encryptedJWT = new EncryptedJWT(new JWEHeader(jWEAlgorithm, encryptionMethod, null, null, null, null, null, null, null, null, null, str2.equalsIgnoreCase("A000000004") ? "7c4debe3f4af7f9d1569a2ffea4343c2566826ee" : null, null, null, null, null, null, 0, null, null, null, null), new Payload(jWTClaimsSetB.c()));
                encryptedJWT.b(new com.nimbusds.jose.crypto.b((RSAPublicKey) publicKey));
                return encryptedJWT.e();
            } catch (Exception e2) {
                try {
                    LogInstrumentation.e("wibmo.3dssdk.CryptoUtil", "JWE Error: " + e2, e2);
                    throw new RuntimeException("JWE encryption failed.", e2);
                } catch (Exception e3) {
                    LogInstrumentation.e("wibmo.3dssdk.CryptoUtil", "JWE Error: " + e3, e3);
                    retrofit2.b.c("JWE encryption failed.", e3);
                    return null;
                }
            }
        }
        b.e(activity, str3, "getAuthenticationRequestParameters", "ECDH_check_publicKey_getAlgorithm_Under_EC_Condition : " + publicKey.getAlgorithm(), "info", "medium");
        try {
            JWTClaimsSet.b(str);
            KeyPair keyPairD = d();
            SecretKeySpec secretKeySpecF = f((ECPublicKey) publicKey, (ECPrivateKey) keyPairD.getPrivate(), str2);
            Curve curve = Curve.b;
            ECPublicKey eCPublicKey = (ECPublicKey) keyPairD.getPublic();
            Base64URL base64URLE = ECKey.e(eCPublicKey.getW().getAffineX(), eCPublicKey.getParams().getCurve().getField().getFieldSize());
            Base64URL base64URLE2 = ECKey.e(eCPublicKey.getW().getAffineY(), eCPublicKey.getParams().getCurve().getField().getFieldSize());
            if (curve == null) {
                throw new IllegalArgumentException("The curve must not be null");
            }
            try {
                ECKey eCKey = new ECKey(curve, base64URLE, base64URLE2, null, null, null, null, null, null, null, null);
                JWEAlgorithm jWEAlgorithm2 = JWEAlgorithm.f24965i;
                EncryptionMethod encryptionMethod2 = EncryptionMethod.f24942d;
                if (jWEAlgorithm2.f24934a.equals(Algorithm.b.f24934a)) {
                    throw new IllegalArgumentException("The JWE algorithm \"alg\" cannot be \"none\"");
                }
                if (encryptionMethod2 == null) {
                    throw new IllegalArgumentException("The encryption method \"enc\" parameter must not be null");
                }
                HashMap mapD = eCKey.d();
                int i2 = JSONObject.f25036a;
                JWEObject jWEObject = new JWEObject(new JWEHeader(jWEAlgorithm2, encryptionMethod2, null, null, null, null, null, null, null, null, null, null, ECKey.h(h.O(JSONObject.e(mapD, f.f25041a))), null, null, null, null, 0, null, null, null, null), new Payload(str));
                jWEObject.b(new com.nimbusds.jose.crypto.a(secretKeySpecF));
                return jWEObject.e();
            } catch (IllegalArgumentException e4) {
                throw new IllegalStateException(e4.getMessage(), e4);
            }
        } catch (Exception e5) {
            LogInstrumentation.e("wibmo.3dssdk.CryptoUtil", "JWE Error: " + e5, e5);
            retrofit2.b.c("JWE encryption failed.", e5);
            return null;
        }
    }

    public static String b(CReq cReq, SecretKeySpec secretKeySpec, Activity activity, ConfigParameters configParameters) {
        try {
            Gson gson = c.f27283a;
            String json = gson == null ? gson.toJson(cReq) : GsonInstrumentation.toJson(gson, cReq);
            b.e(activity, configParameters.f27187c, "exchangeCReq", "challenge_api_request_CReqDetails: " + json, "info", "medium");
            Objects.toString(secretKeySpec);
            k kVar = new k();
            org.jose4j.jwx.b bVar = kVar.b;
            kVar.i(secretKeySpec);
            bVar.c("kid", cReq.getAcsTransID());
            bVar.c("alg", "dir");
            SecureRandom secureRandom = SecureRandom.getInstance("SHA1PRNG");
            bVar.c("enc", "A128CBC-HS256");
            kVar.o = secureRandom.generateSeed(16);
            kVar.f90209m = org.jose4j.lang.a.d(json, kVar.f90208l);
            String strK = kVar.k();
            i(strK);
            return strK;
        } catch (Exception e2) {
            LogInstrumentation.e("wibmo.3dssdk.CryptoUtil", "JWE Error: " + e2, e2);
            retrofit2.b.c("JWE encryption failed.", e2);
            return null;
        }
    }

    public static String c(String str, SecretKeySpec secretKeySpec) {
        try {
            Objects.toString(secretKeySpec);
            i(str);
            JWEObject jWEObjectD = JWEObject.d(str);
            k kVar = new k();
            if (jWEObjectD.b.o == EncryptionMethod.f24947i) {
                byte[] encoded = secretKeySpec.getEncoded();
                kVar.i(new AesKey(Arrays.copyOfRange(encoded, encoded.length - 16, encoded.length)));
            } else {
                kVar.i(secretKeySpec);
            }
            AlgorithmConstraints$ConstraintType algorithmConstraints$ConstraintType = AlgorithmConstraints$ConstraintType.WHITELIST;
            kVar.f90255g = new d(algorithmConstraints$ConstraintType, "dir");
            kVar.r = new d(algorithmConstraints$ConstraintType, "A128CBC-HS256", "A128GCM");
            kVar.g(org.jose4j.jwx.a.a(str));
            kVar.f90254f = str;
            String strN = kVar.n();
            if (str.equalsIgnoreCase(kVar.k())) {
                return strN;
            }
            throw new JsonParseException("JWE encryption failed.");
        } catch (Exception e2) {
            LogInstrumentation.e("wibmo.3dssdk.CryptoUtil", "JWE Error: " + e2, e2);
            throw new JsonParseException("JWE encryption failed.", e2);
        }
    }

    public static KeyPair d() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        BouncyCastleProvider bouncyCastleProvider = new BouncyCastleProvider();
        ECGenParameterSpec eCGenParameterSpec = new ECGenParameterSpec("P-256");
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("ECDH", bouncyCastleProvider);
        keyPairGenerator.initialize(eCGenParameterSpec, new SecureRandom());
        return keyPairGenerator.generateKeyPair();
    }

    public static PublicKey e(Context context, ConfigParameters configParameters, String str) {
        String[] strArrSplit = str.split("\\.");
        String str2 = strArrSplit[0];
        if (strArrSplit[1].equalsIgnoreCase(Constants.ALG_RSA)) {
            Activity activity = (Activity) context;
            b.e(activity, configParameters.f27187c, "getAuthenticationRequestParameters", "ECDH_check_pubKey_Under_RSA_Condition", "info", "medium");
            b = KeyFactory.getInstance(Constants.ALG_RSA).generatePublic(new X509EncodedKeySpec(e.a(str2.toCharArray())));
            b.e(activity, configParameters.f27187c, "getAuthenticationRequestParameters", "ECDH_check_merchantPublicKey_getAlgorithm_Under_RSA_Condition : " + b.getAlgorithm(), "info", "medium");
        } else {
            Activity activity2 = (Activity) context;
            b.e(activity2, configParameters.f27187c, "getAuthenticationRequestParameters", "ECDH_check_pubKey_Under_EC_Condition", "info", "medium");
            b = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(e.a(str2.toCharArray())));
            b.e(activity2, configParameters.f27187c, "getAuthenticationRequestParameters", "ECDH_check_merchantPublicKey_getAlgorithm_Under_EC_Condition : " + b.getAlgorithm(), "info", "medium");
        }
        return b;
    }

    public static SecretKeySpec f(ECPublicKey eCPublicKey, ECPrivateKey eCPrivateKey, String str) {
        try {
            return new androidx.camera.camera2.internal.compat.workaround.b("SHA-256", 5, false).b(g.q(eCPublicKey, eCPrivateKey), androidx.camera.camera2.internal.compat.workaround.b.c(null), androidx.camera.camera2.internal.compat.workaround.b.c(null), androidx.camera.camera2.internal.compat.workaround.b.c(Base64URL.c(str.getBytes(com.nimbusds.jose.util.a.f25071a)).a()), o.R(256), new byte[0]);
        } catch (Exception e2) {
            LogInstrumentation.e("wibmo.3dssdk.CryptoUtil", "failed to decrypt", e2);
            throw new RuntimeException();
        }
    }

    public static boolean g(Activity activity, String str, String str2) throws ParseException {
        b.e(activity, str2, " checkLicence begining", "ANDROID35CHECK", "info", "low");
        X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(activity.getResources().openRawResource(com.wibmo.threeds2.sdk.g.wibmo_staging_sdk_license));
        PublicKey publicKey = x509Certificate.getPublicKey();
        JWSObject jWSObjectB = JWSObject.b(str);
        b.e(activity, str2, " JWSObject parse key", "ANDROID35CHECK", "info", "low");
        org.jose4j.jws.g gVar = new org.jose4j.jws.g();
        b.e(activity, str2, " JsonWebSignature creation", "ANDROID35CHECK", "info", "low");
        gVar.b.c("alg", "PS256");
        b.e(activity, str2, " JsonWebSignature set algorithm header", "ANDROID35CHECK", "info", "low");
        gVar.f90255g = new d(AlgorithmConstraints$ConstraintType.WHITELIST, "PS256", "ES256");
        b.e(activity, str2, " JsonWebSignature set algorithm constraint", "ANDROID35CHECK", "info", "low");
        gVar.g(org.jose4j.jwx.a.a(str));
        gVar.f90254f = str;
        b.e(activity, str2, " jws serialization", "ANDROID35CHECK", "info", "low");
        gVar.i(publicKey);
        b.e(activity, str2, " jws set licence ", "ANDROID35CHECK", "info", "low");
        boolean zK = gVar.k();
        b.e(activity, str2, " jws signature verification - signature valid - " + zK, "ANDROID35CHECK", "info", "low");
        String strJ = gVar.j();
        b.e(activity, str2, " before certificationChain creation", "ANDROID35CHECK", "info", "low");
        List listD = jWSObjectB.b.d();
        b.e(activity, str2, " after certificationChain creation", "ANDROID35CHECK", "info", "low");
        if (!h(x509Certificate, listD)) {
            b.e(activity, str2, " Validate certificate failure", "ANDROID35CHECK", "info", "low");
            return false;
        }
        if (!zK) {
            return false;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        simpleDateFormat.parse(simpleDateFormat.format(Calendar.getInstance().getTime()));
        org.json.JSONObject jSONObject = new org.json.JSONObject(strJ);
        new SimpleDateFormat("yyyy-MM-dd").setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        if (jSONObject.getString("issuer").equals("www.wibmo.com")) {
            b.e(activity, str2, " Issuer check success", "ANDROID35CHECK", "info", "low");
            return true;
        }
        b.e(activity, str2, " before certificationChain creation", "ANDROID35CHECK", "info", "low");
        return false;
    }

    public static boolean h(X509Certificate x509Certificate, List list) {
        X509Certificate x509CertificateA0;
        ArrayList arrayList = new ArrayList(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            try {
                x509CertificateA0 = l.a0(((Base64) list.get(i2)).a());
            } catch (CertificateException unused) {
                x509CertificateA0 = null;
            }
            arrayList.add(x509CertificateA0);
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (i3 < arrayList.size() - 1) {
                ((X509Certificate) arrayList.get(i3)).verify(((X509Certificate) arrayList.get(i3 + 1)).getPublicKey());
            }
        }
        return p.h(x509Certificate.getSignature(), 0).equals(p.h(((X509Certificate) arrayList.get(0)).getSignature(), 0));
    }

    public static void i(String str) {
        try {
            new String(e.b(f27284a.digest(str.getBytes("utf-8"))));
        } catch (Exception e2) {
            LogInstrumentation.e("wibmo.3dssdk.CryptoUtil", "Error: " + e2, e2);
        }
    }
}
