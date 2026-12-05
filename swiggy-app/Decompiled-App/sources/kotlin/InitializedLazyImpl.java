package kotlin;

import java.io.Serializable;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/InitializedLazyImpl;", "T", "Lkotlin/Lazy;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InitializedLazyImpl<T> implements Lazy<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f87262a;

    public InitializedLazyImpl(Object obj) {
        this.f87262a = obj;
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public final Object getF87262a() {
        return this.f87262a;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return true;
    }

    public final String toString() {
        return String.valueOf(this.f87262a);
    }
}
