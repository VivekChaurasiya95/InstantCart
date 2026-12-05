package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.ui.graphics.vector.g0;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends kotlin.collections.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6493a;
    public final kotlin.collections.i b;

    public /* synthetic */ o(kotlin.collections.i iVar, int i2) {
        this.f6493a = i2;
        this.b = iVar;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        int i2 = this.f6493a;
        kotlin.collections.i iVar = this.b;
        switch (i2) {
            case 0:
                return ((c) iVar).containsValue(obj);
            case 1:
                return iVar.containsValue(obj);
            case 2:
                return ((kotlinx.collections.immutable.implementations.immutableMap.b) iVar).containsValue(obj);
            default:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.b) iVar).containsValue(obj);
        }
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        int i2 = this.f6493a;
        kotlin.collections.i iVar = this.b;
        switch (i2) {
            case 0:
                return ((c) iVar).f6478e;
            case 1:
                return iVar.c();
            case 2:
                return ((kotlinx.collections.immutable.implementations.immutableMap.b) iVar).f87634e;
            default:
                return ((kotlinx.collections.immutable.implementations.persistentOrderedMap.b) iVar).f87661f.size();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.f6493a;
        int i3 = 0;
        kotlin.collections.i iVar = this.b;
        switch (i2) {
            case 0:
                q qVar = ((c) iVar).f6477d;
                r[] rVarArr = new r[8];
                while (i3 < 8) {
                    rVarArr[i3] = new t(1);
                    i3++;
                }
                return new n(qVar, rVarArr);
            case 1:
                return new g0(iVar.a().iterator(), 2);
            case 2:
                kotlinx.collections.immutable.implementations.immutableMap.j jVar = ((kotlinx.collections.immutable.implementations.immutableMap.b) iVar).f87633d;
                jVar.getClass();
                kotlinx.collections.immutable.implementations.immutableMap.k[] kVarArr = new kotlinx.collections.immutable.implementations.immutableMap.k[8];
                while (i3 < 8) {
                    kVarArr[i3] = new kotlinx.collections.immutable.implementations.immutableMap.l(2);
                    i3++;
                }
                return new kotlinx.collections.immutable.implementations.immutableMap.i(jVar, kVarArr);
            default:
                return new kotlinx.collections.immutable.implementations.persistentOrderedMap.g((kotlinx.collections.immutable.implementations.persistentOrderedMap.b) iVar, 2);
        }
    }
}
