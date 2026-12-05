package in.swiggy.android.dls.filterchip.dropdown;

import android.content.res.Resources;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatRadioButton;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.im.componentkit.items.shoppingList.ShoppingListItemComponent;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45048a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(q qVar, AppCompatRadioButton appCompatRadioButton) {
        this.f45048a = 1;
        this.b = appCompatRadioButton;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i2 = this.f45048a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) obj;
                bVar.v.invoke(Integer.valueOf(bVar.o()), Boolean.valueOf(z));
                break;
            case 1:
                AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) obj;
                if (z) {
                    compoundButton.getClass();
                    Resources.Theme theme = compoundButton.getContext().getTheme();
                    theme.getClass();
                    compoundButton.setTextAppearance(kotlin.jvm.internal.m.O(theme, in.swiggy.android.dls.f.textAppearanceBody1Regular));
                } else {
                    compoundButton.getClass();
                    Resources.Theme theme2 = compoundButton.getContext().getTheme();
                    theme2.getClass();
                    compoundButton.setTextAppearance(kotlin.jvm.internal.m.O(theme2, in.swiggy.android.dls.f.textAppearanceBody1Regular));
                }
                androidx.work.impl.utils.a.m(appCompatRadioButton, TextStyleV2.BODY2_NEUTRAL_REGULAR);
                break;
            default:
                int i3 = ShoppingListItemComponent.f84003c;
                compoundButton.getClass();
                ((in.swiggy.dls.im.componentkit.items.shoppingList.f) obj).f84018c.invoke(Boolean.valueOf(z));
                break;
        }
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f45048a = i2;
        this.b = obj;
    }
}
