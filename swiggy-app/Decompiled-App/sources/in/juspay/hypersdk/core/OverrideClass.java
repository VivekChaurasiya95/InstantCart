package in.juspay.hypersdk.core;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.core.view.x0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class OverrideClass {
    private InflateJSON infl;

    public OverrideClass(InflateJSON inflateJSON) {
        this.infl = inflateJSON;
    }

    public void addListener(final Object obj, @NonNull String str, @NonNull final JSONObject jSONObject) {
        if (str.equals("setAccessibilityDelegate") && (obj instanceof View)) {
            x0.o((View) obj, new androidx.core.view.b() { // from class: in.juspay.hypersdk.core.OverrideClass.1
                @Override // androidx.core.view.b
                public void onInitializeAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
                    super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                    OverrideClass.this.callOverriddenMethod(obj, jSONObject, "onInitializeAccessibilityEvent", new Object[]{view, accessibilityEvent}, null);
                }

                @Override // androidx.core.view.b
                public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull androidx.core.view.accessibility.e eVar) {
                    super.onInitializeAccessibilityNodeInfo(view, eVar);
                    OverrideClass.this.callOverriddenMethod(obj, jSONObject, "onInitializeAccessibilityNodeInfo", new Object[]{view, eVar}, null);
                }

                @Override // androidx.core.view.b
                public boolean onRequestSendAccessibilityEvent(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
                    return ((Boolean) OverrideClass.this.callOverriddenMethod(obj, jSONObject, "onRequestSendAccessibilityEvent", new Object[]{viewGroup, accessibilityEvent}, Boolean.valueOf(super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent)))).booleanValue();
                }

                @Override // androidx.core.view.b
                public boolean performAccessibilityAction(@NonNull View view, int i2, Bundle bundle) {
                    return ((Boolean) OverrideClass.this.callOverriddenMethod(obj, jSONObject, "performAccessibilityAction", new Object[]{view, Integer.valueOf(i2), bundle}, Boolean.valueOf(super.performAccessibilityAction(view, i2, bundle)))).booleanValue();
                }

                @Override // androidx.core.view.b
                public void sendAccessibilityEvent(@NonNull View view, int i2) {
                    super.sendAccessibilityEvent(view, i2);
                    OverrideClass.this.callOverriddenMethod(obj, jSONObject, "sendAccessibilityEvent", new Object[]{view, Integer.valueOf(i2)}, null);
                }

                @Override // androidx.core.view.b
                public void sendAccessibilityEventUnchecked(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
                    super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
                    OverrideClass.this.callOverriddenMethod(obj, jSONObject, "sendAccessibilityEventUnchecked", new Object[]{view, accessibilityEvent}, null);
                }
            });
        }
    }

    public Object callOverriddenMethod(Object obj, @NonNull JSONObject jSONObject, @NonNull String str, @NonNull Object[] objArr, Object obj2) {
        try {
            if (!jSONObject.has(str)) {
                return obj2;
            }
            this.infl.putInState("args", objArr);
            return this.infl.runProps(jSONObject, str, obj);
        } catch (Exception e2) {
            this.infl.getDUI().getLogger().e("ERROR", "error in callOverriddenMethod" + e2.getMessage());
            return obj2;
        }
    }
}
