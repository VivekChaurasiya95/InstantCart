package in.swiggy.android.widget.instamart.item.component.reels;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.widget_instamart_item.databinding.c0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0013J\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/reels/VideoReelItemComponent;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/android/widget/instamart/item/component/reels/g;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/widget/instamart/item/component/reels/g;", "model", "", "setDataModel", "(Lin/swiggy/android/widget/instamart/item/component/reels/g;)V", "", "show", "setShowThumbnail", "(Z)V", "setShowPlayIcon", "Lin/swiggy/android/dls/imageloading/e;", "imageData", "setThumbnailImageData", "(Lin/swiggy/android/dls/imageloading/e;)V", "suppress", "setSuppressThumbnailHideCrossfade", "", "colorArgb", "setBorderColorArgb", "(I)V", "Lin/swiggy/android/widget/instamart/item/component/reels/a;", "helper", "setVideoPlayerHelper", "(Lin/swiggy/android/widget/instamart/item/component/reels/a;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VideoReelItemComponent extends FrameLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AccelerateDecelerateInterpolator f74019i = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f74020a;
    public g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f74021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f74022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.dls.imageloading.d f74023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f74024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f74025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImReelsPlayerView f74026h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoReelItemComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, VideoReelItemComponent$binding$1.b);
        aVarO.getClass();
        c0 c0Var = (c0) aVarO;
        this.f74020a = c0Var;
        float dimension = getResources().getDimension(h.corner_radius_x_small);
        FrameLayout frameLayout = c0Var.f79040c;
        frameLayout.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(dimension, 12));
        frameLayout.setClipToOutline(true);
        this.f74025g = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setShowThumbnail$lambda$0$0(VideoReelItemComponent videoReelItemComponent) {
        if (Intrinsics.e(videoReelItemComponent.f74021c, Boolean.FALSE)) {
            videoReelItemComponent.f74020a.f79042e.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setShowThumbnail$lambda$1$0(VideoReelItemComponent videoReelItemComponent) {
        if (Intrinsics.e(videoReelItemComponent.f74021c, Boolean.FALSE)) {
            videoReelItemComponent.f74020a.b.setVisibility(8);
        }
    }

    public final void c(in.swiggy.android.dls.imageloading.e eVar) {
        c0 c0Var = this.f74020a;
        if (eVar != null) {
            in.swiggy.android.dls.imageloading.d dVar = new in.swiggy.android.dls.imageloading.d(eVar.b, eVar.f45174c);
            this.f74023e = dVar;
            com.payu.crashlogger.e.M(c0Var.f79042e, eVar.f45173a, dVar);
        } else {
            in.swiggy.android.dls.imageloading.d dVar2 = this.f74023e;
            if (dVar2 != null) {
                com.payu.crashlogger.e.M(c0Var.f79042e, "", dVar2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImReelsPlayerView imReelsPlayerView = this.f74026h;
        if (imReelsPlayerView != null) {
            imReelsPlayerView.setPlayer(null);
        }
    }

    public final void setBorderColorArgb(int colorArgb) {
        this.f74020a.f79041d.setStrokeColor(colorArgb);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    public void setDataModel(@NotNull g model) {
        model.getClass();
        int i2 = model.f74047h;
        int i3 = model.f74046g;
        g gVar = this.b;
        this.b = model;
        if (gVar == null || !gVar.f74044e.equals(model.f74044e)) {
            this.f74021c = null;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(i3, i2);
        }
        int i4 = layoutParams.width;
        in.swiggy.android.dls.imageloading.e eVar = model.f74041a;
        int i5 = model.f74043d;
        if (i4 != i3 || layoutParams.height != i2 || getLayoutParams() == null) {
            layoutParams.width = i3;
            layoutParams.height = i2;
            setLayoutParams(layoutParams);
        }
        if (gVar == null || gVar.f74043d != i5) {
            setBorderColorArgb(i5);
        }
        if (gVar == null) {
            c(eVar);
        } else {
            in.swiggy.android.dls.imageloading.e eVar2 = gVar.f74041a;
            if (!Intrinsics.e(eVar2 != null ? eVar2.f45173a : null, eVar != null ? eVar.f45173a : null) || gVar.f74046g != i3 || gVar.f74047h != i2) {
                c(eVar);
            }
        }
        setShowPlayIcon(model.f74042c);
        setShowThumbnail(model.b);
        if (gVar == null || gVar.f74048i != model.f74048i) {
            setOnClickListener(new in.swiggy.android.track.v4.fragment.a(model, 17));
            setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press));
        }
        if (this.f74024f) {
            return;
        }
        this.f74024f = true;
        Function1 function1 = model.f74050k;
        if (function1 != null) {
            Context context = getContext();
            context.getClass();
            function1.invoke(context);
        }
    }

    public final void setShowPlayIcon(boolean show) {
        this.f74025g = show;
        c0 c0Var = this.f74020a;
        ImageView imageView = c0Var.b;
        ImageView imageView2 = c0Var.b;
        imageView.animate().cancel();
        if (!show) {
            imageView2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            imageView2.setVisibility(8);
        } else if (Intrinsics.e(this.f74021c, Boolean.TRUE) || this.f74021c == null) {
            imageView2.setAlpha(1.0f);
            imageView2.setVisibility(0);
        } else {
            imageView2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            imageView2.setVisibility(8);
        }
    }

    public final void setShowThumbnail(boolean show) {
        if (Intrinsics.e(this.f74021c, Boolean.valueOf(show))) {
            return;
        }
        final int i2 = 1;
        final int i3 = 0;
        boolean z = this.f74021c == null;
        this.f74021c = Boolean.valueOf(show);
        boolean z2 = !show && this.f74022d;
        c0 c0Var = this.f74020a;
        ImageCard imageCard = c0Var.f79042e;
        ImageCard imageCard2 = c0Var.f79042e;
        ImageView imageView = c0Var.b;
        imageCard.animate().cancel();
        imageView.animate().cancel();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z || !isAttachedToWindow() || z2) {
            if (show) {
                imageCard2.setVisibility(0);
                imageCard2.setAlpha(1.0f);
                if (this.f74025g) {
                    imageView.setVisibility(0);
                    imageView.setAlpha(1.0f);
                } else {
                    imageView.setVisibility(8);
                    imageView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
            } else {
                imageCard2.setVisibility(8);
                imageView.setVisibility(8);
                imageCard2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                imageView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            if (show) {
                return;
            }
            this.f74022d = false;
            return;
        }
        if (show) {
            f2 = 1.0f;
        }
        imageCard2.setVisibility(0);
        if (this.f74025g) {
            imageView.setVisibility(0);
        }
        ViewPropertyAnimator duration = imageCard2.animate().alpha(f2).setDuration(350L);
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = f74019i;
        ViewPropertyAnimator viewPropertyAnimatorWithLayer = duration.setInterpolator(accelerateDecelerateInterpolator).withLayer();
        if (!show) {
            viewPropertyAnimatorWithLayer.withEndAction(new Runnable(this) { // from class: in.swiggy.android.widget.instamart.item.component.reels.f
                public final /* synthetic */ VideoReelItemComponent b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i3;
                    VideoReelItemComponent videoReelItemComponent = this.b;
                    switch (i4) {
                        case 0:
                            VideoReelItemComponent.setShowThumbnail$lambda$0$0(videoReelItemComponent);
                            break;
                        default:
                            VideoReelItemComponent.setShowThumbnail$lambda$1$0(videoReelItemComponent);
                            break;
                    }
                }
            });
        }
        viewPropertyAnimatorWithLayer.start();
        if (this.f74025g) {
            ViewPropertyAnimator viewPropertyAnimatorWithLayer2 = imageView.animate().alpha(f2).setDuration(350L).setInterpolator(accelerateDecelerateInterpolator).withLayer();
            if (!show) {
                viewPropertyAnimatorWithLayer2.withEndAction(new Runnable(this) { // from class: in.swiggy.android.widget.instamart.item.component.reels.f
                    public final /* synthetic */ VideoReelItemComponent b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i2;
                        VideoReelItemComponent videoReelItemComponent = this.b;
                        switch (i4) {
                            case 0:
                                VideoReelItemComponent.setShowThumbnail$lambda$0$0(videoReelItemComponent);
                                break;
                            default:
                                VideoReelItemComponent.setShowThumbnail$lambda$1$0(videoReelItemComponent);
                                break;
                        }
                    }
                });
            }
            viewPropertyAnimatorWithLayer2.start();
        }
    }

    public final void setSuppressThumbnailHideCrossfade(boolean suppress) {
        this.f74022d = suppress;
    }

    public final void setThumbnailImageData(in.swiggy.android.dls.imageloading.e imageData) {
        c(imageData);
    }

    public final void setVideoPlayerHelper(a helper) {
        Object failure;
        if (helper == null) {
            ImReelsPlayerView imReelsPlayerView = this.f74026h;
            if (imReelsPlayerView != null) {
                imReelsPlayerView.setPlayer(null);
            }
            setShowThumbnail(true);
            return;
        }
        g gVar = this.b;
        if (gVar == null) {
            ImReelsPlayerView imReelsPlayerView2 = this.f74026h;
            if (imReelsPlayerView2 != null) {
                imReelsPlayerView2.setPlayer(null);
                return;
            }
            return;
        }
        Function0 function0 = gVar.f74051l;
        String str = gVar.f74045f;
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String str2 = string;
        boolean zT = StringsKt.T(str2);
        ImReelsPlayerView imReelsPlayerView3 = this.f74026h;
        if (zT) {
            if (imReelsPlayerView3 != null) {
                imReelsPlayerView3.setPlayer(null);
            }
            setShowThumbnail(true);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        c0 c0Var = this.f74020a;
        if (imReelsPlayerView3 == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(in.swiggy.android.widget_instamart_item.f.im_reels_player_view, (ViewGroup) c0Var.f79040c, false);
            viewInflate.getClass();
            imReelsPlayerView3 = (ImReelsPlayerView) viewInflate;
            c0Var.f79040c.addView(imReelsPlayerView3);
            this.f74026h = imReelsPlayerView3;
        }
        ImReelsPlayerView imReelsPlayerView4 = imReelsPlayerView3;
        int i2 = gVar.f74046g;
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : imReelsPlayerView4.getWidth();
        int i3 = gVar.f74047h;
        Integer numValueOf2 = Integer.valueOf(i3);
        if (i3 <= 0) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : imReelsPlayerView4.getHeight();
        Context context = imReelsPlayerView4.getContext();
        context.getClass();
        String strS = in.swiggy.android.commons.utils.imageutil.g.s(str2, context, iIntValue2, iIntValue, false, BusinessLine.Instamart, false, 80);
        try {
            k kVar = Result.b;
            helper.a(imReelsPlayerView4, strS, gVar.f74044e, iIntValue, iIntValue2);
            helper.f74027a.v(true);
            Function1 function1 = gVar.f74049j;
            if (function1 != null) {
                c0Var.f79040c.postOnAnimation(new in.swiggy.android.splashrevamped.helper.e(10, function1, imReelsPlayerView4));
                failure = Unit.f87273a;
            } else {
                failure = null;
            }
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            ImReelsPlayerView imReelsPlayerView5 = this.f74026h;
            if (imReelsPlayerView5 != null) {
                imReelsPlayerView5.setPlayer(null);
            }
            setShowThumbnail(true);
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public g m339getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoReelItemComponent(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ VideoReelItemComponent(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
