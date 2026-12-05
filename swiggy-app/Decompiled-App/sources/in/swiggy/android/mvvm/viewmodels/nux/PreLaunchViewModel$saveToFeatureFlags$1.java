package in.swiggy.android.mvvm.viewmodels.nux;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.nux.PreLaunchViewModel", f = "PreLaunchViewModel.kt", l = {269, 276}, m = "saveToFeatureFlags", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PreLaunchViewModel$saveToFeatureFlags$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f58149a;
    public Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f58150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f58152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f58153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f58154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f58155h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreLaunchViewModel$saveToFeatureFlags$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f58154g = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f58153f = obj;
        this.f58155h |= Integer.MIN_VALUE;
        return this.f58154g.T3(null, this);
    }
}
