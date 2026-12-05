package in.swiggy.android.orderdetails.viewmodel;

import android.text.SpannableString;
import android.text.style.StrikethroughSpan;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField f61238a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f61239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f61240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f61241e;

    public j(int i2, int i3, String str, String str2, String str3, boolean z) {
        ObservableField observableField = new ObservableField();
        this.f61238a = observableField;
        ObservableField observableField2 = new ObservableField();
        this.b = observableField2;
        ObservableField observableField3 = new ObservableField();
        this.f61239c = observableField3;
        ObservableInt observableInt = new ObservableInt(-1);
        this.f61240d = observableInt;
        ObservableInt observableInt2 = new ObservableInt(-1);
        this.f61241e = observableInt2;
        if (com.bumptech.glide.d.e0(str2)) {
            SpannableString spannableString = new SpannableString(str2);
            if (z) {
                spannableString.setSpan(new StrikethroughSpan(), 0, str2.length(), 18);
            }
            observableField2.f(spannableString);
        }
        observableField3.f(str3);
        observableInt.f(i2);
        observableInt2.f(i3);
        observableField.f(str);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
    }
}
