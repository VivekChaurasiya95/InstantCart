package in.swiggy.dls.im.componentkit.items.shoppingList;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.impl.model.p;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.k;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.im.componentkit.databinding.n;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u000e¨\u0006#"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/shoppingList/ShoppingListItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/shoppingList/h;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "quantity", "", "setDecrementButton", "(I)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/shoppingList/h;", "model", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/shoppingList/h;)V", "Lin/swiggy/dls/im/componentkit/items/shoppingList/e;", "setButtonDataModel", "(Lin/swiggy/dls/im/componentkit/items/shoppingList/e;)V", "Lin/swiggy/dls/im/componentkit/items/shoppingList/a;", "setPriceDataModel", "(Lin/swiggy/dls/im/componentkit/items/shoppingList/a;)V", "Lin/swiggy/dls/im/componentkit/items/shoppingList/f;", "setItemChecked", "(Lin/swiggy/dls/im/componentkit/items/shoppingList/f;)V", "", "enabled", "setItemEnabled", "(Z)V", "padding", "setExtraPaddingHorizontal", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListItemComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f84003c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f84004a;
    public h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListItemComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, ShoppingListItemComponent$binding$1.b);
        aVarO.getClass();
        this.f84004a = (n) aVarO;
    }

    private final void setDecrementButton(int quantity) {
        ImageView imageView = (ImageView) this.f84004a.f83682c.findViewById(k.decrement_button);
        int i2 = quantity < 2 ? in.swiggy.android.dls.f.textColorDisabled : in.swiggy.android.dls.f.colorPrimary;
        Context context = getContext();
        context.getClass();
        imageView.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, i2)));
    }

    public final void setButtonDataModel(e model) {
        n nVar = this.f84004a;
        LinearLayout linearLayout = nVar.f83688i;
        AppCompatCheckBox appCompatCheckBox = nVar.f83691l;
        CardView cardView = nVar.f83683d;
        ShoppingListItemSelectButton shoppingListItemSelectButton = nVar.f83690k;
        FrameLayout frameLayout = nVar.b;
        AddItemButtonV2 addItemButtonV2 = nVar.f83682c;
        linearLayout.setOnClickListener(null);
        ImageView imageView = nVar.f83689j;
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageView, 8, false);
        if (model instanceof b) {
            frameLayout.setVisibility(0);
            cardView.setVisibility(8);
            shoppingListItemSelectButton.setVisibility(8);
            addItemButtonV2.setVisibility(0);
            appCompatCheckBox.setEnabled(true);
            b bVar = (b) model;
            int i2 = bVar.f84010a;
            addItemButtonV2.setDataModel(bVar.f84011c);
            if (addItemButtonV2.getQuantity() != i2) {
                addItemButtonV2.C(addItemButtonV2.getQuantity(), i2);
            }
            setDecrementButton(addItemButtonV2.getQuantity());
            addItemButtonV2.setAlpha(bVar.b ? 1.0f : 0.3f);
            return;
        }
        if (model instanceof c) {
            frameLayout.setVisibility(0);
            cardView.setVisibility(8);
            addItemButtonV2.setVisibility(8);
            shoppingListItemSelectButton.setVisibility(0);
            c cVar = (c) model;
            shoppingListItemSelectButton.setDataModel(cVar);
            frameLayout.setOnClickListener(new g(cVar, 0));
            if (cVar.f84015e) {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageView, 0, false);
                linearLayout.setOnClickListener(new g(cVar, 1));
                return;
            } else {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(imageView, 8, false);
                linearLayout.setOnClickListener(null);
                return;
            }
        }
        if (!(model instanceof d)) {
            if (model != null) {
                p.j();
                return;
            } else {
                frameLayout.setVisibility(8);
                frameLayout.setOnClickListener(null);
                return;
            }
        }
        frameLayout.setVisibility(0);
        addItemButtonV2.setVisibility(8);
        shoppingListItemSelectButton.setVisibility(8);
        appCompatCheckBox.setEnabled(false);
        cardView.setVisibility(0);
        frameLayout.setOnClickListener(null);
        nVar.s.setText(((d) model).f84016a);
    }

    public void setDataModel(@NotNull h model) {
        model.getClass();
        this.b = model;
        n nVar = this.f84004a;
        nVar.f83681a.setOnClickListener(new q(model, 26));
        in.swiggy.android.dls.imageloading.e eVar = model.f84021c;
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        hVar.getClass();
        gVar.getClass();
        ImageCard imageCard = nVar.f83686g;
        String str = eVar.f45173a;
        str.getClass();
        o6.w(imageCard, gVar, hVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
        nVar.f83692m.setText(model.f84020a);
        nVar.q.setText(model.b);
    }

    public final void setExtraPaddingHorizontal(int padding) {
        n nVar = this.f84004a;
        View view = nVar.f83681a;
        view.setPadding(padding, view.getPaddingTop(), padding, nVar.f83681a.getPaddingBottom());
    }

    public final void setItemChecked(@NotNull f model) {
        model.getClass();
        n nVar = this.f84004a;
        AppCompatCheckBox appCompatCheckBox = nVar.f83691l;
        AppCompatCheckBox appCompatCheckBox2 = nVar.f83691l;
        boolean z = model.f84017a;
        appCompatCheckBox.setVisibility(z ? 0 : 8);
        if (z) {
            appCompatCheckBox2.setOnCheckedChangeListener(null);
            appCompatCheckBox2.setChecked(model.b);
            appCompatCheckBox2.setOnCheckedChangeListener(new in.swiggy.android.dls.filterchip.dropdown.a(model, 2));
        }
    }

    public final void setItemEnabled(boolean enabled) {
        float f2 = enabled ? 1.0f : 0.3f;
        n nVar = this.f84004a;
        nVar.f83691l.setAlpha(f2);
        nVar.f83686g.setAlpha(f2);
        nVar.f83684e.setAlpha(f2);
        nVar.f83687h.setAlpha(f2);
    }

    public final void setPriceDataModel(a model) {
        n nVar = this.f84004a;
        if (model == null) {
            nVar.f83687h.setVisibility(8);
            return;
        }
        CharSequence charSequence = model.f84007a;
        String str = model.b;
        LinearLayout linearLayout = nVar.f83687h;
        DlsStrikethroughTextView dlsStrikethroughTextView = nVar.r;
        linearLayout.setVisibility(0);
        LinearLayout linearLayout2 = nVar.f83685f;
        DlsTextView dlsTextView = nVar.p;
        DlsTextView dlsTextView2 = nVar.n;
        dlsStrikethroughTextView.setVisibility(!charSequence.equals(str) ? 0 : 8);
        dlsStrikethroughTextView.setText(charSequence);
        if (model.f84009d) {
            dlsTextView2.setVisibility(8);
            dlsTextView.setVisibility(8);
            linearLayout2.setVisibility(0);
            nVar.o.setText(str);
            return;
        }
        if (model.f84008c) {
            dlsTextView2.setVisibility(8);
            linearLayout2.setVisibility(8);
            dlsTextView.setVisibility(0);
            dlsTextView.setText(str);
            return;
        }
        dlsTextView.setVisibility(8);
        linearLayout2.setVisibility(8);
        dlsTextView2.setVisibility(0);
        dlsTextView2.setText(str);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public h m484getDataModel() {
        return this.b;
    }
}
