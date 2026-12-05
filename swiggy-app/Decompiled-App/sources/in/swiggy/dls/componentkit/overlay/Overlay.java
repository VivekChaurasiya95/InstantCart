package in.swiggy.dls.componentkit.overlay;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newrelic.agent.android.instrumentation.Instrumented;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.dls.componentkit.databinding.o0;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u0019\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\u0019J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010\u0019J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010$\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010 J\u0017\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\r2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010(J\u0017\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0016H\u0002¢\u0006\u0004\b+\u0010\u0019J\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b1\u0010/J\u0017\u00104\u001a\u00020\r2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0016H\u0002¢\u0006\u0004\b6\u0010\u0019R\u0017\u0010<\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010?R\u0014\u0010H\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010?R\u0014\u0010L\u001a\u00020I8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010?R\u0014\u0010P\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010?R\u0014\u0010R\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010CR\u0014\u0010T\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010CR\u0014\u0010V\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010?R\u0014\u0010X\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010CR\u0014\u0010Z\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010?R\u0014\u0010\\\u001a\u00020I8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010KR\u0014\u0010`\u001a\u00020]8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010b\u001a\u00020I8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\ba\u0010KR\u0014\u0010e\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0014\u0010g\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010?R\u0014\u0010i\u001a\u00020I8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010KR \u0010n\u001a\u000e\u0012\u0004\u0012\u00020k\u0012\u0004\u0012\u00020\u00100j8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010m¨\u0006o"}, d2 = {"Lin/swiggy/dls/componentkit/overlay/Overlay;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/overlay/f;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/overlay/f;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/overlay/f;)V", "", "getPocketHeroOffer", "()Ljava/lang/String;", "Lin/swiggy/dls/componentkit/nuggets/imagechicletcard/OfferType;", "getOfferType", "()Lin/swiggy/dls/componentkit/nuggets/imagechicletcard/OfferType;", "Lin/swiggy/dls/componentkit/overlay/q;", "type", "setOverlayAndFreebieUi", "(Lin/swiggy/dls/componentkit/overlay/q;)V", "setFreebie", "setAdTag", "setTitle", "Lin/swiggy/dls/componentkit/overlay/p;", "offerOverlay", "setOfferOverlayTitle", "(Lin/swiggy/dls/componentkit/overlay/p;)V", "setDescription", "setDescriptionIcon", "setOverlayType", "setLargeOverlayAngularBG", "Lin/swiggy/dls/componentkit/overlay/c;", "angularOverlaySize", "setSpecialAngularBG", "(Lin/swiggy/dls/componentkit/overlay/c;)V", "setRegularAngularBG", "overlayType", "setOverlaySize", "Lin/swiggy/dls/componentkit/overlay/j;", "size", "setAdTagBottomMargin", "(Lin/swiggy/dls/componentkit/overlay/j;)V", "setTopAndBottomMargin", "setDescriptionIconMargins", "Lin/swiggy/dls/componentkit/overlay/g;", "overlineIcon", "setOverlineIcon", "(Lin/swiggy/dls/componentkit/overlay/g;)V", "setTitleAndDescriptionConstraints", "Landroidx/databinding/m;", "c", "Landroidx/databinding/m;", "getCallback", "()Landroidx/databinding/m;", "callback", "Lin/swiggy/android/dls/textview/DlsTextView;", "getTitleTextView", "()Lin/swiggy/android/dls/textview/DlsTextView;", "titleTextView", "Lin/swiggy/android/dls/DLSLottieAnimationView;", "getTitleIconView", "()Lin/swiggy/android/dls/DLSLottieAnimationView;", "titleIconView", "getTitlePostFixView", "titlePostFixView", "getPlusView", "plusView", "Landroid/view/View;", "getUnderlineView", "()Landroid/view/View;", "underlineView", "getDescriptionTextView", "descriptionTextView", "getDescriptionTextView2", "descriptionTextView2", "getDescriptionIconView", "descriptionIconView", "getDescriptionIconView2", "descriptionIconView2", "getPlusSeperatorTextView", "plusSeperatorTextView", "getIconView", "iconView", "getOverlineTextView", "overlineTextView", "getAdIconShadow", "adIconShadow", "Landroidx/appcompat/widget/AppCompatImageView;", "getAdTag", "()Landroidx/appcompat/widget/AppCompatImageView;", "adTag", "getMenuIconAngularGradient", "menuIconAngularGradient", "getOfferContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "offerContainer", "getOfferTextView", "offerTextView", "getDivider", "divider", "", "Lin/swiggy/dls/componentkit/restaurantlist/enums/XPKeys;", "getXpMetaData", "()Ljava/util/Map;", "xpMetaData", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class Overlay extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f81468a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.viewmodels.j f81469c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Overlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, Overlay$binding$1.b);
        aVarO.getClass();
        this.f81468a = (o0) aVarO;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        new AnimatorSet();
        new AnimatorSet();
        this.f81469c = new in.swiggy.android.mvvm.viewmodels.j(this, 18);
    }

    private final View getAdIconShadow() {
        return this.f81468a.f80601c;
    }

    private final AppCompatImageView getAdTag() {
        return this.f81468a.b;
    }

    private final DLSLottieAnimationView getDescriptionIconView() {
        return this.f81468a.f80604f;
    }

    private final DLSLottieAnimationView getDescriptionIconView2() {
        return this.f81468a.f80605g;
    }

    private final DlsTextView getDescriptionTextView() {
        return this.f81468a.f80602d;
    }

    private final DlsTextView getDescriptionTextView2() {
        return this.f81468a.f80603e;
    }

    private final View getDivider() {
        return this.f81468a.f80609k.f44984c;
    }

    private final DLSLottieAnimationView getIconView() {
        return this.f81468a.f80607i;
    }

    private final View getMenuIconAngularGradient() {
        return this.f81468a.f80608j;
    }

    private final ConstraintLayout getOfferContainer() {
        return (ConstraintLayout) this.f81468a.f80609k.f44985d;
    }

    private final DlsTextView getOfferTextView() {
        return (DlsTextView) this.f81468a.f80609k.f44986e;
    }

    private final OfferType getOfferType() {
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.g gVar;
        OfferType offerType;
        f fVar = this.b;
        q qVar = fVar != null ? fVar.f81474a : null;
        p pVar = qVar instanceof p ? (p) qVar : null;
        return (pVar == null || (gVar = pVar.f81488c) == null || (offerType = gVar.f81231c) == null) ? OfferType.INVALID : offerType;
    }

    private final DlsTextView getOverlineTextView() {
        return this.f81468a.f80611m;
    }

    private final DlsTextView getPlusSeperatorTextView() {
        return this.f81468a.n;
    }

    private final DlsTextView getPlusView() {
        return this.f81468a.o;
    }

    private final String getPocketHeroOffer() {
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.g gVar;
        if (!o() && !p()) {
            return null;
        }
        f fVar = this.b;
        q qVar = fVar != null ? fVar.f81474a : null;
        p pVar = qVar instanceof p ? (p) qVar : null;
        if (pVar == null || (gVar = pVar.f81488c) == null) {
            return null;
        }
        return gVar.f81230a;
    }

    private final DLSLottieAnimationView getTitleIconView() {
        return this.f81468a.q;
    }

    private final DlsTextView getTitlePostFixView() {
        return this.f81468a.f80606h;
    }

    private final DlsTextView getTitleTextView() {
        return this.f81468a.p;
    }

    private final View getUnderlineView() {
        return this.f81468a.r;
    }

    private final Map<XPKeys, String> getXpMetaData() {
        Map<XPKeys, String> map;
        f fVar = this.b;
        return (fVar == null || (map = fVar.f81475c) == null) ? p0.c() : map;
    }

    public static void s(Overlay overlay, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i2 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        overlay.f81468a.f80610l.setPadding(i2 != 0 ? overlay.getResources().getDimensionPixelSize(i2) : overlay.getPaddingLeft(), 0, i3 != 0 ? overlay.getResources().getDimensionPixelSize(i3) : overlay.getPaddingRight(), i4 != 0 ? overlay.getResources().getDimensionPixelSize(i4) : 0);
    }

    private final void setAdTag(q type) {
        if (o()) {
            getAdTag().setVisibility(8);
            return;
        }
        if (!(type instanceof p)) {
            if (type.b() instanceof a) {
                getAdTag().setVisibility(0);
                getAdTag().setImageResource(in.swiggy.dls.componentkit.f.dls_ck_ic_ad_medium);
                return;
            } else if (!(type.b() instanceof b)) {
                getAdTag().setVisibility(8);
                return;
            } else {
                getAdTag().setVisibility(0);
                getAdTag().setImageResource(in.swiggy.dls.componentkit.f.dls_ck_ic_ad_small);
                return;
            }
        }
        j jVarB = type.b();
        if (jVarB instanceof i) {
            AppCompatImageView adTag = getAdTag();
            j jVarB2 = type.b();
            jVarB2.getClass();
            adTag.setVisibility(((i) jVarB2).f81478a.booleanValue() ? 0 : 8);
            getAdTag().setImageResource(in.swiggy.dls.componentkit.f.dls_ck_ic_ad_small);
            return;
        }
        if (!(jVarB instanceof h)) {
            getAdTag().setVisibility(8);
            return;
        }
        AppCompatImageView adTag2 = getAdTag();
        j jVarB3 = type.b();
        jVarB3.getClass();
        Boolean bool = ((h) jVarB3).f81476a;
        adTag2.setVisibility(bool != null ? bool.booleanValue() : false ? 0 : 8);
        getAdTag().setImageResource(in.swiggy.dls.componentkit.f.dls_ck_ic_ad_medium);
    }

    private final void setAdTagBottomMargin(j size) {
        int dimensionPixelSize = ((size instanceof i) || Intrinsics.e(size, b.f81471a)) ? getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6) : getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
        AppCompatImageView adTag = getAdTag();
        ViewGroup.LayoutParams layoutParams = adTag.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(0, 0, 0, dimensionPixelSize);
        adTag.setLayoutParams(marginLayoutParams);
    }

    private final void setDescription(q type) {
        boolean z = type instanceof p;
        if (z) {
            String str = ((p) type).b;
            getDescriptionTextView().setVisibility(!(str == null || StringsKt.T(str)) ? 0 : 8);
            getDescriptionTextView().setText(str);
        } else {
            getDescriptionTextView().setText("");
            getDescriptionTextView().setVisibility(8);
        }
        if (z) {
            getDescriptionTextView2().setVisibility(8);
            getDescriptionTextView().setVisibility(getDescriptionTextView().getVisibility() == 0 ? 0 : 8);
            getDescriptionTextView2().setText((CharSequence) null);
        } else {
            getDescriptionTextView2().setVisibility(8);
        }
        if (z) {
            String str2 = ((p) type).b;
            if (str2 != null) {
                str2.length();
            }
            getPlusSeperatorTextView().setText("");
        }
    }

    private final void setDescriptionIcon(q type) {
        p pVar = type instanceof p ? (p) type : null;
        String str = pVar != null ? pVar.b : null;
        if (str != null) {
            StringsKt.T(str);
        }
        type.getClass();
        getDescriptionIconView().setVisibility(8);
        getDescriptionIconView2().setVisibility(8);
    }

    private final void setDescriptionIconMargins(j size) {
    }

    private final void setFreebie(q type) {
    }

    private final void setLargeOverlayAngularBG(p type) {
        Integer numValueOf;
        if (type instanceof o) {
            numValueOf = Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_angular_regular_large);
        } else {
            numValueOf = type instanceof n ? Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_angular_inactive_large) : null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            setBackground(null);
            getMenuIconAngularGradient().setVisibility(0);
            getMenuIconAngularGradient().setBackground(getContext().getDrawable(iIntValue));
        }
    }

    private final void setOfferOverlayTitle(p offerOverlay) {
        int i2 = 8;
        if (offerOverlay == null) {
            getTitleTextView().setVisibility(8);
            getAdIconShadow().setVisibility(8);
            return;
        }
        getTitleTextView().setText(offerOverlay.f81487a);
        getTitleTextView().setVisibility(0);
        String str = offerOverlay.b;
        boolean z = str == null || StringsKt.T(str);
        View adIconShadow = getAdIconShadow();
        if (z && getAdTag().getVisibility() == 0) {
            i2 = 4;
        }
        adIconShadow.setVisibility(i2);
    }

    private final void setOverlayAndFreebieUi(q type) {
        type.getClass();
    }

    private final void setOverlaySize(q overlayType) {
        if (overlayType instanceof p) {
            setTitleAndDescriptionConstraints(overlayType);
            setTopAndBottomMargin(overlayType.b());
            setAdTagBottomMargin(overlayType.b());
        } else {
            q();
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
            int i2 = getDescriptionTextView().getVisibility() == 0 ? 0 : dimensionPixelSize;
            DlsTextView titleTextView = getTitleTextView();
            ViewGroup.LayoutParams layoutParams = titleTextView.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(0, 0, 0, i2);
            titleTextView.setLayoutParams(marginLayoutParams);
            DlsTextView titlePostFixView = getTitlePostFixView();
            ViewGroup.LayoutParams layoutParams2 = titlePostFixView.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.setMargins(0, 0, 0, i2);
            titlePostFixView.setLayoutParams(marginLayoutParams2);
            DlsTextView plusView = getPlusView();
            ViewGroup.LayoutParams layoutParams3 = plusView.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams3.setMargins(0, 0, 0, i2);
            plusView.setLayoutParams(marginLayoutParams3);
            DLSLottieAnimationView titleIconView = getTitleIconView();
            ViewGroup.LayoutParams layoutParams4 = titleIconView.getLayoutParams();
            if (layoutParams4 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
            marginLayoutParams4.setMargins(0, 0, 0, i2);
            titleIconView.setLayoutParams(marginLayoutParams4);
            DlsTextView descriptionTextView = getDescriptionTextView();
            ViewGroup.LayoutParams layoutParams5 = descriptionTextView.getLayoutParams();
            if (layoutParams5 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
            marginLayoutParams5.setMargins(0, 0, 0, dimensionPixelSize);
            descriptionTextView.setLayoutParams(marginLayoutParams5);
            AppCompatImageView adTag = getAdTag();
            ViewGroup.LayoutParams layoutParams6 = adTag.getLayoutParams();
            if (layoutParams6 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams6;
            marginLayoutParams6.setMargins(0, 0, 0, 0);
            adTag.setLayoutParams(marginLayoutParams6);
            r();
        }
        DlsTextView titleTextView2 = getTitleTextView();
        overlayType.getClass();
        titleTextView2.setMaxLines(2);
        getTitlePostFixView().setMaxLines(2);
        getPlusView().setMaxLines(2);
        j jVarB = overlayType.b();
        if (jVarB instanceof i) {
            l(null);
            getDescriptionTextView().setMaxLines(1);
            if (overlayType instanceof m) {
                int i3 = in.swiggy.android.dls.h.spacing_xx_small;
                s(this, i3, i3, 0, 10);
                return;
            } else {
                int i4 = in.swiggy.dls.componentkit.e.dls_ck_spacing_6;
                s(this, i4, i4, 0, 10);
                return;
            }
        }
        if (jVarB instanceof h) {
            getDescriptionTextView().setMaxLines(2);
            j jVarB2 = overlayType.b();
            jVarB2.getClass();
            j jVarB3 = overlayType.b();
            jVarB3.getClass();
            l(((h) jVarB3).b);
            int i5 = p() ? in.swiggy.android.dls.h.spacing_x_small : in.swiggy.dls.componentkit.e.dls_ck_spacing_10;
            s(this, i5, i5, 0, 10);
            return;
        }
        if (jVarB instanceof a) {
            l(null);
            s(this, 0, in.swiggy.dls.componentkit.e.dls_ck_spacing_10, in.swiggy.android.dls.h.spacing_x_small, 3);
        } else if (!(jVarB instanceof b)) {
            androidx.work.impl.model.p.j();
        } else {
            l(null);
            s(this, 0, in.swiggy.android.dls.h.spacing_x_small, in.swiggy.dls.componentkit.e.dls_ck_spacing_6, 3);
        }
    }

    private final void setOverlayType(q type) {
        String str;
        type.getClass();
        if (type instanceof p) {
            p pVar = (p) type;
            if (StringsKt.T(pVar.f81487a) && (str = pVar.b) != null) {
                StringsKt.T(str);
            }
        }
        getMenuIconAngularGradient().setVisibility(8);
        OverlayGradient overlayGradientA = type.a();
        if (overlayGradientA != null) {
            Context context = getContext();
            context.getClass();
            setBackground(h0.m(overlayGradientA, context));
        } else if (type instanceof k) {
            setRegularAngularBG(((k) type).f81479a);
        } else if (type instanceof l) {
            setSpecialAngularBG(((l) type).f81480a);
        }
    }

    private final void setOverlineIcon(g overlineIcon) {
        DLSLottieAnimationView iconView = getIconView();
        iconView.setCacheComposition(true);
        iconView.setRepeatCount(-1);
        iconView.setRepeatMode(1);
        iconView.setImageTintList(null);
        throw new NoWhenBranchMatchedException();
    }

    private final void setRegularAngularBG(c angularOverlaySize) {
        setBackground(getContext().getDrawable(angularOverlaySize instanceof a ? in.swiggy.dls.componentkit.f.dls_ck_angular_regular : in.swiggy.dls.componentkit.f.dls_ck_angular_regular_small));
    }

    private final void setSpecialAngularBG(c angularOverlaySize) {
        setBackground(getContext().getDrawable(angularOverlaySize instanceof a ? in.swiggy.dls.componentkit.f.dls_ck_angular_special : in.swiggy.dls.componentkit.f.dls_ck_angular_special_small));
    }

    private final void setTitle(q type) {
        type.getClass();
        boolean z = type instanceof p;
        p pVar = z ? (p) type : null;
        String str = pVar != null ? pVar.f81487a : null;
        if (str != null) {
            StringsKt.T(str);
        }
        setOfferOverlayTitle(z ? (p) type : null);
    }

    private final void setTitleAndDescriptionConstraints(q overlayType) {
        if (!(overlayType instanceof m)) {
            q();
            return;
        }
        DlsTextView titleTextView = getTitleTextView();
        ViewGroup.LayoutParams layoutParams = titleTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        eVar.E = 0.5f;
        titleTextView.setLayoutParams(eVar);
        DlsTextView descriptionTextView = getDescriptionTextView();
        ViewGroup.LayoutParams layoutParams2 = descriptionTextView.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
        eVar2.E = 0.5f;
        descriptionTextView.setLayoutParams(eVar2);
        androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
        qVar.g(this);
        qVar.h(getTitleTextView().getId(), 7, 0, 7);
        qVar.h(getDescriptionTextView().getId(), 7, 0, 7);
        qVar.b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setTopAndBottomMargin(j size) {
        int dimensionPixelSize;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.g gVar;
        int dimensionPixelSize2 = size instanceof i ? getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6) : getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
        boolean z = size instanceof h;
        int dimensionPixelSize3 = z ? 0 : getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small);
        String pocketHeroOffer = getPocketHeroOffer();
        boolean z2 = true;
        Object[] objArr = pocketHeroOffer == null || StringsKt.T(pocketHeroOffer);
        Boolean boolValueOf = null;
        str = null;
        String str = null;
        if (p()) {
            f fVar = this.b;
            q qVar = fVar != null ? fVar.f81474a : null;
            p pVar = qVar instanceof p ? (p) qVar : null;
            if (pVar != null && (gVar = pVar.f81488c) != null) {
                str = gVar.f81230a;
            }
            if (str != null && !StringsKt.T(str)) {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        }
        if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xx_small);
        } else {
            dimensionPixelSize = objArr == false ? getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6) : dimensionPixelSize2;
        }
        DLSLottieAnimationView descriptionIconView = getDescriptionIconView();
        ViewGroup.LayoutParams layoutParams = descriptionIconView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(0, 0, 0, getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small));
        descriptionIconView.setLayoutParams(marginLayoutParams);
        if (getDescriptionTextView().getVisibility() == 0) {
            setDescriptionIconMargins(size);
            r();
            if (z) {
                DlsTextView descriptionTextView = getDescriptionTextView();
                ViewGroup.LayoutParams layoutParams2 = descriptionTextView.getLayoutParams();
                if (layoutParams2 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.setMargins(0, dimensionPixelSize3, 0, dimensionPixelSize);
                descriptionTextView.setLayoutParams(marginLayoutParams2);
                DLSLottieAnimationView descriptionIconView2 = getDescriptionIconView();
                ViewGroup.LayoutParams layoutParams3 = descriptionIconView2.getLayoutParams();
                if (layoutParams3 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams3.setMargins(0, dimensionPixelSize3, 0, dimensionPixelSize);
                    descriptionIconView2.setLayoutParams(marginLayoutParams3);
                }
            }
            int translationY = dimensionPixelSize3 == 0 ? 0 : dimensionPixelSize3 - ((int) getTitleTextView().getTranslationY());
            DlsTextView titleTextView = getTitleTextView();
            ViewGroup.LayoutParams layoutParams4 = titleTextView.getLayoutParams();
            if (layoutParams4 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
            marginLayoutParams4.setMargins(0, translationY, 0, 0);
            titleTextView.setLayoutParams(marginLayoutParams4);
            DlsTextView titlePostFixView = getTitlePostFixView();
            ViewGroup.LayoutParams layoutParams5 = titlePostFixView.getLayoutParams();
            if (layoutParams5 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
            marginLayoutParams5.setMargins(0, translationY, 0, 0);
            titlePostFixView.setLayoutParams(marginLayoutParams5);
            DlsTextView plusView = getPlusView();
            ViewGroup.LayoutParams layoutParams6 = plusView.getLayoutParams();
            if (layoutParams6 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams6;
            marginLayoutParams6.setMargins(0, translationY, 0, 0);
            plusView.setLayoutParams(marginLayoutParams6);
            DLSLottieAnimationView titleIconView = getTitleIconView();
            ViewGroup.LayoutParams layoutParams7 = titleIconView.getLayoutParams();
            if (layoutParams7 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams7;
                marginLayoutParams7.setMargins(0, translationY, 0, 0);
                titleIconView.setLayoutParams(marginLayoutParams7);
            }
        } else {
            setDescriptionIconMargins(size);
            getTitleTextView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small));
            getTitlePostFixView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small));
            getPlusView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small));
            getTitleIconView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small));
            getOverlineTextView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small));
            getIconView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small));
            int translationY2 = dimensionPixelSize3 == 0 ? 0 : dimensionPixelSize3 - ((int) getTitleTextView().getTranslationY());
            DlsTextView titleTextView2 = getTitleTextView();
            ViewGroup.LayoutParams layoutParams8 = titleTextView2.getLayoutParams();
            if (layoutParams8 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams8 = (ViewGroup.MarginLayoutParams) layoutParams8;
            marginLayoutParams8.setMargins(0, translationY2, 0, dimensionPixelSize2);
            titleTextView2.setLayoutParams(marginLayoutParams8);
            DlsTextView titlePostFixView2 = getTitlePostFixView();
            ViewGroup.LayoutParams layoutParams9 = titlePostFixView2.getLayoutParams();
            if (layoutParams9 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams9 = (ViewGroup.MarginLayoutParams) layoutParams9;
            marginLayoutParams9.setMargins(0, translationY2, 0, dimensionPixelSize2);
            titlePostFixView2.setLayoutParams(marginLayoutParams9);
            DlsTextView plusView2 = getPlusView();
            ViewGroup.LayoutParams layoutParams10 = plusView2.getLayoutParams();
            if (layoutParams10 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams10 = (ViewGroup.MarginLayoutParams) layoutParams10;
            marginLayoutParams10.setMargins(0, translationY2, 0, dimensionPixelSize2);
            plusView2.setLayoutParams(marginLayoutParams10);
            DLSLottieAnimationView titleIconView2 = getTitleIconView();
            ViewGroup.LayoutParams layoutParams11 = titleIconView2.getLayoutParams();
            if (layoutParams11 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams11 = (ViewGroup.MarginLayoutParams) layoutParams11;
                marginLayoutParams11.setMargins(0, translationY2, 0, dimensionPixelSize2);
                titleIconView2.setLayoutParams(marginLayoutParams11);
            }
        }
        androidx.constraintlayout.widget.q qVar2 = new androidx.constraintlayout.widget.q();
        qVar2.g(this);
        qVar2.h(getTitleIconView().getId(), 4, getDescriptionTextView().getId(), 3);
        qVar2.h(getTitlePostFixView().getId(), 4, getDescriptionTextView().getId(), 3);
        qVar2.h(getPlusView().getId(), 4, getDescriptionTextView().getId(), 3);
        qVar2.b(this);
    }

    @NotNull
    public final androidx.databinding.m getCallback() {
        return this.f81469c;
    }

    public final void l(String str) {
        getIconView().setVisibility(8);
        if (str == null) {
            getOverlineTextView().setVisibility(8);
        } else {
            getOverlineTextView().setVisibility(0);
            getOverlineTextView().setText(str);
        }
    }

    public final boolean m() {
        return getAdTag().getVisibility() == 0;
    }

    public final boolean n() {
        o0 o0Var = this.f81468a;
        return ((ConstraintLayout) o0Var.f80609k.b).getVisibility() == 0 || o0Var.p.getVisibility() == 0 || o0Var.f80602d.getVisibility() == 0 || o0Var.f80611m.getVisibility() == 0;
    }

    public final boolean o() {
        Map<XPKeys, String> xpMetaData = getXpMetaData();
        XPKeys xPKeys = XPKeys.POCKET_HERO_3_XP;
        if (xpMetaData.containsKey(xPKeys)) {
            String str = getXpMetaData().get(xPKeys);
            if (str != null ? Intrinsics.e(StringsKt.q0(str), Boolean.TRUE) : false) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        String str;
        f fVar = this.b;
        if (fVar == null) {
            super.onMeasure(i2, i3);
            return;
        }
        q qVar = fVar.f81474a;
        qVar.getClass();
        boolean z = qVar instanceof p;
        if (z) {
            p pVar = (p) qVar;
            if (StringsKt.T(pVar.f81487a) && (str = pVar.b) != null) {
                StringsKt.T(str);
            }
        }
        if (z) {
            if (qVar.b() instanceof h) {
                String pocketHeroOffer = getPocketHeroOffer();
                i4 = (pocketHeroOffer == null || StringsKt.T(pocketHeroOffer)) ? in.swiggy.dls.componentkit.e.dls_ck_overlay_medium_height : in.swiggy.dls.componentkit.e.dls_ck_overlay_extra_large_height;
            } else {
                i4 = in.swiggy.dls.componentkit.e.dls_ck_overlay_small_height;
            }
        } else if (qVar instanceof k) {
            i4 = ((k) qVar).f81479a instanceof a ? in.swiggy.dls.componentkit.e.dls_ck_overlay_medium_height : in.swiggy.dls.componentkit.e.dls_ck_overlay_small_height;
        } else {
            if (!(qVar instanceof l)) {
                androidx.work.impl.model.p.j();
                return;
            }
            i4 = ((l) qVar).f81480a instanceof a ? in.swiggy.dls.componentkit.e.dls_ck_overlay_medium_height : in.swiggy.dls.componentkit.e.dls_ck_overlay_small_height;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(i4), 1073741824);
        if (z) {
            super.onMeasure(i2, i3);
        } else {
            super.onMeasure(i2, iMakeMeasureSpec);
        }
    }

    public final boolean p() {
        Map<XPKeys, String> xpMetaData = getXpMetaData();
        XPKeys xPKeys = XPKeys.POCKET_HERO_4_XP;
        if (xpMetaData.containsKey(xPKeys)) {
            String str = getXpMetaData().get(xPKeys);
            if (str != null ? Intrinsics.e(StringsKt.q0(str), Boolean.TRUE) : false) {
                return true;
            }
        }
        return false;
    }

    public final void q() {
        DlsTextView titleTextView = getTitleTextView();
        ViewGroup.LayoutParams layoutParams = titleTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        eVar.E = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        titleTextView.setLayoutParams(eVar);
        DlsTextView descriptionTextView = getDescriptionTextView();
        ViewGroup.LayoutParams layoutParams2 = descriptionTextView.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
        eVar2.E = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        descriptionTextView.setLayoutParams(eVar2);
    }

    public final void r() {
        getTitleTextView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6));
        getTitlePostFixView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6));
        getPlusView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6));
        getTitleIconView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6));
        getOverlineTextView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small));
        getIconView().setTranslationY(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6));
    }

    public void setDataModel(@NotNull f model) {
        TextColor textColor;
        int dimensionPixelSize;
        TextStyle textStyle;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.g gVar;
        TextColor textColor2;
        model.getClass();
        this.b = model;
        q qVar = model.f81474a;
        setAdTag(qVar);
        setTitle(qVar);
        setDescriptionIcon(qVar);
        setDescription(qVar);
        setFreebie(qVar);
        setOverlayAndFreebieUi(qVar);
        setOverlaySize(qVar);
        setOverlayType(qVar);
        boolean z = qVar.b() instanceof i;
        if (!z) {
            textColor = TextColor.TEXT_COLOR_OVERLAY_HEADING;
        } else if (qVar instanceof m) {
            textColor = TextColor.TEXT_COLOR_OVERLAY_SMALL_HEADING;
        } else {
            p pVar = qVar instanceof p ? (p) qVar : null;
            if (pVar == null || (textColor = pVar.f81489d) == null) {
                textColor = TextColor.TEXT_COLOR_OVERLAY_HEADING;
            }
        }
        TextColor textColor3 = (z && (qVar instanceof m)) ? TextColor.TEXT_COLOR_OVERLAY_SMALL_SUBHEADING : TextColor.TEXT_COLOR_OVERLAY_SUBHEADING;
        getTitleTextView().setTextColor(textColor);
        getDescriptionTextView().setTextColor(textColor3);
        f fVar = this.b;
        q qVar2 = fVar != null ? fVar.f81474a : null;
        p pVar2 = qVar2 instanceof p ? (p) qVar2 : null;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.g gVar2 = pVar2 != null ? pVar2.f81488c : null;
        OfferType offerType = gVar2 != null ? gVar2.f81231c : null;
        o0 o0Var = this.f81468a;
        if (offerType == null || offerType == OfferType.INVALID) {
            getOfferContainer().setVisibility(8);
        } else {
            getOfferContainer().setVisibility(0);
            f fVar2 = this.b;
            q qVar3 = fVar2 != null ? fVar2.f81474a : null;
            p pVar3 = qVar3 instanceof p ? (p) qVar3 : null;
            if (pVar3 != null && (gVar = pVar3.f81488c) != null) {
                String str = gVar.f81230a;
                int i2 = e.f81473a[gVar.f81231c.ordinal()];
                if (i2 == 1) {
                    ((AppCompatImageView) o0Var.f80609k.f44987f).setImageResource(in.swiggy.dls.componentkit.f.dls_ck_crazy_deal_icon);
                    o0Var.f80609k.f44984c.setBackgroundResource(in.swiggy.dls.componentkit.d.dls_ck_cd_offer_overlay_bg);
                    textColor2 = TextColor.COLOR_NOTEWORTHY;
                } else if (i2 == 2) {
                    ((AppCompatImageView) o0Var.f80609k.f44987f).setImageResource(in.swiggy.dls.componentkit.f.pocket_hero_sm_white_tag);
                    o0Var.f80609k.f44984c.setBackgroundResource(in.swiggy.dls.componentkit.d.dls_ck_ph_divider_bg);
                    textColor2 = TextColor.TEXT_COLOR_OVERLAY_SUBHEADING;
                } else if (i2 == 3) {
                    f fVar3 = this.b;
                    q qVar4 = fVar3 != null ? fVar3.f81474a : null;
                    p pVar4 = qVar4 instanceof p ? (p) qVar4 : null;
                    String str2 = pVar4 != null ? pVar4.f81487a : null;
                    in.swiggy.android.dls.databinding.e eVar = o0Var.f80609k;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) eVar.f44987f;
                    View view = eVar.f44984c;
                    appCompatImageView.setImageResource(in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new);
                    if (str2 == null || StringsKt.T(str2)) {
                        view.setBackgroundResource(0);
                    } else {
                        view.setBackgroundResource(in.swiggy.dls.componentkit.d.dls_ck_cashback_divider_bg);
                    }
                    textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                } else if (i2 == 4) {
                    ((AppCompatImageView) o0Var.f80609k.f44987f).setImageResource(in.swiggy.dls.componentkit.f.dls_ck_crazy_deal_icon);
                    o0Var.f80609k.f44984c.setBackgroundResource(in.swiggy.dls.componentkit.d.dls_ck_cd_offer_overlay_bg);
                    textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                } else {
                    if (i2 != 5) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    textColor2 = TextColor.TEXT_COLOR_OVERLAY_SUBHEADING;
                }
                DlsTextView offerTextView = getOfferTextView();
                offerTextView.setText(str);
                offerTextView.setAllCaps(true);
                offerTextView.setTextStyleV2(gVar.b);
                offerTextView.setTextColor(textColor2);
            }
        }
        ViewGroup.LayoutParams layoutParams = o0Var.f80610l.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = (gVar2 == null || !CollectionsKt.N(a0.j(OfferType.CRAZY_DEAL, OfferType.POCKET_HERO, OfferType.NEXT_ORDER_BENEFIT), offerType)) ? 0 : getResources().getDimensionPixelSize(gVar2.f81232d);
        }
        o0Var.f80610l.setLayoutParams(marginLayoutParams);
        ConstraintLayout offerContainer = getOfferContainer();
        if (p() && getOfferType() == OfferType.POCKET_HERO) {
            offerContainer.setBackgroundResource(in.swiggy.dls.componentkit.f.dls_ck_ph_offer_container_bg);
            dimensionPixelSize = offerContainer.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
        } else if (getOfferType() == OfferType.CRAZY_DEAL || getOfferType() == OfferType.NEXT_ORDER_BENEFIT) {
            offerContainer.setBackgroundResource(0);
            dimensionPixelSize = offerContainer.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
        } else {
            offerContainer.setBackgroundColor(offerContainer.getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_ph_offer_overlay_bg));
            dimensionPixelSize = offerContainer.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp);
        }
        offerContainer.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        boolean z2 = qVar instanceof p;
        if (z2) {
            j jVarB = qVar.b();
            int length = z2 ? ((p) qVar).f81487a.length() : 0;
            boolean z3 = jVarB instanceof h;
            if (z3) {
                if (((h) jVarB).f81477c) {
                    DlsTextView titleTextView = getTitleTextView();
                    ViewGroup.LayoutParams layoutParams2 = titleTextView.getLayoutParams();
                    if (layoutParams2 == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.setMargins(0, 0, 0, getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp));
                    titleTextView.setLayoutParams(marginLayoutParams2);
                    textStyle = TextStyle.DISCOUNT_HEADER2;
                } else {
                    textStyle = ((qVar instanceof n) || (getAdTag().getVisibility() == 0 && length >= 9)) ? TextStyle.DISCOUNT_HEADER2 : TextStyle.DISCOUNT_HEADER1;
                }
            } else if (qVar instanceof m) {
                textStyle = TextStyle.DISCOUNT_HEADER3;
            } else if (qVar instanceof n) {
                textStyle = TextStyle.DISCOUNT_HEADER4;
            } else {
                textStyle = (length <= 10 || getAdTag().getVisibility() != 0) ? TextStyle.DISCOUNT_HEADER3 : TextStyle.DISCOUNT_HEADER4;
            }
            TextStyle textStyle2 = z3 ? TextStyle.DISCOUNT_SUBHEADER1 : TextStyle.DISCOUNT_SUBHEADER2;
            getTitleTextView().setTextStyle(textStyle);
            getDescriptionTextView().setTextStyle(textStyle2);
            getDescriptionTextView().setTextStyle(textStyle2);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public f m391getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Overlay(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ Overlay(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
