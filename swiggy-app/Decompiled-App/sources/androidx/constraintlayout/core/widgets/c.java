package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable$Type;
import androidx.constraintlayout.core.widgets.analyzer.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f9166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConstraintAnchor$Type f9167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f9168f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.constraintlayout.core.g f9171i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f9164a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9169g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9170h = Integer.MIN_VALUE;

    public c(e eVar, ConstraintAnchor$Type constraintAnchor$Type) {
        this.f9166d = eVar;
        this.f9167e = constraintAnchor$Type;
    }

    public final void a(c cVar, int i2) {
        b(cVar, i2, Integer.MIN_VALUE, false);
    }

    public final boolean b(c cVar, int i2, int i3, boolean z) {
        if (cVar == null) {
            j();
            return true;
        }
        if (!z && !i(cVar)) {
            return false;
        }
        this.f9168f = cVar;
        if (cVar.f9164a == null) {
            cVar.f9164a = new HashSet();
        }
        HashSet hashSet = this.f9168f.f9164a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f9169g = i2;
        this.f9170h = i3;
        return true;
    }

    public final void c(int i2, q qVar, ArrayList arrayList) {
        HashSet hashSet = this.f9164a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.n(((c) it.next()).f9166d, i2, arrayList, qVar);
            }
        }
    }

    public final int d() {
        if (this.f9165c) {
            return this.b;
        }
        return 0;
    }

    public final int e() {
        c cVar;
        if (this.f9166d.i0 == 8) {
            return 0;
        }
        int i2 = this.f9170h;
        return (i2 == Integer.MIN_VALUE || (cVar = this.f9168f) == null || cVar.f9166d.i0 != 8) ? this.f9169g : i2;
    }

    public final c f() {
        ConstraintAnchor$Type constraintAnchor$Type = this.f9167e;
        int iOrdinal = constraintAnchor$Type.ordinal();
        e eVar = this.f9166d;
        switch (iOrdinal) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return eVar.L;
            case 2:
                return eVar.M;
            case 3:
                return eVar.J;
            case 4:
                return eVar.K;
            default:
                kotlinx.io.a.d(constraintAnchor$Type.name());
                return null;
        }
    }

    public final boolean g() {
        HashSet hashSet = this.f9164a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f9168f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x0070 A[RETURN] */
    public final boolean i(c cVar) {
        if (cVar != null) {
            e eVar = cVar.f9166d;
            ConstraintAnchor$Type constraintAnchor$Type = cVar.f9167e;
            ConstraintAnchor$Type constraintAnchor$Type2 = this.f9167e;
            if (constraintAnchor$Type != constraintAnchor$Type2) {
                switch (constraintAnchor$Type2) {
                    case NONE:
                    case CENTER_X:
                    case CENTER_Y:
                        break;
                    case LEFT:
                    case RIGHT:
                        boolean z = constraintAnchor$Type == ConstraintAnchor$Type.LEFT || constraintAnchor$Type == ConstraintAnchor$Type.RIGHT;
                        if (!(eVar instanceof j)) {
                            return z;
                        }
                        if (z || constraintAnchor$Type == ConstraintAnchor$Type.CENTER_X) {
                            return true;
                        }
                        break;
                    case TOP:
                    case BOTTOM:
                        boolean z2 = constraintAnchor$Type == ConstraintAnchor$Type.TOP || constraintAnchor$Type == ConstraintAnchor$Type.BOTTOM;
                        if (!(eVar instanceof j)) {
                            return z2;
                        }
                        if (z2 || constraintAnchor$Type == ConstraintAnchor$Type.CENTER_Y) {
                            return true;
                        }
                        break;
                    case BASELINE:
                        if (constraintAnchor$Type != ConstraintAnchor$Type.LEFT && constraintAnchor$Type != ConstraintAnchor$Type.RIGHT) {
                            return true;
                        }
                        break;
                    case CENTER:
                        if (constraintAnchor$Type != ConstraintAnchor$Type.BASELINE && constraintAnchor$Type != ConstraintAnchor$Type.CENTER_X && constraintAnchor$Type != ConstraintAnchor$Type.CENTER_Y) {
                            return true;
                        }
                        break;
                    default:
                        kotlinx.io.a.d(constraintAnchor$Type2.name());
                        return false;
                }
            } else if (constraintAnchor$Type2 != ConstraintAnchor$Type.BASELINE || (eVar.F && this.f9166d.F)) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        HashSet hashSet;
        c cVar = this.f9168f;
        if (cVar != null && (hashSet = cVar.f9164a) != null) {
            hashSet.remove(this);
            if (this.f9168f.f9164a.size() == 0) {
                this.f9168f.f9164a = null;
            }
        }
        this.f9164a = null;
        this.f9168f = null;
        this.f9169g = 0;
        this.f9170h = Integer.MIN_VALUE;
        this.f9165c = false;
        this.b = 0;
    }

    public final void k() {
        androidx.constraintlayout.core.g gVar = this.f9171i;
        if (gVar == null) {
            this.f9171i = new androidx.constraintlayout.core.g(SolverVariable$Type.UNRESTRICTED);
        } else {
            gVar.c();
        }
    }

    public final void l(int i2) {
        this.b = i2;
        this.f9165c = true;
    }

    public final String toString() {
        return this.f9166d.k0 + ":" + this.f9167e.toString();
    }
}
