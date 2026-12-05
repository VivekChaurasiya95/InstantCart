package com.swiggy.android.dw.schema.model.v2;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy[] f26063g = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.schema.model.v1.r0(24)), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26064a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m1 f26066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.model.v2.state.c f26067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s1 f26068f;

    public /* synthetic */ l(int i2, String str, String str2, int i3, m1 m1Var, com.swiggy.android.dw.schema.model.v2.state.c cVar, s1 s1Var) {
        if (8 != (i2 & 8)) {
            a2.b(i2, 8, j.f26048a.getDescriptor());
            throw null;
        }
        this.f26064a = (i2 & 1) == 0 ? "root" : str;
        if ((i2 & 2) == 0) {
            this.b = "0.0.2";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f26065c = 2;
        } else {
            this.f26065c = i3;
        }
        this.f26066d = m1Var;
        if ((i2 & 16) == 0) {
            this.f26067e = null;
        } else {
            this.f26067e = cVar;
        }
        if ((i2 & 32) == 0) {
            this.f26068f = null;
        } else {
            this.f26068f = s1Var;
        }
    }

    public static l a(l lVar, m1 m1Var, com.swiggy.android.dw.schema.model.v2.state.c cVar, int i2) {
        String str = lVar.f26064a;
        String str2 = lVar.b;
        int i3 = lVar.f26065c;
        if ((i2 & 8) != 0) {
            m1Var = lVar.f26066d;
        }
        m1 m1Var2 = m1Var;
        if ((i2 & 16) != 0) {
            cVar = lVar.f26067e;
        }
        com.swiggy.android.dw.schema.model.v2.state.c cVar2 = cVar;
        s1 s1Var = (i2 & 32) != 0 ? lVar.f26068f : null;
        lVar.getClass();
        str.getClass();
        str2.getClass();
        m1Var2.getClass();
        return new l(str, str2, i3, m1Var2, cVar2, s1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f26064a, lVar.f26064a) && Intrinsics.e(this.b, lVar.b) && this.f26065c == lVar.f26065c && Intrinsics.e(this.f26066d, lVar.f26066d) && Intrinsics.e(this.f26067e, lVar.f26067e) && Intrinsics.e(this.f26068f, lVar.f26068f);
    }

    public final int hashCode() {
        int iHashCode = (this.f26066d.hashCode() + androidx.camera.camera2.internal.l.b(this.f26065c, defpackage.w.b(this.f26064a.hashCode() * 31, 31, this.b), 31)) * 31;
        com.swiggy.android.dw.schema.model.v2.state.c cVar = this.f26067e;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        s1 s1Var = this.f26068f;
        return iHashCode2 + (s1Var != null ? s1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DynamicWidgetDataModel(id=", this.f26064a, ", version=", this.b, ", schemaVersion=");
        sbW.append(this.f26065c);
        sbW.append(", child=");
        sbW.append(this.f26066d);
        sbW.append(", stateMachine=");
        sbW.append(this.f26067e);
        sbW.append(", themes=");
        sbW.append(this.f26068f);
        sbW.append(")");
        return sbW.toString();
    }

    public l(String str, String str2, int i2, m1 m1Var, com.swiggy.android.dw.schema.model.v2.state.c cVar, s1 s1Var) {
        str.getClass();
        this.f26064a = str;
        this.b = str2;
        this.f26065c = i2;
        this.f26066d = m1Var;
        this.f26067e = cVar;
        this.f26068f = s1Var;
    }
}
