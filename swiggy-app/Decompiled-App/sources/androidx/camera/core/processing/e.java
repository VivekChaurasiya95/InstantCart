package androidx.camera.core.processing;

import androidx.collection.z0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements androidx.core.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1778a;
    public Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f1778a = i2;
        this.b = obj;
    }

    @Override // androidx.core.util.a
    public final void accept(Object obj) {
        switch (this.f1778a) {
            case 0:
                ((androidx.core.util.a) this.b).getClass();
                ((androidx.core.util.a) this.b).accept(obj);
                return;
            case 1:
                androidx.core.provider.f fVar = (androidx.core.provider.f) obj;
                if (fVar == null) {
                    fVar = new androidx.core.provider.f(-3);
                }
                ((in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) this.b).L(fVar);
                return;
            default:
                androidx.core.provider.f fVar2 = (androidx.core.provider.f) obj;
                synchronized (androidx.core.provider.g.f9826c) {
                    try {
                        z0 z0Var = androidx.core.provider.g.f9827d;
                        ArrayList arrayList = (ArrayList) z0Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        z0Var.remove((String) this.b);
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((androidx.core.util.a) arrayList.get(i2)).accept(fVar2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
