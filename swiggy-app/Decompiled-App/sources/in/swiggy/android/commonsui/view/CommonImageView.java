package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes4.dex */
public class CommonImageView extends AppCompatImageView implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Paint f32701h = new Paint(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32702a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f32705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32707g;

    public CommonImageView(Context context) {
        super(context);
        this.f32702a = 4;
        this.b = false;
        this.f32703c = false;
        this.f32704d = 0;
        this.f32705e = new Path();
        this.f32706f = getContext().getColor(in.swiggy.android.commonsui.ui.f.blackGrape70opacity5);
        this.f32707g = -1;
        if (isInEditMode()) {
            return;
        }
        c(null);
    }

    public final void c(AttributeSet attributeSet) {
        this.f32704d = getVisibility();
        int color = getContext().getColor(in.swiggy.android.commonsui.ui.f.pale_grey);
        Paint paint = f32701h;
        paint.setColor(color);
        paint.setStyle(Paint.Style.FILL);
        setWillNotDraw(false);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, in.swiggy.android.commonsui.ui.p.CommonImageView);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonImageView_visibilityWhenLoading)) {
                this.f32702a = typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.CommonImageView_visibilityWhenLoading, 4);
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonImageView_shimColor)) {
                this.f32706f = typedArrayObtainStyledAttributes.getColor(in.swiggy.android.commonsui.ui.p.CommonImageView_shimColor, getResources().getColor(in.swiggy.android.commonsui.ui.f.blackGrape70opacity5));
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonImageView_shimMode)) {
                this.f32707g = typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.CommonImageView_shimMode, 1);
            }
            setGrayScale(typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.CommonImageView_grayScale) ? typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonsui.ui.p.CommonImageView_grayScale, false) : false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b) {
            return;
        }
        setVisibility(this.f32704d);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.b) {
            super.onDraw(canvas);
            return;
        }
        Path path = this.f32705e;
        path.reset();
        int paddingLeft = getPaddingLeft();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        float f2 = paddingLeft;
        path.moveTo(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float f3 = width;
        path.lineTo(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float f4 = height;
        path.lineTo(f3, f4);
        path.lineTo(f2, f4);
        path.lineTo(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        canvas.drawPath(path, f32701h);
    }

    @Override // in.swiggy.android.commonsui.view.f
    public void setContentLoading(boolean z) {
        this.b = z;
        if (!z) {
            setVisibility(this.f32704d);
            return;
        }
        this.f32703c = true;
        setVisibility(this.f32702a);
        this.f32703c = false;
    }

    public void setGrayScale(boolean z) {
        if (z) {
            setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new ColorMatrix(new float[]{0.3f, 0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.1f, 0.7f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.1f, 0.5f, 0.2f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}))));
            return;
        }
        int i2 = this.f32707g;
        if (i2 == -1) {
            clearColorFilter();
            return;
        }
        int i3 = this.f32706f;
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        switch (i2) {
            case 2:
                mode = PorterDuff.Mode.CLEAR;
                break;
            case 3:
                mode = PorterDuff.Mode.DARKEN;
                break;
            case 4:
                mode = PorterDuff.Mode.DST;
                break;
            case 5:
                mode = PorterDuff.Mode.DST_ATOP;
                break;
            case 6:
                mode = PorterDuff.Mode.DST_IN;
                break;
            case 7:
                mode = PorterDuff.Mode.DST_OUT;
                break;
            case 8:
                mode = PorterDuff.Mode.DST_OVER;
                break;
            case 9:
                mode = PorterDuff.Mode.LIGHTEN;
                break;
            case 10:
                mode = PorterDuff.Mode.MULTIPLY;
                break;
            case 11:
                mode = PorterDuff.Mode.OVERLAY;
                break;
            case 12:
                mode = PorterDuff.Mode.SCREEN;
                break;
            case 13:
                mode = PorterDuff.Mode.SRC;
                break;
            case 14:
                mode = PorterDuff.Mode.SRC_ATOP;
                break;
            case 15:
                mode = PorterDuff.Mode.SRC_IN;
                break;
            case 16:
                mode = PorterDuff.Mode.SRC_OUT;
                break;
            case 17:
                mode = PorterDuff.Mode.SRC_OVER;
                break;
            case 18:
                mode = PorterDuff.Mode.XOR;
                break;
        }
        setColorFilter(i3, mode);
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i2) {
        if (!this.f32703c) {
            this.f32704d = i2;
        }
        super.setVisibility(i2);
    }

    public CommonImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32702a = 4;
        this.b = false;
        this.f32703c = false;
        this.f32704d = 0;
        this.f32705e = new Path();
        this.f32706f = getContext().getColor(in.swiggy.android.commonsui.ui.f.blackGrape70opacity5);
        this.f32707g = -1;
        if (isInEditMode()) {
            return;
        }
        c(attributeSet);
    }

    public CommonImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f32702a = 4;
        this.b = false;
        this.f32703c = false;
        this.f32704d = 0;
        this.f32705e = new Path();
        this.f32706f = getContext().getColor(in.swiggy.android.commonsui.ui.f.blackGrape70opacity5);
        this.f32707g = -1;
        if (isInEditMode()) {
            return;
        }
        c(attributeSet);
    }
}
