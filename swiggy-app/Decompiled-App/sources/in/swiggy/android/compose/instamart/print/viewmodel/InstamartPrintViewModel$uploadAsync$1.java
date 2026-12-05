package in.swiggy.android.compose.instamart.print.viewmodel;

import in.swiggy.android.tejas.print.data.FileInfo;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.viewmodel.InstamartPrintViewModel", f = "InstamartPrintViewModel.kt", l = {345, 361, 362, 363, 365}, m = "uploadAsync", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartPrintViewModel$uploadAsync$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33640a;
    public FileInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.tejas.print.data.a0 f33641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.tejas.g f33642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f33643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f33644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33645g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintViewModel$uploadAsync$1(y yVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f33644f = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33643e = obj;
        this.f33645g |= Integer.MIN_VALUE;
        return y.S3(this.f33644f, 0, this);
    }
}
