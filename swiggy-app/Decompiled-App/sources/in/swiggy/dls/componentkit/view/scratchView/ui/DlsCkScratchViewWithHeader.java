package in.swiggy.dls.componentkit.view.scratchView.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.view.RoundedFrameLayout;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class DlsCkScratchViewWithHeader extends RoundedFrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsCkScratchView f82320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f82321i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f82322j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ShapeableImageView f82323k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f82324l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f82325m;
    public Drawable n;
    public Bitmap o;
    public Bitmap p;
    public Integer q;
    public Pair r;
    public Bitmap s;
    public CharSequence t;
    public Integer u;
    public Pair v;
    public boolean w;
    public a x;
    public Function1 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DlsCkScratchViewWithHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        context.getClass();
        DlsCkScratchView dlsCkScratchView = new DlsCkScratchView(context, null, 2, 0 == true ? 1 : 0);
        this.f82320h = dlsCkScratchView;
        View viewInflate = LayoutInflater.from(context).inflate(i.dls_ck_scratch_view_with_header_v2, (ViewGroup) this, false);
        this.f82321i = viewInflate;
        View viewFindViewById = viewInflate.findViewById(g.overlay_title_tv);
        viewFindViewById.getClass();
        this.f82322j = (DlsTextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(g.overlay_logo_iv);
        viewFindViewById2.getClass();
        this.f82323k = (ShapeableImageView) viewFindViewById2;
        addView(dlsCkScratchView, new FrameLayout.LayoutParams(-1, -1));
        setClickable(true);
        setFocusable(true);
        setClipToOutline(true);
        float dimensionPixelSize = getResources().getDimensionPixelSize(h.corner_radius_small);
        a(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        DlsCkScratchView dlsCkScratchView = this.f82320h;
        if (view == dlsCkScratchView) {
            super.addView(view, i2, layoutParams);
        } else {
            dlsCkScratchView.addView(view, i2, layoutParams);
        }
    }

    public final void b() {
        Drawable drawable;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmapD;
        Bitmap bitmap;
        Integer num;
        Bitmap bitmap2;
        if (!this.w && (drawable = this.f82324l) != null && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmap3 = this.o;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                bitmap3.recycle();
            }
            int width = getWidth();
            int height = getHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, config);
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            int width2 = getWidth();
            int height2 = getHeight();
            int iHashCode = drawable.hashCode();
            Pair pair = new Pair(Integer.valueOf(width2), Integer.valueOf(height2));
            if (this.p == null || (num = this.q) == null || num.intValue() != iHashCode || !Intrinsics.e(this.r, pair) || (bitmap2 = this.p) == null || bitmap2.isRecycled() || (bitmapCreateBitmap = this.p) == null) {
                Bitmap bitmap4 = this.p;
                if (bitmap4 != null && !bitmap4.isRecycled()) {
                    bitmap4.recycle();
                }
                bitmapCreateBitmap = Bitmap.createBitmap(width2, height2, config);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                drawable.mutate();
                drawable.setBounds(0, 0, width2, height2);
                drawable.draw(canvas2);
                this.p = bitmapCreateBitmap;
                this.q = Integer.valueOf(iHashCode);
                this.r = pair;
            }
            canvas.drawBitmap(bitmapCreateBitmap, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (Paint) null);
            int width3 = getWidth();
            int height3 = getHeight();
            Drawable drawable2 = this.n;
            Integer numValueOf = drawable2 != null ? Integer.valueOf(drawable2.hashCode()) : null;
            Pair pair2 = new Pair(Integer.valueOf(width3), Integer.valueOf(height3));
            if (this.s == null || !Intrinsics.e(this.t, this.f82325m) || !Intrinsics.e(this.u, numValueOf) || !Intrinsics.e(this.v, pair2) || (bitmap = this.s) == null || bitmap.isRecycled() || (bitmapD = this.s) == null) {
                Bitmap bitmap5 = this.s;
                if (bitmap5 != null && !bitmap5.isRecycled()) {
                    bitmap5.recycle();
                }
                CharSequence charSequence = this.f82325m;
                if (charSequence != null) {
                    this.f82322j.setText(charSequence);
                }
                this.f82323k.setImageDrawable(this.n);
                bitmapD = d(width3, height3);
                this.s = bitmapD;
                this.t = this.f82325m;
                this.u = numValueOf;
                this.v = pair2;
            }
            canvas.drawBitmap(bitmapD, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (Paint) null);
            Paint paint = new Paint(1);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
            canvas.drawBitmap(bitmapCreateBitmap, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, paint);
            paint.setXfermode(null);
            this.o = bitmapCreateBitmap2;
            this.f82320h.setOverlayBitmap(bitmapCreateBitmap2);
        }
    }

    public final void c() {
        Bitmap bitmap = this.o;
        if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            Bitmap bitmap2 = this.s;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            this.s = null;
            this.t = null;
            this.u = null;
            CharSequence charSequence = this.f82325m;
            if (charSequence != null) {
                this.f82322j.setText(charSequence);
            }
            this.f82323k.setImageDrawable(this.n);
            Bitmap bitmapD = d(bitmap.getWidth(), bitmap.getHeight());
            try {
                if (bitmap.isRecycled()) {
                    bitmapD.recycle();
                    return;
                }
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
                new Canvas(bitmap).drawBitmap(bitmapD, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, paint);
                paint.setXfermode(null);
                bitmapD.recycle();
                invalidate();
            } catch (Throwable th) {
                bitmapD.recycle();
                throw th;
            }
        }
    }

    public final Bitmap d(int i2, int i3) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        View view = this.f82321i;
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        view.layout(0, 0, i2, view.getMeasuredHeight());
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        super.dispatchDraw(canvas);
        Function1 function1 = this.y;
        if (function1 != null) {
            function1.invoke(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.p;
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        this.p = null;
        this.q = null;
        this.r = null;
        Bitmap bitmap2 = this.s;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            bitmap2.recycle();
        }
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        Bitmap bitmap3 = this.o;
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
        this.o = null;
        this.f82324l = null;
        this.f82325m = null;
        this.n = null;
        this.x = null;
        this.y = null;
        this.f82320h.setScratchListener(null);
    }

    @Override // in.swiggy.dls.componentkit.view.RoundedFrameLayout, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this.w) {
            return;
        }
        b();
    }

    public final void setCouponBounds(Rect rect) {
        this.f82320h.setCouponBounds(rect);
    }

    public final void setOnDrawCallback(Function1<? super Canvas, Unit> function1) {
        this.y = function1;
    }

    public final void setOverlayDrawable(Drawable drawable) {
        this.f82324l = drawable;
        b();
    }

    public final void setOverlayImgCornerRadius(float f2) {
        this.f82320h.setOverlayImgCornerRadius(f2);
    }

    public final void setOverlayLogoDrawable(Drawable drawable) {
        this.n = drawable;
        if (this.w) {
            c();
        } else {
            b();
        }
    }

    public final void setOverlayTitle(CharSequence charSequence) {
        this.f82325m = charSequence;
        if (this.w) {
            c();
        } else {
            b();
        }
    }

    public final void setRevealEntireScratchCard(boolean z) {
        this.f82320h.setRevealEntireScratchCard(z);
    }

    public final void setScratchListener(a aVar) {
        this.x = aVar;
        this.f82320h.setScratchListener(new b(this));
    }

    public final void setScratchStrokeWidth(float f2) {
        this.f82320h.setScratchStrokeWidth(f2);
    }

    public final void setScratchThreshold(float f2) {
        this.f82320h.setScratchThreshold(f2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DlsCkScratchViewWithHeader(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DlsCkScratchViewWithHeader(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
