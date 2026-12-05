package com.moengage.core.internal.rest.interceptor;

import androidx.work.impl.model.p;
import com.google.android.gms.cloudmessaging.l;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.rest.g;
import com.moengage.core.internal.rest.o;
import in.swiggy.android.tejas.r;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24548a;
    public final com.moengage.core.internal.authorization.a b;

    public /* synthetic */ a(com.moengage.core.internal.authorization.a aVar, int i2) {
        this.f24548a = i2;
        this.b = aVar;
    }

    @Override // com.moengage.core.internal.rest.interceptor.e
    public final com.google.android.play.core.integrity.d a(l lVar) {
        int i2 = this.f24548a;
        com.moengage.core.internal.authorization.a aVar = this.b;
        switch (i2) {
            case 0:
                lVar.a("Core_RestClient_AuthorizationFailureInterceptor", "intercept(): Will Retry to authorize request if required ");
                androidx.work.impl.model.e eVar = (androidx.work.impl.model.e) lVar.f20559d;
                g gVar = (g) eVar.f12623c;
                if (gVar instanceof o) {
                    aVar.b.set(0);
                } else if (gVar instanceof com.moengage.core.internal.rest.l) {
                    com.moengage.core.internal.rest.l lVar2 = (com.moengage.core.internal.rest.l) gVar;
                    if (x.u(new Integer[]{Integer.valueOf(r.ERROR_CODE_UNAUTHENTICATED_INVALID_TOKEN), Integer.valueOf(r.ERROR_CODE_INTERNAL_SECONDARY)}, Integer.valueOf(lVar2.b)) && lVar2.f24557d.containsKey("MOENGAGE-AUTH-ERROR-CODE")) {
                        lVar.a("Core_RestClient_AuthorizationFailureInterceptor", "intercept(): API Unauthorised response, try to authorize device");
                        com.moengage.core.internal.rest.e eVar2 = lVar2.f24558e;
                        if (eVar2 != null) {
                            t tVar = aVar.f23992a;
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(4, aVar, eVar2), 7);
                            if (!(eVar2 instanceof com.moengage.core.internal.rest.d)) {
                                p.j();
                                return null;
                            }
                            com.moengage.core.internal.rest.d dVar = (com.moengage.core.internal.rest.d) eVar2;
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(5, aVar, dVar), 7);
                            if (aVar.f23993c.get() != null) {
                                defpackage.e.c();
                                return null;
                            }
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.p(aVar, 12), 7);
                            if (Intrinsics.e(null, dVar.b)) {
                                throw null;
                            }
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.p(aVar, 13), 7);
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.p(aVar, 7), 7);
                        }
                    }
                } else {
                    lVar.a("Core_RestClient_AuthorizationFailureInterceptor", "intercept(): API Unknown response");
                }
                return lVar.f(eVar);
            default:
                lVar.a("Core_RestClient_AuthorizationInterceptor", "intercept(): Will try to authorize request ");
                if (aVar.f23993c.get() != null) {
                    defpackage.e.c();
                    return null;
                }
                lVar.b("Core_RestClient_AuthorizationInterceptor", "intercept(): Inactive/Expired token, can't authorize request", null);
                return new com.google.android.play.core.integrity.d(new com.moengage.core.internal.rest.l(Integer.parseInt("1001"), "Token empty or inactive, can't authorize request", p0.g(new Pair("MOENGAGE-AUTH-ERROR-CODE", z.c("1001")), new Pair("MOENGAGE-AUTH-ERROR-MESSAGE", z.c("Token empty or inactive, can't authorize request"))), new com.moengage.core.internal.rest.d("", "")));
        }
    }
}
