package in.swiggy.android.track.editreceiverdetails.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.track.editreceiverdetails.viewmodel.EditReceiverDetailsViewModel", f = "EditReceiverDetailsViewModel.kt", l = {516}, m = "showErrorSnack", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class EditReceiverDetailsViewModel$showErrorSnack$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f66340a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66341c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditReceiverDetailsViewModel$showErrorSnack$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f66340a = obj;
        this.f66341c |= Integer.MIN_VALUE;
        return b.R3(this.b, null, this);
    }
}
