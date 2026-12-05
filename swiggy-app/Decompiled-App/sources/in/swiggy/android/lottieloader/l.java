package in.swiggy.android.lottieloader;

import android.os.CountDownTimer;
import android.widget.ImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f55614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f55615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f55616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f55617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f55618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f55619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f55620j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f55621k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f55622l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f55623m;
    public final ObservableBoolean n;
    public final ArrayList o;
    public int p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableField s;
    public CountDownTimer t;

    public l(h hVar, int i2, boolean z) {
        this.f55614d = hVar;
        this.f55615e = i2;
        this.f55616f = z;
        this.f55617g = new ObservableField();
        this.f55618h = new ObservableField();
        this.f55619i = new ObservableField(-1);
        this.f55620j = new ObservableBoolean(false);
        this.f55621k = new ObservableBoolean(false);
        this.f55622l = new ObservableBoolean(false);
        this.f55623m = new ObservableBoolean(false);
        this.n = new ObservableBoolean(false);
        this.o = new ArrayList();
        this.q = new ObservableField();
        this.r = new ObservableField();
        this.s = new ObservableField(ImageView.ScaleType.CENTER_CROP);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void M3() {
        this.n.f(true);
    }

    public final ObservableBoolean R3() {
        return this.f55623m;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.f55616f) {
            this.s.f(ImageView.ScaleType.FIT_CENTER);
        }
        h hVar = this.f55614d;
        if (hVar != null) {
            String str = hVar.b;
            ObservableBoolean observableBoolean = this.f55620j;
            if (str != null) {
                int length = str.length();
                ObservableBoolean observableBoolean2 = this.f55621k;
                if (length > 0) {
                    this.f55617g.f(str);
                    observableBoolean.f(true);
                    observableBoolean2.f(false);
                } else {
                    observableBoolean.f(false);
                    observableBoolean2.f(true);
                }
            } else {
                observableBoolean.f(false);
            }
            this.f55619i.f(Integer.valueOf(this.f55615e));
            List list = hVar.f55608c;
            if (list == null || list.isEmpty()) {
                return;
            }
            List list2 = hVar.f55608c;
            ArrayList arrayList = this.o;
            if (list2 != null) {
                arrayList.addAll(list2);
                Collections.shuffle(arrayList);
                int size = arrayList.size();
                ObservableBoolean observableBoolean3 = this.f55622l;
                if (size != 0) {
                    observableBoolean3.f(true);
                } else {
                    observableBoolean3.f(false);
                }
            }
            this.p = 1;
            this.q.f(arrayList.get(0));
            int i2 = hVar.f55609d;
            if (i2 != 0) {
                this.t = new com.wibmo.threeds2.sdk.ui.g(this, ((long) i2) * 1000, 2).start();
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.n.f(true);
        super.onCleared();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        CountDownTimer countDownTimer = this.t;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.n.f(true);
    }

    public /* synthetic */ l() {
        this(null, -1, false);
    }
}
