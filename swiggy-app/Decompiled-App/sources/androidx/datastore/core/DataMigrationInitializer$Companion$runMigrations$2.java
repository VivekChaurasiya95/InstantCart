package androidx.datastore.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\u008a@"}, d2 = {"<anonymous>", "T", "startingData"}, k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DataMigrationInitializer$Companion$runMigrations$2 extends SuspendLambda implements Function2<Object, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f10160a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f10163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10164f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataMigrationInitializer$Companion$runMigrations$2(List list, ArrayList arrayList, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f10163e = list;
        this.f10164f = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DataMigrationInitializer$Companion$runMigrations$2 dataMigrationInitializer$Companion$runMigrations$2 = new DataMigrationInitializer$Companion$runMigrations$2(this.f10163e, this.f10164f, dVar);
        dataMigrationInitializer$Companion$runMigrations$2.f10162d = obj;
        return dataMigrationInitializer$Companion$runMigrations$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataMigrationInitializer$Companion$runMigrations$2) create(obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f10161c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            obj = this.f10162d;
            it = this.f10163e.iterator();
            list = this.f10164f;
        } else if (i2 == 1) {
            Object obj2 = this.b;
            Iterator it2 = this.f10160a;
            List list2 = (List) this.f10162d;
            kotlin.l.b(obj);
            if (((Boolean) obj).booleanValue()) {
                list2.add(new DataMigrationInitializer$Companion$runMigrations$2$1$1());
                this.f10162d = list2;
                this.f10160a = it2;
                this.b = null;
                this.f10161c = 2;
                throw null;
            }
            obj = obj2;
            it = it2;
            list = list2;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.f10160a;
            list = (List) this.f10162d;
            kotlin.l.b(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        if (it.next() != null) {
            defpackage.e.c();
            return null;
        }
        this.f10162d = list;
        this.f10160a = it;
        this.b = obj;
        this.f10161c = 1;
        throw null;
    }
}
