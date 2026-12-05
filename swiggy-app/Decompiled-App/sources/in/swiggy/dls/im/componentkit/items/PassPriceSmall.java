package in.swiggy.dls.im.componentkit.items;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/PassPriceSmall;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/o0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/o0;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/o0;)V", "Lin/swiggy/dls/im/componentkit/databinding/i;", "a", "Lin/swiggy/dls/im/componentkit/databinding/i;", "getBinding", "()Lin/swiggy/dls/im/componentkit/databinding/i;", CLConstants.CRED_TYPE_BINDING, "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class PassPriceSmall extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final in.swiggy.dls.im.componentkit.databinding.i binding;
    public o0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PassPriceSmall(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.dls.im.componentkit.e.im_ck_pass_price_small, this);
        int i3 = in.swiggy.dls.im.componentkit.d.divider;
        View viewU = com.facebook.appevents.c.u(this, i3);
        if (viewU != null) {
            i3 = in.swiggy.dls.im.componentkit.d.max_saver_background;
            if (((ImageView) com.facebook.appevents.c.u(this, i3)) != null) {
                i3 = in.swiggy.dls.im.componentkit.d.max_saver_price;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                if (dlsTextView != null) {
                    i3 = in.swiggy.dls.im.componentkit.d.tag_line_top;
                    if (((TextView) com.facebook.appevents.c.u(this, i3)) != null) {
                        this.binding = new in.swiggy.dls.im.componentkit.databinding.i(this, viewU, dlsTextView);
                        return;
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
        throw null;
    }

    @NotNull
    public final in.swiggy.dls.im.componentkit.databinding.i getBinding() {
        return this.binding;
    }

    public void setDataModel(@NotNull o0 model) {
        model.getClass();
        this.b = model;
        this.binding.f83662c.setText(getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_price, model.f83927a));
        if (model.f83928c) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.0f);
            ColorMatrix colorMatrix2 = new ColorMatrix();
            colorMatrix2.setScale(1.0f, 1.0f, 1.0f, 1.0f);
            colorMatrix.postConcat(colorMatrix2);
            Paint paint = new Paint();
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            setLayerType(2, paint);
            return;
        }
        ColorMatrix colorMatrix3 = new ColorMatrix();
        colorMatrix3.setSaturation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ColorMatrix colorMatrix4 = new ColorMatrix();
        colorMatrix4.setScale(1.0f, 1.0f, 1.0f, 0.5f);
        colorMatrix3.postConcat(colorMatrix4);
        Paint paint2 = new Paint();
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
        setLayerType(2, paint2);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public o0 m477getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PassPriceSmall(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PassPriceSmall(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PassPriceSmall(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
