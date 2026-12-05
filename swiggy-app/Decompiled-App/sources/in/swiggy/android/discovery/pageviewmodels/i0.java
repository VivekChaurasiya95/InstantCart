package in.swiggy.android.discovery.pageviewmodels;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.yf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 {
    public static final ArrayList t = kotlin.collections.a0.l(in.swiggy.android.widget.primaryfilters.b.class, in.swiggy.android.discovery.viewmodels.e.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f42226a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f42228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f42229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f42230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function2 f42231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f42232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f42233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f42234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f42235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f42236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f42237m;
    public final ArrayList n;
    public final LinkedHashSet o;
    public final ObservableBoolean p;
    public final ObservableBoolean q;
    public final ObservableBoolean r;
    public in.swiggy.android.customisationsheets.sheets.viewmodels.h s;

    public i0(Function1 function1, Function1 function2, in.swiggy.android.clusterwidget.masthead.i iVar, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, Function1 function3, IFeatureFlags iFeatureFlags, Function0 function0, Function2 function4) {
        iVar.getClass();
        str.getClass();
        kVar.getClass();
        cVar.getClass();
        this.f42226a = function1;
        this.b = function2;
        this.f42227c = str;
        this.f42228d = function3;
        this.f42229e = iFeatureFlags;
        this.f42230f = function0;
        this.f42231g = function4;
        this.f42232h = -1;
        this.f42233i = -1;
        this.f42234j = -1;
        this.f42235k = 1.0f;
        this.f42236l = -1;
        this.f42237m = LazyKt.lazy(new a(this, 4));
        this.n = new ArrayList();
        this.o = new LinkedHashSet();
        this.p = new ObservableBoolean(false);
        this.q = new ObservableBoolean(false);
        this.r = new ObservableBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:137:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:229:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:231:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:233:0x0402  */
    /* JADX WARN: Code duplicated, block: B:241:0x0436 A[PHI: r11
  0x0436: PHI (r11v16 int) = (r11v13 int), (r11v23 int), (r11v23 int), (r11v23 int) binds: [B:250:0x0447, B:247:0x0443, B:245:0x0440, B:240:0x0434] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:242:0x0438 A[PHI: r11
  0x0438: PHI (r11v14 int) = (r11v13 int), (r11v23 int), (r11v23 int), (r11v23 int) binds: [B:250:0x0447, B:247:0x0443, B:245:0x0440, B:240:0x0434] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:249:0x0446  */
    /* JADX WARN: Code duplicated, block: B:253:0x044c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:256:0x0451  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void d(i0 i0Var, RecyclerView recyclerView, int i2, int i3, boolean z) {
        LinearLayoutManager linearLayoutManager;
        Function1 function1;
        LinearLayoutManager linearLayoutManager2;
        Object objPrevious;
        int i4;
        Object next;
        Object next2;
        int i5;
        int i6;
        View viewC;
        int i7;
        int i8;
        boolean z2;
        int i9;
        Object objPrevious2;
        Object next3;
        String name;
        int i10;
        Integer numValueOf;
        int i11;
        boolean zIsInstance;
        Object obj;
        Object obj2;
        k0 k0Var;
        RecyclerView recyclerView2;
        int i12;
        String name2;
        Object next4;
        String name3;
        ArrayList arrayList = i0Var.n;
        Function1 function2 = i0Var.b;
        LinkedHashSet linkedHashSet = i0Var.o;
        recyclerView.getClass();
        i0Var.f42232h = i2;
        View viewFindViewWithTag = recyclerView.getRootView().findViewWithTag(i0Var.f42227c);
        LinearLayout linearLayout = viewFindViewWithTag instanceof LinearLayout ? (LinearLayout) viewFindViewWithTag : null;
        if (linearLayout == null) {
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager3 = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int i13 = 0;
        Class<i0> cls = i0.class;
        if (linearLayoutManager3 == null) {
            if (cls.isAnonymousClass()) {
                name3 = cls.getName();
                if (name3.length() > 23) {
                    name3 = name3.substring(name3.length() - 23, name3.length());
                }
            } else {
                name3 = cls.getSimpleName();
                if (name3.length() > 23) {
                    name3 = name3.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.e(name3, "layoutManager is null");
            return;
        }
        i0Var.f42232h = linearLayoutManager3.b1();
        i0Var.f42233i = linearLayoutManager3.d1();
        if (z) {
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it.next();
                int i14 = i0Var.f42232h;
                int i15 = i0Var.f42233i;
                int i16 = ((j0) next4).f42240a;
                if (i14 <= i16 && i16 <= i15) {
                    break;
                }
            }
            j0 j0Var = (j0) next4;
            int i17 = j0Var != null ? j0Var.f42240a : -1;
            View viewC2 = linearLayoutManager3.C(i17);
            if (viewC2 == null || viewC2.getTop() <= linearLayout.getHeight()) {
                linearLayoutManager = null;
            } else {
                linearLayoutManager = null;
                i0Var.k(false, i17, linearLayout, null);
            }
        } else {
            linearLayoutManager = null;
        }
        Function1 function3 = i0Var.f42226a;
        ObservableBoolean observableBoolean = i0Var.q;
        d1 layoutManager2 = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager4 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : linearLayoutManager;
        if (linearLayoutManager4 == null) {
            if (cls.isAnonymousClass()) {
                name2 = cls.getName();
                if (name2.length() > 23) {
                    name2 = name2.substring(name2.length() - 23, name2.length());
                }
            } else {
                name2 = cls.getSimpleName();
                if (name2.length() > 23) {
                    name2 = name2.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.e(name2, "layoutManager is null");
        } else {
            int iB1 = linearLayoutManager4.b1();
            int iY0 = linearLayoutManager4.Y0();
            int iD1 = linearLayoutManager4.d1();
            if (iY0 >= 0 && iD1 >= 0) {
                if (iB1 <= iD1) {
                    int i18 = iB1;
                    while (true) {
                        k0 k0Var2 = (k0) function2.invoke(Integer.valueOf(i18));
                        if (k0Var2 == null) {
                            if (cls.isAnonymousClass()) {
                                name = cls.getName();
                                if (name.length() > 23) {
                                    name = name.substring(name.length() - 23, name.length());
                                }
                            } else {
                                name = cls.getSimpleName();
                                if (name.length() > 23) {
                                    name = name.substring(i13, 23);
                                }
                            }
                            in.swiggy.android.commons.utils.w.e(name, "widgetLayoutDetails is null");
                        } else {
                            in.swiggy.android.mvvm.base.a aVar = k0Var2.b;
                            Class<i0> cls2 = cls;
                            in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = k0Var2.f42252a;
                            if (aVar2 != null) {
                                numValueOf = Integer.valueOf(aVar2.b);
                                i10 = i18;
                            } else {
                                i10 = i18;
                                numValueOf = null;
                            }
                            j0 j0Var2 = new j0(i10, numValueOf, aVar);
                            if (((Boolean) function3.invoke(Integer.valueOf(i10))).booleanValue()) {
                                Iterator it2 = arrayList.iterator();
                                int i19 = 0;
                                while (true) {
                                    if (!it2.hasNext()) {
                                        function1 = function3;
                                        linearLayoutManager2 = linearLayoutManager4;
                                        i11 = -1;
                                        break;
                                    }
                                    Iterator it3 = it2;
                                    j0 j0Var3 = (j0) it2.next();
                                    Function2 function4 = i0Var.f42231g;
                                    function1 = function3;
                                    in.swiggy.android.mvvm.base.a aVar3 = j0Var3.f42241c;
                                    int i20 = j0Var3.f42240a;
                                    linearLayoutManager2 = linearLayoutManager4;
                                    if (((Boolean) function4.invoke(Integer.valueOf(i10), aVar)).booleanValue() || ((Boolean) function4.invoke(Integer.valueOf(i20), aVar3)).booleanValue()) {
                                        zIsInstance = i20 == i10;
                                    } else {
                                        zIsInstance = aVar.getClass().isInstance(aVar3);
                                    }
                                    if (zIsInstance) {
                                        i11 = i19;
                                        break;
                                    }
                                    i19++;
                                    function3 = function1;
                                    it2 = it3;
                                    linearLayoutManager4 = linearLayoutManager2;
                                }
                                if (i11 != -1) {
                                    arrayList.remove(i11);
                                }
                                arrayList.add(j0Var2);
                                k0 k0Var3 = (k0) function2.invoke(Integer.valueOf(i10));
                                if (k0Var3 != null) {
                                    i0Var.h(linearLayout, k0Var3, i10, true);
                                }
                            } else {
                                function1 = function3;
                                linearLayoutManager2 = linearLayoutManager4;
                            }
                            if (i10 != iD1) {
                                int i21 = i10 + 1;
                                iY0 = iY0;
                                cls = cls2;
                                function3 = function1;
                                linearLayoutManager4 = linearLayoutManager2;
                                i13 = 0;
                                i18 = i21;
                            }
                        }
                    }
                } else {
                    function1 = function3;
                    linearLayoutManager2 = linearLayoutManager4;
                    iY0 = iY0;
                }
                if (i3 <= 0 || linkedHashSet.size() != arrayList.size()) {
                    List listS0 = CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(24), arrayList);
                    if (i0Var.f()) {
                        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(linkedHashSet, 10));
                        Iterator it4 = linkedHashSet.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(Integer.valueOf(((j0) it4.next()).f42240a));
                        }
                        Set setI0 = CollectionsKt.I0(arrayList2);
                        if (i3 >= 0) {
                            Iterator it5 = listS0.iterator();
                            do {
                                if (!it5.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it5.next();
                            } while (setI0.contains(Integer.valueOf(((j0) next3).f42240a)));
                            j0 j0Var4 = (j0) next3;
                            if (j0Var4 != null) {
                                i4 = j0Var4.f42240a;
                            } else {
                                i4 = -1;
                            }
                        } else {
                            ListIterator listIterator = listS0.listIterator(listS0.size());
                            do {
                                if (!listIterator.hasPrevious()) {
                                    objPrevious2 = null;
                                    break;
                                }
                                objPrevious2 = listIterator.previous();
                            } while (!setI0.contains(Integer.valueOf(((j0) objPrevious2).f42240a)));
                            j0 j0Var5 = (j0) objPrevious2;
                            if (j0Var5 != null) {
                                i4 = j0Var5.f42240a;
                            } else {
                                i4 = -1;
                            }
                        }
                    } else {
                        j0 j0Var6 = (j0) CollectionsKt.d0(CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(25), linkedHashSet));
                        int i22 = j0Var6 != null ? j0Var6.f42240a : -1;
                        if (i3 >= 0) {
                            Iterator it6 = listS0.iterator();
                            do {
                                if (!it6.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it6.next();
                            } while (!(((j0) next).f42240a != i22));
                            j0 j0Var7 = (j0) next;
                            if (j0Var7 != null) {
                                i4 = j0Var7.f42240a;
                            } else {
                                i4 = -1;
                            }
                        } else {
                            ListIterator listIterator2 = listS0.listIterator(listS0.size());
                            do {
                                if (!listIterator2.hasPrevious()) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator2.previous();
                            } while (!(((j0) objPrevious).f42240a == i22));
                            j0 j0Var8 = (j0) objPrevious;
                            if (j0Var8 != null) {
                                i4 = j0Var8.f42240a;
                            } else {
                                i4 = -1;
                            }
                        }
                    }
                    Iterator it7 = arrayList.iterator();
                    do {
                        if (!it7.hasNext()) {
                            next2 = null;
                            break;
                        } else {
                            next2 = it7.next();
                            i9 = ((j0) next2).f42240a;
                        }
                    } while (iB1 <= i9 && i9 <= iD1);
                    j0 j0Var9 = (j0) next2;
                    if ((j0Var9 == null || i4 != -1 || j0Var9.f42240a <= iD1) && iY0 != 0) {
                        if (i3 == 0) {
                            i5 = 1;
                            if (linkedHashSet.size() != 1) {
                                if (((Boolean) i0Var.f42230f.invoke()).booleanValue() && linkedHashSet.isEmpty()) {
                                    i5 = 1;
                                } else {
                                    i6 = -1;
                                    i5 = 1;
                                }
                                if (i4 != i6) {
                                    viewC = linearLayoutManager2.C(i4);
                                    int height = linearLayout.getHeight();
                                    if (viewC != null) {
                                        i7 = 0;
                                        if (i4 <= iB1) {
                                            i8 = i5;
                                        } else {
                                            i8 = i7;
                                        }
                                        if (i4 > iB1) {
                                            z2 = i5;
                                        } else {
                                            z2 = i5;
                                        }
                                        i0Var.k(z2, i4, linearLayout, recyclerView);
                                    } else if (((Boolean) function1.invoke(Integer.valueOf(i4))).booleanValue()) {
                                        int iIntValue = ((Number) i0Var.f42228d.invoke(Integer.valueOf(i3))).intValue() + viewC.getTop();
                                        if (linkedHashSet.isEmpty() || i3 != 0) {
                                            i7 = 0;
                                            if (i3 <= 0 ? !linkedHashSet.isEmpty() ? iIntValue < height : iIntValue <= 0 : iIntValue >= height - viewC.getHeight()) {
                                                i8 = i7;
                                            } else {
                                                i8 = i5;
                                            }
                                            if (i4 > iB1 || i8 != 0) {
                                                z2 = i5;
                                            } else {
                                                z2 = i7;
                                            }
                                            i0Var.k(z2, i4, linearLayout, recyclerView);
                                        } else {
                                            linearLayout.setVisibility(8);
                                            linkedHashSet.clear();
                                            observableBoolean.f(false);
                                        }
                                    } else {
                                        i7 = 0;
                                        if (i4 <= iB1) {
                                            i8 = i5;
                                        } else {
                                            i8 = i7;
                                        }
                                        if (i4 > iB1) {
                                            z2 = i5;
                                        } else {
                                            z2 = i5;
                                        }
                                        i0Var.k(z2, i4, linearLayout, recyclerView);
                                    }
                                }
                            }
                            if (!recyclerView.canScrollVertically(i5)) {
                                linearLayout.setVisibility(8);
                                Iterator it8 = linkedHashSet.iterator();
                                while (it8.hasNext()) {
                                    in.swiggy.android.mvvm.base.a aVar4 = ((j0) it8.next()).f42241c;
                                    in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar = i0Var.s;
                                    if (hVar != null) {
                                        hVar.invoke(aVar4, Boolean.FALSE);
                                    }
                                }
                                linkedHashSet.clear();
                                observableBoolean.f(false);
                            }
                        } else {
                            i5 = 1;
                        }
                        i6 = -1;
                        if (i4 != i6) {
                            viewC = linearLayoutManager2.C(i4);
                            int height2 = linearLayout.getHeight();
                            if (viewC != null) {
                                i7 = 0;
                                if (i4 <= iB1) {
                                    i8 = i5;
                                } else {
                                    i8 = i7;
                                }
                                if (i4 > iB1) {
                                    z2 = i5;
                                } else {
                                    z2 = i5;
                                }
                                i0Var.k(z2, i4, linearLayout, recyclerView);
                            } else if (((Boolean) function1.invoke(Integer.valueOf(i4))).booleanValue()) {
                                int iIntValue2 = ((Number) i0Var.f42228d.invoke(Integer.valueOf(i3))).intValue() + viewC.getTop();
                                if (linkedHashSet.isEmpty()) {
                                }
                                i7 = 0;
                                if (i3 <= 0) {
                                    i8 = i7;
                                } else {
                                    i8 = i7;
                                }
                                if (i4 > iB1) {
                                    z2 = i5;
                                } else {
                                    z2 = i5;
                                }
                                i0Var.k(z2, i4, linearLayout, recyclerView);
                            } else {
                                i7 = 0;
                                if (i4 <= iB1) {
                                    i8 = i5;
                                } else {
                                    i8 = i7;
                                }
                                if (i4 > iB1) {
                                    z2 = i5;
                                } else {
                                    z2 = i5;
                                }
                                i0Var.k(z2, i4, linearLayout, recyclerView);
                            }
                        }
                    } else {
                        linearLayout.setVisibility(8);
                        Iterator it9 = linkedHashSet.iterator();
                        while (it9.hasNext()) {
                            in.swiggy.android.mvvm.base.a aVar5 = ((j0) it9.next()).f42241c;
                            in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar2 = i0Var.s;
                            if (hVar2 != null) {
                                hVar2.invoke(aVar5, Boolean.FALSE);
                            }
                        }
                        linkedHashSet.clear();
                        observableBoolean.f(false);
                    }
                }
            }
        }
        int i23 = i0Var.f42232h;
        if (linearLayout.getChildCount() == 0 || linearLayout.getVisibility() == 8 || i2 == 0) {
            i0Var.f42234j = -1;
            Iterator it10 = arrayList.iterator();
            while (true) {
                if (!it10.hasNext()) {
                    obj = null;
                    break;
                }
                Object next5 = it10.next();
                if (((j0) next5).f42241c instanceof in.swiggy.android.widget.primaryfilters.b) {
                    obj = next5;
                    break;
                }
            }
            j0 j0Var10 = (j0) obj;
            if (j0Var10 == null) {
                return;
            }
            int i24 = j0Var10.f42240a;
            k0 k0Var4 = (k0) function2.invoke(Integer.valueOf(i24));
            if (k0Var4 == null) {
                return;
            }
            in.swiggy.android.mvvm.base.a aVar6 = k0Var4.b;
            if (!(aVar6 instanceof in.swiggy.android.widget.primaryfilters.b) || i23 > i24) {
                return;
            }
            ((in.swiggy.android.widget.primaryfilters.b) aVar6).M0(1.0f);
            i0Var.f42235k = 1.0f;
            return;
        }
        ViewGroup viewGroup = (ViewGroup) linearLayout.findViewById(in.swiggy.android.widgets.primaryfilters.d.root_primary_filters);
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            i0Var.f42234j = -1;
            return;
        }
        Object tag = viewGroup.getTag();
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            int iIntValue3 = num.intValue();
            Iterator it11 = arrayList.iterator();
            while (true) {
                if (!it11.hasNext()) {
                    obj2 = null;
                    break;
                }
                Object next6 = it11.next();
                j0 j0Var11 = (j0) next6;
                Integer numM = i0Var.m(j0Var11.f42240a, j0Var11.b, j0Var11.f42241c);
                if (numM != null && numM.intValue() == iIntValue3) {
                    obj2 = next6;
                    break;
                }
            }
            j0 j0Var12 = (j0) obj2;
            if (j0Var12 == null || (k0Var = (k0) function2.invoke(Integer.valueOf(j0Var12.f42240a))) == null) {
                return;
            }
            in.swiggy.android.mvvm.base.a aVar7 = k0Var.b;
            if (!(aVar7 instanceof in.swiggy.android.widget.primaryfilters.b) || (recyclerView2 = (RecyclerView) viewGroup.findViewById(in.swiggy.android.foodcommons.e.facets_bar)) == null) {
                return;
            }
            int height3 = viewGroup.getHeight();
            if (i0Var.f42234j == -1) {
                i12 = i2;
                i0Var.f42234j = i12;
            } else {
                i12 = i2;
            }
            int i25 = i12 - i0Var.f42234j;
            if (i25 > height3) {
                i0Var.p(recyclerView2, (in.swiggy.android.widget.primaryfilters.b) aVar7, 0.9f);
                return;
            }
            float f2 = i0Var.f42235k;
            if (i25 < 0) {
                i0Var.p(recyclerView2, (in.swiggy.android.widget.primaryfilters.b) aVar7, f2);
                return;
            }
            float f3 = ((i25 / height3) * (-0.100000024f)) + 1.0f;
            if ((f3 > f2 && !linkedHashSet.isEmpty() && i3 >= 0) || (f3 < i0Var.f42235k && linkedHashSet.isEmpty() && i3 < 0)) {
                i0Var.p(recyclerView2, (in.swiggy.android.widget.primaryfilters.b) aVar7, i0Var.f42235k);
            } else {
                if (0.9f > f3 || f3 > 1.0f) {
                    return;
                }
                i0Var.p(recyclerView2, (in.swiggy.android.widget.primaryfilters.b) aVar7, f3);
            }
        }
    }

    public final ObservableBoolean a() {
        return this.p;
    }

    public final ObservableBoolean b() {
        return this.q;
    }

    public final ObservableBoolean c() {
        return this.r;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
    public final boolean e() {
        LinkedHashSet linkedHashSet = this.o;
        if (linkedHashSet.size() != 1) {
            return false;
        }
        for (Object obj : linkedHashSet) {
            if (((j0) obj).f42241c instanceof in.swiggy.android.discovery.viewmodels.e) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        ArrayList<j0> arrayList = this.n;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (j0 j0Var : arrayList) {
            in.swiggy.android.mvvm.base.a aVar = j0Var.f42241c;
            if (((Boolean) this.f42231g.invoke(Integer.valueOf(j0Var.f42240a), aVar)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001f A[RETURN] */
    public final boolean g() {
        for (Object obj : this.o) {
            if (((j0) obj).f42241c instanceof in.swiggy.android.discovery.viewmodels.e) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final void h(LinearLayout linearLayout, k0 k0Var, int i2, boolean z) {
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar = k0Var.f42252a;
        in.swiggy.android.mvvm.base.a aVar2 = k0Var.b;
        if (aVar == null) {
            return;
        }
        int i3 = aVar.b;
        Integer numM = m(i2, Integer.valueOf(i3), aVar2);
        ViewGroup viewGroup = (ViewGroup) linearLayout.findViewWithTag(numM);
        if (viewGroup != null) {
            if (z) {
                return;
            }
            viewGroup.setVisibility(0);
            return;
        }
        Object obj = null;
        androidx.databinding.z zVarD = androidx.databinding.h.d(LayoutInflater.from(linearLayout.getContext()), i3, linearLayout, false, null);
        if (linearLayout.getChildCount() > 0) {
            Object tag = linearLayout.getChildAt(0).getTag();
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            for (Object obj2 : this.n) {
                j0 j0Var = (j0) obj2;
                if (Intrinsics.e(m(j0Var.f42240a, j0Var.b, j0Var.f42241c), num)) {
                    obj = obj2;
                    break;
                }
            }
            j0 j0Var2 = (j0) obj;
            if (i2 < (j0Var2 != null ? j0Var2.f42240a : -1)) {
                linearLayout.addView(zVarD.f10142e, 0);
            } else {
                linearLayout.addView(zVarD.f10142e);
            }
        } else {
            linearLayout.addView(zVarD.f10142e);
        }
        zVarD.N(aVar.f57892a, aVar2);
        View view = zVarD.f10142e;
        if (view != null) {
            view.setTag(numM);
        }
        if (z) {
            if (view != null) {
                view.setVisibility(8);
            }
        } else if (view != null) {
            view.setVisibility(0);
        }
        zVarD.j();
    }

    public final boolean i() {
        return !this.o.isEmpty();
    }

    public final void j() {
        this.f42234j = -1;
        this.f42232h = -1;
        LinkedHashSet linkedHashSet = this.o;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = ((j0) it.next()).f42241c;
            in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar = this.s;
            if (hVar != null) {
                hVar.invoke(aVar, Boolean.FALSE);
            }
        }
        this.n.clear();
        linkedHashSet.clear();
        this.r.f(false);
        this.q.f(false);
        ObservableBoolean observableBoolean = this.p;
        observableBoolean.f(true);
        observableBoolean.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(boolean z, int i2, LinearLayout linearLayout, RecyclerView recyclerView) {
        Object next;
        ViewGroup viewGroup;
        RecyclerView recyclerView2;
        View viewC;
        View viewC2;
        Object obj = null;
        pair = null;
        pair = null;
        pair = null;
        Pair pair = null;
        LinkedHashSet linkedHashSet = this.o;
        if (z) {
            k0 k0Var = (k0) this.b.invoke(Integer.valueOf(i2));
            if (k0Var == null) {
                return;
            }
            in.swiggy.android.mvvm.recyclerview.adapter.a aVar = k0Var.f42252a;
            in.swiggy.android.mvvm.base.a aVar2 = k0Var.b;
            linearLayout.setVisibility(0);
            if (((Boolean) this.f42226a.invoke(Integer.valueOf(i2))).booleanValue()) {
                Iterator it = linkedHashSet.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((j0) next).f42240a != i2);
                Object[] objArr = next == null;
                if (objArr != false) {
                    linkedHashSet.add(new j0(i2, aVar != null ? Integer.valueOf(aVar.b) : null, aVar2));
                }
                h(linearLayout, k0Var, i2, false);
                if (objArr != false) {
                    if ((aVar2 instanceof in.swiggy.android.discovery.viewmodels.e) && f()) {
                        in.swiggy.android.discovery.viewmodels.e eVar = (in.swiggy.android.discovery.viewmodels.e) aVar2;
                        d1 layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        RecyclerView recyclerView3 = (linearLayoutManager == null || (viewC2 = linearLayoutManager.C(i2)) == null) ? null : (RecyclerView) viewC2.findViewById(in.swiggy.android.foodcommons.e.facets_bar);
                        if (recyclerView3 != null) {
                            d1 layoutManager2 = recyclerView3.getLayoutManager();
                            LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                            if (linearLayoutManager2 != null) {
                                int iB1 = linearLayoutManager2.b1();
                                Integer numValueOf = Integer.valueOf(iB1);
                                if (iB1 == -1) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null && (viewC = linearLayoutManager2.C(numValueOf.intValue())) != null) {
                                    pair = new Pair(numValueOf, Integer.valueOf(d1.L(viewC) - recyclerView3.getPaddingLeft()));
                                }
                            }
                        }
                        int iIntValue = pair != null ? ((Number) pair.f87263a).intValue() : eVar.U1.b;
                        int iIntValue2 = pair != null ? ((Number) pair.b).intValue() : eVar.V1.b;
                        if (iIntValue != -1 && aVar != null && (viewGroup = (ViewGroup) linearLayout.findViewWithTag(m(i2, Integer.valueOf(aVar.b), eVar))) != null && (recyclerView2 = (RecyclerView) viewGroup.findViewById(in.swiggy.android.foodcommons.e.facets_bar)) != null) {
                            if (!recyclerView2.isLaidOut() || recyclerView2.isLayoutRequested()) {
                                recyclerView2.addOnLayoutChangeListener(new h0(iIntValue, iIntValue2, recyclerView2, eVar));
                            } else {
                                recyclerView2.post(new com.github.chrisbanes.photoview.m(iIntValue, iIntValue2, recyclerView2, eVar));
                            }
                        }
                    }
                    in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar = this.s;
                    if (hVar != null) {
                        hVar.invoke(aVar2, Boolean.TRUE);
                    }
                }
            }
        } else {
            for (Object obj2 : this.n) {
                if (((j0) obj2).f42240a == i2) {
                    obj = obj2;
                    break;
                }
            }
            j0 j0Var = (j0) obj;
            if (j0Var == null) {
                return;
            }
            ViewGroup viewGroup2 = (ViewGroup) linearLayout.findViewWithTag(m(j0Var.f42240a, j0Var.b, j0Var.f42241c));
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
                final in.swiggy.android.cappingsdk.data.dao.b bVar = new in.swiggy.android.cappingsdk.data.dao.b(i2, 3);
                linkedHashSet.removeIf(new Predicate() { // from class: in.swiggy.android.discovery.pageviewmodels.g0
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj3) {
                        return ((Boolean) bVar.invoke(obj3)).booleanValue();
                    }
                });
                in.swiggy.android.mvvm.base.a aVar3 = j0Var.f42241c;
                in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar2 = this.s;
                if (hVar2 != null) {
                    hVar2.invoke(aVar3, Boolean.FALSE);
                }
            }
        }
        this.q.f(!linkedHashSet.isEmpty());
    }

    public final void l(int i2, boolean z) {
        Object next;
        if (i2 == -1) {
            return;
        }
        Iterator it = this.n.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((j0) next).f42240a != i2);
        j0 j0Var = (j0) next;
        in.swiggy.android.mvvm.base.a aVar = j0Var != null ? j0Var.f42241c : null;
        if (aVar instanceof in.swiggy.android.listingkit.interfaces.i) {
            ((in.swiggy.android.listingkit.interfaces.i) aVar).H(z);
        }
    }

    public final Integer m(int i2, Integer num, in.swiggy.android.mvvm.base.a aVar) {
        return ((Boolean) this.f42231g.invoke(Integer.valueOf(i2), aVar)).booleanValue() ? Integer.valueOf(i2) : num;
    }

    public final void n(String str) {
        str.getClass();
        if (Intrinsics.e(this.f42227c, str)) {
            return;
        }
        j();
        this.f42227c = str;
    }

    public final void o(RecyclerView recyclerView, in.swiggy.android.widget.primaryfilters.b bVar, float f2) {
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = (int) (this.f42236l * f2);
        recyclerView.setLayoutParams(layoutParams);
        bVar.M0(f2);
        this.f42235k = f2;
    }

    public final void p(RecyclerView recyclerView, in.swiggy.android.widget.primaryfilters.b bVar, float f2) {
        if (((Boolean) this.f42237m.getF87262a()).booleanValue() || this.o.isEmpty()) {
            f2 = 1.0f;
        }
        if (this.f42235k == f2) {
            return;
        }
        if (this.f42236l != -1) {
            o(recyclerView, bVar, f2);
            return;
        }
        int height = recyclerView.getHeight();
        if (height == 0 || height == -1) {
            return;
        }
        this.f42236l = height;
        o(recyclerView, bVar, f2);
    }

    public /* synthetic */ i0(Function1 function1, Function1 function2, in.swiggy.android.clusterwidget.masthead.i iVar, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, Function1 function3, IFeatureFlags iFeatureFlags) {
        this(function1, function2, iVar, str, kVar, cVar, function3, iFeatureFlags, new in.swiggy.android.discovery.fragment.c(13), new yf(22));
    }
}
