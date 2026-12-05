package in.swiggy.dls.componentkit.view.recycler;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.concurrent.futures.q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.p0;
import kotlin.Metadata;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class AutoScrollRecyclerView extends RecyclerView implements View.OnTouchListener {
    public static final /* synthetic */ int v2 = 0;
    public boolean p2;
    public final q q2;
    public u1 r2;
    public long s2;
    public boolean t2;
    public int u2;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/dls/componentkit/view/recycler/AutoScrollRecyclerView$SwipeDirection;", "", "<init>", "(Ljava/lang/String;I)V", "SWIPE_RIGHT", "SWIPE_LEFT", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum SwipeDirection {
        SWIPE_RIGHT,
        SWIPE_LEFT;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoScrollRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.q2 = n.a(o0.f88175a);
        this.s2 = 3000L;
        this.t2 = true;
        this.u2 = -1;
    }

    public final void D0() {
        setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        setOnFlingListener(null);
        setOnTouchListener(this);
    }

    public final void E0() {
        u1 u1Var = this.r2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.r2 = null;
    }

    public final void F0() {
        u1 u1Var = this.r2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.r2 = n.w(this.q2, null, null, new AutoScrollRecyclerView$startAutoScroll$1(this, null), 3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getOnFlingListener() instanceof p0) {
            return;
        }
        new p0().b(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        E0();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 2) {
            this.p2 = true;
        } else if ((numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 1)) {
            this.p2 = false;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void y0(int i2) {
        Context context = getContext();
        context.getClass();
        b bVar = new b(context, this.t2);
        bVar.f11538a = i2;
        d1 layoutManager = getLayoutManager();
        if (layoutManager != null) {
            layoutManager.O0(bVar);
        }
    }
}
