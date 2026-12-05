package in.swiggy.dls.componentkit.menuitem;

import android.animation.StateListAnimator;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81055a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ f(int i2, Function0 function0) {
        this.f81055a = i2;
        this.b = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f81055a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                int i3 = HorizontalDishItemCompact.f80928c;
                function0.invoke();
                break;
            case 1:
                int i4 = HorizontalDishItemCompact.f80928c;
                function0.invoke();
                break;
            case 2:
                int i5 = HorizontalMenuItem.n;
                function0.invoke();
                break;
            case 3:
                int i6 = HorizontalMenuItem.n;
                function0.invoke();
                break;
            case 4:
                int i7 = HorizontalMenuItemCompact.f80942c;
                function0.invoke();
                break;
            case 5:
                int i8 = HorizontalMenuItemCompact.f80942c;
                function0.invoke();
                break;
            case 6:
                int i9 = HorizontalMenuItemV2.f80945g;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 7:
                int i10 = RecommendedDishFirstRevampedItemToing.f80965g;
                function0.invoke();
                break;
            case 8:
                StateListAnimator stateListAnimator = RecommendedDishFirstRevampedItemToingBoldV2.n;
                function0.invoke();
                break;
            default:
                int i11 = RecommendedDishFirstRevampedItemToingV2.o;
                function0.invoke();
                break;
        }
    }
}
