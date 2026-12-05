package in.swiggy.android.commonsui.ui.binding;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.z;
import androidx.viewpager.widget.ViewPager;
import in.swiggy.android.commons.utils.w;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f32411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f32412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f32413e;

    public c(Context context, HashMap map, List list) {
        context.getClass();
        map.getClass();
        this.f32411c = map;
        this.f32412d = list;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        layoutInflaterFrom.getClass();
        this.f32413e = layoutInflaterFrom;
    }

    @Override // androidx.viewpager.widget.a
    public final void a(ViewPager viewPager, Object obj) {
        viewPager.getClass();
        obj.getClass();
        viewPager.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.a
    public final int b() {
        List list = this.f32412d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.a
    public final Object d(ViewPager viewPager, int i2) {
        int i3;
        int i4;
        List list = this.f32412d;
        if (list == null) {
            return 0;
        }
        Object obj = list.get(i2);
        boolean z = obj instanceof in.swiggy.android.mvvm.c;
        HashMap map = this.f32411c;
        if (z) {
            Class cls = ((in.swiggy.android.mvvm.c) obj).f57534a;
            in.swiggy.android.mvvm.recyclerview.adapter.a aVar = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(cls);
            if (aVar != null) {
                i4 = aVar.b;
                i3 = aVar.f57892a;
            } else {
                w.l("BindingViewPagerAdapter", new Exception(androidx.compose.ui.unit.a.m(cls, "View Mapper could not find value for key in generic dummy view model ")));
                i4 = 0;
                i3 = 0;
            }
        } else {
            in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(obj.getClass());
            if (aVar2 != null) {
                int i5 = aVar2.b;
                i3 = aVar2.f57892a;
                i4 = i5;
            } else {
                w.l("BindingViewPagerAdapter", new Exception("View Mapper could not find value for key " + q.a(obj.getClass())));
                i4 = 0;
                i3 = 0;
            }
        }
        z zVarD = androidx.databinding.h.d(this.f32413e, i4, viewPager, false, null);
        if (obj instanceof in.swiggy.android.mvvm.base.a) {
            ((in.swiggy.android.mvvm.base.a) obj).init();
        }
        if (zVarD != null) {
            zVarD.N(i3, obj);
        }
        if (zVarD != null) {
            zVarD.j();
        }
        viewPager.addView(zVarD.f10142e);
        View view = zVarD.f10142e;
        view.getClass();
        return view;
    }

    @Override // androidx.viewpager.widget.a
    public final boolean e(View view, Object obj) {
        view.getClass();
        obj.getClass();
        return view == obj;
    }
}
