package in.swiggy.android.commonsui.bindingadapters;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32194a;
    public final /* synthetic */ ObservableField b;

    public /* synthetic */ m(ObservableField observableField, int i2) {
        this.f32194a = i2;
        this.b = observableField;
    }

    @Override // androidx.core.view.b
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        int i2 = this.f32194a;
        ObservableField observableField = this.b;
        view.getClass();
        accessibilityEvent.getClass();
        switch (i2) {
            case 0:
                if (accessibilityEvent.getEventType() == 32768) {
                    observableField.f(Boolean.TRUE);
                } else if (accessibilityEvent.getEventType() == 65536) {
                    observableField.f(Boolean.FALSE);
                }
                break;
            default:
                if (accessibilityEvent.getEventType() == 32768) {
                    observableField.f(Boolean.TRUE);
                } else if (accessibilityEvent.getEventType() == 65536) {
                    observableField.f(Boolean.FALSE);
                }
                break;
        }
    }
}
