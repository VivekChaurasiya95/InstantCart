package in.swiggy.android.feature.homevideopopup.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import in.swiggy.android.commonapp.o;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class RoundCornerProgressBarView extends LinearLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f49158j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayout f49159a;
    public LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GradientDrawable f49160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f49161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f49162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f49163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f49164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f49165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f49166i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerProgressBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        c(context, attributeSet);
    }

    public final void a() {
        int i2 = this.f49166i;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i2);
        float f2 = this.f49161d;
        gradientDrawable.setCornerRadii(new float[]{f2, f2, f2, f2, f2, f2, f2, f2});
        LinearLayout linearLayout = this.f49159a;
        if (linearLayout != null) {
            linearLayout.setBackground(gradientDrawable);
        } else {
            Intrinsics.l("layoutBackground");
            throw null;
        }
    }

    public final void b() {
        int i2 = this.f49161d;
        LinearLayout linearLayout = this.f49159a;
        if (linearLayout == null) {
            Intrinsics.l("layoutBackground");
            throw null;
        }
        int iMin = Math.min(i2, linearLayout.getMeasuredHeight() / 2);
        float f2 = this.f49163f;
        float f3 = this.f49164g;
        float f4 = this.f49162e;
        GradientDrawable gradientDrawable = this.f49160c;
        if (gradientDrawable == null) {
            Intrinsics.l("progressDrawable");
            throw null;
        }
        float f5 = iMin;
        gradientDrawable.setCornerRadii(new float[]{f5, f5, f5, f5, f5, f5, f5, f5});
        LinearLayout linearLayout2 = this.b;
        if (linearLayout2 == null) {
            Intrinsics.l("layoutProgress");
            throw null;
        }
        GradientDrawable gradientDrawable2 = this.f49160c;
        if (gradientDrawable2 == null) {
            Intrinsics.l("progressDrawable");
            throw null;
        }
        linearLayout2.setBackground(gradientDrawable2);
        int i3 = (int) (f4 / (f2 / f3));
        LinearLayout linearLayout3 = this.b;
        if (linearLayout3 == null) {
            Intrinsics.l("layoutProgress");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout3.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = i3;
        int i4 = i3 / 2;
        if (i4 < iMin) {
            int iMax = Math.max(iMin, 0) - i4;
            marginLayoutParams.topMargin = iMax;
            marginLayoutParams.bottomMargin = iMax;
        } else {
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
        }
        LinearLayout linearLayout4 = this.b;
        if (linearLayout4 != null) {
            linearLayout4.setLayoutParams(marginLayoutParams);
        } else {
            Intrinsics.l("layoutProgress");
            throw null;
        }
    }

    public final void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o.RoundCornerProgressBarView);
        typedArrayObtainStyledAttributes.getClass();
        this.f49161d = (int) typedArrayObtainStyledAttributes.getDimension(o.RoundCornerProgressBarView_rcRadius, in.swiggy.android.utils.k.f(30));
        this.f49163f = typedArrayObtainStyledAttributes.getFloat(o.RoundCornerProgressBarView_rcMax, 100.0f);
        this.f49164g = typedArrayObtainStyledAttributes.getFloat(o.RoundCornerProgressBarView_rcProgress, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f49166i = typedArrayObtainStyledAttributes.getColor(o.RoundCornerProgressBarView_rcBackgroundColor, -1);
        this.f49165h = typedArrayObtainStyledAttributes.getColor(o.RoundCornerProgressBarView_rcProgressColor, -1);
        typedArrayObtainStyledAttributes.recycle();
        int i2 = this.f49165h;
        if (i2 != -1) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(i2);
            this.f49160c = gradientDrawable;
        }
        removeAllViews();
        LayoutInflater.from(context).inflate(in.swiggy.android.commonapp.i.layout_round_corner_progress_bar, this);
        View viewFindViewById = findViewById(in.swiggy.android.commonapp.h.layout_background);
        viewFindViewById.getClass();
        this.f49159a = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(in.swiggy.android.commonapp.h.layout_progress);
        viewFindViewById2.getClass();
        this.b = (LinearLayout) viewFindViewById2;
    }

    public final float getMax() {
        return this.f49163f;
    }

    public final float getProgress() {
        return this.f49164g;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        a();
        b();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f49162e = i2;
        a();
        post(new d(this, 4));
    }

    public final void setMax(float f2) {
        if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            this.f49163f = f2;
        }
        if (this.f49164g > f2) {
            this.f49164g = f2;
        }
        b();
    }

    public final void setOnProgressChangedListener(@NotNull j jVar) {
        jVar.getClass();
    }

    public final void setProgress(float f2) {
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            this.f49164g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f49164g = Math.min(f2, this.f49163f);
        }
        b();
    }

    public final void setProgressBackgroundColor(int i2) {
        this.f49166i = i2;
        a();
    }

    public final void setProgressColor(int i2) {
        this.f49165h = i2;
        if (i2 != -1) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(i2);
            this.f49160c = gradientDrawable;
        }
        b();
    }

    public final void setRadius(int i2) {
        if (i2 >= 0) {
            this.f49161d = i2;
        }
        a();
        b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerProgressBarView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        attributeSet.getClass();
        c(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerProgressBarView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        attributeSet.getClass();
        c(context, attributeSet);
    }
}
