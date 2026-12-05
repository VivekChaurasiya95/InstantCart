package in.swiggy.android.track.utils;

import com.google.android.gms.maps.model.e;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.utils.TrackServiceUtils", f = "TrackServiceUtils.kt", l = {472}, m = "processDirectionsSuccessResponseUtil", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TrackServiceUtils$processDirectionsSuccessResponseUtil$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.koordinates.compass.directions.data.a f66400a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f66401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f66402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f66403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f66404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f66405g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackServiceUtils$processDirectionsSuccessResponseUtil$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f66404f = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f66403e = obj;
        this.f66405g |= Integer.MIN_VALUE;
        return this.f66404f.f(null, 0L, null, null, null, this);
    }
}
