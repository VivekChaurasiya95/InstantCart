package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class w1 {
    public static final List t = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f11577a;
    public WeakReference b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11585j;
    public RecyclerView r;
    public v0 s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11578c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11579d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11580e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11581f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11582g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w1 f11583h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w1 f11584i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f11586k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f11587l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11588m = 0;
    public l1 n = null;
    public boolean o = false;
    public int p = 0;
    public int q = -1;

    public w1(View view) {
        if (view != null) {
            this.f11577a = view;
        } else {
            com.google.gson.internal.c.t("itemView may not be null");
            throw null;
        }
    }

    public final boolean A() {
        return this.n != null;
    }

    public final boolean B() {
        return (this.f11585j & 256) != 0;
    }

    public final boolean C() {
        return (this.f11585j & 2) != 0;
    }

    public final boolean D() {
        return (this.f11585j & 2) != 0;
    }

    public final void E(int i2, boolean z) {
        if (this.f11579d == -1) {
            this.f11579d = this.f11578c;
        }
        if (this.f11582g == -1) {
            this.f11582g = this.f11578c;
        }
        if (z) {
            this.f11582g += i2;
        }
        this.f11578c += i2;
        View view = this.f11577a;
        if (view.getLayoutParams() != null) {
            ((e1) view.getLayoutParams()).f11440c = true;
        }
    }

    public final void F(RecyclerView recyclerView) {
        int i2 = this.q;
        View view = this.f11577a;
        if (i2 != -1) {
            this.p = i2;
        } else {
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            this.p = view.getImportantForAccessibility();
        }
        if (recyclerView.Y()) {
            this.q = 4;
            recyclerView.b2.add(this);
        } else {
            WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
            view.setImportantForAccessibility(4);
        }
    }

    public final void G(RecyclerView recyclerView) {
        int i2 = this.p;
        if (recyclerView.Y()) {
            this.q = i2;
            recyclerView.b2.add(this);
        } else {
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            this.f11577a.setImportantForAccessibility(i2);
        }
        this.p = 0;
    }

    public final void H() {
        this.f11585j = 0;
        this.f11578c = -1;
        this.f11579d = -1;
        this.f11580e = -1L;
        this.f11582g = -1;
        this.f11588m = 0;
        this.f11583h = null;
        this.f11584i = null;
        j();
        this.p = 0;
        this.q = -1;
        RecyclerView.n(this);
    }

    public final void I() {
        if (this.f11579d == -1) {
            this.f11579d = this.f11578c;
        }
    }

    public final void J(int i2, int i3) {
        this.f11585j = (i2 & i3) | (this.f11585j & (~i3));
    }

    public final void K(boolean z) {
        int i2 = this.f11588m;
        int i3 = z ? i2 - 1 : i2 + 1;
        this.f11588m = i3;
        if (i3 < 0) {
            this.f11588m = 0;
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            return;
        }
        if (!z && i3 == 1) {
            this.f11585j |= 16;
        } else if (z && i3 == 0) {
            this.f11585j &= -17;
        }
    }

    public final void L(l1 l1Var, boolean z) {
        this.n = l1Var;
        this.o = z;
    }

    public final boolean M() {
        return (this.f11585j & 16) != 0;
    }

    public final boolean N() {
        return (this.f11585j & 128) != 0;
    }

    public final void O() {
        this.n.m(this);
    }

    public final boolean P() {
        return (this.f11585j & 32) != 0;
    }

    public final void g(Object obj) {
        if (obj == null) {
            h(1024);
            return;
        }
        if ((1024 & this.f11585j) == 0) {
            if (this.f11586k == null) {
                ArrayList arrayList = new ArrayList();
                this.f11586k = arrayList;
                this.f11587l = Collections.unmodifiableList(arrayList);
            }
            this.f11586k.add(obj);
        }
    }

    public final void h(int i2) {
        this.f11585j = i2 | this.f11585j;
    }

    public final void i() {
        this.f11579d = -1;
        this.f11582g = -1;
    }

    public final void j() {
        ArrayList arrayList = this.f11586k;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f11585j &= -1025;
    }

    public final void k() {
        this.f11585j &= -33;
    }

    public final void l() {
        this.f11585j &= -257;
    }

    public final boolean m() {
        if ((this.f11585j & 16) != 0) {
            return false;
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        return this.f11577a.hasTransientState();
    }

    public final void n(int i2, int i3, boolean z) {
        h(8);
        E(i3, z);
        this.f11578c = i2;
    }

    public final int o() {
        RecyclerView recyclerView = this.r;
        if (recyclerView == null) {
            return -1;
        }
        return recyclerView.O(this);
    }

    public final int p() {
        RecyclerView recyclerView;
        v0 adapter;
        int iO;
        if (this.s == null || (recyclerView = this.r) == null || (adapter = recyclerView.getAdapter()) == null || (iO = this.r.O(this)) == -1 || this.s != adapter) {
            return -1;
        }
        return iO;
    }

    public final long q() {
        return this.f11580e;
    }

    public final int r() {
        return this.f11581f;
    }

    public final int s() {
        int i2 = this.f11582g;
        return i2 == -1 ? this.f11578c : i2;
    }

    public final List t() {
        ArrayList arrayList;
        return ((this.f11585j & 1024) != 0 || (arrayList = this.f11586k) == null || arrayList.size() == 0) ? t : this.f11587l;
    }

    public final String toString() {
        StringBuilder sbZ = androidx.camera.camera2.internal.l.z(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
        sbZ.append(Integer.toHexString(hashCode()));
        sbZ.append(" position=");
        sbZ.append(this.f11578c);
        sbZ.append(" id=");
        sbZ.append(this.f11580e);
        sbZ.append(", oldPos=");
        sbZ.append(this.f11579d);
        sbZ.append(", pLpos:");
        sbZ.append(this.f11582g);
        StringBuilder sb = new StringBuilder(sbZ.toString());
        if (A()) {
            sb.append(" scrap ");
            sb.append(this.o ? "[changeScrap]" : "[attachedScrap]");
        }
        if (x()) {
            sb.append(" invalid");
        }
        if (!w()) {
            sb.append(" unbound");
        }
        if (D()) {
            sb.append(" update");
        }
        if (z()) {
            sb.append(" removed");
        }
        if (N()) {
            sb.append(" ignored");
        }
        if (B()) {
            sb.append(" tmpDetached");
        }
        if (!y()) {
            sb.append(" not recyclable(" + this.f11588m + ")");
        }
        if ((this.f11585j & 512) != 0 || x()) {
            sb.append(" undefined adapter position");
        }
        if (this.f11577a.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }

    public final boolean u(int i2) {
        return (this.f11585j & i2) != 0;
    }

    public final boolean v() {
        View view = this.f11577a;
        return (view.getParent() == null || view.getParent() == this.r) ? false : true;
    }

    public final boolean w() {
        return (this.f11585j & 1) != 0;
    }

    public final boolean x() {
        return (this.f11585j & 4) != 0;
    }

    public final boolean y() {
        if ((this.f11585j & 16) != 0) {
            return false;
        }
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        return !this.f11577a.hasTransientState();
    }

    public final boolean z() {
        return (this.f11585j & 8) != 0;
    }
}
