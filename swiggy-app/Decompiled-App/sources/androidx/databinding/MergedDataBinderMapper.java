package androidx.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f10102a;
    public CopyOnWriteArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CopyOnWriteArrayList f10103c;

    @Override // androidx.databinding.f
    public final z b(g gVar, View view, int i2) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            z zVarB = ((f) it.next()).b(gVar, view, i2);
            if (zVarB != null) {
                return zVarB;
            }
        }
        if (f()) {
            return b(gVar, view, i2);
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final z c(g gVar, View[] viewArr, int i2) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            z zVarC = ((f) it.next()).c(gVar, viewArr, i2);
            if (zVarC != null) {
                return zVarC;
            }
        }
        if (f()) {
            return c(gVar, viewArr, i2);
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final int d(String str) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            int iD = ((f) it.next()).d(str);
            if (iD != 0) {
                return iD;
            }
        }
        if (f()) {
            return d(str);
        }
        return 0;
    }

    public final void e(f fVar) {
        if (this.f10102a.add(fVar.getClass())) {
            this.b.add(fVar);
            Iterator it = fVar.a().iterator();
            while (it.hasNext()) {
                e((f) it.next());
            }
        }
    }

    public final boolean f() {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.f10103c;
        boolean z = false;
        for (String str : copyOnWriteArrayList) {
            try {
                Class<?> cls = Class.forName(str);
                if (f.class.isAssignableFrom(cls)) {
                    e((f) cls.newInstance());
                    copyOnWriteArrayList.remove(str);
                    z = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e2) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e2);
            } catch (InstantiationException e3) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e3);
            }
        }
        return z;
    }
}
