package org.mobilenativefoundation.store.store5.impl;

import org.mobilenativefoundation.store.cache5.i;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.github.jamsesso.jsonlogic.evaluator.b f90595a;
    public Object b;

    public a(io.github.jamsesso.jsonlogic.evaluator.b bVar, com.bumptech.glide.f fVar, in.swiggy.dls.componentkit.snackbar.helpers.c cVar) {
        this.f90595a = bVar;
        this.b = new e(new FetcherController$fetchers$1(this, null), new FetcherController$fetchers$2(3, null));
    }

    public c a() {
        in.swiggy.dls.componentkit.snackbar.helpers.c cVar = new in.swiggy.dls.componentkit.snackbar.helpers.c(16);
        i iVar = null;
        if (((org.mobilenativefoundation.store.store5.e) this.b) != null) {
            org.mobilenativefoundation.store.cache5.a aVar = new org.mobilenativefoundation.store.cache5.a();
            aVar.f90389a = -1L;
            kotlin.time.f.b.getClass();
            long j2 = kotlin.time.f.f87576c;
            aVar.b = j2;
            aVar.f90390c = j2;
            org.mobilenativefoundation.store.store5.e eVar = (org.mobilenativefoundation.store.store5.e) this.b;
            eVar.getClass();
            if (eVar.f90513e) {
                org.mobilenativefoundation.store.store5.e eVar2 = (org.mobilenativefoundation.store.store5.e) this.b;
                eVar2.getClass();
                long j3 = eVar2.b;
                if (kotlin.time.f.i(j3)) {
                    com.google.gson.internal.c.t("Duration must be non-negative.");
                    return null;
                }
                aVar.b = j3;
            }
            org.mobilenativefoundation.store.store5.e eVar3 = (org.mobilenativefoundation.store.store5.e) this.b;
            eVar3.getClass();
            if (eVar3.f90512d) {
                org.mobilenativefoundation.store.store5.e eVar4 = (org.mobilenativefoundation.store.store5.e) this.b;
                eVar4.getClass();
                long j4 = eVar4.f90510a;
                if (kotlin.time.f.i(j4)) {
                    com.google.gson.internal.c.t("Duration must be non-negative.");
                    return null;
                }
                aVar.f90390c = j4;
            }
            org.mobilenativefoundation.store.store5.e eVar5 = (org.mobilenativefoundation.store.store5.e) this.b;
            eVar5.getClass();
            if (eVar5.f90514f) {
                org.mobilenativefoundation.store.store5.e eVar6 = (org.mobilenativefoundation.store.store5.e) this.b;
                eVar6.getClass();
                long j5 = eVar6.f90511c;
                if (j5 < 0) {
                    com.google.gson.internal.c.t("Maximum size must be non-negative.");
                    return null;
                }
                aVar.f90389a = j5;
            }
            org.mobilenativefoundation.store.store5.e eVar7 = (org.mobilenativefoundation.store.store5.e) this.b;
            eVar7.getClass();
            if (eVar7.f90515g) {
                ((org.mobilenativefoundation.store.store5.e) this.b).getClass();
                com.google.gson.internal.c.t("Maximum weight must be non-negative.");
                return null;
            }
            iVar = new i(aVar);
        }
        return new c(this.f90595a, cVar, iVar);
    }

    public a(io.github.jamsesso.jsonlogic.evaluator.b bVar) {
        this.f90595a = bVar;
        this.b = org.mobilenativefoundation.store.store5.g.f90516a;
    }
}
