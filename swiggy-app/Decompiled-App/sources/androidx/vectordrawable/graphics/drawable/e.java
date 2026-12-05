package androidx.vectordrawable.graphics.drawable;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12159a;
    public final Object b;

    public e(com.google.android.material.floatingactionbutton.a aVar) {
        this.f12159a = 2;
        this.b = aVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f12159a) {
            case 0:
                return ((Drawable.ConstantState) this.b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f12159a) {
            case 0:
                return ((Drawable.ConstantState) this.b).getChangingConfigurations();
            case 1:
                return 0;
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        switch (this.f12159a) {
            case 0:
                f fVar = new f(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.b).newDrawable(resources);
                fVar.f12164a = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f12163f);
                return fVar;
            case 1:
                return new com.bumptech.glide.load.resource.gif.b(this);
            default:
                return super.newDrawable(resources);
        }
    }

    public /* synthetic */ e(Object obj, int i2) {
        this.f12159a = i2;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        int i2 = this.f12159a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                f fVar = new f(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) obj).newDrawable();
                fVar.f12164a = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f12163f);
                return fVar;
            case 1:
                return new com.bumptech.glide.load.resource.gif.b(this);
            default:
                return (com.google.android.material.floatingactionbutton.a) obj;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f12159a) {
            case 0:
                f fVar = new f(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.b).newDrawable(resources, theme);
                fVar.f12164a = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f12163f);
                return fVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
