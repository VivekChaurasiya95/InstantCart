package in.swiggy.swiggylytics.core.interfaces;

import in.swiggy.swiggylytics.core.metadata.DbEntryReason;
import in.swiggy.swiggylytics.core.models.Event;

/* JADX INFO: loaded from: classes3.dex */
public interface IConstraintManager {
    void a(boolean z);

    boolean b(Event event);

    boolean c(Event event);

    boolean d(Event event);

    default DbEntryReason e(Event event) {
        return DbEntryReason.CONSTRAINT_OTHER;
    }

    void f(boolean z);

    void g(boolean z);
}
