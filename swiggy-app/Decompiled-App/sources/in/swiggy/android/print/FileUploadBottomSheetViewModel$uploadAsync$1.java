package in.swiggy.android.print;

import in.swiggy.android.tejas.print.data.FileInfo;
import in.swiggy.android.tejas.print.data.a0;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.FileUploadBottomSheetViewModel", f = "FileUploadBottomSheetViewModel.kt", l = {317, 350, 352, 356, 366}, m = "uploadAsync", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FileUploadBottomSheetViewModel$uploadAsync$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62277a;
    public FileInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a0 f62278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.tejas.g f62279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f62280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f62281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f62282g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUploadBottomSheetViewModel$uploadAsync$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f62281f = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f62280e = obj;
        this.f62282g |= Integer.MIN_VALUE;
        return o.S3(this.f62281f, 0, this);
    }
}
