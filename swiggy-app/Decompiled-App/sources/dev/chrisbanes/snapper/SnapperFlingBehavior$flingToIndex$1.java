package dev.chrisbanes.snapper;

import androidx.compose.foundation.gestures.h1;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "dev.chrisbanes.snapper.SnapperFlingBehavior", f = "SnapperFlingBehavior.kt", l = {r.ERROR_CODE_IRCTC_VALIDATION_FAILURE, 416}, m = "flingToIndex")
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SnapperFlingBehavior$flingToIndex$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f27367a;
    public h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f27369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f27370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f27371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27372g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapperFlingBehavior$flingToIndex$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f27371f = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27370e = obj;
        this.f27372g |= Integer.MIN_VALUE;
        return this.f27371f.d(null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this);
    }
}
