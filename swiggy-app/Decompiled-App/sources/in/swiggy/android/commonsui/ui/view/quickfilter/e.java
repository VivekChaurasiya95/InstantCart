package in.swiggy.android.commonsui.ui.view.quickfilter;

import android.widget.PopupWindow;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.work.impl.model.p;
import in.swiggy.android.dls.filterchip.dropdown.q;
import in.swiggy.android.dls.haptics.Haptic;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32537a;
    public final /* synthetic */ PopupWindow b;

    public /* synthetic */ e(PopupWindow popupWindow, int i2) {
        this.f32537a = i2;
        this.b = popupWindow;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
        com.facebook.appevents.codeless.i hVar;
        com.facebook.appevents.codeless.i hVar2;
        int i3 = this.f32537a;
        PopupWindow popupWindow = this.b;
        switch (i3) {
            case 0:
                h hVar3 = (h) popupWindow;
                radioGroup.getClass();
                com.facebook.appevents.codeless.i iVar = hVar3.f32540d;
                if (iVar != null) {
                    int iIndexOfChild = radioGroup.indexOfChild((AppCompatRadioButton) radioGroup.findViewById(i2));
                    if (iVar instanceof in.swiggy.android.dls.filterchip.dropdown.g) {
                        in.swiggy.android.dls.filterchip.dropdown.g gVar = (in.swiggy.android.dls.filterchip.dropdown.g) iVar;
                        in.swiggy.android.dls.filterchip.dropdown.i iVar2 = gVar.b;
                        hVar = in.swiggy.android.dls.filterchip.dropdown.g.M(gVar, new in.swiggy.android.dls.filterchip.dropdown.i(iVar2.f45060a, Integer.valueOf(iIndexOfChild)), null, 6);
                    } else if (!(iVar instanceof in.swiggy.android.dls.filterchip.dropdown.h)) {
                        p.j();
                    } else {
                        in.swiggy.android.dls.filterchip.dropdown.i iVar3 = ((in.swiggy.android.dls.filterchip.dropdown.h) iVar).b;
                        hVar = new in.swiggy.android.dls.filterchip.dropdown.h(new in.swiggy.android.dls.filterchip.dropdown.i(iVar3.f45060a, Integer.valueOf(iIndexOfChild)));
                    }
                    hVar3.f32540d = hVar;
                    if (!(iVar instanceof in.swiggy.android.dls.filterchip.dropdown.h)) {
                        hVar3.b();
                    } else {
                        hVar3.a();
                    }
                    break;
                }
                break;
            default:
                q qVar = (q) popupWindow;
                com.facebook.appevents.codeless.i iVar4 = qVar.f45075g;
                if (iVar4 != null) {
                    int iIndexOfChild2 = radioGroup.indexOfChild((AppCompatRadioButton) radioGroup.findViewById(i2));
                    in.swiggy.android.widget.grid.meals.view.di.a.C((RadioGroup) qVar.f45074f.f44987f, Haptic.Weak);
                    if (iVar4 instanceof in.swiggy.android.dls.filterchip.dropdown.g) {
                        in.swiggy.android.dls.filterchip.dropdown.g gVar2 = (in.swiggy.android.dls.filterchip.dropdown.g) iVar4;
                        in.swiggy.android.dls.filterchip.dropdown.i iVar5 = gVar2.b;
                        hVar2 = in.swiggy.android.dls.filterchip.dropdown.g.M(gVar2, new in.swiggy.android.dls.filterchip.dropdown.i(iVar5.f45060a, Integer.valueOf(iIndexOfChild2)), null, 6);
                    } else if (!(iVar4 instanceof in.swiggy.android.dls.filterchip.dropdown.h)) {
                        p.j();
                    } else {
                        in.swiggy.android.dls.filterchip.dropdown.i iVar6 = ((in.swiggy.android.dls.filterchip.dropdown.h) iVar4).b;
                        hVar2 = new in.swiggy.android.dls.filterchip.dropdown.h(new in.swiggy.android.dls.filterchip.dropdown.i(iVar6.f45060a, Integer.valueOf(iIndexOfChild2)));
                    }
                    qVar.f45075g = hVar2;
                    if (!(iVar4 instanceof in.swiggy.android.dls.filterchip.dropdown.h)) {
                        qVar.e();
                    } else {
                        qVar.d();
                    }
                    break;
                }
                break;
        }
    }
}
