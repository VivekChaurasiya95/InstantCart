package in.swiggy.dls.im.componentkit.items.offerPanel;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.shape.e;
import com.google.android.material.shape.l;
import com.google.android.material.shape.o;
import com.google.gson.internal.c;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.view.stackedimageview.StackedImagesView;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.im.componentkit.databinding.h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/offerPanel/OfferPanelItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/offerPanel/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "", "setupAdditionalInfo", "(Lin/swiggy/dls/im/componentkit/items/offerPanel/a;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/offerPanel/a;", "model", "setDataModel", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferPanelItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f83931c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f83932a;
    public a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferPanelItemComponent(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, OfferPanelItemComponent$binding$1.b);
        aVarO.getClass();
        this.f83932a = (h) aVarO;
    }

    private final void setupAdditionalInfo(a data) {
        String str = data.f83937f;
        h hVar = this.f83932a;
        if (str == null || StringsKt.T(str)) {
            hVar.b.setVisibility(8);
            return;
        }
        MaterialCardView materialCardView = hVar.b;
        DlsTextView dlsTextView = hVar.f83653c;
        MaterialCardView materialCardView2 = hVar.b;
        materialCardView.setVisibility(0);
        float dimension = getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
        l lVar = new l();
        l lVar2 = new l();
        l lVar3 = new l();
        l lVar4 = new l();
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        e eVar = new e(0);
        e eVar2 = new e(0);
        e eVar3 = new e(0);
        e eVar4 = new e(0);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(dimension);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(dimension);
        o oVar = new o();
        oVar.f22339a = lVar;
        oVar.b = lVar2;
        oVar.f22340c = lVar3;
        oVar.f22341d = lVar4;
        oVar.f22342e = aVar;
        oVar.f22343f = aVar2;
        oVar.f22344g = aVar4;
        oVar.f22345h = aVar3;
        oVar.f22346i = eVar;
        oVar.f22347j = eVar2;
        oVar.f22348k = eVar3;
        oVar.f22349l = eVar4;
        materialCardView2.setShapeAppearanceModel(oVar);
        dlsTextView.setText(data.f83937f);
        TextColor textColor = data.f83938g;
        if (textColor != null) {
            dlsTextView.setTextColor(textColor);
        }
        Integer num = (Integer) data.f83940i.invoke(this);
        if (num != null) {
            materialCardView2.setCardBackgroundColor(num.intValue());
        }
    }

    public void setDataModel(a model) {
        this.b = model;
        if (model != null) {
            in.swiggy.dls.common_component_kit.view.stackedimageview.a aVar = model.f83936e;
            h hVar = this.f83932a;
            DlsTextView dlsTextView = hVar.f83660j;
            StackedImagesView stackedImagesView = hVar.f83659i;
            DlsTextView dlsTextView2 = hVar.f83657g;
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
            ConstraintLayout constraintLayout = hVar.f83656f;
            String str = model.f83941j;
            b bVar = (str == null || StringsKt.T(str)) ? null : new b(model, 1);
            constraintLayout.setOnClickListener(bVar != null ? new q(bVar, 25) : null);
            setupAdditionalInfo(model);
            if (model.f83939h) {
                return;
            }
            MaterialCardView materialCardView = hVar.f83658h;
            DlsTextView dlsTextView3 = hVar.f83653c;
            ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
            if (layoutParams == null) {
                c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams.width = (getContext().getResources().getDisplayMetrics().widthPixels / 2) - getContext().getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_20dp);
            materialCardView.setLayoutParams(layoutParams);
            MaterialCardView materialCardView2 = hVar.b;
            ViewGroup.LayoutParams layoutParams2 = materialCardView2.getLayoutParams();
            if (layoutParams2 == null) {
                c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.topMargin = 0;
            materialCardView2.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams3 = dlsTextView3.getLayoutParams();
            if (layoutParams3 == null) {
                c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams2.setMarginStart(getContext().getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
            dlsTextView3.setLayoutParams(marginLayoutParams2);
            ViewParent parent = dlsTextView3.getParent();
            parent.getClass();
            ConstraintLayout constraintLayout2 = (ConstraintLayout) parent;
            androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
            qVar.g(constraintLayout2);
            qVar.e(dlsTextView3.getId(), 7);
            qVar.b(constraintLayout2);
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
            if (dlsTextView3.getVisibility() == 0) {
                hVar.f83654d.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize / 3);
            }
            materialCardView.setRadius(getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp));
            ConstraintLayout constraintLayout3 = hVar.f83655e;
            constraintLayout3.setPadding(constraintLayout3.getPaddingLeft(), 0, constraintLayout3.getPaddingRight(), dimensionPixelSize);
            materialCardView.setStrokeWidth(0);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m481getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OfferPanelItemComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OfferPanelItemComponent(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ OfferPanelItemComponent(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
