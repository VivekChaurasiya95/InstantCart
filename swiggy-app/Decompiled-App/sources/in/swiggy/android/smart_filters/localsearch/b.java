package in.swiggy.android.smart_filters.localsearch;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.localsearch.text.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f64481a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f64482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f64483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f64484e;

    public b(dagger.a aVar) {
        aVar.getClass();
        this.f64481a = aVar;
        final int i2 = 0;
        this.b = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.smart_filters.localsearch.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        return ((k) bVar.f64481a.get()).c(in.swiggy.android.smart_filters.d.filter_synonyms);
                    default:
                        String str = (String) bVar.b.getF87262a();
                        if (str != null) {
                            try {
                                in.swiggy.android.commons.utils.gson.c cVarU = m.u();
                                cVarU.getClass();
                                objB = cVarU.b(str, new FilterSuggestionsSearchRepository$synonyms_delegate$lambda$0$$inlined$toClass$1().getType());
                            } catch (Throwable th) {
                                w.l("Extension", th);
                                objB = null;
                            }
                            List list = (List) objB;
                            if (list != null) {
                                return list;
                            }
                            break;
                        }
                        return EmptyList.f87280a;
                }
            }
        });
        final int i3 = 1;
        this.f64482c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.smart_filters.localsearch.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        return ((k) bVar.f64481a.get()).c(in.swiggy.android.smart_filters.d.filter_synonyms);
                    default:
                        String str = (String) bVar.b.getF87262a();
                        if (str != null) {
                            try {
                                in.swiggy.android.commons.utils.gson.c cVarU = m.u();
                                cVarU.getClass();
                                objB = cVarU.b(str, new FilterSuggestionsSearchRepository$synonyms_delegate$lambda$0$$inlined$toClass$1().getType());
                            } catch (Throwable th) {
                                w.l("Extension", th);
                                objB = null;
                            }
                            List list = (List) objB;
                            if (list != null) {
                                return list;
                            }
                            break;
                        }
                        return EmptyList.f87280a;
                }
            }
        });
        this.f64484e = new ArrayList();
    }
}
