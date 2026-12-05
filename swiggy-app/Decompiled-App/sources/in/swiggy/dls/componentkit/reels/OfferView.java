package in.swiggy.dls.componentkit.reels;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.dls.componentkit.databinding.k1;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u000f¨\u0006\u001a"}, d2 = {"Lin/swiggy/dls/componentkit/reels/OfferView;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/componentkit/reels/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/reels/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/reels/a;)V", "Lin/swiggy/dls/componentkit/databinding/k1;", "a", "Lin/swiggy/dls/componentkit/databinding/k1;", "getBinding", "()Lin/swiggy/dls/componentkit/databinding/k1;", CLConstants.CRED_TYPE_BINDING, "b", "Lin/swiggy/dls/componentkit/reels/a;", "getModel", "setModel", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final k1 binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public a model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, OfferView$binding$1.b);
        aVarO.getClass();
        this.binding = (k1) aVarO;
    }

    @NotNull
    public final k1 getBinding() {
        return this.binding;
    }

    public final a getModel() {
        return this.model;
    }

    public void setDataModel(@NotNull a model) {
        model.getClass();
        this.model = model;
        this.binding.b.setText(model.f81669a);
    }

    public final void setModel(a aVar) {
        this.model = aVar;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m396getDataModel() {
        return this.model;
    }
}
