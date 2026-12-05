package in.swiggy.android.commonsui.bindingadapters;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32188a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ j0(int i2, Function0 function0) {
        this.f32188a = i2;
        this.b = function0;
    }

    @Override // androidx.core.view.b
    public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
        int i3 = this.f32188a;
        Function0 function0 = this.b;
        view.getClass();
        switch (i3) {
            case 0:
                if (i2 == 16 && function0 != null) {
                }
                break;
            default:
                if (i2 == 16 && function0 != null) {
                }
                break;
        }
        return super.performAccessibilityAction(view, i2, bundle);
    }
}
