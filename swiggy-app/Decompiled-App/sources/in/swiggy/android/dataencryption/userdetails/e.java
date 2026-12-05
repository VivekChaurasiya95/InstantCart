package in.swiggy.android.dataencryption.userdetails;

import com.moengage.core.internal.data.reports.l;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.x;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f41398a;
    public final Lazy b;

    public e(dagger.a aVar) {
        aVar.getClass();
        this.f41398a = aVar;
        this.b = LazyKt.lazy(new l(this, 23));
    }

    public final Object a(InputStream inputStream) {
        try {
            return (d) kotlinx.serialization.json.b.f88604d.b(x.m(((in.swiggy.android.dataencryption.d) this.b.getF87262a()).a(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.I(inputStream))), d.Companion.serializer());
        } catch (Exception unused) {
            return new d();
        }
    }

    public final Object b(Object obj, OutputStream outputStream, ContinuationImpl continuationImpl) throws Throwable {
        byte[] bArrB = ((in.swiggy.android.dataencryption.d) this.b.getF87262a()).b(x.o(kotlinx.serialization.json.b.f88604d.d(d.Companion.serializer(), (d) obj)));
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new UserDetailsSerializer$writeTo$2$1(outputStream, bArrB, null), continuationImpl);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }
}
