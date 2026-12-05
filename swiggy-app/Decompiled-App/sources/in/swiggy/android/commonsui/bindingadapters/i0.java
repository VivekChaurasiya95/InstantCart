package in.swiggy.android.commonsui.bindingadapters;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32183a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ i0(int i2, Function0 function0) {
        this.f32183a = i2;
        this.b = function0;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i2 = this.f32183a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                if (function0 != null) {
                    return ((Boolean) function0.invoke()).booleanValue();
                }
                return false;
            default:
                if (function0 != null) {
                    return ((Boolean) function0.invoke()).booleanValue();
                }
                return false;
        }
    }
}
