package in.swiggy.swiggylytics.core.metadata;

import android.content.Context;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.text.selection.w;
import androidx.concurrent.futures.q;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.models.Event;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.g;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.w1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/RoomDbEventMetadataTracker;", "Lin/swiggy/swiggylytics/core/metadata/DbEventMetadataTracker;", "PersistRecord", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RoomDbEventMetadataTracker implements DbEventMetadataTracker {
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ILogger f85588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f85589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f85590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f85591f;

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.metadata.RoomDbEventMetadataTracker$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 b = new AnonymousClass1(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.metadata.RoomDbEventMetadataTracker$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.swiggylytics.core.metadata.RoomDbEventMetadataTracker$2", f = "RoomDbEventMetadataTracker.kt", l = {31}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlinx.coroutines.channels.a f85592a;
        public int b;

        public AnonymousClass2(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return RoomDbEventMetadataTracker.this.new AnonymousClass2(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0038  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r8.b
                in.swiggy.swiggylytics.core.metadata.RoomDbEventMetadataTracker r2 = in.swiggy.swiggylytics.core.metadata.RoomDbEventMetadataTracker.this
                r3 = 1
                if (r1 == 0) goto L18
                if (r1 != r3) goto L11
                kotlinx.coroutines.channels.a r1 = r8.f85592a
                kotlin.l.b(r9)
                goto L30
            L11:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.e.f(r8)
                r8 = 0
                return r8
            L18:
                kotlin.l.b(r9)
                kotlinx.coroutines.channels.b r9 = r2.f85591f
                r9.getClass()
                kotlinx.coroutines.channels.a r1 = new kotlinx.coroutines.channels.a
                r1.<init>(r9)
            L25:
                r8.f85592a = r1
                r8.b = r3
                java.lang.Object r9 = r1.b(r8)
                if (r9 != r0) goto L30
                return r0
            L30:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L5f
                java.lang.Object r9 = r1.c()
                kotlin.Pair r9 = (kotlin.Pair) r9
                java.lang.Object r4 = r9.f87263a
                java.lang.String r4 = (java.lang.String) r4
                java.lang.Object r9 = r9.b
                kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
                r9.invoke()     // Catch: java.lang.Exception -> L4a
                goto L25
            L4a:
                r9 = move-exception
                in.swiggy.swiggylytics.core.interfaces.ILogger r5 = r2.f85588c
                java.lang.String r9 = r9.getMessage()
                java.lang.String r6 = "Failed "
                java.lang.String r7 = ": "
                java.lang.String r9 = defpackage.w.n(r6, r4, r7, r9)
                java.lang.String r4 = "DbEventMetadata"
                r5.e(r4, r9)
                goto L25
            L5f:
                kotlin.Unit r8 = kotlin.Unit.f87273a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: in.swiggy.swiggylytics.core.metadata.RoomDbEventMetadataTracker.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/RoomDbEventMetadataTracker$Companion;", "", "", "CHUNK_SIZE", "I", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/RoomDbEventMetadataTracker$PersistRecord;", "", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PersistRecord {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f85594a;
        public final DbEntryReason b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f85595c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f85596d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f85597e;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/RoomDbEventMetadataTracker$PersistRecord$Companion;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
        }

        public PersistRecord(String str, DbEntryReason dbEntryReason, int i2, int i3, int i4) {
            str.getClass();
            dbEntryReason.getClass();
            this.f85594a = str;
            this.b = dbEntryReason;
            this.f85595c = i2;
            this.f85596d = i3;
            this.f85597e = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PersistRecord)) {
                return false;
            }
            PersistRecord persistRecord = (PersistRecord) obj;
            return Intrinsics.e(this.f85594a, persistRecord.f85594a) && this.b == persistRecord.b && this.f85595c == persistRecord.f85595c && this.f85596d == persistRecord.f85596d && this.f85597e == persistRecord.f85597e;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f85597e) + l.b(this.f85596d, l.b(this.f85595c, (this.b.hashCode() + (this.f85594a.hashCode() * 31)) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PersistRecord(eventId=");
            sb.append(this.f85594a);
            sb.append(", reason=");
            sb.append(this.b);
            sb.append(", networkAttempts=");
            l.B(this.f85595c, this.f85596d, ", networkFailures=", ", httpAttempts=", sb);
            return l.r(sb, this.f85597e, ")");
        }
    }

    public RoomDbEventMetadataTracker(Context context, ILogger iLogger) {
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        q qVarA = n.a(g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
        AnonymousClass1 anonymousClass1 = AnonymousClass1.b;
        context.getClass();
        iLogger.getClass();
        this.b = context;
        this.f85588c = iLogger;
        this.f85589d = anonymousClass1;
        this.f85590e = true;
        this.f85591f = kotlinx.coroutines.channels.l.a(Integer.MAX_VALUE, 6, null);
        n.w(qVarA, null, null, new AnonymousClass2(null), 3);
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void a(MetaStore metaStore, ArrayList arrayList) {
        ArrayList arrayList2;
        metaStore.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            arrayList2 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Event) it.next()).e());
            }
        } catch (Exception e2) {
            this.f85588c.e("DbEventMetadata", "Failed snapshot deleted: " + e2.getMessage());
            arrayList2 = null;
        }
        if (arrayList2 == null) {
            return;
        }
        g("onDeleted", new d(arrayList2, metaStore, this));
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void b(Event event, DbEntryReason dbEntryReason) {
        dbEntryReason.getClass();
        if (event != null) {
            event.f85626l = dbEntryReason;
        }
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void c(MetaStore metaStore, List list) {
        metaStore.getClass();
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = null;
        try {
            List<Event> list2 = list;
            ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
            for (Event event : list2) {
                event.getClass();
                String strE = event.e();
                strE.getClass();
                DbEntryReason dbEntryReason = event.f85626l;
                if (dbEntryReason == null) {
                    dbEntryReason = DbEntryReason.UNKNOWN;
                }
                PersistRecord persistRecord = new PersistRecord(strE, dbEntryReason, event.f85627m, event.n, event.o);
                event.f85626l = null;
                event.f85627m = 0;
                event.n = 0;
                event.o = 0;
                arrayList2.add(persistRecord);
            }
            arrayList = arrayList2;
        } catch (Exception e2) {
            this.f85588c.e("DbEventMetadata", "Failed snapshot persisted: " + e2.getMessage());
        }
        if (arrayList == null) {
            return;
        }
        g("onPersisted", new d(this, metaStore, arrayList));
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void d(MetaStore metaStore, List list) {
        metaStore.getClass();
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        g("onClaimed", new r1(11, this, CollectionsKt.E0(list), metaStore));
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void e(MetaStore metaStore, List list, boolean z, int i2) {
        ArrayList arrayList;
        metaStore.getClass();
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        try {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Event event = (Event) it.next();
                if (event.m()) {
                    arrayList.add(event.e());
                } else {
                    event.f85627m++;
                    if (!z) {
                        event.n++;
                    }
                    event.o += i2;
                }
            }
        } catch (Exception e2) {
            this.f85588c.e("DbEventMetadata", "Failed snapshot network attempt: " + e2.getMessage());
            arrayList = null;
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        g("onNetworkAttempt", new w(this, arrayList2, metaStore, !z ? 1 : 0, i2));
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    public final void f(Collection collection, DbEntryReason dbEntryReason) {
        dbEntryReason.getClass();
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((Event) it.next()).f85626l = dbEntryReason;
            }
        }
    }

    public final void g(String str, Function0 function0) {
        if (this.f85591f.g(new Pair(str, function0)) instanceof kotlinx.coroutines.channels.g) {
            this.f85588c.e("DbEventMetadata", "Failed to schedule ".concat(str));
        }
    }

    @Override // in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker
    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getF85590e() {
        return this.f85590e;
    }
}
