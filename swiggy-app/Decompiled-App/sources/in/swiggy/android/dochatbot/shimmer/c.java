package in.swiggy.android.dochatbot.shimmer;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.a1;
import androidx.camera.view.l;
import com.google.android.material.shape.o;
import com.google.android.material.shape.q;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45553a = 0;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f45554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f45555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f45556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f45557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f45558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f45559h;

    public c(float f2, int[] iArr, o oVar) {
        oVar.getClass();
        this.b = f2;
        this.f45555d = iArr;
        this.f45556e = oVar;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f2);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.f45554c = paint;
        this.f45557f = new Path();
        this.f45558g = new RectF();
        this.f45559h = new q();
    }

    public void a() {
        b bVar;
        ValueAnimator valueAnimator = (ValueAnimator) this.f45557f;
        if (valueAnimator == null || valueAnimator.isStarted() || (bVar = (b) this.f45558g) == null || bVar == null || !bVar.p || getCallback() == null) {
            return;
        }
        valueAnimator.start();
    }

    public void d() {
        b bVar;
        Integer numValueOf;
        Shader radialGradient;
        Integer num = 0;
        Rect bounds = getBounds();
        bounds.getClass();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth == 0 || iHeight == 0 || (bVar = (b) this.f45558g) == null) {
            return;
        }
        int iB = bVar.f45546g;
        if (iB <= 0) {
            iB = kotlin.math.c.b(bVar.f45548i * iWidth);
        }
        Integer numValueOf2 = Integer.valueOf(iB);
        b bVar2 = (b) this.f45558g;
        Shader shader = null;
        shader = null;
        if (bVar2 != null) {
            int iB2 = bVar2.f45547h;
            if (iB2 <= 0) {
                iB2 = kotlin.math.c.b(bVar2.f45549j * iHeight);
            }
            numValueOf = Integer.valueOf(iB2);
        } else {
            numValueOf = null;
        }
        b bVar3 = (b) this.f45558g;
        Integer numValueOf3 = bVar3 != null ? Integer.valueOf(bVar3.f45545f) : null;
        boolean z = true;
        float fIntValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (numValueOf3 == null || numValueOf3.intValue() != 0) {
            if (numValueOf3 != null && numValueOf3.intValue() == 1) {
                int iIntValue = numValueOf2.intValue();
                int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
                if (iIntValue < iIntValue2) {
                    iIntValue = iIntValue2;
                }
                double dSqrt = ((double) iIntValue) / Math.sqrt(2.0d);
                float fIntValue2 = numValueOf2.intValue() / 2.0f;
                if (numValueOf != null) {
                    fIntValue = numValueOf.intValue() / 2.0f;
                }
                float f2 = fIntValue;
                float f3 = (float) dSqrt;
                b bVar4 = (b) this.f45558g;
                radialGradient = new RadialGradient(fIntValue2, f2, f3, bVar4 != null ? bVar4.b : new int[0], bVar4 != null ? bVar4.f45541a : new float[0], Shader.TileMode.CLAMP);
            }
            this.f45554c.setShader(shader);
        }
        b bVar5 = (b) this.f45558g;
        Integer numValueOf4 = bVar5 != null ? Integer.valueOf(bVar5.f45542c) : null;
        if ((numValueOf4 == null || numValueOf4.intValue() != 1) && (numValueOf4 == null || numValueOf4.intValue() != 3)) {
            z = false;
        }
        if (z) {
            numValueOf2 = num;
        }
        num = z ? numValueOf : 0;
        float fIntValue3 = numValueOf2.intValue();
        if (num != null) {
            fIntValue = num.intValue();
        }
        float f4 = fIntValue;
        b bVar6 = (b) this.f45558g;
        radialGradient = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntValue3, f4, bVar6 != null ? bVar6.b : new int[0], bVar6 != null ? bVar6.f45541a : new float[0], Shader.TileMode.CLAMP);
        shader = radialGradient;
        this.f45554c.setShader(shader);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float fA;
        float f2;
        float fA2;
        b bVar;
        int i2 = this.f45553a;
        Paint paint = this.f45554c;
        switch (i2) {
            case 0:
                Matrix matrix = (Matrix) this.f45556e;
                Rect rect = (Rect) this.f45555d;
                canvas.getClass();
                if (((b) this.f45558g) != null && paint.getShader() != null) {
                    b bVar2 = (b) this.f45558g;
                    float fTan = (float) Math.tan(Math.toRadians(bVar2 != null ? bVar2.f45552m : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
                    float fWidth = (rect.width() * fTan) + rect.height();
                    float fHeight = (fTan * rect.height()) + rect.width();
                    float fFloatValue = this.b;
                    float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if (fFloatValue < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        ValueAnimator valueAnimator = (ValueAnimator) this.f45557f;
                        if (valueAnimator != null) {
                            Object animatedValue = valueAnimator.getAnimatedValue();
                            animatedValue.getClass();
                            fFloatValue = ((Float) animatedValue).floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                    }
                    b bVar3 = (b) this.f45558g;
                    Integer numValueOf = bVar3 != null ? Integer.valueOf(bVar3.f45542c) : null;
                    if (numValueOf == null || numValueOf.intValue() != 0) {
                        if (numValueOf != null && numValueOf.intValue() == 2) {
                            fA = a1.a(-fHeight, fHeight, fFloatValue, fHeight);
                        } else {
                            if (numValueOf != null && numValueOf.intValue() == 1) {
                                float f4 = -fWidth;
                                fA2 = a1.a(fWidth, f4, fFloatValue, f4);
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                fA2 = a1.a(-fWidth, fWidth, fFloatValue, fWidth);
                            } else {
                                fA = 0.0f;
                                f2 = 0.0f;
                            }
                            f2 = fA2;
                            fA = 0.0f;
                        }
                        matrix.reset();
                        bVar = (b) this.f45558g;
                        if (bVar != null) {
                            f3 = bVar.f45552m;
                        }
                        matrix.setRotate(f3, rect.width() / 2.0f, rect.height() / 2.0f);
                        matrix.preTranslate(fA, f2);
                        paint.getShader().setLocalMatrix(matrix);
                        canvas.drawRect(rect, paint);
                    } else {
                        float f5 = -fHeight;
                        fA = a1.a(fHeight, f5, fFloatValue, f5);
                    }
                    f2 = 0.0f;
                    matrix.reset();
                    bVar = (b) this.f45558g;
                    if (bVar != null) {
                        f3 = bVar.f45552m;
                    }
                    matrix.setRotate(f3, rect.width() / 2.0f, rect.height() / 2.0f);
                    matrix.preTranslate(fA, f2);
                    paint.getShader().setLocalMatrix(matrix);
                    canvas.drawRect(rect, paint);
                    break;
                }
                break;
            default:
                canvas.getClass();
                canvas.drawPath((Path) this.f45557f, paint);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.f45553a) {
            case 0:
                b bVar = (b) this.f45558g;
                return (bVar != null && (bVar.o || bVar.q)) ? -3 : -1;
            default:
                return -3;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int i2 = this.f45553a;
        Object obj = this.f45555d;
        rect.getClass();
        switch (i2) {
            case 0:
                super.onBoundsChange(rect);
                ((Rect) obj).set(rect);
                d();
                a();
                break;
            default:
                super.onBoundsChange(rect);
                RectF rectF = (RectF) this.f45558g;
                rectF.set(rect);
                float f2 = this.b;
                rectF.inset(f2 / 2.0f, f2 / 2.0f);
                Path path = (Path) this.f45557f;
                path.reset();
                ((q) this.f45559h).a((o) this.f45556e, 1.0f, rectF, null, path);
                this.f45554c.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, (int[]) obj, (float[]) null, Shader.TileMode.CLAMP));
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        switch (this.f45553a) {
            case 0:
                break;
            default:
                this.f45554c.setAlpha(i2);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.f45553a) {
            case 0:
                break;
            default:
                this.f45554c.setColorFilter(colorFilter);
                break;
        }
    }

    private final void b(int i2) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    public c() {
        Paint paint = new Paint();
        this.f45554c = paint;
        this.f45555d = new Rect();
        this.f45556e = new Matrix();
        this.b = -1.0f;
        paint.setAntiAlias(true);
        this.f45559h = new l(this, 10);
    }
}
