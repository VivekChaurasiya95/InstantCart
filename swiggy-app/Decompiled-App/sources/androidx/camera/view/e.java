package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final PreviewView$ScaleType f1982i = PreviewView$ScaleType.FILL_CENTER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Size f1983a;
    public Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f1985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PreviewView$ScaleType f1989h;

    public final Matrix a(int i2, Rect rect, Size size) {
        Matrix matrix = null;
        if (!f()) {
            return null;
        }
        Matrix matrix2 = new Matrix();
        if (f()) {
            matrix = new Matrix(this.f1985d);
            matrix.postConcat(c(size, i2));
        }
        matrix.invert(matrix2);
        Matrix matrix3 = new Matrix();
        matrix3.setRectToRect(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, rect.width(), rect.height()), new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix2.postConcat(matrix3);
        return matrix2;
    }

    public final Size b() {
        return androidx.camera.core.impl.utils.q.c(this.f1984c) ? new Size(this.b.height(), this.b.width()) : new Size(this.b.width(), this.b.height());
    }

    public final Matrix c(Size size, int i2) {
        Matrix.ScaleToFit scaleToFit;
        RectF rectF;
        in.swiggy.android.feature.logout.a.o(f(), null);
        if (androidx.camera.core.impl.utils.q.d(size, true, b())) {
            rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, size.getWidth(), size.getHeight());
        } else {
            RectF rectF2 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, size.getWidth(), size.getHeight());
            Size sizeB = b();
            RectF rectF3 = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, sizeB.getWidth(), sizeB.getHeight());
            Matrix matrix = new Matrix();
            PreviewView$ScaleType previewView$ScaleType = this.f1989h;
            switch (d.f1981a[previewView$ScaleType.ordinal()]) {
                case 1:
                case 2:
                    scaleToFit = Matrix.ScaleToFit.CENTER;
                    break;
                case 3:
                case 4:
                    scaleToFit = Matrix.ScaleToFit.END;
                    break;
                case 5:
                case 6:
                    scaleToFit = Matrix.ScaleToFit.START;
                    break;
                default:
                    in.swiggy.android.instamart_widgets.di.b.u("PreviewTransform", "Unexpected crop rect: " + previewView$ScaleType);
                    scaleToFit = Matrix.ScaleToFit.FILL;
                    break;
            }
            if (previewView$ScaleType == PreviewView$ScaleType.FIT_CENTER || previewView$ScaleType == PreviewView$ScaleType.FIT_START || previewView$ScaleType == PreviewView$ScaleType.FIT_END) {
                matrix.setRectToRect(rectF3, rectF2, scaleToFit);
            } else {
                matrix.setRectToRect(rectF2, rectF3, scaleToFit);
                matrix.invert(matrix);
            }
            matrix.mapRect(rectF3);
            if (i2 == 1) {
                float width = size.getWidth() / 2.0f;
                float f2 = width + width;
                rectF = new RectF(f2 - rectF3.right, rectF3.top, f2 - rectF3.left, rectF3.bottom);
            } else {
                rectF = rectF3;
            }
        }
        Matrix matrixA = androidx.camera.core.impl.utils.q.a(new RectF(this.b), rectF, this.f1984c, false);
        if (this.f1987f && this.f1988g) {
            boolean zC = androidx.camera.core.impl.utils.q.c(this.f1984c);
            Rect rect = this.b;
            if (zC) {
                matrixA.preScale(1.0f, -1.0f, rect.centerX(), this.b.centerY());
                return matrixA;
            }
            matrixA.preScale(-1.0f, 1.0f, rect.centerX(), this.b.centerY());
        }
        return matrixA;
    }

    public final Matrix d() {
        in.swiggy.android.feature.logout.a.o(f(), null);
        RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f1983a.getWidth(), this.f1983a.getHeight());
        return androidx.camera.core.impl.utils.q.a(rectF, rectF, !this.f1988g ? this.f1984c : -in.swiggy.android.accounts.utils.b.E(this.f1986e), false);
    }

    public final RectF e(Size size, int i2) {
        in.swiggy.android.feature.logout.a.o(f(), null);
        Matrix matrixC = c(size, i2);
        RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f1983a.getWidth(), this.f1983a.getHeight());
        matrixC.mapRect(rectF);
        return rectF;
    }

    public final boolean f() {
        return (this.b == null || this.f1983a == null || !(!this.f1988g || this.f1986e != -1)) ? false : true;
    }
}
