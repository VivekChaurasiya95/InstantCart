package in.swiggy.android.widget.instamart.item.kit.transformer;

import android.net.Uri;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.commons.utils.urltransformer.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f74445a = new a();

    @Override // in.swiggy.android.commons.utils.urltransformer.a
    public final Uri b(Uri uri) {
        String string;
        if (uri != null && (string = uri.toString()) != null) {
            if (StringsKt.K(string, "n-vw_small", false)) {
                string = x.t(string, "n-vw_small", "n-vw_medium", false);
            } else if (StringsKt.K(string, "n-vw_medium", false)) {
                string = x.t(string, "n-vw_medium", "n-vw_large", false);
            } else if (StringsKt.K(string, "n-vw_larger", false)) {
                string = x.t(string, "n-vw_larger", "n-vw_xlarge", false);
            } else if (StringsKt.K(string, "n-vw_large", false)) {
                string = x.t(string, "n-vw_large", "n-vw_larger", false);
            } else if (StringsKt.K(string, "n-vw_xlarge", false)) {
                string = x.t(string, "n-vw_xlarge", "n-vw_wide", false);
            } else if (StringsKt.K(string, "n-vw_wider", false)) {
                string = x.t(string, "n-vw_wider", "n-vw_xwide", false);
            } else if (StringsKt.K(string, "n-vw_wide", false)) {
                string = x.t(string, "n-vw_wide", "n-vw_wider", false);
            }
            Uri uri2 = Uri.parse(x.t(x.t(string, "n-vq_auto,", "", false), "n-vq_eco,", "", false));
            if (uri2 != null) {
                return uri2;
            }
        }
        return uri;
    }
}
