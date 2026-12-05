package in.swiggy.dls.im.componentkit.items.shoppingList;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.databinding.o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B#\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/shoppingList/ShoppingListItemSelectButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/shoppingList/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/shoppingList/c;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/shoppingList/c;)V", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListItemSelectButton extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f84005c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f84006a;
    public c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListItemSelectButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.f84006a = (o) androidx.work.impl.utils.a.o(this, ShoppingListItemSelectButton$binding$1.b);
    }

    public void setDataModel(@NotNull c model) {
        model.getClass();
        this.b = model;
        o oVar = this.f84006a;
        DlsTextView dlsTextView = oVar.b;
        LinearLayout linearLayout = oVar.f83694c;
        dlsTextView.setText(model.f84012a);
        oVar.f83695d.setText(model.b);
        DlsTextView dlsTextView2 = oVar.b;
        boolean z = model.f84013c;
        dlsTextView2.setVisibility(!z ? 0 : 8);
        linearLayout.setVisibility(z ? 0 : 8);
        dlsTextView2.setOnClickListener(new g(model, 2));
        linearLayout.setOnClickListener(new g(model, 3));
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m485getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShoppingListItemSelectButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
        attributeSet.getClass();
    }

    public /* synthetic */ ShoppingListItemSelectButton(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
