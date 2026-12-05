package in.swiggy.dls.do_component_kit.pagesection;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.h;
import in.swiggy.android.widget.multisizemxn.item.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends TabLayout {
    public int R;
    public boolean S;
    public final Handler T;
    public final e U;
    public Function1 V;
    public Function1 W;
    public Function2 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        context.getClass();
        this.T = new Handler(Looper.getMainLooper());
        this.U = new e(this, 21);
    }

    public final Function1<Integer, Unit> getOnDisabledTabClicked() {
        return this.W;
    }

    public final Function2<Integer, Integer, Unit> getScrollListener() {
        return this.c0;
    }

    @Override // com.google.android.material.tabs.TabLayout
    public final void n(h hVar) {
        if (hVar != null) {
            int i2 = hVar.f22451a;
            Function1 function1 = this.V;
            if (function1 != null && ((Boolean) function1.invoke(Integer.valueOf(i2))).booleanValue()) {
                Function1 function2 = this.W;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(i2));
                    return;
                }
                return;
            }
        }
        o(hVar, true);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        if (!this.S) {
            this.S = true;
            Function2 function2 = this.c0;
            if (function2 != null) {
                function2.invoke(1, Integer.valueOf(i2));
            }
        }
        this.R = getScrollX();
        e eVar = this.U;
        if (eVar == null) {
            Intrinsics.l("checkIdleRunnable");
            throw null;
        }
        Handler handler = this.T;
        handler.removeCallbacks(eVar);
        handler.postDelayed(eVar, 100L);
    }

    public final void setOnDisabledTabClicked(Function1<? super Integer, Unit> function1) {
        this.W = function1;
    }

    public final void setScrollListener(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.c0 = function2;
    }

    public final void setTabDisabled(Function1<? super Integer, Boolean> function1) {
        this.V = function1;
    }
}
