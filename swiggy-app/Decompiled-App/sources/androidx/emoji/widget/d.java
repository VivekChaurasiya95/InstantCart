package androidx.emoji.widget;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements TransformationMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TransformationMethod f10561a;

    public d(TransformationMethod transformationMethod) {
        this.f10561a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        CharSequence transformation = this.f10561a.getTransformation(charSequence, view);
        if (transformation == null || androidx.emoji.text.d.a().b() != 1) {
            return transformation;
        }
        androidx.emoji.text.d dVarA = androidx.emoji.text.d.a();
        dVarA.getClass();
        return dVarA.d(transformation.length(), transformation);
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z, int i2, Rect rect) {
        this.f10561a.onFocusChanged(view, charSequence, z, i2, rect);
    }
}
