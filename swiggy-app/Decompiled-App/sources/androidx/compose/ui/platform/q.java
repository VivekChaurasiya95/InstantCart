package androidx.compose.ui.platform;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.BuyDealSlotHolder;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.BuyDealDateHolder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8118a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8120d;

    public q(u uVar, androidx.compose.ui.node.f0 f0Var, u uVar2) {
        this.f8118a = 0;
        this.b = uVar;
        this.f8120d = f0Var;
        this.f8119c = uVar2;
    }

    @Override // androidx.core.view.b
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f8118a) {
            case 2:
                NormalButton normalButton = (NormalButton) this.b;
                view.getClass();
                accessibilityEvent.getClass();
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                int eventType = accessibilityEvent.getEventType();
                if (eventType == 32768) {
                    normalButton.setBorder((in.swiggy.android.dls.button.a) this.f8119c);
                    break;
                } else if (eventType == 65536) {
                    normalButton.setBorder((in.swiggy.android.dls.button.a) this.f8120d);
                    break;
                }
                break;
            default:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01dd  */
    @Override // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.e eVar) {
        int i2 = this.f8118a;
        Object obj = this.f8120d;
        Object obj2 = this.f8119c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) obj;
                u uVar = (u) obj2;
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                AccessibilityNodeInfo accessibilityNodeInfo = eVar.f9883a;
                u uVar2 = (u) obj3;
                y yVar = uVar2.z;
                if (yVar.m()) {
                    accessibilityNodeInfo.setVisibleToUser(false);
                }
                androidx.compose.ui.node.f0 f0VarV = f0Var.v();
                while (true) {
                    if (f0VarV == null) {
                        f0VarV = null;
                    } else if (!f0VarV.G.X(8)) {
                        f0VarV = f0VarV.v();
                    }
                }
                Integer numValueOf = f0VarV != null ? Integer.valueOf(f0VarV.b) : null;
                if (numValueOf == null) {
                    numValueOf = -1;
                } else if (numValueOf.intValue() == uVar2.getSemanticsOwner().a().f8250f) {
                    numValueOf = -1;
                }
                int iIntValue = numValueOf.intValue();
                eVar.b = iIntValue;
                accessibilityNodeInfo.setParent(uVar, iIntValue);
                int i3 = f0Var.b;
                int iD = yVar.y.d(i3);
                if (iD != -1) {
                    androidx.compose.ui.viewinterop.c cVarV = com.facebook.appevents.c.V(uVar2.getAndroidViewsHandler$ui(), iD);
                    if (cVarV != null) {
                        accessibilityNodeInfo.setTraversalBefore(cVarV);
                    } else {
                        accessibilityNodeInfo.setTraversalBefore(uVar, iD);
                    }
                    u.b(uVar2, i3, accessibilityNodeInfo, yVar.A);
                }
                int iD2 = yVar.z.d(i3);
                if (iD2 != -1) {
                    View viewV = com.facebook.appevents.c.V(uVar2.getAndroidViewsHandler$ui(), iD2);
                    if (viewV != null) {
                        eVar.E(viewV);
                    } else {
                        accessibilityNodeInfo.setTraversalAfter(uVar, iD2);
                    }
                    u.b(uVar2, i3, accessibilityNodeInfo, yVar.B);
                }
                break;
            case 1:
                String str = (String) obj;
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                Boolean bool = (Boolean) obj3;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                Boolean bool2 = (Boolean) obj2;
                if (bool2 != null ? bool2.booleanValue() : false) {
                    eVar.n("android.widget.RadioButton");
                    if (zBooleanValue) {
                        eVar.r(str + ", Selected");
                        eVar.j(androidx.core.view.accessibility.b.f9870f);
                        eVar.o(false);
                    } else {
                        eVar.r(str);
                        eVar.b(new androidx.core.view.accessibility.b(16, "select"));
                    }
                } else {
                    eVar.n("android.widget.CheckBox");
                    if (zBooleanValue) {
                        eVar.r(str + ", Selected");
                        eVar.b(new androidx.core.view.accessibility.b(16, "deselect"));
                    } else {
                        eVar.r(str + ", Not selected");
                        eVar.b(new androidx.core.view.accessibility.b(16, "select"));
                    }
                }
                break;
            case 2:
            default:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                break;
            case 3:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c;
                boolean zE = Intrinsics.e(cVar != null ? cVar.f82533d : null, ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c) obj3).f82533d);
                eVar.r((String) obj2);
                if (zE) {
                    eVar.z(true);
                    ArrayList arrayListD = eVar.d();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : arrayListD) {
                        if (((androidx.core.view.accessibility.b) obj4).a() == 16) {
                            arrayList.add(obj4);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        eVar.j((androidx.core.view.accessibility.b) it.next());
                    }
                    eVar.o(false);
                    view.setClickable(true);
                } else {
                    eVar.b(new androidx.core.view.accessibility.b(16, ((BuyDealSlotHolder) obj).getContext().getString(in.swiggy.dls.do_component_kit.j.dls_ck_double_tap_to_select)));
                    view.setClickable(true);
                    eVar.o(true);
                }
                break;
            case 4:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
                boolean zE2 = Intrinsics.e(aVar != null ? aVar.b : null, ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) obj3).b);
                eVar.r((String) obj2);
                if (zE2) {
                    eVar.z(true);
                    ArrayList arrayListD2 = eVar.d();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : arrayListD2) {
                        if (((androidx.core.view.accessibility.b) obj5).a() == 16) {
                            arrayList2.add(obj5);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        eVar.j((androidx.core.view.accessibility.b) it2.next());
                    }
                    eVar.o(false);
                    view.setClickable(true);
                } else {
                    eVar.b(new androidx.core.view.accessibility.b(16, ((BuyDealDateHolder) obj).getContext().getString(in.swiggy.dls.do_component_kit.j.dls_ck_double_tap_to_select)));
                    view.setClickable(true);
                    eVar.o(true);
                }
                break;
        }
    }

    public /* synthetic */ q(int i2, Object obj, Object obj2, Object obj3) {
        this.f8118a = i2;
        this.b = obj;
        this.f8119c = obj2;
        this.f8120d = obj3;
    }
}
