package com.google.android.exoplayer2.decoder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17134a = 0;
    public int b;

    public a(int i2) {
        this.b = i2;
    }

    public static String b(int i2) {
        StringBuilder sb = new StringBuilder(4);
        sb.append((char) ((i2 >> 24) & 255));
        sb.append((char) ((i2 >> 16) & 255));
        sb.append((char) ((i2 >> 8) & 255));
        sb.append((char) (i2 & 255));
        return sb.toString();
    }

    public static int d(int i2) {
        return (i2 >> 24) & 255;
    }

    public void a(int i2) {
        this.b = i2 | this.b;
    }

    public boolean c(int i2) {
        return (this.b & i2) == i2;
    }

    public String toString() {
        switch (this.f17134a) {
            case 1:
                return b(this.b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a() {
    }
}
