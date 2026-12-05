package in.swiggy.dls.componentkit.ads.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.f;
import in.swiggy.android.dls.cardcontainer.h;
import in.swiggy.android.dls.cardcontainer.o;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.dls.componentkit.databinding.c1;
import in.swiggy.dls.componentkit.n;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/dls/componentkit/ads/ui/NativeAdsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/ads/ui/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setupAdIconLayout", "(Landroid/util/AttributeSet;)V", "Lcom/google/android/gms/ads/nativead/NativeAd;", "nativeAd", "setupNativeAdView", "(Lcom/google/android/gms/ads/nativead/NativeAd;)V", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/ads/ui/a;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/ads/ui/a;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NativeAdsView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f79979a;
    public final c1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, NativeAdsView$binding$1.b);
        aVarO.getClass();
        c1 c1Var = (c1) aVarO;
        this.b = c1Var;
        c1Var.f80386c.setDataModel(new in.swiggy.android.dls.cardcontainer.a(o.b, f.n, h.f44054a, CardThemeColor.COLOR_BACKGROUND_PRIMARY, b.DEFAULT_ASPECT_RATIO, false, 48));
        c1Var.f80387d.setImageScaleType(ImageView.ScaleType.FIT_XY);
        setupAdIconLayout(attributeSet);
    }

    private final void setupAdIconLayout(AttributeSet attrs) {
        c1 c1Var = this.b;
        ViewGroup.LayoutParams layoutParams = c1Var.b.getLayoutParams();
        e eVar = layoutParams instanceof e ? (e) layoutParams : null;
        if (eVar == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attrs, n.DlsCkNativeAdsView, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        int i2 = typedArrayObtainStyledAttributes.getInt(n.DlsCkNativeAdsView_dls_ck_adIconPosition, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.DlsCkNativeAdsView_dls_ck_adIconMarginStart, eVar.getMarginStart());
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.DlsCkNativeAdsView_dls_ck_adIconMarginTop, ((ViewGroup.MarginLayoutParams) eVar).topMargin);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.DlsCkNativeAdsView_dls_ck_adIconMarginEnd, eVar.getMarginEnd());
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.DlsCkNativeAdsView_dls_ck_adIconMarginBottom, ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        eVar.t = -1;
        eVar.s = -1;
        eVar.u = -1;
        eVar.v = -1;
        eVar.f9453i = -1;
        eVar.f9454j = -1;
        eVar.f9455k = -1;
        eVar.f9456l = -1;
        if (i2 == 1) {
            eVar.v = 0;
            eVar.f9453i = 0;
        } else if (i2 == 2) {
            eVar.t = 0;
            eVar.f9456l = 0;
        } else if (i2 != 3) {
            eVar.t = 0;
            eVar.f9453i = 0;
        } else {
            eVar.v = 0;
            eVar.f9456l = 0;
        }
        eVar.setMarginStart(dimensionPixelSize);
        ((ViewGroup.MarginLayoutParams) eVar).topMargin = dimensionPixelSize2;
        eVar.setMarginEnd(dimensionPixelSize3);
        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = dimensionPixelSize4;
        c1Var.b.setLayoutParams(eVar);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void setupNativeAdView(NativeAd nativeAd) {
        c1 c1Var = this.b;
        if (nativeAd == null) {
            androidx.work.impl.utils.a.f(c1Var.b, false);
            androidx.work.impl.utils.a.q(c1Var.f80389f, false);
            return;
        }
        NativeAdView nativeAdView = c1Var.f80388e;
        MediaView mediaView = c1Var.f80387d;
        nativeAdView.setMediaView(null);
        mediaView.removeAllViews();
        nativeAdView.setMediaView(mediaView);
        mediaView.setVisibility(nativeAd.getMediaContent() != null ? 0 : 8);
        nativeAdView.setNativeAd(nativeAd);
        androidx.work.impl.utils.a.q(c1Var.b, false);
        androidx.work.impl.utils.a.f(c1Var.f80389f, false);
    }

    public void setDataModel(a model) {
        if (model == null) {
            return;
        }
        this.f79979a = model;
        setupNativeAdView(model.f79980a);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m360getDataModel() {
        return this.f79979a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NativeAdsView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ NativeAdsView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
