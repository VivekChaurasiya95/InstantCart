package androidx.compose.runtime.internal;

import androidx.compose.runtime.c3;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.q;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w;

/* JADX INFO: loaded from: classes.dex */
public final class k extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c implements w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f6578g = new k(q.f6495e, 0);

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c, kotlin.collections.i, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof v1) {
            return super.containsKey((v1) obj);
        }
        return false;
    }

    @Override // kotlin.collections.i, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof c3) {
            return super.containsValue((c3) obj);
        }
        return false;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e f() {
        j jVar = new j(this);
        jVar.f6577g = this;
        return jVar;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c, kotlin.collections.i, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof v1) {
            return (c3) super.get((v1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof v1) ? obj2 : (c3) super.getOrDefault((v1) obj, (c3) obj2);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e h() {
        j jVar = new j(this);
        jVar.f6577g = this;
        return jVar;
    }

    public final k j(v1 v1Var, c3 c3Var) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p pVarU = this.f6477d.u(v1Var, v1Var.hashCode(), 0, c3Var);
        return pVarU == null ? this : new k((q) pVarU.b, this.f6478e + pVarU.f6494a);
    }
}
