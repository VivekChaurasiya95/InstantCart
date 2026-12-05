package androidx.compose.animation.graphics.vector;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.graphics.vector.f f2730a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2731c;

    public a(androidx.compose.ui.graphics.vector.f fVar, ArrayList arrayList) {
        Object obj;
        this.f2730a = fVar;
        this.b = arrayList;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int iC = ((b) obj).b.c();
            int i2 = 1;
            int size = arrayList.size() - 1;
            if (1 <= size) {
                while (true) {
                    Object obj2 = arrayList.get(i2);
                    int iC2 = ((b) obj2).b.c();
                    if (iC < iC2) {
                        obj = obj2;
                        iC = iC2;
                    }
                    if (i2 == size) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        } else {
            obj = null;
        }
        b bVar = (b) obj;
        this.f2731c = bVar != null ? bVar.b.c() : 0;
    }
}
