package androidx.core.widget;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import androidx.appcompat.app.y;
import androidx.appcompat.widget.r1;
import androidx.core.view.x0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnTouchListener {
    public static final int r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f10053a;
    public final AccelerateInterpolator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r1 f10054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f10055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f10056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f10057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f10060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f10061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f10062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10064m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final r1 q;

    public e(r1 r1Var) {
        a aVar = new a();
        aVar.f10047e = Long.MIN_VALUE;
        aVar.f10049g = -1L;
        aVar.f10048f = 0L;
        this.f10053a = aVar;
        this.b = new AccelerateInterpolator();
        float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
        this.f10056e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f10057f = fArr2;
        float[] fArr3 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
        this.f10060i = fArr3;
        float[] fArr4 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
        this.f10061j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f10062k = fArr5;
        this.f10054c = r1Var;
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        float f3 = ((int) ((1575.0f * f2) + 0.5f)) / 1000.0f;
        fArr5[0] = f3;
        fArr5[1] = f3;
        float f4 = ((int) ((f2 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f4;
        fArr4[1] = f4;
        this.f10058g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f10059h = r;
        aVar.f10044a = 500;
        aVar.b = 500;
        this.q = r1Var;
    }

    public static float b(float f2, float f3, float f4) {
        if (f2 > f4) {
            return f4;
        }
        return f2 < f3 ? f3 : f2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(float f2, float f3, float f4, int i2) {
        float fB;
        float interpolation;
        float fB2 = b(this.f10056e[i2] * f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f10057f[i2]);
        float fC = c(f3 - f2, fB2) - c(f2, fB2);
        AccelerateInterpolator accelerateInterpolator = this.b;
        if (fC >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            if (fC > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            float f5 = this.f10060i[i2];
            float f6 = this.f10061j[i2];
            float f7 = this.f10062k[i2];
            float f8 = f5 * f4;
            return fB > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? b(fB * f8, f6, f7) : -b((-fB) * f8, f6, f7);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        float f9 = this.f10060i[i2];
        float f10 = this.f10061j[i2];
        float f11 = this.f10062k[i2];
        float f12 = f9 * f4;
        if (fB > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
        }
    }

    public final float c(float f2, float f3) {
        if (f3 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            int i2 = this.f10058g;
            if (i2 == 0 || i2 == 1) {
                if (f2 < f3) {
                    if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        return 1.0f - (f2 / f3);
                    }
                    if (this.o && i2 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i2 == 2 && f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                return f2 / (-f3);
            }
        }
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void d() {
        int i2 = 0;
        if (this.f10064m) {
            this.o = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        a aVar = this.f10053a;
        int i3 = (int) (jCurrentAnimationTimeMillis - aVar.f10047e);
        int i4 = aVar.b;
        if (i3 > i4) {
            i2 = i4;
        } else if (i3 >= 0) {
            i2 = i3;
        }
        aVar.f10051i = i2;
        aVar.f10050h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f10049g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        r1 r1Var;
        int count;
        a aVar = this.f10053a;
        float f2 = aVar.f10046d;
        int iAbs = (int) (f2 / Math.abs(f2));
        Math.abs(aVar.f10045c);
        if (iAbs != 0 && (count = (r1Var = this.q).getCount()) != 0) {
            int childCount = r1Var.getChildCount();
            int firstVisiblePosition = r1Var.getFirstVisiblePosition();
            int i2 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && r1Var.getChildAt(0).getTop() >= 0)) : !(i2 >= count && r1Var.getChildAt(childCount - 1).getBottom() <= r1Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i2;
        if (this.p) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                d();
                return false;
            }
            this.n = true;
            this.f10063l = false;
            float x = motionEvent.getX();
            float width = view.getWidth();
            r1 r1Var = this.f10054c;
            float fA = a(x, width, r1Var.getWidth(), 0);
            float fA2 = a(motionEvent.getY(), view.getHeight(), r1Var.getHeight(), 1);
            a aVar = this.f10053a;
            aVar.f10045c = fA;
            aVar.f10046d = fA2;
            if (!this.o && e()) {
                if (this.f10055d == null) {
                    this.f10055d = new y(this, 7);
                }
                this.o = true;
                this.f10064m = true;
                if (this.f10063l || (i2 = this.f10059h) <= 0) {
                    this.f10055d.run();
                } else {
                    y yVar = this.f10055d;
                    long j2 = i2;
                    WeakHashMap weakHashMap = x0.f10008a;
                    r1Var.postOnAnimationDelayed(yVar, j2);
                }
                this.f10063l = true;
            }
        }
        return false;
    }
}
