package in.swiggy.android.imshoppinglist.viewmodels;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.viewmodels.ShoppingListResultsFragmentViewModel$loadSearchResults$1", f = "ShoppingListResultsFragmentViewModel.kt", l = {346}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ShoppingListResultsFragmentViewModel$loadSearchResults$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f53354a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f53355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f53356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f53357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f53358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f53359g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListResultsFragmentViewModel$loadSearchResults$1(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f53359g = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ShoppingListResultsFragmentViewModel$loadSearchResults$1 shoppingListResultsFragmentViewModel$loadSearchResults$1 = new ShoppingListResultsFragmentViewModel$loadSearchResults$1(this.f53359g, dVar);
        shoppingListResultsFragmentViewModel$loadSearchResults$1.f53358f = obj;
        return shoppingListResultsFragmentViewModel$loadSearchResults$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListResultsFragmentViewModel$loadSearchResults$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0064  */
    /* JADX WARN: Code duplicated, block: B:17:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x007d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x007d -> B:19:0x007e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.imshoppinglist.viewmodels.ShoppingListResultsFragmentViewModel$loadSearchResults$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
