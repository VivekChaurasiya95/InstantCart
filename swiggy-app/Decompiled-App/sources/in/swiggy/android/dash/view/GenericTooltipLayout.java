package in.swiggy.android.dash.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.ui.b0;
import defpackage.w;
import in.swiggy.android.dash.timeline.list.viewModel.f;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class GenericTooltipLayout extends FrameLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f41359j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41360a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f41361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f41362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f41364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f41365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f41366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f41367i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTooltipLayout(Context context) {
        super(context);
        context.getClass();
        this.f41361c = 15.0f;
        this.f41362d = 9.0f;
        this.f41363e = -16776961;
        this.f41364f = new ArrayList();
        this.f41365g = new Paint(1);
        this.f41366h = new Path();
        this.f41367i = new f(21);
        setWillNotDraw(false);
    }

    public final void a(float f2) {
        View view = this.b;
        if (view != null) {
            view.setX(view.getX());
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.setY(view2.getY());
        }
    }

    public final int b(float f2) {
        return (int) (getContext().getResources().getDisplayMetrics().density * f2);
    }

    public final void c(View view, float f2, float f3) {
        if (this.f41360a == 0) {
            Rect rect = new Rect();
            View view2 = this.b;
            if (view2 != null) {
                view2.getHeight();
            }
            View view3 = this.b;
            int width = view3 != null ? view3.getWidth() : 0;
            view.getGlobalVisibleRect(rect);
            int i2 = rect.left;
            int iA = w.a(rect.right, i2, 2, i2);
            int i3 = width / 2;
            int iB = (b(f2) + ((iA - i3) - ((iA + i3) - getWidth()))) - getPaddingEnd();
            if (iB < getPaddingStart()) {
                iB += (getPaddingStart() - iB) / 2;
            }
            int iB2 = b(f3) + b(this.f41362d) + rect.bottom;
            Integer numValueOf = Integer.valueOf(b(f2) + iA);
            Integer numValueOf2 = Integer.valueOf(b(f3) + rect.bottom);
            Pair pair = new Pair(numValueOf, numValueOf2);
            Pair pair2 = new Pair(Integer.valueOf(numValueOf.intValue() - (b(this.f41361c) / 2)), Integer.valueOf(b(this.f41362d) + numValueOf2.intValue()));
            Pair pair3 = new Pair(Integer.valueOf((b(this.f41361c) / 2) + numValueOf.intValue()), Integer.valueOf(b(this.f41362d) + numValueOf2.intValue()));
            ArrayList arrayList = this.f41364f;
            arrayList.clear();
            arrayList.add(pair);
            arrayList.add(pair2);
            arrayList.add(pair3);
            View view4 = this.b;
            if (view4 != null) {
                view4.setX(iB);
            }
            View view5 = this.b;
            if (view5 != null) {
                view5.setY(iB2);
            }
            setOnClickListener(new b0(this, 14));
            invalidate();
        }
    }

    public final int getArrowColor() {
        return this.f41363e;
    }

    public final float getArrowHeightDp() {
        return this.f41362d;
    }

    public final float getArrowWidthDp() {
        return this.f41361c;
    }

    public final View getContentView() {
        return this.b;
    }

    public final int getDisplayMode() {
        return this.f41360a;
    }

    @NotNull
    public final Function0<Unit> getOutsideClickListner() {
        return this.f41367i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        Path path = this.f41366h;
        path.reset();
        ArrayList arrayList = this.f41364f;
        if (arrayList.size() == 3) {
            path.moveTo(((Number) ((Pair) arrayList.get(0)).f87263a).intValue(), ((Number) ((Pair) arrayList.get(0)).b).intValue());
            path.lineTo(((Number) ((Pair) arrayList.get(1)).f87263a).intValue(), ((Number) ((Pair) arrayList.get(1)).b).intValue());
            path.lineTo(((Number) ((Pair) arrayList.get(2)).f87263a).intValue(), ((Number) ((Pair) arrayList.get(2)).b).intValue());
        }
        path.close();
        int i2 = this.f41363e;
        Paint paint = this.f41365g;
        paint.setColor(i2);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawPath(path, paint);
    }

    public final void setArrowColor(int i2) {
        this.f41363e = i2;
        invalidate();
    }

    public final void setArrowHeightDp(float f2) {
        this.f41362d = f2;
        invalidate();
    }

    public final void setArrowWidthDp(float f2) {
        this.f41361c = f2;
        invalidate();
    }

    public final void setContentView(View view) {
        removeAllViews();
        addView(view);
        this.b = view;
        invalidate();
    }

    public final void setDisplayMode(int i2) {
        this.f41360a = i2;
        invalidate();
    }

    public final void setOutsideClickListner(@NotNull Function0<Unit> function0) {
        function0.getClass();
        this.f41367i = function0;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTooltipLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f41361c = 15.0f;
        this.f41362d = 9.0f;
        this.f41363e = -16776961;
        this.f41364f = new ArrayList();
        this.f41365g = new Paint(1);
        this.f41366h = new Path();
        this.f41367i = new f(21);
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTooltipLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f41361c = 15.0f;
        this.f41362d = 9.0f;
        this.f41363e = -16776961;
        this.f41364f = new ArrayList();
        this.f41365g = new Paint(1);
        this.f41366h = new Path();
        this.f41367i = new f(21);
        setWillNotDraw(false);
    }
}
