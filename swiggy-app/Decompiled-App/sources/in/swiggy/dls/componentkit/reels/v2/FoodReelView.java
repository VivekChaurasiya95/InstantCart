package in.swiggy.dls.componentkit.reels.v2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.m;
import com.google.android.material.snackbar.g;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mvvm.viewmodels.j;
import in.swiggy.dls.componentkit.databinding.r;
import in.swiggy.dls.componentkit.e;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u000fR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R$\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0017\u00101\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\"\u00102\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b2\u00104\"\u0004\b5\u0010\u0013¨\u00066"}, d2 = {"Lin/swiggy/dls/componentkit/reels/v2/FoodReelView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/reels/v2/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/reels/v2/c;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/reels/v2/c;)V", "", "isMuted", "setMuteIcon", "(Z)V", "Lin/swiggy/dls/componentkit/databinding/r;", "a", "Lin/swiggy/dls/componentkit/databinding/r;", "getBinding", "()Lin/swiggy/dls/componentkit/databinding/r;", CLConstants.CRED_TYPE_BINDING, "b", "Lin/swiggy/dls/componentkit/reels/v2/c;", "getModel", "setModel", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "getAutoScrollHandler", "()Landroid/os/Handler;", "autoScrollHandler", "Landroidx/databinding/m;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Landroidx/databinding/m;", "getShowThumbnailPropertyChangedCallback", "()Landroidx/databinding/m;", "setShowThumbnailPropertyChangedCallback", "(Landroidx/databinding/m;)V", "showThumbnailPropertyChangedCallback", "Ljava/lang/Runnable;", "e", "Ljava/lang/Runnable;", "getAutoScrollRunnable", "()Ljava/lang/Runnable;", "autoScrollRunnable", "isVisible", "Z", "()Z", "setVisible", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FoodReelView extends ConstraintLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f81697h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final r binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public c model;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Handler autoScrollHandler;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public m showThumbnailPropertyChangedCallback;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f81701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f81702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f81703g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodReelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, FoodReelView$binding$1.b);
        aVarO.getClass();
        this.binding = (r) aVarO;
        this.autoScrollHandler = new Handler();
        this.f81701e = new g(this, 18);
        this.f81702f = new j(this, 21);
    }

    @NotNull
    public final Handler getAutoScrollHandler() {
        return this.autoScrollHandler;
    }

    @NotNull
    public final Runnable getAutoScrollRunnable() {
        return this.f81701e;
    }

    @NotNull
    public final r getBinding() {
        return this.binding;
    }

    public final c getModel() {
        return this.model;
    }

    public final m getShowThumbnailPropertyChangedCallback() {
        return this.showThumbnailPropertyChangedCallback;
    }

    public void setDataModel(@NotNull c model) {
        c cVar;
        ObservableBoolean observableBoolean;
        model.getClass();
        m mVar = this.showThumbnailPropertyChangedCallback;
        if (mVar != null && (cVar = this.model) != null && (observableBoolean = cVar.f81716l) != null) {
            observableBoolean.y3(mVar);
        }
        this.model = model;
        ObservableBoolean observableBoolean2 = model.f81716l;
        String str = model.f81715k;
        boolean z = model.f81710f;
        String str2 = model.f81708d;
        ObservableInt observableInt = model.f81717m;
        SpannableString spannableString = new SpannableString("  ".concat(model.f81706a));
        Drawable drawable = getContext().getDrawable(model.b);
        if (drawable != null) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp);
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            spannableString.setSpan(new ImageSpan(drawable, 2), 0, 1, 33);
        }
        boolean z2 = model.p;
        r rVar = this.binding;
        if (z2 || this.f81703g) {
            this.f81703g = true;
        } else {
            u.v(rVar.f80661d, new in.swiggy.dls.componentkit.bindingadapter.b(1, false, true));
            u.f(rVar.f80668k, false, true);
            this.f81703g = true;
        }
        DlsTextView dlsTextView = rVar.f80666i;
        ImageCard imageCard = rVar.q;
        AddItemButtonV2 addItemButtonV2 = rVar.b;
        DlsTextView dlsTextView2 = rVar.p;
        ImageView imageView = rVar.f80660c;
        DlsIcon dlsIcon = rVar.o;
        DlsTextView dlsTextView3 = rVar.f80670m;
        dlsTextView.setText(spannableString);
        dlsTextView2.setText(model.f81707c);
        rVar.n.setText(model.f81711g);
        rVar.f80662e.setText("• " + model.f81712h);
        dlsTextView3.setText(str2);
        dlsTextView3.setPaintFlags(16);
        dlsTextView3.setVisibility(z ? 0 : 8);
        DlsTextView dlsTextView4 = rVar.f80664g;
        if (z) {
            str2 = model.f81709e;
        }
        dlsTextView4.setText(str2);
        rVar.r.setText(str);
        rVar.f80667j.setVisibility(str.length() == 0 ? 8 : 0);
        addItemButtonV2.setDataModel(new in.swiggy.android.dls.addbutton.g(in.swiggy.android.dls.addbutton.r.f43982c, new a(model, 2), new a(model, 3), new in.swiggy.android.widget.stackedDiscovery.utils.b(13), null, 0, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_BACKGROUND_NO_STROKE, null, null, null, null, null, null, null, 260928));
        dlsIcon.setOnClickListener(new b(model, 3));
        rVar.f80665h.setOnClickListener(new b(model, 4));
        imageCard.setVisibility(observableBoolean2.b ? 0 : 8);
        in.swiggy.android.dls.imageloading.e eVar = model.f81714j;
        String str3 = eVar.f45173a;
        h hVar = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str3).height, imageCard.getLayoutParams().width, str3), imageCard.getImageView$lib_release());
        rVar.f80666i.setOnClickListener(new b(model, 5));
        dlsTextView2.setOnClickListener(new b(model, 6));
        ViewGroup.LayoutParams layoutParams = dlsIcon.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = model.n;
        dlsIcon.setLayoutParams(marginLayoutParams);
        rVar.f80661d.setVisibility(8);
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        layoutParams2.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.setMarginStart(model.o);
        imageView.setLayoutParams(marginLayoutParams2);
        imageView.setVisibility(model.f81713i ? 0 : 8);
        in.swiggy.android.composer.common.m mVar2 = new in.swiggy.android.composer.common.m(19, this, model);
        this.showThumbnailPropertyChangedCallback = mVar2;
        observableBoolean2.z(mVar2);
        j jVar = this.f81702f;
        observableInt.y3(jVar);
        observableInt.z(jVar);
        addItemButtonV2.B(observableInt.b);
    }

    public final void setModel(c cVar) {
        this.model = cVar;
    }

    public final void setMuteIcon(boolean isMuted) {
        this.binding.f80665h.setIcon(isMuted ? Icon.UNMUTE_24_DP : Icon.MUTE_24_DP);
    }

    public final void setShowThumbnailPropertyChangedCallback(m mVar) {
        this.showThumbnailPropertyChangedCallback = mVar;
    }

    public final void setVisible(boolean z) {
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m399getDataModel() {
        return this.model;
    }
}
