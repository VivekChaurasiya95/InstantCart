package in.swiggy.android.food.databinding;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerState;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.view.ContextualTriggerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public final ContextualTriggerView w;
    public y x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        ContextualTriggerView contextualTriggerView = (ContextualTriggerView) z.x(gVar, view, 1, null, null)[0];
        this.w = contextualTriggerView;
        this.y = -1L;
        contextualTriggerView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((y) obj);
        return true;
    }

    public final void Z(y yVar) {
        this.x = yVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Function0 function0;
        Function0 function0M;
        Function1<? super ContextualTriggerState, Unit> function1;
        in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a aVar;
        String str;
        in.swiggy.android.contextualtriggerkit.models.a aVar2;
        in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a aVar3;
        String str2;
        in.swiggy.android.analytics.interfaces.a aVarQ4;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        y yVar = this.x;
        long j3 = 7 & j2;
        in.swiggy.android.analytics.interfaces.a aVar4 = null;
        if (j3 != 0) {
            long j4 = j2 & 6;
            if (j4 == 0 || yVar == null) {
                aVar3 = null;
                str2 = null;
                aVarQ4 = null;
            } else {
                aVar3 = yVar.d3;
                if (aVar3 == null) {
                    Intrinsics.l("contextualTriggerAnalyticsHandler");
                    throw null;
                }
                str2 = yVar.Y1;
                aVarQ4 = yVar.Q4();
            }
            in.swiggy.android.contextualtriggerkit.interfaces.a aVarV4 = yVar != null ? yVar.v4() : null;
            ObservableField observableFieldA = aVarV4 != null ? aVarV4.a() : null;
            R(0, observableFieldA);
            aVar2 = observableFieldA != null ? (in.swiggy.android.contextualtriggerkit.models.a) observableFieldA.e() : null;
            if (j4 == 0 || aVarV4 == null) {
                function0 = null;
                function0M = null;
                aVar4 = aVarQ4;
                str = str2;
                aVar = aVar3;
                function1 = null;
            } else {
                Function0 function0C = aVarV4.c();
                Function1<? super ContextualTriggerState, Unit> function1K = aVarV4.k();
                function0M = aVarV4.m();
                function0 = function0C;
                aVar4 = aVarQ4;
                str = str2;
                aVar = aVar3;
                function1 = function1K;
            }
        } else {
            function0 = null;
            function0M = null;
            function1 = null;
            aVar = null;
            str = null;
            aVar2 = null;
        }
        if ((j2 & 6) != 0) {
            coil3.network.g.X(this.w, aVar4);
            coil3.network.g.a0(this.w, function0);
            coil3.network.g.W(this.w, function0M);
            this.w.setOnStateChangeListener(function1);
            coil3.network.g.V(this.w, aVar, str);
        }
        if (j3 != 0) {
            this.w.setContextualTriggerData(aVar2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 4L;
        }
        C();
    }
}
