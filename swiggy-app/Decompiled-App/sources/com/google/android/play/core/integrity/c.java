package com.google.android.play.core.integrity;

import android.util.Base64;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes.dex */
public final class c implements IntegrityManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f22677a;

    public c(h hVar) {
        this.f22677a = hVar;
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task requestIntegrityToken(IntegrityTokenRequest integrityTokenRequest) {
        h hVar = this.f22677a;
        com.google.android.play.integrity.internal.e eVar = hVar.f22689e;
        if (eVar == null) {
            return com.bumptech.glide.d.I(new IntegrityServiceException(-2, null));
        }
        if (com.google.android.play.integrity.internal.f.a(hVar.f22687c) < 82380000) {
            return com.bumptech.glide.d.I(new IntegrityServiceException(-14, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.b(), 10);
            Long lA = integrityTokenRequest.a();
            hVar.f22686a.b("requestIntegrityToken(%s)", integrityTokenRequest);
            com.google.android.gms.tasks.i iVar = new com.google.android.gms.tasks.i();
            eVar.a().post(new com.google.android.play.integrity.internal.v(eVar, iVar, iVar, new f(hVar, iVar, bArrDecode, lA, iVar, integrityTokenRequest)));
            return iVar.f21802a;
        } catch (IllegalArgumentException e2) {
            return com.bumptech.glide.d.I(new IntegrityServiceException(-13, e2));
        }
    }
}
