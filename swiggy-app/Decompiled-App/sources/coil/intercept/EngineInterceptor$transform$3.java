package coil.intercept;

import coil.request.k;
import coil.request.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.intercept.EngineInterceptor$transform$3", f = "EngineInterceptor.kt", l = {242}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcoil/intercept/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcoil/intercept/a;"}, k = 3, mv = {1, 6, 0})
final class EngineInterceptor$transform$3 extends SuspendLambda implements Function2<d0, d<? super a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f13263a;
    public n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f13267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f13268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f13269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n f13270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f13271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ coil.c f13272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ k f13273l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$transform$3(b bVar, a aVar, n nVar, List list, coil.c cVar, k kVar, d dVar) {
        super(2, dVar);
        this.f13268g = bVar;
        this.f13269h = aVar;
        this.f13270i = nVar;
        this.f13271j = list;
        this.f13272k = cVar;
        this.f13273l = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        EngineInterceptor$transform$3 engineInterceptor$transform$3 = new EngineInterceptor$transform$3(this.f13268g, this.f13269h, this.f13270i, this.f13271j, this.f13272k, this.f13273l, dVar);
        engineInterceptor$transform$3.f13267f = obj;
        return engineInterceptor$transform$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EngineInterceptor$transform$3) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0075  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:32:0x0167 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0168  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0168 -> B:34:0x016b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.EngineInterceptor$transform$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
