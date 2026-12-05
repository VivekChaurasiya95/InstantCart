package in.swiggy.android.screenshotcapture.internal.store;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.screenshotcapture.internal.store.ScreenshotQueueRepository", f = "ScreenshotQueueRepository.kt", l = {222, 223, 224}, m = "deleteEntries", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenshotQueueRepository$deleteEntries$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f63137a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f63138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f63139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f63140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f63141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f63142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f63143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f63144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f63145j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotQueueRepository$deleteEntries$1(i iVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63144i = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63143h = obj;
        this.f63145j |= Integer.MIN_VALUE;
        return this.f63144i.b(null, this);
    }
}
