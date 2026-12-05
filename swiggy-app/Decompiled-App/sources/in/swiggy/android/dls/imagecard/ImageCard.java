package in.swiggy.android.dls.imagecard;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.a;
import in.swiggy.android.dinersone.dineoutHalfCard.f;
import in.swiggy.android.dls.databinding.i;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.k;
import in.swiggy.android.dls.r;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ImageCard extends FrameLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f45167e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f45168a;
    public Drawable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f45169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f45170d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        a aVarO = androidx.work.impl.utils.a.o(this, ImageCard$binding$1.b);
        aVarO.getClass();
        this.f45168a = (i) aVarO;
        setClipToOutline(true);
        int[] iArr = r.ImageCard;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        setPlaceholder(typedArrayObtainStyledAttributes.getDrawable(r.ImageCard_imageCardPlaceholder));
        setDrawable(typedArrayObtainStyledAttributes.getDrawable(r.ImageCard_imageCardDrawable));
        setElevation(typedArrayObtainStyledAttributes.getDimension(r.ImageCard_imageCardElevation, context.getResources().getDimension(h.card_elevation)));
        setOutlineProvider(new f(1, typedArrayObtainStyledAttributes.getDimension(r.ImageCard_imageCardCornerRadius, context.getResources().getDimension(h.card_radius)), false));
        setShouldGrayscale(typedArrayObtainStyledAttributes.getBoolean(r.ImageCard_imageCardGrayscale, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final View a(int i2, LayoutInflater layoutInflater) {
        View viewFindViewById;
        i iVar = this.f45168a;
        iVar.f44998c.setVisibility(8);
        iVar.f45000e.setVisibility(8);
        ViewStub viewStub = iVar.f44999d;
        if (viewStub.getParent() != null) {
            viewStub.setLayoutResource(i2);
            if (layoutInflater != null) {
                viewStub.setLayoutInflater(layoutInflater);
            }
            viewFindViewById = viewStub.inflate();
        } else {
            View view = iVar.f44997a;
            view.getClass();
            viewFindViewById = ((ImageCard) view).findViewById(k.inflated_overlay);
        }
        viewStub.setVisibility(0);
        return viewFindViewById;
    }

    public final boolean b() {
        return this.f45168a.f44999d.getParent() != null;
    }

    public final Drawable getDrawable() {
        return this.b;
    }

    @NotNull
    public final ImageView getImageView() {
        return this.f45168a.b;
    }

    @NotNull
    public final ImageView getImageView$lib_release() {
        return this.f45168a.b;
    }

    public final Drawable getPlaceholder() {
        return this.f45169c;
    }

    public final boolean getShouldGrayscale() {
        return this.f45170d;
    }

    public final void setDrawable(Drawable drawable) {
        this.b = drawable;
        Drawable drawable2 = this.f45169c;
        if (drawable == null) {
            drawable = drawable2;
        }
        this.f45168a.b.setImageDrawable(drawable);
    }

    public final void setPlaceholder(Drawable drawable) {
        this.f45169c = drawable;
        Drawable drawable2 = this.b;
        if (drawable2 != null) {
            drawable = drawable2;
        }
        this.f45168a.b.setImageDrawable(drawable);
    }

    public final void setShouldGrayscale(boolean z) {
        this.f45170d = z;
        if (!z) {
            getImageView$lib_release().clearColorFilter();
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(b.DEFAULT_ASPECT_RATIO);
        getImageView$lib_release().setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }
}
