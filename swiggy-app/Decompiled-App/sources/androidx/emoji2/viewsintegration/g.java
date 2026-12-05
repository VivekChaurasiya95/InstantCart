package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class g extends com.bumptech.glide.e {
    public final f b;

    public g(TextView textView) {
        this.b = new f(textView);
    }

    @Override // com.bumptech.glide.e
    public final boolean C() {
        return this.b.f10616d;
    }

    @Override // com.bumptech.glide.e
    public final void P(boolean z) {
        if (androidx.emoji2.text.i.d()) {
            this.b.P(z);
        }
    }

    @Override // com.bumptech.glide.e
    public final void Q(boolean z) {
        boolean zD = androidx.emoji2.text.i.d();
        f fVar = this.b;
        if (zD) {
            fVar.Q(z);
        } else {
            fVar.f10616d = z;
        }
    }

    @Override // com.bumptech.glide.e
    public final TransformationMethod X(TransformationMethod transformationMethod) {
        return !androidx.emoji2.text.i.d() ? transformationMethod : this.b.X(transformationMethod);
    }

    @Override // com.bumptech.glide.e
    public final InputFilter[] s(InputFilter[] inputFilterArr) {
        return !androidx.emoji2.text.i.d() ? inputFilterArr : this.b.s(inputFilterArr);
    }
}
