package in.swiggy.android.dodigitalmenu.view;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import in.swiggy.android.mndutils.interfaces.p;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f46287a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f46288c;

    public d(p pVar, b bVar, int i2) {
        this.f46287a = pVar;
        this.b = bVar;
        this.f46288c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        view.getClass();
        p.d(this.f46287a, this.b.f46281a, null, 6);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        super.updateDrawState(textPaint);
        textPaint.setColor(this.f46288c);
        textPaint.setUnderlineText(true);
    }
}
