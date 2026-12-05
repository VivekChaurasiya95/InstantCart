package in.swiggy.dls.im.componentkit.items;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/AttributesTag;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/a;)V", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AttributesTag extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.databinding.g f83721a;
    public a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AttributesTag(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.dls.im.componentkit.e.im_ck_attributes_tag, this);
        int i3 = in.swiggy.dls.im.componentkit.d.chipTextView1;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i3);
        if (dlsTextView != null) {
            i3 = in.swiggy.dls.im.componentkit.d.chipTextView2;
            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
            if (dlsTextView2 != null) {
                this.f83721a = new in.swiggy.android.clusterwidget.databinding.g(this, dlsTextView, dlsTextView2, 9);
                return;
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
        throw null;
    }

    public void setDataModel(@NotNull a model) {
        model.getClass();
        this.b = model;
        List list = model.f83743a;
        String str = (String) CollectionsKt.W(0, list);
        TextColor textColor = model.b;
        TextStyleV2 textStyleV2 = model.f83745d;
        int i2 = model.f83744c;
        in.swiggy.android.clusterwidget.databinding.g gVar = this.f83721a;
        if (str == null || str.length() == 0) {
            ((DlsTextView) gVar.f31141c).setVisibility(8);
        } else {
            DlsTextView dlsTextView = (DlsTextView) gVar.f31141c;
            dlsTextView.setVisibility(0);
            dlsTextView.setText(str);
            dlsTextView.setTextColor(textColor);
            dlsTextView.setTextStyleV2(textStyleV2);
            a aVar = this.b;
            dlsTextView.setBackgroundResource(aVar != null ? aVar.f83746e : in.swiggy.dls.im.componentkit.c.im_ck_attributes_drawable);
            dlsTextView.setBackgroundTintList(ColorStateList.valueOf(((AttributesTag) gVar.b).getContext().getColor(i2)));
        }
        String str2 = (String) CollectionsKt.W(1, list);
        if (str2 == null || str2.length() == 0) {
            ((DlsTextView) gVar.f31142d).setVisibility(8);
            return;
        }
        DlsTextView dlsTextView2 = (DlsTextView) gVar.f31142d;
        dlsTextView2.setVisibility(0);
        dlsTextView2.setText(str2);
        dlsTextView2.setTextColor(textColor);
        dlsTextView2.setTextStyleV2(textStyleV2);
        a aVar2 = this.b;
        dlsTextView2.setBackgroundResource(aVar2 != null ? aVar2.f83746e : in.swiggy.dls.im.componentkit.c.im_ck_attributes_drawable);
        dlsTextView2.setBackgroundTintList(ColorStateList.valueOf(((AttributesTag) gVar.b).getContext().getColor(i2)));
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m473getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AttributesTag(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AttributesTag(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ AttributesTag(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
