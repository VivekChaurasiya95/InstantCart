package androidx.constraintlayout.compose;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements o, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f8939a;

    @Override // androidx.constraintlayout.compose.o
    public boolean a(List list) {
        list.getClass();
        return true;
    }

    @Override // io.reactivex.functions.b
    public /* synthetic */ void accept(Object obj) {
        this.f8939a.invoke(obj);
    }

    @Override // androidx.constraintlayout.compose.o
    public void c(x xVar, List list) {
        xVar.getClass();
        list.getClass();
        k.a(xVar, list);
        q qVar = new q();
        this.f8939a.invoke(qVar);
        Iterator it = qVar.f8920a.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(xVar);
        }
    }
}
