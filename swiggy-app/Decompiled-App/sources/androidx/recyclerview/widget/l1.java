package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f11505a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f11506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f11507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k1 f11510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f11511h;

    public l1(RecyclerView recyclerView) {
        this.f11511h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f11505a = arrayList;
        this.b = null;
        this.f11506c = new ArrayList();
        this.f11507d = Collections.unmodifiableList(arrayList);
        this.f11508e = 2;
        this.f11509f = 2;
    }

    public final void a(w1 w1Var, boolean z) {
        RecyclerView.n(w1Var);
        View view = w1Var.f11577a;
        RecyclerView recyclerView = this.f11511h;
        y1 y1Var = recyclerView.V1;
        if (y1Var != null) {
            x1 x1Var = y1Var.b;
            androidx.core.view.x0.o(view, x1Var != null ? (androidx.core.view.b) x1Var.b.remove(view) : null);
        }
        if (z) {
            ArrayList arrayList = recyclerView.o;
            if (arrayList.size() > 0) {
                androidx.activity.a.z(arrayList.get(0));
                throw null;
            }
            v0 v0Var = recyclerView.f11358m;
            if (v0Var != null) {
                v0Var.u(w1Var);
            }
            if (recyclerView.p1 != null) {
                recyclerView.f11352g.l(w1Var);
            }
        }
        w1Var.s = null;
        w1Var.r = null;
        c().d(w1Var);
    }

    public final int b(int i2) {
        RecyclerView recyclerView = this.f11511h;
        s1 s1Var = recyclerView.p1;
        if (i2 >= 0 && i2 < s1Var.b()) {
            return !s1Var.f11555g ? i2 : recyclerView.f11350e.r(i2, 0);
        }
        StringBuilder sbR = defpackage.w.r(i2, "invalid position ", ". State item count is ");
        sbR.append(s1Var.b());
        sbR.append(recyclerView.F());
        throw new IndexOutOfBoundsException(sbR.toString());
    }

    public final k1 c() {
        if (this.f11510g == null) {
            this.f11510g = new k1();
            e();
        }
        return this.f11510g;
    }

    public final View d(int i2) {
        return l(i2, Long.MAX_VALUE).f11577a;
    }

    public final void e() {
        RecyclerView recyclerView;
        v0 v0Var;
        k1 k1Var = this.f11510g;
        if (k1Var == null || (v0Var = (recyclerView = this.f11511h).f11358m) == null || !recyclerView.s) {
            return;
        }
        k1Var.f11497c.add(v0Var);
    }

    public final void f(v0 v0Var, boolean z) {
        k1 k1Var = this.f11510g;
        if (k1Var != null) {
            SparseArray sparseArray = k1Var.f11496a;
            Set set = k1Var.f11497c;
            set.remove(v0Var);
            if (set.size() != 0 || z) {
                return;
            }
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                ArrayList arrayList = ((j1) sparseArray.get(sparseArray.keyAt(i2))).f11487a;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    androidx.customview.poolingcontainer.a.a(((w1) arrayList.get(i3)).f11577a);
                }
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.f11506c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h(size);
        }
        arrayList.clear();
        if (RecyclerView.l2) {
            androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var = this.f11511h.g1;
            int[] iArr = (int[]) m0Var.f6353d;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            m0Var.f6352c = 0;
        }
    }

    public final void h(int i2) {
        ArrayList arrayList = this.f11506c;
        a((w1) arrayList.get(i2), true);
        arrayList.remove(i2);
    }

    public final void i(View view) {
        w1 w1VarS = RecyclerView.S(view);
        boolean zB = w1VarS.B();
        RecyclerView recyclerView = this.f11511h;
        if (zB) {
            recyclerView.removeDetachedView(view, false);
        }
        if (w1VarS.A()) {
            w1VarS.O();
        } else if (w1VarS.P()) {
            w1VarS.k();
        }
        j(w1VarS);
        if (recyclerView.M == null || w1VarS.y()) {
            return;
        }
        recyclerView.M.e(w1VarS);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x009b A[LOOP:2: B:43:0x008e->B:47:0x009b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x009e A[EDGE_INSN: B:74:0x009e->B:48:0x009e BREAK  A[LOOP:1: B:39:0x0079->B:46:0x0098], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x009e A[EDGE_INSN: B:75:0x009e->B:48:0x009e BREAK  A[LOOP:1: B:39:0x0079->B:46:0x0098, LOOP_LABEL: LOOP:1: B:39:0x0079->B:46:0x0098], SYNTHETIC] */
    public final void j(w1 w1Var) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        RecyclerView recyclerView = this.f11511h;
        androidx.compose.runtime.composer.gapbuffer.changelist.m0 m0Var = recyclerView.g1;
        boolean zA = w1Var.A();
        View view = w1Var.f11577a;
        boolean z2 = false;
        boolean z3 = true;
        if (zA || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(w1Var.A());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.F());
            throw new IllegalArgumentException(sb.toString());
        }
        if (w1Var.B()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(w1Var);
            com.google.gson.internal.c.o(sb2, recyclerView.F());
            return;
        }
        if (w1Var.N()) {
            com.google.gson.internal.c.t("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.F()));
            return;
        }
        boolean zM = w1Var.m();
        v0 v0Var = recyclerView.f11358m;
        if ((v0Var != null && zM && v0Var.r(w1Var)) || w1Var.y()) {
            if (this.f11509f <= 0 || w1Var.u(526)) {
                z = false;
            } else {
                ArrayList arrayList = this.f11506c;
                int size = arrayList.size();
                if (size >= this.f11509f && size > 0) {
                    h(0);
                    size--;
                }
                if (RecyclerView.l2 && size > 0) {
                    int i6 = w1Var.f11578c;
                    if (((int[]) m0Var.f6353d) != null) {
                        int i7 = m0Var.f6352c * 2;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                i2 = size - 1;
                                loop1: while (i2 >= 0) {
                                    i3 = ((w1) arrayList.get(i2)).f11578c;
                                    if (((int[]) m0Var.f6353d) != null) {
                                        break;
                                    }
                                    i4 = m0Var.f6352c * 2;
                                    i5 = 0;
                                    while (true) {
                                        if (i5 < i4) {
                                            break loop1;
                                        } else if (((int[]) m0Var.f6353d)[i5] == i3) {
                                            break;
                                        } else {
                                            i5 += 2;
                                        }
                                    }
                                    i2--;
                                }
                                size = i2 + 1;
                            } else if (((int[]) m0Var.f6353d)[i8] != i6) {
                                i8 += 2;
                            }
                        }
                    } else {
                        i2 = size - 1;
                        loop1: while (i2 >= 0) {
                            i3 = ((w1) arrayList.get(i2)).f11578c;
                            if (((int[]) m0Var.f6353d) != null) {
                                break;
                                break;
                            }
                            i4 = m0Var.f6352c * 2;
                            i5 = 0;
                            while (true) {
                                if (i5 < i4) {
                                    break loop1;
                                    break loop1;
                                } else if (((int[]) m0Var.f6353d)[i5] == i3) {
                                    break;
                                } else {
                                    i5 += 2;
                                }
                            }
                            i2--;
                        }
                        size = i2 + 1;
                    }
                }
                arrayList.add(size, w1Var);
                z = true;
            }
            if (z) {
                z3 = false;
            } else {
                a(w1Var, true);
            }
            z2 = z;
        } else {
            z3 = false;
        }
        recyclerView.f11352g.l(w1Var);
        if (z2 || z3 || !zM) {
            return;
        }
        androidx.customview.poolingcontainer.a.a(view);
        w1Var.s = null;
        w1Var.r = null;
    }

    public final void k(View view) {
        a1 a1Var;
        w1 w1VarS = RecyclerView.S(view);
        boolean zU = w1VarS.u(12);
        RecyclerView recyclerView = this.f11511h;
        if (!zU && w1VarS.C() && (a1Var = recyclerView.M) != null && !a1Var.b(w1VarS, w1VarS.t())) {
            if (this.b == null) {
                this.b = new ArrayList();
            }
            w1VarS.L(this, true);
            this.b.add(w1VarS);
            return;
        }
        if (w1VarS.x() && !w1VarS.z() && !recyclerView.f11358m.b) {
            com.google.gson.internal.c.t("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.F()));
        } else {
            w1VarS.L(this, false);
            this.f11505a.add(w1VarS);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:124:0x0203  */
    /* JADX WARN: Code duplicated, block: B:127:0x0221  */
    /* JADX WARN: Code duplicated, block: B:130:0x022c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0234  */
    /* JADX WARN: Code duplicated, block: B:134:0x023e  */
    /* JADX WARN: Code duplicated, block: B:136:0x024c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0258  */
    /* JADX WARN: Code duplicated, block: B:154:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:165:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:167:0x02db  */
    /* JADX WARN: Code duplicated, block: B:169:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:180:0x0309  */
    /* JADX WARN: Code duplicated, block: B:182:0x030d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:192:0x033b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0367  */
    /* JADX WARN: Code duplicated, block: B:205:0x0383  */
    /* JADX WARN: Code duplicated, block: B:211:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:213:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:222:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:224:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:230:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:231:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:233:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:235:0x0400  */
    /* JADX WARN: Code duplicated, block: B:239:0x041c  */
    /* JADX WARN: Code duplicated, block: B:241:0x0427  */
    /* JADX WARN: Code duplicated, block: B:246:0x0445  */
    /* JADX WARN: Code duplicated, block: B:249:0x0452  */
    /* JADX WARN: Code duplicated, block: B:252:0x045a  */
    /* JADX WARN: Code duplicated, block: B:254:0x045d  */
    /* JADX WARN: Code duplicated, block: B:256:0x0466  */
    /* JADX WARN: Code duplicated, block: B:260:0x046e  */
    /* JADX WARN: Code duplicated, block: B:262:0x0472  */
    /* JADX WARN: Code duplicated, block: B:264:0x0478  */
    /* JADX WARN: Code duplicated, block: B:265:0x047a  */
    /* JADX WARN: Code duplicated, block: B:267:0x047e  */
    /* JADX WARN: Code duplicated, block: B:268:0x0483  */
    /* JADX WARN: Code duplicated, block: B:270:0x048b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:273:0x0496  */
    /* JADX WARN: Code duplicated, block: B:276:0x049b  */
    /* JADX WARN: Code duplicated, block: B:280:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:281:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:283:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:284:0x04be  */
    /* JADX WARN: Code duplicated, block: B:287:0x04c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:289:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:300:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x007e A[EDGE_INSN: B:35:0x007e->B:36:0x007f BREAK  A[LOOP:0: B:14:0x0024->B:20:0x003e]] */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x0109  */
    /* JADX WARN: Code duplicated, block: B:72:0x010f  */
    /* JADX WARN: Code duplicated, block: B:77:0x012f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0138 A[EDGE_INSN: B:80:0x0138->B:98:0x019d BREAK  A[LOOP:1: B:43:0x0090->B:55:0x00bc]] */
    /* JADX WARN: Code duplicated, block: B:81:0x0147  */
    /* JADX WARN: Code duplicated, block: B:83:0x0159  */
    /* JADX WARN: Code duplicated, block: B:85:0x016e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0175  */
    /* JADX WARN: Code duplicated, block: B:89:0x017c  */
    /* JADX WARN: Code duplicated, block: B:99:0x019f  */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x0159, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v56 */
    public final w1 l(int i2, long j2) {
        w1 w1VarD;
        int i3;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i4;
        long j3;
        long j4;
        View view;
        boolean z;
        int iR;
        int iR2;
        v0 v0Var;
        boolean z2;
        long nanoTime;
        long j5;
        AccessibilityManager accessibilityManager;
        boolean z3;
        boolean z4;
        boolean z5;
        y1 y1Var;
        x1 x1Var;
        View.AccessibilityDelegate accessibilityDelegateE;
        androidx.core.view.b bVar;
        ViewGroup.LayoutParams layoutParams;
        long j6;
        ViewGroup.LayoutParams layoutParams2;
        e1 e1Var;
        boolean z6;
        int iR3;
        int iG;
        v0 v0Var2;
        long nanoTime2;
        long j7;
        RecyclerView recyclerViewK;
        long j8;
        int i5;
        w1 w1VarB;
        long jF;
        int size;
        int size2;
        w1 w1Var;
        long jQ;
        int size3;
        int i6;
        ArrayList arrayList3;
        int size4;
        int i7;
        View view2;
        int size5;
        int i8;
        w1 w1Var2;
        w1 w1VarS;
        androidx.work.impl.model.z zVar;
        f fVar;
        int iIndexOfChild;
        f fVar2;
        int iIndexOfChild2;
        int iB;
        w1 w1VarS2;
        int i9;
        ?? r7;
        w1 w1Var3;
        int size6;
        int iR4;
        RecyclerView recyclerView = this.f11511h;
        s1 s1Var = recyclerView.p1;
        if (i2 < 0 || i2 >= s1Var.b()) {
            StringBuilder sbU = defpackage.w.u("Invalid item position ", "(", i2, i2, "). Item count:");
            sbU.append(s1Var.b());
            sbU.append(recyclerView.F());
            throw new IndexOutOfBoundsException(sbU.toString());
        }
        if (s1Var.f11555g) {
            ArrayList arrayList4 = this.b;
            if (arrayList4 != null && (size6 = arrayList4.size()) != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= size6) {
                        if (recyclerView.f11358m.b && (iR4 = recyclerView.f11350e.r(i2, 0)) > 0 && iR4 < recyclerView.f11358m.e()) {
                            long jF2 = recyclerView.f11358m.f(iR4);
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size6) {
                                    w1VarD = null;
                                    break;
                                }
                                w1 w1Var4 = (w1) this.b.get(i11);
                                if (!w1Var4.P() && w1Var4.q() == jF2) {
                                    w1Var4.h(32);
                                    w1VarD = w1Var4;
                                    break;
                                }
                                i11++;
                            }
                        } else {
                            w1VarD = null;
                            break;
                        }
                    } else {
                        w1VarD = (w1) this.b.get(i10);
                        if (!w1VarD.P() && w1VarD.s() == i2) {
                            w1VarD.h(32);
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                w1VarD = null;
                break;
            }
            if (w1VarD != null) {
                i3 = 1;
            }
            arrayList = this.f11505a;
            arrayList2 = this.f11506c;
            if (w1VarD == null) {
                size3 = arrayList.size();
                i6 = 0;
                while (true) {
                    if (i6 < size3) {
                        arrayList3 = (ArrayList) recyclerView.f11351f.f12686d;
                        size4 = arrayList3.size();
                        i7 = 0;
                        while (true) {
                            if (i7 < size4) {
                                i4 = 1;
                                view2 = null;
                                break;
                            }
                            view2 = (View) arrayList3.get(i7);
                            w1VarS2 = RecyclerView.S(view2);
                            i4 = 1;
                            if (w1VarS2.s() != i2 && !w1VarS2.x() && !w1VarS2.z()) {
                                break;
                            }
                            i7++;
                        }
                        if (view2 != null) {
                            size5 = arrayList2.size();
                            i8 = 0;
                            while (true) {
                                if (i8 < size5) {
                                    w1VarD = null;
                                    break;
                                }
                                w1Var2 = (w1) arrayList2.get(i8);
                                if (w1Var2.x() && w1Var2.s() == i2 && !w1Var2.v()) {
                                    arrayList2.remove(i8);
                                    w1VarD = w1Var2;
                                    break;
                                }
                                i8++;
                            }
                        } else {
                            w1VarS = RecyclerView.S(view2);
                            zVar = recyclerView.f11351f;
                            fVar = (f) zVar.f12685c;
                            iIndexOfChild = ((t0) zVar.b).f11563a.indexOfChild(view2);
                            if (iIndexOfChild >= 0) {
                                com.facebook.appevents.h.g(view2, "view is not a child, cannot hide ");
                                return null;
                            }
                            if (fVar.d(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                            }
                            fVar.a(iIndexOfChild);
                            zVar.V(view2);
                            androidx.work.impl.model.z zVar2 = recyclerView.f11351f;
                            fVar2 = (f) zVar2.f12685c;
                            iIndexOfChild2 = ((t0) zVar2.b).f11563a.indexOfChild(view2);
                            if (iIndexOfChild2 == -1 && !fVar2.d(iIndexOfChild2)) {
                                iB = iIndexOfChild2 - fVar2.b(iIndexOfChild2);
                            } else {
                                iB = -1;
                            }
                            if (iB != -1) {
                                StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                                sb.append(w1VarS);
                                androidx.core.view.d2.l(sb, recyclerView.F());
                                return null;
                            }
                            recyclerView.f11351f.f(iB);
                            k(view2);
                            w1VarS.h(8224);
                            w1VarD = w1VarS;
                            break;
                        }
                    } else {
                        w1Var3 = (w1) arrayList.get(i6);
                        if (w1Var3.P() && w1Var3.s() == i2 && !w1Var3.x() && (s1Var.f11555g || !w1Var3.z())) {
                            w1Var3.h(32);
                            w1VarD = w1Var3;
                            i4 = 1;
                            break;
                        }
                        i6++;
                    }
                }
                if (w1VarD != null) {
                    if (!w1VarD.z()) {
                        r7 = s1Var.f11555g;
                    } else {
                        i9 = w1VarD.f11578c;
                        if (i9 >= 0 || i9 >= recyclerView.f11358m.e()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + w1VarD + recyclerView.F());
                        }
                        r7 = ((s1Var.f11555g || recyclerView.f11358m.g(w1VarD.f11578c) == w1VarD.r()) && (!recyclerView.f11358m.b || w1VarD.q() == recyclerView.f11358m.f(w1VarD.f11578c))) ? i4 : 0;
                    }
                    if (r7 == 0) {
                        w1VarD.h(4);
                        if (w1VarD.A()) {
                            recyclerView.removeDetachedView(w1VarD.f11577a, false);
                            w1VarD.O();
                        } else if (w1VarD.P()) {
                            w1VarD.k();
                        }
                        j(w1VarD);
                        w1VarD = null;
                    } else {
                        i3 = i4;
                    }
                }
            } else {
                i4 = 1;
            }
            if (w1VarD == null) {
                iR3 = recyclerView.f11350e.r(i2, 0);
                if (iR3 >= 0) {
                    j3 = 3;
                    if (iR3 < recyclerView.f11358m.e()) {
                        iG = recyclerView.f11358m.g(iR3);
                        v0Var2 = recyclerView.f11358m;
                        j4 = 4;
                        if (v0Var2.b) {
                            jF = v0Var2.f(iR3);
                            size = arrayList.size() - 1;
                            while (true) {
                                if (size >= 0) {
                                    size2 = arrayList2.size() - 1;
                                    while (true) {
                                        if (size2 >= 0) {
                                            w1Var = (w1) arrayList2.get(size2);
                                            if (w1Var.q() == jF || w1Var.v()) {
                                                size2--;
                                            } else {
                                                if (iG == w1Var.r()) {
                                                    arrayList2.remove(size2);
                                                    w1VarD = w1Var;
                                                    break;
                                                }
                                                h(size2);
                                            }
                                        }
                                        w1VarD = null;
                                        break;
                                    }
                                }
                                w1 w1Var5 = (w1) arrayList.get(size);
                                jQ = w1Var5.q();
                                View view3 = w1Var5.f11577a;
                                if (jQ != jF && !w1Var5.P()) {
                                    if (iG == w1Var5.r()) {
                                        w1Var5.h(32);
                                        if (w1Var5.z() && !s1Var.f11555g) {
                                            w1Var5.J(2, 14);
                                        }
                                        w1VarD = w1Var5;
                                        break;
                                    }
                                    arrayList.remove(size);
                                    recyclerView.removeDetachedView(view3, false);
                                    w1 w1VarS3 = RecyclerView.S(view3);
                                    w1VarS3.n = null;
                                    w1VarS3.o = false;
                                    w1VarS3.k();
                                    j(w1VarS3);
                                }
                                size--;
                            }
                            if (w1VarD != null) {
                                w1VarD.f11578c = iR3;
                                i3 = i4;
                            }
                        }
                        if (w1VarD == null) {
                            w1VarB = c().b(iG);
                            if (w1VarB != null) {
                                w1VarB.H();
                                int[] iArr = RecyclerView.h2;
                            }
                            w1VarD = w1VarB;
                        }
                        if (w1VarD == null) {
                            long nanoTime3 = recyclerView.getNanoTime();
                            if (j2 != Long.MAX_VALUE) {
                                j8 = this.f11510g.c(iG).f11488c;
                                if (j8 != 0 || j8 + nanoTime3 < j2) {
                                    i5 = i4;
                                } else {
                                    i5 = 0;
                                }
                                if (i5 == 0) {
                                    return null;
                                }
                            }
                            w1VarD = recyclerView.f11358m.d(iG, recyclerView);
                            if (RecyclerView.l2 && (recyclerViewK = RecyclerView.K(w1VarD.f11577a)) != null) {
                                w1VarD.b = new WeakReference(recyclerViewK);
                            }
                            nanoTime2 = recyclerView.getNanoTime() - nanoTime3;
                            j1 j1VarC = this.f11510g.c(iG);
                            j7 = j1VarC.f11488c;
                            if (j7 != 0) {
                                nanoTime2 = (nanoTime2 / 4) + ((j7 / 4) * 3);
                            }
                            j1VarC.f11488c = nanoTime2;
                        }
                    }
                }
                StringBuilder sbU2 = defpackage.w.u("Inconsistency detected. Invalid item position ", "(offset:", i2, iR3, ").state:");
                sbU2.append(s1Var.b());
                sbU2.append(recyclerView.F());
                throw new IndexOutOfBoundsException(sbU2.toString());
            }
            j3 = 3;
            j4 = 4;
            view = w1VarD.f11577a;
            if (i3 != 0 && !s1Var.f11555g && w1VarD.u(8192)) {
                w1VarD.J(0, 8192);
                if (s1Var.f11558j) {
                    a1.a(w1VarD);
                    a1 a1Var = recyclerView.M;
                    w1VarD.t();
                    a1Var.getClass();
                    androidx.compose.material.f1 f1Var = new androidx.compose.material.f1(i4);
                    f1Var.b(w1VarD);
                    recyclerView.i0(w1VarD, f1Var);
                }
            }
            if (s1Var.f11555g || !w1VarD.w()) {
                if (w1VarD.w() || w1VarD.D() || w1VarD.x()) {
                    z = false;
                    iR = recyclerView.f11350e.r(i2, 0);
                    w1VarD.s = null;
                    w1VarD.r = recyclerView;
                    iR2 = w1VarD.r();
                    long nanoTime4 = recyclerView.getNanoTime();
                    if (j2 != Long.MAX_VALUE) {
                        j6 = this.f11510g.c(iR2).f11489d;
                        if (j6 == 0 && j6 + nanoTime4 >= j2) {
                            z5 = false;
                        }
                        layoutParams2 = view.getLayoutParams();
                        if (layoutParams2 == null) {
                            e1Var = (e1) recyclerView.generateDefaultLayoutParams();
                            view.setLayoutParams(e1Var);
                        } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                            e1Var = (e1) layoutParams2;
                        } else {
                            e1Var = (e1) recyclerView.generateLayoutParams(layoutParams2);
                            view.setLayoutParams(e1Var);
                        }
                        e1Var.f11439a = w1VarD;
                        if (i3 == 0 && z5) {
                            z6 = z4;
                        } else {
                            z6 = z;
                        }
                        e1Var.f11441d = z6;
                        return w1VarD;
                    }
                    v0Var = recyclerView.f11358m;
                    v0Var.getClass();
                    if (w1VarD.s == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        w1VarD.f11578c = iR;
                        if (v0Var.b) {
                            w1VarD.f11580e = v0Var.f(iR);
                        }
                        w1VarD.J(1, 519);
                        androidx.core.os.l.a("RV OnBindView");
                    }
                    w1VarD.s = v0Var;
                    v0Var.o(w1VarD, iR, w1VarD.t());
                    if (z2) {
                        w1VarD.j();
                        layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof e1) {
                            ((e1) layoutParams).f11440c = true;
                        }
                        androidx.core.os.l.b();
                    }
                    nanoTime = recyclerView.getNanoTime() - nanoTime4;
                    j1 j1VarC2 = this.f11510g.c(w1VarD.r());
                    j5 = j1VarC2.f11489d;
                    if (j5 != 0) {
                        nanoTime = (nanoTime / j4) + ((j5 / j4) * j3);
                    }
                    j1VarC2.f11489d = nanoTime;
                    accessibilityManager = recyclerView.B;
                    if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                        z4 = true;
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        y1Var = recyclerView.V1;
                        if (y1Var != null) {
                            x1Var = y1Var.b;
                            if (x1Var != null) {
                                accessibilityDelegateE = androidx.core.view.x0.e(view);
                                if (accessibilityDelegateE == null) {
                                    bVar = null;
                                } else if (accessibilityDelegateE instanceof androidx.core.view.a) {
                                    bVar = ((androidx.core.view.a) accessibilityDelegateE).f9864a;
                                } else {
                                    bVar = new androidx.core.view.b(accessibilityDelegateE);
                                }
                                if (bVar != null && bVar != x1Var) {
                                    x1Var.b.put(view, bVar);
                                }
                            }
                            androidx.core.view.x0.o(view, x1Var);
                        }
                    } else {
                        z4 = true;
                    }
                    if (s1Var.f11555g) {
                        w1VarD.f11582g = i2;
                    }
                    z5 = z4;
                    layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 == null) {
                        e1Var = (e1) recyclerView.generateDefaultLayoutParams();
                        view.setLayoutParams(e1Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                        e1Var = (e1) recyclerView.generateLayoutParams(layoutParams2);
                        view.setLayoutParams(e1Var);
                    } else {
                        e1Var = (e1) layoutParams2;
                    }
                    e1Var.f11439a = w1VarD;
                    if (i3 == 0) {
                        z6 = z;
                    } else {
                        z6 = z;
                    }
                    e1Var.f11441d = z6;
                    return w1VarD;
                }
                z4 = true;
                layoutParams2 = view.getLayoutParams();
                if (layoutParams2 == null) {
                    e1Var = (e1) recyclerView.generateDefaultLayoutParams();
                    view.setLayoutParams(e1Var);
                } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                    e1Var = (e1) recyclerView.generateLayoutParams(layoutParams2);
                    view.setLayoutParams(e1Var);
                } else {
                    e1Var = (e1) layoutParams2;
                }
                e1Var.f11439a = w1VarD;
                if (i3 == 0) {
                    z6 = z;
                } else {
                    z6 = z;
                }
                e1Var.f11441d = z6;
                return w1VarD;
            }
            w1VarD.f11582g = i2;
            z5 = false;
            z = false;
            z4 = true;
            layoutParams2 = view.getLayoutParams();
            if (layoutParams2 == null) {
                e1Var = (e1) recyclerView.generateDefaultLayoutParams();
                view.setLayoutParams(e1Var);
            } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                e1Var = (e1) recyclerView.generateLayoutParams(layoutParams2);
                view.setLayoutParams(e1Var);
            } else {
                e1Var = (e1) layoutParams2;
            }
            e1Var.f11439a = w1VarD;
            if (i3 == 0) {
                z6 = z;
            } else {
                z6 = z;
            }
            e1Var.f11441d = z6;
            return w1VarD;
        }
        w1VarD = null;
        i3 = 0;
        arrayList = this.f11505a;
        arrayList2 = this.f11506c;
        if (w1VarD == null) {
            size3 = arrayList.size();
            i6 = 0;
            while (true) {
                if (i6 < size3) {
                    arrayList3 = (ArrayList) recyclerView.f11351f.f12686d;
                    size4 = arrayList3.size();
                    i7 = 0;
                    while (true) {
                        if (i7 < size4) {
                            i4 = 1;
                            view2 = null;
                            break;
                        }
                        view2 = (View) arrayList3.get(i7);
                        w1VarS2 = RecyclerView.S(view2);
                        i4 = 1;
                        if (w1VarS2.s() != i2) {
                        }
                        i7++;
                    }
                    if (view2 != null) {
                        size5 = arrayList2.size();
                        i8 = 0;
                        while (true) {
                            if (i8 < size5) {
                                w1VarD = null;
                                break;
                            }
                            w1Var2 = (w1) arrayList2.get(i8);
                            if (w1Var2.x()) {
                            }
                            i8++;
                        }
                    } else {
                        w1VarS = RecyclerView.S(view2);
                        zVar = recyclerView.f11351f;
                        fVar = (f) zVar.f12685c;
                        iIndexOfChild = ((t0) zVar.b).f11563a.indexOfChild(view2);
                        if (iIndexOfChild >= 0) {
                            com.facebook.appevents.h.g(view2, "view is not a child, cannot hide ");
                            return null;
                        }
                        if (fVar.d(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                        }
                        fVar.a(iIndexOfChild);
                        zVar.V(view2);
                        androidx.work.impl.model.z zVar3 = recyclerView.f11351f;
                        fVar2 = (f) zVar3.f12685c;
                        iIndexOfChild2 = ((t0) zVar3.b).f11563a.indexOfChild(view2);
                        if (iIndexOfChild2 == -1) {
                            iB = -1;
                        } else {
                            iB = iIndexOfChild2 - fVar2.b(iIndexOfChild2);
                        }
                        if (iB != -1) {
                            StringBuilder sb2 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb2.append(w1VarS);
                            androidx.core.view.d2.l(sb2, recyclerView.F());
                            return null;
                        }
                        recyclerView.f11351f.f(iB);
                        k(view2);
                        w1VarS.h(8224);
                        w1VarD = w1VarS;
                        break;
                    }
                } else {
                    w1Var3 = (w1) arrayList.get(i6);
                    if (w1Var3.P()) {
                    }
                    i6++;
                }
            }
            if (w1VarD != null) {
                if (!w1VarD.z()) {
                    i9 = w1VarD.f11578c;
                    if (i9 >= 0) {
                    }
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + w1VarD + recyclerView.F());
                }
                r7 = s1Var.f11555g;
                if (r7 == 0) {
                    w1VarD.h(4);
                    if (w1VarD.A()) {
                        recyclerView.removeDetachedView(w1VarD.f11577a, false);
                        w1VarD.O();
                    } else if (w1VarD.P()) {
                        w1VarD.k();
                    }
                    j(w1VarD);
                    w1VarD = null;
                } else {
                    i3 = i4;
                }
            }
        } else {
            i4 = 1;
        }
        if (w1VarD == null) {
            iR3 = recyclerView.f11350e.r(i2, 0);
            if (iR3 >= 0) {
                j3 = 3;
                if (iR3 < recyclerView.f11358m.e()) {
                    iG = recyclerView.f11358m.g(iR3);
                    v0Var2 = recyclerView.f11358m;
                    j4 = 4;
                    if (v0Var2.b) {
                        jF = v0Var2.f(iR3);
                        size = arrayList.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                size2 = arrayList2.size() - 1;
                                while (true) {
                                    if (size2 >= 0) {
                                        w1Var = (w1) arrayList2.get(size2);
                                        if (w1Var.q() == jF) {
                                        }
                                        size2--;
                                    }
                                    w1VarD = null;
                                    break;
                                }
                            }
                            w1 w1Var6 = (w1) arrayList.get(size);
                            jQ = w1Var6.q();
                            View view4 = w1Var6.f11577a;
                            if (jQ != jF) {
                            }
                            size--;
                        }
                        if (w1VarD != null) {
                            w1VarD.f11578c = iR3;
                            i3 = i4;
                        }
                    }
                    if (w1VarD == null) {
                        w1VarB = c().b(iG);
                        if (w1VarB != null) {
                            w1VarB.H();
                            int[] iArr2 = RecyclerView.h2;
                        }
                        w1VarD = w1VarB;
                    }
                    if (w1VarD == null) {
                        long nanoTime5 = recyclerView.getNanoTime();
                        if (j2 != Long.MAX_VALUE) {
                            j8 = this.f11510g.c(iG).f11488c;
                            if (j8 != 0) {
                                i5 = i4;
                            } else {
                                i5 = i4;
                            }
                            if (i5 == 0) {
                                return null;
                            }
                        }
                        w1VarD = recyclerView.f11358m.d(iG, recyclerView);
                        if (RecyclerView.l2) {
                            w1VarD.b = new WeakReference(recyclerViewK);
                        }
                        nanoTime2 = recyclerView.getNanoTime() - nanoTime5;
                        j1 j1VarC3 = this.f11510g.c(iG);
                        j7 = j1VarC3.f11488c;
                        if (j7 != 0) {
                            nanoTime2 = (nanoTime2 / 4) + ((j7 / 4) * 3);
                        }
                        j1VarC3.f11488c = nanoTime2;
                    }
                }
            }
            StringBuilder sbU3 = defpackage.w.u("Inconsistency detected. Invalid item position ", "(offset:", i2, iR3, ").state:");
            sbU3.append(s1Var.b());
            sbU3.append(recyclerView.F());
            throw new IndexOutOfBoundsException(sbU3.toString());
        }
        j3 = 3;
        j4 = 4;
        view = w1VarD.f11577a;
        if (i3 != 0) {
            w1VarD.J(0, 8192);
            if (s1Var.f11558j) {
                a1.a(w1VarD);
                a1 a1Var2 = recyclerView.M;
                w1VarD.t();
                a1Var2.getClass();
                androidx.compose.material.f1 f1Var2 = new androidx.compose.material.f1(i4);
                f1Var2.b(w1VarD);
                recyclerView.i0(w1VarD, f1Var2);
            }
        }
        if (s1Var.f11555g) {
            if (w1VarD.w()) {
            }
            z = false;
            iR = recyclerView.f11350e.r(i2, 0);
            w1VarD.s = null;
            w1VarD.r = recyclerView;
            iR2 = w1VarD.r();
            long nanoTime6 = recyclerView.getNanoTime();
            if (j2 != Long.MAX_VALUE) {
                j6 = this.f11510g.c(iR2).f11489d;
                if (j6 == 0) {
                }
            }
            v0Var = recyclerView.f11358m;
            v0Var.getClass();
            if (w1VarD.s == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                w1VarD.f11578c = iR;
                if (v0Var.b) {
                    w1VarD.f11580e = v0Var.f(iR);
                }
                w1VarD.J(1, 519);
                androidx.core.os.l.a("RV OnBindView");
            }
            w1VarD.s = v0Var;
            v0Var.o(w1VarD, iR, w1VarD.t());
            if (z2) {
                w1VarD.j();
                layoutParams = view.getLayoutParams();
                if (layoutParams instanceof e1) {
                    ((e1) layoutParams).f11440c = true;
                }
                androidx.core.os.l.b();
            }
            nanoTime = recyclerView.getNanoTime() - nanoTime6;
            j1 j1VarC4 = this.f11510g.c(w1VarD.r());
            j5 = j1VarC4.f11489d;
            if (j5 != 0) {
                nanoTime = (nanoTime / j4) + ((j5 / j4) * j3);
            }
            j1VarC4.f11489d = nanoTime;
            accessibilityManager = recyclerView.B;
            if (accessibilityManager == null) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (z3) {
                WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
                z4 = true;
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
                y1Var = recyclerView.V1;
                if (y1Var != null) {
                    x1Var = y1Var.b;
                    if (x1Var != null) {
                        accessibilityDelegateE = androidx.core.view.x0.e(view);
                        if (accessibilityDelegateE == null) {
                            bVar = null;
                        } else if (accessibilityDelegateE instanceof androidx.core.view.a) {
                            bVar = ((androidx.core.view.a) accessibilityDelegateE).f9864a;
                        } else {
                            bVar = new androidx.core.view.b(accessibilityDelegateE);
                        }
                        if (bVar != null) {
                            x1Var.b.put(view, bVar);
                        }
                    }
                    androidx.core.view.x0.o(view, x1Var);
                }
            } else {
                z4 = true;
            }
            if (s1Var.f11555g) {
                w1VarD.f11582g = i2;
            }
            z5 = z4;
        } else {
            if (w1VarD.w()) {
            }
            z = false;
            iR = recyclerView.f11350e.r(i2, 0);
            w1VarD.s = null;
            w1VarD.r = recyclerView;
            iR2 = w1VarD.r();
            long nanoTime7 = recyclerView.getNanoTime();
            if (j2 != Long.MAX_VALUE) {
                j6 = this.f11510g.c(iR2).f11489d;
                if (j6 == 0) {
                }
            }
            v0Var = recyclerView.f11358m;
            v0Var.getClass();
            if (w1VarD.s == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                w1VarD.f11578c = iR;
                if (v0Var.b) {
                    w1VarD.f11580e = v0Var.f(iR);
                }
                w1VarD.J(1, 519);
                androidx.core.os.l.a("RV OnBindView");
            }
            w1VarD.s = v0Var;
            v0Var.o(w1VarD, iR, w1VarD.t());
            if (z2) {
                w1VarD.j();
                layoutParams = view.getLayoutParams();
                if (layoutParams instanceof e1) {
                    ((e1) layoutParams).f11440c = true;
                }
                androidx.core.os.l.b();
            }
            nanoTime = recyclerView.getNanoTime() - nanoTime7;
            j1 j1VarC5 = this.f11510g.c(w1VarD.r());
            j5 = j1VarC5.f11489d;
            if (j5 != 0) {
                nanoTime = (nanoTime / j4) + ((j5 / j4) * j3);
            }
            j1VarC5.f11489d = nanoTime;
            accessibilityManager = recyclerView.B;
            if (accessibilityManager == null) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (z3) {
                WeakHashMap weakHashMap3 = androidx.core.view.x0.f10008a;
                z4 = true;
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
                y1Var = recyclerView.V1;
                if (y1Var != null) {
                    x1Var = y1Var.b;
                    if (x1Var != null) {
                        accessibilityDelegateE = androidx.core.view.x0.e(view);
                        if (accessibilityDelegateE == null) {
                            bVar = null;
                        } else if (accessibilityDelegateE instanceof androidx.core.view.a) {
                            bVar = ((androidx.core.view.a) accessibilityDelegateE).f9864a;
                        } else {
                            bVar = new androidx.core.view.b(accessibilityDelegateE);
                        }
                        if (bVar != null) {
                            x1Var.b.put(view, bVar);
                        }
                    }
                    androidx.core.view.x0.o(view, x1Var);
                }
            } else {
                z4 = true;
            }
            if (s1Var.f11555g) {
                w1VarD.f11582g = i2;
            }
            z5 = z4;
        }
        layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            e1Var = (e1) recyclerView.generateDefaultLayoutParams();
            view.setLayoutParams(e1Var);
        } else if (recyclerView.checkLayoutParams(layoutParams2)) {
            e1Var = (e1) recyclerView.generateLayoutParams(layoutParams2);
            view.setLayoutParams(e1Var);
        } else {
            e1Var = (e1) layoutParams2;
        }
        e1Var.f11439a = w1VarD;
        if (i3 == 0) {
            z6 = z;
        } else {
            z6 = z;
        }
        e1Var.f11441d = z6;
        return w1VarD;
    }

    public final void m(w1 w1Var) {
        if (w1Var.o) {
            this.b.remove(w1Var);
        } else {
            this.f11505a.remove(w1Var);
        }
        w1Var.n = null;
        w1Var.o = false;
        w1Var.k();
    }

    public final void n() {
        d1 d1Var = this.f11511h.n;
        this.f11509f = this.f11508e + (d1Var != null ? d1Var.f11427j : 0);
        ArrayList arrayList = this.f11506c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f11509f; size--) {
            h(size);
        }
    }
}
