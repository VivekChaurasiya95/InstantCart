package androidx.viewpager2.adapter;

import android.view.ViewParent;
import androidx.collection.u;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f12263a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f12264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewPager2 f12265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f12266e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f12267f;

    public h(i iVar) {
        this.f12267f = iVar;
    }

    public static ViewPager2 a(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        com.facebook.appevents.h.j(parent, "Expected ViewPager2 instance. Got: ");
        return null;
    }

    public final void b(RecyclerView recyclerView) {
        ViewPager2 viewPager2A = a(recyclerView);
        this.f12265d = viewPager2A;
        int i2 = 0;
        e eVar = new e(this, i2);
        this.f12263a = eVar;
        viewPager2A.f(eVar);
        f fVar = new f(this, i2);
        this.b = fVar;
        i iVar = this.f12267f;
        iVar.v(fVar);
        g gVar = new g(this);
        this.f12264c = gVar;
        iVar.f12268d.addObserver(gVar);
    }

    public final void c(RecyclerView recyclerView) {
        a(recyclerView).k(this.f12263a);
        f fVar = this.b;
        i iVar = this.f12267f;
        iVar.f11568a.unregisterObserver(fVar);
        iVar.f12268d.removeObserver(this.f12264c);
        this.f12265d = null;
    }

    public final void d(boolean z) {
        int currentItem;
        Fragment fragment;
        i iVar = this.f12267f;
        u uVar = iVar.f12270f;
        FragmentManager fragmentManager = iVar.f12269e;
        if (fragmentManager.isStateSaved() || this.f12265d.getScrollState() != 0 || uVar.d() || iVar.e() == 0 || (currentItem = this.f12265d.getCurrentItem()) >= iVar.e()) {
            return;
        }
        long j2 = currentItem;
        if ((j2 != this.f12266e || z) && (fragment = (Fragment) uVar.b(j2)) != null && fragment.isAdded()) {
            this.f12266e = j2;
            q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
            Fragment fragment2 = null;
            for (int i2 = 0; i2 < uVar.h(); i2++) {
                long jE = uVar.e(i2);
                Fragment fragment3 = (Fragment) uVar.i(i2);
                if (fragment3.isAdded()) {
                    if (jE != this.f12266e) {
                        q1VarBeginTransaction.l(fragment3, Lifecycle.State.STARTED);
                    } else {
                        fragment2 = fragment3;
                    }
                    fragment3.setMenuVisibility(jE == this.f12266e);
                }
            }
            if (fragment2 != null) {
                q1VarBeginTransaction.l(fragment2, Lifecycle.State.RESUMED);
            }
            if (((androidx.fragment.app.a) q1VarBeginTransaction).f10770a.isEmpty()) {
                return;
            }
            q1VarBeginTransaction.e();
        }
    }
}
