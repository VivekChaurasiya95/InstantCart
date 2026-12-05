package in.swiggy.android.mxn.bindingadapters;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.x0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.i1;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.v0;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.mxn.grid.nativemxn.GridScrollBarView;
import in.swiggy.android.tejas.commons.listing.grid.model.GridGyroConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f58362a = in.swiggy.android.mxn.k.pathway_initial_x_tag_key;
    public static final int b = in.swiggy.android.mxn.k.inline_widget_surface;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f58363c = in.swiggy.android.mxn.k.inline_surface_lottie;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f58364d = kotlin.collections.x.U(new Class[]{in.swiggy.android.mxn.feature.home.textbox.b.class, in.swiggy.android.mxn.feature.home.textbox.a.class, in.swiggy.swiggy.mxn_kit.common.e.class});

    public static void A(View view, int i2, r1 r1Var, LinearLayoutManager linearLayoutManager) {
        if (f(view) <= 50.0d) {
            r1Var.f11538a = linearLayoutManager.b1() + 1;
            in.swiggy.android.mxn.utils.g.f60107a.onNext(Integer.valueOf(linearLayoutManager.b1() + 1));
        } else if (i2 == linearLayoutManager.b1()) {
            r1Var.f11538a = i2;
        } else {
            r1Var.f11538a = linearLayoutManager.b1();
            in.swiggy.android.mxn.utils.g.f60107a.onNext(Integer.valueOf(linearLayoutManager.b1()));
        }
    }

    public static final void B(final View view, final in.swiggy.android.apputils.interfaces.f fVar, final Pair pair, final boolean z) {
        float fFloatValue;
        view.getClass();
        fVar.getClass();
        view.clearAnimation();
        if (pair != null) {
            Object obj = pair.b;
            Number number = (Number) pair.f87263a;
            if (number.floatValue() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fFloatValue = z ? view.getY() : view.getX();
            } else {
                fFloatValue = number.floatValue();
            }
            Number number2 = (Number) obj;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, number2.floatValue());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.mxn.bindingadapters.k
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    valueAnimator.getClass();
                    boolean z2 = z;
                    View view2 = view;
                    if (z2) {
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        animatedValue.getClass();
                        view2.setY(((Float) animatedValue).floatValue());
                    } else {
                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                        animatedValue2.getClass();
                        view2.setX(((Float) animatedValue2).floatValue());
                    }
                    if (Intrinsics.e(valueAnimator.getAnimatedValue(), pair.b)) {
                        fVar.v1();
                    }
                }
            });
            valueAnimatorOfFloat.setDuration(Math.abs(number2.floatValue() - fFloatValue) > 600.0f ? 500L : 400L);
            valueAnimatorOfFloat.start();
        }
    }

    public static final void C(View view, float f2) {
        view.getClass();
        Object tag = view.getTag();
        androidx.dynamicanimation.animation.h hVar = tag instanceof androidx.dynamicanimation.animation.h ? (androidx.dynamicanimation.animation.h) tag : null;
        if (hVar != null && hVar.f10506f) {
            hVar.c();
        }
        view.setX(f2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b A[PHI: r6
  0x009b: PHI (r6v9 java.lang.Integer) = (r6v4 java.lang.Integer), (r6v7 java.lang.Integer) binds: [B:56:0x0099, B:67:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d1  */
    public static void D(View view, long j2, long j3, int i2) {
        boolean z;
        boolean z2;
        int height;
        Integer numValueOf;
        int width;
        Integer numValueOf2;
        Object parent;
        View view2;
        int width2;
        int measuredHeight;
        int iIntValue;
        boolean z3;
        View viewFindViewById = view.findViewById(in.swiggy.android.mxn.k.inline_widget_group);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(in.swiggy.android.mxn.k.inline_chips_recycler_view);
        View viewFindViewById2 = view.findViewById(in.swiggy.android.mxn.k.inline_card_container_widget);
        int i3 = 1;
        if (recyclerView == null || recyclerView.getVisibility() != 0) {
            z = true;
        } else {
            v0 adapter = recyclerView.getAdapter();
            if ((adapter != null ? adapter.e() : 0) <= 0 || recyclerView.getHeight() <= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        if (viewFindViewById2 == null || viewFindViewById2.getVisibility() != 0 || viewFindViewById2.getHeight() > 0) {
            z2 = true;
        } else {
            ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
            if (layoutParams == null) {
                z3 = false;
            } else {
                if (layoutParams.height > 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            if (z3) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (!(z && z2) && i2 < 10) {
            view.postDelayed(new com.google.android.exoplayer2.audio.l(view, j2, j3, i2), 50L);
            return;
        }
        if (viewFindViewById != null) {
            int height2 = viewFindViewById.getHeight();
            Integer numValueOf3 = Integer.valueOf(height2);
            if (height2 <= 1) {
                numValueOf3 = null;
            }
            if (numValueOf3 != null) {
                measuredHeight = numValueOf3.intValue();
            } else {
                height = view.getHeight();
                numValueOf = Integer.valueOf(height);
                if (height <= 1) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    measuredHeight = numValueOf.intValue();
                } else {
                    width = view.getWidth();
                    numValueOf2 = Integer.valueOf(width);
                    if (width <= 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        iIntValue = numValueOf2.intValue();
                        if (viewFindViewById != null) {
                            viewFindViewById.measure(View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                            measuredHeight = viewFindViewById.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                    } else {
                        parent = view.getParent();
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        } else {
                            view2 = null;
                        }
                        if (view2 != null) {
                            width2 = view2.getWidth();
                            numValueOf2 = Integer.valueOf(width2);
                            if (width2 <= 0) {
                                numValueOf2 = null;
                            }
                        } else {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            iIntValue = numValueOf2.intValue();
                            if (viewFindViewById != null) {
                                viewFindViewById.measure(View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                                measuredHeight = viewFindViewById.getMeasuredHeight();
                            } else {
                                measuredHeight = 0;
                            }
                        } else {
                            measuredHeight = 0;
                        }
                    }
                }
            }
        } else {
            height = view.getHeight();
            numValueOf = Integer.valueOf(height);
            if (height <= 1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                measuredHeight = numValueOf.intValue();
            } else {
                width = view.getWidth();
                numValueOf2 = Integer.valueOf(width);
                if (width <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    iIntValue = numValueOf2.intValue();
                    if (viewFindViewById != null) {
                        viewFindViewById.measure(View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                        measuredHeight = viewFindViewById.getMeasuredHeight();
                    } else {
                        measuredHeight = 0;
                    }
                } else {
                    parent = view.getParent();
                    if (parent instanceof View) {
                        view2 = (View) parent;
                    } else {
                        view2 = null;
                    }
                    if (view2 != null) {
                        width2 = view2.getWidth();
                        numValueOf2 = Integer.valueOf(width2);
                        if (width2 <= 0) {
                            numValueOf2 = null;
                        }
                    } else {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        iIntValue = numValueOf2.intValue();
                        if (viewFindViewById != null) {
                            viewFindViewById.measure(View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                            measuredHeight = viewFindViewById.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                    } else {
                        measuredHeight = 0;
                    }
                }
            }
        }
        if (measuredHeight <= 0) {
            view.setAlpha(1.0f);
            return;
        }
        view.clearAnimation();
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams2.height = measuredHeight;
                viewFindViewById.setLayoutParams(layoutParams2);
            }
        }
        boolean z4 = view instanceof ViewGroup;
        ViewGroup viewGroup = z4 ? (ViewGroup) view : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(true);
        }
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (layoutParams3 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams3.height = 1;
        view.setLayoutParams(layoutParams3);
        if (view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(new in.swiggy.android.imPdp.h(view, view, viewFindViewById, i3));
        } else {
            ViewGroup viewGroup2 = z4 ? (ViewGroup) view : null;
            if (viewGroup2 != null) {
                viewGroup2.setClipChildren(false);
            }
            view.clearAnimation();
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            if (layoutParams4 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams4.height = -2;
            view.setLayoutParams(layoutParams4);
            if (viewFindViewById != null) {
                ViewGroup.LayoutParams layoutParams5 = viewFindViewById.getLayoutParams();
                if (layoutParams5 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                } else {
                    layoutParams5.height = -2;
                    viewFindViewById.setLayoutParams(layoutParams5);
                }
            }
        }
        view.postDelayed(new androidx.camera.camera2.internal.compat.d(view, measuredHeight, j2, viewFindViewById), j3);
    }

    public static final void a(View view, AppCompatImageView appCompatImageView, String str, boolean z, boolean z2) {
        int dimensionPixelSize = appCompatImageView.getResources().getDisplayMetrics().widthPixels - appCompatImageView.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_32dp);
        int width = view.getWidth();
        Integer numValueOf = Integer.valueOf(width);
        if (width <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            dimensionPixelSize = numValueOf.intValue();
        } else {
            int width2 = appCompatImageView.getWidth();
            Integer numValueOf2 = width2 > 0 ? Integer.valueOf(width2) : null;
            if (numValueOf2 != null) {
                dimensionPixelSize = numValueOf2.intValue();
            }
        }
        int i2 = dimensionPixelSize;
        Context context = appCompatImageView.getContext();
        context.getClass();
        com.bumptech.glide.c.e(appCompatImageView).t(in.swiggy.android.commons.utils.imageutil.g.j(context, str, i2, -1, false, false, false, BusinessLine.Dineout, z, z2, 192)).P(appCompatImageView);
    }

    public static final void b(int i2, ViewGroup viewGroup, boolean z) {
        viewGroup.getClass();
        FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(i2);
        if (frameLayout == null) {
            return;
        }
        Object tag = frameLayout.getTag(in.swiggy.android.commonsui.ui.n.add_item);
        StyledPlayerView styledPlayerView = tag instanceof StyledPlayerView ? (StyledPlayerView) tag : null;
        if (styledPlayerView == null) {
            return;
        }
        Object tag2 = viewGroup.getTag(i2);
        View.OnAttachStateChangeListener onAttachStateChangeListener = tag2 instanceof View.OnAttachStateChangeListener ? (View.OnAttachStateChangeListener) tag2 : null;
        if (onAttachStateChangeListener != null) {
            viewGroup.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            viewGroup.setTag(i2, null);
        }
        if (!z) {
            styledPlayerView.setPlayer(null);
            frameLayout.setVisibility(8);
            styledPlayerView.setVisibility(8);
            View videoSurfaceView = styledPlayerView.getVideoSurfaceView();
            if (videoSurfaceView != null) {
                videoSurfaceView.setVisibility(8);
                return;
            }
            return;
        }
        styledPlayerView.setVisibility(0);
        View videoSurfaceView2 = styledPlayerView.getVideoSurfaceView();
        if (videoSurfaceView2 != null) {
            videoSurfaceView2.setVisibility(0);
        }
        frameLayout.setVisibility(0);
        View.OnAttachStateChangeListener nVar = new n(styledPlayerView, viewGroup, i2);
        viewGroup.setTag(i2, nVar);
        viewGroup.addOnAttachStateChangeListener(nVar);
    }

    public static void c(RecyclerView recyclerView, in.swiggy.android.listingkit.interfaces.l lVar, boolean z) {
        Object tag = recyclerView.getTag(-999);
        if (!Intrinsics.e(lVar, tag)) {
            i1 i1Var = tag instanceof i1 ? (i1) tag : null;
            if (i1Var != null) {
                recyclerView.p0(i1Var);
            }
            f1 f1Var = tag instanceof f1 ? (f1) tag : null;
            if (f1Var != null) {
                recyclerView.n0(f1Var);
            }
            recyclerView.l(lVar);
            recyclerView.j(lVar);
        }
        lVar.f(recyclerView);
        recyclerView.setTag(-999, lVar);
        if (z) {
            lVar.e(recyclerView);
        }
    }

    public static final void d(RecyclerView recyclerView, int i2) {
        v0 adapter;
        recyclerView.getClass();
        if (i2 == -1 || !(recyclerView.getAdapter() instanceof in.swiggy.android.mxn_common.bindingadapters.e) || (adapter = recyclerView.getAdapter()) == null || i2 < 0 || i2 >= adapter.e()) {
            return;
        }
        adapter.i(i2);
    }

    public static final void e(View view, GridGyroConfig gridGyroConfig) {
        RecyclerView recyclerView;
        view.getClass();
        Object tag = view.getTag(in.swiggy.android.mxn.k.sensor_listener_tag);
        e eVar = tag instanceof e ? (e) tag : null;
        if (gridGyroConfig == null || !gridGyroConfig.isGyroEnabled()) {
            if (eVar != null) {
                View view2 = eVar.f58304a;
                RecyclerView recyclerView2 = eVar.f58307e;
                eVar.b();
                if (recyclerView2 != null) {
                    d.a(recyclerView2, eVar);
                }
                if (eVar.f58308f) {
                    androidx.recyclerview.widget.u uVar = eVar.f58313k;
                    if (uVar != null && (recyclerView = eVar.f58307e) != null) {
                        recyclerView.p0(uVar);
                    }
                    eVar.f58313k = null;
                    eVar.f58307e = null;
                    eVar.f58308f = false;
                    eVar.f58309g = false;
                }
                view2.removeOnAttachStateChangeListener(eVar);
                view2.removeCallbacks(eVar.f58312j);
                eVar.f58310h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                in.swiggy.android.instamart_widgets.di.b.k(view2);
            }
            view.setTag(in.swiggy.android.mxn.k.sensor_listener_tag, null);
            in.swiggy.android.instamart_widgets.di.b.k(view);
            return;
        }
        if (eVar != null) {
            View view3 = eVar.f58304a;
            view3.removeOnAttachStateChangeListener(eVar);
            view3.addOnAttachStateChangeListener(eVar);
            WeakHashMap weakHashMap = x0.f10008a;
            if (view3.isAttachedToWindow()) {
                eVar.a();
                RecyclerView recyclerView3 = eVar.f58307e;
                if (recyclerView3 != null) {
                    d.c(recyclerView3, false);
                    return;
                }
                return;
            }
            return;
        }
        Object systemService = view.getContext().getSystemService("sensor");
        SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        if (sensorManager == null) {
            in.swiggy.android.instamart_widgets.di.b.k(view);
            return;
        }
        Sensor defaultSensor = sensorManager.getDefaultSensor(1);
        if (defaultSensor == null) {
            in.swiggy.android.instamart_widgets.di.b.k(view);
            return;
        }
        e eVar2 = new e(view, sensorManager, defaultSensor);
        view.setTag(in.swiggy.android.mxn.k.sensor_listener_tag, eVar2);
        view.removeOnAttachStateChangeListener(eVar2);
        view.addOnAttachStateChangeListener(eVar2);
        WeakHashMap weakHashMap2 = x0.f10008a;
        if (view.isAttachedToWindow()) {
            eVar2.a();
            RecyclerView recyclerView4 = eVar2.f58307e;
            if (recyclerView4 != null) {
                d.c(recyclerView4, false);
            }
        }
    }

    public static double f(View view) {
        Rect rect = new Rect();
        Boolean boolValueOf = view != null ? Boolean.valueOf(view.getLocalVisibleRect(rect)) : null;
        double dWidth = rect.width();
        Integer numValueOf = view != null ? Integer.valueOf(view.getMeasuredWidth()) : null;
        return Intrinsics.e(boolValueOf, Boolean.TRUE) ? numValueOf != null ? (dWidth / ((double) numValueOf.intValue())) * 100.0d : 0.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static final void g(View view, final in.swiggy.android.apputils.interfaces.f fVar, Pair pair) {
        view.getClass();
        if (fVar == null || pair == null) {
            return;
        }
        Object obj = pair.b;
        Object tag = view.getTag();
        androidx.dynamicanimation.animation.h hVar = tag instanceof androidx.dynamicanimation.animation.h ? (androidx.dynamicanimation.animation.h) tag : null;
        view.setTag(null);
        if (hVar != null && hVar.f10506f) {
            hVar.c();
        }
        Number number = (Number) obj;
        androidx.dynamicanimation.animation.h hVar2 = new androidx.dynamicanimation.animation.h(view, androidx.dynamicanimation.animation.h.n, number.floatValue());
        hVar2.f10512l.a(0.75f);
        hVar2.f10512l.c(200.0f);
        view.setTag(hVar2);
        final float fFloatValue = (number.floatValue() + ((Number) pair.f87263a).floatValue()) / 2.0f;
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        hVar2.a(new androidx.dynamicanimation.animation.f() { // from class: in.swiggy.android.mxn.bindingadapters.i
            @Override // androidx.dynamicanimation.animation.f
            public final void a(float f2) {
                in.swiggy.android.apputils.interfaces.f fVar2 = fVar;
                fVar2.Z(f2);
                Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                if (ref$BooleanRef2.f87424a || Math.abs(f2 - fFloatValue) > 50.0f) {
                    return;
                }
                fVar2.Q1();
                ref$BooleanRef2.f87424a = true;
            }
        });
        h hVar3 = new h(view, pair, fVar, ref$BooleanRef, 1);
        ArrayList arrayList = hVar2.f10510j;
        if (!arrayList.contains(hVar3)) {
            arrayList.add(hVar3);
        }
        hVar2.b(number.floatValue());
    }

    public static final void h(View view, String str, Function1 function1) {
        view.getClass();
        if (str == null || StringsKt.T(str)) {
            return;
        }
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(view.getContext());
        eVar.getClass();
        com.bumptech.glide.l lVarA = ((in.swiggy.android.commonsui.glide.d) eVar.l().Y(str)).a(new in.swiggy.android.commonsui.glide.b());
        lVarA.Q(new q(0, function1), null, lVarA, com.bumptech.glide.util.f.f15609a);
    }

    public static final void i(RecyclerView recyclerView, ArrayList arrayList, int i2) {
        recyclerView.getClass();
        arrayList.getClass();
        if (i2 > -1) {
            v0 adapter = recyclerView.getAdapter();
            if (adapter instanceof in.swiggy.android.mxn_common.common.a) {
                ((in.swiggy.android.mxn_common.common.a) adapter).z(arrayList);
            } else if (adapter instanceof in.swiggy.android.mxn_common.bindingadapters.e) {
                ((in.swiggy.android.mxn_common.bindingadapters.e) adapter).C(arrayList);
            }
        }
    }

    public static final void j(ViewGroup viewGroup, boolean z, View view, boolean z2, boolean z3, int i2) {
        viewGroup.getClass();
        view.getClass();
        if (z && !z2) {
            view.setVisibility(8);
            viewGroup.postDelayed(new in.swiggy.android.feature.collection.i(new Ref$FloatRef(), view, viewGroup, i2, 3), 5L);
            return;
        }
        if (z2) {
            if (z3) {
                Context context = viewGroup.getContext();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                ref$ObjectRef.f87429a = kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new NativeMxNBindingAdapter$playPathwayMusic$1(context, ref$ObjectRef, null), 3);
            }
            float dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            Object tag = view.getTag(f58362a);
            Float f2 = tag instanceof Float ? (Float) tag : null;
            if (f2 != null) {
                dimensionPixelSize = f2.floatValue();
            }
            viewPropertyAnimatorAnimate.translationX(dimensionPixelSize).setDuration(740L).start();
            viewGroup.animate().translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(740L).start();
        }
    }

    public static final void k(RecyclerView recyclerView, int i2, boolean z) {
        recyclerView.getClass();
        if (z) {
            d1 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            int iY0 = linearLayoutManager != null ? linearLayoutManager.Y0() : 0;
            int iC1 = ((linearLayoutManager != null ? linearLayoutManager.c1() : 0) + iY0) / 2;
            int i3 = i2 > 2 ? iC1 >= i2 ? iY0 - (iC1 - i2) : iY0 + (i2 - iC1) : 0;
            v0 adapter = recyclerView.getAdapter();
            int iE = adapter != null ? adapter.e() : -1;
            if (i3 < 0 || i3 >= iE) {
                return;
            }
            com.google.android.material.datepicker.z zVar = new com.google.android.material.datepicker.z(recyclerView.getContext(), 7);
            zVar.f11538a = i3;
            if (linearLayoutManager != null) {
                linearLayoutManager.O0(zVar);
            }
        }
    }

    public static final void l(LottieAnimationView lottieAnimationView, boolean z) {
        lottieAnimationView.getClass();
        if (z) {
            lottieAnimationView.j();
        } else {
            lottieAnimationView.i();
        }
    }

    public static final void m(LottieAnimationView lottieAnimationView, boolean z) {
        lottieAnimationView.getClass();
        if (z) {
            lottieAnimationView.j();
        } else {
            lottieAnimationView.f();
            lottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    public static final void n(RecyclerView recyclerView, boolean z) {
        int i2;
        recyclerView.getClass();
        if (z) {
            try {
                if (recyclerView.getLayoutManager() == null) {
                    return;
                }
                d1 layoutManager = recyclerView.getLayoutManager();
                layoutManager.getClass();
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int iC1 = linearLayoutManager.c1();
                if (iC1 == -1 || (i2 = iC1 + 1) >= linearLayoutManager.Q()) {
                    return;
                }
                Object tag = recyclerView.getTag(-998);
                r1 cVar = tag instanceof r1 ? (r1) tag : null;
                if (cVar == null) {
                    Context context = recyclerView.getContext();
                    context.getClass();
                    cVar = new c(context);
                }
                cVar.f11538a = i2;
                try {
                    linearLayoutManager.O0(cVar);
                    recyclerView.setTag(-998, cVar);
                } catch (Exception e2) {
                    LogInstrumentation.w("NativeMxNBindingAdapter", "Error in smooth scrolling: " + e2.getMessage());
                }
            } catch (Exception e3) {
                in.swiggy.android.commons.utils.w.l("NativeMxNBindingAdapter", e3);
            }
        }
    }

    public static final void o(View view, boolean z) {
        view.getClass();
        int dimensionPixelSize = z ? view.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_2dp) : view.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_0dp);
        int paddingBottom = view.getPaddingBottom();
        if (paddingBottom != dimensionPixelSize) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(paddingBottom, dimensionPixelSize);
            valueAnimatorOfInt.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 14));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.setInterpolator(new in.swiggy.android.commons.utils.interpolator.a(0.5f, 1.0f, 0.89f, 1.0f));
            valueAnimatorOfInt.start();
        }
    }

    public static final void p(RecyclerView recyclerView, GridScrollBarView gridScrollBarView, in.swiggy.android.mxn.grid.basevm.d dVar) {
        recyclerView.getClass();
        gridScrollBarView.getClass();
        dVar.getClass();
        int size = dVar.I.size();
        float f2 = size > 0 ? 100.0f / size : 0.0f;
        t tVar = new t(size, dVar, f2, gridScrollBarView, dVar.p2);
        if (dVar.F2) {
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                gridScrollBarView.f59425c = f2;
            }
            gridScrollBarView.a();
        }
        try {
            i1 i1Var = (i1) recyclerView.getTag(-996);
            if (i1Var != null) {
                recyclerView.p0(i1Var);
            }
            recyclerView.l(tVar);
            recyclerView.setTag(-996, tVar);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("NativeMxNBindingAdapter", e2);
        }
    }

    public static final void q(View view, in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b) {
        view.getClass();
        if (c0105b != null) {
            GradientDrawable gradientDrawable = new GradientDrawable(c0105b.d(), StringsKt.T(c0105b.b()) ? new int[]{in.swiggy.android.foodcartcommons.services.c.N(c0105b.e(), 0), in.swiggy.android.foodcartcommons.services.c.N(c0105b.c(), -1)} : new int[]{in.swiggy.android.foodcartcommons.services.c.N(c0105b.e(), 0), in.swiggy.android.foodcartcommons.services.c.N(c0105b.c(), 0), in.swiggy.android.foodcartcommons.services.c.N(c0105b.b(), 0)});
            gradientDrawable.setGradientType(0);
            view.setBackground(gradientDrawable);
        }
    }

    public static final void r(TextView textView, LabelFont labelFont) {
        Enum enumZ;
        textView.getClass();
        labelFont.getClass();
        Context context = textView.getContext();
        switch (m.f58337a[labelFont.ordinal()]) {
            case 1:
                enumZ = Font.Black;
                break;
            case 2:
                enumZ = Font.Bold;
                break;
            case 3:
                enumZ = Font.ExtraBold;
                break;
            case 4:
                enumZ = Font.Light;
                break;
            case 5:
                enumZ = Font.Medium;
                break;
            case 6:
                enumZ = Font.Regular;
                break;
            case 7:
                enumZ = Font.SemiBold;
                break;
            case 8:
                enumZ = DlsFont.ButtonBT2;
                break;
            case 9:
                enumZ = DlsFont.Header1;
                break;
            case 10:
                enumZ = DlsFont.Header2;
                break;
            case 11:
                enumZ = DlsFont.Header3;
                break;
            case 12:
                enumZ = DlsFont.Header4;
                break;
            case 13:
                enumZ = DlsFont.Header5;
                break;
            case 14:
                enumZ = DlsFont.AC1;
                break;
            default:
                enumZ = in.swiggy.android.instamart_widgets.di.b.Z(labelFont, null);
                break;
        }
        if (enumZ instanceof Font) {
            context.getClass();
            textView.setTypeface(in.swiggy.android.commonsui.view.fonts.d.b.e(context, (Font) enumZ));
        } else if (enumZ instanceof DlsFont) {
            Resources.Theme theme = textView.getContext().getTheme();
            theme.getClass();
            textView.setTextAppearance(kotlin.jvm.internal.m.O(theme, in.swiggy.android.widget.clustercard.di.a.L((DlsFont) enumZ).getStyleAttr()));
        }
    }

    public static final void s(View view, in.swiggy.android.listingkit.model.a aVar) {
        view.getClass();
        if (aVar != null) {
            GradientDrawable gradientDrawableD = com.swiggy.assure.v1.x0.d(0);
            gradientDrawableD.setCornerRadius(aVar.b);
            gradientDrawableD.setStroke(aVar.f55441d, aVar.f55440c);
            gradientDrawableD.setColor(aVar.f55439a);
            view.setBackground(gradientDrawableD);
        }
    }

    public static final void t(RecyclerView recyclerView, b1 b1Var) {
        recyclerView.getClass();
        if (b1Var == null) {
            return;
        }
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        for (int i2 = 0; i2 < itemDecorationCount; i2++) {
            if (recyclerView.V(i2) == b1Var) {
                return;
            }
        }
        in.swiggy.android.imPdp.views.g gVar = new in.swiggy.android.imPdp.views.g(14, recyclerView, b1Var);
        if (recyclerView.Y()) {
            recyclerView.post(gVar);
            return;
        }
        try {
            gVar.run();
        } catch (IllegalStateException unused) {
            recyclerView.post(gVar);
        }
    }

    public static final void u(RecyclerView recyclerView, in.swiggy.android.listingkit.interfaces.l lVar, boolean z) {
        recyclerView.getClass();
        if (z) {
            recyclerView.post(new in.swiggy.android.imCart.w(1, recyclerView, lVar, z));
        }
    }

    public static final void v(RecyclerView recyclerView, ArrayList arrayList) {
        recyclerView.getClass();
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        boolean z = true;
        if (!arrayList.isEmpty()) {
            loop0: for (Object obj : arrayList) {
                Set set = f58364d;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((Class) it.next()).isInstance(obj)) {
                            }
                        }
                    }
                }
                z = false;
            }
        }
        boolean z2 = !z;
        recyclerView.setFocusable(z2);
        recyclerView.setFocusableInTouchMode(z2);
        recyclerView.setDescendantFocusability(z ? 393216 : 262144);
    }

    public static final void w(RecyclerView recyclerView, in.swiggy.android.mxn.grid.viewmodels.a0 a0Var, DotIndicator dotIndicator) {
        recyclerView.getClass();
        dotIndicator.getClass();
        if (a0Var == null) {
            return;
        }
        ScrollBarStyling scrollBarStyling = in.swiggy.android.mxn.grid.viewmodels.a0.n;
        Object tag = recyclerView.getTag(-1050);
        i1 i1Var = tag instanceof i1 ? (i1) tag : null;
        if (i1Var != null) {
            recyclerView.p0(i1Var);
        }
        if (com.facebook.appevents.j.C(Boolean.valueOf(a0Var.f59511h.b))) {
            return;
        }
        in.swiggy.android.mxn.grid.viewmodels.z zVar = new in.swiggy.android.mxn.grid.viewmodels.z(a0Var.b, a0Var.f59506c, a0Var.f59507d, dotIndicator);
        recyclerView.l(zVar);
        recyclerView.setTag(-1050, zVar);
        a0Var.f59510g = new WeakReference(dotIndicator);
    }

    public static final void x(RecyclerView recyclerView, int i2, int i3) {
        recyclerView.getClass();
        if (i2 < 0) {
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        Object tag = recyclerView.getTag(-995);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null && num.intValue() == i2) {
            return;
        }
        recyclerView.setTag(-995, Integer.valueOf(i2));
        recyclerView.post(new in.swiggy.android.imPdp.f(recyclerView, i2, linearLayoutManager, i3));
    }

    public static final void y(RecyclerView recyclerView, int i2, boolean z) {
        recyclerView.getClass();
        if (z) {
            d1 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            int iB1 = linearLayoutManager.b1();
            int iD1 = linearLayoutManager.d1();
            boolean z2 = i2 <= iB1 + 1;
            boolean z3 = i2 >= iD1 + (-1);
            if (!z2 && !z3) {
                linearLayoutManager.D0(i2);
                return;
            }
            int i3 = (iD1 + iB1) / 2;
            int i4 = i2 > 2 ? i3 >= i2 ? iB1 - (i3 - i2) : iB1 + (i2 - i3) : 0;
            v0 adapter = recyclerView.getAdapter();
            if (adapter != null) {
                int iE = adapter.e();
                if (i4 < 0 || i4 >= iE) {
                    return;
                }
                com.google.android.material.datepicker.z zVar = new com.google.android.material.datepicker.z(recyclerView.getContext(), 8);
                zVar.f11538a = i4;
                linearLayoutManager.O0(zVar);
            }
        }
    }

    public static void z(View view, int i2, r1 r1Var, LinearLayoutManager linearLayoutManager) {
        if (f(view) > 50.0d) {
            r1Var.f11538a = linearLayoutManager.b1();
            in.swiggy.android.mxn.utils.g.f60107a.onNext(Integer.valueOf(linearLayoutManager.b1()));
        } else if (i2 == linearLayoutManager.b1() + 1 || (i2 == linearLayoutManager.Q() - 1 && linearLayoutManager.c1() == i2)) {
            r1Var.f11538a = i2;
        } else {
            r1Var.f11538a = linearLayoutManager.b1() + 1;
            in.swiggy.android.mxn.utils.g.f60107a.onNext(Integer.valueOf(linearLayoutManager.b1() + 1));
        }
    }
}
