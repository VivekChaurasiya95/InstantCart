package in.swiggy.android.viewmodelfactoryutils.error;

import in.swiggy.android.commons.utils.e0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68384a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f68385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f68386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f68387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f68388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.logging.error.a f68389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f68390h;

    public /* synthetic */ b(Function0 function0, Object obj, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4, in.swiggy.android.logging.error.a aVar, int i2) {
        this.f68384a = i2;
        this.b = function0;
        this.f68390h = obj;
        this.f68385c = ref$ObjectRef;
        this.f68386d = ref$ObjectRef2;
        this.f68387e = ref$ObjectRef3;
        this.f68388f = ref$ObjectRef4;
        this.f68389g = aVar;
    }

    @Override // in.swiggy.android.commons.utils.e0
    public final void run() {
        int i2 = this.f68384a;
        Ref$ObjectRef ref$ObjectRef = this.f68388f;
        Ref$ObjectRef ref$ObjectRef2 = this.f68387e;
        Ref$ObjectRef ref$ObjectRef3 = this.f68386d;
        Ref$ObjectRef ref$ObjectRef4 = this.f68385c;
        Object obj = this.f68390h;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                function0.invoke();
                in.swiggy.android.analytics.interfaces.a aVar = ((c) obj).f68395f;
                if (aVar != null) {
                    in.swiggy.android.logging.error.b.b(aVar, (String) ref$ObjectRef4.f87429a, (String) ref$ObjectRef3.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef.f87429a, this.f68389g, null);
                    return;
                } else {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
            case 1:
                function0.invoke();
                in.swiggy.android.logging.error.b.b(((e) obj).b(), (String) ref$ObjectRef4.f87429a, (String) ref$ObjectRef3.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef.f87429a, this.f68389g, null);
                return;
            case 2:
                function0.invoke();
                in.swiggy.android.analytics.interfaces.a aVar2 = ((g) obj).f68412g;
                if (aVar2 != null) {
                    in.swiggy.android.logging.error.b.b(aVar2, (String) ref$ObjectRef4.f87429a, (String) ref$ObjectRef3.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef.f87429a, this.f68389g, null);
                    return;
                } else {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
            default:
                function0.invoke();
                in.swiggy.android.logging.error.b.b(((l) obj).b(), (String) ref$ObjectRef4.f87429a, (String) ref$ObjectRef3.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef.f87429a, this.f68389g, null);
                return;
        }
    }
}
