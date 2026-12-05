package in.swiggy.android.view.snowfall;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import in.swiggy.android.track.v4.service.a0;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dochatbot.databinding.b f68339a;
    public final com.google.android.exoplayer2.text.ssa.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68340c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f68342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f68343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f68344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f68345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f68346i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f68349l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68341d = 255;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f68347j = LazyKt.lazy(new a0(8));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f68348k = true;

    public f(in.swiggy.android.dochatbot.databinding.b bVar, com.google.android.exoplayer2.text.ssa.c cVar) {
        this.f68339a = bVar;
        this.b = cVar;
        b(null);
    }

    public final void a(Canvas canvas) {
        canvas.getClass();
        Bitmap bitmap = this.f68342e;
        double d2 = this.f68345h;
        double d3 = this.f68346i;
        Lazy lazy = this.f68347j;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (float) d2, (float) d3, (Paint) lazy.getF87262a());
        } else {
            canvas.drawCircle((float) d2, (float) d3, this.f68340c, (Paint) lazy.getF87262a());
        }
    }

    public final void b(Double d2) {
        this.f68348k = true;
        com.google.android.exoplayer2.text.ssa.c cVar = this.b;
        int i2 = cVar.b;
        int i3 = cVar.f19134f;
        int i4 = cVar.f19135g;
        in.swiggy.android.dochatbot.databinding.b bVar = this.f68339a;
        int iW = bVar.w(i3, i4, true);
        this.f68340c = iW;
        float f2 = (iW - i3) / (i4 - i3);
        int i5 = cVar.f19137i;
        int i6 = cVar.f19136h;
        float f3 = (f2 * (i5 - i6)) + i6;
        int i7 = cVar.f19133e;
        Random random = (Random) bVar.b;
        double radians = Math.toRadians(random.nextDouble() * ((double) (i7 + 1)) * ((double) (random.nextBoolean() ? 1 : -1)));
        double d3 = f3;
        this.f68343f = Math.sin(radians) * d3;
        this.f68344g = Math.cos(radians) * d3;
        this.f68341d = bVar.w(cVar.f19131c, cVar.f19132d, false);
        ((Paint) this.f68347j.getF87262a()).setAlpha(this.f68341d);
        this.f68345h = random.nextDouble() * ((double) (cVar.f19130a + 1));
        if (d2 != null) {
            this.f68346i = d2.doubleValue();
        } else {
            this.f68346i = ((random.nextDouble() * ((double) (i2 + 1))) - ((double) i2)) - ((double) this.f68340c);
        }
    }
}
