package in.swiggy.android.dls.filterchip.dropdown;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.x0;
import androidx.recyclerview.widget.k0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f45050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function2 f45051f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, Function2 function2) {
        super(new c(0));
        context.getClass();
        this.f45050e = context;
        this.f45051f = function2;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        b bVar = (b) w1Var;
        Object objW = w(i2);
        objW.getClass();
        e eVar = (e) objW;
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) bVar.u.f30564c;
        appCompatCheckBox.setOnCheckedChangeListener(null);
        appCompatCheckBox.setText(eVar.f45052a);
        androidx.work.impl.utils.a.m(appCompatCheckBox, TextStyleV2.BODY2_NEUTRAL_REGULAR);
        appCompatCheckBox.setChecked(eVar.b);
        appCompatCheckBox.setEnabled(true);
        appCompatCheckBox.setOnCheckedChangeListener(new a(bVar, 0));
        x0.o(appCompatCheckBox, new androidx.viewpager.widget.e(appCompatCheckBox, 9));
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f45050e).inflate(in.swiggy.android.dls.m.item_dropdown_checkbox, viewGroup, false);
        if (viewInflate != null) {
            AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) viewInflate;
            return new b(new in.swiggy.android.blpathways.databinding.h(appCompatCheckBox, appCompatCheckBox, 1), this.f45051f);
        }
        com.google.gson.internal.c.s("rootView");
        return null;
    }
}
