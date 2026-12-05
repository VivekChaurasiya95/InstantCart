package in.swiggy.android.commonsui.analytics;

import android.graphics.Rect;
import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import androidx.recyclerview.widget.v0;
import in.swiggy.android.commons.utils.w;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f32102a;
    public final HashSet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f32103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f32107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f32109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f32110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f32111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SparseIntArray f32112l;

    public d(g gVar, int i2, b bVar) {
        String name;
        gVar.getClass();
        this.b = new HashSet();
        this.f32103c = new HashSet();
        this.f32107g = gVar;
        this.f32108h = i2;
        this.f32109i = bVar;
        if (d.class.isAnonymousClass()) {
            name = d.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = d.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        w.e(name, "using percTrackerConfig: " + gVar);
        this.f32111k = new LinkedHashMap();
        this.f32112l = new SparseIntArray();
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        int iB1;
        d1 layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null) == null) {
            return;
        }
        if (i2 == 0) {
            f(recyclerView);
        }
        v0 adapter = recyclerView.getAdapter();
        int iD1 = -1;
        int iE = adapter != null ? adapter.e() : -1;
        if (iE == Integer.MAX_VALUE) {
            iE = this.f32108h;
        }
        if (iE > 0) {
            d1 layoutManager2 = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
            iB1 = (linearLayoutManager != null ? linearLayoutManager.b1() : -1) % iE;
        } else {
            iB1 = -1;
        }
        v0 adapter2 = recyclerView.getAdapter();
        int iE2 = adapter2 != null ? adapter2.e() : -1;
        if (iE2 == Integer.MAX_VALUE) {
            iE2 = this.f32108h;
        }
        if (iE2 > 0) {
            d1 layoutManager3 = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager2 = layoutManager3 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager3 : null;
            iD1 = (linearLayoutManager2 != null ? linearLayoutManager2.d1() : -1) % iE2;
        }
        this.f32110j = i2;
        if (i2 != 0 || iB1 > iD1) {
            return;
        }
        while (true) {
            b bVar = this.f32109i;
            if (bVar != null) {
                bVar.A(iB1);
            }
            c cVar = (c) this.f32111k.get(Integer.valueOf(iB1));
            if (cVar != null) {
                float f2 = cVar.f32101a;
                g gVar = this.f32107g;
                if (f2 < gVar.f32114a || cVar.b < gVar.b || f2 < 100.0f) {
                    SparseIntArray sparseIntArray = this.f32112l;
                    int iIndexOfKey = sparseIntArray.indexOfKey(iB1);
                    Integer numValueOf = Integer.valueOf(iIndexOfKey);
                    if (iIndexOfKey < 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        sparseIntArray.removeAt(numValueOf.intValue());
                    }
                }
            }
            if (iB1 == iD1) {
                return;
            } else {
                iB1++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        f(recyclerView);
    }

    public final boolean e(int i2) {
        c cVar = (c) this.f32111k.get(Integer.valueOf(i2));
        if (cVar == null) {
            return false;
        }
        float f2 = cVar.f32101a;
        g gVar = this.f32107g;
        return f2 >= ((float) gVar.f32114a) && cVar.b >= ((float) gVar.b);
    }

    public final void f(RecyclerView recyclerView) {
        float fMin;
        float fMin2;
        float f2;
        recyclerView.getClass();
        if (this.f32102a) {
            d1 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                d1 layoutManager2 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                int iB1 = linearLayoutManager2 != null ? linearLayoutManager2.b1() : -1;
                d1 layoutManager3 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager3 = layoutManager3 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager3 : null;
                int iD1 = linearLayoutManager3 != null ? linearLayoutManager3.d1() : -1;
                Rect rect = new Rect();
                recyclerView.getGlobalVisibleRect(rect);
                HashSet hashSet = this.f32103c;
                if (iD1 >= iB1 && iB1 <= iD1) {
                    while (true) {
                        View viewC = linearLayoutManager.C(iB1);
                        if (viewC != null) {
                            float f3 = 1.0f;
                            if (this.f32106f <= 0 || this.f32105e <= 0 || !this.f32104d) {
                                Rect rect2 = new Rect();
                                viewC.getGlobalVisibleRect(rect2);
                                if (viewC.getWidth() <= 0 || !rect.contains(rect2)) {
                                    fMin = 0.0f;
                                } else {
                                    int i2 = rect2.right;
                                    int i3 = rect.right;
                                    fMin = i2 >= i3 ? Math.min((i3 - rect2.left) / viewC.getWidth(), 1.0f) : Math.min((i2 - rect.left) / viewC.getWidth(), 1.0f);
                                }
                                float f4 = fMin * 100.0f;
                                if (viewC.getHeight() <= 0 || !rect.contains(rect2)) {
                                    fMin2 = 0.0f;
                                } else {
                                    int i4 = rect2.bottom;
                                    int i5 = rect.bottom;
                                    fMin2 = i4 >= i5 ? Math.min((i5 - rect2.top) / viewC.getHeight(), 1.0f) : Math.min((i4 - rect.top) / viewC.getHeight(), 1.0f);
                                }
                                float f5 = 100.0f * fMin2;
                                if (fMin2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fMin > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    i(iB1, f4, f5, recyclerView.getScrollState());
                                }
                                hashSet.add(Integer.valueOf(iB1));
                            } else {
                                int[] iArr = new int[2];
                                viewC.getLocationOnScreen(iArr);
                                float f6 = iArr[1];
                                float height = viewC.getHeight();
                                if (f6 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    float f7 = this.f32106f;
                                    f2 = f7 >= f6 + height ? 1.0f : (f7 - f6) / height;
                                } else {
                                    f2 = (height - f6) / height;
                                }
                                float f8 = iArr[0];
                                float width = viewC.getWidth();
                                if (f8 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    float f9 = this.f32105e;
                                    if (f9 < f8 + width) {
                                        f3 = (f9 - f8) / width;
                                    }
                                } else {
                                    f3 = (width - f8) / width;
                                }
                                if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    i(iB1, f3 * 100.0f, f2 * 100.0f, recyclerView.getScrollState());
                                    hashSet.add(Integer.valueOf(iB1));
                                }
                            }
                        }
                        if (iB1 == iD1) {
                            break;
                        } else {
                            iB1++;
                        }
                    }
                }
                HashSet hashSet2 = this.b;
                Iterator it = CollectionsKt.t0(hashSet2, hashSet).iterator();
                while (it.hasNext()) {
                    i(((Number) it.next()).intValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, recyclerView.getScrollState());
                }
                hashSet2.clear();
                hashSet2.addAll(hashSet);
                hashSet.clear();
            }
        }
    }

    public final LinkedHashMap g() {
        return this.f32111k;
    }

    public final int h() {
        return this.f32110j;
    }

    public final void i(int i2, float f2, float f3, int i3) {
        int i4 = this.f32108h;
        if (i4 > 0) {
            i2 %= i4;
        }
        Integer numValueOf = Integer.valueOf(i2);
        c cVar = new c();
        cVar.f32101a = f2;
        cVar.b = f3;
        LinkedHashMap linkedHashMap = this.f32111k;
        linkedHashMap.put(numValueOf, cVar);
        b bVar = this.f32109i;
        if (bVar != null) {
            bVar.D0(f3, i2);
        }
        SparseIntArray sparseIntArray = this.f32112l;
        if (i3 == 1 && f2 >= this.f32107g.f32114a && sparseIntArray.indexOfKey(i2) < 0) {
            j(i2);
        } else if (i3 == 0 && e(i2) && sparseIntArray.indexOfKey(i2) < 0) {
            j(i2);
        }
        c cVar2 = (c) linkedHashMap.get(Integer.valueOf(i2));
        if (cVar2 != null) {
            if (cVar2.f32101a == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || cVar2.b == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                int iIndexOfKey = sparseIntArray.indexOfKey(i2);
                Integer numValueOf2 = Integer.valueOf(iIndexOfKey);
                if (iIndexOfKey < 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    sparseIntArray.removeAt(numValueOf2.intValue());
                }
            }
        }
    }

    public final void j(int i2) {
        SparseIntArray sparseIntArray = this.f32112l;
        if (sparseIntArray.indexOfKey(i2) < 0) {
            b bVar = this.f32109i;
            if (bVar != null) {
                bVar.y(i2);
            }
            sparseIntArray.put(i2, i2);
        }
    }
}
