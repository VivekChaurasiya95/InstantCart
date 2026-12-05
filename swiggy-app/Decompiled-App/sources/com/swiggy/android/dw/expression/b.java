package com.swiggy.android.dw.expression;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements l {
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f25438c;

    public b(l lVar, l lVar2) {
        lVar.getClass();
        lVar2.getClass();
        this.b = lVar;
        this.f25438c = lVar2;
    }

    @Override // com.swiggy.android.dw.expression.l
    public final u a(u uVar) {
        u uVarA = this.b.a(uVar);
        u uVarA2 = this.f25438c.a(uVar);
        if (uVarA instanceof s) {
            uVarA2.getClass();
            if (!(uVarA2 instanceof t)) {
                com.google.gson.internal.c.t("Object key must be a string");
                return null;
            }
            String str = ((t) uVarA2).f25457a;
            u uVar2 = (u) ((s) uVarA).f25456a.get(str);
            if (uVar2 != null) {
                return uVar2;
            }
            com.google.gson.internal.c.t(defpackage.w.D("No value exists at '", str, "'"));
            return null;
        }
        if (!(uVarA instanceof n)) {
            com.google.gson.internal.c.t("Cannot access a value on ".concat(in.swiggy.android.feature.fingerprint.e.x0(uVarA)));
            return null;
        }
        if (uVarA2 instanceof t) {
            l.f25448a.getClass();
            if (f.b.contains(((t) uVarA2).f25457a)) {
                return new q(((n) uVarA).f25451a.size());
            }
        }
        uVarA2.getClass();
        if (uVarA2 instanceof q) {
            long j2 = ((q) uVarA2).f25454a;
            if (-2147483648L <= j2 && j2 <= 2147483647L) {
                int i2 = (int) j2;
                u uVar3 = (u) CollectionsKt.W(i2, ((n) uVarA).f25451a);
                if (uVar3 != null) {
                    return uVar3;
                }
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.j(i2, "Array index ", " is out of bounds"));
                return null;
            }
        }
        com.google.gson.internal.c.t("Array index must be an integer");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f25438c, bVar.f25438c);
    }

    public final int hashCode() {
        return this.f25438c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Access(target=" + this.b + ", key=" + this.f25438c + ")";
    }
}
