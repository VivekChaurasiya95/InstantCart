package androidx.emoji2.text;

import android.text.TextPaint;

/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final ThreadLocal b = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f10563a;

    public d() {
        TextPaint textPaint = new TextPaint();
        this.f10563a = textPaint;
        textPaint.setTextSize(10.0f);
    }
}
