package com.payu.crashlogger.request;

import com.google.android.gms.ads.internal.client.b2;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f25108a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f25109c;

    public b(a aVar, b2 b2Var, e eVar) {
        this.f25108a = aVar;
        this.b = b2Var;
        this.f25109c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f25108a.equals(bVar.f25108a) && this.b == bVar.b && this.f25109c.equals(bVar.f25109c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f25109c.hashCode() + ((this.b.hashCode() + (this.f25108a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Contexts(app=" + this.f25108a + ", device=" + this.b + ", os=" + this.f25109c + ')';
    }
}
