package in.swiggy.android.bottombar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import com.google.android.exoplayer2.ui.f0;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes3.dex */
public final class DynamicBottomBar extends LinearLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f30774h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f30775a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f30777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f30778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ThemeType f30779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30780g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicBottomBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f30777d = new ArrayList();
        setOrientation(0);
        setOnApplyWindowInsetsListener(null);
        setPadding(0, 0, 0, 0);
    }

    public static void e(int i2, j jVar, int i3, View view, boolean z) {
        String str;
        in.swiggy.android.dls.a aVar = jVar.f30811i;
        if (aVar == null || (str = aVar.f43904a) == null) {
            str = jVar.f30804a;
        }
        String str2 = str + ", Tab " + (i2 + 1) + " of " + i3 + (z ? " is selected" : "");
        if (view != null) {
            view.setContentDescription(str2);
        }
    }

    public final void b(int i2) {
        List list;
        List list2;
        Object systemService = getContext().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        boolean z = accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
        e eVar = this.f30775a;
        int size = (eVar == null || (list2 = eVar.f30799a) == null) ? 0 : list2.size();
        e eVar2 = this.f30775a;
        if (eVar2 != null && (list = eVar2.f30799a) != null) {
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                j jVar = (j) obj;
                d dVar = (d) CollectionsKt.W(i3, this.f30777d);
                if (dVar != null) {
                    ObservableBoolean observableBoolean = dVar.s;
                    ObservableField observableField = dVar.o;
                    ObservableField observableField2 = dVar.f30798m;
                    ObservableField observableField3 = dVar.f30789d;
                    View childAt = getChildAt(i3);
                    int i5 = this.b;
                    ObservableField observableField4 = dVar.f30790e;
                    if (i3 == i5) {
                        observableField4.f(jVar.f30807e);
                        observableField3.f(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(jVar.f30805c, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                        observableField2.f(jVar.f30815m);
                        observableField.f(jVar.p);
                        observableBoolean.f(z);
                        e(i3, jVar, size, childAt, true);
                        if (!this.f30776c) {
                            jVar.o.invoke(Integer.valueOf(i2));
                        }
                    } else {
                        observableField4.f(jVar.f30806d);
                        observableField3.f(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(jVar.b, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                        observableField2.f(jVar.n);
                        observableField.f(jVar.q);
                        observableBoolean.f(false);
                        e(i3, jVar, size, childAt, false);
                    }
                }
                i3 = i4;
            }
        }
        this.f30776c = false;
        f();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    public final void c() {
        List list;
        j jVar;
        List list2;
        j jVar2;
        List list3;
        e eVar = this.f30775a;
        if (eVar != null && (list3 = eVar.f30799a) != null) {
        }
        e eVar2 = this.f30775a;
        boolean zE = Intrinsics.e((eVar2 == null || (list2 = eVar2.f30799a) == null || (jVar2 = (j) CollectionsKt.W(this.b, list2)) == null) ? null : jVar2.C, Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_DARK.INSTANCE);
        ThemeType themeType = this.f30779f;
        if (themeType == null) {
            boolean z = this.f30780g;
            if (!z && !zE) {
                themeType = ThemeType.LIGHT;
            } else if (z) {
                themeType = ThemeType.GOURMET_DARK;
            } else {
                e eVar3 = this.f30775a;
                if (Intrinsics.e((eVar3 == null || (list = eVar3.f30799a) == null || (jVar = (j) CollectionsKt.W(this.b, list)) == null) ? null : jVar.E, Layout.Theme.ThemeInfo.ThemeVariant.THEME_VARIANT_GOURMET.INSTANCE)) {
                    themeType = ThemeType.GOURMET_DARK;
                } else {
                    themeType = ThemeType.DARK;
                }
            }
        }
        Context context = getContext();
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = u.k0(themeType, context).obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.colorBackgroundPrimary});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        Integer num = this.f30778e;
        if (num != null) {
            color = num.intValue();
        }
        setBackgroundColor(color);
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.setBackgroundColor(color);
        }
        Iterator it = this.f30777d.iterator();
        while (it.hasNext()) {
            ((d) it.next()).r.f(themeType);
        }
        if (zE) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            setLayoutParams(marginLayoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            layoutParams2.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.topMargin = getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_2dp);
            setLayoutParams(marginLayoutParams2);
        }
        f();
    }

    public final void d(int i2, boolean z) {
        e eVar;
        List list;
        j jVar;
        Function0 function0;
        f fVar;
        List list2;
        List list3;
        int i3 = this.b;
        boolean z2 = i2 == i3;
        e eVar2 = this.f30775a;
        j jVar2 = null;
        j jVar3 = (eVar2 == null || (list3 = eVar2.f30799a) == null) ? null : (j) CollectionsKt.W(i2, list3);
        e eVar3 = this.f30775a;
        if (eVar3 != null && (list2 = eVar3.f30799a) != null) {
            jVar2 = (j) CollectionsKt.W(i3, list2);
        }
        e eVar4 = this.f30775a;
        if (eVar4 != null && (fVar = eVar4.f30800c) != null) {
            fVar.h(jVar3, i2, jVar2);
        }
        if (z) {
            return;
        }
        int i4 = this.b;
        this.b = i2;
        b(i4);
        c();
        if (!z2 || (eVar = this.f30775a) == null || (list = eVar.f30799a) == null || (jVar = (j) CollectionsKt.W(i2, list)) == null || (function0 = jVar.D) == null) {
            return;
        }
        function0.invoke();
    }

    public final void f() {
        int color = this.f30780g ? Color.parseColor("#FDD06D") : 0;
        int i2 = 0;
        for (Object obj : this.f30777d) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ((d) obj).t.f(i2 == this.b ? color : 0);
            i2 = i3;
        }
    }

    public final void g(int i2) {
        this.b = i2;
    }

    public final Integer getBackgroundColorOverride() {
        return this.f30778e;
    }

    public final e getDataModel() {
        return this.f30775a;
    }

    public final ThemeType getDineoutThemeType() {
        return this.f30779f;
    }

    public final void setBackgroundColorOverride(Integer num) {
        this.f30778e = num;
        if (num != null) {
            setBackgroundColor(num.intValue());
        }
    }

    public final void setDataModel(e eVar) {
        List list;
        String str;
        int i2;
        z zVar;
        j jVar;
        f fVar;
        List list2;
        List list3;
        if (eVar == null) {
            return;
        }
        this.f30775a = eVar;
        removeAllViews();
        ArrayList arrayList = this.f30777d;
        arrayList.clear();
        e eVar2 = this.f30775a;
        if (eVar2 != null && (list = eVar2.f30799a) != null) {
            Iterator it = list.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                j jVar2 = (j) next;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                String str2 = jVar2.f30804a;
                in.swiggy.android.dls.a aVar = jVar2.f30811i;
                if (aVar == null || (str = aVar.f43904a) == null) {
                    str = str2;
                }
                String str3 = aVar != null ? aVar.b : null;
                ObservableField observableField = new ObservableField(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(i3 == this.b ? jVar2.f30805c : jVar2.b, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                int i5 = this.b;
                ObservableField observableField2 = new ObservableField(i3 == i5 ? jVar2.f30807e : jVar2.f30806d);
                in.swiggy.android.dls.imageloading.h hVar = jVar2.f30809g;
                in.swiggy.android.dls.imageloading.g gVar = jVar2.f30810h;
                Drawable drawable = jVar2.f30808f;
                Iterator it2 = it;
                ObservableInt observableInt = new ObservableInt(8);
                boolean z = jVar2.f30813k;
                CreativeType creativeType = jVar2.f30814l;
                boolean z2 = jVar2.f30812j;
                ObservableField observableField3 = new ObservableField(jVar2.f30815m);
                ObservableField observableField4 = new ObservableField(i3 == i5 ? jVar2.p : jVar2.q);
                e eVar3 = this.f30775a;
                d dVar = new d(str2, str, str3, observableField, observableField2, hVar, gVar, drawable, observableInt, creativeType, z2, z, observableField3, eVar3 != null ? eVar3.b : false, observableField4, jVar2.A);
                BottomBarType bottomBarType = jVar2.s;
                if (bottomBarType == BottomBarType.TYPE_FULL_IMAGE) {
                    int i6 = in.swiggy.android.bottombar.databinding.e.C;
                    androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                    in.swiggy.android.bottombar.databinding.e eVar4 = (in.swiggy.android.bottombar.databinding.e) z.s(layoutInflaterFrom, r.dynamic_bottom_bar_item_full_image, this, false, null);
                    eVar4.Z(dVar);
                    ConstraintLayout constraintLayout = eVar4.x;
                    constraintLayout.setAlpha(1.0f);
                    constraintLayout.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i2 = 0;
                    zVar = eVar4;
                } else if (bottomBarType == BottomBarType.TYPE_FLICKER) {
                    int i7 = in.swiggy.android.bottombar.databinding.a.C;
                    androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                    i2 = 0;
                    in.swiggy.android.bottombar.databinding.a aVar2 = (in.swiggy.android.bottombar.databinding.a) z.s(layoutInflaterFrom, r.dynamic_bottom_bar_image_item_full, this, false, null);
                    aVar2.Z(dVar);
                    ConstraintLayout constraintLayout2 = aVar2.x;
                    constraintLayout2.setAlpha(1.0f);
                    constraintLayout2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    zVar = aVar2;
                } else {
                    i2 = 0;
                    int i8 = in.swiggy.android.bottombar.databinding.c.F;
                    androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl3 = androidx.databinding.h.f10124a;
                    in.swiggy.android.bottombar.databinding.c cVar = (in.swiggy.android.bottombar.databinding.c) z.s(layoutInflaterFrom, r.dynamic_bottom_bar_item, this, false, null);
                    cVar.Z(dVar);
                    ConstraintLayout constraintLayout3 = cVar.y;
                    constraintLayout3.setAlpha(1.0f);
                    constraintLayout3.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    zVar = cVar;
                }
                View view = zVar.f10142e;
                arrayList.add(dVar);
                view.setLayoutParams(new LinearLayout.LayoutParams(i2, -1, 1.0f));
                addView(view);
                e eVar5 = this.f30775a;
                j jVar3 = (eVar5 == null || (list3 = eVar5.f30799a) == null) ? null : (j) CollectionsKt.W(i3, list3);
                e eVar6 = this.f30775a;
                if (eVar6 == null || (list2 = eVar6.f30799a) == null) {
                    jVar = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    int i9 = 0;
                    for (Object obj : list2) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            a0.p();
                            throw null;
                        }
                        if (i9 == this.b) {
                            arrayList2.add(obj);
                        }
                        i9 = i10;
                    }
                    jVar = (j) CollectionsKt.firstOrNull(arrayList2);
                }
                e eVar7 = this.f30775a;
                if (eVar7 != null && (fVar = eVar7.f30800c) != null) {
                    fVar.i(jVar3, i3, jVar);
                }
                i3 = i4;
                it = it2;
            }
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            childAt.setBackground(new RippleDrawable(ColorStateList.valueOf(getContext().getColor(in.swiggy.android.commonsui.ui.f.ten_percent_black)), null, null));
            childAt.setHapticFeedbackEnabled(false);
            childAt.setOnClickListener(new f0(this, i11, 1));
            e eVar8 = this.f30775a;
            if (eVar8 != null && eVar8.b) {
                childAt.setOnLongClickListener(new n());
            }
        }
        if (this.f30779f != null) {
            c();
        }
    }

    public final void setDineoutThemeType(ThemeType themeType) {
        if (this.f30779f == themeType) {
            return;
        }
        this.f30779f = themeType;
        c();
    }

    public final void setForcedDarkMode(boolean z) {
        this.f30780g = z;
        c();
    }

    public final void setSelectedTab(int i2) {
        int i3 = this.b;
        this.f30776c = true;
        this.b = i2;
        b(i3);
        c();
    }

    public final void setVisibilityToVisibleWithTabsAnimation(boolean z) {
        if (z) {
            e eVar = this.f30775a;
            List list = eVar != null ? eVar.f30799a : null;
            if (list != null && !list.isEmpty()) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    ViewGroup viewGroup = (ViewGroup) getChildAt(i2).findViewById(q.item_container);
                    if (i2 != 0) {
                        viewGroup.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        viewGroup.setTranslationX(getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                        viewGroup.animate().withStartAction(new com.appsflyer.internal.i(this, 28)).setStartDelay(((long) i2) * 100).translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).alpha(1.0f).setDuration(600L).setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f)).getClass();
                    } else {
                        setVisibility(0);
                        viewGroup.setAlpha(1.0f);
                        viewGroup.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                }
                return;
            }
        }
        setVisibility(z ? 0 : 8);
    }

    public /* synthetic */ DynamicBottomBar(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
