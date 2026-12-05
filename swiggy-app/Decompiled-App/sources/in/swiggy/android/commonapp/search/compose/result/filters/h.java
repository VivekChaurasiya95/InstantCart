package in.swiggy.android.commonapp.search.compose.result.filters;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f31529a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f31530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.localsearch.text.d f31531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f31533f;

    public h(in.swiggy.android.mvvm.services.k kVar) {
        in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
        kVar.getClass();
        this.f31529a = kVar;
        this.b = new Object();
        this.f31530c = EmptyList.f87280a;
        this.f31533f = LazyKt.lazy(new in.swiggy.android.accounts.components.ui.header.c(this, 17));
    }

    public final Object a(String str, kotlin.coroutines.d dVar) {
        in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
        return n.D(in.swiggy.android.commons.utils.e.f31962c, new SearchFilterSuggestionsSearchEngine$searchSuggestions$2(str, this, null), dVar);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.b) {
            try {
                this.f31532e = true;
                in.swiggy.localsearch.text.d dVar = this.f31531d;
                if (dVar != null) {
                    dVar.b();
                }
                this.f31531d = null;
                this.f31530c = EmptyList.f87280a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(List list) {
        list.getClass();
        synchronized (this.b) {
            try {
                if (this.f31532e) {
                    return;
                }
                in.swiggy.localsearch.text.d dVar = this.f31531d;
                if (dVar != null) {
                    dVar.b();
                }
                this.f31531d = null;
                List list2 = list;
                ArrayList arrayList = new ArrayList(b0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new g((in.swiggy.android.compose.search.result.filters.b) it.next()));
                }
                this.f31530c = arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
