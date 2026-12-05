package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    private final s mBackgroundTintHelper;
    private boolean mHasLevel;
    private final z mImageHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        t2.a(context);
        this.mHasLevel = false;
        s2.a(getContext(), this);
        s sVar = new s(this);
        this.mBackgroundTintHelper = sVar;
        sVar.d(attributeSet, i2);
        z zVar = new z(this);
        this.mImageHelper = zVar;
        zVar.b(attributeSet, i2);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        s sVar = this.mBackgroundTintHelper;
        if (sVar != null) {
            sVar.a();
        }
        z zVar = this.mImageHelper;
        if (zVar != null) {
            zVar.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        s sVar = this.mBackgroundTintHelper;
        if (sVar != null) {
            return sVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        s sVar = this.mBackgroundTintHelper;
        if (sVar != null) {
            return sVar.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        u2 u2Var;
        z zVar = this.mImageHelper;
        if (zVar == null || (u2Var = zVar.b) == null) {
            return null;
        }
        return (ColorStateList) u2Var.f832c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        u2 u2Var;
        z zVar = this.mImageHelper;
        if (zVar == null || (u2Var = zVar.b) == null) {
            return null;
        }
        return (PorterDuff.Mode) u2Var.f833d;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return !(this.mImageHelper.f860a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        s sVar = this.mBackgroundTintHelper;
        if (sVar != null) {
            sVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        s sVar = this.mBackgroundTintHelper;
        if (sVar != null) {
            sVar.f(i2);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        z zVar = this.mImageHelper;
        if (zVar != null) {
            zVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        z zVar = this.mImageHelper;
        if (zVar != null && drawable != null && !this.mHasLevel) {
            zVar.f861c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        z zVar2 = this.mImageHelper;
        if (zVar2 != null) {
            zVar2.a();
            if (this.mHasLevel) {
                return;
            }
            z zVar3 = this.mImageHelper;
            ImageView imageView = zVar3.f860a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(zVar3.f861c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i2) {
        super.setImageLevel(i2);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        z zVar = this.mImageHelper;
        if (zVar != null) {
            zVar.c(i2);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        z zVar = this.mImageHelper;
        if (zVar != null) {
            zVar.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        s sVar = this.mBackgroundTintHelper;
        if (sVar != null) {
            sVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        s sVar = this.mBackgroundTintHelper;
        if (sVar != null) {
            sVar.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        z zVar = this.mImageHelper;
        if (zVar != null) {
            if (zVar.b == null) {
                zVar.b = new u2();
            }
            u2 u2Var = zVar.b;
            u2Var.f832c = colorStateList;
            u2Var.b = true;
            zVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        z zVar = this.mImageHelper;
        if (zVar != null) {
            if (zVar.b == null) {
                zVar.b = new u2();
            }
            u2 u2Var = zVar.b;
            u2Var.f833d = mode;
            u2Var.f831a = true;
            zVar.a();
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context) {
        this(context, null);
    }
}
