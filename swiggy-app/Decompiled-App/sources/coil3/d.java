package coil3;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f13521a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f13522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f13523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f13524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f13525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f13526g;

    public d(List list, List list2, List list3, List list4, List list5) {
        this.f13521a = list;
        this.b = list2;
        this.f13522c = list3;
        this.f13523d = list4;
        this.f13524e = list5;
        final int i2 = 0;
        this.f13525f = LazyKt.lazy(new Function0(this) { // from class: coil3.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                int i4 = 0;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        List list6 = dVar.f13523d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i4 < size) {
                            f0.u((List) ((Function0) list6.get(i4)).invoke(), arrayList);
                            i4++;
                        }
                        dVar.f13523d = EmptyList.f87280a;
                        return arrayList;
                    default:
                        List list7 = dVar.f13524e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i4 < size2) {
                            f0.u((List) ((Function0) list7.get(i4)).invoke(), arrayList2);
                            i4++;
                        }
                        dVar.f13524e = EmptyList.f87280a;
                        return arrayList2;
                }
            }
        });
        final int i3 = 1;
        this.f13526g = LazyKt.lazy(new Function0(this) { // from class: coil3.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                int i5 = 0;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        List list6 = dVar.f13523d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i5 < size) {
                            f0.u((List) ((Function0) list6.get(i5)).invoke(), arrayList);
                            i5++;
                        }
                        dVar.f13523d = EmptyList.f87280a;
                        return arrayList;
                    default:
                        List list7 = dVar.f13524e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i5 < size2) {
                            f0.u((List) ((Function0) list7.get(i5)).invoke(), arrayList2);
                            i5++;
                        }
                        dVar.f13524e = EmptyList.f87280a;
                        return arrayList2;
                }
            }
        });
    }
}
