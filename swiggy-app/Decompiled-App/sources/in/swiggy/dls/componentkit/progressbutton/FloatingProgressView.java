package in.swiggy.dls.componentkit.progressbutton;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.r;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0011R*\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lin/swiggy/dls/componentkit/progressbutton/FloatingProgressView;", "Landroid/view/View;", "", "Lin/swiggy/dls/componentkit/progressbutton/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/componentkit/progressbutton/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/progressbutton/a;)V", "setDataModel2", "value", "iconResId", "Ljava/lang/Integer;", "setIconResId", "(Ljava/lang/Integer;)V", "", "getProgress", "()F", "setProgress", "(F)V", "progress", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FloatingProgressView extends View {
    public static final /* synthetic */ int v = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f81521a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f81522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f81523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f81524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f81526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f81527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f81528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f81529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Bitmap f81530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ValueAnimator f81531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f81532m;
    public float n;
    public boolean o;
    public Long p;
    public float q;
    public final Paint r;
    public final Paint s;
    public final Paint t;
    public final Paint u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingProgressView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f81522c = 1.0f;
        this.f81523d = -1;
        this.f81524e = -1;
        this.f81525f = -1;
        this.f81526g = -1;
        this.f81527h = g.j(3.0f, getContext());
        this.f81528i = g.j(4.0f, getContext());
        this.f81529j = 100L;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        this.r = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        this.s = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        this.t = paint3;
        this.u = new Paint(1);
    }

    private final void setIconResId(Integer num) {
        Bitmap bitmapCreateBitmap = null;
        if (num != null) {
            Drawable drawable = getContext().getDrawable(num.intValue());
            if (drawable != null) {
                bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
            }
        }
        this.f81530k = bitmapCreateBitmap;
        invalidate();
    }

    /* JADX INFO: renamed from: getProgress, reason: from getter */
    public final float getN() {
        return this.n;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f2 = this.f81527h;
        float f3 = width - (f2 / 2.0f);
        float f4 = f3 - this.f81528i;
        float f5 = this.f81532m;
        float f6 = this.b;
        float fC = r.c((f5 - f6) / (this.f81522c - f6), b.DEFAULT_ASPECT_RATIO, 1.0f);
        int i2 = this.f81523d;
        Paint paint = this.r;
        paint.setColor(i2);
        paint.setStrokeWidth(f2);
        float f7 = width - f3;
        float f8 = height - f3;
        float f9 = width + f3;
        float f10 = f3 + height;
        canvas.drawArc(f7, f8, f9, f10, -90.0f, 360.0f, false, paint);
        int i3 = this.f81524e;
        Paint paint2 = this.s;
        paint2.setColor(i3);
        paint2.setStrokeWidth(f2);
        canvas.drawArc(f7, f8, f9, f10, -90.0f, fC * 360.0f, false, paint2);
        if (fC >= 1.0f) {
            if (!this.o) {
                if (this.p == null) {
                    this.p = Long.valueOf(System.currentTimeMillis());
                    this.q = b.DEFAULT_ASPECT_RATIO;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l2 = this.p;
                l2.getClass();
                if (jCurrentTimeMillis - l2.longValue() >= this.f81529j) {
                    this.o = true;
                }
            }
            if (this.o) {
                float f11 = this.q + 0.09f;
                if (f11 > 1.0f) {
                    f11 = 1.0f;
                }
                this.q = f11;
            }
        } else {
            this.o = false;
            this.p = null;
            this.q = b.DEFAULT_ASPECT_RATIO;
        }
        int i4 = this.f81525f;
        int i5 = this.f81526g;
        float f12 = this.q;
        int iArgb = Color.argb(Color.alpha(i4) + ((int) ((Color.alpha(i5) - Color.alpha(i4)) * f12)), Color.red(i4) + ((int) ((Color.red(i5) - Color.red(i4)) * f12)), Color.green(i4) + ((int) ((Color.green(i5) - Color.green(i4)) * f12)), Color.blue(i4) + ((int) ((Color.blue(i5) - Color.blue(i4)) * f12)));
        Paint paint3 = this.t;
        paint3.setColor(iArgb);
        canvas.drawCircle(width, height, f4, paint3);
        Bitmap bitmap = this.f81530k;
        if (bitmap != null) {
            int i6 = fC >= 1.0f ? 255 : 132;
            Paint paint4 = this.u;
            paint4.setAlpha(i6);
            canvas.drawBitmap(bitmap, width - (bitmap.getWidth() / 2.0f), height - (bitmap.getHeight() / 2.0f), paint4);
        }
        boolean z = this.o;
        if (!z && fC >= 1.0f) {
            postInvalidateOnAnimation();
        } else {
            if (!z || this.q >= 1.0f) {
                return;
            }
            postInvalidateOnAnimation();
        }
    }

    public void setDataModel(@NotNull a model) {
        model.getClass();
        this.f81521a = model;
        this.b = model.f81533a;
        this.f81522c = model.b;
        Context context = getContext();
        context.getClass();
        this.f81523d = in.swiggy.android.feature.logout.a.g0(context, model.f81534c.getColorAttr());
        Context context2 = getContext();
        context2.getClass();
        this.f81524e = in.swiggy.android.feature.logout.a.g0(context2, model.f81535d.getColorAttr());
        Context context3 = getContext();
        context3.getClass();
        this.f81525f = in.swiggy.android.feature.logout.a.g0(context3, model.f81536e.getColorAttr());
        Context context4 = getContext();
        context4.getClass();
        this.f81526g = in.swiggy.android.feature.logout.a.g0(context4, model.f81537f.getColorAttr());
        int i2 = model.f81538g;
        if (i2 != -1) {
            setIconResId(Integer.valueOf(i2));
        }
        invalidate();
    }

    public final void setDataModel2(a model) {
        if (model != null) {
            setDataModel(model);
        }
    }

    public final void setProgress(float f2) {
        float fC = r.c(f2, this.b, this.f81522c);
        if (this.n == fC) {
            return;
        }
        this.n = fC;
        ValueAnimator valueAnimator = this.f81531l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f81532m, fC);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(this, 8));
        valueAnimatorOfFloat.start();
        this.f81531l = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m394getDataModel() {
        return this.f81521a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatingProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatingProgressView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ FloatingProgressView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
