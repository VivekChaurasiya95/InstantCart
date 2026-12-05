package androidx.vectordrawable.graphics.drawable;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import androidx.compose.runtime.snapshots.x;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class m {
    public static final Matrix p = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f12187a;
    public final Path b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f12188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f12189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f12190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PathMeasure f12191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f12192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f12196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f12198m;
    public Boolean n;
    public final androidx.collection.g o;

    public m(m mVar) {
        this.f12188c = new Matrix();
        this.f12193h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12194i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12195j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12196k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12197l = 255;
        this.f12198m = null;
        this.n = null;
        androidx.collection.g gVar = new androidx.collection.g(0);
        this.o = gVar;
        this.f12192g = new j(mVar.f12192g, gVar);
        this.f12187a = new Path(mVar.f12187a);
        this.b = new Path(mVar.b);
        this.f12193h = mVar.f12193h;
        this.f12194i = mVar.f12194i;
        this.f12195j = mVar.f12195j;
        this.f12196k = mVar.f12196k;
        this.f12197l = mVar.f12197l;
        this.f12198m = mVar.f12198m;
        String str = mVar.f12198m;
        if (str != null) {
            gVar.put(str, this);
        }
        this.n = mVar.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(j jVar, Matrix matrix, Canvas canvas, int i2, int i3) {
        int i4;
        float f2;
        int i5;
        Matrix matrix2 = jVar.f12175a;
        ArrayList arrayList = jVar.b;
        matrix2.set(matrix);
        Matrix matrix3 = jVar.f12175a;
        matrix3.preConcat(jVar.f12183j);
        canvas.save();
        char c2 = 0;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            k kVar = (k) arrayList.get(i6);
            if (kVar instanceof j) {
                a((j) kVar, matrix3, canvas, i2, i3);
            } else {
                if (kVar instanceof l) {
                    l lVar = (l) kVar;
                    float f3 = i2 / this.f12195j;
                    float f4 = i3 / this.f12196k;
                    float fMin = Math.min(f3, f4);
                    Matrix matrix4 = this.f12188c;
                    matrix4.set(matrix3);
                    matrix4.postScale(f3, f4);
                    float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
                    matrix3.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[c2], fArr[1]);
                    boolean z = c2;
                    i4 = i6;
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f5 = (fArr[z ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Math.abs(f5) / fMax : 0.0f;
                    if (fAbs != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        Path path = this.f12187a;
                        path.reset();
                        androidx.core.graphics.e[] eVarArr = lVar.f12185a;
                        if (eVarArr != null) {
                            androidx.core.graphics.e.b(eVarArr, path);
                        }
                        Path path2 = this.b;
                        path2.reset();
                        if (lVar instanceof h) {
                            path2.setFillType(lVar.f12186c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix4);
                            canvas.clipPath(path2);
                        } else {
                            i iVar = (i) lVar;
                            float f6 = iVar.f12170i;
                            if (f6 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || iVar.f12171j != 1.0f) {
                                float f7 = iVar.f12172k;
                                float f8 = (f6 + f7) % 1.0f;
                                float f9 = (iVar.f12171j + f7) % 1.0f;
                                if (this.f12191f == null) {
                                    this.f12191f = new PathMeasure();
                                }
                                this.f12191f.setPath(path, z);
                                float length = this.f12191f.getLength();
                                float f10 = f8 * length;
                                float f11 = f9 * length;
                                path.reset();
                                PathMeasure pathMeasure = this.f12191f;
                                if (f10 > f11) {
                                    pathMeasure.getSegment(f10, length, path, true);
                                    PathMeasure pathMeasure2 = this.f12191f;
                                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    pathMeasure2.getSegment(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11, path, true);
                                } else {
                                    f2 = 0.0f;
                                    pathMeasure.getSegment(f10, f11, path, true);
                                }
                                path.rLineTo(f2, f2);
                            }
                            path2.addPath(path, matrix4);
                            x xVar = iVar.f12167f;
                            float f12 = 255.0f;
                            if (((Shader) xVar.b) == null && xVar.f6788a == 0) {
                                f12 = 255.0f;
                                i5 = 16777215;
                            } else {
                                if (this.f12190e == null) {
                                    i5 = 16777215;
                                    Paint paint = new Paint(1);
                                    this.f12190e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                } else {
                                    i5 = 16777215;
                                }
                                Paint paint2 = this.f12190e;
                                Shader shader = (Shader) xVar.b;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix4);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(iVar.f12169h * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i7 = xVar.f6788a;
                                    float f13 = iVar.f12169h;
                                    PorterDuff.Mode mode = p.f12211j;
                                    paint2.setColor((i7 & i5) | (((int) (Color.alpha(i7) * f13)) << 24));
                                }
                                paint2.setColorFilter(null);
                                path2.setFillType(iVar.f12186c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(path2, paint2);
                            }
                            x xVar2 = iVar.f12165d;
                            if (((Shader) xVar2.b) != null || xVar2.f6788a != 0) {
                                if (this.f12189d == null) {
                                    Paint paint3 = new Paint(1);
                                    this.f12189d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.f12189d;
                                Paint.Join join = iVar.f12174m;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = iVar.f12173l;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(iVar.n);
                                Shader shader2 = (Shader) xVar2.b;
                                if (shader2 != null) {
                                    shader2.setLocalMatrix(matrix4);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(iVar.f12168g * f12));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i8 = xVar2.f6788a;
                                    float f14 = iVar.f12168g;
                                    PorterDuff.Mode mode2 = p.f12211j;
                                    paint4.setColor((i8 & i5) | (((int) (Color.alpha(i8) * f14)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(iVar.f12166e * fMin * fAbs);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                }
                i6 = i4 + 1;
                c2 = 0;
            }
            i4 = i6;
            i6 = i4 + 1;
            c2 = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f12197l;
    }

    public void setAlpha(float f2) {
        setRootAlpha((int) (f2 * 255.0f));
    }

    public void setRootAlpha(int i2) {
        this.f12197l = i2;
    }

    public m() {
        this.f12188c = new Matrix();
        this.f12193h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12194i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12195j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12196k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12197l = 255;
        this.f12198m = null;
        this.n = null;
        this.o = new androidx.collection.g(0);
        this.f12192g = new j();
        this.f12187a = new Path();
        this.b = new Path();
    }
}
