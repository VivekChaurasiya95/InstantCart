package in.swiggy.android.mvvm.bindingadapters;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.core.impl.utils.executor.i;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import in.swiggy.android.commons.liteListing.g;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.LinearLayoutManagerAccurateOffset;
import in.swiggy.android.commonsui.utils.SafeGridLayoutManager;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.utils.h;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.smoothlayoutmanager.SwiggySmoothLinearLayoutManager;
import in.swiggy.android.discovery.usecases.t0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dochatbot.viewmodels.m;
import in.swiggy.android.mxn_common.utils.SwiggyLinearLayoutManager;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.viewutils.j;
import in.swiggy.android.viewutils.k;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends u {
    public static void A0(View view, int i2) {
        if (view != null) {
            try {
                ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = i2;
            } catch (Exception e2) {
                w.l("RecyclerViewBindingAdapters", e2);
            }
        }
    }

    public static void B0(RecyclerView recyclerView, int i2) {
        if (i2 >= 0) {
            recyclerView.y0(i2);
        }
    }

    public static void C0(RecyclerView recyclerView, i1 i1Var) {
        i1 i1Var2 = (i1) recyclerView.getTag(-316);
        if (i1Var2 != null) {
            recyclerView.p0(i1Var2);
        }
        if (i1Var != null) {
            recyclerView.l(i1Var);
        }
        recyclerView.setTag(-316, i1Var);
    }

    public static void D0(RecyclerView recyclerView, int i2) {
        if (i2 >= 0) {
            recyclerView.post(new m(recyclerView, i2, 3));
        }
    }

    public static void E0(RecyclerView recyclerView, i1 i1Var, Boolean bool) {
        try {
            if (!bool.booleanValue()) {
                i1 i1Var2 = (i1) recyclerView.getTag(-315);
                if (i1Var2 != null) {
                    recyclerView.p0(i1Var2);
                    return;
                }
                return;
            }
            i1 i1Var3 = (i1) recyclerView.getTag(-315);
            if (i1Var3 != null) {
                recyclerView.p0(i1Var3);
            }
            recyclerView.l(i1Var);
            recyclerView.setTag(-315, i1Var);
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void F0(RecyclerView recyclerView, k kVar) {
        j jVar = new j(kVar);
        recyclerView.l(jVar);
        recyclerView.setTag(-209, jVar);
    }

    public static void G0(RecyclerView recyclerView, int i2) {
        d1 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            return;
        }
        int iQ = layoutManager.Q();
        if (i2 < 0 || i2 >= iQ) {
            return;
        }
        try {
            ((LinearLayoutManager) recyclerView.getLayoutManager()).t1(i2, 0);
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void H0(RecyclerView recyclerView, int i2, int i3) {
        if (i2 >= 0) {
            in.swiggy.android.feature.collection.j jVar = new in.swiggy.android.feature.collection.j(recyclerView.getContext(), i3);
            jVar.k(i2);
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().O0(jVar);
            }
        }
    }

    public static void I0(RecyclerView recyclerView, int i2) {
        try {
            if (i2 > 0) {
                h hVar = new h(i2);
                recyclerView.setTag(in.swiggy.android.mxn_common.c.block_snap_helper_tag, hVar);
                hVar.b(recyclerView);
            } else if (recyclerView.getTag(in.swiggy.android.mxn_common.c.block_snap_helper_tag) instanceof h) {
                ((h) recyclerView.getTag(in.swiggy.android.mxn_common.c.block_snap_helper_tag)).b(null);
                recyclerView.setTag(in.swiggy.android.mxn_common.c.block_snap_helper_tag, null);
            }
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void J0(RecyclerView recyclerView, HashMap map, int i2, boolean z) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(i2);
        if (z) {
            staggeredGridLayoutManager.n1();
        }
        recyclerView.setLayoutManager(staggeredGridLayoutManager);
        recyclerView.setOverScrollMode(2);
        try {
            Collection collection = (Collection) recyclerView.getTag(-201);
            in.swiggy.android.mvvm.recyclerview.adapter.d dVar = (in.swiggy.android.mvvm.recyclerview.adapter.d) recyclerView.getTag(-202);
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(recyclerView);
            if (lifecycleOwner == null) {
                Context context = recyclerView.getContext();
                context.getClass();
                lifecycleOwner = (LifecycleOwner) in.swiggy.android.utils.toolargetool.d.g(context, q.a(LifecycleOwner.class));
            }
            in.swiggy.android.mxn_common.bindingadapters.e eVar = new in.swiggy.android.mxn_common.bindingadapters.e(ThemeType.THEME_TYPE_LIGHT, map, collection, lifecycleOwner, q0(recyclerView), null, null);
            if (dVar != null) {
                eVar.s = dVar;
            }
            recyclerView.setAdapter(eVar);
            u.d0(recyclerView, eVar, collection);
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0047 A[Catch: Exception -> 0x00eb, TryCatch #0 {Exception -> 0x00eb, blocks: (B:3:0x000b, B:5:0x0011, B:7:0x0017, B:9:0x001f, B:11:0x0027, B:18:0x0032, B:20:0x0035, B:28:0x0084, B:30:0x009d, B:32:0x00ab, B:37:0x00c6, B:39:0x00d4, B:40:0x00d6, B:36:0x00c3, B:42:0x00e5, B:43:0x00ea, B:22:0x0047, B:26:0x0069, B:25:0x0067, B:27:0x0073), top: B:47:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067 A[Catch: Exception -> 0x00eb, TryCatch #0 {Exception -> 0x00eb, blocks: (B:3:0x000b, B:5:0x0011, B:7:0x0017, B:9:0x001f, B:11:0x0027, B:18:0x0032, B:20:0x0035, B:28:0x0084, B:30:0x009d, B:32:0x00ab, B:37:0x00c6, B:39:0x00d4, B:40:0x00d6, B:36:0x00c3, B:42:0x00e5, B:43:0x00ea, B:22:0x0047, B:26:0x0069, B:25:0x0067, B:27:0x0073), top: B:47:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0073 A[Catch: Exception -> 0x00eb, TryCatch #0 {Exception -> 0x00eb, blocks: (B:3:0x000b, B:5:0x0011, B:7:0x0017, B:9:0x001f, B:11:0x0027, B:18:0x0032, B:20:0x0035, B:28:0x0084, B:30:0x009d, B:32:0x00ab, B:37:0x00c6, B:39:0x00d4, B:40:0x00d6, B:36:0x00c3, B:42:0x00e5, B:43:0x00ea, B:22:0x0047, B:26:0x0069, B:25:0x0067, B:27:0x0073), top: B:47:0x000b }] */
    /* JADX WARN: Multi-variable type inference failed */
    public static void K0(RecyclerView recyclerView, HashMap map, boolean z, boolean z2, in.swiggy.android.commonsui.utils.a aVar, ThemeType themeType, int i2, int i3, BusinessLine businessLine, boolean z3, ThemeCategories themeCategories) {
        int i4;
        recyclerView.setItemAnimator(null);
        recyclerView.setTag(in.swiggy.android.mxn_common.c.animator_tag, null);
        try {
            if (recyclerView.getAdapter() != null && recyclerView.getLayoutManager() != null) {
                if (recyclerView.getAdapter() instanceof in.swiggy.android.mxn_common.bindingadapters.e) {
                    in.swiggy.android.mxn_common.bindingadapters.e eVar = (in.swiggy.android.mxn_common.bindingadapters.e) recyclerView.getAdapter();
                    if (themeCategories != null) {
                        eVar.f60129h = themeCategories;
                        return;
                    }
                    return;
                }
                return;
            }
            int i5 = 0;
            if (z) {
                if (z2 && (aVar != null)) {
                    recyclerView.setLayoutManager(new LinearLayoutManagerAccurateOffset(recyclerView.getContext(), aVar));
                    recyclerView.l(aVar);
                } else if (z3) {
                    SwiggySmoothLinearLayoutManager swiggySmoothLinearLayoutManager = new SwiggySmoothLinearLayoutManager(recyclerView.getContext());
                    i4 = recyclerView.getContext().getResources().getDisplayMetrics().heightPixels;
                    in.swiggy.android.commons.liteListing.h hVar = g.f31891a;
                    if (g.f31891a.b) {
                        i5 = i4 / 3;
                    }
                    swiggySmoothLinearLayoutManager.z1(i5);
                    swiggySmoothLinearLayoutManager.u1(z ? 1 : 0);
                    recyclerView.setLayoutManager(swiggySmoothLinearLayoutManager);
                } else {
                    recyclerView.setLayoutManager(new SwiggyLinearLayoutManager(recyclerView.getContext(), new in.swiggy.android.mxn_common.utils.b(z ? 1 : 0, i2)));
                }
            } else if (z3) {
                SwiggySmoothLinearLayoutManager swiggySmoothLinearLayoutManager2 = new SwiggySmoothLinearLayoutManager(recyclerView.getContext());
                i4 = recyclerView.getContext().getResources().getDisplayMetrics().heightPixels;
                in.swiggy.android.commons.liteListing.h hVar2 = g.f31891a;
                if (g.f31891a.b) {
                    i5 = i4 / 3;
                }
                swiggySmoothLinearLayoutManager2.z1(i5);
                swiggySmoothLinearLayoutManager2.u1(z ? 1 : 0);
                recyclerView.setLayoutManager(swiggySmoothLinearLayoutManager2);
            } else {
                recyclerView.setLayoutManager(new SwiggyLinearLayoutManager(recyclerView.getContext(), new in.swiggy.android.mxn_common.utils.b(z ? 1 : 0, i2)));
            }
            Collection collection = (Collection) recyclerView.getTag(-201);
            in.swiggy.android.mvvm.recyclerview.adapter.d dVar = (in.swiggy.android.mvvm.recyclerview.adapter.d) recyclerView.getTag(-202);
            if (recyclerView.getTag(-203) != null) {
                throw new ClassCastException();
            }
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(recyclerView);
            if (lifecycleOwner == null) {
                Context context = recyclerView.getContext();
                context.getClass();
                lifecycleOwner = (LifecycleOwner) in.swiggy.android.utils.toolargetool.d.g(context, q.a(LifecycleOwner.class));
            }
            LifecycleOwner lifecycleOwner2 = lifecycleOwner;
            if (themeType == null) {
                themeType = ThemeType.THEME_TYPE_LIGHT;
            }
            in.swiggy.android.mxn_common.bindingadapters.e eVar2 = new in.swiggy.android.mxn_common.bindingadapters.e(themeType, map, collection, lifecycleOwner2, q0(recyclerView), businessLine, themeCategories);
            if (dVar != null) {
                eVar2.s = dVar;
            }
            recyclerView.setAdapter(eVar2);
            u.e0(recyclerView, businessLine);
            I0(recyclerView, i3);
            u.d0(recyclerView, eVar2, collection);
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void L0(RecyclerView recyclerView, HashMap map, int i2, boolean z, boolean z2, GridLayoutOrientation gridLayoutOrientation, ThemeType themeType, boolean z3, BusinessLine businessLine, ThemeCategories themeCategories) {
        recyclerView.setOnFlingListener(null);
        recyclerView.setItemAnimator(null);
        recyclerView.setTag(in.swiggy.android.mxn_common.c.animator_tag, null);
        try {
            if (z) {
                if (recyclerView.getTag(in.swiggy.android.mxn_common.c.snap_helper_tag) instanceof in.swiggy.android.mxn_common.helpers.a) {
                    in.swiggy.android.mxn_common.helpers.a aVar = (in.swiggy.android.mxn_common.helpers.a) recyclerView.getTag(in.swiggy.android.mxn_common.c.snap_helper_tag);
                    aVar.b(null);
                    aVar.b(recyclerView);
                } else {
                    in.swiggy.android.mxn_common.helpers.a aVar2 = new in.swiggy.android.mxn_common.helpers.a(recyclerView.getContext(), i2);
                    aVar2.b(recyclerView);
                    recyclerView.setTag(in.swiggy.android.mxn_common.c.snap_helper_tag, aVar2);
                }
            } else if (recyclerView.getTag(in.swiggy.android.mxn_common.c.snap_helper_tag) instanceof in.swiggy.android.mxn_common.helpers.a) {
                ((in.swiggy.android.mxn_common.helpers.a) recyclerView.getTag(in.swiggy.android.mxn_common.c.snap_helper_tag)).b(null);
                recyclerView.setTag(in.swiggy.android.mxn_common.c.snap_helper_tag, null);
            }
            if (recyclerView.getAdapter() != null && recyclerView.getLayoutManager() != null) {
                try {
                    boolean z4 = false;
                    boolean z5 = (recyclerView.getLayoutManager() instanceof GridLayoutManager) && gridLayoutOrientation == GridLayoutOrientation.DEFAULT && ((GridLayoutManager) recyclerView.getLayoutManager()).p == 0;
                    if ((recyclerView.getLayoutManager() instanceof GridLayoutManager) && gridLayoutOrientation == GridLayoutOrientation.HORIZONTAL_VERTICAL && ((GridLayoutManager) recyclerView.getLayoutManager()).p == 1) {
                        z4 = true;
                    }
                    if (!z5 && !z4) {
                        y0(recyclerView, i2, gridLayoutOrientation);
                    } else if (((GridLayoutManager) recyclerView.getLayoutManager()).C1() != i2) {
                        ((GridLayoutManager) recyclerView.getLayoutManager()).H1(i2);
                    }
                } catch (Exception e2) {
                    w.l("RecyclerViewBindingAdapters", e2);
                }
                if (recyclerView.getAdapter() instanceof in.swiggy.android.mxn_common.bindingadapters.e) {
                    in.swiggy.android.mxn_common.bindingadapters.e eVar = (in.swiggy.android.mxn_common.bindingadapters.e) recyclerView.getAdapter();
                    eVar.f60132k = z2;
                    if (themeCategories != null) {
                        eVar.f60129h = themeCategories;
                    }
                }
                n0(recyclerView, gridLayoutOrientation, recyclerView.getLayoutManager());
                return;
            }
            y0(recyclerView, i2, gridLayoutOrientation);
            Collection collection = (Collection) recyclerView.getTag(-201);
            in.swiggy.android.mvvm.recyclerview.adapter.d dVar = (in.swiggy.android.mvvm.recyclerview.adapter.d) recyclerView.getTag(-202);
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(recyclerView);
            if (lifecycleOwner == null) {
                Context context = recyclerView.getContext();
                context.getClass();
                lifecycleOwner = (LifecycleOwner) in.swiggy.android.utils.toolargetool.d.g(context, q.a(LifecycleOwner.class));
            }
            in.swiggy.android.mxn_common.bindingadapters.e eVar2 = new in.swiggy.android.mxn_common.bindingadapters.e(themeType != null ? themeType : ThemeType.THEME_TYPE_LIGHT, map, collection, lifecycleOwner, q0(recyclerView), businessLine, themeCategories);
            eVar2.f60132k = z2;
            if ((recyclerView.getTag(in.swiggy.android.mxn_common.c.runnable_tag) instanceof Runnable) && (recyclerView.getTag(in.swiggy.android.mxn_common.c.handler_tag) instanceof Handler)) {
                ((Handler) recyclerView.getTag(in.swiggy.android.mxn_common.c.handler_tag)).removeCallbacks((Runnable) recyclerView.getTag(in.swiggy.android.mxn_common.c.runnable_tag));
            }
            if (dVar != null) {
                eVar2.s = dVar;
            }
            recyclerView.setAdapter(eVar2);
            u.e0(recyclerView, businessLine);
            if (z2 && !z3) {
                recyclerView.u0(collection.size());
            }
            u.d0(recyclerView, eVar2, collection);
        } catch (Exception e3) {
            w.l("RecyclerViewBindingAdapters", e3);
        }
    }

    public static void M0(RecyclerView recyclerView, List list) {
        try {
            in.swiggy.android.mxn_common.bindingadapters.e eVar = (in.swiggy.android.mxn_common.bindingadapters.e) recyclerView.getAdapter();
            recyclerView.setTag(-201, list);
            if (eVar != null) {
                if (recyclerView.Y()) {
                    recyclerView.post(new androidx.work.impl.d(11, recyclerView, eVar, list));
                } else {
                    eVar.C(list);
                    eVar.x();
                }
            }
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void l0(DlsTextView dlsTextView, LabelFont labelFont) {
        DlsFont dlsFont = DlsFont.NOT_FOUND;
        DlsFont dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, dlsFont);
        if (dlsFontZ.equals(dlsFont)) {
            dlsTextView.setTextStyleV2(i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null)));
        } else {
            dlsTextView.setTextStyle(in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ));
        }
    }

    public static void m0(View view, int i2) {
        int i3 = in.swiggy.android.commonsui.ui.f.blackGrape10;
        try {
            view.setBackgroundColor(i2);
        } catch (Exception unused) {
            view.setBackgroundColor(view.getContext().getColor(i3));
        }
    }

    public static void n0(RecyclerView recyclerView, GridLayoutOrientation gridLayoutOrientation, d1 d1Var) {
        if (gridLayoutOrientation == GridLayoutOrientation.HORIZONTAL_LINEAR) {
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setHasFixedSize(true);
            return;
        }
        try {
            if (gridLayoutOrientation == GridLayoutOrientation.DEFAULT && (d1Var instanceof GridLayoutManager) && ((GridLayoutManager) d1Var).p == 0) {
                recyclerView.setNestedScrollingEnabled(false);
                recyclerView.setHasFixedSize(true);
            }
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void o0(RecyclerView recyclerView, boolean z) {
        try {
            Object tag = recyclerView.getTag(in.swiggy.android.mxn_common.c.animator_tag);
            if ((tag instanceof a1) && !z) {
                recyclerView.setItemAnimator((a1) tag);
                return;
            }
            if (recyclerView.getItemAnimator() != null) {
                recyclerView.setTag(in.swiggy.android.mxn_common.c.animator_tag, recyclerView.getItemAnimator());
            }
            recyclerView.setItemAnimator(null);
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void p0(View view, boolean z) {
        if (z && view.getVisibility() != 0) {
            view.animate().cancel();
            com.swiggy.gandalf.widgets.v2.h.g(view.animate().alpha(1.0f)).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 28)).setDuration(200L);
        } else {
            if (z || view.getVisibility() != 0) {
                return;
            }
            view.animate().cancel();
            com.swiggy.gandalf.widgets.v2.h.g(view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(view.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_12dp))).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 29)).setDuration(200L);
        }
    }

    public static in.swiggy.android.commonsui.rv.c q0(RecyclerView recyclerView) {
        ComponentCallbacks2 componentCallbacks2Q = com.facebook.appevents.internal.e.q(recyclerView.getContext());
        if (componentCallbacks2Q instanceof in.swiggy.android.commonsui.interfaces.a) {
            return ((in.swiggy.android.commonsui.interfaces.a) componentCallbacks2Q).D();
        }
        return null;
    }

    public static void r0(RecyclerView recyclerView, t0 t0Var) {
        if (t0Var != null) {
            try {
                Collection collection = (Collection) recyclerView.getTag(-201);
                if (collection instanceof androidx.databinding.q) {
                    ((ObservableArrayList) ((androidx.databinding.q) collection)).a(t0Var);
                }
            } catch (Exception e2) {
                w.l("RecyclerViewBindingAdapters", e2);
            }
        }
    }

    public static void s0(RecyclerView recyclerView, int i2) {
        d1 layoutManager;
        if (i2 == -1 || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        int iQ = layoutManager.Q();
        if (i2 < 0 || i2 >= iQ || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            return;
        }
        try {
            ((LinearLayoutManager) recyclerView.getLayoutManager()).t1(i2, 0);
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void t0(RecyclerView recyclerView, HashMap map) {
        recyclerView.setLayoutManager(new SwiggySmoothLinearLayoutManager(recyclerView.getContext(), 1));
        try {
            if (recyclerView.getTag(-208) != null) {
                androidx.activity.a.z(recyclerView.getTag(-208));
            }
            Collection collection = (Collection) recyclerView.getTag(-201);
            in.swiggy.android.mvvm.recyclerview.adapter.d dVar = (in.swiggy.android.mvvm.recyclerview.adapter.d) recyclerView.getTag(-202);
            in.swiggy.android.commoninterfaces.k kVar = (in.swiggy.android.commoninterfaces.k) recyclerView.getTag(-205);
            in.swiggy.android.mxn_common.common.a aVar = new in.swiggy.android.mxn_common.common.a(map, collection, q0(recyclerView));
            if ((recyclerView.getTag(in.swiggy.android.mxn_common.c.runnable_tag) instanceof Runnable) && (recyclerView.getTag(in.swiggy.android.mxn_common.c.handler_tag) instanceof Handler)) {
                ((Handler) recyclerView.getTag(in.swiggy.android.mxn_common.c.handler_tag)).removeCallbacks((Runnable) recyclerView.getTag(in.swiggy.android.mxn_common.c.runnable_tag));
            }
            if (kVar != null) {
                aVar.A(kVar);
            }
            if (dVar != null) {
                aVar.f57897h = dVar;
            }
            recyclerView.setAdapter(aVar);
            u.d0(recyclerView, aVar, collection);
            if (recyclerView.getTag(-10456) == null || !((Boolean) recyclerView.getTag(-10456)).booleanValue()) {
                return;
            }
            in.swiggy.android.commons.liteListing.h hVar = g.f31891a;
            if (g.f31891a.b) {
                return;
            }
            w.e("", "setting fade away listener");
            recyclerView.l(new in.swiggy.android.commonsui.recyclerview.scrolllisteners.b((LinearLayoutManager) recyclerView.getLayoutManager()));
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void u0(int i2, RecyclerView recyclerView, boolean z, boolean z2) {
        try {
            if (recyclerView.getAdapter() instanceof in.swiggy.android.mxn_common.bindingadapters.e) {
                ((in.swiggy.android.mxn_common.bindingadapters.e) recyclerView.getAdapter()).f60133l = z;
            }
            if ((recyclerView.getTag(in.swiggy.android.mxn_common.c.favourite_tag) instanceof in.swiggy.android.mxn_common.bindingadapters.b) && (recyclerView.getTag(in.swiggy.android.mxn_common.c.hide_tag) instanceof Handler)) {
                Handler handler = (Handler) recyclerView.getTag(in.swiggy.android.mxn_common.c.hide_tag);
                in.swiggy.android.mxn_common.bindingadapters.b bVar = (in.swiggy.android.mxn_common.bindingadapters.b) recyclerView.getTag(in.swiggy.android.mxn_common.c.favourite_tag);
                bVar.f60122a = Boolean.TRUE;
                handler.removeCallbacks(bVar);
            }
            d1 layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && z && ((LinearLayoutManager) layoutManager).b1() == 0) {
                s0(recyclerView, i2);
            }
            if (z && z2) {
                Handler handler2 = new Handler(Looper.getMainLooper());
                in.swiggy.android.mxn_common.bindingadapters.b bVar2 = new in.swiggy.android.mxn_common.bindingadapters.b(recyclerView, handler2);
                bVar2.run();
                recyclerView.setTag(in.swiggy.android.mxn_common.c.favourite_tag, bVar2);
                recyclerView.setTag(in.swiggy.android.mxn_common.c.hide_tag, handler2);
            }
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void v0(View view, boolean z, boolean z2, boolean z3) {
        view.animate().cancel();
        if (!z2 || z3) {
            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setVisibility(z ? 0 : 8);
            return;
        }
        long j2 = z3 ? 500L : 0L;
        if (z && view.getVisibility() != 0) {
            view.setTranslationY(view.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_60dp));
            com.swiggy.gandalf.widgets.v2.h.g(view.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setStartDelay(j2)).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 26)).setDuration(200L);
        } else {
            if (z || view.getVisibility() != 0) {
                return;
            }
            com.swiggy.gandalf.widgets.v2.h.g(view.animate().translationY(view.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_60dp))).setListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 27)).setDuration(200L);
        }
    }

    public static void w0(RecyclerView recyclerView, HashMap map, int i2) {
        try {
            if (recyclerView.getAdapter() != null && recyclerView.getLayoutManager() != null && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                if (gridLayoutManager.C1() == i2) {
                    return;
                }
                gridLayoutManager.H1(i2);
                return;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            Collection collection = (Collection) recyclerView.getTag(-201);
            in.swiggy.android.mvvm.recyclerview.adapter.d dVar = (in.swiggy.android.mvvm.recyclerview.adapter.d) recyclerView.getTag(-202);
            ThemeType themeType = ThemeType.THEME_TYPE_LIGHT;
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(recyclerView);
            if (lifecycleOwner == null) {
                Context context = recyclerView.getContext();
                context.getClass();
                lifecycleOwner = (LifecycleOwner) in.swiggy.android.utils.toolargetool.d.g(context, q.a(LifecycleOwner.class));
            }
            in.swiggy.android.mxn_common.bindingadapters.e eVar = new in.swiggy.android.mxn_common.bindingadapters.e(themeType, map, collection, lifecycleOwner, q0(recyclerView), null, null);
            if (dVar != null) {
                eVar.s = dVar;
            }
            recyclerView.setAdapter(eVar);
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void x0(RecyclerView recyclerView, in.swiggy.android.mvvm.recyclerview.adapter.d dVar) {
        try {
            in.swiggy.android.mxn_common.bindingadapters.e eVar = (in.swiggy.android.mxn_common.bindingadapters.e) recyclerView.getAdapter();
            if (eVar != null) {
                dVar.getClass();
                eVar.s = dVar;
            }
            recyclerView.setTag(-202, dVar);
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
    }

    public static void y0(RecyclerView recyclerView, int i2, GridLayoutOrientation gridLayoutOrientation) {
        if (gridLayoutOrientation == GridLayoutOrientation.LINEAR) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        } else if (gridLayoutOrientation == GridLayoutOrientation.HORIZONTAL_LINEAR) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        } else if (gridLayoutOrientation == GridLayoutOrientation.HORIZONTAL_VERTICAL) {
            recyclerView.setLayoutManager(new SafeGridLayoutManager(recyclerView.getContext(), 2, 1));
        } else {
            recyclerView.setLayoutManager(new SafeGridLayoutManager(recyclerView.getContext(), i2, 0));
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        try {
            if (layoutManager instanceof LinearLayoutManager) {
                int iMin = 4;
                if ((layoutManager instanceof GridLayoutManager) && gridLayoutOrientation == GridLayoutOrientation.DEFAULT && ((GridLayoutManager) layoutManager).p == 0) {
                    iMin = Math.min(12, Math.max(4, i2 * 3));
                }
                ((LinearLayoutManager) layoutManager).C = iMin;
            }
        } catch (Exception e2) {
            w.l("RecyclerViewBindingAdapters", e2);
        }
        n0(recyclerView, gridLayoutOrientation, layoutManager);
    }

    public static void z0(View view, int i2) {
        if (view != null) {
            try {
                ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin = i2;
            } catch (Exception e2) {
                w.l("RecyclerViewBindingAdapters", e2);
            }
        }
    }
}
