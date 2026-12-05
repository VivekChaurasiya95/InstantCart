package in.swiggy.android.dodigitalmenu.repository;

import androidx.navigation3.ui.j;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dodigitalmenu.repository.DoDigitalMenuRepository$fireQrScan$$inlined$map$1$2", f = "DoDigitalMenuRepository.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DoDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f46042a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f46043c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuRepository$fireQrScan$$inlined$map$1$2$1(j jVar, d dVar) {
        super(dVar);
        this.f46043c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46042a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f46043c.emit(null, this);
    }
}
