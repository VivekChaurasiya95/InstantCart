package in.swiggy.android.track.v4.viewmodels;

import in.swiggy.android.track.models.TrackRefreshType;
import in.swiggy.android.track.v4.navigation.e0;
import in.swiggy.android.track.v4.network.TrackDlmUpdateRequest;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.TrackOrderFragmentV4ViewModel$updateDlmIssue$2", f = "TrackOrderFragmentV4ViewModel.kt", l = {2481}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TrackOrderFragmentV4ViewModel$updateDlmIssue$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67445a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TrackDlmUpdateRequest f67446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f67447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackOrderFragmentV4ViewModel$updateDlmIssue$2(p pVar, TrackDlmUpdateRequest trackDlmUpdateRequest, ArrayList arrayList, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f67446c = trackDlmUpdateRequest;
        this.f67447d = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackOrderFragmentV4ViewModel$updateDlmIssue$2(this.b, this.f67446c, this.f67447d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackOrderFragmentV4ViewModel$updateDlmIssue$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67445a;
        ArrayList arrayList = this.f67447d;
        TrackDlmUpdateRequest trackDlmUpdateRequest = this.f67446c;
        p pVar = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                in.swiggy.android.track.v4.repository.a aVar = pVar.r2;
                if (aVar == null) {
                    Intrinsics.l("trackDlmRepository");
                    throw null;
                }
                this.f67445a = 1;
                obj = aVar.a(trackDlmUpdateRequest, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            in.swiggy.android.track.v4.repository.d dVar = (in.swiggy.android.track.v4.repository.d) obj;
            if (!Intrinsics.e(trackDlmUpdateRequest.getOrderId(), pVar.f67600e.f66964a)) {
                Unit unit = Unit.f87273a;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((in.swiggy.android.track.v4.viewmodels.widgetvm.q) it.next()).Y3(null);
                }
                return unit;
            }
            if (dVar instanceof in.swiggy.android.track.v4.repository.c) {
                String str = ((in.swiggy.android.track.v4.repository.c) dVar).f66963a;
                if (str != null) {
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str != null) {
                        pVar.b2.setValue(new in.swiggy.android.commons.utils.l(new e0(str)));
                        pVar.j4().a(pVar.j4().s("track_v4", "impression-toaster", trackDlmUpdateRequest.getOrderId(), 9999, "-", o0.b(new Pair("message", str))));
                    }
                }
                p.C4(pVar, TrackRefreshType.SILENT_REFRESH, false, null, 6);
            } else {
                if (!(dVar instanceof in.swiggy.android.track.v4.repository.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                pVar.R4(trackDlmUpdateRequest.getOrderId());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((in.swiggy.android.track.v4.viewmodels.widgetvm.q) it2.next()).Y3(null);
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((in.swiggy.android.track.v4.viewmodels.widgetvm.q) it3.next()).Y3(null);
            }
            throw th;
        }
    }
}
