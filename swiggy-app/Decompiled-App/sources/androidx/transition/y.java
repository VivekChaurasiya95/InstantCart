package androidx.transition;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f12146a;
    public ViewGroup b;

    /* JADX WARN: Code duplicated, block: B:100:0x020b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0219  */
    /* JADX WARN: Code duplicated, block: B:103:0x0225  */
    /* JADX WARN: Code duplicated, block: B:107:0x023c  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e3 A[EDGE_INSN: B:141:0x01e3->B:90:0x01e3 BREAK  A[LOOP:1: B:19:0x0085->B:89:0x01dc], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0056 A[LOOP:0: B:15:0x0050->B:17:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x008a  */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:62:0x014f  */
    /* JADX WARN: Code duplicated, block: B:64:0x015e  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f8  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        int i2;
        androidx.appcompat.view.f fVar;
        androidx.appcompat.view.f fVar2;
        androidx.collection.g gVar;
        androidx.collection.g gVar2;
        int i3;
        int[] iArr;
        boolean z;
        int i4;
        int i5;
        androidx.collection.g gVarP;
        ArrayList arrayList2;
        int i6;
        int i7;
        v vVar;
        Animator animator;
        s sVar;
        d0 d0Var;
        d0 d0Var2;
        int i8;
        boolean z2;
        int i9;
        View view;
        d0 d0Var3;
        androidx.collection.g gVar3;
        int i10;
        int i11;
        View view2;
        View view3;
        SparseArray sparseArray;
        int size;
        int i12;
        View view4;
        View view5;
        androidx.collection.u uVar;
        int iH;
        int i13;
        View view6;
        boolean z3;
        Iterator it;
        v vVar2 = this.f12146a;
        ViewGroup viewGroup = this.b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        boolean z4 = true;
        if (!z.f12148c.remove(viewGroup)) {
            return true;
        }
        androidx.collection.g gVarB = z.b();
        ArrayList arrayList3 = (ArrayList) gVarB.get(viewGroup);
        if (arrayList3 != null) {
            arrayList = arrayList3.size() > 0 ? new ArrayList(arrayList3) : null;
            arrayList3.add(vVar2);
            vVar2.a(new x(this, gVarB));
            i2 = 0;
            vVar2.h(viewGroup, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((v) it.next()).z(viewGroup);
                }
            }
            vVar2.f12142k = new ArrayList();
            vVar2.f12143l = new ArrayList();
            fVar = vVar2.f12138g;
            fVar2 = vVar2.f12139h;
            gVar = new androidx.collection.g((androidx.collection.g) fVar.b);
            gVar2 = new androidx.collection.g((androidx.collection.g) fVar2.b);
            i3 = 0;
            while (true) {
                iArr = vVar2.f12141j;
                if (i3 < iArr.length) {
                    break;
                }
                i8 = iArr[i3];
                if (i8 != z4) {
                    z2 = z4;
                    for (i9 = gVar.f2218c - 1; i9 >= 0; i9--) {
                        view = (View) gVar.f(i9);
                        if (view == null && vVar2.t(view) && (d0Var3 = (d0) gVar2.remove(view)) != null && vVar2.t(d0Var3.b)) {
                            vVar2.f12142k.add((d0) gVar.i(i9));
                            vVar2.f12143l.add(d0Var3);
                        }
                    }
                } else if (i8 != 2) {
                    z2 = z4;
                    gVar3 = (androidx.collection.g) fVar.f371e;
                    androidx.collection.g gVar4 = (androidx.collection.g) fVar2.f371e;
                    i10 = gVar3.f2218c;
                    for (i11 = 0; i11 < i10; i11++) {
                        view2 = (View) gVar3.k(i11);
                        if (view2 == null && vVar2.t(view2) && (view3 = (View) gVar4.get((String) gVar3.f(i11))) != null && vVar2.t(view3)) {
                            d0 d0Var4 = (d0) gVar.get(view2);
                            d0 d0Var5 = (d0) gVar2.get(view3);
                            if (d0Var4 != null && d0Var5 != null) {
                                vVar2.f12142k.add(d0Var4);
                                vVar2.f12143l.add(d0Var5);
                                gVar.remove(view2);
                                gVar2.remove(view3);
                            }
                        }
                    }
                } else if (i8 != 3) {
                    if (i8 == 4) {
                        uVar = (androidx.collection.u) fVar.f370d;
                        androidx.collection.u uVar2 = (androidx.collection.u) fVar2.f370d;
                        iH = uVar.h();
                        i13 = i2;
                        while (i13 < iH) {
                            view6 = (View) uVar.i(i13);
                            if (view6 == null && vVar2.t(view6)) {
                                boolean z5 = z4;
                                View view7 = (View) uVar2.b(uVar.e(i13));
                                if (view7 == null || !vVar2.t(view7)) {
                                    z3 = z5;
                                } else {
                                    d0 d0Var6 = (d0) gVar.get(view6);
                                    d0 d0Var7 = (d0) gVar2.get(view7);
                                    if (d0Var6 == null || d0Var7 == null) {
                                        z3 = z5;
                                    } else {
                                        z3 = z5;
                                        vVar2.f12142k.add(d0Var6);
                                        vVar2.f12143l.add(d0Var7);
                                        gVar.remove(view6);
                                        gVar2.remove(view7);
                                    }
                                }
                            } else {
                                z3 = z4;
                            }
                            i13++;
                            z4 = z3;
                        }
                    }
                    z2 = z4;
                } else {
                    z2 = z4;
                    sparseArray = (SparseArray) fVar.f369c;
                    SparseArray sparseArray2 = (SparseArray) fVar2.f369c;
                    size = sparseArray.size();
                    for (i12 = 0; i12 < size; i12++) {
                        view4 = (View) sparseArray.valueAt(i12);
                        if (view4 == null && vVar2.t(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i12))) != null && vVar2.t(view5)) {
                            d0 d0Var8 = (d0) gVar.get(view4);
                            d0 d0Var9 = (d0) gVar2.get(view5);
                            if (d0Var8 != null && d0Var9 != null) {
                                vVar2.f12142k.add(d0Var8);
                                vVar2.f12143l.add(d0Var9);
                                gVar.remove(view4);
                                gVar2.remove(view5);
                            }
                        }
                    }
                }
                i3++;
                z4 = z2;
                i2 = 0;
            }
            z = z4;
            for (i4 = 0; i4 < gVar.f2218c; i4++) {
                d0Var2 = (d0) gVar.k(i4);
                if (vVar2.t(d0Var2.b)) {
                    vVar2.f12142k.add(d0Var2);
                    vVar2.f12143l.add(null);
                }
            }
            for (i5 = 0; i5 < gVar2.f2218c; i5++) {
                d0Var = (d0) gVar2.k(i5);
                if (vVar2.t(d0Var.b)) {
                    vVar2.f12143l.add(d0Var);
                    vVar2.f12142k.add(null);
                }
            }
            gVarP = v.p();
            int i14 = gVarP.f2218c;
            WindowId windowId = viewGroup.getWindowId();
            arrayList2 = new ArrayList();
            i6 = i14 - 1;
            while (i6 >= 0) {
                animator = (Animator) gVarP.f(i6);
                if (animator == null && (sVar = (s) gVarP.get(animator)) != null) {
                    v vVar3 = sVar.f12131e;
                    View view8 = sVar.f12128a;
                    if (view8 != null && windowId.equals(sVar.f12130d)) {
                        d0 d0Var10 = sVar.f12129c;
                        boolean z6 = z;
                        d0 d0VarR = vVar2.r(view8, z6);
                        d0 d0VarN = vVar2.n(view8, z6);
                        if (d0VarR == null && d0VarN == null) {
                            d0VarN = (d0) ((androidx.collection.g) vVar2.f12139h.b).get(view8);
                        }
                        if ((d0VarR != null || d0VarN != null) && vVar3.s(d0Var10, d0VarN)) {
                            vVar3.o().getClass();
                            if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                gVarP.i(i6);
                            }
                        }
                    }
                }
                i6--;
                z = true;
            }
            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                vVar = (v) arrayList2.get(i7);
                vVar.v(vVar, u.S0);
                if (!vVar.r) {
                    vVar.r = true;
                    vVar.v(vVar, u.R0);
                }
            }
            vVar2.l(viewGroup, vVar2.f12138g, vVar2.f12139h, vVar2.f12142k, vVar2.f12143l);
            vVar2.A();
            return true;
        }
        arrayList3 = new ArrayList();
        gVarB.put(viewGroup, arrayList3);
        arrayList3.add(vVar2);
        vVar2.a(new x(this, gVarB));
        i2 = 0;
        vVar2.h(viewGroup, false);
        if (arrayList != null) {
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((v) it.next()).z(viewGroup);
            }
        }
        vVar2.f12142k = new ArrayList();
        vVar2.f12143l = new ArrayList();
        fVar = vVar2.f12138g;
        fVar2 = vVar2.f12139h;
        gVar = new androidx.collection.g((androidx.collection.g) fVar.b);
        gVar2 = new androidx.collection.g((androidx.collection.g) fVar2.b);
        i3 = 0;
        while (true) {
            iArr = vVar2.f12141j;
            if (i3 < iArr.length) {
                break;
                break;
            }
            i8 = iArr[i3];
            if (i8 != z4) {
                z2 = z4;
                while (i9 >= 0) {
                    view = (View) gVar.f(i9);
                    if (view == null) {
                    }
                }
            } else if (i8 != 2) {
                z2 = z4;
                gVar3 = (androidx.collection.g) fVar.f371e;
                androidx.collection.g gVar5 = (androidx.collection.g) fVar2.f371e;
                i10 = gVar3.f2218c;
                while (i11 < i10) {
                    view2 = (View) gVar3.k(i11);
                    if (view2 == null) {
                    }
                }
            } else if (i8 != 3) {
                if (i8 == 4) {
                    uVar = (androidx.collection.u) fVar.f370d;
                    androidx.collection.u uVar3 = (androidx.collection.u) fVar2.f370d;
                    iH = uVar.h();
                    i13 = i2;
                    while (i13 < iH) {
                        view6 = (View) uVar.i(i13);
                        if (view6 == null) {
                            z3 = z4;
                        } else {
                            z3 = z4;
                        }
                        i13++;
                        z4 = z3;
                    }
                }
                z2 = z4;
            } else {
                z2 = z4;
                sparseArray = (SparseArray) fVar.f369c;
                SparseArray sparseArray3 = (SparseArray) fVar2.f369c;
                size = sparseArray.size();
                while (i12 < size) {
                    view4 = (View) sparseArray.valueAt(i12);
                    if (view4 == null) {
                    }
                }
            }
            i3++;
            z4 = z2;
            i2 = 0;
        }
        z = z4;
        while (i4 < gVar.f2218c) {
            d0Var2 = (d0) gVar.k(i4);
            if (vVar2.t(d0Var2.b)) {
                vVar2.f12142k.add(d0Var2);
                vVar2.f12143l.add(null);
            }
        }
        while (i5 < gVar2.f2218c) {
            d0Var = (d0) gVar2.k(i5);
            if (vVar2.t(d0Var.b)) {
                vVar2.f12143l.add(d0Var);
                vVar2.f12142k.add(null);
            }
        }
        gVarP = v.p();
        int i15 = gVarP.f2218c;
        WindowId windowId2 = viewGroup.getWindowId();
        arrayList2 = new ArrayList();
        i6 = i15 - 1;
        while (i6 >= 0) {
            animator = (Animator) gVarP.f(i6);
            if (animator == null) {
            }
            i6--;
            z = true;
        }
        while (i7 < arrayList2.size()) {
            vVar = (v) arrayList2.get(i7);
            vVar.v(vVar, u.S0);
            if (!vVar.r) {
                vVar.r = true;
                vVar.v(vVar, u.R0);
            }
        }
        vVar2.l(viewGroup, vVar2.f12138g, vVar2.f12139h, vVar2.f12142k, vVar2.f12143l);
        vVar2.A();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        z.f12148c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) z.b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((v) it.next()).z(viewGroup);
            }
        }
        this.f12146a.i(true);
    }
}
