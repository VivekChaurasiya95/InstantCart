package in.swiggy.android.widget.clustercard;

import androidx.compose.foundation.pager.h0;
import androidx.databinding.ObservableArrayList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.ClusterCardContainerViewModel$fetchMoreCards$1", f = "ClusterCardContainerViewModel.kt", l = {874, 886, 914, 937}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ClusterCardContainerViewModel$fetchMoreCards$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f69242a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f69243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f69244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f69245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f69246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f69247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f69248h;

    /* JADX INFO: renamed from: in.swiggy.android.widget.clustercard.ClusterCardContainerViewModel$fetchMoreCards$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.ClusterCardContainerViewModel$fetchMoreCards$1$1", f = "ClusterCardContainerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f69249a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(i iVar, int i2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f69249a = iVar;
            this.b = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f69249a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            i iVar = this.f69249a;
            Lazy lazy = iVar.S;
            List list = i.p1;
            ObservableArrayList observableArrayList = iVar.z;
            for (int i2 = a0.i(observableArrayList); -1 < i2; i2--) {
                if (observableArrayList.get(i2) instanceof r) {
                    observableArrayList.remove(i2);
                }
            }
            iVar.K = false;
            iVar.p1();
            iVar.L = true;
            observableArrayList.addAll(a0.j(new l(((Number) ((Pair) lazy.getF87262a()).b).intValue(), iVar.U0(), iVar.f69311i, iVar.f69313k, iVar.f69310h, new h0(iVar, this.b, 16)), new r(((Number) ((Pair) lazy.getF87262a()).b).intValue(), iVar.U0(), ((Boolean) iVar.I.getF87262a()).booleanValue())));
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.widget.clustercard.ClusterCardContainerViewModel$fetchMoreCards$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.ClusterCardContainerViewModel$fetchMoreCards$1$2", f = "ClusterCardContainerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f69250a;
        public final /* synthetic */ List b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ArrayList f69251c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(i iVar, List list, ArrayList arrayList, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f69250a = iVar;
            this.b = list;
            this.f69251c = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.f69250a, this.b, this.f69251c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            List list = i.p1;
            i iVar = this.f69250a;
            ObservableArrayList observableArrayList = iVar.z;
            for (int i2 = a0.i(observableArrayList); -1 < i2; i2--) {
                if (observableArrayList.get(i2) instanceof r) {
                    observableArrayList.remove(i2);
                }
            }
            iVar.K = false;
            List list2 = this.b;
            List list3 = list2;
            if (list3 != null && !list3.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    iVar.m1((in.swiggy.android.mvvm.base.a) it.next());
                }
                iVar.J.addAll(this.f69251c);
                observableArrayList.addAll(list2);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterCardContainerViewModel$fetchMoreCards$1(int i2, i iVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f69246f = iVar;
        this.f69247g = str;
        this.f69248h = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ClusterCardContainerViewModel$fetchMoreCards$1(this.f69248h, this.f69246f, this.f69247g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClusterCardContainerViewModel$fetchMoreCards$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:19:0x007c  */
    /* JADX WARN: Code duplicated, block: B:22:0x008e A[PHI: r0 r1 r2 r3 r7 r8 r9 r10 r12
  0x008e: PHI (r0v46 int) = (r0v52 int), (r0v52 int), (r0v59 int) binds: [B:18:0x007a, B:20:0x008a, B:13:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r1v8 java.lang.String) = (r1v15 java.lang.String), (r1v15 java.lang.String), (r1v0 java.lang.String) binds: [B:18:0x007a, B:20:0x008a, B:13:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r2v13 int) = (r2v18 int), (r2v18 int), (r2v21 int) binds: [B:18:0x007a, B:20:0x008a, B:13:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r3v8 long) = (r3v13 long), (r3v13 long), (r3v14 long) binds: [B:18:0x007a, B:20:0x008a, B:13:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r7v4 java.util.ArrayList) = (r7v8 java.util.ArrayList), (r7v8 java.util.ArrayList), (r7v0 java.util.ArrayList) binds: [B:18:0x007a, B:20:0x008a, B:13:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r8v2 in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity) = 
  (r8v10 in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity)
  (r8v10 in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity)
  (r8v0 in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity)
 binds: [B:18:0x007a, B:20:0x008a, B:13:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r9v12 in.swiggy.android.commons.utils.imageutil.BusinessLine) = 
  (r9v21 in.swiggy.android.commons.utils.imageutil.BusinessLine)
  (r9v21 in.swiggy.android.commons.utils.imageutil.BusinessLine)
  (r9v0 in.swiggy.android.commons.utils.imageutil.BusinessLine)
 binds: [B:18:0x007a, B:20:0x008a, B:13:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r10v5 java.lang.String) = (r10v9 java.lang.String), (r10v9 java.lang.String), (r10v0 java.lang.String) binds: [B:18:0x007a, B:20:0x008a, B:13:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r12v2 java.util.Iterator) = (r12v4 java.util.Iterator), (r12v4 java.util.Iterator), (r12v7 java.util.Iterator) binds: [B:18:0x007a, B:20:0x008a, B:13:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:26:0x0117  */
    /* JADX WARN: Code duplicated, block: B:28:0x0123  */
    /* JADX WARN: Code duplicated, block: B:30:0x0129  */
    /* JADX WARN: Code duplicated, block: B:34:0x0146  */
    /* JADX WARN: Code duplicated, block: B:37:0x014e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0157  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [in.swiggy.android.tejas.feature.listing.pagination.model.a] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [in.swiggy.android.listingkit.utils.l] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.lang.String, java.lang.Throwable, java.util.Iterator, kotlin.coroutines.d] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0146 -> B:35:0x0147). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.clustercard.ClusterCardContainerViewModel$fetchMoreCards$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
