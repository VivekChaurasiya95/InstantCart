package in.swiggy.dls.im.componentkit.items.offerPanel;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.view.stackedimageview.StackedImagesView;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.im.componentkit.databinding.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/offerPanel/OfferPanelFullWidthItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/offerPanel/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "", "setupAdditionalInfo", "(Lin/swiggy/dls/im/componentkit/items/offerPanel/a;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/offerPanel/a;", "model", "setDataModel", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferPanelFullWidthItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f83929c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f83930a;
    public a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferPanelFullWidthItemComponent(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, OfferPanelFullWidthItemComponent$binding$1.b);
        aVarO.getClass();
        this.f83930a = (g) aVarO;
    }

    private final void setupAdditionalInfo(a data) {
        String str = data.f83937f;
        g gVar = this.f83930a;
        if (str == null || StringsKt.T(str)) {
            gVar.b.setVisibility(8);
            return;
        }
        MaterialCardView materialCardView = gVar.b;
        DlsTextView dlsTextView = gVar.f83646c;
        materialCardView.setVisibility(0);
        dlsTextView.setText(data.f83937f);
        TextColor textColor = data.f83938g;
        if (textColor != null) {
            dlsTextView.setTextColor(textColor);
        }
        Integer num = (Integer) data.f83940i.invoke(this);
        if (num != null) {
            gVar.b.setCardBackgroundColor(num.intValue());
        }
    }

    public void setDataModel(a model) {
        this.b = model;
        if (model != null) {
            in.swiggy.dls.common_component_kit.view.stackedimageview.a aVar = model.f83936e;
            g gVar = this.f83930a;
            DlsTextView dlsTextView = gVar.f83651h;
            MaterialCardView materialCardView = gVar.f83649f;
            StackedImagesView stackedImagesView = gVar.f83650g;
            DlsTextView dlsTextView2 = gVar.f83648e;
            dlsTextView.setText(model.f83933a);
            dlsTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            TextColor textColor = model.b;
            if (textColor != null) {
                dlsTextView.setTextColor(textColor);
            }
            dlsTextView2.setText(model.f83934c);
            TextColor textColor2 = model.f83935d;
            if (textColor2 != null) {
                dlsTextView2.setTextColor(textColor2);
            }
            stackedImagesView.setVisibility(!aVar.f79905a.isEmpty() ? 0 : 8);
            stackedImagesView.setDataModel(aVar);
            ConstraintLayout constraintLayout = gVar.f83647d;
            String str = model.f83941j;
            b bVar = (str == null || StringsKt.T(str)) ? null : new b(model, 0);
            constraintLayout.setOnClickListener(bVar != null ? new q(bVar, 24) : null);
            setupAdditionalInfo(model);
            if (model.f83939h) {
                return;
            }
            materialCardView.setStrokeWidth(0);
            materialCardView.setRadius(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp));
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m480getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OfferPanelFullWidthItemComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OfferPanelFullWidthItemComponent(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ OfferPanelFullWidthItemComponent(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
