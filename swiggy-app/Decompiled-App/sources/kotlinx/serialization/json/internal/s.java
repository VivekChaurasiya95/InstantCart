package kotlinx.serialization.json.internal;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.b0;
import kotlinx.serialization.json.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f88680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f88681j;

    @Override // kotlinx.serialization.json.internal.o
    public final kotlinx.serialization.json.l a0() {
        return new kotlinx.serialization.json.z((LinkedHashMap) this.f88668h);
    }

    @Override // kotlinx.serialization.json.internal.o
    public final void b0(String str, kotlinx.serialization.json.l lVar) {
        str.getClass();
        lVar.getClass();
        if (!this.f88681j) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f88668h;
            String str2 = this.f88680i;
            if (str2 == null) {
                Intrinsics.l("tag");
                throw null;
            }
            linkedHashMap.put(str2, lVar);
            this.f88681j = true;
            return;
        }
        if (lVar instanceof d0) {
            this.f88680i = ((d0) lVar).a();
            this.f88681j = false;
        } else {
            if (lVar instanceof kotlinx.serialization.json.z) {
                throw kotlin.jvm.internal.m.c(b0.b);
            }
            if (lVar instanceof kotlinx.serialization.json.d) {
                throw kotlin.jvm.internal.m.c(kotlinx.serialization.json.f.f88612a.getDescriptor());
            }
            androidx.work.impl.model.p.j();
        }
    }
}
