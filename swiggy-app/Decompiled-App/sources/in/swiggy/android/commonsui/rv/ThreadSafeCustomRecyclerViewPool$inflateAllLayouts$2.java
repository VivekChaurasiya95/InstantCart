package in.swiggy.android.commonsui.rv;

import android.content.Context;
import android.view.ViewGroup;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.rv.ThreadSafeCustomRecyclerViewPool$inflateAllLayouts$2", f = "ThreadSafeCustomRecyclerViewPool.kt", l = {127, 134, 144}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ThreadSafeCustomRecyclerViewPool$inflateAllLayouts$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.commonsui.inflater.c f32312a;
    public in.swiggy.android.commonsui.inflater.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f32313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commonsui.model.a f32314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f32317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f32318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f32319i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ BusinessLine f32320j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function0 f32321k;

    /* JADX INFO: renamed from: in.swiggy.android.commonsui.rv.ThreadSafeCustomRecyclerViewPool$inflateAllLayouts$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.rv.ThreadSafeCustomRecyclerViewPool$inflateAllLayouts$2$1", f = "ThreadSafeCustomRecyclerViewPool.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlin/Pair;", "Lin/swiggy/android/commonsui/inflater/c;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Pair<? extends in.swiggy.android.commonsui.inflater.c, ? extends in.swiggy.android.commonsui.inflater.c>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f32322a;
        public final /* synthetic */ ViewGroup b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ BusinessLine f32323c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(g gVar, ViewGroup viewGroup, BusinessLine businessLine, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f32322a = gVar;
            this.b = viewGroup;
            this.f32323c = businessLine;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f32322a, this.b, this.f32323c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            Context context = this.b.getContext();
            context.getClass();
            return this.f32322a.d(context, this.f32323c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadSafeCustomRecyclerViewPool$inflateAllLayouts$2(Map map, g gVar, ViewGroup viewGroup, BusinessLine businessLine, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f32317g = map;
        this.f32318h = gVar;
        this.f32319i = viewGroup;
        this.f32320j = businessLine;
        this.f32321k = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ThreadSafeCustomRecyclerViewPool$inflateAllLayouts$2(this.f32317g, this.f32318h, this.f32319i, this.f32320j, this.f32321k, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ThreadSafeCustomRecyclerViewPool$inflateAllLayouts$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0083 A[Catch: Exception -> 0x00f8, TryCatch #0 {Exception -> 0x00f8, blocks: (B:8:0x001a, B:21:0x007d, B:23:0x0083, B:25:0x009e, B:31:0x00c8, B:33:0x00cc, B:39:0x00f4, B:13:0x0032, B:14:0x0037, B:20:0x0059, B:17:0x0040), top: B:44:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:25:0x009e A[Catch: Exception -> 0x00f8, TryCatch #0 {Exception -> 0x00f8, blocks: (B:8:0x001a, B:21:0x007d, B:23:0x0083, B:25:0x009e, B:31:0x00c8, B:33:0x00cc, B:39:0x00f4, B:13:0x0032, B:14:0x0037, B:20:0x0059, B:17:0x0040), top: B:44:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc A[Catch: Exception -> 0x00f8, TryCatch #0 {Exception -> 0x00f8, blocks: (B:8:0x001a, B:21:0x007d, B:23:0x0083, B:25:0x009e, B:31:0x00c8, B:33:0x00cc, B:39:0x00f4, B:13:0x0032, B:14:0x0037, B:20:0x0059, B:17:0x0040), top: B:44:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ef  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00e6 -> B:37:0x00ec). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00ef -> B:37:0x00ec). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.commonsui.rv.ThreadSafeCustomRecyclerViewPool$inflateAllLayouts$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
