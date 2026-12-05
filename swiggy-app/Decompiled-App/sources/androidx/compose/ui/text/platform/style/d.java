package androidx.compose.ui.text.platform.style;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.ui.geometry.e;
import androidx.compose.ui.graphics.x0;
import in.swiggy.android.swiggylynx.utils.f;

/* JADX INFO: loaded from: classes.dex */
public final class d extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0 f8611a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f8612c = t.p(new e(9205357640488583168L));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f8613d = t.h(new androidx.activity.e(this, 21));

    public d(x0 x0Var, float f2) {
        this.f8611a = x0Var;
        this.b = f2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        f.L(textPaint, this.b);
        textPaint.setShader((Shader) this.f8613d.getValue());
    }
}
