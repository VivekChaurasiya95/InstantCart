package in.swiggy.android.referral.xml.views;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.h;
import app.rive.runtime.kotlin.RiveAnimationView;
import coil.request.i;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.composer.feature.referral.data.h0;
import in.swiggy.android.composer.feature.referral.data.m0;
import in.swiggy.android.referral.databinding.g;
import in.swiggy.android.referral.f;
import in.swiggy.android.referral.xml.models.c;
import in.swiggy.android.rive.o;
import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class ReferralMediaRiveView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u1 f62701a;
    public final RiveAnimationView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f62702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m0 f62703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f62704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f62705f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralMediaRiveView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        g gVar = (g) h.d(LayoutInflater.from(context), f.layout_referral_media_rive_content, this, true, null);
        this.f62705f = gVar;
        if (this.b != null) {
            return;
        }
        try {
            Context context2 = getContext();
            context2.getClass();
            RiveAnimationView riveAnimationView = new RiveAnimationView(context2, null, 2, null);
            riveAnimationView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            riveAnimationView.setVisibility(8);
            gVar.w.addView(riveAnimationView);
            this.b = riveAnimationView;
        } catch (Throwable th) {
            w.l("ReferralRiveView", new Exception("RiveAnimationView failed to initialize", th));
        }
    }

    public final void a() {
        u1 u1Var = this.f62701a;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f62701a = null;
        g gVar = this.f62705f;
        ImageView imageView = gVar.x;
        imageView.getClass();
        coil.util.h.c(imageView).a();
        gVar.x.setOnClickListener(null);
        RiveAnimationView riveAnimationView = this.b;
        if (riveAnimationView != null) {
            a aVar = this.f62702c;
            if (aVar != null) {
                riveAnimationView.removeEventListener(aVar);
            }
            o.g(riveAnimationView);
            riveAnimationView.setVisibility(8);
        }
        this.f62702c = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c cVar = this.f62704e;
        if (cVar != null) {
            h0 h0Var = cVar.f62688a;
            Function1 function1 = cVar.b;
            d0 d0Var = cVar.f62689c;
            a();
            DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
            MediaReferralData mediaReferralData = h0Var.b;
            int aspectRatio = (int) (displayMetrics.widthPixels * (mediaReferralData.getConfig().getAspectRatio() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? mediaReferralData.getConfig().getAspectRatio() : 0.5f));
            g gVar = this.f62705f;
            FrameLayout frameLayout = gVar.w;
            ImageView imageView = gVar.x;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.height = aspectRatio;
            frameLayout.setLayoutParams(layoutParams);
            imageView.setOnClickListener(new com.google.android.exoplayer2.ui.m0(3, this, h0Var, function1));
            String strM = in.swiggy.android.commons.utils.imageutil.g.m(displayMetrics.widthPixels, aspectRatio, 480, null, mediaReferralData.getThumbnail(), false, true, false, false);
            coil.g gVarA = coil.a.a(imageView.getContext());
            i iVar = new i(imageView.getContext());
            iVar.f13340c = strM;
            iVar.f13341d = new coil.target.a(imageView);
            iVar.h();
            iVar.f13342e = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(h0Var, h0Var, false, 20);
            gVarA.b(iVar.b());
            this.f62701a = n.w(d0Var, null, null, new ReferralMediaRiveView$bind$2(h0Var, this, null, function1), 3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        a();
        super.onDetachedFromWindow();
    }

    public final void setDataModel(c cVar) {
        this.f62704e = cVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralMediaRiveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralMediaRiveView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ReferralMediaRiveView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
