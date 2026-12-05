package in.swiggy.dls.im.componentkit.croutons.cart.gifting;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import in.swiggy.dls.im.componentkit.d;
import in.swiggy.dls.im.componentkit.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/dls/im/componentkit/croutons/cart/gifting/GiftingCartCrouton;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/dls/im/componentkit/croutons/cart/gifting/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/croutons/cart/gifting/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/croutons/cart/gifting/b;)V", "Lin/swiggy/dls/im/componentkit/croutons/cart/gifting/c;", "data", "setLatestItemData", "(Lin/swiggy/dls/im/componentkit/croutons/cart/gifting/c;)V", "Lkotlin/Function0;", "onCLick", "setCartClickListener", "(Lkotlin/jvm/functions/Function0;)V", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GiftingCartCrouton extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f83533f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.im.componentkit.databinding.b f83534a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f83536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f83537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingCartCrouton(Context context, AttributeSet attributeSet) {
        View viewU;
        View viewU2;
        super(context, attributeSet);
        context.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(e.im_ck_cart_crouton_base, (ViewGroup) this, false);
        addView(viewInflate);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i2 = d.expand_icon;
        DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewInflate, i2);
        if (dlsIcon != null && (viewU = com.facebook.appevents.c.u(viewInflate, (i2 = d.explore_im_line))) != null) {
            i2 = d.latest_item_image;
            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewInflate, i2);
            if (frameLayout != null) {
                i2 = d.latest_item_imageView;
                ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewInflate, i2);
                if (imageCard != null && (viewU2 = com.facebook.appevents.c.u(viewInflate, (i2 = d.middle_layer))) != null) {
                    i2 = d.savings_text;
                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i2);
                    if (dlsTextView != null) {
                        i2 = d.text_items_count_price;
                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i2);
                        if (dlsTextView2 != null) {
                            i2 = d.view_cart_cta;
                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i2);
                            if (dlsTextView3 != null) {
                                this.f83534a = new in.swiggy.dls.im.componentkit.databinding.b(constraintLayout, constraintLayout, dlsIcon, viewU, frameLayout, imageCard, viewU2, dlsTextView, dlsTextView2, dlsTextView3);
                                int dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
                                this.b = dimensionPixelSize;
                                this.f83535c = context.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp);
                                setElevation(dimensionPixelSize);
                                return;
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        throw null;
    }

    public static void a(View view, int i2, int i3) {
        ValueAnimator duration = ValueAnimator.ofInt(i2, i3).setDuration(300L);
        duration.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 29));
        duration.start();
    }

    public static void b(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.getClass();
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        eVar.setMarginStart(i2);
        view.setLayoutParams(eVar);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setCartClickListener(@NotNull Function0<Unit> onCLick) {
        onCLick.getClass();
        DlsTextView dlsTextView = this.f83534a.f83617j;
        dlsTextView.setOnTouchListener(new in.swiggy.android.a(14));
        dlsTextView.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(21, onCLick));
    }

    public void setDataModel(b model) {
        this.f83537e = model;
        in.swiggy.dls.im.componentkit.databinding.b bVar = this.f83534a;
        bVar.f83610c.setIconTint(IconColor.COLOR_PRIMARY);
        DlsTextView dlsTextView = bVar.f83617j;
        dlsTextView.setBackgroundTintList(getContext().getColorStateList(in.swiggy.dls.im.componentkit.a.im_ck_first_star_positive));
        setOnClickListener(null);
        if (model != null) {
            in.swiggy.android.dls.a aVar = model.f83541d;
            in.swiggy.android.widget.instamart.item.kit.marker.c.B(dlsTextView, aVar.b, null, aVar.f43904a, 94);
        }
        a aVar2 = model != null ? model.f83539a : null;
        DlsIcon dlsIcon = bVar.f83610c;
        View view = bVar.f83611d;
        ConstraintLayout constraintLayout = bVar.b;
        DlsTextView dlsTextView2 = bVar.f83615h;
        dlsIcon.setVisibility(8);
        if (aVar2 == null) {
            constraintLayout.setVisibility(8);
            return;
        }
        bVar.f83616i.setText(aVar2.f83538a);
        dlsTextView2.setText("");
        dlsTextView2.setTextColor(TextColor.COLOR_POSITIVE);
        view.setVisibility(8);
        CharSequence text = dlsTextView2.getText();
        if (text == null || text.length() == 0) {
            h.y(dlsTextView2, 8, false);
        } else {
            h.y(dlsTextView2, 0, false);
        }
        if (constraintLayout.getVisibility() == 8) {
            constraintLayout.setVisibility(0);
        }
    }

    public final void setLatestItemData(c data) {
        if (data == null) {
            return;
        }
        String str = data.f83542a;
        int i2 = data.b;
        in.swiggy.android.dls.imageloading.d dVar = new in.swiggy.android.dls.imageloading.d(data.f83543c, data.f83544d);
        in.swiggy.dls.im.componentkit.databinding.b bVar = this.f83534a;
        if (str == null || TextUtils.isEmpty(str)) {
            com.payu.crashlogger.e.M(bVar.f83613f, "", dVar);
        } else {
            com.payu.crashlogger.e.M(bVar.f83613f, str, dVar);
        }
        int i3 = this.f83536d;
        if (i3 == i2) {
            return;
        }
        int i4 = this.f83535c;
        int i5 = this.b;
        if (i2 > 3) {
            b(bVar.f83614g, i5);
            b(bVar.f83612e, i4);
            this.f83536d = i2;
            return;
        }
        if (i2 == 3 && i3 < 3) {
            a(bVar.f83614g, 0, i5);
            a(bVar.f83612e, i5, i4);
        } else if (i2 == 2) {
            if (i3 < i2) {
                a(bVar.f83612e, 0, i5);
                b(bVar.f83614g, 0);
            } else {
                a(bVar.f83612e, i4, i5);
                a(bVar.f83614g, i5, 0);
            }
        } else if (i2 == 1) {
            a(bVar.f83612e, i5, 0);
            b(bVar.f83614g, 0);
        } else if (i2 == 0) {
            b(bVar.f83614g, 0);
            b(bVar.f83612e, 0);
        }
        this.f83536d = i2;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m472getDataModel() {
        return this.f83537e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GiftingCartCrouton(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ GiftingCartCrouton(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
