package in.swiggy.android.view.appbar;

import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68201a;
    public final /* synthetic */ CustomAppBarLayout b;

    public /* synthetic */ a(CustomAppBarLayout customAppBarLayout, int i2) {
        this.f68201a = i2;
        this.b = customAppBarLayout;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f68201a;
        CustomAppBarLayout customAppBarLayout = this.b;
        switch (i2) {
            case 0:
                int i3 = CustomAppBarLayout.o;
                obj.getClass();
                float fFloatValue = ((Float) obj).floatValue();
                customAppBarLayout.setTranslationY(fFloatValue);
                androidx.coordinatorlayout.widget.b behavior = customAppBarLayout.getBehavior();
                behavior.getClass();
                ViewGroup viewGroup = ((CustomAppBarLayout.CustomAppBarLayoutBehavior) behavior).b;
                if (viewGroup != null) {
                    viewGroup.setTranslationY(fFloatValue + customAppBarLayout.f68190e);
                }
                return Unit.f87273a;
            case 1:
                int i4 = CustomAppBarLayout.o;
                obj.getClass();
                CustomCollapsingToolBar customCollapsingToolBar = customAppBarLayout.b;
                if (customCollapsingToolBar != null) {
                    customCollapsingToolBar.setAlpha(((Float) obj).floatValue());
                }
                return Unit.f87273a;
            case 2:
                return CustomAppBarLayout.l(customAppBarLayout, obj);
            default:
                int i5 = CustomAppBarLayout.o;
                obj.getClass();
                CustomCollapsingToolBar customCollapsingToolBar2 = customAppBarLayout.b;
                if (customCollapsingToolBar2 != null) {
                    customCollapsingToolBar2.setAlpha(((Float) obj).floatValue());
                }
                return Unit.f87273a;
        }
    }
}
