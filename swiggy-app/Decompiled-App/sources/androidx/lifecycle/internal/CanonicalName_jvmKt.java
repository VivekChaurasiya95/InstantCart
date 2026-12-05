package androidx.lifecycle.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.reflect.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\" \u0010\u0004\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0002\b\u0003\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lkotlin/reflect/c;", "", "getCanonicalName", "(Lkotlin/reflect/c;)Ljava/lang/String;", "canonicalName", "lifecycle-viewmodel-savedstate"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CanonicalName_jvmKt {
    public static final String getCanonicalName(c cVar) {
        if (cVar != null) {
            return ((f) cVar).e();
        }
        return null;
    }
}
