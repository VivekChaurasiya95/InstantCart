package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.DropdownType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends androidx.recyclerview.widget.v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f19408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f19409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f19410h;

    public g0(ArrayList arrayList, int i2, ArrayList arrayList2, in.swiggy.android.widget_item_textbanner.c cVar, in.swiggy.android.widget.menu.header.compose.a0 a0Var, androidx.compose.foundation.lazy.b0 b0Var) {
        this.f19406d = 1;
        this.f19407e = i2;
        this.f19408f = cVar;
        this.f19409g = a0Var;
        this.f19410h = new androidx.compose.ui.input.pointer.util.d(arrayList, arrayList2, a0Var, b0Var, new in.swiggy.android.widget.menu.header.compose.a0(this, 28));
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        boolean z;
        int i2 = this.f19406d;
        Object obj = this.f19408f;
        switch (i2) {
            case 0:
                return ((String[]) obj).length;
            case 1:
                androidx.compose.ui.input.pointer.util.d dVar = (androidx.compose.ui.input.pointer.util.d) this.f19410h;
                ArrayList arrayList = (ArrayList) dVar.f7590h;
                ArrayList arrayList2 = (ArrayList) dVar.f7589g;
                if (!dVar.f7585c && !arrayList.isEmpty() && in.swiggy.android.instamart_widgets.di.a.r(arrayList)) {
                    return 1;
                }
                if (dVar.f7585c && !arrayList2.isEmpty()) {
                    if (in.swiggy.android.instamart_widgets.di.a.r(arrayList2)) {
                        return 1;
                    }
                    boolean z2 = false;
                    if (!arrayList2.isEmpty()) {
                        if (arrayList2.isEmpty()) {
                            z = true;
                        } else {
                            Iterator it = arrayList2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar2 = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) it.next();
                                    in.swiggy.dls.common_component_kit.model.t tVar = dVar2.f80273d;
                                    if (!((tVar == null || !tVar.f79684a) ? false : in.swiggy.android.instamart_widgets.di.a.t(dVar2))) {
                                        z = false;
                                    }
                                } else {
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            z2 = true;
                        }
                    }
                    if (z2 && !arrayList.isEmpty()) {
                        return 1;
                    }
                }
                return arrayList2.size() == 1 ? 1 : Integer.MAX_VALUE;
            default:
                return ((in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a) obj).a();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public int g(int i2) {
        switch (this.f19406d) {
            case 2:
                DropdownType dropdownType = ((in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a) this.f19408f).f82943c;
                return (dropdownType != DropdownType.GUEST && dropdownType == DropdownType.DATE) ? 2 : 1;
            default:
                return super.g(i2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        int i3 = this.f19406d;
        Object obj = this.f19408f;
        int i4 = 1;
        int i5 = 0;
        switch (i3) {
            case 0:
                k0 k0Var = (k0) w1Var;
                String[] strArr = (String[]) obj;
                if (i2 < strArr.length) {
                    k0Var.u.setText(strArr[i2]);
                }
                k0Var.v.setVisibility(i2 == this.f19407e ? 0 : 4);
                k0Var.f11577a.setOnClickListener(new f0(this, i2, i5));
                break;
            case 1:
                in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.b bVar = (in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.b) w1Var;
                in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVarD = ((androidx.compose.ui.input.pointer.util.d) this.f19410h).d();
                if (dVarD != null) {
                    in.swiggy.dls.common_component_kit.model.t tVar = dVarD.f80273d;
                    if (tVar != null && tVar.f79684a) {
                        bVar.R(dVarD, i2, new in.swiggy.android.widget.menu.filter.badge.compose.b(28, this, bVar));
                    } else {
                        bVar.R(dVarD, i2, null);
                    }
                }
                break;
            default:
                in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar = (in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a) obj;
                if (w1Var instanceof in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.d) {
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = aVar.f82942a;
                    if (aVar2 != null) {
                        in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.d dVar = (in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.d) w1Var;
                        int iIntValue = ((Number) CollectionsKt.E0(new IntRange(aVar2.f82496c, aVar2.f82497d, 1)).get(i2)).intValue();
                        boolean z = i2 == this.f19407e;
                        g0 g0Var = dVar.v;
                        in.swiggy.dls.do_component_kit.databinding.c0 c0Var = dVar.u;
                        c0Var.x.setText(String.valueOf(iIntValue));
                        c0Var.x.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                        View view = dVar.f11577a;
                        if (z) {
                            view.setBackgroundResource(in.swiggy.dls.do_component_kit.c.dls_ck_selected_background_color);
                        } else {
                            view.setBackgroundResource(R.color.transparent);
                        }
                        boolean z2 = i2 == ((in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a) g0Var.f19408f).a() - 1;
                        View view2 = c0Var.w;
                        view2.getClass();
                        view2.setVisibility(z2 ? 8 : 0);
                        view.setEnabled(true);
                        view.setAlpha(1.0f);
                        view.setOnClickListener(new in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.f(g0Var, i2, iIntValue, i4));
                    }
                } else if (w1Var instanceof in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.c) {
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e eVar = aVar.b;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar3 = eVar != null ? (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) CollectionsKt.W(i2, eVar.f82552d) : null;
                    if (aVar3 != null) {
                        in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.c cVar = (in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.c) w1Var;
                        boolean z3 = i2 == this.f19407e;
                        View view3 = cVar.f11577a;
                        in.swiggy.dls.do_component_kit.databinding.j jVar = cVar.u;
                        View view4 = jVar.f10142e;
                        DlsTextView dlsTextView = jVar.y;
                        RadioButton radioButton = jVar.w;
                        DlsTextView dlsTextView2 = jVar.x;
                        Context context = view4.getContext();
                        String string = aVar3.f82512a;
                        String str = aVar3.f82513c;
                        String str2 = aVar3.b;
                        if (string.length() > 0 && str2.length() > 0) {
                            string = context.getString(in.swiggy.dls.do_component_kit.j.dls_ck_selected_date_display, string, str2);
                        } else if (string.length() <= 0) {
                            string = str2.length() > 0 ? str2 : "";
                        }
                        dlsTextView.setText(string);
                        boolean z4 = aVar3.f82514d > 0;
                        view3.setEnabled(true);
                        if (!z4) {
                            dlsTextView2.getClass();
                            dlsTextView2.setVisibility(0);
                            dlsTextView2.setText(str);
                            dlsTextView2.setBackgroundResource(in.swiggy.dls.do_component_kit.e.dls_ck_sold_out_bg);
                            dlsTextView2.setTextColor(TextColor.COLOR_NEGATIVE);
                            dlsTextView.setTextColor(TextColor.TEXT_COLOR_DISABLED);
                            radioButton.setEnabled(false);
                        } else if (str == null || str.length() == 0) {
                            dlsTextView2.getClass();
                            dlsTextView2.setVisibility(8);
                            dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                            radioButton.setEnabled(true);
                        } else {
                            dlsTextView2.getClass();
                            dlsTextView2.setVisibility(0);
                            dlsTextView2.setText(str);
                            dlsTextView2.setBackgroundResource(in.swiggy.dls.do_component_kit.e.dls_ck_gradient_discount_bg);
                            dlsTextView2.setTextColor(TextColor.COLOR_POSITIVE);
                            dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                            radioButton.setEnabled(true);
                        }
                        radioButton.setChecked(z3);
                        view3.setOnClickListener(new f0(cVar.v, i2, 2));
                        radioButton.setClickable(false);
                        radioButton.setFocusable(false);
                    }
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        switch (this.f19406d) {
            case 0:
                return new k0(LayoutInflater.from(((o0) this.f19410h).getContext()).inflate(s.exo_styled_sub_settings_list_item, viewGroup, false));
            case 1:
                in.swiggy.dls.componentkit.databinding.g0 g0Var = (in.swiggy.dls.componentkit.databinding.g0) androidx.databinding.h.d(LayoutInflater.from(viewGroup.getContext()), in.swiggy.dls.componentkit.i.dls_ck_item_pay_modal_offer_info, viewGroup, false, null);
                g0Var.getClass();
                return new in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.b(this, g0Var);
            default:
                if (i2 == 2) {
                    in.swiggy.dls.do_component_kit.databinding.j jVar = (in.swiggy.dls.do_component_kit.databinding.j) androidx.databinding.h.d(LayoutInflater.from(viewGroup.getContext()), in.swiggy.dls.do_component_kit.g.dls_ck_date_drop_down_list_item, viewGroup, false, null);
                    jVar.getClass();
                    return new in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.c(this, jVar);
                }
                in.swiggy.dls.do_component_kit.databinding.c0 c0Var = (in.swiggy.dls.do_component_kit.databinding.c0) androidx.databinding.h.d(LayoutInflater.from(viewGroup.getContext()), in.swiggy.dls.do_component_kit.g.dls_ck_guest_drop_down_list_item, viewGroup, false, null);
                c0Var.getClass();
                return new in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.d(this, c0Var);
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public void u(w1 w1Var) {
        switch (this.f19406d) {
            case 1:
                in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.b bVar = (in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.b) w1Var;
                bVar.getClass();
                CountDownTimer countDownTimer = bVar.v;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                bVar.v = null;
                break;
        }
    }

    public int w() {
        int iIndexOf;
        in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar = (in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a) this.f19408f;
        DropdownType dropdownType = aVar.f82943c;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e eVar = aVar.b;
        int i2 = -1;
        if (dropdownType == DropdownType.GUEST) {
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
            int iF = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar3 = aVar.f82942a;
            if (aVar3 == null || (iIndexOf = CollectionsKt.E0(new IntRange(aVar3.f82496c, aVar3.f82497d, 1)).indexOf(Integer.valueOf(iF))) == -1) {
                return -1;
            }
            return iIndexOf;
        }
        if (dropdownType != DropdownType.DATE) {
            return -1;
        }
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar4 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
        Integer num = null;
        if (eVar != null) {
            Iterator it = eVar.f82552d.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar5 = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) it.next();
                if (aVar4 != null && aVar5.f82516f == aVar4.f82516f) {
                    break;
                }
                i3++;
            }
            Integer numValueOf = Integer.valueOf(i3);
            if (i3 < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        if (eVar != null) {
            Iterator it2 = eVar.f82552d.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                if (((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) it2.next()).f82514d > 0) {
                    i2 = i4;
                    break;
                }
                i4++;
            }
            Integer numValueOf2 = Integer.valueOf(i2);
            if (i2 >= 0) {
                num = numValueOf2;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public g0(in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar, in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.b bVar, in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.b bVar2) {
        this.f19406d = 2;
        this.f19408f = aVar;
        this.f19409g = bVar;
        this.f19410h = bVar2;
        this.f19407e = w();
    }

    public g0(o0 o0Var, String[] strArr, float[] fArr) {
        this.f19406d = 0;
        this.f19410h = o0Var;
        this.f19408f = strArr;
        this.f19409g = fArr;
    }
}
