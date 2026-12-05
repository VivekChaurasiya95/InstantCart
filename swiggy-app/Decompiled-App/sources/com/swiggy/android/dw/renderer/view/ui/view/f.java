package com.swiggy.android.dw.renderer.view.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.j0;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.w;
import com.swiggy.android.dw.schema.properties.a4;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.e4;
import com.swiggy.android.dw.schema.properties.f4;
import com.swiggy.android.dw.schema.properties.g4;
import com.swiggy.android.dw.schema.properties.h4;
import com.swiggy.android.dw.schema.properties.i4;
import com.swiggy.android.dw.schema.properties.l1;
import com.swiggy.android.dw.schema.properties.l2;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.o1;
import com.swiggy.android.dw.schema.properties.s4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends LottieAnimationView implements com.swiggy.android.dw.renderer.view.ui.behaviour.d {
    public final com.swiggy.android.dw.renderer.view.h o;
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c p;

    public f(com.swiggy.android.dw.renderer.view.h hVar) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = new com.swiggy.android.dw.renderer.view.ui.behaviour.c(hVar);
        super(hVar.f25691a);
        this.o = hVar;
        this.p = cVar;
    }

    public static void q(f fVar, com.airbnb.lottie.j jVar) {
        fVar.setComposition(jVar);
        e0 dataModel = fVar.getDataModel();
        if (dataModel != null) {
            fVar.setLottieProperties(dataModel);
            a4 a4Var = dataModel.f26022j;
            List list = a4Var != null ? a4Var.b : null;
            if (list == null || list.isEmpty()) {
                fVar.j();
            }
        }
    }

    private final void setAdditionalOptions(e0 e0Var) {
        int i2 = e0Var.f26017e;
        k1 k1Var = e0Var.f26015c;
        m2.Companion.getClass();
        int i3 = 0;
        boolean z = i2 == 2;
        c8 c8Var = k1Var.f26052c;
        b8 b8Var = b8.INSTANCE;
        setAdjustViewBounds(z && (Intrinsics.e(c8Var, b8Var) || Intrinsics.e(k1Var.f26053d, b8Var)));
        s4 s4Var = e0Var.f26018f;
        in.swiggy.android.widget.instamart.grid.di.a aVarB = s4Var != null ? getViewContext().b(s4Var, getLayoutParams().width, getLayoutParams().height) : null;
        if (aVarB != null) {
            com.swiggy.android.dw.renderer.view.h viewContext = getViewContext();
            viewContext.getClass();
            if (viewContext.f25698i != null) {
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
                Context context = getContext();
                in.swiggy.android.commonsui.glide.d dVarL = ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(context)).l();
                if (aVarB.equals(com.swiggy.android.dw.renderer.view.utils.image.c.f25834a)) {
                    setImageResource(com.bumptech.glide.d.Q());
                } else if (aVarB.equals(com.swiggy.android.dw.renderer.view.utils.image.c.b)) {
                    TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder});
                    typedArrayObtainStyledAttributes.getClass();
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    typedArrayObtainStyledAttributes.recycle();
                    setImageResource(resourceId);
                } else if (aVarB instanceof com.swiggy.android.dw.renderer.view.utils.image.b) {
                    ((in.swiggy.android.commonsui.glide.d) dVarL.Y(((com.swiggy.android.dw.renderer.view.utils.image.b) aVarB).f25833a)).p0(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue)).P(this);
                } else {
                    if (!(aVarB instanceof com.swiggy.android.dw.renderer.view.utils.image.a)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    setImageDrawable(new ColorDrawable(com.facebook.appevents.internal.e.Q(((com.swiggy.android.dw.renderer.view.utils.image.a) aVarB).f25832a, -16777216)));
                }
            }
        }
        d0 d0VarK = com.airbnb.lottie.n.k(getViewContext().f25691a, e0Var.f26016d);
        d0VarK.b(new d(this, 0));
        d0VarK.a(new e(i3, this, e0Var));
    }

    private final void setLottieProperties(e0 e0Var) {
        i4 i4Var = e0Var.f26019g;
        if (Intrinsics.e(i4Var, g4.INSTANCE)) {
            setRepeatCount(1);
        } else if (Intrinsics.e(i4Var, f4.INSTANCE)) {
            setRepeatCount(-1);
            setRepeatMode(1);
        } else if (i4Var instanceof e4) {
            i4 i4Var2 = e0Var.f26019g;
            i4Var2.getClass();
            setRepeatCount(((e4) i4Var2).b);
            setRepeatMode(1);
        } else if (!Intrinsics.e(i4Var, h4.INSTANCE)) {
            androidx.work.impl.model.p.j();
            return;
        } else {
            setRepeatCount(-1);
            setRepeatMode(2);
        }
        setSpeed(e0Var.f26020h);
        Context context = getContext();
        context.getClass();
        setFontAssetDelegate(new in.swiggy.android.dls.utils.a(context));
        setTemplatingProps(e0Var);
        setScaleType(e0Var);
    }

    private final void setScaleType(e0 e0Var) {
        ImageView.ScaleType scaleType;
        int i2 = e0Var.f26017e;
        l2 l2Var = m2.Companion;
        l2Var.getClass();
        if (i2 == 1) {
            scaleType = ImageView.ScaleType.FIT_XY;
        } else {
            l2Var.getClass();
            if (i2 == 2) {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            } else {
                l2Var.getClass();
                scaleType = i2 == 3 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.CENTER_CROP;
            }
        }
        setScaleType(scaleType);
    }

    private final void setTemplatingProps(e0 e0Var) {
        a4 a4Var = e0Var.f26022j;
        if (a4Var != null) {
            j0 j0Var = new j0(this);
            List<o1> list = a4Var.f26131a;
            if (list != null) {
                for (o1 o1Var : list) {
                    j0Var.a(o1Var.b, o1Var.f26233c);
                }
            }
            setTextDelegate(j0Var);
            List list2 = a4Var.b;
            if (list2 != null) {
                List<l1> list3 = list2;
                ArrayList arrayList = new ArrayList(b0.q(list3, 10));
                for (l1 l1Var : list3) {
                    arrayList.add(new Pair(l1Var.b, getViewContext().a(l1Var.f26213c, getLayoutParams().width, getLayoutParams().height)));
                }
                getViewContext().getClass();
            }
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.p;
        cVar.i(canvas, this);
        super.dispatchDraw(canvas);
        cVar.g(canvas, this);
    }

    @NotNull
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c getBehaviour() {
        return this.p;
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public e0 getDataModel() {
        return (e0) this.p.b;
    }

    @NotNull
    public com.swiggy.android.dw.renderer.view.h getViewContext() {
        return this.o;
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.p.f();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.p.l();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.p;
        cVar.j(canvas, this);
        super.onDraw(canvas);
        cVar.h(canvas, this);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.p;
        super.onMeasure(cVar.b(i2, i3), cVar.a(i2, i3));
    }

    public final void r(f fVar, e0 e0Var, w wVar) {
        e0Var.getClass();
        this.p.m(fVar, e0Var, wVar);
        setAdditionalOptions(e0Var);
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public void setDebugMode(boolean z) {
        this.p.p = z;
    }
}
