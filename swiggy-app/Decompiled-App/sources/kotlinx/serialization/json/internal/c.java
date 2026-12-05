package kotlinx.serialization.json.internal;

import kotlin.Result;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f88648a;

    static {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            failure = property != null ? StringsKt.toIntOrNull(property) : null;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Integer num = (Integer) (failure instanceof Result.Failure ? null : failure);
        f88648a = num != null ? num.intValue() : 2097152;
    }
}
