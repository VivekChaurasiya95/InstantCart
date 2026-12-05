package androidx.navigation3.scene;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public interface b {
    androidx.compose.runtime.internal.f getContent();

    Object getKey();

    default Map h() {
        Map map;
        androidx.navigation3.runtime.g gVar = (androidx.navigation3.runtime.g) CollectionsKt.d0(j());
        return (gVar == null || (map = gVar.f11134c) == null) ? p0.c() : map;
    }

    List i();

    List j();
}
