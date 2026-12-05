package in.swiggy.android.widget.list.paging;

import java.util.Map;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f74700a;

    public r(q qVar) {
        qVar.getClass();
        this.f74700a = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(s sVar, ContinuationImpl continuationImpl) {
        WidgetListPageSourceAdapter$load$1 widgetListPageSourceAdapter$load$1;
        a0 a0Var;
        boolean z;
        String strA;
        if (continuationImpl instanceof WidgetListPageSourceAdapter$load$1) {
            widgetListPageSourceAdapter$load$1 = (WidgetListPageSourceAdapter$load$1) continuationImpl;
            int i2 = widgetListPageSourceAdapter$load$1.f74626c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                widgetListPageSourceAdapter$load$1.f74626c = i2 - Integer.MIN_VALUE;
            } else {
                widgetListPageSourceAdapter$load$1 = new WidgetListPageSourceAdapter$load$1(this, continuationImpl);
            }
        } else {
            widgetListPageSourceAdapter$load$1 = new WidgetListPageSourceAdapter$load$1(this, continuationImpl);
        }
        Object objA = widgetListPageSourceAdapter$load$1.f74625a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = widgetListPageSourceAdapter$load$1.f74626c;
        if (i3 == 0) {
            kotlin.l.b(objA);
            a0 a0Var2 = sVar.f74702c;
            widgetListPageSourceAdapter$load$1.f74626c = 1;
            objA = this.f74700a.a(a0Var2, widgetListPageSourceAdapter$load$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objA);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objA;
        if (!(fVar instanceof in.swiggy.android.tejas.h)) {
            if (fVar instanceof in.swiggy.android.tejas.g) {
                return new t((in.swiggy.android.tejas.g) fVar);
            }
            androidx.work.impl.model.p.j();
            return null;
        }
        in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c();
        in.swiggy.android.tejas.feature.home.model.m mVarG = lVar.g();
        if (mVarG != null) {
            String strB = mVarG.b();
            in.swiggy.android.tejas.feature.listing.pagination.model.a aVarD = mVarG.d();
            Map extras = aVarD != null ? aVarD.getExtras() : null;
            Long lC = mVarG.c();
            in.swiggy.android.tejas.feature.listing.pagination.model.a aVarD2 = mVarG.d();
            if (aVarD2 == null || (strA = aVarD2.getNextEndPoint()) == null) {
                strA = mVarG.a();
            }
            a0Var = new a0(strB, strA, extras, lC);
        } else {
            a0Var = null;
        }
        if (mVarG == null || !mVarG.f()) {
            z = false;
        } else {
            String str = a0Var != null ? a0Var.f74639a : null;
            if (str == null || StringsKt.T(str)) {
                z = false;
            } else {
                z = true;
            }
        }
        return new u(lVar.i(), z ? a0Var : null, !z, mVarG != null ? new Integer(mVarG.e()) : null, lVar);
    }
}
