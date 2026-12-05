package in.swiggy.android.commonsui.bindingadapters;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatRadioButton;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32195a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32196c;

    public /* synthetic */ n(int i2, Object obj, Object obj2) {
        this.f32195a = i2;
        this.b = obj;
        this.f32196c = obj2;
    }

    @Override // androidx.core.view.b
    public final void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.e eVar) {
        int i2 = this.f32195a;
        Object obj = this.f32196c;
        Object obj2 = this.b;
        view.getClass();
        switch (i2) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.j(androidx.core.view.accessibility.b.f9870f);
                if (((in.swiggy.android.dish.dishviewmodels.t) obj2) != null) {
                    androidx.core.view.accessibility.b bVar = new androidx.core.view.accessibility.b(in.swiggy.android.commonsui.ui.j.action_menu_add_to_cart_id, "Add to cart");
                    androidx.core.view.accessibility.b bVar2 = new androidx.core.view.accessibility.b(in.swiggy.android.commonsui.ui.j.action_menu_increment_qty_id, "Increment quantity");
                    androidx.core.view.accessibility.b bVar3 = new androidx.core.view.accessibility.b(in.swiggy.android.commonsui.ui.j.action_menu_decrement_qty_id, "Decrement quantity");
                    eVar.b(bVar);
                    eVar.b(bVar2);
                    eVar.b(bVar3);
                }
                if (((Function0) obj) != null) {
                    eVar.b(new androidx.core.view.accessibility.b(in.swiggy.android.commonsui.ui.j.action_menu_go_to_cart_id, "Go to cart and place order"));
                }
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.m(false);
                AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) obj2;
                boolean zIsChecked = appCompatRadioButton.isChecked();
                Context context = ((in.swiggy.android.commonsui.ui.view.quickfilter.h) obj).f32538a;
                eVar.r(zIsChecked ? context.getResources().getString(in.swiggy.android.dls.p.dropdown_popup_content_description_checked, appCompatRadioButton.getText()) : context.getResources().getString(in.swiggy.android.dls.p.dropdown_popup_content_description_unchecked, appCompatRadioButton.getText()));
                if (!appCompatRadioButton.isChecked()) {
                    eVar.b(new androidx.core.view.accessibility.b(16, context.getResources().getString(in.swiggy.android.dls.p.dropdown_popup_click_action_label)));
                    eVar.o(true);
                } else {
                    eVar.j(androidx.core.view.accessibility.b.f9870f);
                    eVar.o(false);
                }
                break;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                String str = (String) obj2;
                if (str != null) {
                    eVar.b(new androidx.core.view.accessibility.b(16, str));
                }
                View view2 = (View) obj;
                if (view2 != null) {
                    eVar.E(view2);
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.m(false);
                AppCompatRadioButton appCompatRadioButton2 = (AppCompatRadioButton) obj2;
                boolean zIsChecked2 = appCompatRadioButton2.isChecked();
                Context context2 = ((in.swiggy.android.dls.filterchip.dropdown.q) obj).f45070a;
                eVar.r(zIsChecked2 ? context2.getResources().getString(in.swiggy.android.dls.p.dropdown_popup_content_description_checked, appCompatRadioButton2.getText()) : context2.getResources().getString(in.swiggy.android.dls.p.dropdown_popup_content_description_unchecked, appCompatRadioButton2.getText()));
                if (!appCompatRadioButton2.isChecked()) {
                    eVar.b(new androidx.core.view.accessibility.b(16, context2.getResources().getString(in.swiggy.android.dls.p.dropdown_popup_click_action_label)));
                    eVar.o(true);
                } else {
                    eVar.j(androidx.core.view.accessibility.b.f9870f);
                    eVar.o(false);
                }
                break;
        }
    }

    @Override // androidx.core.view.b
    public boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
        switch (this.f32195a) {
            case 0:
                in.swiggy.android.dish.dishviewmodels.t tVar = (in.swiggy.android.dish.dishviewmodels.t) this.b;
                view.getClass();
                if (i2 == in.swiggy.android.commonsui.ui.j.action_menu_add_to_cart_id) {
                    if (tVar == null) {
                        return true;
                    }
                    tVar.a();
                    return true;
                }
                if (i2 == in.swiggy.android.commonsui.ui.j.action_menu_increment_qty_id) {
                    if (tVar == null) {
                        return true;
                    }
                    tVar.c();
                    return true;
                }
                if (i2 == in.swiggy.android.commonsui.ui.j.action_menu_decrement_qty_id) {
                    if (tVar == null) {
                        return true;
                    }
                    tVar.b();
                    return true;
                }
                if (i2 != in.swiggy.android.commonsui.ui.j.action_menu_go_to_cart_id) {
                    if (i2 == in.swiggy.android.commonsui.ui.j.action_menu_go_to_payment_id) {
                        return true;
                    }
                    return super.performAccessibilityAction(view, i2, bundle);
                }
                Function0 function0 = (Function0) this.f32196c;
                if (function0 == null) {
                    return true;
                }
                function0.invoke();
                return true;
            default:
                return super.performAccessibilityAction(view, i2, bundle);
        }
    }
}
