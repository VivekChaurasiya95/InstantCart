package in.swiggy.android.irctc.header;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55322a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f55323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f55324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f55325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f55326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f55327g;

    public e(String str, int i2, String str2, String str3, boolean z, String str4, Function1 function1) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f55322a = str;
        this.b = i2;
        this.f55323c = function1;
        this.f55324d = new ObservableField(str2);
        this.f55325e = new ObservableField(str3);
        this.f55326f = new ObservableField(str4);
        this.f55327g = new ObservableBoolean(z);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
