package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72515a;
    public final /* synthetic */ androidx.camera.view.c b;

    public /* synthetic */ d0(androidx.camera.view.c cVar, int i2) {
        this.f72515a = i2;
        this.b = cVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f72515a;
        androidx.camera.view.c cVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.imCart.e0 e0Var = (in.swiggy.android.imCart.e0) obj;
                for (g gVar : (LinkedHashSet) cVar.f1977c) {
                    gVar.getClass();
                    e0Var.getClass();
                    i.i(gVar.f72520a, e0Var);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Iterator it = ((LinkedHashSet) cVar.f1977c).iterator();
                while (it.hasNext()) {
                    i.o(((g) it.next()).f72520a, zBooleanValue);
                }
                break;
        }
        return Unit.f87273a;
    }
}
