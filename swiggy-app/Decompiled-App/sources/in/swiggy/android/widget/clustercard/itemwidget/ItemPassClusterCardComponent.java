package in.swiggy.android.widget.clustercard.itemwidget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class ItemPassClusterCardComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f69316e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.clustercard.databinding.d f69317a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f69318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f69319d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemPassClusterCardComponent(Context context, AttributeSet attributeSet) {
        View viewU;
        super(context, attributeSet);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.android.widget.clustercard.y.view_item_pass_cluster_card, this);
        int i2 = in.swiggy.android.widget.clustercard.x.add_to_cart;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(this, i2);
        if (addItemButtonV2 != null) {
            i2 = in.swiggy.android.widget.clustercard.x.image_card;
            ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(this, i2);
            if (imageCard != null) {
                i2 = in.swiggy.android.widget.clustercard.x.ivPriceLockHeader;
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(this, i2);
                if (dLSLottieAnimationView != null) {
                    i2 = in.swiggy.android.widget.clustercard.x.pass_price_text;
                    if (((DlsTextView) com.facebook.appevents.c.u(this, i2)) != null) {
                        i2 = in.swiggy.android.widget.clustercard.x.progress_bar_background;
                        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                        if (constraintLayout != null && (viewU = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget.clustercard.x.progress_bar_fill))) != null) {
                            i2 = in.swiggy.android.widget.clustercard.x.tv_item_qty;
                            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                            if (dlsTextView != null) {
                                i2 = in.swiggy.android.widget.clustercard.x.tv_item_title;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                if (dlsTextView2 != null) {
                                    i2 = in.swiggy.android.widget.clustercard.x.tv_mrp;
                                    DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
                                    if (dlsStrikethroughTextView != null) {
                                        i2 = in.swiggy.android.widget.clustercard.x.tv_offer_price;
                                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                        if (dlsTextView3 != null) {
                                            i2 = in.swiggy.android.widget.clustercard.x.tv_usage_count;
                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                            if (dlsTextView4 != null) {
                                                i2 = in.swiggy.android.widget.clustercard.x.tv_used_label;
                                                DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                if (dlsTextView5 != null) {
                                                    this.f69317a = new in.swiggy.android.widget.clustercard.databinding.d(this, addItemButtonV2, imageCard, dLSLottieAnimationView, constraintLayout, viewU, dlsTextView, dlsTextView2, dlsStrikethroughTextView, dlsTextView3, dlsTextView4, dlsTextView5);
                                                    this.b = LazyKt.lazy(new a(context, 0));
                                                    this.f69318c = -1;
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    private final DLSLottieAnimationView getHeaderLottie() {
        return (DLSLottieAnimationView) this.f69317a.f69292j;
    }

    private final in.swiggy.android.dls.imageloading.g getImageLoader() {
        return (in.swiggy.android.dls.imageloading.g) this.b.getF87262a();
    }

    private final void setProgress(in.swiggy.android.instamart_widgets_kit.userpasswidget.a aVar) {
        Drawable drawableMutate;
        int i2 = ((in.swiggy.android.instamart_widgets.userpasswidget.f) aVar).T.b;
        in.swiggy.android.instamart_widgets.userpasswidget.f fVar = (in.swiggy.android.instamart_widgets.userpasswidget.f) aVar;
        float f2 = i2 > 0 ? fVar.S.b / i2 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        in.swiggy.android.widget.clustercard.databinding.d dVar = this.f69317a;
        View view = dVar.f69294l;
        ConstraintLayout constraintLayout = (ConstraintLayout) dVar.f69293k;
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null && (drawableMutate = gradientDrawable.mutate()) != null) {
            ((GradientDrawable) drawableMutate).setColor(fVar.C);
        }
        int i3 = constraintLayout.getLayoutParams().width;
        if (i3 > 0) {
            l(f2, i3);
        } else {
            constraintLayout.post(new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.c(this, f2, 2));
        }
    }

    public final void l(float f2, int i2) {
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fC = kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        in.swiggy.android.widget.clustercard.databinding.d dVar = this.f69317a;
        View view = dVar.f69294l;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) (i2 * fC);
        view.setLayoutParams(layoutParams);
        ConstraintLayout constraintLayout = (ConstraintLayout) dVar.f69293k;
        float height = ((constraintLayout.getHeight() - constraintLayout.getPaddingTop()) - constraintLayout.getPaddingBottom()) / 2.0f;
        if (fC >= 1.0f) {
            f3 = height;
        }
        Drawable background = dVar.f69294l.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadii(new float[]{height, height, f3, f3, f3, f3, height, height});
        }
    }

    public final void m(in.swiggy.android.instamart_widgets_kit.userpasswidget.a aVar) {
        aVar.getClass();
        in.swiggy.android.instamart_widgets.userpasswidget.f fVar = (in.swiggy.android.instamart_widgets.userpasswidget.f) aVar;
        setBackgroundColor(fVar.z);
        int i2 = fVar.f54943k;
        if (i2 > 0) {
            int i3 = fVar.K;
            int i4 = fVar.L;
            int i5 = fVar.J;
            if (i2 != this.f69318c) {
                this.f69318c = i2;
                androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
                qVar.g(this);
                qVar.j(in.swiggy.android.widget.clustercard.x.ivPriceLockHeader, fVar.I);
                qVar.w(in.swiggy.android.widget.clustercard.x.image_card, 3, i5);
                qVar.w(in.swiggy.android.widget.clustercard.x.tv_item_title, 3, i4);
                qVar.w(in.swiggy.android.widget.clustercard.x.tv_item_qty, 3, i5);
                qVar.w(in.swiggy.android.widget.clustercard.x.tv_offer_price, 3, i3);
                qVar.w(in.swiggy.android.widget.clustercard.x.progress_bar_background, 3, i4);
                qVar.w(in.swiggy.android.widget.clustercard.x.progress_bar_background, 4, i3);
                qVar.b(this);
            }
        }
        String str = (String) ((ObservableField) fVar.N.getF87262a()).e();
        Map map = (Map) ((ObservableField) fVar.P.getF87262a()).e();
        if (str != null && str.length() != 0 && !str.equals(this.f69319d)) {
            this.f69319d = str;
            DLSLottieAnimationView headerLottie = getHeaderLottie();
            ConcurrentHashMap concurrentHashMap = in.swiggy.android.commonsui.utils.v.f32681a;
            in.swiggy.android.commonsui.utils.v.e(headerLottie, str, -1, 1, null, false, "pass_cluster_header", true, null, null);
            if (map != null) {
                if (map.isEmpty()) {
                    map = null;
                }
                if (map != null) {
                    in.swiggy.android.commonsui.bindingadapters.u.x(headerLottie, map);
                }
            }
        }
        in.swiggy.android.widget.clustercard.databinding.d dVar = this.f69317a;
        ImageCard imageCard = (ImageCard) dVar.f69291i;
        DlsTextView dlsTextView = dVar.f69287e;
        imageCard.setBackgroundColor(fVar.A);
        String str2 = fVar.T3().f52138a;
        in.swiggy.android.dls.imageloading.h hVar = fVar.T3().b;
        ImageCard imageCard2 = (ImageCard) dVar.f69291i;
        in.swiggy.android.dls.imageloading.g imageLoader = getImageLoader();
        hVar.getClass();
        imageLoader.getClass();
        o6.w(imageCard2, imageLoader, hVar.b(imageCard2.getLayoutParams().height, imageCard2.getLayoutParams().width, str2), imageCard2.getImageView$lib_release());
        dVar.f69286d.setText(fVar.T3().f52139c);
        dVar.f69285c.setText(fVar.T3().f52140d);
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) dVar.f69295m;
        dlsTextView.setText((CharSequence) fVar.V.b);
        Integer num = fVar.D;
        if (num != null) {
            dlsTextView.setTextColor(num.intValue());
        }
        dlsStrikethroughTextView.setText((CharSequence) fVar.W.b);
        dlsStrikethroughTextView.setVisibility(fVar.T3().f52141e ? 0 : 8);
        dVar.f69289g.setText(fVar.f54936d.i());
        dVar.f69288f.setText((CharSequence) fVar.U.b);
        setProgress(aVar);
        ((ItemPassClusterCardComponent) dVar.f69290h).setOnClickListener(new h(aVar, 1));
        dVar.b.setDataModel(fVar.T3().f52143g);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        DLSLottieAnimationView headerLottie = getHeaderLottie();
        if (headerLottie.getComposition() == null || headerLottie.f13953e.l()) {
            return;
        }
        headerLottie.m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getHeaderLottie().i();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ItemPassClusterCardComponent(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ ItemPassClusterCardComponent(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
