package in.swiggy.android.foodcommons.databinding;

import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.view.filtergroup.FilterGroup;
import kotlin.Pair;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends z {
    public final FilterGroup w;
    public in.swiggy.android.feature.search.facets.f x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        FilterGroup filterGroup = (FilterGroup) z.x(gVar, view, 1, null, null)[0];
        this.w = filterGroup;
        this.y = -1L;
        filterGroup.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.search.facets.f) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.search.facets.f fVar) {
        this.x = fVar;
        synchronized (this) {
            this.y |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x00da  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        int i4;
        Pair pair;
        ObservableArrayList observableArrayList;
        String str;
        in.swiggy.android.listingkit.f fVar;
        FilterUiType filterUiType;
        int i5;
        FilterUiType filterUiTypeT0;
        Pair pair2;
        ObservableInt observableIntP0;
        ObservableInt observableIntP1;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.search.facets.f fVar2 = this.x;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                i5 = 0;
            } else {
                ObservableInt observableInt = fVar2 != null ? fVar2.M : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 194) != 0) {
                if (fVar2 != null) {
                    observableArrayList = fVar2.U;
                    filterUiTypeT0 = fVar2.T0();
                    j4 = 192;
                    z = fVar2.F;
                    str = fVar2.D;
                } else {
                    j4 = 192;
                    z = false;
                    observableArrayList = null;
                    str = null;
                    filterUiTypeT0 = null;
                }
                j5 = 224;
                T(1, observableArrayList);
            } else {
                j4 = 192;
                j5 = 224;
                z = false;
                observableArrayList = null;
                str = null;
                filterUiTypeT0 = null;
            }
            if ((j2 & 196) == 0) {
                pair2 = null;
            } else {
                ObservableField observableField = fVar2 != null ? fVar2.e2 : null;
                R(2, observableField);
                if (observableField != null) {
                    pair2 = (Pair) observableField.e();
                } else {
                    pair2 = null;
                }
            }
            if ((j2 & 200) != 0) {
                ObservableBoolean observableBoolean = fVar2 != null ? fVar2.C : null;
                j6 = 208;
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                }
                if ((j2 & j6) == 0) {
                    i3 = 0;
                } else {
                    if (fVar2 != null) {
                        observableIntP1 = fVar2.p1();
                    } else {
                        observableIntP1 = null;
                    }
                    R(4, observableIntP1);
                    if (observableIntP1 != null) {
                        i3 = observableIntP1.b;
                    } else {
                        i3 = 0;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (fVar2 != null) {
                        observableIntP0 = fVar2.P0();
                    } else {
                        observableIntP0 = null;
                    }
                    j3 = 200;
                    R(5, observableIntP0);
                    if (observableIntP0 != null) {
                        i4 = observableIntP0.b;
                    }
                    if ((j2 & j4) != 0 || fVar2 == null) {
                        Pair pair3 = pair2;
                        i2 = i5;
                        pair = pair3;
                        filterUiType = filterUiTypeT0;
                        fVar = null;
                    } else {
                        fVar = fVar2.p1;
                        Pair pair4 = pair2;
                        i2 = i5;
                        pair = pair4;
                        filterUiType = filterUiTypeT0;
                    }
                } else {
                    j3 = 200;
                }
                i4 = 0;
                if ((j2 & j4) != 0) {
                    Pair pair5 = pair2;
                    i2 = i5;
                    pair = pair5;
                    filterUiType = filterUiTypeT0;
                    fVar = null;
                } else {
                    Pair pair6 = pair2;
                    i2 = i5;
                    pair = pair6;
                    filterUiType = filterUiTypeT0;
                    fVar = null;
                }
            } else {
                j6 = 208;
            }
            z2 = false;
            if ((j2 & j6) == 0) {
                i3 = 0;
            } else {
                if (fVar2 != null) {
                    observableIntP1 = fVar2.p1();
                } else {
                    observableIntP1 = null;
                }
                R(4, observableIntP1);
                if (observableIntP1 != null) {
                    i3 = observableIntP1.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & j5) != 0) {
                if (fVar2 != null) {
                    observableIntP0 = fVar2.P0();
                } else {
                    observableIntP0 = null;
                }
                j3 = 200;
                R(5, observableIntP0);
                if (observableIntP0 != null) {
                    i4 = observableIntP0.b;
                }
                if ((j2 & j4) != 0) {
                    Pair pair7 = pair2;
                    i2 = i5;
                    pair = pair7;
                    filterUiType = filterUiTypeT0;
                    fVar = null;
                } else {
                    Pair pair8 = pair2;
                    i2 = i5;
                    pair = pair8;
                    filterUiType = filterUiTypeT0;
                    fVar = null;
                }
            } else {
                j3 = 200;
            }
            i4 = 0;
            if ((j2 & j4) != 0) {
                Pair pair9 = pair2;
                i2 = i5;
                pair = pair9;
                filterUiType = filterUiTypeT0;
                fVar = null;
            } else {
                Pair pair10 = pair2;
                i2 = i5;
                pair = pair10;
                filterUiType = filterUiTypeT0;
                fVar = null;
            }
        } else {
            j3 = 200;
            j4 = 192;
            j5 = 224;
            j6 = 208;
            z = false;
            i2 = 0;
            z2 = false;
            i3 = 0;
            i4 = 0;
            pair = null;
            observableArrayList = null;
            str = null;
            fVar = null;
            filterUiType = null;
        }
        if ((j2 & j6) != 0) {
            v.F(this.w, i3);
        }
        if ((j2 & j5) != 0) {
            v.A(this.w, i4);
        }
        if ((j2 & j4) != 0) {
            this.w.setAnalyticsImpressionHandler(fVar);
        }
        if ((j2 & 196) != 0) {
            FilterGroup filterGroup = this.w;
            filterGroup.getClass();
            com.bumptech.glide.f.l(filterGroup, pair);
        }
        if ((j2 & j3) != 0) {
            FilterGroup filterGroup2 = this.w;
            Boolean boolValueOf = Boolean.valueOf(z2);
            filterGroup2.getClass();
            if (boolValueOf.equals(Boolean.TRUE)) {
                filterGroup2.f68212a.w.post(new in.swiggy.android.imOverlay.ui.b(filterGroup2, 27));
            }
        }
        if ((j2 & 194) != 0) {
            in.swiggy.android.notificationkit.processors.b.G(this.w, observableArrayList, str, filterUiType, Boolean.valueOf(z));
        }
        if ((j2 & 193) != 0) {
            FilterGroup filterGroup3 = this.w;
            filterGroup3.getClass();
            SwiggyCommonRecyclerView recyclerView = filterGroup3.getRecyclerView();
            if (i2 < 0) {
                return;
            }
            d1 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            int i6 = in.swiggy.android.foodcommons.e.facet_scroll_listener_tag;
            Object tag = recyclerView.getTag(i6);
            i1 i1Var = tag instanceof i1 ? (i1) tag : null;
            if (i1Var != null) {
                recyclerView.p0(i1Var);
            }
            in.swiggy.android.feature.filters.b bVar = new in.swiggy.android.feature.filters.b(fVar2, i6, i2, 0);
            recyclerView.setTag(i6, bVar);
            recyclerView.l(bVar);
            recyclerView.post(new in.swiggy.android.feature.filters.a(linearLayoutManager, i2, recyclerView, bVar, i6, fVar2));
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 128L;
        }
        C();
    }
}
