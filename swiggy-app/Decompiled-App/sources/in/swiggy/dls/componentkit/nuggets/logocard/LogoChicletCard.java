package in.swiggy.dls.componentkit.nuggets.logocard;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.view.d;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.onelabel.OneBanner;
import in.swiggy.dls.componentkit.databinding.n0;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.overlay.Overlay;
import in.swiggy.dls.componentkit.overlay.m;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lin/swiggy/dls/componentkit/nuggets/logocard/LogoChicletCard;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/nuggets/logocard/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "oneLabelText", "", "setOneBannerData", "(Ljava/lang/String;)V", "Lin/swiggy/dls/componentkit/nuggets/logocard/a;", "data", "setOverlayData", "(Lin/swiggy/dls/componentkit/nuggets/logocard/a;)V", "Lin/swiggy/dls/componentkit/nuggets/b;", "imageType", "setImageData", "(Lin/swiggy/dls/componentkit/nuggets/b;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/nuggets/logocard/b;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/nuggets/logocard/b;)V", "Lin/swiggy/android/dls/onelabel/OneBanner;", "getOneBanner", "()Lin/swiggy/android/dls/onelabel/OneBanner;", "oneBanner", "Landroidx/appcompat/widget/AppCompatImageView;", "getLogoImage", "()Landroidx/appcompat/widget/AppCompatImageView;", "logoImage", "Lin/swiggy/dls/componentkit/overlay/Overlay;", "getOverlay", "()Lin/swiggy/dls/componentkit/overlay/Overlay;", "overlay", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LogoChicletCard extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f81236a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f81237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81238d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogoChicletCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LogoChicletCard$binding$1 logoChicletCard$binding$1 = LogoChicletCard$binding$1.b;
        int i2 = f.themeComponentLogoCard;
        Context context2 = getContext();
        context2.getClass();
        Resources.Theme theme = context2.getTheme();
        theme.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(new d(context2, in.swiggy.android.feature.logout.a.N(theme, i2)));
        layoutInflaterFrom.getClass();
        this.f81236a = (n0) ((androidx.viewbinding.a) logoChicletCard$binding$1.invoke(layoutInflaterFrom, this));
        Resources resources = getResources();
        resources.getClass();
        int dimensionPixelSize = resources.getDimensionPixelSize(h.spacing_xxx_small);
        Resources resources2 = getResources();
        resources2.getClass();
        this.f81237c = resources2.getDimensionPixelSize(e.dls_ck_chiclet_card_component_height) + dimensionPixelSize + dimensionPixelSize;
        Resources resources3 = getResources();
        resources3.getClass();
        this.f81238d = resources3.getDimensionPixelSize(e.dls_ck_chiclet_card_component_width) + dimensionPixelSize + dimensionPixelSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppCompatImageView getLogoImage() {
        return this.f81236a.f80597c;
    }

    private final OneBanner getOneBanner() {
        return this.f81236a.f80598d;
    }

    private final Overlay getOverlay() {
        return this.f81236a.f80599e;
    }

    private final void setImageData(in.swiggy.dls.componentkit.nuggets.b imageType) {
        AppCompatImageView logoImage = getLogoImage();
        logoImage.setScaleX(1.18f);
        logoImage.setScaleY(1.18f);
        if (imageType instanceof in.swiggy.dls.componentkit.nuggets.a) {
            in.swiggy.android.dls.imageloading.e eVar = ((in.swiggy.dls.componentkit.nuggets.a) imageType).f81204a;
            getLogoImage().setImageDrawable(com.bumptech.glide.e.q(getContext(), in.swiggy.dls.componentkit.f.dls_ck_logo_card_image_placeholder));
            eVar.f45174c.a(eVar.b.b(getLogoImage().getLayoutParams().height, getLogoImage().getLayoutParams().width, eVar.f45173a), getLogoImage(), new in.swiggy.android.dochatbot.databinding.b(this, 27));
        }
    }

    private final void setOneBannerData(String oneLabelText) {
        if (oneLabelText != null) {
            getOneBanner().setDataModel((in.swiggy.android.dls.onelabel.e) new in.swiggy.android.dls.onelabel.b(oneLabelText));
        }
        getOneBanner().setVisibility(oneLabelText != null ? 0 : 8);
    }

    private final void setOverlayData(a data) {
        if (data == null) {
            getOverlay().setVisibility(8);
            return;
        }
        getOverlay().setVisibility(0);
        getOverlay().setDataModel(new in.swiggy.dls.componentkit.overlay.f(new m(data.f81239a, data.b)));
        getOverlay().setBackgroundResource(in.swiggy.dls.componentkit.f.dls_ck_logo_card_background);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f81238d, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f81237c, 1073741824));
    }

    public void setDataModel(@NotNull b model) {
        model.getClass();
        this.b = model;
        setOneBannerData(model.b);
        setOverlayData(model.f81241c);
        setImageData(model.f81240a);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m386getDataModel() {
        return this.b;
    }
}
