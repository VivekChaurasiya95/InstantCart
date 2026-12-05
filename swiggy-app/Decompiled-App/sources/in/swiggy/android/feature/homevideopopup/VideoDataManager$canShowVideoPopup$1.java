package in.swiggy.android.feature.homevideopopup;

import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.homevideopopup.VideoDataManager", f = "VideoDataManager.kt", l = {71}, m = "canShowVideoPopup", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VideoDataManager$canShowVideoPopup$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f49111a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f49112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f49113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f49114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f49115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f49116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f49117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f49118i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoDataManager$canShowVideoPopup$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f49117h = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49116g = obj;
        this.f49118i |= Integer.MIN_VALUE;
        return this.f49117h.a(0, null, this, false);
    }
}
