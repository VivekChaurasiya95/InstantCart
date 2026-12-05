package in.swiggy.android.mxn.toing;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import com.facebook.appevents.internal.e;
import in.swiggy.android.apputils.e0;
import in.swiggy.android.apputils.f0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.menuitem.h0;
import in.swiggy.dls.im.componentkit.items.tooltip.ImageTooltipConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f60071a = new a();
    public static boolean b;

    public static boolean a(View view) {
        if (!view.isAttachedToWindow()) {
            return false;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return false;
        }
        Rect rect = new Rect();
        return view.getGlobalVisibleRect(rect) && rect.width() >= width - 1 && rect.height() >= height - 1;
    }

    public static void b(Context context) {
        context.getClass();
        Activity activityQ = e.q(context);
        FragmentActivity fragmentActivity = activityQ instanceof FragmentActivity ? (FragmentActivity) activityQ : null;
        if (fragmentActivity == null) {
            return;
        }
        c(fragmentActivity);
    }

    public static void c(FragmentActivity fragmentActivity) {
        Dialog dialog;
        if (fragmentActivity.isFinishing()) {
            return;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        String str = TooltipHighlightFragment.C0;
        if (supportFragmentManager.isDestroyed()) {
            return;
        }
        String str2 = TooltipHighlightFragment.C0;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str2);
        TooltipHighlightFragment tooltipHighlightFragment = fragmentFindFragmentByTag instanceof TooltipHighlightFragment ? (TooltipHighlightFragment) fragmentFindFragmentByTag : null;
        if (tooltipHighlightFragment == null) {
            return;
        }
        ToolTipTargetData toolTipTargetData = tooltipHighlightFragment.S;
        if ((toolTipTargetData != null ? toolTipTargetData.f57105a : null) == ToolTipType.TOING_PRICE_COMPARISON_DISH_FIRST && tooltipHighlightFragment.isAdded() && (dialog = tooltipHighlightFragment.getDialog()) != null && dialog.isShowing()) {
            try {
                tooltipHighlightFragment.dismissAllowingStateLoss();
            } catch (Exception e2) {
                w.l(str2, e2);
            }
        }
    }

    public static View d(View view) {
        Object next;
        View viewFindViewById;
        ArrayList arrayList = new ArrayList();
        Object parent = view.getParent();
        while (true) {
            next = null;
            if (parent == null) {
                break;
            }
            if (parent instanceof RecyclerView) {
                arrayList.add(parent);
            }
            View view2 = parent instanceof View ? (View) parent : null;
            parent = view2 != null ? view2.getParent() : null;
        }
        RecyclerView recyclerView = (RecyclerView) CollectionsKt.firstOrNull(arrayList);
        if (recyclerView == null) {
            return null;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return null;
        }
        int iB1 = linearLayoutManager.b1();
        int iD1 = linearLayoutManager.d1();
        if (iB1 == -1 || iD1 == -1) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (iB1 <= iD1) {
            while (true) {
                View viewC = linearLayoutManager.C(iB1);
                if (viewC != null && (viewFindViewById = viewC.findViewById(g.price_comparison_viewport)) != null) {
                    Object tag = viewFindViewById.getTag();
                    if ((tag instanceof h0 ? (h0) tag : null) != null && a(viewFindViewById)) {
                        arrayList2.add(viewFindViewById);
                    }
                }
                if (iB1 == iD1) {
                    break;
                }
                iB1++;
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        boolean z = recyclerView.getLayoutDirection() == 1;
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int[] iArr = new int[2];
                ((View) next).getLocationOnScreen(iArr);
                int i2 = z ? -iArr[0] : iArr[0];
                do {
                    Object next2 = it.next();
                    int[] iArr2 = new int[2];
                    ((View) next2).getLocationOnScreen(iArr2);
                    int i3 = z ? -iArr2[0] : iArr2[0];
                    if (i2 > i3) {
                        next = next2;
                        i2 = i3;
                    }
                } while (it.hasNext());
            }
        }
        return (View) next;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[LOOP:0: B:3:0x000a->B:18:0x0045, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x0044 A[SYNTHETIC] */
    public static boolean e(FragmentManager fragmentManager) {
        FragmentManager childFragmentManager;
        Dialog dialog;
        int size = fragmentManager.getFragments().size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = fragmentManager.getFragments().get(i2);
            if (fragment instanceof TooltipHighlightFragment) {
                TooltipHighlightFragment tooltipHighlightFragment = (TooltipHighlightFragment) fragment;
                if (!tooltipHighlightFragment.isAdded() || tooltipHighlightFragment.isRemoving() || (dialog = tooltipHighlightFragment.getDialog()) == null || !dialog.isShowing()) {
                    childFragmentManager = fragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    if (e(childFragmentManager)) {
                    }
                }
            } else {
                childFragmentManager = fragment.getChildFragmentManager();
                childFragmentManager.getClass();
                if (e(childFragmentManager)) {
                }
            }
            return true;
        }
        return false;
    }

    public static void f() {
        b = false;
    }

    public final boolean g(View view, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, k kVar, j jVar, AnalyticsData analyticsData, String str) {
        Dialog dialog;
        if (view.isAttachedToWindow()) {
            e0 e0VarA = f0.a(iFeatureFlags);
            int i2 = sharedPreferences.getInt("toing_pcc_tooltip_lifetime_v1", 0);
            String string = str != null ? StringsKt.u0(str).toString() : null;
            if (string == null) {
                string = "";
            }
            Context context = view.getContext();
            context.getClass();
            Activity activityQ = e.q(context);
            FragmentActivity fragmentActivity = activityQ instanceof FragmentActivity ? (FragmentActivity) activityQ : null;
            if (fragmentActivity != null) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (!supportFragmentManager.isDestroyed() && !supportFragmentManager.isStateSaved() && !e(supportFragmentManager)) {
                    ArrayList arrayList = new ArrayList(8);
                    arrayList.add(fragmentActivity.getSupportFragmentManager());
                    int i3 = 0;
                    while (i3 < arrayList.size()) {
                        int i4 = i3 + 1;
                        Object obj = arrayList.get(i3);
                        obj.getClass();
                        FragmentManager fragmentManager = (FragmentManager) obj;
                        int size = fragmentManager.getFragments().size();
                        for (int i5 = 0; i5 < size; i5++) {
                            Fragment fragment = fragmentManager.getFragments().get(i5);
                            if ((fragment instanceof DialogFragment) && !(fragment instanceof TooltipHighlightFragment)) {
                                DialogFragment dialogFragment = (DialogFragment) fragment;
                                if (!dialogFragment.isAdded() || dialogFragment.isRemoving() || (dialog = dialogFragment.getDialog()) == null || !dialog.isShowing()) {
                                }
                            }
                            arrayList.add(fragment.getChildFragmentManager());
                        }
                        i3 = i4;
                    }
                    String str2 = e0VarA.b;
                    int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_240dp);
                    float f2 = iN;
                    int i6 = (int) (f2 / 2.15483f);
                    if (i6 < 1) {
                        i6 = 1;
                    }
                    String strB = j.b(jVar, false, Integer.valueOf(iN), Integer.valueOf(i6), true, true, 480).b(iN, i6, str2);
                    float fN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                    ToolTipTargetData toolTipTargetData = new ToolTipTargetData(ToolTipType.TOING_PRICE_COMPARISON_DISH_FIRST, "toing_price_comparison_dish_first", "", new ImageTooltipConfig(f2, i6, strB, true, new CornerRadius(Float.valueOf(fN), Float.valueOf(fN), Float.valueOf(fN), Float.valueOf(fN)), new RectF(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO), null, null, 4032), new in.swiggy.android.food.utils.a(view, 2), null, analyticsData, null, false, 416);
                    toolTipTargetData.e(view);
                    try {
                        synchronized (this) {
                            try {
                                try {
                                    supportFragmentManager.executePendingTransactions();
                                    if (!e(supportFragmentManager) && supportFragmentManager.findFragmentByTag(TooltipHighlightFragment.C0) == null) {
                                        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                                            if (!(parent instanceof RecyclerView) || ((RecyclerView) parent).getScrollState() == 0) {
                                            }
                                        }
                                        String str3 = TooltipHighlightFragment.C0;
                                        TooltipHighlightFragment tooltipHighlightFragmentH = in.swiggy.android.nux.fragments.b.H(toolTipTargetData);
                                        String str4 = TooltipHighlightFragment.C0;
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        in.swiggy.android.dodineoutwidgets.di.a.M(tooltipHighlightFragmentH, supportFragmentManager, str4, false);
                                        b = true;
                                        if (string.length() != 0) {
                                            Set<String> stringSet = sharedPreferences.getStringSet("toing_pcc_tooltip_shown_listing_session_ids_v1", null);
                                            if (stringSet == null) {
                                                stringSet = EmptySet.f87282a;
                                            }
                                            HashSet hashSet = new HashSet(stringSet);
                                            hashSet.add(string);
                                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                            editorEdit.putStringSet("toing_pcc_tooltip_shown_listing_session_ids_v1", hashSet);
                                            editorEdit.apply();
                                        }
                                        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                                        editorEdit2.putInt("toing_pcc_tooltip_lifetime_v1", i2 + 1);
                                        editorEdit2.apply();
                                        return true;
                                    }
                                    return false;
                                } catch (IllegalStateException unused) {
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Exception e2) {
                        w.l("ToingPriceComparisonTooltip", e2);
                        return false;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041 A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:3:0x000f, B:8:0x001a, B:12:0x0028, B:14:0x0030, B:16:0x0038, B:17:0x003a, B:28:0x0056, B:32:0x005f, B:35:0x0066, B:38:0x0077, B:42:0x009a, B:45:0x00a1, B:20:0x0041, B:22:0x0049), top: B:50:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    public final void h(View view, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, k kVar, j jVar, AnalyticsData analyticsData, String str) {
        int i2;
        int i3;
        view.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        kVar.getClass();
        jVar.getClass();
        try {
            if (view.isAttachedToWindow()) {
                String string = str != null ? StringsKt.u0(str).toString() : null;
                if (string == null) {
                    string = "";
                }
                boolean z = false;
                if (string.length() <= 0) {
                    i2 = f0.a(iFeatureFlags).f30323c;
                    if (i2 > 0 || sharedPreferences.getInt("toing_pcc_tooltip_lifetime_v1", 0) < i2) {
                        z = true;
                    }
                } else {
                    Set<String> stringSet = sharedPreferences.getStringSet("toing_pcc_tooltip_shown_listing_session_ids_v1", null);
                    if (stringSet == null) {
                        stringSet = EmptySet.f87282a;
                    }
                    if (!stringSet.contains(string)) {
                        i2 = f0.a(iFeatureFlags).f30323c;
                        if (i2 > 0) {
                            z = true;
                        } else {
                            z = true;
                        }
                    }
                }
                if (z) {
                    View viewD = d(view);
                    if ((viewD == null || viewD == view) && view.isAttachedToWindow() && (i3 = view.getContext().getResources().getDisplayMetrics().heightPixels) > 0) {
                        float f2 = i3;
                        float f3 = 0.35f * f2;
                        float f4 = f2 * 0.65f;
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        float height = (view.getHeight() / 2.0f) + iArr[1];
                        if (f3 <= height && height <= f4 && a(view)) {
                            g(view, sharedPreferences, iFeatureFlags, kVar, jVar, analyticsData, str);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            w.l("ToingPriceComparisonTooltip", e2);
        }
    }
}
