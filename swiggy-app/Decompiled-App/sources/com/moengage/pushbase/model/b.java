package com.moengage.pushbase.model;

import android.os.Bundle;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24753a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f24754c;

    public b(Set set, Set set2) {
        this.f24754c = new com.nimbusds.jose.jca.a(23);
        if (set == null) {
            com.google.gson.internal.c.t("The supported JWE algorithm set must not be null");
            throw null;
        }
        this.f24753a = Collections.unmodifiableSet(set);
        if (set2 != null) {
            this.b = set2;
        } else {
            com.google.gson.internal.c.t("The supported encryption methods must not be null");
            throw null;
        }
    }

    public String b() {
        return (String) this.f24754c;
    }

    public String c() {
        return (String) this.f24753a;
    }

    public String d() {
        return (String) this.b;
    }

    public b(String str, c cVar, Bundle bundle) {
        bundle.getClass();
        this.f24753a = str;
        this.b = cVar;
        this.f24754c = bundle;
    }

    public /* synthetic */ b(Object obj, String str, String str2) {
        this.f24753a = str;
        this.b = str2;
        this.f24754c = obj;
    }
}
