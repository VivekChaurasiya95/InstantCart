package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes3.dex */
public final class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f754a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f760h;

    public final void a(int i2, int i3) {
        this.f755c = i2;
        this.f756d = i3;
        this.f760h = true;
        if (this.f759g) {
            if (i3 != Integer.MIN_VALUE) {
                this.f754a = i3;
            }
            if (i2 != Integer.MIN_VALUE) {
                this.b = i2;
                return;
            }
            return;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f754a = i2;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.b = i3;
        }
    }
}
