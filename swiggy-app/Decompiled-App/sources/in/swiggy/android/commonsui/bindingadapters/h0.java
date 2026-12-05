package in.swiggy.android.commonsui.bindingadapters;

import android.widget.TextView;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import java.util.Collection;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes4.dex */
public final class h0 extends androidx.viewpager2.widget.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32180a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f32181c;

    public h0(DotIndicator dotIndicator, ViewPager2 viewPager2) {
        this.f32180a = 4;
        dotIndicator.getClass();
        viewPager2.getClass();
        this.b = dotIndicator;
        this.f32181c = viewPager2;
        int currentItem = viewPager2.getCurrentItem();
        in.swiggy.android.commons.utils.interpolator.a aVar = DotIndicator.f79850j;
        dotIndicator.f(currentItem, false);
    }

    @Override // androidx.viewpager2.widget.j
    public void a(int i2) {
        int i3 = this.f32180a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                ((Ref$BooleanRef) obj).f87424a = i2 == 2 || i2 == 1;
                break;
            case 1:
                if (i2 == 1 && !((ViewPager2) this.f32181c).e()) {
                    in.swiggy.android.instamartcommons.imReels.fragment.f fVar = ImReelsFragment.b2;
                    in.swiggy.android.instamartcommons.imReels.sneakpeek.b bVarB1 = ((ImReelsFragment) obj).B1();
                    if (!bVarB1.n) {
                        ViewPager2 viewPager2 = bVarB1.f55218j;
                        if (viewPager2 == null || !viewPager2.e()) {
                            bVarB1.p = true;
                            bVarB1.f55221m = false;
                            bVarB1.b();
                        }
                        break;
                    }
                }
                break;
        }
    }

    @Override // androidx.viewpager2.widget.j
    public final void c(int i2) {
        int i3 = this.f32180a;
        Object obj = this.f32181c;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj2;
                if (ref$BooleanRef.f87424a) {
                    ((androidx.databinding.i) obj).b();
                    ref$BooleanRef.f87424a = false;
                }
                break;
            case 1:
                in.swiggy.android.instamartcommons.imReels.fragment.f fVar = ImReelsFragment.b2;
                in.swiggy.android.instamartcommons.imReels.sneakpeek.b bVarB1 = ((ImReelsFragment) obj2).B1();
                if (!bVarB1.n && i2 != 0) {
                    bVarB1.f55221m = false;
                    bVarB1.b();
                }
                break;
            case 2:
                in.swiggy.android.mxn.grid.viewmodels.a0 a0Var = (in.swiggy.android.mxn.grid.viewmodels.a0) obj2;
                if (a0Var.f59507d) {
                    i2 %= a0Var.b;
                }
                in.swiggy.android.commons.utils.interpolator.a aVar = DotIndicator.f79850j;
                ((DotIndicator) obj).f(i2, false);
                break;
            case 3:
                Object tag = ((ViewPager2) obj2).getTag(-201);
                if (tag != null && (tag instanceof Collection)) {
                    Collection collection = (Collection) tag;
                    if (!collection.isEmpty()) {
                        ((h) obj).b(i2 % collection.size());
                        break;
                    }
                }
                break;
            case 4:
                int currentItem = ((ViewPager2) obj).getCurrentItem();
                in.swiggy.android.commons.utils.interpolator.a aVar2 = DotIndicator.f79850j;
                ((DotIndicator) obj2).f(currentItem, false);
                break;
            default:
                d();
                break;
        }
    }

    public void d() {
        TextView textView = (TextView) this.b;
        ViewPager2 viewPager2 = (ViewPager2) this.f32181c;
        int currentItem = viewPager2.getCurrentItem() + 1;
        v0 adapter = viewPager2.getAdapter();
        textView.setText(currentItem + RemoteSettings.FORWARD_SLASH_STRING + (adapter != null ? Integer.valueOf(adapter.e()) : null));
    }

    public h0(TextView textView, ViewPager2 viewPager2) {
        this.f32180a = 5;
        textView.getClass();
        viewPager2.getClass();
        this.b = textView;
        this.f32181c = viewPager2;
        d();
    }

    public /* synthetic */ h0(int i2, Object obj, Object obj2) {
        this.f32180a = i2;
        this.b = obj;
        this.f32181c = obj2;
    }
}
