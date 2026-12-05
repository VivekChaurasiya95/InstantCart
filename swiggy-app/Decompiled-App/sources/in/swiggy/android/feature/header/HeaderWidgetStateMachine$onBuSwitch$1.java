package in.swiggy.android.feature.header;

import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.header.HeaderWidgetStateMachine", f = "HeaderWidgetStateMachine.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR}, m = "onBuSwitch", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HeaderWidgetStateMachine$onBuSwitch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BusinessLine f48879a;
    public in.swiggy.android.tejas.feature.header.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f48880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f48881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48882e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderWidgetStateMachine$onBuSwitch$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f48881d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48880c = obj;
        this.f48882e |= Integer.MIN_VALUE;
        return this.f48881d.e(null, this);
    }
}
