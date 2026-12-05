package in.swiggy.android.imshoppinglist.fragments;

import androidx.activity.i0;
import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53067a;
    public final /* synthetic */ ShoppingListResultsFragment b;

    public /* synthetic */ f(ShoppingListResultsFragment shoppingListResultsFragment, int i2) {
        this.f53067a = i2;
        this.b = shoppingListResultsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        i0 onBackPressedDispatcher;
        int i2 = this.f53067a;
        ShoppingListResultsFragment shoppingListResultsFragment = this.b;
        switch (i2) {
            case 0:
                int i3 = ShoppingListResultsFragment.y1;
                return new in.swiggy.android.commonsui.lifecycle.a(shoppingListResultsFragment);
            default:
                int i4 = ShoppingListResultsFragment.y1;
                FragmentActivity activity = shoppingListResultsFragment.getActivity();
                if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                    onBackPressedDispatcher.c();
                }
                return Unit.f87273a;
        }
    }
}
