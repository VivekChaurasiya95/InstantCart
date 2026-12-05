package in.swiggy.android.searchresults.error;

import in.swiggy.android.instamart_widgets_kit.b;
import in.swiggy.android.viewmodelfactoryutils.f;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends f {
    public final Function0 u;

    public a(Function0 function0) {
        super(b.gradient_white_to_transparent, "");
        this.u = function0;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.f, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.u.invoke();
    }
}
