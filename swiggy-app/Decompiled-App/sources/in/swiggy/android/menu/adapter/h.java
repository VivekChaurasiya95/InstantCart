package in.swiggy.android.menu.adapter;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.swiperefreshlayout.widget.i;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.collection.j;
import in.swiggy.android.menu.header.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static PopupWindow f55660a;

    static {
        new WeakHashMap();
    }

    public static final void a(ViewGroup viewGroup, HashMap map, ObservableArrayList observableArrayList) {
        ArrayList<in.swiggy.android.mvvm.base.a> arrayList;
        viewGroup.getClass();
        map.getClass();
        if (observableArrayList != null) {
            try {
                arrayList = new ArrayList(observableArrayList);
            } catch (Exception e2) {
                w.l("MenuBindingAdapter", e2);
                return;
            }
        } else {
            arrayList = null;
        }
        viewGroup.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (arrayList != null) {
            for (in.swiggy.android.mvvm.base.a aVar : arrayList) {
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(aVar.getClass());
                if (aVar2 == null) {
                    aVar2 = null;
                }
                if (map.get(aVar.getClass()) == null) {
                    w.l("MenuBindingAdapter", new Exception("View Mapper could not find value for key " + q.a(aVar.getClass())));
                }
                z zVarD = aVar2 != null ? androidx.databinding.h.d(layoutInflaterFrom, aVar2.b, viewGroup, true, null) : null;
                if (aVar2 != null) {
                    int i2 = aVar2.f57892a;
                    if (zVarD != null) {
                        zVarD.N(i2, aVar);
                    }
                }
                if (zVarD != null) {
                    zVarD.j();
                }
            }
        }
    }

    public static final void b(ConstraintLayout constraintLayout, Function1 function1, boolean z, boolean z2) {
        constraintLayout.getClass();
        function1.getClass();
        if (z && z2) {
            constraintLayout.getViewTreeObserver().addOnGlobalLayoutListener(new in.swiggy.android.commonsui.bindingadapters.f(5, function1, constraintLayout));
        }
    }

    public static final void c(RecyclerView recyclerView, int i2, boolean z, int i3) {
        recyclerView.getClass();
        int dimensionPixelOffset = recyclerView.getContext().getResources().getDimensionPixelOffset(in.swiggy.android.commonsui.ui.g.dimen_160dp);
        if (z) {
            g(recyclerView, i3, -dimensionPixelOffset);
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !(layoutManager instanceof LinearLayoutManager)) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iQ = linearLayoutManager.Q();
        if (i3 < 0 || i3 >= iQ) {
            return;
        }
        linearLayoutManager.t1(i3, i2);
    }

    public static final void d(View view, boolean z, boolean z2, i iVar) {
        view.getClass();
        view.clearAnimation();
        if (z && view.getVisibility() == 0) {
            long j2 = z2 ? 100L : 200L;
            float f2 = z2 ? 12.0f : 26.0f;
            int i2 = z2 ? 3 : 4;
            Property property = View.TRANSLATION_X;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, -f2, f2);
            objectAnimatorOfFloat.setRepeatCount(i2);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.setDuration(j2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat2.setDuration(j2 / 2);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.f87429a = objectAnimatorOfFloat;
            e eVar = new e(ref$ObjectRef, objectAnimatorOfFloat, objectAnimatorOfFloat2, iVar, 0);
            objectAnimatorOfFloat.addListener(eVar);
            objectAnimatorOfFloat2.addListener(eVar);
            ObjectAnimator objectAnimator = (ObjectAnimator) ref$ObjectRef.f87429a;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
            view.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a(view, 13), 200L);
        }
    }

    public static final void e(View view, boolean z, r rVar) {
        view.getClass();
        view.clearAnimation();
        if (z && view.getVisibility() == 0) {
            Property property = View.TRANSLATION_X;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, -40.0f);
            objectAnimatorOfFloat.setStartDelay(400L);
            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f));
            objectAnimatorOfFloat.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 20.0f);
            objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
            objectAnimatorOfFloat2.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, -26.4f);
            objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f));
            objectAnimatorOfFloat3.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 20.0f);
            objectAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f));
            objectAnimatorOfFloat4.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, -13.2f);
            objectAnimatorOfFloat5.setInterpolator(new PathInterpolator(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f));
            objectAnimatorOfFloat5.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 20.0f);
            objectAnimatorOfFloat6.setInterpolator(new PathInterpolator(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f));
            objectAnimatorOfFloat6.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 6.6f);
            objectAnimatorOfFloat7.setInterpolator(new PathInterpolator(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f));
            objectAnimatorOfFloat7.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat8.setInterpolator(new PathInterpolator(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f));
            objectAnimatorOfFloat8.setDuration(100L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).before(objectAnimatorOfFloat2);
            animatorSet.play(objectAnimatorOfFloat2).before(objectAnimatorOfFloat3);
            animatorSet.play(objectAnimatorOfFloat3).before(objectAnimatorOfFloat4);
            animatorSet.play(objectAnimatorOfFloat4).before(objectAnimatorOfFloat5);
            animatorSet.play(objectAnimatorOfFloat5).before(objectAnimatorOfFloat6);
            animatorSet.play(objectAnimatorOfFloat6).before(objectAnimatorOfFloat7);
            animatorSet.play(objectAnimatorOfFloat7).before(objectAnimatorOfFloat8);
            animatorSet.addListener(new d(1, rVar));
            animatorSet.start();
        }
    }

    public static final void f(View view, boolean z) {
        view.getClass();
        view.animate().cancel();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z || view.getRotation() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            if (z && view.getRotation() == 180.0f) {
                return;
            }
            if (z && view.getRotation() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                view.setRotation(180.0f);
                return;
            }
            if (!z) {
                f2 = 180.0f;
            }
            view.setRotation(f2);
            view.animate().rotationBy(z ? 180.0f : -180.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
        }
    }

    public static final void g(RecyclerView recyclerView, int i2, int i3) {
        recyclerView.getClass();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        j jVar = new j(recyclerView.getContext(), i3, 1);
        if (linearLayoutManager != null) {
            int iQ = linearLayoutManager.Q();
            if (i2 < 0 || i2 >= iQ) {
                return;
            }
            if (linearLayoutManager.b1() > i2) {
                int height = recyclerView.getHeight();
                if (i2 <= 3) {
                    height = 0;
                }
                linearLayoutManager.t1(i2, -height);
            } else {
                linearLayoutManager.D0(i2);
            }
            recyclerView.postDelayed(new androidx.activity.q(jVar, i2, linearLayoutManager, 16), 100L);
        }
    }

    public static final void h(View view, int i2, int i3) {
        view.getClass();
        if (i2 == 0 || i3 == 0) {
            if (i2 != 0) {
                view.setBackgroundResource(i2);
                return;
            }
            return;
        }
        if (!view.isFocusable()) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(false);
        }
        androidx.compose.ui.text.w wVar = new androidx.compose.ui.text.w(view, i3, i2, 1);
        view.setOnFocusChangeListener(new in.swiggy.android.docamerapaybill.fragments.g(wVar, 5));
        x0.o(view, new androidx.viewpager.widget.e(wVar, 10));
        view.setBackgroundResource(i2);
    }

    public static final void i(View view, boolean z, Function0 function0) {
        view.getClass();
        function0.getClass();
        if (z) {
            ValueAnimator duration = ValueAnimator.ofInt(0, view.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_40dp)).setDuration(800L);
            ValueAnimator duration2 = ValueAnimator.ofInt(view.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_40dp), 0).setDuration(400L);
            duration2.addUpdateListener(new androidx.core.view.d1(2, view, (Object) function0));
            duration.addUpdateListener(new androidx.core.view.d1(3, view, (Object) duration2));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.play(duration);
            animatorSet.setStartDelay(300L);
            animatorSet.start();
        }
    }

    public static final void j(ConstraintLayout constraintLayout, final kotlin.jvm.functions.c cVar, final int i2) {
        constraintLayout.getClass();
        cVar.getClass();
        final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        final Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
        if (i2 == -1) {
            constraintLayout.setOnTouchListener(null);
        } else {
            constraintLayout.setOnTouchListener(new View.OnTouchListener() { // from class: in.swiggy.android.menu.adapter.a
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    Float fValueOf = Float.valueOf(-1.0f);
                    int action = motionEvent.getAction();
                    Ref$FloatRef ref$FloatRef3 = ref$FloatRef;
                    Ref$FloatRef ref$FloatRef4 = ref$FloatRef2;
                    int i3 = i2;
                    kotlin.jvm.functions.c cVar2 = cVar;
                    if (action == 0) {
                        ref$FloatRef3.f87426a = motionEvent.getY();
                        ref$FloatRef4.f87426a = motionEvent.getX();
                        if (i3 == 1) {
                            cVar2.invoke(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()), Boolean.FALSE);
                        }
                    } else if (action == 1 || action == 3) {
                        if (i3 == 1) {
                            cVar2.invoke(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()), Boolean.TRUE);
                            return true;
                        }
                        if (ref$FloatRef3.f87426a == motionEvent.getY() && ref$FloatRef4.f87426a == motionEvent.getX()) {
                            cVar2.invoke(fValueOf, fValueOf, Boolean.TRUE);
                            return true;
                        }
                        cVar2.invoke(fValueOf, fValueOf, Boolean.FALSE);
                        return true;
                    }
                    return true;
                }
            });
        }
    }
}
