package kotlin.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends f implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87336a = 1;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f87338d;

    public e(f fVar, int i2, int i3) {
        this.f87338d = fVar;
        this.b = i2;
        c cVar = f.Companion;
        int size = fVar.size();
        cVar.getClass();
        c.d(i2, i3, size);
        this.f87337c = i3 - i2;
    }

    public void a(int i2, int i3) {
        c cVar = f.Companion;
        int size = ((ArrayList) this.f87338d).size();
        cVar.getClass();
        c.d(i2, i3, size);
        this.b = i2;
        this.f87337c = i3 - i2;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        int i3 = this.f87336a;
        List list = this.f87338d;
        switch (i3) {
            case 0:
                c cVar = f.Companion;
                int i4 = this.f87337c;
                cVar.getClass();
                c.b(i2, i4);
                return ((f) list).get(this.b + i2);
            default:
                c cVar2 = f.Companion;
                int i5 = this.f87337c;
                cVar2.getClass();
                c.b(i2, i5);
                return ((ArrayList) list).get(this.b + i2);
        }
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        switch (this.f87336a) {
            case 0:
                break;
        }
        return this.f87337c;
    }

    @Override // kotlin.collections.f, java.util.List
    public List subList(int i2, int i3) {
        switch (this.f87336a) {
            case 0:
                c cVar = f.Companion;
                int i4 = this.f87337c;
                cVar.getClass();
                c.d(i2, i3, i4);
                f fVar = (f) this.f87338d;
                int i5 = this.b;
                return new e(fVar, i2 + i5, i5 + i3);
            default:
                return super.subList(i2, i3);
        }
    }

    public e(ArrayList arrayList) {
        this.f87338d = arrayList;
    }
}
