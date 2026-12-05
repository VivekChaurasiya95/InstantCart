package in.swiggy.android.mvvm.viewpager;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.viewpager.widget.ViewPager;
import in.swiggy.android.mvvm.c;
import in.swiggy.android.mvvm.recyclerview.adapter.d;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f58245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f58246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayoutInflater f58247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f58248f;

    @Override // androidx.viewpager.widget.a
    public final void a(ViewPager viewPager, Object obj) {
        viewPager.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.a
    public final int b() {
        List list = this.f58248f;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.a
    public final int c() {
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public final Object d(ViewPager viewPager, int i2) {
        int i3;
        int i4;
        HashMap map = this.f58245c;
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) this.f58248f.get(i2);
        if (aVar instanceof c) {
            Class cls = ((c) aVar).f57534a;
            i3 = ((in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(cls)).b;
            i4 = ((in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(cls)).f57892a;
        } else {
            Class<?> cls2 = aVar.getClass();
            i3 = ((in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(cls2)).b;
            i4 = ((in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(cls2)).f57892a;
        }
        z zVarD = h.d(this.f58247e, i3, viewPager, false, null);
        zVarD.N(i4, aVar);
        View view = zVarD.f10142e;
        aVar.init();
        if (this.f58246d != null) {
            view.setOnClickListener(new a(this, aVar, i2));
        }
        zVarD.j();
        view.setTag("position" + i2);
        viewPager.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.a
    public final boolean e(View view, Object obj) {
        return view == obj;
    }
}
