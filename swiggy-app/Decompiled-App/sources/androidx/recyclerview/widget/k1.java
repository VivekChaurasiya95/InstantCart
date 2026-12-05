package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f11496a = new SparseArray();
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f11497c = Collections.newSetFromMap(new IdentityHashMap());

    public void a() {
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f11496a;
            if (i2 >= sparseArray.size()) {
                return;
            }
            j1 j1Var = (j1) sparseArray.valueAt(i2);
            Iterator it = j1Var.f11487a.iterator();
            while (it.hasNext()) {
                androidx.customview.poolingcontainer.a.a(((w1) it.next()).f11577a);
            }
            j1Var.f11487a.clear();
            i2++;
        }
    }

    public w1 b(int i2) {
        j1 j1Var = (j1) this.f11496a.get(i2);
        if (j1Var == null) {
            return null;
        }
        ArrayList arrayList = j1Var.f11487a;
        if (arrayList.isEmpty()) {
            return null;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!((w1) arrayList.get(size)).v()) {
                return (w1) arrayList.remove(size);
            }
        }
        return null;
    }

    public final j1 c(int i2) {
        SparseArray sparseArray = this.f11496a;
        j1 j1Var = (j1) sparseArray.get(i2);
        if (j1Var != null) {
            return j1Var;
        }
        j1 j1Var2 = new j1();
        sparseArray.put(i2, j1Var2);
        return j1Var2;
    }

    public void d(w1 w1Var) {
        int iR = w1Var.r();
        ArrayList arrayList = c(iR).f11487a;
        if (((j1) this.f11496a.get(iR)).b <= arrayList.size()) {
            androidx.customview.poolingcontainer.a.a(w1Var.f11577a);
        } else {
            w1Var.H();
            arrayList.add(w1Var);
        }
    }
}
