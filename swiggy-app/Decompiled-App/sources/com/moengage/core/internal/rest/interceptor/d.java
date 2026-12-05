package com.moengage.core.internal.rest.interceptor;

import android.net.Uri;
import com.bumptech.glide.manager.q;
import com.google.android.gms.cloudmessaging.l;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.rest.RequestType;
import com.moengage.core.internal.rest.exceptions.InvalidRequestException;
import com.moengage.core.internal.rest.g;
import com.moengage.core.internal.rest.h;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes.dex */
public final class d implements e {
    @Override // com.moengage.core.internal.rest.interceptor.e
    public final com.google.android.play.core.integrity.d a(l lVar) throws InvalidKeyException {
        lVar.a("Core_RestClient_GzipInterceptor", "intercept(): Adding Gzip Headers to the Request");
        h hVar = (h) ((androidx.work.impl.model.e) lVar.f20559d).b;
        hVar.getClass();
        Uri uri = hVar.f24531e;
        RequestType requestType = hVar.f24528a;
        uri.getClass();
        requestType.getClass();
        new LinkedHashMap();
        new ArrayList();
        boolean z = com.google.android.play.core.appupdate.b.b;
        LinkedHashMap linkedHashMapS = p0.s(hVar.b);
        z zVar = hVar.f24529c;
        String str = hVar.f24530d;
        int i2 = hVar.f24532f;
        boolean z2 = hVar.f24533g;
        ArrayList arrayListG0 = CollectionsKt.G0(hVar.f24534h);
        q qVar = hVar.f24535i;
        boolean z3 = hVar.f24536j;
        linkedHashMapS.put("Accept-Encoding", "gzip");
        if (((t) lVar.f20560e).b().f24501i.f24450a) {
            linkedHashMapS.put("Content-Encoding", "gzip");
        }
        if (requestType == RequestType.GET && zVar != null) {
            throw new InvalidRequestException();
        }
        if (qVar.b && (((String) qVar.f15517c).length() == 0 || ((String) qVar.f15518d).length() == 0)) {
            throw new InvalidKeyException("Encryption key & version cannot be null.");
        }
        return lVar.f(new androidx.work.impl.model.e(new h(requestType, linkedHashMapS, zVar, str, uri, i2, z2, arrayListG0, qVar, z3, z), (g) null));
    }
}
