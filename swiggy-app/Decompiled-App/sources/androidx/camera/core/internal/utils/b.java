package androidx.camera.core.internal.utils;

import android.util.Size;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Size f1684a = new Size(0, 0);
    public static final Size b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Size f1685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Size f1686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Size f1687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Size f1688f;

    static {
        new Size(320, 240);
        b = new Size(640, 480);
        f1685c = new Size(720, 480);
        f1686d = new Size(1280, 720);
        f1687e = new Size(1920, 1080);
        f1688f = new Size(1920, 1440);
    }

    public static int a(Size size) {
        return size.getHeight() * size.getWidth();
    }
}
