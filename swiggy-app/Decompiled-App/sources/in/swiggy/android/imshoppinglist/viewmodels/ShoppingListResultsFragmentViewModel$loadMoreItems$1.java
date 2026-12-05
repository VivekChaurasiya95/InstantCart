package in.swiggy.android.imshoppinglist.viewmodels;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.viewmodels.ShoppingListResultsFragmentViewModel$loadMoreItems$1", f = "ShoppingListResultsFragmentViewModel.kt", l = {290}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ShoppingListResultsFragmentViewModel$loadMoreItems$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f53340a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f53341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f53342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f53343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f53344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f53345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f53346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f53347i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListResultsFragmentViewModel$loadMoreItems$1(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f53347i = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ShoppingListResultsFragmentViewModel$loadMoreItems$1 shoppingListResultsFragmentViewModel$loadMoreItems$1 = new ShoppingListResultsFragmentViewModel$loadMoreItems$1(this.f53347i, dVar);
        shoppingListResultsFragmentViewModel$loadMoreItems$1.f53346h = obj;
        return shoppingListResultsFragmentViewModel$loadMoreItems$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListResultsFragmentViewModel$loadMoreItems$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00cd -> B:30:0x00ce). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.imshoppinglist.viewmodels.ShoppingListResultsFragmentViewModel$loadMoreItems$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
