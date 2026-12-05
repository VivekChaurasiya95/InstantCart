package kotlinx.serialization.json.internal;

import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.serialization.json.internal.JsonTreeReader", f = "JsonTreeReader.kt", l = {22}, m = "readObject", v = 2)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class JsonTreeReader$readObject$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.b f88633a;
    public t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedHashMap f88634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f88635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f88636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f88637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f88638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f88639h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeReader$readObject$2(t tVar, BaseContinuationImpl baseContinuationImpl) {
        super(baseContinuationImpl);
        this.f88638g = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f88637f = obj;
        this.f88639h |= Integer.MIN_VALUE;
        return t.a(this.f88638g, null, this);
    }
}
