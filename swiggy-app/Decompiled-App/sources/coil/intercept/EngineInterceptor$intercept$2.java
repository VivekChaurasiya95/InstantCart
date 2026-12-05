package coil.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import coil.g;
import coil.memory.MemoryCache$Key;
import coil.request.k;
import coil.request.n;
import coil.request.s;
import com.google.android.gms.auth.api.signin.internal.h;
import defpackage.e;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", l = {75}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcoil/request/s;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcoil/request/s;"}, k = 3, mv = {1, 6, 0})
final class EngineInterceptor$intercept$2 extends SuspendLambda implements Function2<d0, d<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13256a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f13257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f13259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ coil.c f13260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MemoryCache$Key f13261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f13262h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$intercept$2(b bVar, k kVar, Object obj, n nVar, coil.c cVar, MemoryCache$Key memoryCache$Key, c cVar2, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f13257c = kVar;
        this.f13258d = obj;
        this.f13259e = nVar;
        this.f13260f = cVar;
        this.f13261g = memoryCache$Key;
        this.f13262h = cVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new EngineInterceptor$intercept$2(this.b, this.f13257c, this.f13258d, this.f13259e, this.f13260f, this.f13261g, this.f13262h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EngineInterceptor$intercept$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        b bVar;
        Object objB;
        coil.memory.b bVar2;
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f13256a;
        b bVar3 = this.b;
        if (i2 == 0) {
            l.b(obj);
            this.f13256a = 1;
            bVar = bVar3;
            objB = b.b(bVar, this.f13257c, this.f13258d, this.f13259e, this.f13260f, this);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            bVar = bVar3;
            objB = obj;
        }
        a aVar = (a) objB;
        h hVar = bVar.f13282c;
        boolean writeEnabled = this.f13257c.q.getWriteEnabled();
        MemoryCache$Key memoryCache$Key = this.f13261g;
        if (!writeEnabled || (bVar2 = (coil.memory.b) ((g) hVar.b).f13212g.getF87262a()) == null || memoryCache$Key == null) {
            z = false;
        } else {
            Drawable drawable = aVar.f13278a;
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            Bitmap bitmap = bitmapDrawable == null ? null : bitmapDrawable.getBitmap();
            if (bitmap == null) {
                z = false;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(aVar.b));
                String str = aVar.f13280d;
                if (str != null) {
                    linkedHashMap.put("coil#disk_cache_key", str);
                }
                bVar2.f13293a.d(new MemoryCache$Key(memoryCache$Key.f13291a, coil.util.c.d(memoryCache$Key.b)), bitmap, coil.util.c.d(linkedHashMap));
                z = true;
            }
        }
        Drawable drawable2 = aVar.f13278a;
        DataSource dataSource = aVar.f13279c;
        MemoryCache$Key memoryCache$Key2 = z ? memoryCache$Key : null;
        String str2 = aVar.f13280d;
        boolean z2 = aVar.b;
        Bitmap.Config[] configArr = coil.util.h.f13422a;
        c cVar = this.f13262h;
        return new s(drawable2, this.f13257c, dataSource, memoryCache$Key2, str2, z2, (cVar instanceof c) && cVar.f13288g);
    }
}
