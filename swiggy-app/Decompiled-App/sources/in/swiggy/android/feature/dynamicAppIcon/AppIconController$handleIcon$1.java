package in.swiggy.android.feature.dynamicAppIcon;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dynamicAppIcon.AppIconController", f = "AppIconController.kt", l = {647}, m = "handleIcon", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AppIconController$handleIcon$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f48582a;
    public kotlinx.coroutines.sync.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f48583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f48584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f48585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f48586f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconController$handleIcon$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f48585e = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48584d = obj;
        this.f48586f |= Integer.MIN_VALUE;
        return this.f48585e.j(null, false, this);
    }
}
