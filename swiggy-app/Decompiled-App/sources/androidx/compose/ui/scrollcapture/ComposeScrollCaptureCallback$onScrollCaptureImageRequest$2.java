package androidx.compose.ui.scrollcapture;

import androidx.compose.ui.unit.l;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback", f = "ComposeScrollCaptureCallback.android.kt", l = {134, 137}, m = "onScrollCaptureImageRequest", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8192a;
    public l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f8196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8197g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f8196f = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8195e = obj;
        this.f8197g |= Integer.MIN_VALUE;
        return a.a(this.f8196f, null, null, this);
    }
}
