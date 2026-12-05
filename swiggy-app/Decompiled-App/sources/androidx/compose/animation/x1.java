package androidx.compose.animation;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f2863a;
    public final v1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f2864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r0 f2865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f2867f;

    public /* synthetic */ x1(h0 h0Var, v1 v1Var, t tVar, r0 r0Var, LinkedHashMap linkedHashMap, int i2) {
        this((i2 & 1) != 0 ? null : h0Var, (i2 & 2) != 0 ? null : v1Var, (i2 & 4) != 0 ? null : tVar, (i2 & 8) != 0 ? null : r0Var, (i2 & 32) == 0, (i2 & 64) != 0 ? kotlin.collections.p0.c() : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return Intrinsics.e(this.f2863a, x1Var.f2863a) && Intrinsics.e(this.b, x1Var.b) && Intrinsics.e(this.f2864c, x1Var.f2864c) && Intrinsics.e(this.f2865d, x1Var.f2865d) && this.f2866e == x1Var.f2866e && Intrinsics.e(this.f2867f, x1Var.f2867f);
    }

    public final int hashCode() {
        h0 h0Var = this.f2863a;
        int iHashCode = (h0Var == null ? 0 : h0Var.hashCode()) * 31;
        v1 v1Var = this.b;
        int iHashCode2 = (iHashCode + (v1Var == null ? 0 : v1Var.hashCode())) * 31;
        t tVar = this.f2864c;
        int iHashCode3 = (iHashCode2 + (tVar == null ? 0 : tVar.hashCode())) * 31;
        r0 r0Var = this.f2865d;
        return this.f2867f.hashCode() + defpackage.w.c((iHashCode3 + (r0Var != null ? r0Var.hashCode() : 0)) * 961, 31, this.f2866e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f2863a + ", slide=" + this.b + ", changeSize=" + this.f2864c + ", scale=" + this.f2865d + ", veil=null, hold=" + this.f2866e + ", effectsMap=" + this.f2867f + ')';
    }

    public x1(h0 h0Var, v1 v1Var, t tVar, r0 r0Var, boolean z, Map map) {
        this.f2863a = h0Var;
        this.b = v1Var;
        this.f2864c = tVar;
        this.f2865d = r0Var;
        this.f2866e = z;
        this.f2867f = map;
    }
}
