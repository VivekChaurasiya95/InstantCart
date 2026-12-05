package in.swiggy.koordinates.compass.impl;

import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.h1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.koordinates.compass.impl.AndroidGoogleGpsProvider", f = "AndroidGoogleGpsProvider.kt", l = {53, 142, 217, 218}, m = "getCurrentGpsLocation", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AndroidGoogleGpsProvider$getCurrentGpsLocation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.dataModels.b f84938a;
    public com.google.android.gms.tasks.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f84939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CurrentLocationRequest f84940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LocationRequest f84941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Task f84942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Task f84943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h1 f84944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f84945i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f84946j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f84947k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f84948l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b f84949m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidGoogleGpsProvider$getCurrentGpsLocation$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f84949m = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f84948l = obj;
        this.n |= Integer.MIN_VALUE;
        return this.f84949m.d(null, this);
    }
}
