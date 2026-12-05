package in.swiggy.android.commonsui.bindingadapters;

import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends androidx.viewpager2.widget.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32175a = 2;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f32176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32177d;

    public f0(ViewPager2 viewPager2, in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar, in.swiggy.android.track.v4.service.l lVar) {
        this.f32176c = viewPager2;
        this.f32177d = hVar;
        this.b = lVar;
    }

    @Override // androidx.viewpager2.widget.j
    public void a(int i2) {
        int i3 = this.f32175a;
        Object obj = this.f32177d;
        ViewPager2 viewPager2 = this.f32176c;
        switch (i3) {
            case 0:
                in.swiggy.android.commonsui.ui.binding.b bVar = (in.swiggy.android.commonsui.ui.binding.b) obj;
                if (i2 == 0 && bVar.f32405h > 1) {
                    int currentItem = viewPager2.getCurrentItem();
                    int i4 = bVar.f32405h;
                    if (currentItem == i4 - 1) {
                        viewPager2.i(1, false);
                        bVar.p = true;
                    } else if (currentItem == 0) {
                        viewPager2.i(i4 - 2, false);
                        bVar.p = true;
                    }
                    break;
                }
                break;
            case 2:
                if (i2 == 0) {
                    viewPager2.post(new in.swiggy.android.track.v4.service.g(viewPager2, (in.swiggy.android.track.v4.viewmodels.immersiveads.h) obj, (in.swiggy.android.track.v4.service.l) this.b));
                }
                break;
        }
    }

    @Override // androidx.viewpager2.widget.j
    public void c(int i2) {
        int i3 = this.f32175a;
        Object obj = this.f32177d;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                Function1 function1 = (Function1) obj2;
                in.swiggy.android.commonsui.ui.binding.b bVar = (in.swiggy.android.commonsui.ui.binding.b) obj;
                int i4 = bVar.f32405h;
                if (i4 <= 1) {
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(i2));
                    }
                    break;
                } else if (i2 != 0 && i2 != i4 - 1) {
                    if (bVar.p) {
                        bVar.p = false;
                    } else if (function1 != null) {
                        function1.invoke(Integer.valueOf(i2 - 1));
                    }
                    break;
                }
                break;
            case 1:
                Function1 function2 = (Function1) obj2;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(i2));
                }
                Haptic haptic = (Haptic) obj;
                if (haptic != null) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(this.f32176c, haptic);
                }
                break;
        }
    }

    public f0(in.swiggy.android.commonsui.ui.binding.b bVar, ViewPager2 viewPager2, Function1 function1) {
        this.f32177d = bVar;
        this.f32176c = viewPager2;
        this.b = function1;
    }

    public f0(in.swiggy.android.feature.print.viewmodels.u uVar, Haptic haptic, ViewPager2 viewPager2) {
        this.b = uVar;
        this.f32177d = haptic;
        this.f32176c = viewPager2;
    }
}
