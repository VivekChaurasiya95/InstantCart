package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12199a;
    public m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f12200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f12201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f12203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f12204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f12205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f12209l;

    public n(n nVar) {
        this.f12200c = null;
        this.f12201d = p.f12211j;
        if (nVar != null) {
            this.f12199a = nVar.f12199a;
            m mVar = new m(nVar.b);
            this.b = mVar;
            if (nVar.b.f12190e != null) {
                mVar.f12190e = new Paint(nVar.b.f12190e);
            }
            if (nVar.b.f12189d != null) {
                this.b.f12189d = new Paint(nVar.b.f12189d);
            }
            this.f12200c = nVar.f12200c;
            this.f12201d = nVar.f12201d;
            this.f12202e = nVar.f12202e;
        }
    }

    public final boolean a() {
        return !this.f12208k && this.f12204g == this.f12200c && this.f12205h == this.f12201d && this.f12207j == this.f12202e && this.f12206i == this.b.getRootAlpha();
    }

    public final void b(int i2, int i3) {
        Bitmap bitmap = this.f12203f;
        if (bitmap != null && i2 == bitmap.getWidth() && i3 == this.f12203f.getHeight()) {
            return;
        }
        this.f12203f = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        this.f12208k = true;
    }

    public final void c(Canvas canvas, ColorFilter colorFilter, Rect rect) {
        Paint paint;
        if (this.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (this.f12209l == null) {
                Paint paint2 = new Paint();
                this.f12209l = paint2;
                paint2.setFilterBitmap(true);
            }
            this.f12209l.setAlpha(this.b.getRootAlpha());
            this.f12209l.setColorFilter(colorFilter);
            paint = this.f12209l;
        }
        canvas.drawBitmap(this.f12203f, (Rect) null, rect, paint);
    }

    public final boolean d() {
        m mVar = this.b;
        if (mVar.n == null) {
            mVar.n = Boolean.valueOf(mVar.f12192g.a());
        }
        return mVar.n.booleanValue();
    }

    public final boolean e(int[] iArr) {
        boolean zB = this.b.f12192g.b(iArr);
        this.f12208k |= zB;
        return zB;
    }

    public final void f() {
        this.f12204g = this.f12200c;
        this.f12205h = this.f12201d;
        this.f12206i = this.b.getRootAlpha();
        this.f12207j = this.f12202e;
        this.f12208k = false;
    }

    public final void g(int i2, int i3) {
        this.f12203f.eraseColor(0);
        Canvas canvas = new Canvas(this.f12203f);
        m mVar = this.b;
        mVar.a(mVar.f12192g, m.p, canvas, i2, i3);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f12199a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new p(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new p(this);
    }

    public n() {
        this.f12200c = null;
        this.f12201d = p.f12211j;
        this.b = new m();
    }
}
