package in.swiggy.android.compose.instamart.print.viewmodel;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.viewmodel.InstamartPrintPreviewViewModel", f = "InstamartPrintPreviewViewModel.kt", l = {373}, m = "fetchDataAndUpdateUI", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartPrintPreviewViewModel$fetchDataAndUpdateUI$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Collection f33595a;
    public j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f33596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f33598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33599f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintPreviewViewModel$fetchDataAndUpdateUI$1(k kVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f33598e = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33597d = obj;
        this.f33599f |= Integer.MIN_VALUE;
        return this.f33598e.W3(null, null, null, this);
    }
}
