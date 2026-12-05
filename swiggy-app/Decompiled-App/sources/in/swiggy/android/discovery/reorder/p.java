package in.swiggy.android.discovery.reorder;

import in.swiggy.android.commons.utils.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f42347a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f42348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.localsearch.text.d f42349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f42350e;

    public p(dagger.a aVar) {
        aVar.getClass();
        this.f42347a = aVar;
        final int i2 = 0;
        this.b = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.reorder.o
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                int i3 = i2;
                p pVar = this.b;
                switch (i3) {
                    case 0:
                        return ((in.swiggy.android.mvvm.services.k) pVar.f42347a.get()).c(in.swiggy.dls.common_component_kit.f.menu_synonyms);
                    default:
                        String str = (String) pVar.b.getF87262a();
                        if (str != null) {
                            try {
                                in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
                                cVarU.getClass();
                                objB = cVarU.b(str, new ReorderSearchRepository$synonyms_delegate$lambda$0$$inlined$toClass$1().getType());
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
        this.f42348c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.reorder.o
            public final /* synthetic */ p b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                int i4 = i3;
                p pVar = this.b;
                switch (i4) {
                    case 0:
                        return ((in.swiggy.android.mvvm.services.k) pVar.f42347a.get()).c(in.swiggy.dls.common_component_kit.f.menu_synonyms);
                    default:
                        String str = (String) pVar.b.getF87262a();
                        if (str != null) {
                            try {
                                in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
                                cVarU.getClass();
                                objB = cVarU.b(str, new ReorderSearchRepository$synonyms_delegate$lambda$0$$inlined$toClass$1().getType());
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
        this.f42350e = new ArrayList();
    }

    public final void a(List list) {
        list.getClass();
        in.swiggy.localsearch.text.d dVar = this.f42349d;
        if (dVar != null) {
            dVar.b();
        }
        this.f42349d = null;
        ArrayList arrayList = this.f42350e;
        arrayList.clear();
        arrayList.addAll(list);
    }

    public final void b(String str, boolean z) {
        str.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f42350e) {
            if (Intrinsics.e(((in.swiggy.android.tejas.feature.discovery.c) obj).a().getRestaurant().mId, str)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.tejas.feature.discovery.c) it.next()).a().getRestaurant().isFavourite = z;
        }
    }
}
