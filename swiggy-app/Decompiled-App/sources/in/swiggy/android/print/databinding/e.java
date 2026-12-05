package in.swiggy.android.print.databinding;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import in.swiggy.android.apputils.v;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.print.viewmodels.r;
import in.swiggy.android.mxn.databinding.c1;
import in.swiggy.android.print.s;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z implements in.swiggy.android.print.generated.callback.a {
    public static final SparseIntArray G;
    public final SwiggyCommonRecyclerView A;
    public final View B;
    public r C;
    public final androidx.databinding.adapters.a D;
    public final c1 E;
    public long F;
    public final AppCompatCheckBox w;
    public final LinearLayout x;
    public final DlsTextView y;
    public final CardContainer z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(s.divider_above_checkbox, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, G);
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        CardContainer cardContainer = (CardContainer) objArrX[0];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[1];
        View view2 = (View) objArrX[5];
        this.w = appCompatCheckBox;
        this.x = linearLayout;
        this.y = dlsTextView;
        this.z = cardContainer;
        this.A = swiggyCommonRecyclerView;
        this.B = view2;
        this.F = -1L;
        appCompatCheckBox.setTag(null);
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        cardContainer.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        K(view);
        this.D = new androidx.databinding.adapters.a(this, 3);
        this.E = new c1(this, 18);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (r) obj;
        synchronized (this) {
            this.F |= 16;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.print.generated.callback.a
    public final Unit a() {
        ObservableBoolean observableBoolean;
        r rVar = this.C;
        if (rVar == null || (observableBoolean = rVar.f49839m) == null) {
            return null;
        }
        rVar.U3(!observableBoolean.b);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:47:0x009c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        int i2;
        boolean z2;
        q qVar;
        in.swiggy.android.dls.cardcontainer.a aVar;
        long j4;
        HashMap map;
        in.swiggy.android.commonsui.ui.binding.a aVar2;
        int iMakeMeasureSpec;
        in.swiggy.android.dls.cardcontainer.a aVar3;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        r rVar = this.C;
        if ((63 & j2) != 0) {
            if ((j2 & 49) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = rVar != null ? rVar.f49838l : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 50) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = rVar != null ? rVar.f49839m : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 48) == 0 || rVar == null) {
                j3 = 52;
                aVar3 = null;
            } else {
                j3 = 52;
                aVar3 = new in.swiggy.android.dls.cardcontainer.a(new k(CardThemeColor.COLOR_BACKGROUND_SECONDARY), in.swiggy.android.dls.cardcontainer.f.f44051l, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
            }
            if ((j2 & j3) != 0) {
                qVar = rVar != null ? rVar.f49834h : null;
                T(2, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & 56) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean2 = rVar != null ? rVar.n : null;
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
            }
            aVar = aVar3;
        } else {
            j3 = 52;
            z = false;
            i2 = 0;
            z2 = false;
            qVar = null;
            aVar = null;
        }
        long j5 = j2 & 32;
        if (j5 != 0) {
            map = (HashMap) in.swiggy.android.feature.print.g.f49727d.getF87262a();
            j4 = 48;
        } else {
            j4 = 48;
            map = null;
        }
        if ((j2 & 50) != 0) {
            in.swiggy.android.utils.toolargetool.d.F(this.w, z2);
        }
        if ((j2 & 56) != 0) {
            this.w.setEnabled(z);
        }
        if (j5 != 0) {
            this.w.setOnCheckedChangeListener(this.D);
            com.facebook.appevents.c.o0(this.y, this.E);
            com.facebook.appevents.c.A0(this.A, map);
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.A;
            swiggyCommonRecyclerView.getClass();
            swiggyCommonRecyclerView.setLayoutManager(new LinearLayoutManager(swiggyCommonRecyclerView.getContext(), 1, false));
            this.A.setNestedScrollingEnabled(false);
            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = this.A;
            swiggyCommonRecyclerView2.getClass();
            swiggyCommonRecyclerView2.setItemAnimator(null);
        }
        if ((j2 & 49) != 0) {
            LinearLayout linearLayout = this.x;
            linearLayout.getClass();
            boolean z3 = i2 == 0;
            PathInterpolator pathInterpolator = new PathInterpolator(0.4f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f);
            try {
                Animator animator = (Animator) linearLayout.getTag(v.expand_fade_animator);
                if (animator != null) {
                    if (animator.isRunning()) {
                        animator.cancel();
                    }
                    animator.removeAllListeners();
                    if (animator instanceof AnimatorSet) {
                        Iterator<Animator> it = ((AnimatorSet) animator).getChildAnimations().iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            Animator next = it.next();
                            if (next instanceof ValueAnimator) {
                                ((ValueAnimator) next).removeAllUpdateListeners();
                            }
                            next.removeAllListeners();
                        }
                    }
                    linearLayout.setTag(v.expand_fade_animator, null);
                }
            } catch (Exception e2) {
                w.l("AnimationBindingAdapter", e2);
            }
            if (z3 && linearLayout.getVisibility() != 0) {
                linearLayout.setVisibility(0);
                View view = linearLayout.getParent() instanceof View ? (View) linearLayout.getParent() : null;
                if (view != null) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
                } else {
                    int width = linearLayout.getWidth();
                    iMakeMeasureSpec = width > 0 ? View.MeasureSpec.makeMeasureSpec(width, 1073741824) : 0;
                }
                linearLayout.measure(iMakeMeasureSpec, 0);
                int measuredHeight = linearLayout.getMeasuredHeight();
                linearLayout.getLayoutParams().height = 1;
                linearLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                linearLayout.requestLayout();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, measuredHeight);
                valueAnimatorOfInt.setInterpolator(pathInterpolator);
                valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(linearLayout, 1));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                objectAnimatorOfFloat.setInterpolator(pathInterpolator);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat);
                animatorSet.setDuration(220L);
                animatorSet.addListener(new in.swiggy.android.apputils.animation.a(linearLayout, 0));
                linearLayout.setTag(v.expand_fade_animator, animatorSet);
                animatorSet.start();
            } else if (!z3 && linearLayout.getVisibility() == 0) {
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(linearLayout.getMeasuredHeight(), 0);
                valueAnimatorOfInt2.setInterpolator(pathInterpolator);
                valueAnimatorOfInt2.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(linearLayout, 2));
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(valueAnimatorOfInt2, objectAnimatorOfFloat2);
                animatorSet2.setDuration(400L);
                animatorSet2.addListener(new in.swiggy.android.apputils.animation.a(linearLayout, 1));
                linearLayout.setTag(v.expand_fade_animator, animatorSet2);
                animatorSet2.start();
            }
        }
        if ((j2 & j4) != 0) {
            this.z.setDataModel(aVar);
        }
        if ((j2 & j3) != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = this.A;
            swiggyCommonRecyclerView3.getClass();
            qVar.getClass();
            if (swiggyCommonRecyclerView3.getAdapter() != null && (aVar2 = (in.swiggy.android.commonsui.ui.binding.a) swiggyCommonRecyclerView3.getAdapter()) != null) {
                aVar2.x(qVar);
            }
            swiggyCommonRecyclerView3.setTag(-201, qVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 32L;
        }
        C();
    }
}
