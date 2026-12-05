package in.swiggy.android.food.pmm;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import in.swiggy.android.dls.q;
import in.swiggy.dls.componentkit.searchbar.SearchBarItem;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class AiSearchPmmSearchBarView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchBarItem f51014a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSearchPmmSearchBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        SearchBarItem searchBarItem = new SearchBarItem(new ContextThemeWrapper(context, q.Theme_Swiggy_Storefront_Light), null);
        addView(searchBarItem, new FrameLayout.LayoutParams(-1, -1));
        this.f51014a = searchBarItem;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AiSearchPmmSearchBarView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ AiSearchPmmSearchBarView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
