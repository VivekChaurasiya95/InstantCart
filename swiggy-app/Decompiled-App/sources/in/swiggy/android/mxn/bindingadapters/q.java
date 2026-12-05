package in.swiggy.android.mxn.bindingadapters;

import android.graphics.drawable.Drawable;
import java.io.File;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f58347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f58348e;

    public /* synthetic */ q(int i2, Function1 function1) {
        this.f58347d = i2;
        this.f58348e = function1;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
        int i2 = this.f58347d;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        int i2 = this.f58347d;
        Function1 function1 = this.f58348e;
        switch (i2) {
            case 0:
                Drawable drawable = (Drawable) obj;
                if (function1 != null) {
                    function1.invoke(drawable);
                }
                break;
            case 1:
                Drawable drawable2 = (Drawable) obj;
                if (function1 != null) {
                    function1.invoke(drawable2);
                }
                break;
            default:
                File file = (File) obj;
                if (function1 != null) {
                    String path = file.getPath();
                    path.getClass();
                    function1.invoke(path);
                }
                break;
        }
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.i
    public void j(Drawable drawable) {
        int i2 = this.f58347d;
    }

    private final void i(Drawable drawable) {
    }

    private final void k(Drawable drawable) {
    }

    private final void l(Drawable drawable) {
    }

    private final void m(Drawable drawable) {
    }

    private final void n(Drawable drawable) {
    }
}
