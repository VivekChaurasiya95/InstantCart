package androidx.room;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.RoomTrackingLiveData", f = "RoomTrackingLiveData.android.kt", l = {82}, m = "refresh")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class RoomTrackingLiveData$refresh$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f11619a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f11620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f11621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11622e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomTrackingLiveData$refresh$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f11621d = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11620c = obj;
        this.f11622e |= Integer.MIN_VALUE;
        return o.a(this.f11621d, this);
    }
}
