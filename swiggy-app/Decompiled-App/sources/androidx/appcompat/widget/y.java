package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f856a;
    public final androidx.appcompat.app.w b;

    public y(TextView textView) {
        this.f856a = textView;
        androidx.appcompat.app.w wVar = new androidx.appcompat.app.w();
        wVar.f330a = new androidx.emoji2.viewsintegration.g(textView);
        this.b = wVar;
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((com.bumptech.glide.e) this.b.f330a).s(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = this.f856a.getContext().obtainStyledAttributes(attributeSet, androidx.appcompat.j.AppCompatTextView, i2, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.j.AppCompatTextView_emojiCompatEnabled) ? typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.j.AppCompatTextView_emojiCompatEnabled, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z) {
        ((com.bumptech.glide.e) this.b.f330a).P(z);
    }

    public final void d(boolean z) {
        ((com.bumptech.glide.e) this.b.f330a).Q(z);
    }
}
