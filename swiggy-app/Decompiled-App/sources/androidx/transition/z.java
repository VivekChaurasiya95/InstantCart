package androidx.transition;

import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12147a;
    public static final ThreadLocal b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f12148c;

    static {
        a aVar = new a();
        aVar.D = false;
        aVar.J(new g(2));
        aVar.J(new e());
        aVar.J(new g(1));
        f12147a = aVar;
        b = new ThreadLocal();
        f12148c = new ArrayList();
    }

    public static void a(ViewGroup viewGroup, v vVar) {
        ArrayList arrayList = f12148c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (vVar == null) {
            vVar = f12147a;
        }
        v vVarClone = vVar.clone();
        ArrayList arrayList2 = (ArrayList) b().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((v) it.next()).w(viewGroup);
            }
        }
        vVarClone.h(viewGroup, true);
        if (viewGroup.getTag(m.transition_current_scene) != null) {
            defpackage.e.c();
            return;
        }
        viewGroup.setTag(m.transition_current_scene, null);
        y yVar = new y();
        yVar.f12146a = vVarClone;
        yVar.b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(yVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(yVar);
    }

    public static androidx.collection.g b() {
        androidx.collection.g gVar;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (gVar = (androidx.collection.g) weakReference.get()) != null) {
            return gVar;
        }
        androidx.collection.g gVar2 = new androidx.collection.g(0);
        threadLocal.set(new WeakReference(gVar2));
        return gVar2;
    }
}
