package in.swiggy.android.composer.common;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.h1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f37724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f37725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f37726f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(h1 h1Var, Function0 function0, Function0 function1, int i2, int i3) {
        super(i2, i3);
        this.f37724d = h1Var;
        this.f37725e = function0;
        this.f37726f = function1;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
        this.f37724d.setValue(null);
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        this.f37724d.setValue((Bitmap) obj);
        Function0 function0 = this.f37725e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.i
    public final void j(Drawable drawable) {
        this.f37724d.setValue(null);
        Function0 function0 = this.f37726f;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
