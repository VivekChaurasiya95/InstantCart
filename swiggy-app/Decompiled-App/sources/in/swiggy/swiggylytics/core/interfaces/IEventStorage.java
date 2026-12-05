package in.swiggy.swiggylytics.core.interfaces;

import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public interface IEventStorage {
    void a(Event event);

    void f(ArrayList arrayList);

    void g(Batch batch);
}
