package in.swiggy.android.print;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.FileUploadBottomSheetViewModel", f = "FileUploadBottomSheetViewModel.kt", l = {453}, m = "processValidationResults", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FileUploadBottomSheetViewModel$processValidationResults$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f62260a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f62262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f62263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f62264f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUploadBottomSheetViewModel$processValidationResults$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f62263e = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f62262d = obj;
        this.f62264f |= Integer.MIN_VALUE;
        return this.f62263e.W3(null, null, this);
    }
}
