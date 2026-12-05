package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u implements k {
    public j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f17061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f17062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f17063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f17064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f17065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17066h;

    public u() {
        ByteBuffer byteBuffer = k.f16997a;
        this.f17064f = byteBuffer;
        this.f17065g = byteBuffer;
        j jVar = j.f16988e;
        this.f17062d = jVar;
        this.f17063e = jVar;
        this.b = jVar;
        this.f17061c = jVar;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public boolean a() {
        return this.f17063e != j.f16988e;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.f17065g;
        this.f17065g = k.f16997a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final j d(j jVar) {
        this.f17062d = jVar;
        this.f17063e = g(jVar);
        return a() ? this.f17063e : j.f16988e;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final void e() {
        this.f17066h = true;
        i();
    }

    @Override // com.google.android.exoplayer2.audio.k
    public boolean f() {
        return this.f17066h && this.f17065g == k.f16997a;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final void flush() {
        this.f17065g = k.f16997a;
        this.f17066h = false;
        this.b = this.f17062d;
        this.f17061c = this.f17063e;
        h();
    }

    public abstract j g(j jVar);

    public void h() {
    }

    public void i() {
    }

    public void j() {
    }

    public final ByteBuffer k(int i2) {
        if (this.f17064f.capacity() < i2) {
            this.f17064f = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
        } else {
            this.f17064f.clear();
        }
        ByteBuffer byteBuffer = this.f17064f;
        this.f17065g = byteBuffer;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final void reset() {
        flush();
        this.f17064f = k.f16997a;
        j jVar = j.f16988e;
        this.f17062d = jVar;
        this.f17063e = jVar;
        this.b = jVar;
        this.f17061c = jVar;
        j();
    }
}
