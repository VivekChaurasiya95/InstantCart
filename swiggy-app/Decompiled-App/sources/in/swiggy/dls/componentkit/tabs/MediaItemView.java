package in.swiggy.dls.componentkit.tabs;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.d0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.widget.rig.compose.q0;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/dls/componentkit/tabs/MediaItemView;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/dls/componentkit/tabs/g;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/tabs/g;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/tabs/g;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaItemView extends FrameLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f82108e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.h f82109a;
    public g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppCompatImageView f82110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LottieAnimationView f82111d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(in.swiggy.dls.componentkit.i.dls_ck_media_item_view, (ViewGroup) this, false);
        addView(viewInflate);
        int i2 = in.swiggy.dls.componentkit.g.dls_image_view_stub;
        ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewInflate, i2);
        if (viewStub != null) {
            i2 = in.swiggy.dls.componentkit.g.dls_lottie_view_stub;
            ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(viewInflate, i2);
            if (viewStub2 != null) {
                i2 = in.swiggy.dls.componentkit.g.iv_place;
                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewInflate, i2);
                if (appCompatImageView != null) {
                    this.f82109a = new in.swiggy.android.dls.databinding.h((ViewGroup) viewInflate, (View) viewStub, (View) viewStub2, (View) appCompatImageView, 7);
                    return;
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        throw null;
    }

    public final void a(AppCompatImageView appCompatImageView, int i2) {
        AppCompatImageView appCompatImageView2 = this.f82110c;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(8);
        }
        AppCompatImageView appCompatImageView3 = this.f82110c;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setVisibility(8);
        }
        appCompatImageView.setVisibility(0);
        appCompatImageView.setImageDrawable(getContext().getDrawable(i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDataModel(@NotNull g model) {
        model.getClass();
        this.b = model;
        boolean z = model instanceof c;
        in.swiggy.android.dls.databinding.h hVar = this.f82109a;
        if (z) {
            a((AppCompatImageView) hVar.f44996e, ((c) model).a());
        }
        int i2 = 11;
        int i3 = 9;
        int i4 = 6;
        if (model instanceof e) {
            ((ViewStub) hVar.f44994c).setVisibility(8);
            AppCompatImageView appCompatImageView = this.f82110c;
            e eVar = (e) model;
            if (appCompatImageView != null) {
                in.swiggy.android.dls.imageloading.a aVar = eVar.b;
                aVar.b.R(aVar.f45171a.b(getMeasuredHeight(), getMeasuredWidth(), eVar.f82133a), new in.swiggy.android.notificationkit.utils.j(6, this, appCompatImageView, eVar));
            }
            ViewStub viewStub = (ViewStub) hVar.b;
            viewStub.setOnInflateListener(new in.swiggy.android.discovery.fragmentcallback.a(new q0(i3, this, eVar), i2));
            if (viewStub.getParent() != null) {
                viewStub.inflate();
                return;
            }
            return;
        }
        if (!(model instanceof f)) {
            if (!model.equals(d.f82132a)) {
                androidx.work.impl.model.p.j();
                return;
            } else {
                ((ViewStub) hVar.b).setVisibility(8);
                ((ViewStub) hVar.f44994c).setVisibility(8);
                return;
            }
        }
        ((ViewStub) hVar.b).setVisibility(8);
        LottieAnimationView lottieAnimationView = this.f82111d;
        f fVar = (f) model;
        if (lottieAnimationView != null) {
            d0 d0VarK = com.airbnb.lottie.n.k(getContext(), fVar.f82135a);
            d0VarK.b(new in.swiggy.android.commonsui.bindingadapters.k(i4, this, lottieAnimationView, fVar));
            d0VarK.a(new com.swiggy.android.dw.renderer.view.ui.view.e(i3, this, fVar));
        }
        ViewStub viewStub2 = (ViewStub) hVar.f44994c;
        viewStub2.setOnInflateListener(new in.swiggy.android.discovery.fragmentcallback.a(new q0(10, this, fVar), i2));
        if (viewStub2.getParent() != null) {
            viewStub2.inflate();
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public g m413getDataModel() {
        return this.b;
    }
}
