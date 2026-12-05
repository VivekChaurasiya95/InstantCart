package in.swiggy.android.feature.bottombar;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.mndutils.enums.L1BottomBarState;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f47761c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f47760a = new ObservableBoolean(false);
    public final ObservableBoolean b = new ObservableBoolean(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f47762d = new ObservableBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f47763e = new ObservableField(L1BottomBarState.Deactivated);

    public a() {
        Integer num = 2;
        this.f47761c = new ObservableInt((int) TypedValue.applyDimension(1, num.floatValue(), Resources.getSystem().getDisplayMetrics()));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
