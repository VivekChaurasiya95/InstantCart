package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/SynchronizedLazyImpl;", "T", "Lkotlin/Lazy;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "writeReplace", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SynchronizedLazyImpl<T> implements Lazy<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function0 f87269a;
    public volatile Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f87270c;

    public SynchronizedLazyImpl(Object obj, Function0 function0) {
        function0.getClass();
        this.f87269a = function0;
        this.b = x.f87600a;
        this.f87270c = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getF87262a());
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: getValue */
    public final Object getF87262a() {
        Object objInvoke;
        Object obj = this.b;
        x xVar = x.f87600a;
        if (obj != xVar) {
            return obj;
        }
        synchronized (this.f87270c) {
            objInvoke = this.b;
            if (objInvoke == xVar) {
                Function0 function0 = this.f87269a;
                function0.getClass();
                objInvoke = function0.invoke();
                this.b = objInvoke;
                this.f87269a = null;
            }
        }
        return objInvoke;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this.b != x.f87600a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getF87262a()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ SynchronizedLazyImpl(Function0 function0, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 2) != 0 ? null : obj, function0);
    }
}
