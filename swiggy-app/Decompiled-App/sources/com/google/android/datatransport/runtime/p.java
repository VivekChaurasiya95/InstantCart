package com.google.android.datatransport.runtime;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p implements com.google.android.datatransport.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f16761a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f16762c;

    public p(Set set, j jVar, r rVar) {
        this.f16761a = set;
        this.b = jVar;
        this.f16762c = rVar;
    }

    public final q a(String str, com.google.android.datatransport.c cVar, com.google.android.datatransport.e eVar) {
        Set set = this.f16761a;
        if (set.contains(cVar)) {
            return new q(this.b, str, cVar, eVar, this.f16762c);
        }
        kotlinx.io.a.m("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{cVar, set});
        return null;
    }
}
