package androidx.compose.ui.text.platform;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.compose.ui.text.v;
import in.swiggy.android.dash.timeline.list.viewModel.y;
import in.swiggy.dls.componentkit.util.DlsWordEllipsisTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8590a;
    public final Object b;

    public g(v vVar) {
        this.f8590a = 0;
        this.b = vVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        int i2 = this.f8590a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                v vVar = (v) obj;
                in.swiggy.android.tejas.payment.manager.b bVarA = vVar.a();
                if (bVarA != null) {
                    bVarA.a(vVar);
                }
                break;
            case 1:
                view.getClass();
                ((y) obj).F.invoke();
                break;
            default:
                view.getClass();
                DlsWordEllipsisTextView dlsWordEllipsisTextView = (DlsWordEllipsisTextView) obj;
                dlsWordEllipsisTextView.J = true;
                dlsWordEllipsisTextView.setMaxLines(Integer.MAX_VALUE);
                dlsWordEllipsisTextView.I = false;
                dlsWordEllipsisTextView.H = true;
                dlsWordEllipsisTextView.setText(dlsWordEllipsisTextView.F, TextView.BufferType.SPANNABLE);
                dlsWordEllipsisTextView.H = false;
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        switch (this.f8590a) {
            case 1:
                textPaint.getClass();
                textPaint.setColor(((y) this.b).c().a(in.swiggy.android.commonsui.ui.f.dark_peach));
                textPaint.setUnderlineText(false);
                break;
            case 2:
                textPaint.getClass();
                textPaint.setUnderlineText(false);
                break;
            default:
                super.updateDrawState(textPaint);
                break;
        }
    }

    public /* synthetic */ g(Object obj, int i2) {
        this.f8590a = i2;
        this.b = obj;
    }
}
