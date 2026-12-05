package in.swiggy.swiggylytics.core.eventHandler;

import in.swiggy.android.tejas.network.utils.g;
import in.swiggy.swiggylytics.core.impl.DefaultLogger;
import in.swiggy.swiggylytics.core.interfaces.IConstraintManager;
import in.swiggy.swiggylytics.core.metadata.DbEntryReason;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import io.reactivex.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/eventHandler/EventHandler;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class EventHandler {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Timer f85423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f85424h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f85427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f85428l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.subjects.c f85418a = new io.reactivex.subjects.c();
    public final io.reactivex.subjects.c b = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.subjects.c f85419c = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.subjects.c f85420d = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedBlockingDeque f85421e = new LinkedBlockingDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DefaultLogger f85422f = new DefaultLogger();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f85425i = LazyKt.lazy(new g(12));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f85426j = true;

    public final void a(ArrayList arrayList) {
        LinkedBlockingDeque linkedBlockingDeque;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        int size = arrayList2.size();
        while (size > 0) {
            int iMin = (int) Math.min(size, d());
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(arrayList2.subList(0, iMin));
            size -= iMin;
            arrayList2.removeAll(arrayList3);
            Iterator it = arrayList3.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                linkedBlockingDeque = this.f85421e;
                if (!zHasNext) {
                    break;
                }
                Event event = (Event) it.next();
                event.getClass();
                linkedBlockingDeque.add(event);
                linkedBlockingDeque.size();
                i();
                m(linkedBlockingDeque, d());
            }
            if (arrayList3.size() != d()) {
                m(linkedBlockingDeque, 1);
            }
        }
    }

    public abstract boolean b(Event event);

    public abstract int c();

    public abstract int d();

    public abstract in.swiggy.android.swiggylytics.eventHandlers.b e();

    public abstract Event f(Event event);

    public abstract long g();

    public abstract int h();

    public abstract int i();

    public abstract IEventStorage j();

    public abstract boolean k();

    public final void l(boolean z) {
        this.f85426j = z;
        LinkedBlockingDeque linkedBlockingDeque = this.f85421e;
        if (z && this.f85427k > 0) {
            m(linkedBlockingDeque, 1);
        } else if (z) {
            m(linkedBlockingDeque, d());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    public final void m(LinkedBlockingDeque linkedBlockingDeque, int i2) {
        boolean z;
        boolean z2;
        DbEntryReason dbEntryReasonE;
        boolean z3 = true;
        if (linkedBlockingDeque != null) {
            try {
                if (linkedBlockingDeque.size() > 0) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        } else {
            z = false;
        }
        if (!z || linkedBlockingDeque.size() < i2) {
            return;
        }
        Object f87262a = this.f85425i.getF87262a();
        f87262a.getClass();
        DbEntryReason dbEntryReason = null;
        if (((IConstraintManager) f87262a).c((Event) linkedBlockingDeque.peek()) && this.f85426j) {
            z2 = true;
            z3 = false;
        } else {
            Object f87262a2 = this.f85425i.getF87262a();
            f87262a2.getClass();
            boolean zB = ((IConstraintManager) f87262a2).b((Event) linkedBlockingDeque.peek());
            if (zB || !this.f85426j) {
                DbEventMetadataTracker.f85577a.getClass();
                if (DbEventMetadataTracker.Companion.b.getF85590e()) {
                    if (zB) {
                        Object f87262a3 = this.f85425i.getF87262a();
                        f87262a3.getClass();
                        dbEntryReasonE = ((IConstraintManager) f87262a3).e((Event) linkedBlockingDeque.peek());
                    } else {
                        dbEntryReasonE = DbEntryReason.DISPATCH_IN_FLIGHT;
                    }
                    dbEntryReason = dbEntryReasonE;
                }
                z2 = false;
            } else {
                z2 = false;
                z3 = false;
            }
        }
        if (z3 || z2) {
            ArrayList arrayList = new ArrayList();
            linkedBlockingDeque.drainTo(arrayList, d());
            if (z2) {
                this.f85427k--;
                this.f85418a.onNext(new Batch(arrayList));
                l(false);
            } else {
                if (dbEntryReason != null) {
                    DbEventMetadataTracker.f85577a.getClass();
                    DbEventMetadataTracker.Companion.b.f(arrayList, dbEntryReason);
                }
                this.b.onNext(new Batch(arrayList));
            }
        }
    }
}
