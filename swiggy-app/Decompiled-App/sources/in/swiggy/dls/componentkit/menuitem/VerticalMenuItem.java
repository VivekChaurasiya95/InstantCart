package in.swiggy.dls.componentkit.menuitem;

import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.dls.componentkit.databinding.v2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u0019\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/VerticalMenuItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/k0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;", "dietaryClassification", "", "setDietaryIcon", "(Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;)V", "", EntityTileTextContainer.TITLE, "setTitle", "(Ljava/lang/String;)V", "setMarker", "Landroid/text/Spanned;", "price", "setPrice", "(Landroid/text/Spanned;)V", "setStruckThroughPrice", "offerTag", "setOfferTag", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/k0;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/k0;)V", "", "quantity", "setQuantity", "(I)V", "getCardContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "cardContainer", "Lin/swiggy/android/dls/addbutton/AddItemButton;", "getAddButton", "()Lin/swiggy/android/dls/addbutton/AddItemButton;", "addButton", "Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "getUnavailableButton", "()Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "unavailableButton", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VerticalMenuItem extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k0 f81006a;
    public final v2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalMenuItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarP = androidx.work.impl.utils.a.p(this, VerticalMenuItem$binding$1.b);
        aVarP.getClass();
        this.b = (v2) aVarP;
    }

    private final AddItemButton getAddButton() {
        return this.b.f80755e;
    }

    private final ConstraintLayout getCardContainer() {
        return this.b.b;
    }

    private final UnavailableItemButton getUnavailableButton() {
        return this.b.f80763m;
    }

    private final void setDietaryIcon(DietaryClassification dietaryClassification) {
        this.b.f80754d.setImageResource(dietaryClassification.getSmallIcon());
    }

    private final void setMarker(String title) {
        v2 v2Var = this.b;
        v2Var.f80760j.setText(title);
        v2Var.f80760j.setVisibility(title != null ? 0 : 8);
    }

    private final void setOfferTag(String offerTag) {
        v2 v2Var = this.b;
        AppCompatImageView appCompatImageView = v2Var.f80753c;
        DlsTextView dlsTextView = v2Var.f80758h;
        int i2 = 8;
        appCompatImageView.setVisibility((offerTag == null || offerTag.length() == 0) ? 8 : 0);
        if (offerTag != null && offerTag.length() != 0) {
            i2 = 0;
        }
        dlsTextView.setVisibility(i2);
        dlsTextView.setText(offerTag);
    }

    private final void setPrice(Spanned price) {
        v2 v2Var = this.b;
        DlsTextView dlsTextView = v2Var.f80759i;
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).height = -2;
        ((ViewGroup.MarginLayoutParams) eVar).width = -2;
        dlsTextView.setLayoutParams(eVar);
        v2Var.f80759i.setText(price);
    }

    private final void setStruckThroughPrice(String price) {
        v2 v2Var = this.b;
        v2Var.f80761k.setVisibility(price != null ? 0 : 8);
        v2Var.f80761k.setText(price);
    }

    private final void setTitle(String title) {
        v2 v2Var = this.b;
        DlsTextView dlsTextView = v2Var.f80762l;
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).height = -2;
        dlsTextView.setLayoutParams(eVar);
        v2Var.f80762l.setText(title);
    }

    public void setDataModel(@NotNull k0 model) {
        int dimensionPixelSize;
        String str;
        model.getClass();
        this.f81006a = model;
        in.swiggy.android.dls.a aVar = model.f81098i;
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = model.f81096g;
        setContentDescription(aVar.f43904a);
        q qVar = model.f81091a;
        setDietaryIcon(qVar.f81114c);
        setTitle(qVar.f81113a);
        setMarker(model.f81094e);
        setPrice(qVar.b);
        setStruckThroughPrice(model.f81093d);
        setOfferTag(model.f81095f);
        String str2 = model.b;
        in.swiggy.android.dls.imageloading.d dVar = model.f81092c;
        Boolean bool = model.f81099j;
        v2 v2Var = this.b;
        ImageCard imageCard = v2Var.f80757g;
        if (str2 == null || str2.length() == 0) {
            imageCard.setVisibility(8);
        } else {
            imageCard.setVisibility(0);
            com.payu.crashlogger.e.M(imageCard, str2, dVar);
            imageCard.setShouldGrayscale(bool.equals(Boolean.TRUE));
            androidx.work.impl.utils.a.j(imageCard);
        }
        Integer num = model.f81097h;
        boolean z = hVar instanceof a;
        if (z) {
            getUnavailableButton().setVisibility(8);
            a aVar2 = (a) hVar;
            AddItemButton addButton = getAddButton();
            addButton.setVisibility(0);
            addButton.setDataModel(new in.swiggy.android.dls.addbutton.f(aVar2.f81007a, aVar2.b, aVar2.f81008c, aVar2.f81009d, num.intValue(), null, 96));
        } else {
            if (!(hVar instanceof b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            getAddButton().setVisibility(8);
            UnavailableItemButton unavailableButton = getUnavailableButton();
            unavailableButton.setVisibility(0);
            unavailableButton.setLabel(((b) hVar).f81014a);
            androidx.work.impl.utils.a.l(unavailableButton);
        }
        if (str2 == null || str2.length() == 0) {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
            getCardContainer().setPadding(0, getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), 0, getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp));
        } else if (!z || (str = ((a) hVar).f81009d) == null || str.length() == 0) {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp);
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp);
            getCardContainer().setPadding(0, getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), 0, getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
        }
        v2Var.f80756f.setGuidelineBegin(dimensionPixelSize);
    }

    public final void setQuantity(int quantity) {
        this.b.f80755e.o(quantity);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public k0 m380getDataModel() {
        return this.f81006a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VerticalMenuItem(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ VerticalMenuItem(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
