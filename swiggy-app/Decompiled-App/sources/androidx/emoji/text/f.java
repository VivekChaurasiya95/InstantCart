package androidx.emoji.text;

import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final ThreadLocal b = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f10537a;

    public f() {
        TextPaint textPaint = new TextPaint();
        this.f10537a = textPaint;
        textPaint.setTextSize(10.0f);
    }
}
