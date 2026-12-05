package in.swiggy.android.mxn;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class GridWidgetOutline extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f58250a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f58251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f58252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f58253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f58254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f58255g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridWidgetOutline(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.b = paint;
        this.f58251c = paint;
        this.f58252d = paint;
        this.f58253e = paint;
        this.f58254f = paint;
        this.f58255g = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_32dp);
    }

    public static Integer a(c cVar) {
        d dVar = cVar.f58370d;
        if ((dVar != null ? Float.valueOf(dVar.f58419a) : null) != null) {
            d dVar2 = cVar.f58370d;
            if (dVar2.f58419a > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                try {
                    return Integer.valueOf(Color.parseColor(dVar2.b));
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    public static Integer b(c cVar) {
        d dVar = cVar.b;
        if ((dVar != null ? Float.valueOf(dVar.f58419a) : null) != null) {
            d dVar2 = cVar.b;
            if (dVar2.f58419a > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                try {
                    return Integer.valueOf(Color.parseColor(dVar2.b));
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    public static Integer c(c cVar) {
        d dVar = cVar.f58369c;
        if ((dVar != null ? Float.valueOf(dVar.f58419a) : null) != null) {
            d dVar2 = cVar.f58369c;
            if (dVar2.f58419a > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                try {
                    return Integer.valueOf(Color.parseColor(dVar2.b));
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    public static Integer d(c cVar) {
        d dVar = cVar.f58368a;
        if ((dVar != null ? Float.valueOf(dVar.f58419a) : null) != null) {
            d dVar2 = cVar.f58368a;
            if (dVar2.f58419a > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                try {
                    return Integer.valueOf(Color.parseColor(dVar2.b));
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f2;
        Canvas canvas2;
        int i2;
        float f3;
        float f4;
        float f5;
        canvas.getClass();
        f fVar = this.f58250a;
        if (fVar == null) {
            super.dispatchDraw(canvas);
            return;
        }
        e eVar = fVar.f58433a;
        c cVar = fVar.b;
        float height = getHeight();
        float width = getWidth();
        float f6 = eVar != null ? eVar.f58430a : 0.0f;
        Integer numB = cVar != null ? b(cVar) : null;
        float f7 = eVar != null ? eVar.b : 0.0f;
        Integer numD = cVar != null ? d(cVar) : null;
        float f8 = eVar != null ? eVar.f58432d : 0.0f;
        Integer numA = cVar != null ? a(cVar) : null;
        float f9 = eVar != null ? eVar.f58432d : 0.0f;
        Integer numC = cVar != null ? c(cVar) : null;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            f2 = f8;
            canvas2 = canvas;
        } else {
            canvas.save();
            float f10 = f8;
            Path pathU = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.u(height, width, f6, f7, f10, f9);
            f2 = f10;
            height = height;
            canvas2 = canvas;
            canvas2.clipPath(pathU);
        }
        super.dispatchDraw(canvas);
        if (f6 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            i2 = i3;
        } else {
            if ((cVar != null ? b(cVar) : null) != null) {
                i2 = i3;
                canvas2.drawArc(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, f6, 180.0f, 90.0f, false, this.f58251c);
            } else {
                i2 = i3;
            }
        }
        if (numB != null) {
            canvas.drawLine(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, height, this.f58251c);
        }
        if (f7 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || numD == null) {
            f3 = width;
        } else {
            canvas.drawArc(width - f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -90.0f, false, this.f58252d);
            f3 = width;
        }
        if (numD != null) {
            float f11 = f3;
            canvas.drawLine(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f58252d);
            f4 = f11;
        } else {
            f4 = f3;
        }
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && numA != null) {
            canvas.drawArc(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, height - f2, f2, height, 180.0f, -90.0f, false, this.f58254f);
        }
        if (numA != null) {
            float f12 = height;
            float f13 = f4;
            canvas.drawLine(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f12, f13, height, this.f58254f);
            height = f12;
            f5 = f13;
        } else {
            f5 = f4;
        }
        if (f9 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && numC != null) {
            float f14 = f5;
            canvas.drawArc(f14 - f9, height - f9, f14, height, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 90.0f, false, this.f58253e);
            f5 = f14;
        }
        if (numC != null) {
            canvas.drawLine(f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, height, this.f58253e);
        }
        if (i2 >= 33) {
            return;
        }
        canvas.restore();
    }

    public final float getRadius() {
        return this.f58255g;
    }

    public final void setDataModel(f fVar) {
        this.f58250a = fVar;
        c cVar = fVar != null ? fVar.b : null;
        Paint paint = this.b;
        if (cVar == null) {
            this.f58251c = paint;
            this.f58252d = paint;
            this.f58253e = paint;
            this.f58254f = paint;
        } else {
            Integer numB = b(cVar);
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (numB != null) {
                Paint paint2 = new Paint(paint);
                d dVar = cVar.b;
                paint2.setStrokeWidth(dVar != null ? dVar.f58419a : 0.0f);
                paint2.setColor(numB.intValue());
                this.f58251c = paint2;
            } else {
                this.f58251c = paint;
            }
            Integer numD = d(cVar);
            if (numD != null) {
                Paint paint3 = new Paint(paint);
                d dVar2 = cVar.f58368a;
                paint3.setStrokeWidth(dVar2 != null ? dVar2.f58419a : 0.0f);
                paint3.setColor(numD.intValue());
                this.f58252d = paint3;
            } else {
                this.f58252d = paint;
            }
            Integer numC = c(cVar);
            if (numC != null) {
                Paint paint4 = new Paint(paint);
                d dVar3 = cVar.f58369c;
                paint4.setStrokeWidth(dVar3 != null ? dVar3.f58419a : 0.0f);
                paint4.setColor(numC.intValue());
                this.f58253e = paint4;
            } else {
                this.f58253e = paint;
            }
            Integer numA = a(cVar);
            if (numA != null) {
                Paint paint5 = new Paint(paint);
                d dVar4 = cVar.f58370d;
                if (dVar4 != null) {
                    f2 = dVar4.f58419a;
                }
                paint5.setStrokeWidth(f2);
                paint5.setColor(numA.intValue());
                this.f58254f = paint5;
            } else {
                this.f58254f = paint;
            }
        }
        if (Build.VERSION.SDK_INT >= 33) {
            f fVar2 = this.f58250a;
            setOutlineProvider(new b(fVar2 != null ? fVar2.f58433a : null));
            setClipToOutline(true);
        }
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GridWidgetOutline(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
        attributeSet.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GridWidgetOutline(Context context) {
        this(context, null, 0);
        context.getClass();
    }
}
