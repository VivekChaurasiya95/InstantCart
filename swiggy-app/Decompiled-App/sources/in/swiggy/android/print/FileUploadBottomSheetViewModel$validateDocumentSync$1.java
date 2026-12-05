package in.swiggy.android.print;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.FileUploadBottomSheetViewModel", f = "FileUploadBottomSheetViewModel.kt", l = {628}, m = "validateDocumentSync", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FileUploadBottomSheetViewModel$validateDocumentSync$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62296a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62297c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUploadBottomSheetViewModel$validateDocumentSync$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f62296a = obj;
        this.f62297c |= Integer.MIN_VALUE;
        return this.b.d4(null, this);
    }
}
