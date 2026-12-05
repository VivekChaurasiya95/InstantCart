package in.swiggy.android.commonsui.rv;

import android.util.SparseArray;
import androidx.recyclerview.widget.k1;
import androidx.recyclerview.widget.w1;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends k1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.perfkit.recyclerview.f f32357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f32358e = new SparseArray();

    public h(in.swiggy.android.perfkit.recyclerview.f fVar) {
        this.f32357d = fVar;
    }

    @Override // androidx.recyclerview.widget.k1
    public final void a() {
        this.f32358e.clear();
    }

    @Override // androidx.recyclerview.widget.k1
    public final w1 b(int i2) {
        Queue queue = (Queue) this.f32358e.get(i2);
        if (queue != null) {
            in.swiggy.android.perfkit.recyclerview.f.n(this.f32357d, i2, true);
        }
        if (queue != null) {
            return (w1) queue.poll();
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.k1
    public final void d(w1 w1Var) {
        w1Var.getClass();
        in.swiggy.android.perfkit.recyclerview.f.n(this.f32357d, w1Var.f11581f, false);
        int i2 = w1Var.f11581f;
        SparseArray sparseArray = this.f32358e;
        Queue linkedList = (Queue) sparseArray.get(i2);
        if (linkedList == null) {
            linkedList = new LinkedList();
            sparseArray.put(i2, linkedList);
        }
        linkedList.add(w1Var);
    }
}
