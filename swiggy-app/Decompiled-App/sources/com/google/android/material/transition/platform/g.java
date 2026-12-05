package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.transition.ArcMotion;
import android.transition.PathMotion;
import android.transition.PatternPathMotion;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.u1;
import androidx.recyclerview.widget.w;
import com.google.android.gms.measurement.internal.x;
import com.google.android.material.shape.l;
import com.google.android.material.shape.o;
import com.google.android.material.shape.z;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Transition {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f22596k = {"materialContainerTransition:bounds", "materialContainerTransition:shapeAppearance"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final androidx.appcompat.view.f f22597l = new androidx.appcompat.view.f(new androidx.compose.material.pullrefresh.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.25f), new androidx.compose.material.pullrefresh.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), new androidx.compose.material.pullrefresh.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), new androidx.compose.material.pullrefresh.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.75f), 18);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final androidx.appcompat.view.f f22598m = new androidx.appcompat.view.f(new androidx.compose.material.pullrefresh.a(0.6f, 0.9f), new androidx.compose.material.pullrefresh.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), new androidx.compose.material.pullrefresh.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.9f), new androidx.compose.material.pullrefresh.a(0.3f, 0.9f), 18);
    public static final androidx.appcompat.view.f n = new androidx.appcompat.view.f(new androidx.compose.material.pullrefresh.a(0.1f, 0.4f), new androidx.compose.material.pullrefresh.a(0.1f, 1.0f), new androidx.compose.material.pullrefresh.a(0.1f, 1.0f), new androidx.compose.material.pullrefresh.a(0.1f, 0.9f), 18);
    public static final androidx.appcompat.view.f o = new androidx.appcompat.view.f(new androidx.compose.material.pullrefresh.a(0.6f, 0.9f), new androidx.compose.material.pullrefresh.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.9f), new androidx.compose.material.pullrefresh.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.9f), new androidx.compose.material.pullrefresh.a(0.2f, 0.9f), 18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22599a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f22606i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f22607j;

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(TransitionValues transitionValues, int i2) {
        RectF rectFC;
        o shapeAppearanceModel;
        if (i2 != -1) {
            View view = transitionValues.view;
            RectF rectF = h.f22608a;
            View viewFindViewById = view.findViewById(i2);
            if (viewFindViewById == null) {
                viewFindViewById = h.a(view, i2);
            }
            transitionValues.view = viewFindViewById;
        } else if (transitionValues.view.getTag(com.google.android.material.f.mtrl_motion_snapshot_view) instanceof View) {
            View view2 = (View) transitionValues.view.getTag(com.google.android.material.f.mtrl_motion_snapshot_view);
            transitionValues.view.setTag(com.google.android.material.f.mtrl_motion_snapshot_view, null);
            transitionValues.view = view2;
        }
        View view3 = transitionValues.view;
        WeakHashMap weakHashMap = x0.f10008a;
        if (!view3.isLaidOut() && view3.getWidth() == 0 && view3.getHeight() == 0) {
            return;
        }
        if (view3.getParent() == null) {
            RectF rectF2 = h.f22608a;
            rectFC = new RectF(view3.getLeft(), view3.getTop(), view3.getRight(), view3.getBottom());
        } else {
            rectFC = h.c(view3);
        }
        transitionValues.values.put("materialContainerTransition:bounds", rectFC);
        Map map = transitionValues.values;
        if (view3.getTag(com.google.android.material.f.mtrl_motion_snapshot_view) instanceof o) {
            shapeAppearanceModel = (o) view3.getTag(com.google.android.material.f.mtrl_motion_snapshot_view);
        } else {
            Context context = view3.getContext();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{com.google.android.material.b.transitionShapeAppearance});
            int i3 = 0;
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
            typedArrayObtainStyledAttributes.recycle();
            if (resourceId != -1) {
                shapeAppearanceModel = o.a(context, resourceId, 0, new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).a();
            } else if (view3 instanceof z) {
                shapeAppearanceModel = ((z) view3).getShapeAppearanceModel();
            } else {
                l lVar = new l();
                l lVar2 = new l();
                l lVar3 = new l();
                l lVar4 = new l();
                com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(i3);
                com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(i3);
                com.google.android.material.shape.e eVar3 = new com.google.android.material.shape.e(i3);
                com.google.android.material.shape.e eVar4 = new com.google.android.material.shape.e(i3);
                o oVar = new o();
                oVar.f22339a = lVar;
                oVar.b = lVar2;
                oVar.f22340c = lVar3;
                oVar.f22341d = lVar4;
                oVar.f22342e = aVar;
                oVar.f22343f = aVar2;
                oVar.f22344g = aVar3;
                oVar.f22345h = aVar4;
                oVar.f22346i = eVar;
                oVar.f22347j = eVar2;
                oVar.f22348k = eVar3;
                oVar.f22349l = eVar4;
                shapeAppearanceModel = oVar;
            }
        }
        map.put("materialContainerTransition:shapeAppearance", shapeAppearanceModel.f(new com.google.android.material.internal.l(rectFC, 1)));
    }

    @Override // android.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        a(transitionValues, this.f22601d);
    }

    @Override // android.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        a(transitionValues, this.f22600c);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x019e  */
    @Override // android.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        View viewA;
        View view;
        RectF rectF;
        float f2;
        androidx.appcompat.view.f fVar;
        int i2;
        PathMotion patternPathMotion;
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        RectF rectF2 = (RectF) transitionValues.values.get("materialContainerTransition:bounds");
        o oVar = (o) transitionValues.values.get("materialContainerTransition:shapeAppearance");
        if (rectF2 == null || oVar == null) {
            LogInstrumentation.w("g", "Skipping due to null start bounds. Ensure start view is laid out and measured.");
            return null;
        }
        RectF rectF3 = (RectF) transitionValues2.values.get("materialContainerTransition:bounds");
        o oVar2 = (o) transitionValues2.values.get("materialContainerTransition:shapeAppearance");
        if (rectF3 == null || oVar2 == null) {
            LogInstrumentation.w("g", "Skipping due to null end bounds. Ensure end view is laid out and measured.");
            return null;
        }
        View view2 = transitionValues.view;
        View view3 = transitionValues2.view;
        View view4 = view3.getParent() != null ? view3 : view2;
        if (this.b == view4.getId()) {
            viewA = (View) view4.getParent();
            view = view4;
        } else {
            viewA = h.a(view4, this.b);
            view = null;
        }
        RectF rectFC = h.c(viewA);
        float f3 = -rectFC.left;
        float f4 = -rectFC.top;
        if (view != null) {
            rectF = h.c(view);
            rectF.offset(f3, f4);
        } else {
            rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, viewA.getWidth(), viewA.getHeight());
        }
        rectF2.offset(f3, f4);
        rectF3.offset(f3, f4);
        boolean z = true;
        boolean z2 = rectF3.height() * rectF3.width() > rectF2.height() * rectF2.width();
        Context context = view4.getContext();
        int i3 = com.google.android.material.b.motionEasingStandard;
        TimeInterpolator pathInterpolator = com.google.android.material.animation.a.b;
        if (i3 == 0 || getInterpolator() != null) {
            z = true;
        } else {
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(i3, typedValue, true)) {
                if (typedValue.type != 3) {
                    com.google.gson.internal.c.t("Motion easing theme attribute must be a string");
                    return null;
                }
                String strValueOf = String.valueOf(typedValue.string);
                if (h.d(strValueOf, "cubic-bezier")) {
                    String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
                    if (strArrSplit.length != 4) {
                        com.google.gson.internal.c.h(strArrSplit.length, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
                        return null;
                    }
                    pathInterpolator = new PathInterpolator(h.b(strArrSplit, 0), h.b(strArrSplit, 1), h.b(strArrSplit, 2), h.b(strArrSplit, 3));
                } else {
                    if (!h.d(strValueOf, "path")) {
                        com.google.gson.internal.c.t("Invalid motion easing type: ".concat(strValueOf));
                        return null;
                    }
                    pathInterpolator = new PathInterpolator(androidx.transition.o.q(strValueOf.substring(5, strValueOf.length() - 1)));
                }
            }
            setInterpolator(pathInterpolator);
        }
        int i4 = z2 ? com.google.android.material.b.motionDurationLong1 : com.google.android.material.b.motionDurationMedium2;
        if (i4 != 0 && getDuration() == -1) {
            TypedValue typedValueT = com.facebook.appevents.cloudbridge.c.T(context, i4);
            int i5 = (typedValueT == null || typedValueT.type != 16) ? -1 : typedValueT.data;
            if (i5 != -1) {
                setDuration(i5);
            }
        }
        if (!this.f22599a && (i2 = com.google.android.material.b.motionPath) != 0) {
            TypedValue typedValue2 = new TypedValue();
            boolean z3 = z;
            if (context.getTheme().resolveAttribute(i2, typedValue2, z3)) {
                int i6 = typedValue2.type;
                if (i6 == 16) {
                    int i7 = typedValue2.data;
                    if (i7 == 0) {
                        patternPathMotion = null;
                    } else {
                        if (i7 != z3) {
                            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i7, "Invalid motion path type: "));
                            return null;
                        }
                        patternPathMotion = new e();
                    }
                } else {
                    if (i6 != 3) {
                        com.google.gson.internal.c.t("Motion path theme attribute must either be an enum value or path data string");
                        return null;
                    }
                    patternPathMotion = new PatternPathMotion(androidx.transition.o.q(String.valueOf(typedValue2.string)));
                }
            } else {
                patternPathMotion = null;
            }
            if (patternPathMotion != null) {
                setPathMotion(patternPathMotion);
            }
        }
        PathMotion pathMotion = getPathMotion();
        float fE = this.f22606i;
        if (fE == -1.0f) {
            WeakHashMap weakHashMap = x0.f10008a;
            fE = o0.e(view2);
        }
        float f5 = fE;
        float fE2 = this.f22607j;
        if (fE2 == -1.0f) {
            WeakHashMap weakHashMap2 = x0.f10008a;
            fE2 = o0.e(view3);
        }
        int i8 = this.f22602e;
        boolean z4 = this.f22605h;
        int i9 = this.f22603f;
        a aVar = b.f22580a;
        a aVar2 = b.b;
        if (i9 != 0) {
            f2 = fE2;
            if (i9 != 1) {
                if (i9 == 2) {
                    aVar = b.f22581c;
                } else {
                    if (i9 != 3) {
                        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i9, "Invalid fade mode: "));
                        return null;
                    }
                    aVar = b.f22582d;
                }
            } else if (!z2) {
            }
            aVar2 = aVar;
        } else {
            f2 = fE2;
            if (z2) {
                aVar2 = aVar;
            }
        }
        int i10 = this.f22604g;
        c cVar = d.f22583a;
        x xVar = d.b;
        if (i10 == 0) {
            float fWidth = rectF2.width();
            float fHeight = rectF2.height();
            float fWidth2 = rectF3.width();
            float fHeight2 = rectF3.height();
            float f6 = (fHeight2 * fWidth) / fWidth2;
            float f7 = (fWidth2 * fHeight) / fWidth;
            if (!z2 ? f7 < fHeight2 : f6 < fHeight) {
                cVar = xVar;
            }
        } else if (i10 != 1) {
            if (i10 != 2) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i10, "Invalid fit mode: "));
                return null;
            }
            cVar = xVar;
        }
        PathMotion pathMotion2 = getPathMotion();
        if ((pathMotion2 instanceof ArcMotion) || (pathMotion2 instanceof e)) {
            androidx.appcompat.view.f fVar2 = z2 ? n : o;
            fVar = new androidx.appcompat.view.f((androidx.compose.material.pullrefresh.a) fVar2.b, (androidx.compose.material.pullrefresh.a) fVar2.f369c, (androidx.compose.material.pullrefresh.a) fVar2.f370d, (androidx.compose.material.pullrefresh.a) fVar2.f371e, 18);
        } else {
            androidx.appcompat.view.f fVar3 = z2 ? f22597l : f22598m;
            fVar = new androidx.appcompat.view.f((androidx.compose.material.pullrefresh.a) fVar3.b, (androidx.compose.material.pullrefresh.a) fVar3.f369c, (androidx.compose.material.pullrefresh.a) fVar3.f370d, (androidx.compose.material.pullrefresh.a) fVar3.f371e, 18);
        }
        f fVar4 = new f(pathMotion, view2, rectF2, oVar, f5, view3, rectF3, oVar2, f2, i8, z2, z4, aVar2, cVar, fVar);
        fVar4.setBounds(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new w(fVar4, 6));
        addListener(new u1(this, viewA, fVar4, view2, view3));
        return valueAnimatorOfFloat;
    }

    @Override // android.transition.Transition
    public final String[] getTransitionProperties() {
        return f22596k;
    }

    @Override // android.transition.Transition
    public final void setPathMotion(PathMotion pathMotion) {
        super.setPathMotion(pathMotion);
        this.f22599a = true;
    }
}
