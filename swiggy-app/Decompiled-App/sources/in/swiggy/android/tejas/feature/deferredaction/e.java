package in.swiggy.android.tejas.feature.deferredaction;

import android.net.Uri;
import androidx.work.impl.model.p;
import kotlin.Result;
import kotlin.k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    public static final String ACTION_QUERY_PARAM = "deferred_action";

    @NotNull
    public static final e INSTANCE = new e();

    private e() {
    }

    public static d a(String str) {
        Object failure;
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        try {
            k kVar = Result.b;
            failure = Uri.parse(str);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Uri uri = (Uri) failure;
        if (uri == null || (queryParameter = uri.getQueryParameter(ACTION_QUERY_PARAM)) == null) {
            return null;
        }
        int iHashCode = queryParameter.hashCode();
        if (iHashCode == -1199374138) {
            if (!queryParameter.equals("add_meal_to_cart") || (queryParameter2 = uri.getQueryParameter("deferred_action_add_meal_to_cart_meal_id")) == null) {
                return null;
            }
            if (StringsKt.T(queryParameter2)) {
                queryParameter2 = null;
            }
            if (queryParameter2 != null) {
                return new a(queryParameter2);
            }
            return null;
        }
        if (iHashCode != 756268418 || !queryParameter.equals("show_meal_pdp") || (queryParameter3 = uri.getQueryParameter("deferred_action_show_meal_pdp_meal_id")) == null) {
            return null;
        }
        if (StringsKt.T(queryParameter3)) {
            queryParameter3 = null;
        }
        if (queryParameter3 != null) {
            return new c(queryParameter3);
        }
        return null;
    }

    public static String b(String str, d dVar) {
        String strB;
        if (str == null || StringsKt.T(str)) {
            return str == null ? "" : str;
        }
        boolean z = dVar instanceof a;
        if (z) {
            strB = ((a) dVar).b();
        } else {
            if (!(dVar instanceof c)) {
                p.j();
                return null;
            }
            strB = ((c) dVar).b();
        }
        if (StringsKt.T(strB)) {
            return str;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter(ACTION_QUERY_PARAM, dVar.a());
        if (z) {
            builderAppendQueryParameter.appendQueryParameter("deferred_action_add_meal_to_cart_meal_id", ((a) dVar).b());
        } else {
            if (!(dVar instanceof c)) {
                p.j();
                return null;
            }
            builderAppendQueryParameter.appendQueryParameter("deferred_action_show_meal_pdp_meal_id", ((c) dVar).b());
        }
        String string = builderAppendQueryParameter.build().toString();
        string.getClass();
        return string;
    }
}
