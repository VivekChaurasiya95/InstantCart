package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public interface r2 {
    long a();

    long b();

    default float c() {
        return 2.0f;
    }

    default long d() {
        return com.facebook.appevents.j.b(48.0f, 48.0f);
    }

    default float e() {
        return Float.MAX_VALUE;
    }

    float f();

    default float g() {
        return 16.0f;
    }
}
