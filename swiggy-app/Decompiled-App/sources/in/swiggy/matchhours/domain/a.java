package in.swiggy.matchhours.domain;

import in.swiggy.android.commons.utils.w;
import java.util.List;
import kotlin.Unit;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f85124a = new a();

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        w.n("MatchHourStatePollingUsecase", "Processed " + ((List) obj).size() + " events");
        return Unit.f87273a;
    }
}
