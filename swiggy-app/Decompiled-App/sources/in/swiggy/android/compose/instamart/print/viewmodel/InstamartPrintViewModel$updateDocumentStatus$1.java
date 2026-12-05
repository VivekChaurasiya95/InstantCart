package in.swiggy.android.compose.instamart.print.viewmodel;

import in.swiggy.android.print.DocumentUploadStatus;
import in.swiggy.android.tejas.print.data.BatchValidateDocument;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.viewmodel.InstamartPrintViewModel", f = "InstamartPrintViewModel.kt", l = {824}, m = "updateDocumentStatus", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartPrintViewModel$updateDocumentStatus$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33632a;
    public DocumentUploadStatus.Status b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f33633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f33634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BatchValidateDocument f33635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f33636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f33637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y f33638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33639i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintViewModel$updateDocumentStatus$1(y yVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f33638h = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33637g = obj;
        this.f33639i |= Integer.MIN_VALUE;
        return this.f33638h.j4(0, null, null, null, null, this);
    }
}
