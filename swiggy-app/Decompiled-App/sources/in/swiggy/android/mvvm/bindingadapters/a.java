package in.swiggy.android.mvvm.bindingadapters;

import com.google.android.material.slider.RangeSlider;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dodigitalmenu.navigator.b f57527a;

    public final void a(com.google.android.material.slider.c cVar, boolean z) {
        RangeSlider rangeSlider = (RangeSlider) cVar;
        if (z) {
            List<Float> values = rangeSlider.getValues();
            values.getClass();
            if (values.size() >= 2) {
                List<Float> values2 = rangeSlider.getValues();
                values2.getClass();
                this.f57527a.invoke(values2);
            }
        }
    }
}
