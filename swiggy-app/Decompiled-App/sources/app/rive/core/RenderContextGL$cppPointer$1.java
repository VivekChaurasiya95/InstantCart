package app.rive.core;

import app.rive.RiveShutdownException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public /* synthetic */ class RenderContextGL$cppPointer$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public RenderContextGL$cppPointer$1(Object obj) {
        super(1, obj, RenderContextGL.class, "dispose", "dispose(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws RiveShutdownException {
        invoke(((Number) obj).longValue());
        return Unit.f87273a;
    }

    public final void invoke(long j2) throws RiveShutdownException {
        ((RenderContextGL) this.receiver).dispose(j2);
    }
}
