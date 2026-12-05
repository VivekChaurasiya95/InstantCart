package in.swiggy.dls.componentkit.reels.v2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.m;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.addbutton.g;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.viewmodels.j;
import in.swiggy.dls.componentkit.databinding.d;
import in.swiggy.dls.componentkit.e;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u000fR$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lin/swiggy/dls/componentkit/reels/v2/BytesDetailOverlayLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/reels/v2/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/reels/v2/c;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/reels/v2/c;)V", "Lin/swiggy/dls/componentkit/databinding/d;", "a", "Lin/swiggy/dls/componentkit/databinding/d;", "getBinding", "()Lin/swiggy/dls/componentkit/databinding/d;", CLConstants.CRED_TYPE_BINDING, "b", "Lin/swiggy/dls/componentkit/reels/v2/c;", "getModel", "setModel", "Landroidx/databinding/m;", "c", "Landroidx/databinding/m;", "getShowThumbnailPropertyChangedCallback", "()Landroidx/databinding/m;", "setShowThumbnailPropertyChangedCallback", "(Landroidx/databinding/m;)V", "showThumbnailPropertyChangedCallback", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BytesDetailOverlayLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f81693e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final d binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public c model;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public m showThumbnailPropertyChangedCallback;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f81696d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BytesDetailOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, BytesDetailOverlayLayout$binding$1.b);
        aVarO.getClass();
        this.binding = (d) aVarO;
        this.f81696d = new j(this, 20);
    }

    @NotNull
    public final d getBinding() {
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
        d dVar = this.binding;
        DlsTextView dlsTextView = dVar.f80408h;
        ImageCard imageCard = dVar.f80413m;
        AddItemButtonV2 addItemButtonV2 = dVar.b;
        DlsTextView dlsTextView2 = dVar.f80412l;
        DlsTextView dlsTextView3 = dVar.f80410j;
        dlsTextView.setText(spannableString);
        dlsTextView2.setText(model.f81707c);
        dVar.f80411k.setText(model.f81711g);
        dVar.f80404d.setText("• " + model.f81712h);
        dlsTextView3.setText(str2);
        dlsTextView3.setPaintFlags(16);
        dlsTextView3.setVisibility(z ? 0 : 8);
        DlsTextView dlsTextView4 = dVar.f80406f;
        if (z) {
            str2 = model.f81709e;
        }
        dlsTextView4.setText(str2);
        dVar.n.setText(str);
        dVar.f80409i.setVisibility(str.length() == 0 ? 8 : 0);
        addItemButtonV2.setDataModel(new g(u.f43985c, new a(model, 0), new a(model, 1), new in.swiggy.android.widget.stackedDiscovery.utils.b(12), null, 0, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.DEFAULT, ThemeType.GOURMET_DARK, null, null, null, null, null, null, 258880));
        dVar.f80407g.setOnClickListener(new b(model, 0));
        imageCard.setVisibility(observableBoolean2.b ? 0 : 8);
        in.swiggy.android.dls.imageloading.e eVar = model.f81714j;
        String str3 = eVar.f45173a;
        h hVar = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str3).height, imageCard.getLayoutParams().width, str3), imageCard.getImageView$lib_release());
        dVar.f80408h.setOnClickListener(new b(model, 1));
        dlsTextView2.setOnClickListener(new b(model, 2));
        dVar.f80403c.setVisibility(model.f81713i ? 0 : 8);
        in.swiggy.android.composer.common.m mVar2 = new in.swiggy.android.composer.common.m(18, this, model);
        this.showThumbnailPropertyChangedCallback = mVar2;
        observableBoolean2.z(mVar2);
        j jVar = this.f81696d;
        observableInt.y3(jVar);
        observableInt.z(jVar);
        addItemButtonV2.B(observableInt.b);
    }

    public final void setModel(c cVar) {
        this.model = cVar;
    }

    public final void setShowThumbnailPropertyChangedCallback(m mVar) {
        this.showThumbnailPropertyChangedCallback = mVar;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m398getDataModel() {
        return this.model;
    }
}
