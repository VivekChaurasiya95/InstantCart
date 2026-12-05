package androidx.swiperefreshlayout.widget;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f12028a = new RectF();
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f12029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f12030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f12035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f12037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f12038l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f12039m;
    public boolean n;
    public Path o;
    public float p;
    public float q;
    public int r;
    public int s;
    public int t;
    public int u;

    public d() {
        Paint paint = new Paint();
        this.b = paint;
        Paint paint2 = new Paint();
        this.f12029c = paint2;
        Paint paint3 = new Paint();
        this.f12030d = paint3;
        this.f12031e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12032f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12033g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12034h = 5.0f;
        this.p = 1.0f;
        this.t = 255;
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint3.setColor(0);
    }

    public final void a(int i2) {
        this.f12036j = i2;
        this.u = this.f12035i[i2];
    }
}
