package androidx.compose.ui.text.font;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.ui.text.font.AsyncFontListLoader", f = "FontListFontFamilyTypefaceAdapter.kt", l = {281, 295}, m = "load", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AsyncFontListLoader$load$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f8405a;
    public b0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f8409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8410g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncFontListLoader$load$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f8409f = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f8408e = obj;
        this.f8410g |= Integer.MIN_VALUE;
        return this.f8409f.b(this);
    }
}
