package androidx.core.view;

import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f9987a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f9988c = new HashMap();

    public q(Runnable runnable) {
        this.f9987a = runnable;
    }

    public final boolean a(MenuItem menuItem) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (((androidx.fragment.app.s0) ((s) it.next())).f10786a.dispatchOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void b(s sVar) {
        this.b.remove(sVar);
        p pVar = (p) this.f9988c.remove(sVar);
        if (pVar != null) {
            pVar.f9982a.removeObserver(pVar.b);
            pVar.b = null;
        }
        this.f9987a.run();
    }
}
