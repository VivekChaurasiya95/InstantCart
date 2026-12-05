package in.swiggy.android.tejas.feature.menu.repository.impl;

import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.android.tejas.feature.menu.f;
import in.swiggy.android.tejas.feature.menu.search.PostableSearchRequest;
import java.util.Map;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.feature.menu.repository.interfaces.a {

    @NotNull
    private final f menuApiManager;

    public a(f fVar) {
        this.menuApiManager = fVar;
    }

    public final Object a(double d2, double d3, Object obj, String str, SuspendLambda suspendLambda) {
        return this.menuApiManager.a("CROSS_SELL_TABLE", d2, d3, obj, str, suspendLambda);
    }

    public final Object b(String str, boolean z, double d2, double d3, String str2, PostableMenuRequest postableMenuRequest, Map map, d dVar) {
        return this.menuApiManager.b(z, d2, d3, str, postableMenuRequest, str2, map, (ContinuationImpl) dVar);
    }

    public final Object c(String str, boolean z, double d2, double d3, String str2, PostableMenuRequest postableMenuRequest, d dVar) {
        return this.menuApiManager.c(str, z, d2, d3, str2, postableMenuRequest, (ContinuationImpl) dVar);
    }

    public final Object d(PostableSearchRequest postableSearchRequest, double d2, double d3, String str, d dVar) {
        return this.menuApiManager.d(postableSearchRequest, d2, d3, str, (ContinuationImpl) dVar);
    }
}
