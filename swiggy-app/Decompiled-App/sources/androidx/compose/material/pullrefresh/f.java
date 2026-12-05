package androidx.compose.material.pullrefresh;

import androidx.compose.ui.unit.q;
import com.facebook.appevents.codeless.i;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f5843a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5844c;

    public f(Function1 function1, Function2 function2, boolean z) {
        this.f5843a = function1;
        this.b = function2;
        this.f5844c = z;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long C(int i2, long j2) {
        if (!this.f5844c || i2 != 1) {
            return 0L;
        }
        int i3 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i3) >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0L;
        }
        float fFloatValue = ((Number) ((PullRefreshKt$pullRefresh$1) this.f5843a).invoke(Float.valueOf(Float.intBitsToFloat(i3)))).floatValue();
        return (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue)) & 4294967295L);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long R(int i2, long j2, long j3) {
        if (!this.f5844c || i2 != 1) {
            return 0L;
        }
        int i3 = (int) (j3 & 4294967295L);
        if (Float.intBitsToFloat(i3) <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(((Number) ((PullRefreshKt$pullRefresh$1) this.f5843a).invoke(Float.valueOf(Float.intBitsToFloat(i3)))).floatValue())) & 4294967295L) | (Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object z0(long j2, kotlin.coroutines.d dVar) {
        PullRefreshNestedScrollConnection$onPreFling$1 pullRefreshNestedScrollConnection$onPreFling$1;
        if (dVar instanceof PullRefreshNestedScrollConnection$onPreFling$1) {
            pullRefreshNestedScrollConnection$onPreFling$1 = (PullRefreshNestedScrollConnection$onPreFling$1) dVar;
            int i2 = pullRefreshNestedScrollConnection$onPreFling$1.f5826c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pullRefreshNestedScrollConnection$onPreFling$1.f5826c = i2 - Integer.MIN_VALUE;
            } else {
                pullRefreshNestedScrollConnection$onPreFling$1 = new PullRefreshNestedScrollConnection$onPreFling$1(this, (ContinuationImpl) dVar);
            }
        } else {
            pullRefreshNestedScrollConnection$onPreFling$1 = new PullRefreshNestedScrollConnection$onPreFling$1(this, (ContinuationImpl) dVar);
        }
        Object objInvoke = pullRefreshNestedScrollConnection$onPreFling$1.f5825a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = pullRefreshNestedScrollConnection$onPreFling$1.f5826c;
        if (i3 == 0) {
            l.b(objInvoke);
            Float f2 = new Float(q.d(j2));
            pullRefreshNestedScrollConnection$onPreFling$1.f5826c = 1;
            objInvoke = ((PullRefreshKt$pullRefresh$2) this.b).invoke(f2, pullRefreshNestedScrollConnection$onPreFling$1);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objInvoke);
        }
        return new q(i.k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Number) objInvoke).floatValue()));
    }
}
