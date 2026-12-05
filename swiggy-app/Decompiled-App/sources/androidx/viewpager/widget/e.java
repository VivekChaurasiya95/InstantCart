package androidx.viewpager.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.compose.ui.text.w;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.j;
import com.google.android.material.timepicker.ClockFaceView;
import in.swiggy.android.dls.p;
import in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.ui.NearbyRxCardListingItem;
import in.swiggy.android.widget_item_dinersone_restaurant.view.DineoutRestaurantListingItemV2;
import in.swiggy.dls.componentkit.l;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12252a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f12252a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    @Override // androidx.core.view.b
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        boolean z;
        a aVar;
        int i2 = this.f12252a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ViewPager viewPager = (ViewPager) obj;
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setClassName(ViewPager.class.getName());
                a aVar2 = viewPager.f12233e;
                if (aVar2 != null) {
                    z = aVar2.b() > 1;
                }
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (aVar = viewPager.f12233e) != null) {
                    accessibilityEvent.setItemCount(aVar.b());
                    accessibilityEvent.setFromIndex(viewPager.f12234f);
                    accessibilityEvent.setToIndex(viewPager.f12234f);
                    break;
                }
                break;
            case 4:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) obj).f22181d);
                break;
            case 10:
                w wVar = (w) obj;
                view.getClass();
                accessibilityEvent.getClass();
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                int eventType = accessibilityEvent.getEventType();
                if (eventType == 32768) {
                    wVar.invoke(Boolean.TRUE);
                    break;
                } else if (eventType == 65536) {
                    wVar.invoke(Boolean.FALSE);
                    break;
                }
                break;
            default:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }

    @Override // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.e eVar) {
        int i2 = this.f12252a;
        int i3 = -1;
        boolean z = false;
        Object obj = this.b;
        switch (i2) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.n(ViewPager.class.getName());
                ViewPager viewPager = (ViewPager) obj;
                a aVar = viewPager.f12233e;
                if (aVar != null && aVar.b() > 1) {
                    z = true;
                }
                eVar.y(z);
                if (viewPager.canScrollHorizontally(1)) {
                    eVar.a(4096);
                }
                if (viewPager.canScrollHorizontally(-1)) {
                    eVar.a(8192);
                }
                break;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo = eVar.f9883a;
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                if (((com.google.android.material.bottomsheet.g) obj).f21963l) {
                    eVar.a(1048576);
                    accessibilityNodeInfo.setDismissable(true);
                } else {
                    accessibilityNodeInfo.setDismissable(false);
                }
                break;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i4 = MaterialButtonToggleGroup.f21976k;
                if (view instanceof MaterialButton) {
                    int i5 = 0;
                    for (int i6 = 0; i6 < materialButtonToggleGroup.getChildCount(); i6++) {
                        if (materialButtonToggleGroup.getChildAt(i6) == view) {
                            i3 = i5;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i6) instanceof MaterialButton) && materialButtonToggleGroup.c(i6)) {
                                i5++;
                            }
                        }
                    }
                }
                eVar.q(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.e.a(((MaterialButton) view).n, 0, 1, i3, 1));
                break;
            case 3:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                MaterialCalendar materialCalendar = (MaterialCalendar) obj;
                eVar.u(materialCalendar.X.getVisibility() == 0 ? materialCalendar.getString(j.mtrl_picker_toggle_to_year_selection) : materialCalendar.getString(j.mtrl_picker_toggle_to_day_selection));
                break;
            case 4:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                eVar.m(checkableImageButton.f22182e);
                eVar.f9883a.setChecked(checkableImageButton.f22181d);
                break;
            case 5:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.m(((NavigationMenuItemView) obj).x);
                break;
            case 6:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.a(1048576);
                eVar.f9883a.setDismissable(true);
                break;
            case 7:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                int iIntValue = ((Integer) view.getTag(com.google.android.material.f.material_value_index)).intValue();
                if (iIntValue > 0) {
                    eVar.E((View) ((ClockFaceView) obj).f22541g.get(iIntValue - 1));
                }
                eVar.q(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.e.a(view.isSelected(), 0, 1, iIntValue, 1));
                break;
            case 8:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                CharSequence charSequenceH = eVar.h();
                if (charSequenceH != null) {
                    eVar.B(((String) obj) + " " + StringsKt.u0(x.t(charSequenceH.toString(), "", " ", false)).toString());
                }
                break;
            case 9:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.m(false);
                AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) obj;
                eVar.r(appCompatCheckBox.isChecked() ? appCompatCheckBox.getResources().getString(p.dropdown_checkbox_adapter_content_description_checked, appCompatCheckBox.getText()) : appCompatCheckBox.getResources().getString(p.dropdown_checkbox_adapter_content_description_unchecked, appCompatCheckBox.getText()));
                break;
            case 10:
            default:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                break;
            case 11:
                AccessibilityNodeInfo accessibilityNodeInfo2 = eVar.f9883a;
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                if (((in.swiggy.android.mvvm.view.bottomsheet.b) obj).f57964i) {
                    eVar.a(1048576);
                    accessibilityNodeInfo2.setDismissable(true);
                } else {
                    accessibilityNodeInfo2.setDismissable(false);
                }
                break;
            case 12:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.b(new androidx.core.view.accessibility.b(16, ((NearbyRxCardListingItem) obj).getResources().getString(l.dls_ck_open_restaurant_page)));
                break;
            case 13:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                String str = ((in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a) obj).q.b;
                if (str != null) {
                    eVar.b(new androidx.core.view.accessibility.b(16, str));
                }
                break;
            case 14:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.b(new androidx.core.view.accessibility.b(16, ((DineoutRestaurantListingItemV2) obj).getResources().getString(l.dls_ck_open_restaurant_page)));
                break;
            case 15:
                view.getClass();
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                String str2 = ((in.swiggy.android.widget_item_dinersone_restaurant.view.featured.datamodels.a) obj).f79350f.b;
                if (str2 != null) {
                    eVar.b(new androidx.core.view.accessibility.b(16, str2));
                }
                break;
        }
    }

    @Override // androidx.core.view.b
    public boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
        int i3 = this.f12252a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                ViewPager viewPager = (ViewPager) obj;
                if (super.performAccessibilityAction(view, i2, bundle)) {
                    return true;
                }
                if (i2 != 4096) {
                    if (i2 == 8192 && viewPager.canScrollHorizontally(-1)) {
                        viewPager.setCurrentItem(viewPager.f12234f - 1);
                        return true;
                    }
                } else if (viewPager.canScrollHorizontally(1)) {
                    viewPager.setCurrentItem(viewPager.f12234f + 1);
                    return true;
                }
                return false;
            case 1:
                if (i2 == 1048576) {
                    com.google.android.material.bottomsheet.g gVar = (com.google.android.material.bottomsheet.g) obj;
                    if (gVar.f21963l) {
                        gVar.cancel();
                        return true;
                    }
                }
                return super.performAccessibilityAction(view, i2, bundle);
            case 6:
                if (i2 != 1048576) {
                    return super.performAccessibilityAction(view, i2, bundle);
                }
                ((com.google.android.material.snackbar.l) obj).a();
                return true;
            case 11:
                if (i2 == 1048576) {
                    in.swiggy.android.mvvm.view.bottomsheet.b bVar = (in.swiggy.android.mvvm.view.bottomsheet.b) obj;
                    if (bVar.f57964i) {
                        bVar.cancel();
                        return true;
                    }
                }
                return super.performAccessibilityAction(view, i2, bundle);
            default:
                return super.performAccessibilityAction(view, i2, bundle);
        }
    }
}
