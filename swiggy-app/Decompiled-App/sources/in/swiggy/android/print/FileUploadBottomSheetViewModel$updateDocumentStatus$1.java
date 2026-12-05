package in.swiggy.android.print;

import in.swiggy.android.tejas.print.data.BatchValidateDocument;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.FileUploadBottomSheetViewModel", f = "FileUploadBottomSheetViewModel.kt", l = {777}, m = "updateDocumentStatus", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FileUploadBottomSheetViewModel$updateDocumentStatus$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62269a;
    public DocumentUploadStatus.Status b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f62270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f62271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BatchValidateDocument f62272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f62273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f62274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f62275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f62276i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUploadBottomSheetViewModel$updateDocumentStatus$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f62275h = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f62274g = obj;
        this.f62276i |= Integer.MIN_VALUE;
        return this.f62275h.Z3(0, null, null, null, null, this);
    }
}
