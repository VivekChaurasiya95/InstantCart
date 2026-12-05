package in.swiggy.android.instamart_widgets.featuredproducts;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f54578a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f54579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f54580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f54581e;

    public o(String str, String str2, String str3, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        this.f54578a = str;
        this.b = str3;
        this.f54579c = z;
        this.f54580d = z2;
        String string = StringsKt.u0(str2).toString();
        if (string.length() == 0) {
            string = "";
        } else if (!x.x(string, "https://", true) && !x.x(string, "http://", true)) {
            String strZ0 = StringsKt.z0(string, IOUtils.DIR_SEPARATOR_UNIX);
            in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
            string = in.swiggy.android.commons.utils.imageutil.g.k(BusinessLine.Instamart, strZ0);
        }
        this.f54581e = string;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
    }
}
