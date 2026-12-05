package androidx.activity;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f115a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f118e;

    public b(androidx.navigationevent.b bVar) {
        bVar.getClass();
        float f2 = bVar.f11215c;
        float f3 = bVar.f11216d;
        float f4 = bVar.b;
        int i2 = bVar.f11214a;
        long j2 = bVar.f11217e;
        this.f115a = f2;
        this.b = f3;
        this.f116c = f4;
        this.f117d = i2;
        this.f118e = j2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat(touchX=");
        sb.append(this.f115a);
        sb.append(", touchY=");
        sb.append(this.b);
        sb.append(", progress=");
        sb.append(this.f116c);
        sb.append(", swipeEdge=");
        sb.append(this.f117d);
        sb.append(", frameTimeMillis=");
        return a.n(sb, this.f118e, ')');
    }
}
