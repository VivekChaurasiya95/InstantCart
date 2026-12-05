package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/SlaTag;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/y0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/y0;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/y0;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SlaTag extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.h f73855a;
    public in.swiggy.dls.im.componentkit.items.y0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlaTag(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.android.widget_instamart_item.f.im_ck_sla_tag, this);
        int i3 = in.swiggy.android.widget_instamart_item.e.sla_background;
        ImageView imageView = (ImageView) com.facebook.appevents.c.u(this, i3);
        if (imageView != null) {
            i3 = in.swiggy.android.widget_instamart_item.e.sla_icon;
            ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(this, i3);
            if (imageCard != null) {
                i3 = in.swiggy.android.widget_instamart_item.e.sla_text;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                if (dlsTextView != null) {
                    this.f73855a = new in.swiggy.android.dls.databinding.h((ViewGroup) this, (View) imageView, (View) imageCard, dlsTextView, 4);
                    return;
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
        throw null;
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.y0 model) {
        model.getClass();
        this.b = model;
        in.swiggy.android.dls.databinding.h hVar = this.f73855a;
        ImageView imageView = (ImageView) hVar.f44996e;
        DlsTextView dlsTextView = (DlsTextView) hVar.b;
        Resources resources = getResources();
        String str = model.f84200a;
        int i2 = str.length() > 7 ? in.swiggy.android.widget_instamart_item.d.im_ck_sla_tag_background_long : in.swiggy.android.widget_instamart_item.d.im_ck_sla_tag_background;
        Resources.Theme theme = getContext().getTheme();
        ThreadLocal threadLocal = androidx.core.content.res.m.f9736a;
        imageView.setImageDrawable(resources.getDrawable(i2, theme));
        ((ImageView) hVar.f44996e).setColorFilter(model.f84201c, PorterDuff.Mode.SRC_IN);
        TextStyleV2 textStyleV2 = model.f84203e;
        TextColor textColor = model.b;
        if (str != null && str.length() != 0 && textStyleV2 != null) {
            if (dlsTextView.getVisibility() != 0) {
                dlsTextView.setVisibility(0);
            }
            CharSequence text = dlsTextView.getText();
            if (!Intrinsics.e(text != null ? text.toString() : null, str)) {
                dlsTextView.setText(str);
            }
            dlsTextView.setTextStyleV2(textStyleV2);
            if (textColor != null) {
                dlsTextView.setTextColor(textColor);
            }
        } else if (dlsTextView.getVisibility() == 0) {
            dlsTextView.setVisibility(8);
        }
        in.swiggy.android.dls.imageloading.e eVar = model.f84202d;
        String str2 = eVar.f45173a;
        ImageCard imageCard = (ImageCard) hVar.f44994c;
        if (str2.length() == 0) {
            dlsTextView.setPadding(imageCard.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_4dp), dlsTextView.getPaddingTop(), dlsTextView.getPaddingRight(), dlsTextView.getPaddingBottom());
            imageCard.setVisibility(8);
            return;
        }
        dlsTextView.setPadding(0, dlsTextView.getPaddingTop(), dlsTextView.getPaddingRight(), dlsTextView.getPaddingBottom());
        in.swiggy.android.dls.imageloading.h hVar2 = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        hVar2.getClass();
        gVar.getClass();
        gVar.a(hVar2.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str2), imageCard.getImageView$lib_release(), new com.google.android.gms.dynamic.d(imageCard, 22));
        imageCard.setVisibility(0);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.y0 m334getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SlaTag(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SlaTag(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SlaTag(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
