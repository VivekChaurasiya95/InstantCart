package com.swiggy.android.dw.expression;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements l {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f25442c;

    public e(String str, ArrayList arrayList) {
        this.b = str;
        this.f25442c = arrayList;
    }

    @Override // com.swiggy.android.dw.expression.l
    public final u a(u uVar) {
        ArrayList arrayList = this.f25442c;
        int size = arrayList.size();
        String str = this.b;
        if (size != 1) {
            kotlinx.io.a.q(str.concat("() expects exactly one argument"));
            return null;
        }
        u uVarA = ((l) CollectionsKt.o0(arrayList)).a(uVar);
        int iHashCode = str.hashCode();
        if (iHashCode != -1034364087) {
            if (iHashCode != -891985903) {
                if (iHashCode == 64711720 && str.equals("boolean")) {
                    return new o(in.swiggy.android.feature.fingerprint.e.B(uVarA, true));
                }
            } else if (str.equals("string")) {
                return new t(in.swiggy.android.feature.fingerprint.e.o0(uVarA));
            }
        } else if (str.equals("number")) {
            return in.swiggy.android.feature.fingerprint.e.g0(uVarA).a();
        }
        com.google.gson.internal.c.t(defpackage.w.D("Unknown function '", str, "'"));
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.b.equals(eVar.b) && this.f25442c.equals(eVar.f25442c);
    }

    public final int hashCode() {
        return this.f25442c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Call(name=" + this.b + ", arguments=" + this.f25442c + ")";
    }
}
