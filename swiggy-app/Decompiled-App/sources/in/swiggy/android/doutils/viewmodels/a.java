package in.swiggy.android.doutils.viewmodels;

import android.graphics.Color;
import android.os.Looper;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mndutils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f47369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f47370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f47371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f47372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f47373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f47374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f47375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f47376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f47377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f47378m;
    public final ObservableInt n;
    public final ObservableInt o;
    public final ObservableBoolean p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableField s;

    public a() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f47369d = mutableLiveData;
        this.f47370e = mutableLiveData;
        this.f47373h = new ObservableInt(0);
        this.f47374i = new ObservableField(-2);
        this.f47375j = new ObservableField();
        this.f47376k = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        this.f47377l = new ObservableField();
        this.f47378m = new ObservableField(TextColor.TEXT_COLOR_MED_EMPHASIS);
        this.n = new ObservableInt(0);
        this.o = new ObservableInt(i.dineout_error_placeholder);
        this.p = new ObservableBoolean(true);
        this.q = new ObservableField("Refresh");
        this.r = new ObservableField(ButtonType.Secondary);
        this.s = new ObservableField(Integer.valueOf(Color.parseColor("#FF02060C")));
    }

    public final MutableLiveData R3() {
        return this.f47370e;
    }

    public final void S3() {
        Function0 function0 = this.f47371f;
        if (function0 != null) {
            function0.invoke();
            return;
        }
        int i2 = this.f47372g + 1;
        this.f47372g = i2;
        Integer numValueOf = Integer.valueOf(i2);
        boolean zE = Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
        MutableLiveData mutableLiveData = this.f47369d;
        if (zE) {
            if (mutableLiveData != null) {
                mutableLiveData.setValue(numValueOf);
            }
        } else if (mutableLiveData != null) {
            mutableLiveData.postValue(numValueOf);
        }
    }
}
