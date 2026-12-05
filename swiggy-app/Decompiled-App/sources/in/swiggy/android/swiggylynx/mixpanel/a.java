package in.swiggy.android.swiggylynx.mixpanel;

import android.net.Uri;
import kotlin.Result;
import kotlin.k;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final String a(a aVar, String str) {
        Object failure;
        aVar.getClass();
        try {
            k kVar = Result.b;
            if (str == null) {
                str = "";
            }
            failure = Uri.parse(str).getPath();
            if (failure == null) {
                failure = "";
            }
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (String) (failure instanceof Result.Failure ? "" : failure);
    }
}
