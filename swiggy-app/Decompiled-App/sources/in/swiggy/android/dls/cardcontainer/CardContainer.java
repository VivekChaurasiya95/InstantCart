package in.swiggy.android.dls.cardcontainer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/dls/cardcontainer/CardContainer;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dls/cardcontainer/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/cardcontainer/j;", "elevationConfig", "", "setElevation", "(Lin/swiggy/android/dls/cardcontainer/j;)V", "getDataModel", "()Lin/swiggy/android/dls/cardcontainer/a;", "model", "setDataModel", "(Lin/swiggy/android/dls/cardcontainer/a;)V", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CardContainer extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f44039a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f44040c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = new RectF();
        this.f44040c = new Paint();
        setWillNotDraw(false);
    }

    private final void setElevation(j elevationConfig) {
        float dimension;
        if (elevationConfig instanceof h) {
            dimension = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_0);
        } else if (elevationConfig instanceof i) {
            dimension = getContext().getResources().getDimension(in.swiggy.android.dls.h.card_elevation);
        } else {
            if (!(elevationConfig instanceof g)) {
                androidx.work.impl.model.p.j();
                return;
            }
            dimension = getContext().getResources().getDimension(((g) elevationConfig).f44053a);
        }
        setElevation(dimension);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int iS;
        int dimensionPixelSize;
        canvas.getClass();
        super.dispatchDraw(canvas);
        a aVar = this.f44039a;
        if (aVar != null) {
            com.bumptech.glide.d dVar = aVar.b;
            p pVar = aVar.f44041a;
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = this.f44040c;
            paint.setStyle(style);
            if (pVar instanceof m) {
                Context context = getContext();
                context.getClass();
                iS = kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.colorBorderPrimary);
            } else if (pVar instanceof n) {
                Context context2 = getContext();
                context2.getClass();
                iS = kotlin.jvm.internal.m.S(context2, in.swiggy.android.dls.f.colorBorderSecondary);
            } else if (pVar instanceof o) {
                Context context3 = getContext();
                context3.getClass();
                iS = kotlin.jvm.internal.m.S(context3, in.swiggy.android.dls.f.colorBorderTertiary);
            } else if (pVar instanceof l) {
                Context context4 = getContext();
                context4.getClass();
                iS = kotlin.jvm.internal.m.S(context4, in.swiggy.android.dls.f.colorBackgroundPrimary);
            } else if (!(pVar instanceof k)) {
                androidx.work.impl.model.p.j();
                return;
            } else {
                Context context5 = getContext();
                context5.getClass();
                iS = kotlin.jvm.internal.m.S(context5, ((k) pVar).b.getColorAttr());
            }
            paint.setColor(iS);
            Context context6 = getContext();
            context6.getClass();
            paint.setStrokeWidth(kotlin.jvm.internal.m.k(pVar.a(), context6));
            paint.setStrokeCap(Paint.Cap.ROUND);
            float measuredWidth = getMeasuredWidth();
            float measuredHeight = getMeasuredHeight();
            RectF rectF = this.b;
            rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, measuredWidth, measuredHeight);
            if (Intrinsics.e(dVar, f.f44052m)) {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_0);
            } else if (Intrinsics.e(dVar, f.p)) {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_x_small);
            } else if (Intrinsics.e(dVar, f.n)) {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_small);
            } else if (Intrinsics.e(dVar, f.f44051l)) {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_medium);
            } else if (Intrinsics.e(dVar, f.f44050k)) {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_large);
            } else if (Intrinsics.e(dVar, f.o)) {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_x_large);
            } else if (dVar instanceof d) {
                dimensionPixelSize = getResources().getDimensionPixelSize(((d) dVar).f44047k);
            } else if (Intrinsics.e(dVar, e.f44048k)) {
                Context context7 = getContext();
                context7.getClass();
                dimensionPixelSize = (int) kotlin.jvm.internal.m.T(context7, in.swiggy.android.dls.f.cornerRadiusGenAiRounded);
            } else {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_fifty_percent);
            }
            float f2 = dimensionPixelSize;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        a aVar = this.f44039a;
        if (aVar != null) {
            CardThemeColor cardThemeColor = aVar.f44043d;
            float f2 = aVar.f44044e;
            if (f2 == -1.0f) {
                Context context = getContext();
                context.getClass();
                canvas.drawColor(kotlin.jvm.internal.m.S(context, cardThemeColor.getColorAttr()));
            } else {
                Context context2 = getContext();
                context2.getClass();
                int colorAttr = cardThemeColor.getColorAttr();
                context2.getClass();
                canvas.drawColor(androidx.core.graphics.b.e(kotlin.jvm.internal.m.S(context2, colorAttr), (int) (f2 * 255.0f)));
            }
        }
    }

    public void setDataModel(@NotNull a model) {
        int dimensionPixelSize;
        model.getClass();
        this.f44039a = model;
        setElevation(model.f44042c);
        com.bumptech.glide.d dVar = model.b;
        setClipToOutline(true);
        if (Intrinsics.e(dVar, f.f44052m)) {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_0);
        } else if (Intrinsics.e(dVar, f.p)) {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_x_small);
        } else if (Intrinsics.e(dVar, f.n)) {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_small);
        } else if (Intrinsics.e(dVar, f.f44051l)) {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_medium);
        } else if (Intrinsics.e(dVar, f.f44050k)) {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_large);
        } else if (Intrinsics.e(dVar, f.o)) {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_x_large);
        } else if (dVar instanceof d) {
            dimensionPixelSize = getResources().getDimensionPixelSize(((d) dVar).f44047k);
        } else if (Intrinsics.e(dVar, e.f44048k)) {
            Context context = getContext();
            context.getClass();
            dimensionPixelSize = (int) kotlin.jvm.internal.m.T(context, in.swiggy.android.dls.f.cornerRadiusGenAiRounded);
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.corner_radius_fifty_percent);
        }
        setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(1, dimensionPixelSize, false));
        invalidate();
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m286getDataModel() {
        return this.f44039a;
    }
}
