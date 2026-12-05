package com.moengage.core.internal.rest.interceptor;

import android.net.Uri;
import android.util.Base64;
import com.bumptech.glide.manager.q;
import com.google.android.gms.cloudmessaging.l;
import com.moengage.core.internal.exception.CryptographyFailedException;
import com.moengage.core.internal.exception.SecurityModuleMissingException;
import com.moengage.core.internal.model.cryptography.CryptographyAlgorithm;
import com.moengage.core.internal.rest.RequestType;
import com.moengage.core.internal.rest.exceptions.InvalidRequestException;
import com.moengage.core.internal.rest.g;
import com.moengage.core.internal.rest.h;
import com.moengage.core.internal.rest.o;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24550a;

    public /* synthetic */ c(int i2) {
        this.f24550a = i2;
    }

    @Override // com.moengage.core.internal.rest.interceptor.e
    public final com.google.android.play.core.integrity.d a(l lVar) {
        String str;
        switch (this.f24550a) {
            case 0:
                try {
                    lVar.a("Core_RestClient_DecryptionInterceptor", "intercept(): Will try to decrypt request ");
                    androidx.work.impl.model.e eVar = (androidx.work.impl.model.e) lVar.f20559d;
                    g gVar = (g) eVar.f12623c;
                    if (gVar == null) {
                        return new com.google.android.play.core.integrity.d(new com.moengage.core.internal.rest.l(-99, "Response Can't be null for Decryption Interceptor", p0.c(), null));
                    }
                    lVar.a("Core_RestClient_DecryptionInterceptor", "intercept(): Response fetched from previous interceptor ");
                    h hVar = (h) eVar.b;
                    if (gVar instanceof o) {
                        str = ((o) gVar).b;
                    } else {
                        if (!(gVar instanceof com.moengage.core.internal.rest.l)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str = ((com.moengage.core.internal.rest.l) gVar).f24556c;
                    }
                    if (StringsKt.T(str) || str.equalsIgnoreCase("null")) {
                        lVar.a("Core_RestClient_DecryptionInterceptor", "intercept(): Decrypting not required for this Response");
                        return lVar.f(new androidx.work.impl.model.e(hVar, gVar));
                    }
                    try {
                        String strOptString = new JSONObject(str).optString("data", null);
                        if (strOptString == null) {
                            return lVar.f(new androidx.work.impl.model.e(hVar, gVar));
                        }
                        String str2 = (String) hVar.f24535i.f15517c;
                        Lazy lazy = com.moengage.core.internal.security.a.f24563a;
                        CryptographyAlgorithm cryptographyAlgorithm = CryptographyAlgorithm.AES_256_GCM;
                        byte[] bArrDecode = Base64.decode(str2, 0);
                        bArrDecode.getClass();
                        com.moengage.core.internal.security.a.a(cryptographyAlgorithm, bArrDecode, strOptString);
                        throw null;
                    } catch (JSONException unused) {
                        return lVar.f(new androidx.work.impl.model.e(hVar, gVar));
                    }
                } catch (Throwable th) {
                    lVar.b("Core_RestClient_DecryptionInterceptor", "intercept(): ", th);
                    if (th instanceof SecurityModuleMissingException) {
                        return new com.google.android.play.core.integrity.d(new com.moengage.core.internal.rest.l(-2, "Encryption failed!", p0.c(), null));
                    }
                    return th instanceof CryptographyFailedException ? new com.google.android.play.core.integrity.d(new com.moengage.core.internal.rest.l(-1, "Encryption failed!", p0.c(), null)) : new com.google.android.play.core.integrity.d(new com.moengage.core.internal.rest.l(-100, "", p0.c(), null));
                }
            default:
                try {
                    lVar.a("Core_RestClient_EncryptionInterceptor", "intercept(): Will try to encrypt request ");
                    h hVar2 = (h) ((androidx.work.impl.model.e) lVar.f20559d).b;
                    lVar.a("Core_RestClient_EncryptionInterceptor", "intercept() : Request Body: " + hVar2.f24529c);
                    q qVar = hVar2.f24535i;
                    hVar2.getClass();
                    z zVar = hVar2.f24529c;
                    Uri uri = hVar2.f24531e;
                    RequestType requestType = hVar2.f24528a;
                    uri.getClass();
                    requestType.getClass();
                    new LinkedHashMap();
                    new ArrayList();
                    boolean z = com.google.android.play.core.appupdate.b.b;
                    LinkedHashMap linkedHashMapS = p0.s(hVar2.b);
                    z zVar2 = hVar2.f24529c;
                    String str3 = hVar2.f24530d;
                    int i2 = hVar2.f24532f;
                    boolean z2 = hVar2.f24533g;
                    ArrayList arrayListG0 = CollectionsKt.G0(hVar2.f24534h);
                    q qVar2 = hVar2.f24535i;
                    boolean z3 = hVar2.f24536j;
                    if (zVar != null) {
                        new LinkedHashMap();
                        String str4 = (String) qVar.f15517c;
                        Lazy lazy2 = com.moengage.core.internal.security.a.f24563a;
                        CryptographyAlgorithm cryptographyAlgorithm2 = CryptographyAlgorithm.AES_256_GCM;
                        byte[] bArrDecode2 = Base64.decode(str4, 0);
                        bArrDecode2.getClass();
                        com.moengage.core.internal.security.a.b(cryptographyAlgorithm2, bArrDecode2, zVar.toString());
                        throw null;
                    }
                    linkedHashMapS.put("MOE-PAYLOAD-ENC-ALGO", "V2");
                    String str5 = (String) qVar.f15518d;
                    str5.getClass();
                    linkedHashMapS.put("MOE-PAYLOAD-ENC-KEY-VERSION", str5);
                    if (requestType == RequestType.GET && zVar2 != null) {
                        throw new InvalidRequestException();
                    }
                    if (qVar2.b && (((String) qVar2.f15517c).length() == 0 || ((String) qVar2.f15518d).length() == 0)) {
                        throw new InvalidKeyException("Encryption key & version cannot be null.");
                    }
                    return lVar.f(new androidx.work.impl.model.e(new h(requestType, linkedHashMapS, zVar2, str3, uri, i2, z2, arrayListG0, qVar2, z3, z), (g) null));
                } catch (Throwable th2) {
                    lVar.b("Core_RestClient_EncryptionInterceptor", "intercept(): ", th2);
                    if (th2 instanceof SecurityModuleMissingException) {
                        return new com.google.android.play.core.integrity.d(new com.moengage.core.internal.rest.l(-2, "Encryption failed!", p0.c(), null));
                    }
                    return th2 instanceof CryptographyFailedException ? new com.google.android.play.core.integrity.d(new com.moengage.core.internal.rest.l(-1, "Encryption failed!", p0.c(), null)) : new com.google.android.play.core.integrity.d(new com.moengage.core.internal.rest.l(-100, "", p0.c(), null));
                }
        }
    }
}
