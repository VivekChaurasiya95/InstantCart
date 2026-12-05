package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.view.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i0;
import androidx.recyclerview.widget.v0;
import in.swiggy.android.commonsui.view.adapters.PreCachingLayoutManager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public class SwiggyCommonRecyclerView extends RecyclerView {
    public boolean A2;
    public boolean B2;
    public boolean p2;
    public int q2;
    public int r2;
    public int s2;
    public int t2;
    public boolean u2;
    public boolean v2;
    public m w2;
    public boolean x2;
    public float y2;
    public boolean z2;

    public SwiggyCommonRecyclerView(Context context) {
        super(context);
        this.q2 = -1;
        this.u2 = false;
        this.v2 = false;
        this.w2 = null;
        this.x2 = false;
        this.y2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.z2 = true;
        this.A2 = true;
        this.B2 = false;
        if (isInEditMode()) {
            return;
        }
        E0(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContentLoading(boolean z) {
        int measuredWidth = 0;
        boolean z2 = z != this.v2;
        this.v2 = z;
        if (z2) {
            if (z && getAdapter() != null && getAdapter().e() > 0) {
                u0(0);
            }
            if (getLayoutManager() == null || !(getLayoutManager() instanceof in.swiggy.android.commonsui.view.adapters.a) || !this.x2 || this.y2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return;
            }
            Object obj = (in.swiggy.android.commonsui.view.adapters.a) getLayoutManager();
            if (!z) {
                ((PreCachingLayoutManager) obj).z1(0);
                return;
            }
            if (!((LinearLayoutManager) obj).q() || ((LinearLayoutManager) obj).p()) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) obj;
                if (linearLayoutManager.p() && !linearLayoutManager.q()) {
                    measuredWidth = getMeasuredWidth() * ((int) this.y2);
                }
            } else {
                measuredWidth = (int) (this.y2 * getMeasuredHeight());
            }
            ((PreCachingLayoutManager) obj).z1(measuredWidth);
        }
    }

    public final void E0(AttributeSet attributeSet) {
        setHasFixedSize(true);
        this.t2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView);
            int integer = typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_snapHelperGravity, -1);
            if (typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_snapCenter, false)) {
                new i0().b(this);
            } else if (integer != -1) {
                if (integer == 0) {
                    new com.github.rubensousa.gravitysnaphelper.b(8388611).b(this);
                } else if (integer == 1) {
                    new com.github.rubensousa.gravitysnaphelper.b(8388613).b(this);
                }
            }
            this.p2 = typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_interceptTouch, false);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_listenContentLoadingUpdates)) {
                this.u2 = typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_listenContentLoadingUpdates, false);
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_prelayoutExtraSpaceOnlyOnLoad)) {
                boolean z = typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_prelayoutExtraSpaceOnlyOnLoad, false);
                this.x2 = z;
                if (z) {
                    this.u2 = true;
                }
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_prelayoutExtraSpaceFraction)) {
                this.y2 = typedArrayObtainStyledAttributes.getFloat(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_prelayoutExtraSpaceFraction, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_clearPoolOnLoadingStatusChange)) {
                typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_clearPoolOnLoadingStatusChange, true);
            }
            this.z2 = typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonsui.ui.p.SwiggyCommonRecyclerView_listenAdapterChanges, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean N(int i2, int i3) {
        if (this.B2) {
            i2 = (int) (i2 * 0.7f);
            i3 = (int) (i3 * 0.7f);
        }
        return super.N(i2, i3);
    }

    public boolean getContentLoading() {
        return this.v2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m mVar = this.w2;
        if (mVar == null || mVar.isDisposed()) {
            return;
        }
        this.w2.dispose();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.p2) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int iA = in.swiggy.android.feature.egregiouscart.d.A(motionEvent);
        int iZ = in.swiggy.android.feature.egregiouscart.d.z(motionEvent);
        if (iA == 0) {
            this.q2 = motionEvent.getPointerId(0);
            this.r2 = (int) (motionEvent.getX() + 0.5f);
            this.s2 = (int) (motionEvent.getY() + 0.5f);
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (iA != 2) {
            if (iA != 5) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            this.q2 = motionEvent.getPointerId(iZ);
            this.r2 = (int) (motionEvent.getX(iZ) + 0.5f);
            this.s2 = (int) (motionEvent.getY(iZ) + 0.5f);
            return super.onInterceptTouchEvent(motionEvent);
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(this.q2);
        if (iFindPointerIndex >= 0) {
            int x = (int) (motionEvent.getX() + 0.5f);
            int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (getScrollState() == 1) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            int i2 = x - this.r2;
            int i3 = y - this.s2;
            boolean zP = getLayoutManager().p();
            boolean zQ = getLayoutManager().q();
            boolean z = zP && Math.abs(i2) > this.t2 && (Math.abs(i2) >= Math.abs(i3) || zQ);
            if (zQ && Math.abs(i3) > this.t2 && (Math.abs(i3) >= Math.abs(i2) || zP)) {
                z = true;
            }
            if (z && super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(v0 v0Var) {
        super.setAdapter(v0Var);
        if (this.z2 && (v0Var instanceof in.swiggy.android.mvvm.recyclerview.adapter.c)) {
            n nVar = new n(this);
            ArrayList arrayList = ((in.swiggy.android.mvvm.recyclerview.adapter.c) v0Var).f57898i;
            if (!arrayList.contains(nVar)) {
                arrayList.add(nVar);
            }
        }
        if (this.z2 && (v0Var instanceof in.swiggy.android.commonsui.ui.binding.a)) {
            Lazy lazy = ((in.swiggy.android.commonsui.ui.binding.a) v0Var).f32410m;
            o oVar = new o(this);
            if (((Set) lazy.getF87262a()).contains(oVar)) {
                return;
            }
            ((Set) lazy.getF87262a()).add(oVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(d1 d1Var) {
        int measuredWidth;
        super.setLayoutManager(d1Var);
        if (d1Var == 0 || !(d1Var instanceof in.swiggy.android.commonsui.view.adapters.a) || this.x2 || this.y2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        Object obj = (in.swiggy.android.commonsui.view.adapters.a) d1Var;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) obj;
        if (linearLayoutManager.q() && !linearLayoutManager.p()) {
            measuredWidth = (int) (this.y2 * getMeasuredHeight());
        } else if (!linearLayoutManager.p() || linearLayoutManager.q()) {
            measuredWidth = 0;
        } else {
            measuredWidth = getMeasuredWidth() * ((int) this.y2);
        }
        ((PreCachingLayoutManager) obj).z1(measuredWidth);
    }

    public void setReduceFling(boolean z) {
        this.B2 = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollingTouchSlop(int i2) {
        super.setScrollingTouchSlop(i2);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 == 0) {
            this.t2 = viewConfiguration.getScaledTouchSlop();
        } else {
            if (i2 != 1) {
                return;
            }
            Method method = y0.f10013a;
            this.t2 = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    @Override // android.view.View
    public final void setTag(int i2, Object obj) {
        super.setTag(i2, obj);
        if (i2 == -444) {
            this.A2 = ((Boolean) obj).booleanValue();
        }
    }

    public SwiggyCommonRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.q2 = -1;
        this.u2 = false;
        this.v2 = false;
        this.w2 = null;
        this.x2 = false;
        this.y2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.z2 = true;
        this.A2 = true;
        this.B2 = false;
        if (isInEditMode()) {
            return;
        }
        E0(attributeSet);
    }

    public SwiggyCommonRecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.q2 = -1;
        this.u2 = false;
        this.v2 = false;
        this.w2 = null;
        this.x2 = false;
        this.y2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.z2 = true;
        this.A2 = true;
        this.B2 = false;
        if (isInEditMode()) {
            return;
        }
        E0(attributeSet);
    }
}
