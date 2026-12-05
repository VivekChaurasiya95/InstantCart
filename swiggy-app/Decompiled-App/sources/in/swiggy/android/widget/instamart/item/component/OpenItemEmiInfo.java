package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/OpenItemEmiInfo;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/k;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/k;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/k;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OpenItemEmiInfo extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f73832c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.h f73833a;
    public in.swiggy.dls.im.componentkit.items.k b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemEmiInfo(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.android.widget_instamart_item.f.im_ck_item_emi_info, this);
        int i3 = in.swiggy.android.widget_instamart_item.e.emi_sub_text;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i3);
        if (dlsTextView != null) {
            i3 = in.swiggy.android.widget_instamart_item.e.emi_text;
            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
            if (dlsTextView2 != null) {
                i3 = in.swiggy.android.widget_instamart_item.e.emi_text_underline;
                ImageView imageView = (ImageView) com.facebook.appevents.c.u(this, i3);
                if (imageView != null) {
                    this.f73833a = new in.swiggy.android.dls.databinding.h((ViewGroup) this, (View) dlsTextView, (View) dlsTextView2, (View) imageView, 1);
                    return;
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
        throw null;
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.k model) {
        model.getClass();
        this.b = model;
        in.swiggy.android.dls.databinding.h hVar = this.f73833a;
        in.swiggy.android.instamart.utils.b.h((DlsTextView) hVar.f44994c, model.f83866a, model.f83867c, model.b);
        boolean z = model.f83868d;
        ImageView imageView = (ImageView) hVar.f44996e;
        if (z) {
            imageView.setVisibility(0);
            Integer num = (Integer) model.f83869e.invoke(this);
            if (num != null) {
                imageView.setColorFilter(num.intValue());
            }
        } else {
            imageView.setVisibility(8);
        }
        in.swiggy.android.instamart.utils.b.h((DlsTextView) hVar.b, model.f83870f, model.f83872h, model.f83871g);
        DlsTextView dlsTextView = (DlsTextView) hVar.f44994c;
        String str = model.f83873i;
        in.swiggy.android.widget.faq.compose.a aVar = (str == null || StringsKt.T(str)) ? null : new in.swiggy.android.widget.faq.compose.a(model, 18);
        dlsTextView.setOnClickListener(aVar != null ? new in.swiggy.android.track.v4.fragment.a(aVar, 9) : null);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.k m330getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenItemEmiInfo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenItemEmiInfo(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ OpenItemEmiInfo(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
