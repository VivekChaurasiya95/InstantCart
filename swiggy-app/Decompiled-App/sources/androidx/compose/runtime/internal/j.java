package androidx.compose.runtime.internal;

import androidx.compose.runtime.c3;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.q;
import androidx.compose.runtime.v1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f6577g;

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof v1) {
            return super.containsKey((v1) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof c3) {
            return super.containsValue((c3) obj);
        }
        return false;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e, java.util.AbstractMap, java.util.Map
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

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final k f() {
        q qVar = this.f6482c;
        k kVar = this.f6577g;
        if (qVar != kVar.f6477d) {
            this.b = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b();
            kVar = new k(this.f6482c, c());
        }
        this.f6577g = kVar;
        return kVar;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof v1) {
            return (c3) super.remove((v1) obj);
        }
        return null;
    }
}
