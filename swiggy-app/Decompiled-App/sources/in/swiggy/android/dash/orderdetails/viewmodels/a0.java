package in.swiggy.android.dash.orderdetails.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f40882a;
    public final ObservableBoolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f40883c;

    public a0(ThemeType themeType, Function0 function0) {
        themeType.getClass();
        this.f40882a = function0;
        this.b = new ObservableBoolean(false);
        this.f40883c = new ObservableField(themeType);
    }
}
