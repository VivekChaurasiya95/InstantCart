package in.swiggy.android.mxn.bindingadapters;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatImageView f58290a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f58291c;

    public a(AppCompatImageView appCompatImageView, ObservableField observableField, ObservableField observableField2) {
        appCompatImageView.getClass();
        this.f58290a = appCompatImageView;
        this.b = observableField;
        this.f58291c = observableField2;
        observableField.z(this);
        observableField2.z(this);
        d(0, null);
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        Integer num = (Integer) this.b.e();
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = (Integer) this.f58291c.e();
        c0.a(this.f58290a, iIntValue, num2 != null ? num2.intValue() : 0);
    }
}
