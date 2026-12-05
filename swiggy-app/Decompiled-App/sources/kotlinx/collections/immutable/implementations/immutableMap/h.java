package kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;
import java.util.Map;
import kotlin.collections.o;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends o implements kotlinx.collections.immutable.c {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f87647c;

    public /* synthetic */ h(b bVar, int i2) {
        this.b = i2;
        this.f87647c = bVar;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        int i2 = this.b;
        b bVar = this.f87647c;
        switch (i2) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object obj2 = bVar.get(entry.getKey());
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && bVar.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return bVar.containsKey(obj);
        }
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        int i2 = this.b;
        b bVar = this.f87647c;
        switch (i2) {
            case 0:
                break;
        }
        return bVar.f87634e;
    }

    @Override // kotlin.collections.o, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i2 = this.b;
        b bVar = this.f87647c;
        switch (i2) {
            case 0:
                j jVar = bVar.f87633d;
                jVar.getClass();
                k[] kVarArr = new k[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    kVarArr[i3] = new l(0);
                }
                return new i(jVar, kVarArr);
            default:
                j jVar2 = bVar.f87633d;
                jVar2.getClass();
                k[] kVarArr2 = new k[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    kVarArr2[i4] = new l(1);
                }
                return new i(jVar2, kVarArr2);
        }
    }
}
