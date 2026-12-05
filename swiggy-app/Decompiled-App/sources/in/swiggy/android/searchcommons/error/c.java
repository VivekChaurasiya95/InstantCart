package in.swiggy.android.searchcommons.error;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.searchcommons.l;
import in.swiggy.android.viewmodelfactoryutils.f;
import in.swiggy.android.viewmodelfactoryutils.h;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public class c extends f {
    public final String u;
    public final b v;
    public final boolean w;
    public String x;
    public final ObservableBoolean y;

    public c(String str) {
        super(h.error_generic, null);
        this.u = str;
        this.v = new b(h.error_generic);
        boolean z = false;
        if (str != null && (!StringsKt.T(str))) {
            z = true;
        }
        this.w = z;
        this.y = new ObservableBoolean(true);
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.f, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.w) {
            this.x = this.s.d(l.search_no_match_found, this.u);
        }
    }

    public c() {
        this(null);
    }
}
