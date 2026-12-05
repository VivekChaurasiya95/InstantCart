package in.swiggy.dls.im.componentkit.items;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/PassPrice;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/o0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/o0;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/o0;)V", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PassPrice extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.databinding.g f83740a;
    public o0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PassPrice(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.dls.im.componentkit.e.im_ck_pass_price, this);
        int i3 = in.swiggy.dls.im.componentkit.d.pass_price_background;
        ImageView imageView = (ImageView) com.facebook.appevents.c.u(this, i3);
        if (imageView != null) {
            i3 = in.swiggy.dls.im.componentkit.d.pass_price_label;
            if (((TextView) com.facebook.appevents.c.u(this, i3)) != null) {
                i3 = in.swiggy.dls.im.componentkit.d.pass_price_value;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                if (dlsTextView != null) {
                    this.f83740a = new in.swiggy.android.clusterwidget.databinding.g(this, imageView, dlsTextView, 12);
                    return;
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
        throw null;
    }

    public void setDataModel(@NotNull o0 model) {
        model.getClass();
        this.b = model;
        Integer num = model.f83927a;
        if (num != null) {
            in.swiggy.android.clusterwidget.databinding.g gVar = this.f83740a;
            ((ImageView) gVar.f31141c).setVisibility(0);
            ((DlsTextView) gVar.f31142d).setText(getContext().getString(in.swiggy.dls.im.componentkit.g.im_ck_pass_price_value, num));
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public o0 m476getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PassPrice(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PassPrice(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PassPrice(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
