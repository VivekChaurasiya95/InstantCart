package in.swiggy.android.mxn.instamart.crossitems;

import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.e;
import in.swiggy.android.imCart.p;
import in.swiggy.android.imCart.q;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.instamart.crossitems.CrossSellItemHandler$handleCrossSellOps$2", f = "CrossSellItemHandler.kt", l = {117}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CrossSellItemHandler$handleCrossSellOps$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59759a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f59760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f59761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f59762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f59763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f59764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f59765h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossSellItemHandler$handleCrossSellOps$2(b bVar, String str, q qVar, ArrayList arrayList, HashMap map, ArrayList arrayList2, String str2, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f59760c = str;
        this.f59761d = qVar;
        this.f59762e = arrayList;
        this.f59763f = map;
        this.f59764g = arrayList2;
        this.f59765h = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new CrossSellItemHandler$handleCrossSellOps$2(this.b, this.f59760c, this.f59761d, this.f59762e, this.f59763f, this.f59764g, this.f59765h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CrossSellItemHandler$handleCrossSellOps$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f59759a;
        if (i2 == 0) {
            l.b(obj);
            p pVar = (p) this.f59761d;
            String str = pVar.f52434a;
            Boolean bool = Boolean.TRUE;
            String str2 = pVar.f52435c;
            String str3 = pVar.f52436d;
            String str4 = pVar.f52437e;
            this.f59759a = 1;
            if (this.b.g(this.f59760c, str, bool, str2, str3, this.f59762e, this.f59763f, this.f59764g, (6144 & 256) == 0, str4, this.f59765h, (6144 & Barcode.FORMAT_PDF417) != 0 ? false : false, (6144 & 4096) != 0 ? null : null, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
