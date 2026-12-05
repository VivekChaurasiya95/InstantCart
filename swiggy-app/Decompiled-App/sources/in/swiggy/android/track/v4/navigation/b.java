package in.swiggy.android.track.v4.navigation;

import android.os.Parcelable;
import androidx.lifecycle.MutableLiveData;
import com.squareup.wire.AnyMessage;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f66852a = new MutableLiveData();

    public final MutableLiveData a() {
        return this.f66852a;
    }

    public final void b(String str, AnyMessage anyMessage, Parcelable parcelable) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        this.f66852a.setValue(new in.swiggy.android.commons.utils.l(new i1(str, anyMessage, parcelable)));
    }
}
