package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.o;
import com.bumptech.glide.load.j;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.q;
import com.bumptech.glide.load.resource.bitmap.s;
import com.bumptech.glide.util.n;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15539a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f15541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f15543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15544g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15549l;
    public boolean q;
    public Resources.Theme r;
    public boolean s;
    public boolean t;
    public boolean v;
    public o b = o.f15276e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Priority f15540c = Priority.NORMAL;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15545h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15546i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f15547j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.bumptech.glide.load.d f15548k = com.bumptech.glide.signature.c.b;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f15550m = true;
    public com.bumptech.glide.load.g n = new com.bumptech.glide.load.g();
    public com.bumptech.glide.util.c o = new com.bumptech.glide.util.c(0);
    public Class p = Object.class;
    public boolean u = true;

    public static boolean m(int i2, int i3) {
        return (i2 & i3) != 0;
    }

    public final void A() {
        if (this.q) {
            defpackage.e.f("You cannot modify locked T, consider clone()");
        }
    }

    public a B(com.bumptech.glide.load.f fVar, Object obj) {
        if (this.s) {
            return clone().B(fVar, obj);
        }
        com.bumptech.glide.e.g(fVar);
        com.bumptech.glide.e.g(obj);
        this.n.b.put(fVar, obj);
        A();
        return this;
    }

    public a C(com.bumptech.glide.load.d dVar) {
        if (this.s) {
            return clone().C(dVar);
        }
        this.f15548k = dVar;
        this.f15539a |= 1024;
        A();
        return this;
    }

    public a D(boolean z) {
        if (this.s) {
            return clone().D(true);
        }
        this.f15545h = !z;
        this.f15539a |= 256;
        A();
        return this;
    }

    public a E(Resources.Theme theme) {
        if (this.s) {
            return clone().E(theme);
        }
        this.r = theme;
        int i2 = this.f15539a;
        if (theme != null) {
            this.f15539a = i2 | MessageValidator.MAX_MESSAGE_LEN;
            return B(com.bumptech.glide.load.resource.drawable.f.b, theme);
        }
        this.f15539a = (-32769) & i2;
        return y(com.bumptech.glide.load.resource.drawable.f.b);
    }

    public final a F(j jVar, boolean z) {
        if (this.s) {
            return clone().F(jVar, z);
        }
        q qVar = new q(jVar, z);
        I(Bitmap.class, jVar, z);
        I(Drawable.class, qVar, z);
        I(BitmapDrawable.class, qVar, z);
        I(com.bumptech.glide.load.resource.gif.b.class, new com.bumptech.glide.load.resource.gif.c(jVar), z);
        A();
        return this;
    }

    public a G(com.bumptech.glide.load.resource.bitmap.e eVar) {
        return F(eVar, true);
    }

    public final a H(l lVar, com.bumptech.glide.load.resource.bitmap.e eVar) {
        if (this.s) {
            return clone().H(lVar, eVar);
        }
        i(lVar);
        return G(eVar);
    }

    public final a I(Class cls, j jVar, boolean z) {
        if (this.s) {
            return clone().I(cls, jVar, z);
        }
        com.bumptech.glide.e.g(jVar);
        this.o.put(cls, jVar);
        int i2 = this.f15539a;
        this.f15550m = true;
        this.f15539a = 67584 | i2;
        this.u = false;
        if (z) {
            this.f15539a = i2 | 198656;
            this.f15549l = true;
        }
        A();
        return this;
    }

    public a J() {
        if (this.s) {
            return clone().J();
        }
        this.v = true;
        this.f15539a |= 1048576;
        A();
        return this;
    }

    public a a(a aVar) {
        if (this.s) {
            return clone().a(aVar);
        }
        int i2 = aVar.f15539a;
        if (m(aVar.f15539a, 1048576)) {
            this.v = aVar.v;
        }
        if (m(aVar.f15539a, 4)) {
            this.b = aVar.b;
        }
        if (m(aVar.f15539a, 8)) {
            this.f15540c = aVar.f15540c;
        }
        if (m(aVar.f15539a, 16)) {
            this.f15541d = aVar.f15541d;
            this.f15542e = 0;
            this.f15539a &= -33;
        }
        if (m(aVar.f15539a, 32)) {
            this.f15542e = aVar.f15542e;
            this.f15541d = null;
            this.f15539a &= -17;
        }
        if (m(aVar.f15539a, 64)) {
            this.f15543f = aVar.f15543f;
            this.f15544g = 0;
            this.f15539a &= -129;
        }
        if (m(aVar.f15539a, 128)) {
            this.f15544g = aVar.f15544g;
            this.f15543f = null;
            this.f15539a &= -65;
        }
        if (m(aVar.f15539a, 256)) {
            this.f15545h = aVar.f15545h;
        }
        if (m(aVar.f15539a, 512)) {
            this.f15547j = aVar.f15547j;
            this.f15546i = aVar.f15546i;
        }
        if (m(aVar.f15539a, 1024)) {
            this.f15548k = aVar.f15548k;
        }
        if (m(aVar.f15539a, 4096)) {
            this.p = aVar.p;
        }
        if (m(aVar.f15539a, 8192)) {
            this.f15539a &= -16385;
        }
        if (m(aVar.f15539a, 16384)) {
            this.f15539a &= -8193;
        }
        if (m(aVar.f15539a, MessageValidator.MAX_MESSAGE_LEN)) {
            this.r = aVar.r;
        }
        if (m(aVar.f15539a, Streams.DEFAULT_BUFFER_SIZE)) {
            this.f15550m = aVar.f15550m;
        }
        if (m(aVar.f15539a, 131072)) {
            this.f15549l = aVar.f15549l;
        }
        if (m(aVar.f15539a, Barcode.FORMAT_PDF417)) {
            this.o.putAll(aVar.o);
            this.u = aVar.u;
        }
        if (m(aVar.f15539a, 524288)) {
            this.t = aVar.t;
        }
        if (!this.f15550m) {
            this.o.clear();
            int i3 = this.f15539a;
            this.f15549l = false;
            this.f15539a = i3 & (-133121);
            this.u = true;
        }
        this.f15539a |= aVar.f15539a;
        this.n.b.h(aVar.n.b);
        A();
        return this;
    }

    public a b() {
        if (!this.q || this.s) {
            this.s = true;
            return n();
        }
        defpackage.e.f("You cannot auto lock an already locked options object, try clone() first");
        return null;
    }

    public a c() {
        return H(l.f15413d, new com.bumptech.glide.load.resource.bitmap.h());
    }

    public a d() {
        return z(l.f15412c, new com.bumptech.glide.load.resource.bitmap.i(), true);
    }

    @Override // 
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            com.bumptech.glide.load.g gVar = new com.bumptech.glide.load.g();
            aVar.n = gVar;
            gVar.b.h(this.n.b);
            com.bumptech.glide.util.c cVar = new com.bumptech.glide.util.c(0);
            aVar.o = cVar;
            cVar.putAll(this.o);
            aVar.q = false;
            aVar.s = false;
            return aVar;
        } catch (CloneNotSupportedException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(1.0f, 1.0f) == 0 && this.f15542e == aVar.f15542e && n.b(this.f15541d, aVar.f15541d) && this.f15544g == aVar.f15544g && n.b(this.f15543f, aVar.f15543f) && this.f15545h == aVar.f15545h && this.f15546i == aVar.f15546i && this.f15547j == aVar.f15547j && this.f15549l == aVar.f15549l && this.f15550m == aVar.f15550m && this.t == aVar.t && this.b.equals(aVar.b) && this.f15540c == aVar.f15540c && this.n.equals(aVar.n) && this.o.equals(aVar.o) && this.p.equals(aVar.p) && n.b(this.f15548k, aVar.f15548k) && n.b(this.r, aVar.r);
    }

    public a f(Class cls) {
        if (this.s) {
            return clone().f(cls);
        }
        this.p = cls;
        this.f15539a |= 4096;
        A();
        return this;
    }

    public a g(o oVar) {
        if (this.s) {
            return clone().g(oVar);
        }
        this.b = oVar;
        this.f15539a |= 4;
        A();
        return this;
    }

    public a h() {
        return B(com.bumptech.glide.load.resource.gif.f.b, Boolean.TRUE);
    }

    public int hashCode() {
        char[] cArr = n.f15618a;
        return n.h(n.h(n.h(n.h(n.h(n.h(n.h(n.g(this.t ? 1 : 0, n.g(0, n.g(this.f15550m ? 1 : 0, n.g(this.f15549l ? 1 : 0, n.g(this.f15547j, n.g(this.f15546i, n.g(this.f15545h ? 1 : 0, n.h(n.g(0, n.h(n.g(this.f15544g, n.h(n.g(this.f15542e, n.g(Float.floatToIntBits(1.0f), 17)), this.f15541d)), this.f15543f)), null)))))))), this.b), this.f15540c), this.n), this.o), this.p), this.f15548k), this.r);
    }

    public a i(l lVar) {
        return B(l.f15416g, lVar);
    }

    public a j(int i2) {
        if (this.s) {
            return clone().j(i2);
        }
        this.f15542e = i2;
        int i3 = this.f15539a | 32;
        this.f15541d = null;
        this.f15539a = i3 & (-17);
        A();
        return this;
    }

    public a k(Drawable drawable) {
        if (this.s) {
            return clone().k(drawable);
        }
        this.f15541d = drawable;
        int i2 = this.f15539a | 16;
        this.f15542e = 0;
        this.f15539a = i2 & (-33);
        A();
        return this;
    }

    public a l() {
        return z(l.b, new s(), true);
    }

    public a n() {
        this.q = true;
        return this;
    }

    public a o() {
        if (this.s) {
            return clone().o();
        }
        this.t = true;
        this.f15539a |= 524288;
        A();
        return this;
    }

    public a p() {
        return s(l.f15413d, new com.bumptech.glide.load.resource.bitmap.h());
    }

    public a q() {
        return z(l.f15412c, new com.bumptech.glide.load.resource.bitmap.i(), false);
    }

    public a r() {
        return z(l.b, new s(), false);
    }

    public final a s(l lVar, com.bumptech.glide.load.resource.bitmap.e eVar) {
        if (this.s) {
            return clone().s(lVar, eVar);
        }
        i(lVar);
        return F(eVar, false);
    }

    public a t() {
        return u(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public a u(int i2, int i3) {
        if (this.s) {
            return clone().u(i2, i3);
        }
        this.f15547j = i2;
        this.f15546i = i3;
        this.f15539a |= 512;
        A();
        return this;
    }

    public a v(int i2) {
        if (this.s) {
            return clone().v(i2);
        }
        this.f15544g = i2;
        int i3 = this.f15539a | 128;
        this.f15543f = null;
        this.f15539a = i3 & (-65);
        A();
        return this;
    }

    public a w(Drawable drawable) {
        if (this.s) {
            return clone().w(drawable);
        }
        this.f15543f = drawable;
        int i2 = this.f15539a | 64;
        this.f15544g = 0;
        this.f15539a = i2 & (-129);
        A();
        return this;
    }

    public a x(Priority priority) {
        if (this.s) {
            return clone().x(priority);
        }
        com.bumptech.glide.e.h(priority, "Argument must not be null");
        this.f15540c = priority;
        this.f15539a |= 8;
        A();
        return this;
    }

    public final a y(com.bumptech.glide.load.f fVar) {
        if (this.s) {
            return clone().y(fVar);
        }
        this.n.b.remove(fVar);
        A();
        return this;
    }

    public final a z(l lVar, com.bumptech.glide.load.resource.bitmap.e eVar, boolean z) {
        a aVarH = z ? H(lVar, eVar) : s(lVar, eVar);
        aVarH.u = true;
        return aVarH;
    }
}
