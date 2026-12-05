package in.swiggy.android.commonapp.search.compose.suggestion;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.search.c f31768a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.s f31769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.searchcommons.emoji.a f31770d;

    public e0(in.swiggy.android.tejas.feature.search.c cVar, z zVar, in.swiggy.android.searchcommons.emoji.a aVar) {
        zVar.getClass();
        aVar.getClass();
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.f31768a = cVar;
        this.b = zVar;
        this.f31769c = sVar;
        this.f31770d = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object a(in.swiggy.android.compose.search.suggestion.c0 c0Var, ContinuationImpl continuationImpl) {
        TejasSearchSuggestionGatewayImpl$getSuggestions$1 tejasSearchSuggestionGatewayImpl$getSuggestions$1;
        String str;
        z zVar = this.b;
        if (continuationImpl instanceof TejasSearchSuggestionGatewayImpl$getSuggestions$1) {
            tejasSearchSuggestionGatewayImpl$getSuggestions$1 = (TejasSearchSuggestionGatewayImpl$getSuggestions$1) continuationImpl;
            int i2 = tejasSearchSuggestionGatewayImpl$getSuggestions$1.f31744c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tejasSearchSuggestionGatewayImpl$getSuggestions$1.f31744c = i2 - Integer.MIN_VALUE;
            } else {
                tejasSearchSuggestionGatewayImpl$getSuggestions$1 = new TejasSearchSuggestionGatewayImpl$getSuggestions$1(this, continuationImpl);
            }
        } else {
            tejasSearchSuggestionGatewayImpl$getSuggestions$1 = new TejasSearchSuggestionGatewayImpl$getSuggestions$1(this, continuationImpl);
        }
        Object objN = tejasSearchSuggestionGatewayImpl$getSuggestions$1.f31743a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = tejasSearchSuggestionGatewayImpl$getSuggestions$1.f31744c;
        String str2 = null;
        try {
            if (i3 == 0) {
                kotlin.l.b(objN);
                in.swiggy.android.tejas.feature.search.c cVar = this.f31768a;
                in.swiggy.android.compose.search.contract.n nVar = c0Var.f37566c;
                String str3 = c0Var.f37565a;
                double d2 = nVar.f36073a;
                double d3 = nVar.b;
                zVar.getClass();
                in.swiggy.android.searchcommons.emoji.a aVar = this.f31770d;
                if (aVar != null) {
                    str3.getClass();
                    String strA = aVar.a(str3, true);
                    str = strA == null ? str3 : strA;
                }
                String str4 = c0Var.b;
                List list = zVar.f31816a;
                String str5 = c0Var.f37567d;
                if (str5 == null) {
                    str5 = null;
                }
                if (str5 != null && str5.length() != 0) {
                    str2 = str5;
                }
                in.swiggy.android.tejas.feature.search.request.suggestions.a aVar2 = new in.swiggy.android.tejas.feature.search.request.suggestions.a(str, str4, "FOOD", null, null, str2, list);
                int i4 = in.swiggy.android.tejas.feature.search.c.f66149a;
                io.reactivex.internal.operators.single.d dVarE = cVar.k("", d2, d3, aVar2, null).e(this.f31769c);
                tejasSearchSuggestionGatewayImpl$getSuggestions$1.f31744c = 1;
                objN = com.google.android.play.core.splitinstall.o.n(dVarE, tejasSearchSuggestionGatewayImpl$getSuggestions$1);
                if (objN == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objN);
            }
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objN;
            kotlinx.coroutines.n.n(tejasSearchSuggestionGatewayImpl$getSuggestions$1.getContext());
            if (fVar instanceof in.swiggy.android.tejas.h) {
                return new in.swiggy.android.compose.search.suggestion.x(new g0((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c()));
            }
            if (fVar instanceof in.swiggy.android.tejas.g) {
                return in.swiggy.android.compose.search.suggestion.v.f37614a;
            }
            throw new NoWhenBranchMatchedException();
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            return in.swiggy.android.compose.search.suggestion.w.f37615a;
        }
    }
}
