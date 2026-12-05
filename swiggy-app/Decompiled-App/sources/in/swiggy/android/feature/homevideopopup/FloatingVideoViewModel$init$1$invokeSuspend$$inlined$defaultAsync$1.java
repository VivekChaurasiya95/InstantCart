package in.swiggy.android.feature.homevideopopup;

import in.swiggy.android.tejas.feature.home.model.pageconfig.g;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.homevideopopup.FloatingVideoViewModel$init$1$invokeSuspend$$inlined$defaultAsync$1", f = "FloatingVideoViewModel.kt", l = {159}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class FloatingVideoViewModel$init$1$invokeSuspend$$inlined$defaultAsync$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends g>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49103a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f49104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Collection f49105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f49106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f49107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f49108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f49109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f49110i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingVideoViewModel$init$1$invokeSuspend$$inlined$defaultAsync$1(a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f49104c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FloatingVideoViewModel$init$1$invokeSuspend$$inlined$defaultAsync$1 floatingVideoViewModel$init$1$invokeSuspend$$inlined$defaultAsync$1 = new FloatingVideoViewModel$init$1$invokeSuspend$$inlined$defaultAsync$1(this.f49104c, dVar);
        floatingVideoViewModel$init$1$invokeSuspend$$inlined$defaultAsync$1.b = obj;
        return floatingVideoViewModel$init$1$invokeSuspend$$inlined$defaultAsync$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingVideoViewModel$init$1$invokeSuspend$$inlined$defaultAsync$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0083  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00db  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00e9 -> B:35:0x00ec). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x00db
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.feature.homevideopopup.FloatingVideoViewModel$init$1$invokeSuspend$$inlined$defaultAsync$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
