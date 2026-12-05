package in.swiggy.android.dodigitalmenu.manager;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static i f45941a = new i();
    public static final ArrayList b = new ArrayList();

    public static void a(in.swiggy.android.dodigitalmenu.manager.observer.a aVar) {
        ArrayList arrayList = b;
        if (arrayList.contains(aVar)) {
            return;
        }
        arrayList.add(aVar);
    }

    public static void b(in.swiggy.android.widget.grid.rxcards.view.di.b bVar) {
        i iVarA;
        if (bVar instanceof c) {
            iVarA = i.a(f45941a, ((c) bVar).b, null, null, 6);
        } else if (bVar instanceof b) {
            b bVar2 = (b) bVar;
            iVarA = i.a(f45941a, false, bVar2.b, bVar2.f45936c, 1);
        } else {
            iVarA = f45941a;
        }
        f45941a = iVarA;
        Iterator it = b.iterator();
        while (it.hasNext()) {
            try {
                ((in.swiggy.android.dodigitalmenu.manager.observer.a) it.next()).x2(bVar);
            } catch (Exception unused) {
            }
        }
    }
}
