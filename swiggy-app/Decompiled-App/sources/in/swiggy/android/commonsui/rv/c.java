package in.swiggy.android.commonsui.rv;

import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.z;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.p0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f32344a = new g();
    public boolean b;

    public final void a() {
        g gVar = this.f32344a;
        n.j(gVar.f32355g.b);
        gVar.f32350a.clear();
        gVar.f32356h.clear();
        gVar.b.clear();
        gVar.f32351c.clear();
        ConcurrentHashMap concurrentHashMap = gVar.f32352d;
        Collection collectionValues = concurrentHashMap.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            n.j(((in.swiggy.android.commonsui.inflater.c) it.next()).b.b);
        }
        concurrentHashMap.clear();
    }

    public final void b(ViewGroup viewGroup, BusinessLine businessLine) {
        viewGroup.getClass();
        g gVar = this.f32344a;
        gVar.getClass();
        ConcurrentHashMap concurrentHashMap = gVar.f32351c;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        g.e(gVar, p0.o(concurrentHashMap), viewGroup, businessLine);
    }

    public final z c(int i2, BusinessLine businessLine, boolean z) {
        g gVar = this.f32344a;
        gVar.getClass();
        String strC = g.c(i2, businessLine, false);
        String strC2 = g.c(i2, businessLine, true);
        ConcurrentHashMap concurrentHashMap = gVar.f32350a;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) concurrentHashMap.get(strC);
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.size();
        }
        ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) concurrentHashMap.get(strC2);
        if (concurrentLinkedQueue2 != null) {
            concurrentLinkedQueue2.size();
        }
        ConcurrentLinkedQueue concurrentLinkedQueue3 = (ConcurrentLinkedQueue) concurrentHashMap.get(g.c(i2, businessLine, z));
        z zVar = concurrentLinkedQueue3 != null ? (z) concurrentLinkedQueue3.poll() : null;
        if (zVar != null) {
            int i3 = e.f32347a;
            return zVar;
        }
        int i4 = e.f32347a;
        return null;
    }

    public final View d(int i2) {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f32344a.f32356h.get(Integer.valueOf(i2));
        if (concurrentLinkedQueue != null) {
            return (View) concurrentLinkedQueue.poll();
        }
        return null;
    }

    public final void e(HashMap map) {
        map.getClass();
        g gVar = this.f32344a;
        if (gVar.b.isEmpty()) {
            gVar.getClass();
            map.getClass();
            ConcurrentHashMap concurrentHashMap = gVar.b;
            concurrentHashMap.clear();
            concurrentHashMap.putAll(map);
        }
    }

    public final void f(ViewGroup viewGroup, BusinessLine businessLine) {
        viewGroup.getClass();
        if (this.b) {
            return;
        }
        this.b = true;
        g gVar = this.f32344a;
        gVar.getClass();
        ConcurrentHashMap concurrentHashMap = gVar.b;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        g.e(gVar, p0.o(concurrentHashMap), viewGroup, businessLine);
    }
}
