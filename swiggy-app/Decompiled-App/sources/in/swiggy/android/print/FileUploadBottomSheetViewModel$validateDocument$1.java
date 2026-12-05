package in.swiggy.android.print;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.FileUploadBottomSheetViewModel", f = "FileUploadBottomSheetViewModel.kt", l = {419, 425, 428, 430}, m = "validateDocument", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FileUploadBottomSheetViewModel$validateDocument$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f62290a;
    public Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f62291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f62292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f62293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f62294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f62295g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUploadBottomSheetViewModel$validateDocument$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f62294f = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f62293e = obj;
        this.f62295g |= Integer.MIN_VALUE;
        return this.f62294f.c4(this);
    }
}
