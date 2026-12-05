package in.swiggy.android.widget.instamart.item.component.shoppingList;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74059a = 1;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f74060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f74061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f74062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f74063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f74064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f74065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f74066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f74067j;

    public a(int[] iArr, float f2, float f3) {
        this.f74066i = iArr;
        this.b = f2;
        this.f74060c = f3;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f3);
        paint.setAntiAlias(true);
        this.f74062e = paint;
        this.f74063f = new Path();
        this.f74067j = new PathMeasure();
        this.f74064g = 0.3f;
        this.f74065h = 0.05f;
    }

    public void a(Canvas canvas, float f2, float f3, float f4, int[] iArr, float[] fArr) {
        float f5 = f4;
        Path path = new Path();
        PathMeasure pathMeasure = (PathMeasure) this.f74067j;
        if (f5 > f3) {
            pathMeasure.getSegment(f3, f5, path, true);
        } else {
            pathMeasure.getSegment(f3, f2, path, true);
            Path path2 = new Path();
            pathMeasure.getSegment(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, path2, true);
            path.addPath(path2);
        }
        float[] fArr2 = new float[2];
        pathMeasure.getPosTan(f3, fArr2, null);
        float[] fArr3 = new float[2];
        if (f5 <= f3) {
            f5 += f2;
        }
        pathMeasure.getPosTan(f5 % f2, fArr3, null);
        LinearGradient linearGradient = new LinearGradient(fArr2[0], fArr2[1], fArr3[0], fArr3[1], iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = this.f74062e;
        paint.setShader(linearGradient);
        paint.setStrokeWidth(this.f74060c);
        canvas.drawPath(path, paint);
    }

    public void b(Canvas canvas, float f2, float f3, float f4, float f5, float f6, int[] iArr, float[] fArr) {
        float f7;
        float f8;
        float f9 = f2;
        PathMeasure pathMeasure = (PathMeasure) this.f74067j;
        float f10 = f4 > f3 ? f4 - f3 : (f9 - f3) + f4;
        float f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f10 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        float f12 = f10 / 20.0f;
        int i2 = 0;
        while (i2 < 20) {
            if (f4 > f3) {
                f7 = (i2 * f12) + f3;
            } else {
                f7 = (i2 * f12) + f3;
                if (f7 > f9) {
                    f7 -= f9;
                }
            }
            if (f4 > f3) {
                float f13 = (i2 + 1) * f12;
                if (f13 > f10) {
                    f13 = f10;
                }
                f8 = f3 + f13;
            } else {
                float f14 = (i2 + 1) * f12;
                if (f14 > f10) {
                    f14 = f10;
                }
                f8 = f3 + f14;
                if (f8 > f9) {
                    f8 -= f9;
                }
            }
            if (f8 != f7) {
                float fA = a1.a(f6, f5, i2 / 19.0f, f5);
                if (fA > f11) {
                    Path path = new Path();
                    if (f8 > f7) {
                        pathMeasure.getSegment(f7, f8, path, true);
                    } else {
                        pathMeasure.getSegment(f7, f9, path, true);
                        Path path2 = new Path();
                        pathMeasure.getSegment(f11, f8, path2, true);
                        path.addPath(path2);
                    }
                    float[] fArr2 = new float[2];
                    pathMeasure.getPosTan(f7, fArr2, null);
                    float[] fArr3 = new float[2];
                    if (f8 <= f7) {
                        f8 += f2;
                    }
                    pathMeasure.getPosTan(f8 % f2, fArr3, null);
                    LinearGradient linearGradient = new LinearGradient(fArr2[0], fArr2[1], fArr3[0], fArr3[1], iArr, fArr, Shader.TileMode.CLAMP);
                    Paint paint = this.f74062e;
                    paint.setShader(linearGradient);
                    paint.setStrokeWidth(fA);
                    canvas.drawPath(path, paint);
                }
                i2++;
                f9 = f2;
                f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            i2++;
            f9 = f2;
            f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
    }

    public void c(Rect rect) {
        Rect rect2 = (Rect) this.f74066i;
        if (Intrinsics.e(rect2, rect)) {
            return;
        }
        rect2.set(rect);
        float f2 = this.f74061d;
        Path path = this.f74063f;
        path.reset();
        if (!rect.isEmpty()) {
            float f3 = this.b;
            if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                float f4 = f2 / 2.0f;
                float fMin = Math.min(rect.width() - f2, rect.height() - f2);
                if (fMin < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fMin = 0.0f;
                }
                float fMin2 = Math.min(f3, fMin);
                this.f74064g = fMin2;
                if (fMin2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    this.f74065h = Math.min(this.f74060c, fMin2 / 2.0f);
                    float f5 = rect.left + f4;
                    float f6 = rect.top + f4;
                    path.moveTo(this.f74064g + f5, f6);
                    path.lineTo(this.f74065h + f5, f6);
                    float f7 = this.f74065h * 2.0f;
                    path.arcTo(f5, f6, f7 + f5, f7 + f6, 270.0f, -90.0f, false);
                    path.lineTo(f5, f6 + this.f74064g);
                }
            }
        }
        d();
    }

    public void d() {
        Integer num = (Integer) this.f74067j;
        if (num != null) {
            int iIntValue = num.intValue();
            if (this.f74064g <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return;
            }
            float f2 = this.f74061d / 2.0f;
            int i2 = iIntValue | (-16777216);
            this.f74062e.setShader(new RadialGradient(getBounds().left + f2, getBounds().top + f2, this.f74064g, new int[]{i2, 16777215 & i2}, (float[]) null, Shader.TileMode.CLAMP));
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x015e  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f2;
        float[] fArr;
        float f3;
        float f4;
        float[] fArr2;
        a aVar;
        int i2 = this.f74059a;
        Paint paint = this.f74062e;
        Path path = this.f74063f;
        switch (i2) {
            case 0:
                int[] iArr = (int[]) this.f74066i;
                canvas.getClass();
                Rect bounds = getBounds();
                bounds.getClass();
                float f5 = this.f74060c / 2.0f;
                RectF rectF = new RectF(bounds.left + f5, bounds.top + f5, bounds.right - f5, bounds.bottom - f5);
                path.reset();
                float f6 = this.b;
                path.addRoundRect(rectF, f6, f6, Path.Direction.CW);
                PathMeasure pathMeasure = (PathMeasure) this.f74067j;
                pathMeasure.setPath(path, false);
                float length = pathMeasure.getLength();
                float f7 = this.f74064g;
                float f8 = f7 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : this.f74061d * length;
                float f9 = f7 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? length : (((1.0f - f7) + this.f74061d) % 1.0f) * length;
                if (f7 < 1.0f) {
                    float fCenterX = rectF.centerX();
                    float fCenterY = rectF.centerY();
                    int length2 = iArr.length;
                    if (length2 != 2) {
                        f2 = 1.0f;
                        fArr = length2 != 3 ? null : new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.3f, 0.6f};
                    } else {
                        f2 = 1.0f;
                        fArr = new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};
                    }
                    if (this.f74064g > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        float f10 = length * this.f74065h;
                        if ((f9 > f8 ? f9 - f8 : (length - f8) + f9) <= 2.0f * f10) {
                            float[] fArr3 = fArr;
                            float f11 = f9;
                            Path path2 = new Path();
                            if (f9 > f8) {
                                pathMeasure.getSegment(f8, f11, path2, true);
                            } else {
                                pathMeasure.getSegment(f8, length, path2, true);
                                Path path3 = new Path();
                                pathMeasure.getSegment(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11, path3, true);
                                path2.addPath(path3);
                            }
                            float[] fArr4 = new float[2];
                            pathMeasure.getPosTan(f8, fArr4, null);
                            float[] fArr5 = new float[2];
                            if (f9 <= f8) {
                                f11 += length;
                            }
                            pathMeasure.getPosTan(f11 % length, fArr5, null);
                            paint.setShader(new LinearGradient(fArr4[0], fArr4[1], fArr5[0], fArr5[1], iArr, fArr3, Shader.TileMode.CLAMP));
                            canvas.drawPath(path2, paint);
                        } else {
                            if (f9 > f8) {
                                f3 = f8 + f10;
                            } else {
                                f3 = f8 + f10;
                                if (f3 > length) {
                                    f3 -= length;
                                }
                            }
                            float f12 = f3;
                            if (f9 > f8) {
                                f4 = f9 - f10;
                            } else {
                                f4 = f9 - f10;
                                if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    f4 += length;
                                }
                            }
                            float f13 = f4;
                            if (f9 > f8) {
                                fArr2 = fArr;
                                b(canvas, length, f8, f12 > f9 ? f9 : f12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f74060c, iArr, fArr2);
                            } else {
                                length = length;
                                fArr2 = fArr;
                                float f14 = f8;
                                float f15 = f14 + f10;
                                float f16 = this.f74060c;
                                if (f15 <= length) {
                                    b(canvas, length, f14, f15, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f16, iArr, fArr2);
                                    f8 = f14;
                                } else {
                                    float f17 = length - f14;
                                    float f18 = f17 / f10;
                                    b(canvas, length, f14, length, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f16 * f18, iArr, fArr2);
                                    float f19 = this.f74060c;
                                    float f20 = f19 * f18;
                                    f8 = f14;
                                    b(canvas, length, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f10 - f17, f20, f19, iArr, fArr2);
                                }
                            }
                            if (f9 > f8) {
                                float f21 = f12 > f9 ? f9 : f12;
                                float f22 = f13 < f8 ? f8 : f13;
                                if (f22 > f21) {
                                    aVar = this;
                                    aVar.a(canvas, length, f21, f22, iArr, fArr2);
                                } else {
                                    aVar = this;
                                }
                            } else {
                                float f23 = f8 + f10;
                                if (f23 > length) {
                                    f23 = f10 - (length - f8);
                                }
                                float f24 = f23;
                                float f25 = f9 - f10;
                                float f26 = f25 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f25 : length + f25;
                                if (f24 < length) {
                                    float f27 = f26 > length ? length : f26;
                                    if (f27 > f24) {
                                        a(canvas, length, f24, f27, iArr, fArr2);
                                    }
                                }
                                if (f26 > length) {
                                    aVar = this;
                                    aVar.a(canvas, length, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f26 - length, iArr, fArr2);
                                } else if (f26 >= f24 || f24 >= length) {
                                    aVar = this;
                                } else {
                                    aVar = this;
                                    float[] fArr6 = fArr2;
                                    aVar.a(canvas, length, f24, length, iArr, fArr6);
                                    aVar.a(canvas, length, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f26, iArr, fArr6);
                                }
                            }
                            if (f9 <= f8) {
                                float f28 = f9;
                                float f29 = f28 - f10;
                                float f30 = aVar.f74060c;
                                if (f29 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    b(canvas, length, length - (f10 - f28), length, (f2 - (f28 / f10)) * f30, f30, iArr, fArr2);
                                    b(canvas, length, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f28, this.f74060c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iArr, fArr2);
                                } else {
                                    aVar.b(canvas, length, f29, f28, f30, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iArr, fArr2);
                                }
                            } else {
                                float f31 = f13 < f12 ? f12 : f13;
                                if (f9 > f31) {
                                    aVar.b(canvas, length, f31, f9, aVar.f74060c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iArr, fArr2);
                                }
                            }
                        }
                    } else {
                        Path path4 = new Path();
                        pathMeasure.getSegment(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, length, path4, true);
                        paint.setShader(new SweepGradient(fCenterX, fCenterY, iArr, fArr));
                        canvas.drawPath(path4, paint);
                    }
                }
                break;
            default:
                canvas.getClass();
                if (((Integer) this.f74067j) != null) {
                    Rect bounds2 = getBounds();
                    bounds2.getClass();
                    c(bounds2);
                    canvas.drawPath(path, paint);
                    break;
                }
                break;
        }
    }

    public void e(int i2) {
        Integer num = (Integer) this.f74067j;
        if (num != null && num.intValue() == i2) {
            return;
        }
        this.f74067j = Integer.valueOf(i2);
        d();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.f74059a) {
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        switch (this.f74059a) {
            case 1:
                rect.getClass();
                c(rect);
                break;
            default:
                super.onBoundsChange(rect);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        switch (this.f74059a) {
            case 0:
                this.f74062e.setAlpha(i2);
                break;
            default:
                this.f74062e.setAlpha(i2);
                invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.f74059a) {
            case 0:
                this.f74062e.setColorFilter(colorFilter);
                break;
            default:
                this.f74062e.setColorFilter(colorFilter);
                invalidateSelf();
                break;
        }
    }

    public a(float f2, float f3, float f4) {
        this.b = f2;
        this.f74060c = f3;
        this.f74061d = f4;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(f4);
        this.f74062e = paint;
        this.f74063f = new Path();
        this.f74066i = new Rect();
    }
}
