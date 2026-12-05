package in.swiggy.android.dodigitalmenu.mapper;

import in.swiggy.android.dish.dishviewmodels.c0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile List f45943a;
    public volatile List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Set f45944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Map f45945d;

    public c() {
        EmptyList emptyList = EmptyList.f87280a;
        this.f45943a = emptyList;
        this.b = emptyList;
        this.f45944c = EmptySet.f87282a;
        this.f45945d = p0.c();
    }

    public final ArrayList a() {
        List list = this.f45943a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (this.f45944c.contains(((c0) obj).getItemId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
