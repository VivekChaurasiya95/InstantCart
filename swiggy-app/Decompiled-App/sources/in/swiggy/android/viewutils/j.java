package in.swiggy.android.viewutils;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i1;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f68523a;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68524c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68525d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68526e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68527f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68528g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f68529h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f68530i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f68531j = false;

    public j(k kVar) {
        this.f68523a = kVar;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        k kVar = this.f68523a;
        if (kVar != null) {
            kVar.f(i3);
            float f2 = recyclerView.getContext().getResources().getDisplayMetrics().density;
            boolean z = false;
            if (recyclerView.getLayoutManager() != null && (recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
                if (i3 > 0 && !this.f68531j) {
                    this.f68531j = true;
                } else if (i3 < 0 && this.f68531j) {
                    this.f68531j = false;
                }
            }
            Rect rect = new Rect();
            recyclerView.getGlobalVisibleRect(rect);
            Rect rect2 = new Rect();
            boolean z2 = false;
            for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                View childAt = recyclerView.getChildAt(i4);
                childAt.getGlobalVisibleRect(rect2);
                if (!z2) {
                    if (i3 > 0 && rect.top >= rect2.bottom - childAt.getHeight()) {
                        int iQ = RecyclerView.Q(childAt);
                        if (kVar.b != 101) {
                            int i5 = iQ - 1;
                            if (i5 >= 0 && this.f68524c != i5) {
                                this.f68524c = i5;
                                kVar.e(i5);
                                this.b = -1;
                            }
                        } else if (this.f68524c != iQ) {
                            this.f68524c = iQ;
                            kVar.e(iQ);
                            this.b = -1;
                        }
                        z2 = true;
                    }
                    if (kVar.f68532a == 101) {
                        if (i3 < 0 && rect.top <= rect2.bottom - childAt.getHeight()) {
                            int iQ2 = RecyclerView.Q(childAt);
                            if (this.b != iQ2) {
                                this.b = iQ2;
                                kVar.c(iQ2);
                                this.f68524c = -1;
                            }
                            z2 = true;
                        }
                    } else if (i3 < 0 && rect.top <= rect2.bottom) {
                        int iQ3 = RecyclerView.Q(childAt);
                        if (this.b != iQ3) {
                            this.b = iQ3;
                            kVar.c(iQ3);
                            this.f68524c = -1;
                        }
                        z2 = true;
                    }
                }
            }
            boolean z3 = false;
            for (int childCount = recyclerView.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt2 = recyclerView.getChildAt(childCount);
                childAt2.getGlobalVisibleRect(rect2);
                int iQ4 = RecyclerView.Q(childAt2);
                if (!z3) {
                    if (kVar.f68533c == 101) {
                        if (i3 > 0 && rect.bottom >= rect2.top) {
                            if (this.f68525d != iQ4) {
                                this.f68525d = iQ4;
                                kVar.b(iQ4);
                                this.f68526e = -1;
                            }
                            z3 = true;
                        }
                    } else if (i3 > 0) {
                        if (rect.bottom >= childAt2.getHeight() + rect2.top) {
                            if (this.f68525d != iQ4) {
                                this.f68525d = iQ4;
                                kVar.b(iQ4);
                                this.f68526e = -1;
                            }
                            z3 = true;
                        }
                    }
                    if (i3 < 0) {
                        if (rect.bottom <= childAt2.getHeight() + rect2.top) {
                            if (kVar.f68534d != 102) {
                                int i6 = iQ4 + 1;
                                if (i6 < recyclerView.getAdapter().e() && this.f68526e != i6) {
                                    this.f68526e = i6;
                                    kVar.d(i6);
                                    this.f68525d = -1;
                                }
                            } else if (this.f68526e != iQ4) {
                                this.f68526e = iQ4;
                                kVar.d(iQ4);
                                this.f68525d = -1;
                            }
                            z3 = true;
                        }
                    }
                }
                kVar.a(iQ4);
            }
            boolean z4 = false;
            for (int childCount2 = recyclerView.getChildCount() - 1; childCount2 >= 0; childCount2--) {
                View childAt3 = recyclerView.getChildAt(childCount2);
                childAt3.getGlobalVisibleRect(rect2);
                int iQ5 = RecyclerView.Q(childAt3);
                if (!z4) {
                    if (i2 > 0) {
                        if (rect.right >= childAt3.getWidth() + rect2.left) {
                            if (this.f68529h != iQ5) {
                                this.f68529h = iQ5;
                                this.f68530i = -1;
                            }
                            z4 = true;
                        }
                    }
                    if (i2 < 0) {
                        if (rect.right <= childAt3.getHeight() + rect2.left) {
                            int i7 = iQ5 + 1;
                            if (i7 < recyclerView.getAdapter().e() && this.f68530i != i7) {
                                this.f68530i = i7;
                                this.f68529h = -1;
                            }
                            z4 = true;
                        }
                    }
                }
            }
            for (int childCount3 = recyclerView.getChildCount() - 1; childCount3 >= 0; childCount3--) {
                View childAt4 = recyclerView.getChildAt(childCount3);
                childAt4.getGlobalVisibleRect(rect2);
                int iQ6 = RecyclerView.Q(childAt4);
                if (!z) {
                    if (i2 > 0) {
                        if (rect.left >= childAt4.getWidth() + rect2.right) {
                            if (this.f68527f != iQ6) {
                                this.f68527f = iQ6;
                                this.f68528g = -1;
                            }
                            z = true;
                        }
                    }
                    if (i2 < 0) {
                        if (rect.left <= childAt4.getHeight() + rect2.right) {
                            int i8 = iQ6 + 1;
                            if (i8 < recyclerView.getAdapter().e() && this.f68528g != i8) {
                                this.f68528g = i8;
                                this.f68527f = -1;
                            }
                            z = true;
                        }
                    }
                }
            }
        }
    }
}
