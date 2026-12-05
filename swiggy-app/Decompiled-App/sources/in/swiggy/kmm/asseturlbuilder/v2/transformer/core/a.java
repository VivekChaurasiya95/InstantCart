package in.swiggy.kmm.asseturlbuilder.v2.transformer.core;

import kotlin.Result;
import kotlin.k;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f84740a = new Regex("(?:%[0-9A-Fa-f]{2})+");

    public static String a(String str) {
        Object failure;
        try {
            k kVar = Result.b;
            failure = f84740a.g(str, ImageAssetId$decodedQueryComponent$1$1.b);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = str;
        if (!(failure instanceof Result.Failure)) {
            obj = failure;
        }
        return (String) obj;
    }

    public static boolean b(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return true;
        }
        if ('a' > c2 || c2 >= 'g') {
            return 'A' <= c2 && c2 < 'G';
        }
        return true;
    }
}
