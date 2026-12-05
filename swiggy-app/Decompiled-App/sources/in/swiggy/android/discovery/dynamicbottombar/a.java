package in.swiggy.android.discovery.dynamicbottombar;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.asynclayoutinflater.view.f;
import androidx.camera.camera2.internal.l2;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.commonapp.databinding.r4;
import in.swiggy.android.commonapp.h;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.compose.search.result.filters.v;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menupage.fragment.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f41797a;
    public final ViewGroup b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f41798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f41799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f41800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f41801f;

    public a(ViewGroup viewGroup, ViewGroup viewGroup2, boolean z, Function0 function0) {
        viewGroup.getClass();
        viewGroup2.getClass();
        this.f41797a = viewGroup;
        this.b = viewGroup2;
        this.f41798c = z;
        this.f41799d = function0;
    }

    public final void a(View view, DynamicBottomBar dynamicBottomBar) {
        if (this.b.getId() != h.dineout_l1_bottom_bar_container) {
            return;
        }
        ThemeType themeType = ((Boolean) this.f41799d.invoke()).booleanValue() ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
        Context context = view.getContext();
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = u.k0(themeType, context).obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.colorBackgroundPrimary});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        view.setBackgroundColor(color);
        dynamicBottomBar.setBackgroundColorOverride(Integer.valueOf(color));
        dynamicBottomBar.setDineoutThemeType(themeType);
    }

    public final DynamicBottomBar b() {
        View childAt;
        ViewGroup viewGroup = this.b;
        if (viewGroup.getChildCount() > 0 && (childAt = viewGroup.getChildAt(0)) != null) {
            return (DynamicBottomBar) childAt.findViewById(h.dynamic_bottom_bar_async_item);
        }
        return null;
    }

    public final void c(View view, in.swiggy.android.bottombar.e eVar, in.swiggy.android.feature.bottombar.a aVar) {
        r4 r4VarZ = r4.Z(view);
        r4VarZ.a0(aVar);
        DynamicBottomBar dynamicBottomBar = r4VarZ.x;
        dynamicBottomBar.getClass();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ViewGroup viewGroup2 = this.b;
        viewGroup2.removeAllViews();
        viewGroup2.addView(view);
        dynamicBottomBar.setDataModel(eVar);
        a(view, dynamicBottomBar);
    }

    public final void d(in.swiggy.android.feature.bottombar.a aVar) {
        aVar.getClass();
        if (this.f41800e != null) {
            return;
        }
        aVar.b.f(this.f41798c);
        ViewGroup viewGroup = this.b;
        aVar.f47761c.f((viewGroup.getId() == h.dineout_l1_bottom_bar_container ? 0 : Float.valueOf(g.j(3.0f, viewGroup.getContext()))).intValue());
        f fVar = new f(viewGroup.getContext());
        this.f41800e = fVar;
        fVar.a(i.layout_dynamic_bottom_bar_async_item, this.f41797a, new com.phonepe.intent.sdk.api.c(5, this, aVar));
    }

    public final void e(in.swiggy.android.bottombar.e eVar, in.swiggy.android.feature.bottombar.a aVar, v vVar) {
        aVar.getClass();
        DynamicBottomBar dynamicBottomBarB = b();
        ViewGroup viewGroup = this.b;
        if (dynamicBottomBarB != null) {
            dynamicBottomBarB.setDataModel(eVar);
            View childAt = viewGroup.getChildAt(0);
            childAt.getClass();
            a(childAt, dynamicBottomBarB);
            vVar.invoke();
            return;
        }
        this.f41800e = new f(viewGroup.getContext());
        viewGroup.removeAllViews();
        f fVar = this.f41800e;
        if (fVar != null) {
            fVar.a(i.layout_dynamic_bottom_bar_async_item, null, new l2(this, eVar, aVar, vVar));
        }
    }

    public final void f(int i2, boolean z) {
        if (z) {
            DynamicBottomBar dynamicBottomBarB = b();
            if (dynamicBottomBarB != null) {
                dynamicBottomBarB.g(i2);
                return;
            }
            return;
        }
        DynamicBottomBar dynamicBottomBarB2 = b();
        if (dynamicBottomBarB2 != null) {
            dynamicBottomBarB2.setSelectedTab(i2);
        }
    }
}
